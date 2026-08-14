package com.taobao.phenix.intf;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.phenix.bitmap.BitmapProcessor;
import com.taobao.phenix.cache.CacheKeyInspector;
import com.taobao.phenix.cache.memory.PassableBitmapDrawable;
import com.taobao.phenix.chain.NormalChainProducerSupplier;
import com.taobao.phenix.chain.PhenixLastConsumer;
import com.taobao.phenix.common.BizConstant;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.IRetryHandlerOnFailure;
import com.taobao.phenix.intf.event.MemCacheMissPhenixEvent;
import com.taobao.phenix.intf.event.PhenixEvent;
import com.taobao.phenix.intf.event.ProgressPhenixEvent;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.phenix.strategy.ModuleStrategy;
import com.taobao.rxm.produce.Producer;
import com.taobao.rxm.schedule.CustomScheduler;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.rxm.schedule.SchedulerSupplier;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixCreator extends AbsPhenixCreator {
    public static int[] gScreenSize;
    public ExecutorService executorService;
    public IPhenixListener<PhenixEvent> mCancelListener;
    public Drawable mErrorDrawable;
    public int mErrorResId;
    public IPhenixListener<FailPhenixEvent> mFailListener;
    public Handler mHandler;
    public final ImageRequest mImageRequest;
    public WeakReference<ImageView> mIntoImageRef;
    public IPhenixListener<MemCacheMissPhenixEvent> mMemMissListener;
    public Drawable mPlaceholderDrawable;
    public int mPlaceholderResId;
    public IPhenixListener<ProgressPhenixEvent> mProgressListener;
    public IRetryHandlerOnFailure mRetryHandlerOnFailure;
    public IPhenixListener<SuccPhenixEvent> mSuccessListener;

    @Deprecated
    public PhenixCreator notSharedDrawable(boolean z) {
        return this;
    }

    public PhenixCreator(ModuleStrategy moduleStrategy, String str, CacheKeyInspector cacheKeyInspector) {
        ImageRequest imageRequest = new ImageRequest(str, cacheKeyInspector, Phenix.instance().isGenericTypeCheckEnabled());
        this.mImageRequest = imageRequest;
        if (moduleStrategy != null) {
            imageRequest.setModuleName(moduleStrategy.name);
            imageRequest.setSchedulePriority(moduleStrategy.schedulePriority);
            imageRequest.setMemoryCachePriority(moduleStrategy.memoryCachePriority);
            imageRequest.setDiskCachePriority(moduleStrategy.diskCachePriority);
            preloadWithSmall(moduleStrategy.preloadWithSmall);
            scaleFromLarge(moduleStrategy.scaleFromLarge);
            return;
        }
        preloadWithSmall(Phenix.instance().isPreloadWithLowImage());
        scaleFromLarge(Phenix.instance().isScaleWithLargeImage());
    }

    public String url() {
        return this.mImageRequest.getImageUriInfo().getPath();
    }

    /* JADX INFO: renamed from: id */
    public int m78580id() {
        ImageRequest imageRequest = this.mImageRequest;
        if (imageRequest != null) {
            return imageRequest.getId();
        }
        return -1;
    }

    public ImageStatistics getStatistics() {
        ImageRequest imageRequest = this.mImageRequest;
        if (imageRequest != null) {
            return imageRequest.getStatistics();
        }
        return null;
    }

    public PhenixCreator sceneName(String str) {
        ImageRequest imageRequest = this.mImageRequest;
        if (imageRequest != null) {
            imageRequest.setSceneName(str);
        }
        return this;
    }

    public PhenixCreator placeholder(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        }
        if (this.mPlaceholderDrawable != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.mPlaceholderResId = i;
        return this;
    }

    public PhenixCreator placeholder(Drawable drawable) {
        if (this.mPlaceholderResId != 0) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.mPlaceholderDrawable = drawable;
        return this;
    }

    public PhenixCreator error(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Error image resource invalid.");
        }
        if (this.mErrorDrawable != null) {
            throw new IllegalStateException("Error image already set.");
        }
        this.mErrorResId = i;
        return this;
    }

    public PhenixCreator error(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Error image may not be null.");
        }
        if (this.mErrorResId != 0) {
            throw new IllegalStateException("Error image already set.");
        }
        this.mErrorDrawable = drawable;
        return this;
    }

    public PhenixCreator onlyCache() {
        this.mImageRequest.onlyCache(true);
        return this;
    }

    public static int[] getScreenSize(Context context) {
        if (gScreenSize == null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            gScreenSize = new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        }
        return gScreenSize;
    }

    public PhenixCreator memOnly(boolean z) {
        this.mImageRequest.memoryOnly(z);
        return this;
    }

    public PhenixCreator skipCache() {
        this.mImageRequest.skipCache();
        return this;
    }

    public PhenixCreator skipMemCache() {
        this.mImageRequest.skipMemOnly(true);
        return this;
    }

    public PhenixCreator preloadWithSmall(boolean z) {
        this.mImageRequest.allowSizeLevel(z, 2);
        return this;
    }

    public PhenixCreator scaleFromLarge(boolean z) {
        this.mImageRequest.allowSizeLevel(z, 4);
        return this;
    }

    public PhenixCreator memoryCachePriority(int i) {
        this.mImageRequest.setMemoryCachePriority(i);
        return this;
    }

    public PhenixCreator diskCachePriority(int i) {
        this.mImageRequest.setDiskCachePriority(i);
        return this;
    }

    public PhenixCreator schedulePriority(int i) {
        this.mImageRequest.setSchedulePriority(i);
        return this;
    }

    public PhenixCreator fuzzyMatchCache() {
        this.mImageRequest.setFuzzyMatchCache(true);
        return this;
    }

    public PhenixCreator releasableDrawable(boolean z) {
        this.mImageRequest.releasableDrawableSpecified(z);
        return this;
    }

    public PhenixCreator asThumbnail(int i, boolean z) {
        if (i == 1 || i == 3) {
            this.mImageRequest.asThumbnail(i, z);
        }
        return this;
    }

    public PhenixCreator bitmapProcessors(BitmapProcessor... bitmapProcessorArr) {
        if (bitmapProcessorArr != null && bitmapProcessorArr.length > 0) {
            this.mImageRequest.setBitmapProcessors(bitmapProcessorArr);
        }
        return this;
    }

    public PhenixCreator forceAnimationToBeStatic(boolean z) {
        this.mImageRequest.forceAnimationStatic(z);
        return this;
    }

    public PhenixCreator secondary(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mImageRequest.setSecondaryPath(str);
        }
        return this;
    }

    public PhenixCreator strictMatchCache(boolean z) {
        this.mImageRequest.strictMatchCache(z);
        return this;
    }

    @Deprecated
    public PhenixCreator setCacheKey4PlaceHolder(String str) {
        secondary(str);
        return this;
    }

    public PhenixCreator addLoaderExtra(String str, String str2) {
        this.mImageRequest.addLoaderExtra(str, str2);
        if (Phenix.instance().supportIndependentCache() && "bundle_biz_code".equals(str) && !TextUtils.isEmpty(str2)) {
            String[] strArr = BizConstant.INDEPENDENT_STORAGE_BIZS;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (TextUtils.equals(strArr[i], str2)) {
                    UnitedLog.m78573e("PhenixCreator", "image independent Cache bizId=%s", str2);
                    this.mImageRequest.setDiskCachePriority(102);
                    break;
                }
                i++;
            }
        }
        return this;
    }

    public PhenixCreator setOpenTraceContext(Map<String, String> map) {
        this.mImageRequest.setOpenTraceContext(map);
        return this;
    }

    public PhenixCreator failListener(IPhenixListener<FailPhenixEvent> iPhenixListener) {
        this.mFailListener = iPhenixListener;
        return this;
    }

    public PhenixCreator succListener(IPhenixListener<SuccPhenixEvent> iPhenixListener) {
        this.mSuccessListener = iPhenixListener;
        return this;
    }

    public PhenixCreator retryHandler(IRetryHandlerOnFailure iRetryHandlerOnFailure) {
        this.mRetryHandlerOnFailure = iRetryHandlerOnFailure;
        return this;
    }

    public PhenixCreator memCacheMissListener(IPhenixListener<MemCacheMissPhenixEvent> iPhenixListener) {
        this.mMemMissListener = iPhenixListener;
        return this;
    }

    public PhenixCreator executorService(ExecutorService executorService) {
        this.executorService = executorService;
        return this;
    }

    public PhenixCreator forceHighQualityAccess(boolean z) {
        if (!Phenix.instance().lowDeviceLevel() && !TextUtils.isEmpty(url()) && url().contains("0x0q0")) {
            this.mImageRequest.setForceHighQualityAccess(z);
        }
        return this;
    }

    public PhenixCreator heightScale(boolean z) {
        if (!Phenix.instance().lowDeviceLevel()) {
            this.mImageRequest.heightScale(z);
        }
        return this;
    }

    public PhenixTicket into(ImageView imageView) {
        return into(imageView, 1.0f);
    }

    public PhenixTicket into(ImageView imageView, float f) {
        limitSize(imageView);
        if (f > 1.0f) {
            this.mImageRequest.setMaxViewWidth((int) (r0.getMaxViewWidth() / f));
            this.mImageRequest.setMaxViewHeight((int) (r0.getMaxViewHeight() / f));
        }
        return fetchInto(imageView);
    }

    public PhenixTicket into(ImageView imageView, int i, int i2) {
        limitSize(imageView, i, i2);
        return fetchInto(imageView);
    }

    public PhenixCreator limitSize(View view) {
        int[] screenSize = getScreenSize(view.getContext());
        return limitSize(view, screenSize[0], screenSize[1]);
    }

    public PhenixCreator limitSize(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            int i3 = layoutParams.width;
            if (i3 > 0) {
                this.mImageRequest.setMaxViewWidth(i3);
            } else if (i3 != -2) {
                this.mImageRequest.setMaxViewWidth(view.getWidth());
            }
            int i4 = layoutParams.height;
            if (i4 > 0) {
                this.mImageRequest.setMaxViewHeight(i4);
            } else if (i4 != -2) {
                this.mImageRequest.setMaxViewHeight(view.getHeight());
            }
        }
        if (this.mImageRequest.getMaxViewWidth() <= 0) {
            this.mImageRequest.setMaxViewWidth(i);
        }
        if (this.mImageRequest.getMaxViewHeight() <= 0) {
            this.mImageRequest.setMaxViewHeight(i2);
        }
        return this;
    }

    public PhenixCreator limitSize(int i, int i2) {
        this.mImageRequest.setMaxViewWidth(i);
        this.mImageRequest.setMaxViewHeight(i2);
        return this;
    }

    public final PhenixTicket fetchInto(ImageView imageView) {
        this.mIntoImageRef = new WeakReference<>(imageView);
        return failListener(new IPhenixListener<FailPhenixEvent>() { // from class: com.taobao.phenix.intf.PhenixCreator.3
            @Override // com.taobao.phenix.intf.event.IPhenixListener
            public boolean onHappen(FailPhenixEvent failPhenixEvent) {
                ImageView imageView2;
                if (PhenixCreator.this.mIntoImageRef == null || (imageView2 = (ImageView) PhenixCreator.this.mIntoImageRef.get()) == null) {
                    return false;
                }
                if (PhenixCreator.this.mErrorResId != 0) {
                    imageView2.setImageResource(PhenixCreator.this.mErrorResId);
                    return true;
                }
                if (PhenixCreator.this.mErrorDrawable == null) {
                    return true;
                }
                imageView2.setImageDrawable(PhenixCreator.this.mErrorDrawable);
                return true;
            }
        }).memCacheMissListener(new IPhenixListener<MemCacheMissPhenixEvent>() { // from class: com.taobao.phenix.intf.PhenixCreator.2
            @Override // com.taobao.phenix.intf.event.IPhenixListener
            public boolean onHappen(MemCacheMissPhenixEvent memCacheMissPhenixEvent) {
                ImageView imageView2;
                if (PhenixCreator.this.mIntoImageRef == null || (imageView2 = (ImageView) PhenixCreator.this.mIntoImageRef.get()) == null) {
                    return false;
                }
                if (PhenixCreator.this.mPlaceholderResId != 0) {
                    imageView2.setImageResource(PhenixCreator.this.mPlaceholderResId);
                    return true;
                }
                if (PhenixCreator.this.mPlaceholderDrawable == null) {
                    return true;
                }
                imageView2.setImageDrawable(PhenixCreator.this.mPlaceholderDrawable);
                return true;
            }
        }).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.phenix.intf.PhenixCreator.1
            @Override // com.taobao.phenix.intf.event.IPhenixListener
            public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
                ImageView imageView2;
                if (PhenixCreator.this.mIntoImageRef == null || (imageView2 = (ImageView) PhenixCreator.this.mIntoImageRef.get()) == null) {
                    return false;
                }
                if (succPhenixEvent.getDrawable() == null) {
                    return true;
                }
                imageView2.setImageDrawable(succPhenixEvent.getDrawable());
                return true;
            }
        }).fetch();
    }

    public PhenixTicket fetch() {
        return fetch("", -1L);
    }

    public PhenixTicket fetch(String str, long j) {
        Scheduler customScheduler;
        String str2;
        ArrayList<String> heightScaleWhiteList;
        ArrayList<String> highQualityWhiteList;
        PhenixTicket phenixTicket = this.mImageRequest.getPhenixTicket();
        if (TextUtils.isEmpty(this.mImageRequest.getPath())) {
            IPhenixListener<FailPhenixEvent> iPhenixListener = this.mFailListener;
            if (iPhenixListener != null) {
                iPhenixListener.onHappen(new FailPhenixEvent(phenixTicket));
            }
            return phenixTicket;
        }
        if (!TextUtils.isEmpty(str) && j != -1) {
            this.mImageRequest.setRequestThreadName(str);
            this.mImageRequest.setRequestThreadId(j);
        }
        Map<String, String> loaderExtras = this.mImageRequest.getLoaderExtras();
        if (loaderExtras != null && (str2 = loaderExtras.get("bundle_biz_code")) != null) {
            this.mImageRequest.getStatistics().mBizId = str2;
            if (!TextUtils.isEmpty(str2)) {
                if (this.mImageRequest.isAccessHighQuality()) {
                    ArrayList<String> highQualityPriorityWhiteList = Phenix.instance().getHighQualityPriorityWhiteList();
                    if (highQualityPriorityWhiteList != null && ((!TextUtils.isEmpty(str2) && highQualityPriorityWhiteList.contains(str2)) || highQualityPriorityWhiteList.contains(AtomString.ATOM__star_))) {
                        this.mImageRequest.getStatistics().mHighQuality = true;
                    } else if (Phenix.instance().supportHighQualityAccess() && (highQualityWhiteList = Phenix.instance().getHighQualityWhiteList()) != null && highQualityWhiteList.size() > 0 && (highQualityWhiteList.contains(str2) || highQualityWhiteList.contains(AtomString.ATOM__star_))) {
                        this.mImageRequest.getStatistics().mHighQuality = true;
                    }
                }
                if (this.mImageRequest.isHeightScale()) {
                    ArrayList<String> heightScalePriorityWhiteList = Phenix.instance().getHeightScalePriorityWhiteList();
                    if (heightScalePriorityWhiteList != null && ((!TextUtils.isEmpty(str2) && heightScalePriorityWhiteList.contains(str2)) || heightScalePriorityWhiteList.contains(AtomString.ATOM__star_))) {
                        this.mImageRequest.getStatistics().mHeightScale = true;
                    } else if (Phenix.instance().supportHighQualityAccess() && (heightScaleWhiteList = Phenix.instance().getHeightScaleWhiteList()) != null && heightScaleWhiteList.size() > 0 && (heightScaleWhiteList.contains(str2) || heightScaleWhiteList.contains(AtomString.ATOM__star_))) {
                        this.mImageRequest.getStatistics().mHeightScale = true;
                    }
                }
            }
        }
        NormalChainProducerSupplier producerSupplier = Phenix.instance().getProducerSupplier();
        Producer<PassableBitmapDrawable, ImageRequest> producer = producerSupplier.get();
        SchedulerSupplier schedulerSupplierUsedInProducer = producerSupplier.getSchedulerSupplierUsedInProducer();
        ImageRequest imageRequest = this.mImageRequest;
        Phenix.instance().getImageFlowMonitor();
        PhenixLastConsumer phenixLastConsumer = new PhenixLastConsumer(imageRequest, this, null, schedulerSupplierUsedInProducer, Phenix.instance().getImageDecodingListener());
        Handler handler = this.mHandler;
        if (handler != null) {
            customScheduler = new CustomScheduler(handler);
        } else {
            ExecutorService executorService = this.executorService;
            customScheduler = executorService != null ? new CustomScheduler(executorService) : schedulerSupplierUsedInProducer.forUiThread();
        }
        producer.produceResults(phenixLastConsumer.consumeOn(customScheduler));
        return phenixTicket;
    }

    public IPhenixListener<FailPhenixEvent> getFailureListener() {
        return this.mFailListener;
    }

    public IPhenixListener<SuccPhenixEvent> getSuccessListener() {
        return this.mSuccessListener;
    }

    public IPhenixListener<MemCacheMissPhenixEvent> getMemCacheMissListener() {
        return this.mMemMissListener;
    }

    public IRetryHandlerOnFailure getRetryHandlerOnFailure() {
        return this.mRetryHandlerOnFailure;
    }

    public IPhenixListener<PhenixEvent> getCancelListener() {
        return this.mCancelListener;
    }

    public IPhenixListener<ProgressPhenixEvent> getProgressListener() {
        return this.mProgressListener;
    }

    @Deprecated
    public PhenixCreator setImageStrategyInfo(Object obj) {
        if (obj != null) {
            addLoaderExtra("bundle_biz_code", obj.toString());
        }
        return this;
    }
}
