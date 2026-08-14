package com.taobao.phenix.intf;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import com.taobao.phenix.builder.BitmapPoolBuilder;
import com.taobao.phenix.builder.BytesPoolBuilder;
import com.taobao.phenix.builder.ChainBuilders;
import com.taobao.phenix.builder.DiskCacheBuilder;
import com.taobao.phenix.builder.DiskCacheKVBuilder;
import com.taobao.phenix.builder.FileLoaderBuilder;
import com.taobao.phenix.builder.HttpLoaderBuilder;
import com.taobao.phenix.builder.MemCacheBuilder;
import com.taobao.phenix.builder.SchedulerBuilder;
import com.taobao.phenix.cache.CacheKeyInspector;
import com.taobao.phenix.cache.disk.DiskCache;
import com.taobao.phenix.cache.memory.LimitedQueue;
import com.taobao.phenix.cache.memory.MemoryCacheProducer;
import com.taobao.phenix.chain.ImageDecodingListener;
import com.taobao.phenix.chain.NormalChainProducerSupplier;
import com.taobao.phenix.common.SizeUtil;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.decode.EncodedDataInspector;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.loader.LocalSchemeHandler;
import com.taobao.phenix.request.ImageFlowMonitor;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.phenix.strategy.ModuleStrategy;
import com.taobao.phenix.strategy.ModuleStrategySupplier;
import com.taobao.rxm.schedule.SchedulerSupplier;
import com.taobao.tcommon.core.Preconditions;
import com.taobao.tcommon.core.RuntimeUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class Phenix implements ChainBuilders {
    public static boolean NO_USE_WEBP_FORMAT = false;
    public static volatile Phenix sPhenix;
    public Context mContext;
    public boolean mEnableGenericTypeCheck;
    public List<LocalSchemeHandler> mExtendedSchemeHandlers;
    public boolean mHasBuilt;
    public ArrayList<String> mHeightScalePriorityWhiteList;
    public ArrayList<String> mHeightScaleWhiteList;
    public ArrayList<String> mHighQualityPriorityWhiteList;
    public ArrayList<String> mHighQualityWhiteList;
    public ImageDecodingListener mImageDecodingListener;
    public boolean mSupportHighQualityAccess;
    public boolean mGlobalFuzzyMatchCacheEnable = false;
    public boolean mAllowAdjustMemCacheSize = false;
    public boolean mSupportHeif = false;
    public boolean mSupportHeifAlpha = false;
    public boolean mTurnOffFormatConvert = false;
    public boolean mTurnOffServerAdaptiveFormat = false;
    public boolean mOptAnimCacheNum = false;
    public boolean mImageGrayTraffic = false;
    public boolean mOptLogPrint = false;
    public boolean mLowQuality = false;
    public boolean mCloseHeic = false;
    public boolean mCloseWebp = false;
    public boolean mAddDeviceLevel = false;
    public boolean mLowDeviceLevel = false;
    public boolean mReadDecodedCache = false;
    public boolean mOptHomeDecodeCache = false;
    public boolean mSupportIndependentCache = false;
    public boolean mOptMemCacheStrategy = false;
    public boolean mNewCallbackMode = false;
    public boolean mReadDecodedCacheForCards = false;
    public boolean mOptHomeCdnCache = false;
    public boolean mSwitchToSimplePath = false;
    public boolean mOptThreadDispatch = false;
    public boolean mNewThreadModel = false;
    public LimitedQueue<String> mHistoryCacheKeyQueue = new LimitedQueue<>(1024);
    public boolean mPreloadWithLowImage = true;
    public boolean mScaleWithLargeImage = true;
    public final MemCacheBuilder mMemCacheBuilder = new MemCacheBuilder();
    public final BitmapPoolBuilder mBitmapPoolBuilder = new BitmapPoolBuilder();
    public final DiskCacheBuilder mDiskCacheBuilder = new DiskCacheBuilder();
    public final BytesPoolBuilder mBytesPoolBuilder = new BytesPoolBuilder();
    public final FileLoaderBuilder mFileLoaderBuilder = new FileLoaderBuilder();
    public final HttpLoaderBuilder mHttpLoaderBuilder = new HttpLoaderBuilder();
    public final SchedulerBuilder mSchedulerBuilder = new SchedulerBuilder();
    public final NormalChainProducerSupplier mProducerSupplier = new NormalChainProducerSupplier(this);
    public final DiskCacheKVBuilder mDiskCacheKVBuilder = new DiskCacheKVBuilder();

    public CacheKeyInspector getCacheKeyInspector() {
        return null;
    }

    public EncodedDataInspector getEncodedDataInspector() {
        return null;
    }

    public ImageFlowMonitor getImageFlowMonitor() {
        return null;
    }

    public final ModuleStrategy getModuleStrategy(String str) {
        return null;
    }

    public void setCacheKeyInspector(CacheKeyInspector cacheKeyInspector) {
    }

    public void setEncodedDataInspector(EncodedDataInspector encodedDataInspector) {
    }

    public void setModuleStrategySupplier(ModuleStrategySupplier moduleStrategySupplier) {
    }

    @Deprecated
    public void shutdown() {
    }

    public static Phenix instance() {
        if (sPhenix == null) {
            synchronized (Phenix.class) {
                try {
                    if (sPhenix == null) {
                        sPhenix = new Phenix();
                    }
                } finally {
                }
            }
        }
        return sPhenix;
    }

    public NormalChainProducerSupplier getProducerSupplier() {
        return this.mProducerSupplier;
    }

    public SchedulerSupplier getSchedulerSupplierUsedInProducer() {
        return this.mProducerSupplier.getSchedulerSupplierUsedInProducer();
    }

    @Override // com.taobao.phenix.builder.ChainBuilders
    public boolean isGenericTypeCheckEnabled() {
        return this.mEnableGenericTypeCheck;
    }

    public void skipGenericTypeCheck(boolean z) {
        this.mEnableGenericTypeCheck = !z;
    }

    public Context applicationContext() {
        return this.mContext;
    }

    public void setImageFlowMonitor(ImageFlowMonitor imageFlowMonitor) {
        UnitedLog.m78576i("Initialize", "setup image flow monitor=%s", imageFlowMonitor);
    }

    public boolean registerLocalSchemeHandler(LocalSchemeHandler localSchemeHandler) {
        synchronized (this) {
            try {
                if (this.mExtendedSchemeHandlers == null) {
                    this.mExtendedSchemeHandlers = new CopyOnWriteArrayList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.mExtendedSchemeHandlers.add(localSchemeHandler);
    }

    public boolean unregisterLocalSchemeHandler(LocalSchemeHandler localSchemeHandler) {
        boolean z = false;
        if (this.mExtendedSchemeHandlers != null) {
            while (this.mExtendedSchemeHandlers.remove(localSchemeHandler)) {
                z = true;
            }
        }
        return z;
    }

    public List<LocalSchemeHandler> getExtendedSchemeHandlers() {
        return this.mExtendedSchemeHandlers;
    }

    @Override // com.taobao.phenix.builder.ChainBuilders
    public MemCacheBuilder memCacheBuilder() {
        return this.mMemCacheBuilder;
    }

    @Override // com.taobao.phenix.builder.ChainBuilders
    public DiskCacheBuilder diskCacheBuilder() {
        return this.mDiskCacheBuilder;
    }

    @Override // com.taobao.phenix.builder.ChainBuilders
    public FileLoaderBuilder fileLoaderBuilder() {
        return this.mFileLoaderBuilder;
    }

    @Override // com.taobao.phenix.builder.ChainBuilders
    public SchedulerBuilder schedulerBuilder() {
        return this.mSchedulerBuilder;
    }

    @Override // com.taobao.phenix.builder.ChainBuilders
    public DiskCacheKVBuilder diskCacheKVBuilder() {
        return this.mDiskCacheKVBuilder;
    }

    @Override // com.taobao.phenix.builder.ChainBuilders
    public HttpLoaderBuilder httpLoaderBuilder() {
        return this.mHttpLoaderBuilder;
    }

    public BytesPoolBuilder bytesPoolBuilder() {
        return this.mBytesPoolBuilder;
    }

    public BitmapPoolBuilder bitmapPoolBuilder() {
        return this.mBitmapPoolBuilder;
    }

    public synchronized Phenix with(Context context) {
        Preconditions.checkNotNull(context, "Phenix with context must not be null.");
        if (this.mContext == null) {
            this.mContext = context.getApplicationContext();
        }
        return this;
    }

    public synchronized void build() {
        Preconditions.checkNotNull(this.mContext, "Phenix.with(Context) hasn't been called before chain producer building");
        this.mProducerSupplier.buildChain();
        this.mHasBuilt = true;
        UnitedLog.m78576i("Initialize", "Phenix chain producer build complete", new Object[0]);
    }

    public boolean isScaleWithLargeImage() {
        return this.mScaleWithLargeImage;
    }

    public boolean isPreloadWithLowImage() {
        return this.mPreloadWithLowImage;
    }

    public Phenix scaleWithLargeImage(boolean z) {
        this.mScaleWithLargeImage = z;
        return this;
    }

    public Phenix preloadWithLowImage(boolean z) {
        this.mPreloadWithLowImage = z;
        return this;
    }

    public final ModuleStrategy getPreloadStrategy(String str) {
        return new ModuleStrategy("common", 2, 17, 17, false, true);
    }

    public PhenixCreator load(String str, String str2, CacheKeyInspector cacheKeyInspector) {
        return new PhenixCreator(getModuleStrategy(str), str2, cacheKeyInspector);
    }

    public PhenixCreator load(String str, CacheKeyInspector cacheKeyInspector) {
        return load(null, str, cacheKeyInspector);
    }

    public PhenixCreator load(String str, String str2) {
        instance().getCacheKeyInspector();
        return load(str, str2, null);
    }

    public PhenixCreator load(String str) {
        instance().getCacheKeyInspector();
        return load(null, str, null);
    }

    public PrefetchCreator preload(String str, List<String> list) {
        return new PrefetchCreator(getPreloadStrategy(str), list);
    }

    public boolean clearMemory(String str, boolean z) {
        boolean z2 = false;
        if (!this.mHasBuilt) {
            return false;
        }
        if (!z ? this.mMemCacheBuilder.build().remove(new ImageRequest(str, null, this.mEnableGenericTypeCheck).getMemoryCacheKey()) != null : this.mMemCacheBuilder.build().remove(str) != null) {
            z2 = true;
        }
        UnitedLog.m78568d("UserAction", "clear image memory with(urlOrKey=%s isKey=%b), result=%B", str, Boolean.valueOf(z), Boolean.valueOf(z2));
        return z2;
    }

    public boolean clearCache(String str, String str2) {
        boolean z = false;
        if (!this.mHasBuilt) {
            return false;
        }
        ImageRequest imageRequest = new ImageRequest(str2, null, this.mEnableGenericTypeCheck);
        this.mMemCacheBuilder.build().remove(imageRequest.getMemoryCacheKey());
        ModuleStrategy moduleStrategy = getModuleStrategy(str);
        if (moduleStrategy != null && this.mDiskCacheBuilder.build().get(moduleStrategy.diskCachePriority).remove(imageRequest.getDiskCacheKey(), imageRequest.getDiskCacheCatalog())) {
            z = true;
        }
        UnitedLog.m78569dp("UserAction", str2, "clear cache with module=%s, result=%B", str, Boolean.valueOf(z));
        return z;
    }

    @Deprecated
    public void clearCache(String str) {
        if (this.mHasBuilt) {
            ImageRequest imageRequest = new ImageRequest(str, null, this.mEnableGenericTypeCheck);
            this.mMemCacheBuilder.build().remove(imageRequest.getMemoryCacheKey());
            Iterator<DiskCache> it = this.mDiskCacheBuilder.build().getAll().iterator();
            while (true) {
                boolean z = false;
                while (it.hasNext()) {
                    if (it.next().remove(imageRequest.getDiskCacheKey(), imageRequest.getDiskCacheCatalog()) || z) {
                        z = true;
                    }
                }
                UnitedLog.m78569dp("UserAction", str, "clear cache with key, result=%B", Boolean.valueOf(z));
                return;
            }
        }
    }

    public void clearAll() {
        if (this.mHasBuilt) {
            this.mMemCacheBuilder.build().clear();
            for (DiskCache diskCache : this.mDiskCacheBuilder.build().getAll()) {
                if (diskCache.open(this.mContext)) {
                    diskCache.clear();
                }
            }
            UnitedLog.m78579w("UserAction", "clear all phenix cache", new Object[0]);
        }
    }

    public boolean isUseNewThreadModel() {
        return this.mNewThreadModel;
    }

    public boolean isTurnOffFormatConvert() {
        return this.mTurnOffFormatConvert;
    }

    public boolean isTurnOffServerAdaptiveFormat() {
        return this.mTurnOffServerAdaptiveFormat;
    }

    public boolean isOptAnimCacheNum() {
        return this.mOptAnimCacheNum;
    }

    public boolean supportHeif() {
        return this.mSupportHeif;
    }

    public boolean supportHeifAlpha() {
        return this.mSupportHeifAlpha;
    }

    public boolean imageGrayTraffic() {
        return this.mImageGrayTraffic;
    }

    public boolean lowQuality() {
        return this.mLowQuality;
    }

    public boolean isCloseHeic() {
        return this.mCloseHeic;
    }

    public boolean isCloseWebp() {
        return this.mCloseWebp;
    }

    public boolean isUaAndLevel() {
        return this.mAddDeviceLevel;
    }

    public boolean lowDeviceLevel() {
        return this.mLowDeviceLevel;
    }

    public boolean readDecodedCache() {
        return this.mReadDecodedCache;
    }

    public boolean optHomeDecodeCache() {
        return this.mOptHomeDecodeCache;
    }

    public boolean isNewCallbackMode() {
        return this.mNewCallbackMode;
    }

    public boolean readDecodedCacheForCards() {
        return this.mReadDecodedCacheForCards;
    }

    public boolean supportIndependentCache() {
        return this.mSupportIndependentCache;
    }

    public boolean isOptMemCacheStrategy() {
        return this.mOptMemCacheStrategy;
    }

    public boolean isOptHomeCdnCache() {
        return this.mOptHomeCdnCache;
    }

    public boolean isSwitchToSimplePath() {
        return this.mSwitchToSimplePath;
    }

    public boolean isOptThreadDispatch() {
        return this.mOptThreadDispatch;
    }

    public boolean supportHighQualityAccess() {
        return this.mSupportHighQualityAccess;
    }

    public ArrayList<String> getHeightScaleWhiteList() {
        return this.mHeightScaleWhiteList;
    }

    public ArrayList<String> getHighQualityWhiteList() {
        return this.mHighQualityWhiteList;
    }

    public ArrayList<String> getHeightScalePriorityWhiteList() {
        return this.mHeightScalePriorityWhiteList;
    }

    public ArrayList<String> getHighQualityPriorityWhiteList() {
        return this.mHighQualityPriorityWhiteList;
    }

    public boolean isGlobalFuzzyMatchCacheEnable() {
        return this.mGlobalFuzzyMatchCacheEnable;
    }

    @Deprecated
    public void cancel(PhenixTicket phenixTicket) {
        if (phenixTicket != null) {
            phenixTicket.cancel();
        }
    }

    @Deprecated
    public BitmapDrawable fetchMemCache(String str) {
        if (!this.mHasBuilt) {
            return null;
        }
        return MemoryCacheProducer.getFilteredCache(memCacheBuilder().build(), new ImageRequest(str, null, this.mEnableGenericTypeCheck).getMemoryCacheKey(), false);
    }

    public ResponseData fetchDiskCache(String str, String str2, int i, boolean z) {
        String diskCacheKey;
        int diskCacheCatalog;
        Preconditions.checkArgument(!RuntimeUtil.isMainThread(), "fetchDiskCache must be called in non-main thread");
        ResponseData responseData = null;
        if (!this.mHasBuilt) {
            return null;
        }
        if (z) {
            diskCacheKey = str2;
            diskCacheCatalog = i;
        } else {
            ImageRequest imageRequest = new ImageRequest(str2, null, this.mEnableGenericTypeCheck);
            if (imageRequest.getImageUriInfo().isLocalUri()) {
                return null;
            }
            diskCacheKey = imageRequest.getDiskCacheKey();
            diskCacheCatalog = imageRequest.getDiskCacheCatalog();
        }
        ModuleStrategy moduleStrategy = getModuleStrategy(str);
        DiskCache diskCache = diskCacheBuilder().build().get(moduleStrategy != null ? moduleStrategy.diskCachePriority : 17);
        if (diskCache != null && diskCache.open(this.mContext)) {
            responseData = diskCache.get(diskCacheKey, diskCacheCatalog);
        }
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Boolean.valueOf(z);
        objArr[3] = Boolean.valueOf(responseData != null);
        UnitedLog.m78569dp("UserAction", str2, "fetch disk cache, module=%s, catalog=%d, direct=%b, result=%B", objArr);
        return responseData;
    }

    @Deprecated
    public List<ImageInfo> hasCategorys(String str) {
        int[] catalogs;
        ArrayList arrayList = new ArrayList();
        if (!this.mHasBuilt) {
            return arrayList;
        }
        ImageUriInfo imageUriInfo = new ImageUriInfo(str, null);
        DiskCache diskCache = diskCacheBuilder().build().get(17);
        if (diskCache.open(this.mContext) && (catalogs = diskCache.getCatalogs(imageUriInfo.getDiskCacheKey())) != null) {
            for (int i : catalogs) {
                arrayList.add(new ImageInfo(SizeUtil.getSplitWidth(i), SizeUtil.getSplitHeight(i)));
            }
        }
        UnitedLog.m78577ip("UserAction", str, "find cache categories, size=%d", Integer.valueOf(arrayList.size()));
        return arrayList;
    }

    public ImageDecodingListener getImageDecodingListener() {
        return this.mImageDecodingListener;
    }

    public void setImageDecodingListener(ImageDecodingListener imageDecodingListener) {
        this.mImageDecodingListener = imageDecodingListener;
    }

    public LimitedQueue<String> getLastedCacheKeyQueue() {
        return this.mHistoryCacheKeyQueue;
    }
}
