package com.taobao.phenix.request;

import android.text.TextUtils;
import com.taobao.phenix.cache.CacheKeyInspector;
import com.taobao.phenix.common.SizeUtil;
import com.taobao.phenix.intf.Phenix;

/* JADX INFO: loaded from: classes6.dex */
public class ImageUriInfo {
    public static final int[] LEVEL_MODEL_SIZES = {10, 30, 60, 100, 200, 300, 500, 800, 1100, 1500};
    public int mBaseCacheCatalog;
    public String mDiskCacheKey;
    public String mFuzzyMemoryCacheKey;
    public int mMaxViewHeight;
    public int mMaxViewWidth;
    public String mMemoryCacheKey;
    public String mMemoryCacheKeySuffix;
    public String mRequestPath;
    public final SchemeInfo mSchemeInfo;
    public boolean mStrictMatchCache = false;
    public int mViewSize;

    public CacheKeyInspector getCacheKeyInspector() {
        return null;
    }

    public ImageUriInfo(String str, CacheKeyInspector cacheKeyInspector) {
        this.mViewSize = 0;
        this.mRequestPath = str;
        if (str == null) {
            this.mSchemeInfo = new SchemeInfo(1);
            return;
        }
        SchemeInfo schemeInfo = SchemeInfo.parse(str);
        this.mSchemeInfo = schemeInfo;
        if (schemeInfo.isNetworkUri() && schemeInfo.isCdnSize) {
            this.mBaseCacheCatalog = SizeUtil.mergeWH(schemeInfo.width, schemeInfo.height);
            this.mViewSize = schemeInfo.width;
        }
    }

    public void strictMatchCache(boolean z) {
        this.mStrictMatchCache = z;
    }

    public void setMaxViewSize(int i, int i2) {
        this.mMaxViewWidth = i;
        this.mMaxViewHeight = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int findBestLevel(int i) {
        int length = LEVEL_MODEL_SIZES.length;
        int i2 = length / 2;
        byte b = -1;
        while (i2 >= 0 && i2 < length) {
            int i3 = LEVEL_MODEL_SIZES[i2];
            if (i > i3) {
                if (b >= 0) {
                    if (b == 2) {
                        break;
                    }
                } else {
                    b = 1;
                }
                i2++;
            } else {
                if (i >= i3) {
                    break;
                }
                if (b >= 0) {
                    if (b == 1) {
                        break;
                    }
                } else {
                    b = 2;
                }
                i2--;
            }
        }
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= length) {
            i2 = length - 1;
        } else if (b == 1) {
            int[] iArr = LEVEL_MODEL_SIZES;
            if (i <= (iArr[i2 - 1] + iArr[i2]) / 2) {
                i2--;
            } else if (b == 2) {
                int[] iArr2 = LEVEL_MODEL_SIZES;
                int i4 = i2 + 1;
                if (i > (iArr2[i2] + iArr2[i4]) / 2) {
                    i2 = i4;
                }
            }
        }
        return LEVEL_MODEL_SIZES[i2];
    }

    public void addMemoryCacheKeySuffix(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mMemoryCacheKeySuffix == null) {
            this.mMemoryCacheKeySuffix = str;
            return;
        }
        this.mMemoryCacheKeySuffix += str;
    }

    public String getMemoryCacheKey() {
        StringBuilder sb;
        int i;
        if (this.mMemoryCacheKey == null) {
            String str = this.mSchemeInfo.baseName;
            if (str != null) {
                sb = new StringBuilder(str);
            } else {
                sb = new StringBuilder();
            }
            if (getBlur() > 0) {
                sb.append("b");
                sb.append(getBlur());
            }
            if (this.mStrictMatchCache || !Phenix.instance().isOptMemCacheStrategy()) {
                sb.append(SizeUtil.mergeWH(findBestLevel(this.mMaxViewWidth), findBestLevel(this.mMaxViewHeight)));
                int i2 = this.mBaseCacheCatalog;
                if (i2 != 0) {
                    sb.append(i2);
                }
            } else {
                int i3 = this.mBaseCacheCatalog;
                if (i3 == 0 && ((i = this.mMaxViewWidth) != 0 || this.mMaxViewHeight != 0)) {
                    sb.append(SizeUtil.mergeWH(findBestLevel(i), findBestLevel(this.mMaxViewHeight)));
                } else {
                    sb.append(i3);
                }
            }
            String string = sb.toString();
            this.mMemoryCacheKey = string;
            if (string != null && this.mMemoryCacheKeySuffix != null) {
                this.mMemoryCacheKey += this.mMemoryCacheKeySuffix;
            }
        }
        return this.mMemoryCacheKey;
    }

    public String getFuzzyMemoryCacheKey() {
        StringBuilder sb;
        if (this.mFuzzyMemoryCacheKey == null) {
            String str = this.mSchemeInfo.fileName;
            if (str != null) {
                sb = new StringBuilder(str);
            } else {
                sb = new StringBuilder();
            }
            this.mFuzzyMemoryCacheKey = sb.toString();
        }
        return this.mFuzzyMemoryCacheKey;
    }

    public String getDiskCacheKey() {
        StringBuilder sb;
        if (this.mDiskCacheKey == null) {
            String str = this.mSchemeInfo.baseName;
            if (str != null) {
                sb = new StringBuilder(str);
            } else {
                sb = new StringBuilder();
            }
            if (getBlur() > 0) {
                sb.append("b");
                sb.append(getBlur());
            }
            sb.append(this.mSchemeInfo.extension);
            this.mDiskCacheKey = sb.toString();
        }
        return this.mDiskCacheKey;
    }

    public int getDiskCacheCatalog() {
        return this.mBaseCacheCatalog;
    }

    public int getViewSize() {
        return this.mViewSize;
    }

    public boolean hasMemorySuffix() {
        return !TextUtils.isEmpty(this.mMemoryCacheKeySuffix) || (!TextUtils.isEmpty(this.mRequestPath) && (this.mRequestPath.indexOf("#") > 0 || this.mRequestPath.indexOf("?") > 0));
    }

    public boolean containsCdnSize() {
        return this.mSchemeInfo.isCdnSize;
    }

    public String getPath() {
        return this.mRequestPath;
    }

    public boolean isLocalUri() {
        return this.mSchemeInfo.isLocalUri();
    }

    public SchemeInfo getSchemeInfo() {
        return this.mSchemeInfo;
    }

    public int getWidth() {
        return this.mSchemeInfo.width;
    }

    public int getHeight() {
        return this.mSchemeInfo.height;
    }

    public String getImageExtension() {
        return this.mSchemeInfo.extension;
    }

    public int getBlur() {
        return this.mSchemeInfo.blur;
    }

    public String toString() {
        return "path: " + this.mRequestPath + "\nscheme info: " + this.mSchemeInfo + "\nbase cache catalog: " + getDiskCacheCatalog() + "\nmemory cache key: " + getMemoryCacheKey() + "\ndisk cache key: " + getDiskCacheKey() + "\ndisk cache catalog: " + getDiskCacheCatalog();
    }
}
