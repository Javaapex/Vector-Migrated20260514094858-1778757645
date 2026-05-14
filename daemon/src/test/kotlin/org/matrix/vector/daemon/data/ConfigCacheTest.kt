```kotlin
package org.matrix.vector.daemon.data

import org.junit.Assert
import org.junit.Test
import org.matrix.vector.daemon.data.ConfigCache

class ConfigCacheTest {

    @Test
    fun `test isManager with valid uid`() {
        // Arrange
        val uid = 123
        ConfigCache.state = ConfigCache.state.copy(managerUid = uid)

        // Act
        val result = ConfigCache.isManager(uid)

        // Assert
        Assert.assertTrue(result)
    }

    @Test
    fun `test isManager with invalid uid`() {
        // Arrange
        val uid = 123
        ConfigCache.state = ConfigCache.state.copy(managerUid = uid + 1)

        // Act
        val result = ConfigCache.isManager(uid)

        // Assert
        Assert.assertFalse(result)
    }

    @Test
    fun `test requestCacheUpdate`() {
        // Arrange
        val initialCacheUpdateChannelSize = ConfigCache.cacheUpdateChannel.size

        // Act
        ConfigCache.requestCacheUpdate()

        // Assert
        Assert.assertTrue(ConfigCache.cacheUpdateChannel.size > initialCacheUpdateChannelSize)
    }
}
```