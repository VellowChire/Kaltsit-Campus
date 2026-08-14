package com.taobao.phenix.cache.disk;

import android.text.TextUtils;
import com.taobao.falco.FalcoTraceX;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.DecodedImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.tcommon.log.FLog;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes6.dex */
public class DiskCacheWriter extends BaseDiskCacheProducer<DecodedImage, DecodedImage> {
    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<DecodedImage, ImageRequest> consumer) {
        return false;
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<DecodedImage, ImageRequest>) consumer, z, (DecodedImage) releasable);
    }

    public DiskCacheWriter(DiskCacheSupplier diskCacheSupplier, DiskCacheKeyValueStore diskCacheKeyValueStore) {
        super(0, 2, diskCacheSupplier);
    }

    public void consumeNewResult(Consumer<DecodedImage, ImageRequest> consumer, boolean z, DecodedImage decodedImage) {
        UnitedLog.m78571e("Phenix", "DiskCache Writer Started.", consumer.getContext());
        consumer.onNewResult(decodedImage, z);
        Map<String, String> loaderExtras = consumer.getContext().getLoaderExtras();
        if (Phenix.instance().imageGrayTraffic() && loaderExtras != null && loaderExtras.size() > 0 && HttpHeaderConstant.NO_CACHE.equals(loaderExtras.get("Cache-Control"))) {
            UnitedLog.m78571e("Phenix", "skip DiskCache Writer.", consumer.getContext());
            return;
        }
        if (decodedImage == null || decodedImage.getEncodedImage() == null) {
            UnitedLog.m78571e("Phenix", "skip DiskCache Writer. getEncodedImage invalid", consumer.getContext());
            return;
        }
        FalcoTraceX.beginSection("phenix", "disk_write " + consumer.getContext().getId());
        writeImage(consumer.getContext(), decodedImage.getEncodedImage(), true);
        if (isTTLValid(consumer.getContext())) {
            try {
                System.currentTimeMillis();
                String str = loaderExtras != null ? loaderExtras.get("max-age") : "";
                if (!TextUtils.isEmpty(str) && TextUtils.isDigitsOnly(str)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(consumer.getContext().getDiskCacheKey());
                    sb.append(consumer.getContext().getDiskCacheCatalog());
                    Long.valueOf(str).longValue();
                    throw null;
                }
                UnitedLog.m78571e("Phenix", "DiskCache Writer Put TTL Time", consumer.getContext());
            } catch (Exception e) {
                FLog.m78599e("TTL", "ttl put error=%s", e);
            }
        }
        FalcoTraceX.endSection();
        UnitedLog.m78571e("Phenix", "DiskCache Writer Ended.", consumer.getContext());
    }

    private boolean isTTLValid(ImageRequest imageRequest) {
        imageRequest.getLoaderExtras();
        return false;
    }
}
