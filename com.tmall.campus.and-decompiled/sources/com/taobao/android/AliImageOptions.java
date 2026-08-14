package com.taobao.android;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class AliImageOptions {
    static final int ONLY_CACHE = 8;
    static final int PRELOAD_WITH_SMALL = 1;
    static final int SCALE_FROM_LARGE = 2;
    static final int SKIP_CACHE = 4;
    static final int USE_ORIGIN_IF_THUMB_NOT_EXIST = 16;
    AliBitmapProcessor[] bitmapProcessors;
    Map<String, String> mLoaderExtras;
    int mSwitchFlags;
    Map<String, String> openTraceContext;
    String priorityModuleName;
    int thumbnailType;

    public boolean isOpened(int flag) {
        return (flag & this.mSwitchFlags) > 0;
    }

    public AliImageOptions priorityModuleName(String priorityModuleName) {
        this.priorityModuleName = priorityModuleName;
        return this;
    }

    public AliImageOptions asThumbnail(int thumbType, boolean useOriginIfThumbNotExist) {
        this.thumbnailType = thumbType;
        if (useOriginIfThumbNotExist) {
            this.mSwitchFlags |= 16;
        } else {
            this.mSwitchFlags &= -17;
        }
        return this;
    }

    public AliImageOptions bitmapProcessors(AliBitmapProcessor... bitmapProcessors) {
        this.bitmapProcessors = bitmapProcessors;
        return this;
    }

    public AliImageOptions preloadWithSmall(boolean preload) {
        if (preload) {
            this.mSwitchFlags |= 1;
        } else {
            this.mSwitchFlags &= -2;
        }
        return this;
    }

    public AliImageOptions scaleFromLarge(boolean scale) {
        if (scale) {
            this.mSwitchFlags |= 2;
        } else {
            this.mSwitchFlags &= -3;
        }
        return this;
    }

    public AliImageOptions skipCache(boolean skip) {
        if (skip) {
            this.mSwitchFlags |= 4;
        } else {
            this.mSwitchFlags &= -5;
        }
        return this;
    }

    public AliImageOptions onlyCache(boolean only) {
        if (only) {
            this.mSwitchFlags |= 8;
        } else {
            this.mSwitchFlags &= -9;
        }
        return this;
    }

    public AliImageOptions addLoaderExtra(String key, String value) {
        if (this.mLoaderExtras == null) {
            this.mLoaderExtras = new ConcurrentHashMap();
        }
        this.mLoaderExtras.put(key, value);
        return this;
    }

    public AliImageOptions setOpenTraceContext(Map<String, String> openTraceContext) {
        this.openTraceContext = openTraceContext;
        return this;
    }
}
