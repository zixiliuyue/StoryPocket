package com.storypocket.app.data

import org.junit.Assert.assertEquals
import org.junit.Test

/** 验证导入图片采样率计算的边界条件。 */
class ImageUtilsTest {

    @Test
    fun calculateInSampleSize_returnsPowerOfTwoForLargePhotos() {
        assertEquals(1, ImageUtils.calculateInSampleSize(1000, 800, 1280))
        assertEquals(1, ImageUtils.calculateInSampleSize(2400, 1600, 1280))
        assertEquals(2, ImageUtils.calculateInSampleSize(4000, 3000, 1280))
        assertEquals(4, ImageUtils.calculateInSampleSize(8000, 6000, 1280))
    }
}
