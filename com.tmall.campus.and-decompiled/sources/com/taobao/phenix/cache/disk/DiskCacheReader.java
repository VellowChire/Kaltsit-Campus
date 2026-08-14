package com.taobao.phenix.cache.disk;

import com.taobao.falco.FalcoTraceX;
import com.taobao.phenix.FullTraceHelper;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.rxm.consume.Consumer;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: classes6.dex */
public class DiskCacheReader extends BaseDiskCacheProducer<EncodedImage, EncodedImage> {
    public final boolean isTTLValid(ImageRequest imageRequest) {
        return false;
    }

    public DiskCacheReader(DiskCacheSupplier diskCacheSupplier, DiskCacheKeyValueStore diskCacheKeyValueStore) {
        super(1, 0, diskCacheSupplier);
    }

    public final void createFullTrack(ImageStatistics imageStatistics) {
        Phenix.instance().getImageFlowMonitor();
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<EncodedImage, ImageRequest> consumer) {
        ImageRequest context = consumer.getContext();
        createFullTrack(consumer.getContext().getStatistics());
        if (context.isSkipCache()) {
            return false;
        }
        return doDiskCacheRead(consumer, context);
    }

    public final boolean doDiskCacheRead(Consumer<EncodedImage, ImageRequest> consumer, ImageRequest imageRequest) {
        String str;
        EncodedData cacheResult;
        boolean z;
        onConductStart(consumer);
        UnitedLog.m78571e("Phenix", "DiskCacheRead Started.", imageRequest);
        FalcoTraceX.beginSection("phenix", "disk_read " + imageRequest.getId());
        ImageUriInfo imageUriInfo = imageRequest.getImageUriInfo();
        String diskCacheKey = imageRequest.getDiskCacheKey();
        int diskCacheCatalog = imageRequest.getDiskCacheCatalog();
        int[] iArr = new int[1];
        iArr[0] = imageUriInfo.containsCdnSize() ? imageRequest.getAllowedSizeLevel() : 1;
        EncodedData cacheResult2 = getCacheResult(imageRequest, diskCacheKey, diskCacheCatalog, iArr);
        boolean z2 = cacheResult2 != null && cacheResult2.isAvailable();
        if (z2 && isTTLValid(imageRequest)) {
            try {
                System.currentTimeMillis();
                StringBuilder sb = new StringBuilder();
                sb.append(diskCacheKey);
                sb.append(diskCacheCatalog);
                throw null;
            } catch (Exception e) {
                FLog.m78599e("TTL", "ttl get error=%s", e);
            }
        }
        String path = imageRequest.getPath();
        boolean z3 = z2 && iArr[0] != 2;
        if (z2 && !z3 && Phenix.instance().isCloseHeic() && Phenix.instance().lowDeviceLevel()) {
            z2 = false;
        }
        if (z3 && imageRequest.getProgressUpdateStep() > 0) {
            consumer.onProgressUpdate(1.0f);
        }
        imageRequest.getStatistics().onDiskCacheLookedUp(z2);
        if (z2 || imageRequest.getSecondaryUriInfo() == null) {
            str = path;
            cacheResult = cacheResult2;
            z = false;
        } else {
            String path2 = imageRequest.getSecondaryUriInfo().getPath();
            String diskCacheKey2 = imageRequest.getSecondaryUriInfo().getDiskCacheKey();
            int diskCacheCatalog2 = imageRequest.getSecondaryUriInfo().getDiskCacheCatalog();
            iArr[0] = 1;
            cacheResult = getCacheResult(imageRequest, diskCacheKey2, diskCacheCatalog2, iArr);
            boolean z4 = cacheResult != null && cacheResult.isAvailable();
            if (z4) {
                imageRequest.disableSecondary();
                z = true;
            } else {
                z = false;
            }
            imageRequest.getStatistics().onDiskCacheLookedUp(z4);
            UnitedLog.m78567d("DiskCache", imageRequest, "secondary read result=%B, isLast=false, secondaryKey=%s, secondaryCatalog=%d", Boolean.valueOf(z4), diskCacheKey2, Integer.valueOf(diskCacheCatalog2));
            str = path2;
            z2 = z4;
        }
        if (imageRequest.getStatistics().mAlivfsTimeout) {
            UnitedLog.m78571e("Phenix", "DiskCacheReader Finished timeout.", imageRequest);
        } else {
            onConductFinish(consumer, z3);
            UnitedLog.m78571e("Phenix", "DiskCacheReader Finished.", imageRequest);
        }
        FalcoTraceX.endSection();
        if (z2) {
            if (z3) {
                imageRequest.getStatistics().setSize(cacheResult.length);
                imageRequest.getStatistics().mRspDeflateSize = cacheResult.length;
                FullTraceHelper.recordRspProcessStart(imageRequest.getStatistics());
            }
            EncodedImage encodedImage = new EncodedImage(cacheResult, str, iArr[0], true, imageUriInfo.getImageExtension());
            encodedImage.isSecondary = z;
            encodedImage.targetWidth = imageUriInfo.getWidth();
            encodedImage.targetHeight = imageUriInfo.getHeight();
            consumer.onNewResult(encodedImage, z3);
        }
        if (z3 || !imageRequest.isOnlyCache()) {
            return z3;
        }
        consumer.onFailure(new OnlyCacheFailedException("DiskCache"));
        return true;
    }
}
