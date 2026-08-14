package com.taobao.phenix.cache.memory;

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.falco.FalcoTraceX;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.phenix.FullTraceHelper;
import com.taobao.phenix.bitmap.BitmapPool;
import com.taobao.phenix.cache.LruCache;
import com.taobao.phenix.cache.memory.StaticCachedImage;
import com.taobao.phenix.common.BizConstant;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.DecodedImage;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.manager.HomeUrlCacheManager;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;
import com.taobao.tcommon.core.Preconditions;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class MemoryCacheProducer extends BaseChainProducer<PassableBitmapDrawable, DecodedImage, ImageRequest> {
    public static final StaticCachedImage.StaticImageRecycleListener STATIC_IMAGE_RECYCLE_LISTENER = new StaticCachedImage.StaticImageRecycleListener() { // from class: com.taobao.phenix.cache.memory.MemoryCacheProducer.1
        @Override // com.taobao.phenix.cache.memory.StaticCachedImage.StaticImageRecycleListener
        public void recycle(StaticCachedImage staticCachedImage) {
            BitmapPool bitmapPoolBuild = Phenix.instance().bitmapPoolBuilder().build();
            if (bitmapPoolBuild != null) {
                bitmapPoolBuild.putIntoPool(staticCachedImage);
            }
        }
    };
    public final LimitedQueue<String> mHistoryCacheKey;
    public final LimitedConcurrentHashMap<String, Integer> mHistoryViewSize;
    public final LruCache<String, CachedRootImage> mMemoryCache;

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<PassableBitmapDrawable, ImageRequest>) consumer, z, (DecodedImage) releasable);
    }

    public MemoryCacheProducer(LruCache<String, CachedRootImage> lruCache) {
        super(1, 1);
        Preconditions.checkNotNull(lruCache);
        this.mMemoryCache = lruCache;
        this.mHistoryCacheKey = Phenix.instance().getLastedCacheKeyQueue();
        this.mHistoryViewSize = new LimitedConcurrentHashMap<>(1024);
    }

    public static PassableBitmapDrawable newDrawableWithRootImage(CachedRootImage cachedRootImage, boolean z) {
        return cachedRootImage.newImageDrawableWith(z, Phenix.instance().applicationContext() != null ? Phenix.instance().applicationContext().getResources() : null);
    }

    public static PassableBitmapDrawable getFilteredCache(LruCache<String, CachedRootImage> lruCache, String str, boolean z) {
        CachedRootImage cachedRootImage = lruCache.get(str);
        if (cachedRootImage == null) {
            return null;
        }
        PassableBitmapDrawable passableBitmapDrawableNewDrawableWithRootImage = newDrawableWithRootImage(cachedRootImage, z);
        if (passableBitmapDrawableNewDrawableWithRootImage != null) {
            passableBitmapDrawableNewDrawableWithRootImage.fromMemory(true);
            Bitmap bitmap = passableBitmapDrawableNewDrawableWithRootImage.getBitmap();
            if (bitmap != null && bitmap.isRecycled()) {
                lruCache.remove(str);
                return null;
            }
        }
        return passableBitmapDrawableNewDrawableWithRootImage;
    }

    public static PassableBitmapDrawable getFilteredCacheFuzzy(LruCache<String, CachedRootImage> lruCache, String str, boolean z) {
        CachedRootImage cachedRootImage = lruCache.get(str);
        if (cachedRootImage == null) {
            return null;
        }
        PassableBitmapDrawable passableBitmapDrawableNewDrawableWithRootImage = newDrawableWithRootImage(cachedRootImage, z);
        if (passableBitmapDrawableNewDrawableWithRootImage != null) {
            passableBitmapDrawableNewDrawableWithRootImage.fromMemory(true);
            Bitmap bitmap = passableBitmapDrawableNewDrawableWithRootImage.getBitmap();
            if (bitmap != null && bitmap.isRecycled()) {
                lruCache.remove(str);
                return null;
            }
        }
        return passableBitmapDrawableNewDrawableWithRootImage;
    }

    private void createFullTrack(Consumer<PassableBitmapDrawable, ImageRequest> consumer) {
        Phenix.instance().getImageFlowMonitor();
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<PassableBitmapDrawable, ImageRequest> consumer) {
        Integer num;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImageRequest context = consumer.getContext();
        FalcoTraceX.beginSection("phenix", "mem_read " + context.getId());
        FullTraceHelper.recordReqProcessStart(context.getStatistics());
        if (consumer.getContext().isSkipCache() || consumer.getContext().isSkipMemCache()) {
            FalcoTraceX.endSection();
            return false;
        }
        onConductStart(consumer);
        String memoryCacheKey = context.getMemoryCacheKey();
        boolean zIsReleasableDrawableSpecified = context.isReleasableDrawableSpecified();
        boolean z = TextUtils.equals(context.getStatistics().mBizId, "10086") || TextUtils.equals(context.getStatistics().mBizId, "51");
        PassableBitmapDrawable filteredCache = getFilteredCache(this.mMemoryCache, memoryCacheKey, zIsReleasableDrawableSpecified);
        if (z && filteredCache != null) {
            try {
                filteredCache.getBitmap();
            } catch (Throwable unused) {
            }
        }
        boolean z2 = filteredCache != null;
        boolean zIsFuzzyMatchCache = context.isFuzzyMatchCache();
        if (!z2 && !zIsFuzzyMatchCache) {
            String[] strArr = BizConstant.WHITE_LIST_FUZZY_CACHE;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (TextUtils.equals(context.getStatistics().mBizId, strArr[i])) {
                    zIsFuzzyMatchCache = true;
                    break;
                }
                i++;
            }
        }
        if (!z2 && Phenix.instance().isGlobalFuzzyMatchCacheEnable() && zIsFuzzyMatchCache) {
            String fuzzyMemoryCacheKey = context.getFuzzyMemoryCacheKey();
            if (!TextUtils.isEmpty(fuzzyMemoryCacheKey)) {
                Iterator<String> it = this.mHistoryCacheKey.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String next = it.next();
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(fuzzyMemoryCacheKey) && next.contains(fuzzyMemoryCacheKey)) {
                        filteredCache = getFilteredCacheFuzzy(this.mMemoryCache, next, zIsReleasableDrawableSpecified);
                        if (filteredCache != null) {
                            if (Phenix.instance().isOptMemCacheStrategy() && !context.isStrictMatchCache() && !context.hasMemorySuffix() && (num = this.mHistoryViewSize.get(next)) != null && (num.intValue() == 0 || (context.getViewSize() != 0 && (num.intValue() >= context.getViewSize() || context.getViewSize() - num.intValue() <= 60)))) {
                                z2 = true;
                            }
                            if (context.isFuzzyMatchCache() || z2) {
                                context.getStatistics().onFuzzyMatchCacheHit(true);
                            }
                        }
                    }
                }
                if (!z2 && !context.isFuzzyMatchCache()) {
                    filteredCache = null;
                }
            }
        }
        if (!z2 && filteredCache == null && context.getSecondaryUriInfo() != null) {
            filteredCache = getFilteredCache(this.mMemoryCache, context.getSecondaryUriInfo().getMemoryCacheKey(), zIsReleasableDrawableSpecified);
            if (filteredCache != null) {
                filteredCache.fromSecondary(true);
                context.disableSecondary();
            }
        }
        if (z2) {
            createFullTrack(consumer);
        }
        onConductFinish(consumer, z2);
        if (filteredCache != null) {
            consumer.onNewResult(filteredCache, z2);
            context.getStatistics().onMemCacheLookedUp(true);
        } else {
            context.getStatistics().onMemCacheLookedUp(false);
        }
        FalcoTraceX.endSection();
        if (!z2 && filteredCache == null && context.isMemoryOnly()) {
            consumer.onFailure(new MemOnlyFailedException());
            createFullTrack(consumer);
            return true;
        }
        UnitedLog.m78572e("Phenix", "End, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), context, true);
        return z2;
    }

    public static CachedRootImage newCachedRootImage(ImageRequest imageRequest, DecodedImage decodedImage, StaticCachedImage.StaticImageRecycleListener staticImageRecycleListener) {
        ImageUriInfo imageUriInfo = imageRequest.getImageUriInfo();
        if (decodedImage.isStaticBitmap()) {
            return new StaticCachedImage(decodedImage.getBitmap(), decodedImage.getBitmapPadding(), imageUriInfo.getMemoryCacheKey(), imageUriInfo.getDiskCacheKey(), imageUriInfo.getDiskCacheCatalog(), imageRequest.getDiskCachePriority()).setStaticImageRecycleListener(staticImageRecycleListener);
        }
        decodedImage.getAnimatedImage();
        return new AnimatedCachedImage(null, imageUriInfo.getMemoryCacheKey(), imageUriInfo.getDiskCacheKey(), imageUriInfo.getDiskCacheCatalog(), imageRequest.getDiskCachePriority());
    }

    public void consumeNewResult(Consumer<PassableBitmapDrawable, ImageRequest> consumer, boolean z, DecodedImage decodedImage) {
        CachedRootImage cachedRootImageNewCachedRootImage;
        Bitmap bitmap;
        ImageRequest context = consumer.getContext();
        FalcoTraceX.beginSection("phenix", "mem_write " + context.getId());
        boolean zIsReleasableDrawableSpecified = context.isReleasableDrawableSpecified();
        String memoryCacheKey = context.getMemoryCacheKey();
        CachedRootImage cachedRootImage = null;
        PassableBitmapDrawable filteredCache = context.isSkipCache() ? null : getFilteredCache(this.mMemoryCache, memoryCacheKey, zIsReleasableDrawableSpecified);
        boolean z2 = filteredCache == null;
        MimeType mimeType = decodedImage.getEncodedImage() != null ? decodedImage.getEncodedImage().getMimeType() : null;
        if (z2) {
            if (Phenix.NO_USE_WEBP_FORMAT && Build.VERSION.SDK_INT == 28 && mimeType != null && (mimeType.isSame(DefaultMimeTypes.WEBP) || mimeType.isSame(DefaultMimeTypes.WEBP_A))) {
                cachedRootImageNewCachedRootImage = newCachedRootImage(context, decodedImage, null);
            } else {
                cachedRootImageNewCachedRootImage = newCachedRootImage(context, decodedImage, STATIC_IMAGE_RECYCLE_LISTENER);
            }
            cachedRootImage = cachedRootImageNewCachedRootImage;
            filteredCache = newDrawableWithRootImage(cachedRootImage, zIsReleasableDrawableSpecified);
            boolean z3 = context.isMultiplexPipeline() && z && decodedImage.needCached();
            if (!z3 && decodedImage.skipCache()) {
                filteredCache.needRefresh(true);
            }
            z = (!z3 || !context.isAccessHighQuality() || (bitmap = filteredCache.getBitmap()) == null || bitmap.getAllocationByteCount() <= 19360000) ? z3 : false;
            EncodedImage encodedImage = decodedImage.getEncodedImage();
            if (encodedImage != null) {
                filteredCache.fromDisk(encodedImage.fromDisk);
                filteredCache.fromSecondary(encodedImage.isSecondary);
                if (!z) {
                    encodedImage.release();
                }
            }
        } else {
            context.isMultiplexPipeline();
        }
        context.setWorkThreadEndTime(System.currentTimeMillis());
        FullTraceHelper.recordRspCbDispatch(context.getStatistics());
        long jCurrentTimeMillis = System.currentTimeMillis();
        FalcoTraceX.endSection();
        consumer.onNewResult(filteredCache, z);
        UnitedLog.m78572e("Phenix", "Dispatch Image to UI Thread finish. duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), context, true);
        if (!z) {
            if (z2 && z) {
                decodedImage.needCached();
                return;
            }
            return;
        }
        try {
            if (TextUtils.equals(context.getStatistics().mBizId, "10086") || TextUtils.equals(context.getStatistics().mBizId, "51")) {
                decodedImage.getBitmap();
            }
        } catch (Throwable unused) {
        }
        this.mMemoryCache.put(context.getMemoryCachePriority(), memoryCacheKey, cachedRootImage);
        this.mHistoryCacheKey.add(memoryCacheKey);
        if (!context.hasMemorySuffix()) {
            this.mHistoryViewSize.put(memoryCacheKey, Integer.valueOf(context.getViewSize()));
        }
        if (Phenix.instance().isOptHomeCdnCache() && TextUtils.equals("homepage-ads", context.getModuleName()) && !context.hasMemorySuffix()) {
            String oriUrlFromExtras = getOriUrlFromExtras(context.getStatistics().getExtras());
            if (TextUtils.isEmpty(oriUrlFromExtras) || TextUtils.isEmpty(context.getPath()) || !TextUtils.isEmpty(HomeUrlCacheManager.getInstance().get(oriUrlFromExtras))) {
                return;
            }
            HomeUrlCacheManager.getInstance().put(oriUrlFromExtras, context.getPath());
        }
    }

    public final String getOriUrlFromExtras(Map<String, String> map) {
        String str;
        return (map == null || (str = map.get("origin_url")) == null) ? "" : str;
    }
}
