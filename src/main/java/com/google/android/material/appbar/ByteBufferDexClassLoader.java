package com.google.android.material.appbar;

/**
 * Migrated to Java 25
 * Original location: ByteBufferDexClassLoader.java
 * Package: com.google.android.material.appbar
 */


import java.nio.ByteBuffer;

import dalvik.system.BaseDexClassLoader;

public class ByteBufferDexClassLoader extends BaseDexClassLoader {

    public ByteBufferDexClassLoader(ByteBuffer[] dexFiles, ClassLoader parent) {
        super(dexFiles, parent);
    }

    public ByteBufferDexClassLoader(ByteBuffer[] dexFiles, String librarySearchPath, ClassLoader parent) {
        super(dexFiles, librarySearchPath, parent);
    }

    public String getLdLibraryPath() {
        return super.getLdLibraryPath();
    }
}
