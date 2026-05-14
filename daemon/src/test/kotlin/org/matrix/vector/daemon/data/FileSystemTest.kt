```kotlin
package org.matrix.vector.daemon.data

import org.junit.Assert
import org.junit.Test

class FileSystemTest {

    @Test
    fun `test basePath exists`() {
        Assert.assertTrue(FileSystem.basePath.exists())
    }

    @Test
    fun `test logDirPath exists`() {
        Assert.assertTrue(FileSystem.logDirPath.exists())
    }

    @Test
    fun `test oldLogDirPath exists`() {
        Assert.assertTrue(FileSystem.oldLogDirPath.exists())
    }

    @Test
    fun `test modulePath exists`() {
        Assert.assertTrue(FileSystem.modulePath.exists())
    }

    @Test
    fun `test socketPath exists`() {
        Assert.assertTrue(FileSystem.socketPath.exists())
    }

    @Test
    fun `test daemonApkPath exists`() {
        Assert.assertTrue(FileSystem.daemonApkPath.exists())
    }

    @Test
    fun `test managerApkPath exists`() {
        Assert.assertTrue(FileSystem.managerApkPath.exists())
    }

    @Test
    fun `test configDirPath exists`() {
        Assert.assertTrue(FileSystem.configDirPath.exists())
    }

    @Test
    fun `test dbPath exists`() {
        Assert.assertTrue(FileSystem.dbPath.exists())
    }

    @Test
    fun `test setupCli returns socket path`() {
        val cliSocket = FileSystem.setupCli()
        Assert.assertEquals(FileSystem.socketPath.toString(), cliSocket)
    }

    @Test
    fun `test tryLock returns true if lock is acquired`() {
        val lockAcquired = FileSystem.tryLock()
        Assert.assertTrue(lockAcquired)
    }

    @Test
    fun `test chattr0 returns true if file attributes are cleared`() {
        val path = FileSystem.basePath
        val result = FileSystem.chattr0(path)
        Assert.assertTrue(result)
    }

    @Test
    fun `test setSelinuxContextRecursive sets context recursively`() {
        val path = FileSystem.basePath
        FileSystem.setSelinuxContextRecursive(path, "u:object_r:system_file:s0")
        // Verify that the context is set correctly
        // This test is incomplete as it doesn't verify the context
    }

    @Test
    fun `test resources are loaded correctly`() {
        val resources = FileSystem.resources
        Assert.assertNotNull(resources)
    }

    @Test
    fun `test readDex loads dex into SharedMemory`() {
        val inputStream = FileInputStream(FileSystem.daemonApkPath.toString())
        val memory = FileSystem.readDex(inputStream, false)
        Assert.assertNotNull(memory)
    }

    @Test
    fun `test loadModule loads module apk and returns PreLoadedApk`() {
        val apkPath = FileSystem.daemonApkPath.toString()
        val preLoadedApk = FileSystem.loadModule(apkPath, false)
        Assert.assertNotNull(preLoadedApk)
    }
}
```