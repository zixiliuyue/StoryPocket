package com.storypocket.app.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import androidx.exifinterface.media.ExifInterface
import java.io.File
import java.io.FileOutputStream

/**
 * 导入图片与展示解码工具：
 * 1. 导入相册图片时先测算宽高，按 2 的幂次采样压缩到长边不超过 1280px 并纠正 EXIF 旋转，
 *    避免原图直拷导致目录膨胀或竖拍照片横躺；
 * 2. 阅读器渲染本地图片时按采样比异步解码，避免主线程 OOM 崩溃。
 */
object ImageUtils {

    private const val MAX_EDGE_PX = 1280

    /**
     * 将相册选择的 Uri 解码采样、纠正旋转后保存为 JPEG 文件。
     * 返回保存后的绝对路径；读取或解码失败返回 Result.failure，不再静默生成坏页面。
     */
    fun importImage(context: Context, uri: Uri, destFile: File): Result<String> = runCatching {
        val resolver = context.contentResolver

        // 先读 EXIF 方向信息（部分截图/PNG 无 EXIF 时默认正常方向即可）
        val orientation = resolver.openInputStream(uri)?.use { stream ->
            runCatching {
                ExifInterface(stream).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL
                )
            }.getOrDefault(ExifInterface.ORIENTATION_NORMAL)
        } ?: ExifInterface.ORIENTATION_NORMAL

        // 第一次只解析宽高，不分配像素内存
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        resolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, bounds)
        } ?: error("无法读取所选图片")

        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            error("图片格式不支持或已损坏")
        }

        val decodeOpts = BitmapFactory.Options().apply {
            inSampleSize = calculateInSampleSize(bounds.outWidth, bounds.outHeight, MAX_EDGE_PX)
        }
        val sampled = resolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, decodeOpts)
        } ?: error("解码图片失败")

        val oriented = applyExifOrientation(sampled, orientation)
        if (oriented !== sampled) sampled.recycle()

        val scaled = scaleDownIfNeeded(oriented, MAX_EDGE_PX)
        if (scaled !== oriented) oriented.recycle()

        try {
            destFile.parentFile?.mkdirs()
            FileOutputStream(destFile).use { out ->
                if (!scaled.compress(Bitmap.CompressFormat.JPEG, 85, out)) {
                    error("保存压缩图片失败")
                }
            }
        } finally {
            scaled.recycle()
        }
        destFile.absolutePath
    }

    /** 按采样率解码私有目录图片，兼容老版本已导入未压缩的大图，防止 OOM。 */
    fun decodeSampledBitmap(path: String, maxEdgePx: Int = MAX_EDGE_PX): Bitmap? = runCatching {
        val file = File(path)
        if (!file.exists() || file.length() == 0L) return@runCatching null

        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(path, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return@runCatching null

        val opts = BitmapFactory.Options().apply {
            inSampleSize = calculateInSampleSize(bounds.outWidth, bounds.outHeight, maxEdgePx)
        }
        BitmapFactory.decodeFile(path, opts)
    }.getOrNull()

    internal fun calculateInSampleSize(width: Int, height: Int, maxEdgePx: Int): Int {
        var inSampleSize = 1
        var longest = maxOf(width, height)
        while (longest / inSampleSize > maxEdgePx * 2) {
            inSampleSize *= 2
        }
        return inSampleSize
    }

    private fun applyExifOrientation(bitmap: Bitmap, orientation: Int): Bitmap {
        val matrix = Matrix()
        when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> matrix.postRotate(90f)
            ExifInterface.ORIENTATION_ROTATE_180 -> matrix.postRotate(180f)
            ExifInterface.ORIENTATION_ROTATE_270 -> matrix.postRotate(270f)
            ExifInterface.ORIENTATION_FLIP_HORIZONTAL -> matrix.postScale(-1f, 1f)
            ExifInterface.ORIENTATION_FLIP_VERTICAL -> matrix.postScale(1f, -1f)
            ExifInterface.ORIENTATION_TRANSPOSE -> {
                matrix.postRotate(90f)
                matrix.postScale(-1f, 1f)
            }
            ExifInterface.ORIENTATION_TRANSVERSE -> {
                matrix.postRotate(270f)
                matrix.postScale(-1f, 1f)
            }
            else -> return bitmap
        }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }

    private fun scaleDownIfNeeded(bitmap: Bitmap, maxEdgePx: Int): Bitmap {
        val longest = maxOf(bitmap.width, bitmap.height)
        if (longest <= maxEdgePx) return bitmap
        val ratio = maxEdgePx.toFloat() / longest.toFloat()
        val targetW = (bitmap.width * ratio).toInt().coerceAtLeast(1)
        val targetH = (bitmap.height * ratio).toInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(bitmap, targetW, targetH, true)
    }
}
