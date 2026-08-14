package com.taobao.phenix.bitmap;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.taobao.pexode.PexodeResult;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.DecodedImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.manager.CacheManager;
import com.taobao.phenix.manager.HomePageCacheManager;
import com.taobao.phenix.manager.TradeCacheManager;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;

/* JADX INFO: loaded from: classes6.dex */
public class CacheProcessProducer extends BaseChainProducer<DecodedImage, DecodedImage, ImageRequest> {
    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<DecodedImage, ImageRequest>) consumer, z, (DecodedImage) releasable);
    }

    public CacheProcessProducer() {
        super(1, 2);
    }

    public void consumeNewResult(Consumer<DecodedImage, ImageRequest> consumer, boolean z, DecodedImage decodedImage) {
        consumer.onNewResult(decodedImage, z);
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<DecodedImage, ImageRequest> consumer) {
        Bitmap bitmapFromCache;
        if (!Phenix.instance().readDecodedCache()) {
            UnitedLog.m78571e("Phenix", "CacheProcessProducer conductResult. skip read decoded cache", consumer.getContext());
            return false;
        }
        ImageRequest context = consumer.getContext();
        String memoryCacheKey = context.getMemoryCacheKey();
        String str = context.getStatistics().mBizId;
        String moduleName = consumer.getContext().getModuleName();
        if (Phenix.instance().readDecodedCacheForCards() && "32001".equals(str)) {
            bitmapFromCache = TradeCacheManager.getInstance().getBitmapFromCache(str, memoryCacheKey);
        } else if (Phenix.instance().optHomeDecodeCache()) {
            bitmapFromCache = HomePageCacheManager.getInstance().getBitmapFromCache(consumer.getContext().getSceneName(), context.getMemoryCacheKey());
            if (bitmapFromCache != null) {
                UnitedLog.m78572e("Phenix", "CacheProcessorProducer hit local cache from HomePageCacheManager " + context.getSceneName() + ", " + context.getMemoryCacheKey(), context, true);
            }
        } else {
            bitmapFromCache = CacheManager.getInstance().getBitmapFromCache(moduleName, memoryCacheKey);
            if (bitmapFromCache != null) {
                UnitedLog.m78572e("Phenix", "CacheProcessorProducer hit local cache from CacheManager " + moduleName + ", " + context.getMemoryCacheKey(), context, true);
            }
        }
        if (bitmapFromCache == null) {
            return false;
        }
        if (bitmapFromCache.isRecycled()) {
            UnitedLog.m78572e("Phenix", "CacheProcessorProducer bitmap is recycle " + context.getSceneName() + ", " + context.getMemoryCacheKey(), context, true);
            return false;
        }
        DecodedImage decodedImage = new DecodedImage(null, PexodeResult.wrap(bitmapFromCache).bitmap);
        context.getStatistics().fromType(ImageStatistics.FromType.FROM_FAST_DISK_CACHE);
        createFullTrack(consumer);
        consumer.onNewResult(decodedImage, true);
        if (Phenix.instance().readDecodedCacheForCards() && TextUtils.equals("32001", context.getStatistics().mBizId)) {
            TradeCacheManager.getInstance().saveBitmapToCache(str, context.getMemoryCacheKey(), bitmapFromCache);
        } else if (!Phenix.instance().optHomeDecodeCache()) {
            CacheManager.getInstance().saveBitmapToCache(moduleName, context.getMemoryCacheKey(), bitmapFromCache);
        }
        return true;
    }

    private void createFullTrack(Consumer<DecodedImage, ImageRequest> consumer) {
        Phenix.instance().getImageFlowMonitor();
    }
}
