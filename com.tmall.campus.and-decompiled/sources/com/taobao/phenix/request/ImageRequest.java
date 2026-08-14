package com.taobao.phenix.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.pexode.PexodeOptions;
import com.taobao.phenix.FullTraceHelper;
import com.taobao.phenix.bitmap.BitmapProcessor;
import com.taobao.phenix.cache.CacheKeyInspector;
import com.taobao.phenix.chain.PhenixProduceListener;
import com.taobao.phenix.intf.PhenixTicket;
import com.taobao.rxm.request.RequestContext;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public class ImageRequest extends RequestContext {
    public int mAllowedSizeLevel;
    public BitmapProcessor[] mBitmapProcessors;
    public Future<?> mBlockingFuture;
    public int mDiskCachePriority;
    public boolean mForceHighQualityAccess;
    public boolean mForcedAnimationStatic;
    public boolean mFuzzyMatchCache;
    public boolean mHeightScale;
    public ImageUriInfo mImageUriInfo;
    public boolean mIsRetrying;
    public int mLastDiskCachePriority;
    public Map<String, String> mLoaderExtras;
    public int mMaxViewHeight;
    public int mMaxViewWidth;
    public int mMemoryCachePriority;
    public String mModuleName;
    public String mMultiplexKey;
    public String mMultiplexKeySuffix;
    public Map<String, String> mOpentraceContext;
    public PexodeOptions mPexodeOptions;
    public final PhenixTicket mPhenixTicket;
    public int mProgressUpdateStep;
    public boolean mReleasableDrawableSpecified;
    public long mRequestStartTime;
    public long mRequestThreadId;
    public String mRequestThreadName;
    public String mSceneName;
    public ImageUriInfo mSecondaryUriInfo;
    public ImageStatistics mStatistics;
    public boolean mStrictMatchCache;
    public int mSwitchFlags;
    public long mWorkThreadEndTime;
    public boolean supportIntermediate;

    public static boolean isAllowedSizeLevel(int i, int i2) {
        return (i & i2) > 0;
    }

    public ImageRequest(String str, CacheKeyInspector cacheKeyInspector, boolean z) {
        super(z);
        this.mDiskCachePriority = 17;
        this.mLastDiskCachePriority = 17;
        this.mMemoryCachePriority = 17;
        this.supportIntermediate = false;
        this.mSwitchFlags = 0;
        ImageUriInfo imageUriInfo = new ImageUriInfo(str, cacheKeyInspector);
        this.mImageUriInfo = imageUriInfo;
        this.mStatistics = new ImageStatistics(imageUriInfo);
        this.mPhenixTicket = new PhenixTicket(this);
        this.mRequestStartTime = System.currentTimeMillis();
        this.mAllowedSizeLevel = 1;
        FullTraceHelper.recordReqStart(getStatistics());
        this.mStatistics.setDiskCachePriority(this.mDiskCachePriority);
    }

    public String getModuleName() {
        return this.mModuleName;
    }

    public void setModuleName(String str) {
        this.mModuleName = str;
    }

    public synchronized ImageStatistics getStatistics() {
        return this.mStatistics;
    }

    public void setSceneName(String str) {
        this.mSceneName = str;
    }

    public String getSceneName() {
        return this.mSceneName;
    }

    public String getRequestThreadName() {
        return this.mRequestThreadName;
    }

    public void setRequestThreadName(String str) {
        this.mRequestThreadName = str;
    }

    public long getRequestThreadId() {
        return this.mRequestThreadId;
    }

    public void setRequestThreadId(long j) {
        this.mRequestThreadId = j;
    }

    public int getAllowedSizeLevel() {
        return this.mAllowedSizeLevel;
    }

    public void allowSizeLevel(boolean z, int i) {
        if (z) {
            this.mAllowedSizeLevel |= i;
        } else {
            this.mAllowedSizeLevel &= ~i;
        }
        rebuildKeyIfChanged();
    }

    public final synchronized void addMultiplexKeySuffix(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (this.mMultiplexKeySuffix == null) {
                this.mMultiplexKeySuffix = str;
            } else {
                this.mMultiplexKeySuffix += str;
            }
            rebuildKeyIfChanged();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void memoryOnly(boolean z) {
        if (z) {
            this.mSwitchFlags |= 4;
        } else {
            this.mSwitchFlags &= -5;
        }
        rebuildKeyIfChanged();
    }

    public void skipMemOnly(boolean z) {
        if (z) {
            this.mSwitchFlags |= 8;
        } else {
            this.mSwitchFlags &= -9;
        }
        rebuildKeyIfChanged();
    }

    public void onlyCache(boolean z) {
        if (z) {
            this.mSwitchFlags |= 2;
        } else {
            this.mSwitchFlags &= -3;
        }
        rebuildKeyIfChanged();
    }

    public void skipCache() {
        this.mSwitchFlags |= 1;
        rebuildKeyIfChanged();
    }

    public boolean isReleasableDrawableSpecified() {
        return this.mReleasableDrawableSpecified;
    }

    public void releasableDrawableSpecified(boolean z) {
        this.mReleasableDrawableSpecified = z;
    }

    public boolean isMemoryOnly() {
        return (this.mSwitchFlags & 4) > 0;
    }

    public boolean isOnlyCache() {
        return (this.mSwitchFlags & 2) > 0;
    }

    public boolean isSkipCache() {
        return (this.mSwitchFlags & 1) > 0;
    }

    public boolean isSkipMemCache() {
        return (this.mSwitchFlags & 8) > 0;
    }

    public void asThumbnail(int i, boolean z) {
        SchemeInfo schemeInfo = getImageUriInfo().getSchemeInfo();
        schemeInfo.thumbnailType = i;
        schemeInfo.useOriginIfThumbNotExist = z;
        StringBuilder sb = new StringBuilder();
        sb.append("#THUMBNAIL$");
        if (z) {
            i *= 10000;
        }
        sb.append(i);
        String string = sb.toString();
        getImageUriInfo().addMemoryCacheKeySuffix(string);
        addMultiplexKeySuffix(string);
    }

    public void setBitmapProcessors(@NonNull BitmapProcessor[] bitmapProcessorArr) {
        String str = "";
        for (BitmapProcessor bitmapProcessor : bitmapProcessorArr) {
            if (bitmapProcessor != null) {
                str = str + "#PROCESSOR_" + bitmapProcessor.getClass().hashCode();
                String id = bitmapProcessor.getId();
                if (!TextUtils.isEmpty(id)) {
                    str = str + "$" + id;
                }
            }
        }
        this.mBitmapProcessors = bitmapProcessorArr;
        getImageUriInfo().addMemoryCacheKeySuffix(str);
        addMultiplexKeySuffix(str);
    }

    public boolean supportIntermediate() {
        return this.supportIntermediate;
    }

    public void setMaxViewWidth(int i) {
        if (this.mMaxViewWidth != i) {
            this.mMaxViewWidth = i;
            this.mImageUriInfo.setMaxViewSize(i, this.mMaxViewHeight);
            rebuildKeyIfChanged();
        }
    }

    public void setMaxViewHeight(int i) {
        if (this.mMaxViewHeight != i) {
            this.mMaxViewHeight = i;
            this.mImageUriInfo.setMaxViewSize(this.mMaxViewWidth, i);
            rebuildKeyIfChanged();
        }
    }

    public int getProgressUpdateStep() {
        return this.mProgressUpdateStep;
    }

    public int getMemoryCachePriority() {
        return this.mMemoryCachePriority;
    }

    public void setMemoryCachePriority(int i) {
        this.mMemoryCachePriority = i;
    }

    public void setDiskCachePriority(int i) {
        int i2 = this.mDiskCachePriority;
        if (i2 != i) {
            this.mLastDiskCachePriority = i2;
            this.mDiskCachePriority = i;
            this.mStatistics.setDiskCachePriority(i);
            rebuildKeyIfChanged();
        }
    }

    public void setFuzzyMatchCache(boolean z) {
        this.mFuzzyMatchCache = z;
    }

    public boolean isFuzzyMatchCache() {
        return this.mFuzzyMatchCache;
    }

    public int getDiskCachePriority() {
        return this.mDiskCachePriority;
    }

    public int getLastDiskCachePriority() {
        return this.mLastDiskCachePriority;
    }

    public synchronized PhenixTicket getPhenixTicket() {
        return this.mPhenixTicket;
    }

    public BitmapProcessor[] getBitmapProcessors() {
        return this.mBitmapProcessors;
    }

    public final synchronized void rebuildKeyIfChanged() {
        if (this.mMultiplexKey != null) {
            this.mMultiplexKey = null;
        }
    }

    @Override // com.taobao.rxm.request.RequestContext
    public synchronized String getMultiplexKey() {
        try {
            if (this.mMultiplexKey == null) {
                String diskCacheKey = this.mImageUriInfo.getDiskCacheKey();
                StringBuilder sb = new StringBuilder(diskCacheKey.length() + 30);
                sb.append("#SLEVEL$");
                sb.append(this.mAllowedSizeLevel);
                sb.append("#FLAGS$");
                sb.append(this.mSwitchFlags);
                sb.append("#MAXW$");
                sb.append(this.mMaxViewWidth);
                sb.append("#MAXH$");
                sb.append(this.mMaxViewHeight);
                sb.append("#SPRIOR$");
                sb.append(getSchedulePriority());
                sb.append("#DPRIOR$");
                sb.append(this.mDiskCachePriority);
                sb.append("#CATALOG$");
                sb.append(diskCacheKey);
                sb.append(this.mImageUriInfo.getDiskCacheCatalog());
                if (this.mSecondaryUriInfo != null) {
                    sb.append("#SECOND$");
                    sb.append(this.mSecondaryUriInfo.getDiskCacheKey());
                    sb.append('$');
                    sb.append(this.mSecondaryUriInfo.getDiskCacheCatalog());
                }
                String str = this.mMultiplexKeySuffix;
                if (str != null) {
                    sb.append(str);
                }
                this.mMultiplexKey = sb.substring(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mMultiplexKey;
    }

    public String getPath() {
        return this.mImageUriInfo.getPath();
    }

    public int getMaxViewWidth() {
        return this.mMaxViewWidth;
    }

    public int getMaxViewHeight() {
        return this.mMaxViewHeight;
    }

    public void setWorkThreadEndTime(long j) {
        this.mWorkThreadEndTime = j;
    }

    public String getMemoryCacheKey() {
        return this.mImageUriInfo.getMemoryCacheKey();
    }

    public String getFuzzyMemoryCacheKey() {
        return this.mImageUriInfo.getFuzzyMemoryCacheKey();
    }

    public String getDiskCacheKey() {
        return this.mImageUriInfo.getDiskCacheKey();
    }

    public int getDiskCacheCatalog() {
        return this.mImageUriInfo.getDiskCacheCatalog();
    }

    public int getViewSize() {
        return this.mImageUriInfo.getViewSize();
    }

    public ImageUriInfo getImageUriInfo() {
        return this.mImageUriInfo;
    }

    public void disableSecondary() {
        this.mSecondaryUriInfo = null;
    }

    public ImageUriInfo getSecondaryUriInfo() {
        return this.mSecondaryUriInfo;
    }

    public void setSecondaryPath(String str) {
        this.mImageUriInfo.getCacheKeyInspector();
        this.mSecondaryUriInfo = new ImageUriInfo(str, null);
    }

    public void strictMatchCache(boolean z) {
        this.mStrictMatchCache = z;
        this.mImageUriInfo.strictMatchCache(z);
        ImageUriInfo imageUriInfo = this.mSecondaryUriInfo;
        if (imageUriInfo != null) {
            imageUriInfo.strictMatchCache(z);
        }
    }

    public boolean isStrictMatchCache() {
        return this.mStrictMatchCache;
    }

    public boolean hasMemorySuffix() {
        return this.mImageUriInfo.hasMemorySuffix();
    }

    public Map<String, String> getLoaderExtras() {
        return this.mLoaderExtras;
    }

    public synchronized void addLoaderExtra(String str, String str2) {
        try {
            if (this.mLoaderExtras == null) {
                HashMap map = new HashMap();
                this.mLoaderExtras = map;
                this.mStatistics.setExtras(map);
            }
            this.mLoaderExtras.put(str, str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setOpenTraceContext(Map<String, String> map) {
        this.mOpentraceContext = map;
        this.mStatistics.setOpenTraceContext(map);
    }

    public Future<?> getBlockingFuture() {
        return this.mBlockingFuture;
    }

    public void setBlockingFuture(Future<?> future) {
        this.mBlockingFuture = future;
    }

    public PexodeOptions getPexodeOptions() {
        return this.mPexodeOptions;
    }

    public void setPexodeOptions(PexodeOptions pexodeOptions) {
        this.mPexodeOptions = pexodeOptions;
    }

    public Map<String, Long> getProduceTimeline() {
        if (getProducerListener() == null) {
            return new HashMap();
        }
        return ((PhenixProduceListener) getProducerListener()).getProduceTimeline();
    }

    @Override // com.taobao.rxm.request.RequestContext
    public void syncFrom(RequestContext requestContext) {
        ImageRequest imageRequest = (ImageRequest) requestContext;
        ImageStatistics statistics = imageRequest.getStatistics();
        this.mStatistics.duplicate(true);
        this.mStatistics.fromType(statistics.getFromType());
        this.mStatistics.setCompressFormat(statistics.getFormat());
        this.mStatistics.setSize(statistics.getSize());
        Map<String, Long> produceTimeline = getProduceTimeline();
        for (Map.Entry<String, Long> entry : imageRequest.getProduceTimeline().entrySet()) {
            if (!produceTimeline.containsKey(entry.getKey())) {
                produceTimeline.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public boolean isRetrying() {
        return this.mIsRetrying;
    }

    public synchronized void resetBeforeRetry(String str) {
        try {
            super.reset();
            this.mIsRetrying = true;
            this.mRequestStartTime = System.currentTimeMillis();
            this.mSecondaryUriInfo = null;
            this.mBlockingFuture = null;
            if (!str.equals(this.mImageUriInfo.getPath())) {
                this.mImageUriInfo.getCacheKeyInspector();
                this.mImageUriInfo = new ImageUriInfo(str, null);
                this.mMultiplexKey = null;
            }
            ImageStatistics imageStatistics = this.mStatistics;
            String str2 = imageStatistics != null ? imageStatistics.mFullTraceId : "";
            this.mStatistics = new ImageStatistics(this.mImageUriInfo, true);
            if (!TextUtils.isEmpty(str2)) {
                this.mStatistics.mFullTraceId = str2;
            }
            FullTraceHelper.recordReqStart(this.mStatistics);
            Map<String, String> map = this.mLoaderExtras;
            if (map != null) {
                map.remove("inner_is_async_http");
                this.mLoaderExtras.put("retry_request", "true");
                this.mStatistics.setExtras(this.mLoaderExtras);
            }
            this.mStatistics.setDiskCachePriority(this.mDiskCachePriority);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void forceAnimationStatic(boolean z) {
        this.mForcedAnimationStatic = z;
        if (z) {
            getImageUriInfo().addMemoryCacheKeySuffix("#FSTATIC");
            addMultiplexKeySuffix("#FSTATIC");
        }
    }

    public boolean isForcedAnimationStatic() {
        return this.mForcedAnimationStatic;
    }

    public void setForceHighQualityAccess(boolean z) {
        this.mForceHighQualityAccess = z;
        if (z) {
            getImageUriInfo().addMemoryCacheKeySuffix("#FHIGHQUALITY");
            addMultiplexKeySuffix("#FHIGHQUALITY");
        }
    }

    public boolean isAccessHighQuality() {
        return this.mForceHighQualityAccess;
    }

    public void heightScale(boolean z) {
        this.mHeightScale = z;
    }

    public boolean isHeightScale() {
        return this.mHeightScale;
    }
}
