package com.taobao.uikit.extend.feature.features;

import com.taobao.phenix.bitmap.BitmapProcessor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class PhenixOptions {
    public BitmapProcessor[] bitmapProcessors;
    public int height;
    public Map<String, String> mLoaderExtras;
    public int mSwitchFlags;
    public Map<String, String> openTraceContext;
    public String priorityModuleName;
    public int thumbnailType;
    public int width;
    public boolean strictMatchCache = false;
    public int schedulePriority = 2;
    public int memoryCachePriority = 17;
    public int diskCachePriority = 17;

    public boolean isOpened(int i) {
        return (i & this.mSwitchFlags) > 0;
    }

    public PhenixOptions bitmapProcessors(BitmapProcessor... bitmapProcessorArr) {
        this.bitmapProcessors = bitmapProcessorArr;
        return this;
    }

    public PhenixOptions fuzzyMatchCache(boolean z) {
        if (z) {
            this.mSwitchFlags |= 32;
        } else {
            this.mSwitchFlags &= -33;
        }
        return this;
    }

    public PhenixOptions addLoaderExtra(String str, String str2) {
        if (this.mLoaderExtras == null) {
            this.mLoaderExtras = new ConcurrentHashMap();
        }
        this.mLoaderExtras.put(str, str2);
        return this;
    }

    public PhenixOptions setOpenTraceContext(Map<String, String> map) {
        this.openTraceContext = map;
        return this;
    }

    public PhenixOptions setStrictMatchCache(boolean z) {
        this.strictMatchCache = z;
        return this;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public boolean isStrictMatchCache() {
        return this.strictMatchCache;
    }

    public Map<String, String> getLoaderExtras() {
        if (this.mLoaderExtras == null) {
            return null;
        }
        return new HashMap(this.mLoaderExtras);
    }

    public Map<String, String> getOpenTraceContext() {
        return this.openTraceContext;
    }

    public static boolean isSame(PhenixOptions phenixOptions, PhenixOptions phenixOptions2) {
        if (phenixOptions == phenixOptions2) {
            return true;
        }
        if (phenixOptions == null || phenixOptions2 == null) {
            return false;
        }
        String str = phenixOptions.priorityModuleName;
        if (str == null && phenixOptions2.priorityModuleName != null) {
            return false;
        }
        if ((str != null && !str.equals(phenixOptions2.priorityModuleName)) || phenixOptions.thumbnailType != phenixOptions2.thumbnailType || phenixOptions.schedulePriority != phenixOptions2.schedulePriority || phenixOptions.diskCachePriority != phenixOptions2.diskCachePriority || phenixOptions.mSwitchFlags != phenixOptions2.mSwitchFlags) {
            return false;
        }
        BitmapProcessor[] bitmapProcessorArr = phenixOptions.bitmapProcessors;
        if (bitmapProcessorArr == null && phenixOptions2.bitmapProcessors != null) {
            return false;
        }
        if (bitmapProcessorArr != null) {
            BitmapProcessor[] bitmapProcessorArr2 = phenixOptions2.bitmapProcessors;
            if (bitmapProcessorArr2 == null || bitmapProcessorArr.length != bitmapProcessorArr2.length) {
                return false;
            }
            int i = 0;
            while (true) {
                BitmapProcessor[] bitmapProcessorArr3 = phenixOptions.bitmapProcessors;
                if (i >= bitmapProcessorArr3.length) {
                    break;
                }
                BitmapProcessor bitmapProcessor = bitmapProcessorArr3[i];
                BitmapProcessor bitmapProcessor2 = phenixOptions2.bitmapProcessors[i];
                if (bitmapProcessor.getClass() != bitmapProcessor2.getClass()) {
                    return false;
                }
                String id = bitmapProcessor.getId();
                String id2 = bitmapProcessor2.getId();
                if (id == null && id2 != null) {
                    return false;
                }
                if (id != null && !id.equals(id2)) {
                    return false;
                }
                i++;
            }
        }
        return true;
    }
}
