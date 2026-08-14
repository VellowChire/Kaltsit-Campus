package com.taobao.uikit.extend.feature.features;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.falco.FalcoTraceX;
import com.taobao.monitor.procedure.ViewToken;
import com.taobao.pexode.decoder.RemoteSoFetchHelper;
import com.taobao.phenix.cache.disk.ThreadPoolExecutorFactory;
import com.taobao.phenix.cache.memory.PassableBitmapDrawable;
import com.taobao.phenix.compat.stat.TBImageLifeCycleMonitor;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.PhenixCreator;
import com.taobao.phenix.intf.PhenixTicket;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.IRetryHandlerOnFailure;
import com.taobao.phenix.intf.event.MemCacheMissPhenixEvent;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.phenix.loader.network.HttpCodeResponseException;
import com.taobao.phenix.manager.CacheManager;
import com.taobao.phenix.manager.HomePageCacheManager;
import com.taobao.phenix.manager.HomeUrlCacheManager;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.phenix.request.SchemeInfo;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.util.ImageStrategyDecider;
import com.taobao.tcommon.core.RuntimeUtil;
import com.taobao.tcommon.log.FLog;
import com.taobao.uikit.extend.feature.view.TUrlImageView;
import com.taobao.uikit.feature.callback.LayoutCallback;
import com.taobao.uikit.feature.features.AbsFeature;
import com.taobao.uikit.image.R$styleable;
import com.taobao.uikit.utils.UIKITLog;
import com.unionpay.tsmservice.mini.data.Constant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class ImageLoadFeature extends AbsFeature<ImageView> implements LayoutCallback {
    public static boolean isViewTokenValid;
    public ObjectAnimator mAlphaAnim;
    public String mCacheKey4PlaceHolder;
    public Context mContext;
    public boolean mEnableSizeInLayoutParams;
    public int mErrorImageId;
    public boolean mFadeIn;
    public PhenixOptions mGlobalPhenixOptions;
    public WeakReference<ImageView> mHostReference;
    public int mKeepBackgroundState;
    public int mLastMaxViewSize;
    public PhenixTicket mLastResTicket;
    public PhenixOptions mNextPhenixOptions;
    public Drawable mPlaceHoldForeground;
    public int mPlaceHoldResourceId;
    public String mPriorityModuleName;
    public volatile boolean mRealAsync;
    public volatile Boolean mSkipAutoSize;
    public ImageStrategyConfig mStrategyConfig;
    public volatile PhenixTicket mTicket;
    public volatile String mUrl;
    public IPhenixListener<FailPhenixEvent> mUserFailListener;
    public IPhenixListener<SuccPhenixEvent> mUserSuccListener;
    public boolean mNoRepeatOnError = true;
    public volatile int mLoadState = 0;
    public String mSceneName = "";
    public AtomicBoolean mPreRender = new AtomicBoolean(false);
    public int mScrollState = 0;
    public volatile String mLoadingUrl = "";
    public boolean mWhenNullClearImg = true;
    public boolean mEnabledLoadOnFling = true;
    public Handler mMainHandler = new Handler(Looper.getMainLooper());
    public ImageLoadSuccListener mSuccListener = new ImageLoadSuccListener();
    public ImageLoadFailListener mFailListener = new ImageLoadFailListener();
    public ImageRetryHandler mRetryHandler = new ImageRetryHandler();
    public boolean mUserCalledSetImageUrl = false;
    public AtomicBoolean mShouldAsync = new AtomicBoolean(false);
    public boolean mSimplifyLoadPath = Phenix.instance().isSwitchToSimplePath();
    public IPhenixListener<MemCacheMissPhenixEvent> mMemoryMissListener = new IPhenixListener<MemCacheMissPhenixEvent>() { // from class: com.taobao.uikit.extend.feature.features.ImageLoadFeature.1
        @Override // com.taobao.phenix.intf.event.IPhenixListener
        public boolean onHappen(MemCacheMissPhenixEvent memCacheMissPhenixEvent) {
            int i = ImageLoadFeature.this.mLoadState;
            ImageLoadFeature imageLoadFeature = ImageLoadFeature.this;
            imageLoadFeature.fillImageDrawable(imageLoadFeature.getHost(), null, false, ImageLoadFeature.this.mWhenNullClearImg);
            ImageLoadFeature.this.mLoadState = i;
            return false;
        }
    };

    @Override // com.taobao.uikit.feature.callback.LayoutCallback
    public void beforeOnLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public void setFinalUrlInspector(TUrlImageView.FinalUrlInspector finalUrlInspector) {
    }

    static {
        try {
            int i = ViewToken.APM_VIEW_TOKEN;
            isViewTokenValid = true;
        } catch (Throwable unused) {
            isViewTokenValid = false;
        }
    }

    public void setStrategyConfig(Object obj) {
        if (obj instanceof ImageStrategyConfig) {
            this.mStrategyConfig = (ImageStrategyConfig) obj;
        }
    }

    @Override // com.taobao.uikit.feature.features.AbsFeature
    public void setHost(ImageView imageView) {
        if (imageView == null) {
            this.mHostReference = null;
            this.mUserSuccListener = null;
            this.mUserFailListener = null;
            if (this.mTicket != null) {
                this.mTicket.cancel();
                return;
            }
            return;
        }
        this.mHostReference = new WeakReference<>(imageView);
        this.mContext = imageView.getContext().getApplicationContext();
        if (TextUtils.isEmpty(this.mUrl)) {
            return;
        }
        loadImageIfNecessary(false);
    }

    @Override // com.taobao.uikit.feature.features.AbsFeature
    public ImageView getHost() {
        WeakReference<ImageView> weakReference = this.mHostReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.taobao.uikit.feature.features.AbsFeature
    public void constructor(Context context, AttributeSet attributeSet, int i) {
        constructor(context, attributeSet, i, null);
    }

    public void constructor(Context context, AttributeSet attributeSet, int i, boolean[] zArr) {
        TypedArray typedArrayObtainStyledAttributes;
        if (attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ImageLoadFeature, i, 0)) == null) {
            return;
        }
        this.mFadeIn = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ImageLoadFeature_uik_fade_in, false);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ImageLoadFeature_uik_skip_auto_size)) {
            this.mSkipAutoSize = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.ImageLoadFeature_uik_skip_auto_size, false));
        }
        this.mWhenNullClearImg = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ImageLoadFeature_uik_when_null_clear_img, true);
        this.mPlaceHoldResourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ImageLoadFeature_uik_place_hold_background, 0);
        this.mErrorImageId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ImageLoadFeature_uik_error_background, 0);
        this.mPlaceHoldForeground = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageLoadFeature_uik_place_hold_foreground);
        if (zArr != null) {
            zArr[0] = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ImageLoadFeature_uik_auto_release_image, true);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.taobao.uikit.feature.callback.LayoutCallback
    public void afterOnLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax = Math.max(i3 - i, i4 - i2);
        int i5 = this.mLastMaxViewSize;
        boolean z2 = i5 > 0 && iMax - i5 >= 100;
        this.mLastMaxViewSize = iMax;
        if (z2 || this.mLoadState != 2) {
            if (z2) {
                resetState();
            }
            loadImageIfNecessary(true);
        }
    }

    public boolean skipAutoSize(boolean z) {
        this.mSkipAutoSize = Boolean.valueOf(z);
        return z;
    }

    public void realAsync(boolean z) {
        this.mRealAsync = z;
    }

    public ImageLoadFeature succListener(IPhenixListener<SuccPhenixEvent> iPhenixListener) {
        this.mUserSuccListener = iPhenixListener;
        return this;
    }

    public ImageLoadFeature failListener(IPhenixListener<FailPhenixEvent> iPhenixListener) {
        this.mUserFailListener = iPhenixListener;
        return this;
    }

    public void reload(boolean z) {
        setImageUrl(this.mUrl, this.mCacheKey4PlaceHolder, z, true, this.mNextPhenixOptions);
    }

    public void resetState() {
        this.mLoadState = 0;
    }

    public void setImageUrl(String str, String str2, boolean z, boolean z2, PhenixOptions phenixOptions) {
        FalcoTraceX.beginSection("phenix", "setImageUrl");
        this.mUserCalledSetImageUrl = true;
        if (!z2 && this.mLoadState != 0 && this.mLoadState != 3 && this.mLoadState != 5 && TextUtils.equals(this.mUrl, str) && TextUtils.equals(this.mCacheKey4PlaceHolder, str2) && PhenixOptions.isSame(this.mNextPhenixOptions, phenixOptions)) {
            FalcoTraceX.endSection();
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            String str3 = "TUrlImageView setImageUrl | url= " + str + "| mLoadState:" + this.mLoadState + "| forceLoad:" + z2 + "| hostView:" + getHost();
            FLog.m78598e(6, "Phenix", str3);
            HashMap map = new HashMap();
            map.put("url", str);
            map.put("log", str3);
            TBImageLifeCycleMonitor.instance().onEvent("IMAGE", "setImageUrl", map);
        }
        if (isViewTokenValid && !TextUtils.isEmpty(str)) {
            markHostView(ViewToken.APM_VIEW_TOKEN, "invalid_view");
        }
        this.mUrl = str;
        this.mCacheKey4PlaceHolder = str2;
        this.mNoRepeatOnError = false;
        resetState();
        this.mNextPhenixOptions = phenixOptions;
        ImageView host = getHost();
        if (host != null) {
            if (z) {
                if (this.mUrl == null) {
                    Phenix.instance().cancel(this.mTicket);
                    fillImageDrawable(host, null, false, true);
                } else {
                    this.mMainHandler.post(new Runnable() { // from class: com.taobao.uikit.extend.feature.features.ImageLoadFeature.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ImageLoadFeature.this.loadImageIfNecessary(false);
                        }
                    });
                }
            } else {
                loadImageIfNecessary(false);
            }
        }
        FalcoTraceX.endSection();
    }

    public final String getPriorityModuleName() {
        PhenixOptions phenixOptions = this.mNextPhenixOptions;
        if (phenixOptions != null) {
            return phenixOptions.priorityModuleName;
        }
        String str = this.mPriorityModuleName;
        if (str != null) {
            return str;
        }
        PhenixOptions phenixOptions2 = this.mGlobalPhenixOptions;
        if (phenixOptions2 != null) {
            return phenixOptions2.priorityModuleName;
        }
        return null;
    }

    public ResponseData retrieveImageData() {
        String str = this.mLoadingUrl;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Phenix.instance().fetchDiskCache(getPriorityModuleName(), str, 0, false);
    }

    public void keepBackgroundOnForegroundUpdate(boolean z) {
        this.mKeepBackgroundState = z ? 1 : -1;
    }

    public void enableLoadOnFling(boolean z) {
        this.mEnabledLoadOnFling = z;
    }

    public void enableSizeInLayoutParams(boolean z) {
        this.mEnableSizeInLayoutParams = z;
    }

    public void setPlaceHoldImageResId(int i) {
        this.mPlaceHoldResourceId = i;
    }

    public void setPlaceHoldForeground(Drawable drawable) {
        this.mPlaceHoldForeground = drawable;
    }

    public void setErrorImageResId(int i) {
        this.mErrorImageId = i;
    }

    public final void markHostView(int i, String str) {
        ImageView host = getHost();
        if (host != null) {
            host.setTag(i, str);
        }
    }

    public void pause() {
        this.mScrollState = 1;
    }

    public void resume() {
        if (this.mScrollState == 1) {
            this.mScrollState = 0;
            if (this.mLoadState == 0 || this.mLoadState == 4) {
                resetState();
                loadImageIfNecessary(false);
            }
        }
    }

    public final boolean loadImageIfNecessary(final boolean z) {
        final boolean z2 = TUrlImageView.sIsSpeed;
        if (z2 && RuntimeUtil.isMainThread()) {
            if (TextUtils.isEmpty(this.mUrl)) {
                if (this.mTicket != null) {
                    this.mTicket.cancel();
                }
                fillImageDrawable(getHost(), null, false, this.mUserCalledSetImageUrl);
                return false;
            }
            if (this.mTicket != null && !this.mTicket.theSame(this.mUrl)) {
                this.mTicket.cancel();
            }
            this.mMainHandler.post(new Runnable() { // from class: com.taobao.uikit.extend.feature.features.ImageLoadFeature.3
                @Override // java.lang.Runnable
                public void run() {
                    ImageLoadFeature.this.loadImageIfNecessaryProxy(z, z2);
                }
            });
        } else {
            loadImageIfNecessaryProxy(z, z2);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean loadImageIfNecessaryProxy(boolean z, boolean z2) {
        boolean z3;
        PhenixOptions phenixOptions;
        int i;
        int i2;
        ImageView host = getHost();
        if (host == null) {
            return false;
        }
        int width = host.getWidth();
        int height = host.getHeight();
        ViewGroup.LayoutParams layoutParams = host.getLayoutParams();
        boolean z4 = true;
        if (layoutParams == null) {
            z3 = false;
        } else if (this.mEnableSizeInLayoutParams && (i = layoutParams.width) > 0 && (i2 = layoutParams.height) > 0) {
            this.mLastMaxViewSize = Math.max(i, i2);
            z3 = false;
            width = i;
            height = i2;
        } else if (layoutParams.height == -2 && layoutParams.width == -2) {
            z3 = true;
        }
        if (width == 0 && height == 0 && !z3) {
            if (this.mSimplifyLoadPath && (phenixOptions = this.mNextPhenixOptions) != null) {
                width = phenixOptions.getWidth();
                height = this.mNextPhenixOptions.getHeight();
            }
            if (width == 0 && height == 0) {
                return false;
            }
        }
        if (TextUtils.isEmpty(this.mUrl)) {
            if (this.mTicket != null) {
                this.mTicket.cancel();
            }
            fillImageDrawable(host, null, false, this.mUserCalledSetImageUrl);
            return false;
        }
        if (this.mTicket != null && !this.mTicket.theSame(this.mUrl)) {
            this.mTicket.cancel();
        }
        if (this.mNoRepeatOnError || this.mLoadState != 0) {
            return false;
        }
        if (this.mScrollState != 1) {
            z4 = false;
        } else if (!this.mEnabledLoadOnFling) {
            return false;
        }
        this.mSuccListener.setIsInLayoutPass(z);
        if (this.mRealAsync) {
            asyncFetch(host, z4, width, height);
            return false;
        }
        fetch(host, z4, width, height);
        return false;
    }

    public final void asyncFetch(final ImageView imageView, final boolean z, final int i, final int i2) {
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: com.taobao.uikit.extend.feature.features.ImageLoadFeature.4
            @Override // java.lang.Runnable
            public void run() {
                ImageLoadFeature.this.fetch(imageView, z, i, i2);
            }
        });
    }

    public final void fetch(final ImageView imageView, final boolean z, final int i, final int i2) {
        long jNanoTime = System.nanoTime();
        String strDecideUrl = "";
        if (this.mSimplifyLoadPath && Phenix.instance().isOptHomeCdnCache() && TextUtils.equals("homepage-ads", getPriorityModuleName())) {
            String str = HomeUrlCacheManager.getInstance().get(this.mUrl);
            if (TextUtils.isEmpty(str) || !str.endsWith("_.avif") || RemoteSoFetchHelper.getInstance().remoteSoLoadSuccess()) {
                strDecideUrl = str;
            }
        }
        if (TextUtils.isEmpty(strDecideUrl)) {
            if ((this.mSkipAutoSize == null && !TUrlImageView.isAutoSizeSkippedGlobally()) || (this.mSkipAutoSize != null && !this.mSkipAutoSize.booleanValue())) {
                if (this.mSimplifyLoadPath) {
                    strDecideUrl = ImageStrategyDecider.simpleDecideUrl(this.mUrl, Integer.valueOf(i), Integer.valueOf(i2), this.mStrategyConfig);
                } else {
                    strDecideUrl = ImageStrategyDecider.decideUrl(this.mUrl, Integer.valueOf(i), Integer.valueOf(i2), this.mStrategyConfig);
                }
            } else {
                strDecideUrl = this.mUrl;
            }
        }
        if (TextUtils.isEmpty(strDecideUrl)) {
            strDecideUrl = this.mUrl;
        }
        final long jNanoTime2 = System.nanoTime() - jNanoTime;
        TUrlImageView.getGlobalFinalUrlInspector();
        this.mLoadingUrl = strDecideUrl;
        this.mLoadState = z ? 4 : 1;
        ImageView host = getHost();
        if (host != null) {
            host.setTag(-308, "START");
        }
        if (this.mSimplifyLoadPath && Phenix.instance().isOptThreadDispatch() && RuntimeUtil.isMainThread()) {
            if (!shouldAsyncRequest(this.mUrl)) {
                realFetch(imageView, z, i, i2, this.mLoadingUrl, jNanoTime2);
                return;
            }
            this.mShouldAsync.set(true);
            fillImageDrawable(getHost(), null, false, this.mWhenNullClearImg);
            ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: com.taobao.uikit.extend.feature.features.ImageLoadFeature.5
                @Override // java.lang.Runnable
                public void run() {
                    ImageLoadFeature imageLoadFeature = ImageLoadFeature.this;
                    imageLoadFeature.realFetch(imageView, z, i, i2, imageLoadFeature.mLoadingUrl, jNanoTime2);
                }
            });
            return;
        }
        realFetch(imageView, z, i, i2, this.mLoadingUrl, jNanoTime2);
    }

    public final void realFetch(ImageView imageView, boolean z, int i, int i2, String str, long j) {
        ArrayList<String> highQualityWhiteList;
        ArrayList<String> heightScaleWhiteList;
        if (imageView == null) {
            return;
        }
        PhenixOptions phenixOptions = this.mNextPhenixOptions;
        if (phenixOptions == null) {
            phenixOptions = this.mGlobalPhenixOptions;
        }
        PhenixCreator phenixCreatorFailListener = Phenix.instance().with(this.mContext).load(getPriorityModuleName(), str).releasableDrawable(true).secondary(this.mCacheKey4PlaceHolder).sceneName(this.mSceneName).memOnly(z).succListener(this.mSuccListener).failListener(this.mFailListener);
        if (this.mSimplifyLoadPath && imageView.getWidth() == 0 && imageView.getHeight() == 0 && i > 0 && i2 > 0) {
            phenixCreatorFailListener.limitSize(i, i2);
        } else {
            phenixCreatorFailListener.limitSize(imageView);
        }
        this.mSuccListener.mCreator = phenixCreatorFailListener;
        this.mFailListener.mCreator = phenixCreatorFailListener;
        if (!this.mSimplifyLoadPath || (!this.mShouldAsync.get() && (this.mWhenNullClearImg || this.mPlaceHoldForeground != null))) {
            phenixCreatorFailListener.memCacheMissListener(this.mMemoryMissListener);
        }
        if (this.mShouldAsync.get()) {
            phenixCreatorFailListener.skipMemCache();
            this.mShouldAsync.set(false);
        }
        HashMap map = new HashMap();
        map.put("oriUrl", this.mUrl);
        map.put("time", Long.valueOf(System.currentTimeMillis()));
        TBImageLifeCycleMonitor.instance().onRequest(String.valueOf(phenixCreatorFailListener.m78580id()), str, map);
        if (phenixOptions != null) {
            phenixCreatorFailListener.preloadWithSmall(phenixOptions.isOpened(1)).scaleFromLarge(phenixOptions.isOpened(2)).bitmapProcessors(phenixOptions.bitmapProcessors).asThumbnail(phenixOptions.thumbnailType, phenixOptions.isOpened(16)).diskCachePriority(phenixOptions.diskCachePriority).schedulePriority(phenixOptions.schedulePriority).memoryCachePriority(phenixOptions.memoryCachePriority);
            if (phenixOptions.isOpened(4)) {
                phenixCreatorFailListener.skipCache();
            }
            if (phenixOptions.isOpened(8)) {
                phenixCreatorFailListener.onlyCache();
            }
            if (phenixOptions.isOpened(32)) {
                phenixCreatorFailListener.fuzzyMatchCache();
            }
            if (phenixOptions.isStrictMatchCache()) {
                phenixCreatorFailListener.strictMatchCache(true);
            }
            Map<String, String> loaderExtras = phenixOptions.getLoaderExtras();
            if (loaderExtras != null) {
                for (Map.Entry<String, String> entry : loaderExtras.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                        phenixCreatorFailListener.addLoaderExtra(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        if (!this.mUrl.equals(str)) {
            phenixCreatorFailListener.retryHandler(this.mRetryHandler.setRetryUrl(this.mUrl));
            this.mRetryHandler.seImageInfo(i, i2);
        }
        ImageStatistics statistics = phenixCreatorFailListener.getStatistics();
        if (statistics != null) {
            if (TUrlImageView.isAutoSizeSkippedGlobally() || (this.mSkipAutoSize != null && this.mSkipAutoSize.booleanValue())) {
                statistics.mSkipAutoSize = true;
            }
            ImageStrategyConfig imageStrategyConfig = this.mStrategyConfig;
            if (imageStrategyConfig != null && imageStrategyConfig.isSkipped()) {
                statistics.mSkipStrategyConfig = true;
            }
            statistics.mDecideUrlTime = j;
        }
        phenixCreatorFailListener.addLoaderExtra("origin_url", this.mUrl);
        ImageStrategyConfig imageStrategyConfig2 = this.mStrategyConfig;
        if (imageStrategyConfig2 != null) {
            String bizIdStr = imageStrategyConfig2.getBizIdStr();
            if (TextUtils.isEmpty(bizIdStr)) {
                bizIdStr = String.valueOf(this.mStrategyConfig.getBizId());
            }
            phenixCreatorFailListener.addLoaderExtra("bundle_biz_code", bizIdStr);
            if (!TextUtils.isEmpty(this.mStrategyConfig.getPtraceId())) {
                phenixCreatorFailListener.addLoaderExtra("p_trace_id", this.mStrategyConfig.getPtraceId());
            }
            if (this.mStrategyConfig.getOpenTraceContext() != null && this.mStrategyConfig.getOpenTraceContext().size() > 0) {
                phenixCreatorFailListener.setOpenTraceContext(this.mStrategyConfig.getOpenTraceContext());
            } else if (phenixOptions != null && phenixOptions.getOpenTraceContext() != null && phenixOptions.getOpenTraceContext().size() > 0) {
                phenixCreatorFailListener.setOpenTraceContext(phenixOptions.getOpenTraceContext());
            }
            if (!Phenix.instance().lowDeviceLevel()) {
                if (this.mStrategyConfig.isHeightScale()) {
                    ArrayList<String> heightScalePriorityWhiteList = Phenix.instance().getHeightScalePriorityWhiteList();
                    if (heightScalePriorityWhiteList != null && ((!TextUtils.isEmpty(bizIdStr) && heightScalePriorityWhiteList.contains(bizIdStr)) || heightScalePriorityWhiteList.contains(AtomString.ATOM__star_))) {
                        phenixCreatorFailListener.heightScale(true);
                    } else if (Phenix.instance().supportHighQualityAccess() && (heightScaleWhiteList = Phenix.instance().getHeightScaleWhiteList()) != null && ((!TextUtils.isEmpty(bizIdStr) && heightScaleWhiteList.contains(bizIdStr)) || heightScaleWhiteList.contains(AtomString.ATOM__star_))) {
                        phenixCreatorFailListener.heightScale(true);
                    }
                }
                if (this.mStrategyConfig.isForceHighQualityAccess()) {
                    ArrayList<String> highQualityPriorityWhiteList = Phenix.instance().getHighQualityPriorityWhiteList();
                    if (highQualityPriorityWhiteList != null && ((!TextUtils.isEmpty(bizIdStr) && highQualityPriorityWhiteList.contains(bizIdStr)) || highQualityPriorityWhiteList.contains(AtomString.ATOM__star_))) {
                        phenixCreatorFailListener.forceHighQualityAccess(true);
                    } else if (Phenix.instance().supportHighQualityAccess() && (highQualityWhiteList = Phenix.instance().getHighQualityWhiteList()) != null && ((!TextUtils.isEmpty(bizIdStr) && highQualityWhiteList.contains(bizIdStr)) || highQualityWhiteList.contains(AtomString.ATOM__star_))) {
                        phenixCreatorFailListener.forceHighQualityAccess(true);
                    }
                }
            }
        }
        if (this.mPreRender.get() && Phenix.instance().isNewCallbackMode() && !RuntimeUtil.isMainThread()) {
            FLog.m78598e(6, "Phenix", "DX-PRE-REND " + this.mSceneName + ", " + this.mUrl);
            this.mTicket = phenixCreatorFailListener.fetch(Thread.currentThread().getName(), Thread.currentThread().getId());
            this.mPreRender.set(false);
        } else {
            this.mTicket = phenixCreatorFailListener.fetch();
        }
        this.mTicket.setUrl(this.mUrl);
    }

    public final boolean isViewDrawableSameWith(ImageView imageView, Drawable drawable) {
        if (imageView instanceof TUrlImageView) {
            return ((TUrlImageView) imageView).isDrawableSameWith(drawable);
        }
        return imageView != null && imageView.getDrawable() == drawable;
    }

    public final boolean isViewBitmapDifferentWith(ImageView imageView, Bitmap bitmap) {
        if (imageView instanceof TUrlImageView) {
            return ((TUrlImageView) imageView).isViewBitmapDifferentWith(bitmap);
        }
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if ((drawable instanceof BitmapDrawable) && ((BitmapDrawable) drawable).getBitmap() != bitmap) {
                return true;
            }
        }
        return false;
    }

    public final void fillImageDrawable(ImageView imageView, BitmapDrawable bitmapDrawable, boolean z, boolean z2) {
        Drawable drawable;
        if (imageView == null) {
            return;
        }
        PhenixTicket phenixTicket = this.mLastResTicket;
        if (phenixTicket != null) {
            phenixTicket.cancel();
            this.mLastResTicket = null;
        }
        if (bitmapDrawable != null) {
            imageView.setImageDrawable(bitmapDrawable);
            int i = this.mKeepBackgroundState;
            if (i < 0 || (i == 0 && this.mPlaceHoldResourceId != 0)) {
                imageView.setBackgroundDrawable(null);
                return;
            }
            return;
        }
        if (z && z2) {
            imageView.setImageDrawable(null);
            int i2 = this.mErrorImageId;
            if (i2 == 0) {
                i2 = this.mPlaceHoldResourceId;
            }
            placeBgResImage(i2);
            return;
        }
        if ((z2 || isViewDrawableSameWith(imageView, null)) && (drawable = this.mPlaceHoldForeground) != null) {
            imageView.setImageDrawable(drawable);
        } else if (z2) {
            imageView.setImageDrawable(null);
            placeBgResImage(this.mPlaceHoldResourceId);
        }
    }

    public final void placeBgResImage(int i) {
        ImageView host = getHost();
        if (i == 0 || host == null) {
            return;
        }
        if (!RuntimeUtil.isPictureResource(this.mContext, i)) {
            host.setBackgroundResource(i);
        } else {
            this.mLastResTicket = Phenix.instance().with(this.mContext).load(SchemeInfo.wrapRes(i)).schedulePriority(4).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.uikit.extend.feature.features.ImageLoadFeature.6
                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
                    PassableBitmapDrawable passableBitmapDrawable;
                    ImageView host2 = ImageLoadFeature.this.getHost();
                    if (host2 == null || (passableBitmapDrawable = (PassableBitmapDrawable) succPhenixEvent.getDrawable()) == null) {
                        return false;
                    }
                    NinePatchDrawable ninePatchDrawableConvert2NinePatchDrawable = passableBitmapDrawable.convert2NinePatchDrawable();
                    if (ninePatchDrawableConvert2NinePatchDrawable != null) {
                        passableBitmapDrawable = ninePatchDrawableConvert2NinePatchDrawable;
                    }
                    host2.setBackgroundDrawable(passableBitmapDrawable);
                    return false;
                }
            }).fetch();
        }
    }

    public void setFadeIn(boolean z) {
        this.mFadeIn = z;
    }

    public void setWhenNullClearImg(boolean z) {
        this.mWhenNullClearImg = z;
    }

    public String getImageUrl() {
        return this.mUrl;
    }

    public String getLoadingUrl() {
        return this.mLoadingUrl;
    }

    public void setPriorityModuleName(String str) {
        this.mPriorityModuleName = str;
    }

    public void setPhenixOptions(PhenixOptions phenixOptions) {
        this.mGlobalPhenixOptions = phenixOptions;
    }

    public void simplifyLoadPath() {
        this.mSimplifyLoadPath = Phenix.instance().isSwitchToSimplePath();
    }

    public boolean shouldAsyncRequest(String str) {
        String strSubstring;
        boolean zInMemory;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ImageStrategyConfig imageStrategyConfig = this.mStrategyConfig;
        if (imageStrategyConfig != null) {
            String bizIdStr = imageStrategyConfig.getBizIdStr();
            if (TextUtils.isEmpty(bizIdStr)) {
                bizIdStr = String.valueOf(this.mStrategyConfig.getBizId());
            }
            if (TextUtils.equals(bizIdStr, "32001")) {
                return false;
            }
        }
        if (str.indexOf("?") > 0 || str.indexOf("#") > 0) {
            return false;
        }
        PhenixOptions phenixOptions = this.mNextPhenixOptions;
        if (phenixOptions != null && (phenixOptions.bitmapProcessors != null || phenixOptions.thumbnailType > 0)) {
            return false;
        }
        if (!str.startsWith("http") && !str.startsWith("//")) {
            return false;
        }
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf <= 0) {
            strSubstring = "";
        } else {
            strSubstring = str.substring(iLastIndexOf + 1);
        }
        if (TextUtils.isEmpty(strSubstring)) {
            return false;
        }
        Iterator<String> it = Phenix.instance().getLastedCacheKeyQueue().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (!TextUtils.isEmpty(next) && next.contains(strSubstring)) {
                z = true;
                break;
            }
        }
        if (!z && TextUtils.equals(getPriorityModuleName(), "homepage-ads")) {
            if (Phenix.instance().optHomeDecodeCache()) {
                zInMemory = HomePageCacheManager.getInstance().inMemory(this.mSceneName, strSubstring);
            } else {
                zInMemory = CacheManager.getInstance().inMemory(strSubstring);
            }
            if (zInMemory) {
                z = true;
            }
        }
        return !z;
    }

    public void setSceneName(String str) {
        this.mSceneName = str;
    }

    public void preRender(boolean z) {
        this.mPreRender.set(z);
    }

    public class ImageLoadFailListener implements IPhenixListener<FailPhenixEvent> {
        public PhenixCreator mCreator;

        public ImageLoadFailListener() {
        }

        @Override // com.taobao.phenix.intf.event.IPhenixListener
        public boolean onHappen(FailPhenixEvent failPhenixEvent) {
            UIKITLog.m78618d(TUrlImageView.LOG_TAG, "load image failed, state=%d, url=%s", Integer.valueOf(ImageLoadFeature.this.mLoadState), ImageLoadFeature.this.mUrl);
            int resultCode = failPhenixEvent.getResultCode();
            if (resultCode == -1 || resultCode == 404) {
                ImageLoadFeature.this.mNoRepeatOnError = true;
            } else {
                ImageLoadFeature.this.mNoRepeatOnError = false;
            }
            ImageView host = ImageLoadFeature.this.getHost();
            if (host != null) {
                host.setTag(-308, "ERROR");
            }
            failPhenixEvent.getTicket().setDone(true);
            ImageLoadFeature imageLoadFeature = ImageLoadFeature.this;
            imageLoadFeature.fillImageDrawable(imageLoadFeature.getHost(), null, true, ImageLoadFeature.this.mWhenNullClearImg);
            ImageLoadFeature.this.mLoadState = 3;
            IPhenixListener<FailPhenixEvent> iPhenixListener = ImageLoadFeature.this.mUserFailListener;
            if (iPhenixListener != null) {
                iPhenixListener.onHappen(failPhenixEvent);
            }
            HashMap map = new HashMap();
            map.put(Constant.KEY_RESULT_CODE, String.valueOf(failPhenixEvent.getResultCode()));
            map.put("time", Long.valueOf(System.currentTimeMillis()));
            map.put("oriUrl", ImageLoadFeature.this.mUrl);
            TBImageLifeCycleMonitor tBImageLifeCycleMonitorInstance = TBImageLifeCycleMonitor.instance();
            PhenixCreator phenixCreator = this.mCreator;
            tBImageLifeCycleMonitorInstance.onError(phenixCreator != null ? String.valueOf(phenixCreator.m78580id()) : "", failPhenixEvent.getUrl(), map);
            return true;
        }
    }

    public class ImageLoadSuccListener implements IPhenixListener<SuccPhenixEvent> {
        public boolean isInLayoutPass;
        public PhenixCreator mCreator;

        public ImageLoadSuccListener() {
        }

        @Override // com.taobao.phenix.intf.event.IPhenixListener
        public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
            return applyEvent(succPhenixEvent, succPhenixEvent.isImmediate());
        }

        public boolean applyEvent(final SuccPhenixEvent succPhenixEvent, boolean z) {
            String url = succPhenixEvent.getUrl();
            ImageView host = ImageLoadFeature.this.getHost();
            if (host != null) {
                host.setTag(-308, "END");
            }
            if (ImageLoadFeature.isViewTokenValid) {
                ImageLoadFeature.this.markHostView(ViewToken.APM_VIEW_TOKEN, "valid_view");
            }
            if (url != null && ImageLoadFeature.this.mLoadingUrl != null && !url.startsWith(ImageLoadFeature.this.mLoadingUrl)) {
                UIKITLog.m78621w(TUrlImageView.LOG_TAG, "callback url not match target url, callback=%s, target=%s", url, ImageLoadFeature.this.mLoadingUrl);
                return true;
            }
            final ImageView host2 = ImageLoadFeature.this.getHost();
            if (host2 == null) {
                ImageLoadFeature.this.mLoadState = 3;
                return false;
            }
            if (z && this.isInLayoutPass) {
                host2.post(new Runnable() { // from class: com.taobao.uikit.extend.feature.features.ImageLoadFeature.ImageLoadSuccListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ImageLoadSuccListener.this.applyEvent(succPhenixEvent, false);
                    }
                });
                return true;
            }
            ImageLoadFeature.this.mLoadState = 3;
            BitmapDrawable drawable = succPhenixEvent.getDrawable();
            if (drawable == null) {
                ImageLoadFeature imageLoadFeature = ImageLoadFeature.this;
                imageLoadFeature.fillImageDrawable(host2, null, false, imageLoadFeature.mWhenNullClearImg);
                return true;
            }
            boolean zIsIntermediate = succPhenixEvent.isIntermediate();
            ImageLoadFeature imageLoadFeature2 = ImageLoadFeature.this;
            boolean z2 = imageLoadFeature2.mFadeIn;
            if (imageLoadFeature2.isViewBitmapDifferentWith(host2, drawable.getBitmap())) {
                z2 = false;
            }
            if (!z && !zIsIntermediate && z2 && ImageLoadFeature.this.mLoadState != 2) {
                host2.setImageDrawable(drawable);
                ImageLoadFeature imageLoadFeature3 = ImageLoadFeature.this;
                ObjectAnimator objectAnimator = imageLoadFeature3.mAlphaAnim;
                if (objectAnimator != null) {
                    if (!objectAnimator.isRunning()) {
                        ImageLoadFeature.this.mAlphaAnim.start();
                    }
                } else {
                    imageLoadFeature3.mAlphaAnim = ObjectAnimator.ofInt(host2, "alpha", 0, 255);
                    ImageLoadFeature.this.mAlphaAnim.setInterpolator(new AccelerateInterpolator());
                    ImageLoadFeature.this.mAlphaAnim.setDuration(300L);
                    ImageLoadFeature.this.mAlphaAnim.addListener(new AnimatorListenerAdapter() { // from class: com.taobao.uikit.extend.feature.features.ImageLoadFeature.ImageLoadSuccListener.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            if (ImageLoadFeature.this.mKeepBackgroundState < 0 || (ImageLoadFeature.this.mKeepBackgroundState == 0 && ImageLoadFeature.this.mPlaceHoldResourceId != 0)) {
                                host2.setBackgroundDrawable(null);
                            }
                        }
                    });
                    ImageLoadFeature.this.mAlphaAnim.start();
                }
            } else {
                ImageLoadFeature imageLoadFeature4 = ImageLoadFeature.this;
                imageLoadFeature4.fillImageDrawable(host2, drawable, false, imageLoadFeature4.mWhenNullClearImg);
            }
            if (!zIsIntermediate) {
                succPhenixEvent.getTicket().setDone(true);
                if (succPhenixEvent.isNeedRefresh()) {
                    ImageLoadFeature.this.mLoadState = 5;
                } else {
                    ImageLoadFeature.this.mLoadState = 2;
                }
                IPhenixListener<SuccPhenixEvent> iPhenixListener = ImageLoadFeature.this.mUserSuccListener;
                if (iPhenixListener != null) {
                    iPhenixListener.onHappen(succPhenixEvent);
                }
            }
            HashMap map = new HashMap();
            map.put("intermediate", Boolean.valueOf(zIsIntermediate));
            map.put("animation", Boolean.valueOf(z2));
            map.put("time", Long.valueOf(System.currentTimeMillis()));
            TBImageLifeCycleMonitor tBImageLifeCycleMonitorInstance = TBImageLifeCycleMonitor.instance();
            PhenixCreator phenixCreator = this.mCreator;
            tBImageLifeCycleMonitorInstance.onFinished(phenixCreator != null ? String.valueOf(phenixCreator.m78580id()) : "", url, map);
            return true;
        }

        public void setIsInLayoutPass(boolean z) {
            this.isInLayoutPass = z;
        }
    }

    public class ImageRetryHandler implements IRetryHandlerOnFailure {
        public String defaultRetryUrl;
        public int height;
        public String retryUrl;
        public int width;

        public ImageRetryHandler() {
        }

        public ImageRetryHandler setRetryUrl(String str) {
            if (str != null && str.endsWith("END_IMAGE_URL")) {
                this.retryUrl = str.substring(0, str.length() - 13);
            } else {
                this.retryUrl = str;
            }
            return this;
        }

        public void seImageInfo(int i, int i2) {
            this.width = i;
            this.height = i2;
        }

        @Override // com.taobao.phenix.intf.event.IRetryHandlerOnFailure
        public String getRetryUrl(PhenixCreator phenixCreator, Throwable th) {
            if (!(th instanceof HttpCodeResponseException) || ((HttpCodeResponseException) th).getHttpCode() != 404) {
                return null;
            }
            ImageLoadFeature.this.mLoadingUrl = this.retryUrl;
            return this.retryUrl;
        }

        @Override // com.taobao.phenix.intf.event.IRetryHandlerOnFailure
        public Pair<String, String> getDefaultRetryUrlPair() {
            if (!RemoteSoFetchHelper.getInstance().remoteSoLoadSuccess()) {
                return null;
            }
            if (ImageLoadFeature.this.mStrategyConfig != null) {
                ImageLoadFeature.this.mStrategyConfig.setSkipAvif(true);
            } else {
                ImageLoadFeature.this.mStrategyConfig = ImageStrategyConfig.newBuilderWithName("default").skipAvif(true).build();
            }
            this.defaultRetryUrl = ImageStrategyDecider.decideUrl(ImageLoadFeature.this.mUrl, Integer.valueOf(this.width), Integer.valueOf(this.height), ImageLoadFeature.this.mStrategyConfig);
            String str = ImageLoadFeature.this.mLoadingUrl;
            ImageLoadFeature.this.mLoadingUrl = this.defaultRetryUrl;
            return new Pair<>(str, this.defaultRetryUrl);
        }
    }
}
