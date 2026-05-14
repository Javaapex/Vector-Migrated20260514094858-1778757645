package com.google.android.material.appbar;

/**
 * Migrated to Java 25
 * Original location: Resources.java
 * Package: com.google.android.material.appbar
 */


import android.util.DisplayMetrics;

public class Resources {
	public Resources(AssetManager assets, DisplayMetrics metrics, Configuration config) {
		throw new UnsupportedOperationException("STUB");
	}

	public Resources(ClassLoader classLoader) {
		throw new UnsupportedOperationException("STUB");
	}

	public void setImpl(ResourcesImpl impl) {
        Objects.requireNonNull(impl, "impl cannot be null");
		throw new UnsupportedOperationException("STUB");
	}

	public CompatibilityInfo getCompatibilityInfo() {
	    throw new UnsupportedOperationException("STUB");
	}
}
