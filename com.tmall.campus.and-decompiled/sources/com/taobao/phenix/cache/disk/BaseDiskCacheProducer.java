package com.taobao.phenix.cache.disk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.phenix.common.BizConstant;
import com.taobao.phenix.common.SizeUtil;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.produce.BaseChainProducer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseDiskCacheProducer<OUT, NEXT_OUT extends Releasable> extends BaseChainProducer<OUT, NEXT_OUT, ImageRequest> {
    public final DiskCacheSupplier mDiskCacheSupplier;

    public BaseDiskCacheProducer(int i, int i2, DiskCacheSupplier diskCacheSupplier) {
        super(i, i2);
        this.mDiskCacheSupplier = diskCacheSupplier;
    }

    public DiskCache getPriorityDiskCache(int i) {
        DiskCache diskCache = this.mDiskCacheSupplier.get(i);
        return diskCache == null ? this.mDiskCacheSupplier.get(17) : diskCache;
    }

    public int[] getBestLevelAndCatalog(int[] iArr, int i) {
        int splitWidth = SizeUtil.getSplitWidth(i);
        int splitHeight = SizeUtil.getSplitHeight(i);
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        int i5 = 2;
        while (true) {
            if (i4 >= length) {
                break;
            }
            int i6 = iArr[i4];
            int splitWidth2 = SizeUtil.getSplitWidth(i6) - splitWidth;
            int splitHeight2 = SizeUtil.getSplitHeight(i6) - splitHeight;
            int iAbs = Math.abs(splitWidth2) + Math.abs(splitHeight2);
            if (iAbs == 0) {
                i5 = 1;
                i2 = i6;
                break;
            }
            if (i5 == 2 && splitWidth2 > 0 && splitHeight2 > 0) {
                i2 = i6;
                i3 = iAbs;
                i5 = 4;
            } else if ((i5 != 4 || (splitWidth2 >= 0 && splitHeight2 >= 0)) && iAbs < i3) {
                i2 = i6;
                i3 = iAbs;
            }
            i4++;
        }
        return new int[]{i5, i2};
    }

    public EncodedData getCacheResult(@NonNull ImageRequest imageRequest, String str, int i, int[] iArr) {
        byte[] bArr;
        ResponseData cacheResponse = getCacheResponse(imageRequest.getDiskCachePriority(), str, i, iArr);
        EncodedData encodedDataTransformFrom = null;
        if (cacheResponse != null) {
            try {
                return EncodedData.transformFrom(cacheResponse, null);
            } catch (Exception e) {
                UnitedLog.m78570e("DiskCache", imageRequest, "transform data from response[type:%d] error=%s", Integer.valueOf(cacheResponse.type), e);
                return null;
            }
        }
        if (!Phenix.instance().supportIndependentCache() || imageRequest.getDiskCachePriority() == imageRequest.getLastDiskCachePriority()) {
            return null;
        }
        for (String str2 : BizConstant.INDEPENDENT_STORAGE_BIZS) {
            if (TextUtils.equals(imageRequest.getStatistics().mBizId, str2)) {
                ResponseData cacheResponse2 = getCacheResponse(imageRequest.getLastDiskCachePriority(), str, i, iArr);
                if (cacheResponse2 == null) {
                    return null;
                }
                try {
                    encodedDataTransformFrom = EncodedData.transformFrom(cacheResponse2, null);
                    if (encodedDataTransformFrom != null && (bArr = encodedDataTransformFrom.bytes) != null && bArr.length > 0) {
                        try {
                            DiskCache priorityDiskCache = getPriorityDiskCache(imageRequest.getDiskCachePriority());
                            if (priorityDiskCache.open(Phenix.instance().applicationContext())) {
                                UnitedLog.m78570e("DiskCache", imageRequest, "reWrite stream cacheData to disk biz=%s", imageRequest.getStatistics().mBizId);
                                priorityDiskCache.put(imageRequest.getDiskCacheKey(), imageRequest.getDiskCacheCatalog(), encodedDataTransformFrom.bytes, encodedDataTransformFrom.offset, encodedDataTransformFrom.length);
                            }
                        } catch (Throwable th) {
                            UnitedLog.m78570e("DiskCache", imageRequest, "reWrite cacheData to disk failed error=%s", th);
                        }
                    }
                    return encodedDataTransformFrom;
                } catch (Exception e2) {
                    UnitedLog.m78570e("DiskCache", imageRequest, "transform data from response[type:%d] error=%s", Integer.valueOf(cacheResponse2.type), e2);
                    return encodedDataTransformFrom;
                }
            }
        }
        return null;
    }

    public final ResponseData getCacheResponse(int i, String str, int i2, int[] iArr) {
        int i3;
        DiskCache priorityDiskCache = getPriorityDiskCache(i);
        if (priorityDiskCache.open(Phenix.instance().applicationContext())) {
            if (!priorityDiskCache.isSupportCatalogs() || (i3 = iArr[0]) == 1) {
                return priorityDiskCache.get(str, i2);
            }
            int[] catalogs = priorityDiskCache.getCatalogs(str);
            if (catalogs != null && catalogs.length > 0) {
                int[] bestLevelAndCatalog = getBestLevelAndCatalog(catalogs, i2);
                int i4 = bestLevelAndCatalog[0];
                if (!ImageRequest.isAllowedSizeLevel(i3, i4)) {
                    return null;
                }
                iArr[0] = i4;
                UnitedLog.m78568d("DiskCache", "find best size level=%d, actual=%d, target=%d, key=%s", Integer.valueOf(i4), Integer.valueOf(SizeUtil.getSplitWidth(bestLevelAndCatalog[1])), Integer.valueOf(SizeUtil.getSplitWidth(i2)), str);
                return priorityDiskCache.get(str, bestLevelAndCatalog[1]);
            }
            UnitedLog.m78568d("DiskCache", "find catalogs failed, key=%s", str);
            return null;
        }
        UnitedLog.m78579w("DiskCache", "%s open failed in DiskCacheReader", priorityDiskCache);
        return null;
    }

    public int writeImage(ImageRequest imageRequest, EncodedImage encodedImage, boolean z) {
        int i;
        if (!encodedImage.isAvailable()) {
            UnitedLog.m78567d("DiskCache", imageRequest, "write skipped, because encode data not available, key=%s, catalog=%d", imageRequest.getDiskCacheKey(), Integer.valueOf(imageRequest.getDiskCacheCatalog()));
            i = 1;
        } else if (encodedImage.notNeedCache()) {
            UnitedLog.m78567d("DiskCache", imageRequest, "write skipped, because encode data not need to be cached(fromDisk=%b, fromScale=%b), key=%s, catalog=%d", Boolean.valueOf(encodedImage.fromDisk), Boolean.valueOf(encodedImage.fromScale), imageRequest.getDiskCacheKey(), Integer.valueOf(imageRequest.getDiskCacheCatalog()));
            i = 2;
        } else {
            DiskCache priorityDiskCache = getPriorityDiskCache(imageRequest.getDiskCachePriority());
            if (priorityDiskCache.open(Phenix.instance().applicationContext())) {
                boolean zPut = priorityDiskCache.put(imageRequest.getDiskCacheKey(), imageRequest.getDiskCacheCatalog(), encodedImage.bytes, encodedImage.offset, encodedImage.length);
                int i2 = !zPut ? 4 : 0;
                UnitedLog.m78567d("DiskCache", imageRequest, "write result=%B，priority=%d, key=%s, catalog=%d", Boolean.valueOf(zPut), Integer.valueOf(imageRequest.getDiskCachePriority()), imageRequest.getDiskCacheKey(), Integer.valueOf(imageRequest.getDiskCacheCatalog()));
                i = i2;
            } else {
                UnitedLog.m78579w("DiskCache", "%s open failed in DiskCacheWriter", priorityDiskCache);
                i = 3;
            }
        }
        if (z) {
            encodedImage.release();
        }
        return i;
    }
}
