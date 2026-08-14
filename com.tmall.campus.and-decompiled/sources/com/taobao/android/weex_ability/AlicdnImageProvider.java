package com.taobao.android.weex_ability;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.anythink.core.api.ATAdConst;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexTracing;
import com.taobao.phenix.animate.AnimatedImageDrawable;
import com.taobao.phenix.animate.AnimatedLoopListener;
import com.taobao.phenix.cache.disk.ThreadPoolExecutorFactory;
import com.taobao.phenix.cache.memory.ReleasableBitmapDrawable;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.PhenixCreator;
import com.taobao.phenix.intf.PhenixTicket;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.log.TLog;
import com.taobao.tao.util.ImageStrategyDecider;
import com.taobao.tao.util.TaobaoImageUrlStrategy;
import io.unicorn.plugin.image.ExternalAdapterImageBridge;
import io.unicorn.plugin.image.ExternalAdapterImageProvider;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
public class AlicdnImageProvider implements ExternalAdapterImageProvider {
    private static final String BIZ_ID = "71";
    private static final String TLOG_MODULE = "Weex/AlicdnImageProvider/";
    public static final int TYPE_DISK = 2;
    public static final int TYPE_MEMORY = 1;
    private static volatile ScheduledThreadPoolExecutor mScheduledThreadPool;
    private final double density = Resources.getSystem().getDisplayMetrics().density;
    private static final Handler mMainHandler = new Handler(Looper.getMainLooper());
    private static final ExecutorService sExecuteService = new ExecutorService() { // from class: com.taobao.android.weex_ability.AlicdnImageProvider.1
        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            WeexUtils.ASSERT(false);
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public List<Runnable> shutdownNow() {
            WeexUtils.ASSERT(false);
            return null;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            WeexUtils.ASSERT(false);
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            WeexUtils.ASSERT(false);
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
            WeexUtils.ASSERT(false);
            return false;
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> Future<T> submit(@NonNull Callable<T> callable) {
            WeexUtils.ASSERT(false);
            return null;
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> Future<T> submit(@NonNull Runnable runnable, T t) {
            WeexUtils.ASSERT(false);
            return null;
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public Future<?> submit(@NonNull Runnable runnable) {
            FutureTask futureTask = new FutureTask(runnable, null);
            futureTask.run();
            return futureTask;
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
            WeexUtils.ASSERT(false);
            return null;
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
            WeexUtils.ASSERT(false);
            return null;
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
            WeexUtils.ASSERT(false);
            return null;
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            WeexUtils.ASSERT(false);
            return null;
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    };

    public static class AlicdnAnimatedBitmap implements ExternalAdapterImageProvider.AnimatedBitmap, Drawable.Callback, AnimatedLoopListener {
        private final Bitmap bitmap;
        private Canvas currentFrameCanvas;
        private final AnimatedImageDrawable drawable;
        private AlicdnImageRequest request;
        private boolean skippedFirstFrame;
        private boolean isAnimatedEnd = false;
        private boolean isImageGifPaused = false;
        private boolean mImageAnimateIsLoop = false;
        private int mCacheType = 0;

        public AlicdnAnimatedBitmap(AnimatedImageDrawable animatedImageDrawable) {
            this.drawable = animatedImageDrawable;
            int intrinsicWidth = animatedImageDrawable.getIntrinsicWidth();
            int intrinsicHeight = animatedImageDrawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            this.bitmap = bitmapCreateBitmap;
            Canvas canvas = new Canvas();
            this.currentFrameCanvas = canvas;
            canvas.setBitmap(bitmapCreateBitmap);
            animatedImageDrawable.setBounds(new Rect(0, 0, intrinsicWidth, intrinsicHeight));
            animatedImageDrawable.setCallback(this);
            animatedImageDrawable.setAnimatedLoopListener(this);
            this.skippedFirstFrame = true;
        }

        public void setRequest(AlicdnImageRequest alicdnImageRequest) {
            this.request = alicdnImageRequest;
        }

        public void setCacheType(int i) {
            this.mCacheType = i;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
            this.bitmap.eraseColor(0);
            drawable.draw(this.currentFrameCanvas);
            if (this.skippedFirstFrame) {
                this.skippedFirstFrame = false;
                return;
            }
            ExternalAdapterImageProvider.Image image = new ExternalAdapterImageProvider.Image(this.bitmap, this.isAnimatedEnd);
            image.setCacheType(this.mCacheType);
            AlicdnImageRequest alicdnImageRequest = this.request;
            if (alicdnImageRequest != null) {
                alicdnImageRequest.finish(image);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
            AlicdnImageProvider.mMainHandler.postAtTime(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            AlicdnImageProvider.mMainHandler.removeCallbacks(runnable);
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.AnimatedBitmap
        public Bitmap getBufferBitmap() {
            return this.bitmap;
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.AnimatedBitmap
        public double getDuration() {
            return this.drawable.getDurationMs() / 1000.0f;
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.AnimatedBitmap
        public int getFrameCount() {
            return this.drawable.getFrameCount();
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.AnimatedBitmap
        public void start() {
            this.drawable.start();
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.AnimatedBitmap
        public void stop() {
            this.drawable.stop();
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.AnimatedBitmap
        public void pause() {
            if (this.mImageAnimateIsLoop && !this.isImageGifPaused) {
                this.isImageGifPaused = true;
                this.drawable.pause(false);
            }
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.AnimatedBitmap
        public void resume() {
            if (this.mImageAnimateIsLoop && this.isImageGifPaused) {
                this.isImageGifPaused = false;
                this.drawable.start();
            }
        }

        @Override // com.taobao.phenix.animate.AnimatedLoopListener
        public boolean onLoopCompleted(int i, int i2) {
            this.mImageAnimateIsLoop = i2 == 0;
            if (i2 == 0) {
                this.drawable.setAnimatedLoopListener(null);
                return true;
            }
            if (i2 > 0 && i >= i2) {
                this.isAnimatedEnd = true;
            }
            return true;
        }
    }

    public class AlicdnPhenixSuccListener implements IPhenixListener<SuccPhenixEvent> {
        private final String mParsedUrl;
        private final WeakReference<AlicdnImageRequest> request;

        public AlicdnPhenixSuccListener(@NonNull AlicdnImageRequest alicdnImageRequest, String str) {
            this.request = new WeakReference<>(alicdnImageRequest);
            this.mParsedUrl = str;
        }

        @Override // com.taobao.phenix.intf.event.IPhenixListener
        public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
            WeexTracing.sysTraceBegin("WeexImgEnd#" + this.mParsedUrl);
            try {
                AlicdnImageRequest alicdnImageRequest = this.request.get();
                if (alicdnImageRequest != null) {
                    ExternalAdapterImageProvider.Image image = null;
                    if (succPhenixEvent == null) {
                        alicdnImageRequest.finish(null);
                        return false;
                    }
                    if (succPhenixEvent.isIntermediate()) {
                        return false;
                    }
                    BitmapDrawable drawable = succPhenixEvent.getDrawable();
                    if (drawable != null) {
                        if (drawable instanceof AnimatedImageDrawable) {
                            AlicdnAnimatedBitmap alicdnAnimatedBitmap = new AlicdnAnimatedBitmap((AnimatedImageDrawable) drawable);
                            alicdnAnimatedBitmap.setRequest(alicdnImageRequest);
                            if (succPhenixEvent.isImmediate()) {
                                alicdnAnimatedBitmap.setCacheType(1);
                            } else if (succPhenixEvent.isFromDisk()) {
                                alicdnAnimatedBitmap.setCacheType(2);
                            }
                            image = new ExternalAdapterImageProvider.Image(alicdnAnimatedBitmap);
                        } else {
                            if (drawable instanceof ReleasableBitmapDrawable) {
                                ((ReleasableBitmapDrawable) drawable).downgrade2Passable();
                            }
                            Bitmap bitmap = drawable.getBitmap();
                            if (bitmap != null) {
                                image = new ExternalAdapterImageProvider.Image(bitmap);
                            }
                        }
                    }
                    if (image != null) {
                        if (succPhenixEvent.isImmediate()) {
                            WeexTracing.sysTraceBegin("WeexImg#Mem");
                            image.setCacheType(1);
                            WeexTracing.sysTraceEnd();
                        } else if (succPhenixEvent.isFromDisk()) {
                            WeexTracing.sysTraceBegin("WeexImg#Disk");
                            image.setCacheType(2);
                            WeexTracing.sysTraceEnd();
                        }
                    }
                    alicdnImageRequest.finish(image);
                }
                return false;
            } finally {
                WeexTracing.sysTraceEnd();
            }
        }
    }

    public class AlicdnPhenixFailListener implements IPhenixListener<FailPhenixEvent> {
        private final WeakReference<AlicdnImageProvider> provider;
        private final WeakReference<AlicdnImageRequest> request;

        public AlicdnPhenixFailListener(@NonNull AlicdnImageRequest alicdnImageRequest, AlicdnImageProvider alicdnImageProvider) {
            this.request = new WeakReference<>(alicdnImageRequest);
            this.provider = new WeakReference<>(alicdnImageProvider);
        }

        @Override // com.taobao.phenix.intf.event.IPhenixListener
        public boolean onHappen(FailPhenixEvent failPhenixEvent) {
            AlicdnImageRequest alicdnImageRequest = this.request.get();
            if (alicdnImageRequest != null) {
                TLog.loge(AlicdnImageProvider.this.getTLogModule(alicdnImageRequest.extraInfo), "onHappen/Failed", "[AliCDN] Request finish failed." + alicdnImageRequest.getUrl());
                AlicdnImageProvider alicdnImageProvider = this.provider.get();
                if (alicdnImageProvider == null || !alicdnImageRequest.canTryOriginUrl()) {
                    reportErrorException(failPhenixEvent.getResultCode(), alicdnImageRequest.getUrl(), alicdnImageRequest);
                    alicdnImageRequest.finish(null);
                } else {
                    if (alicdnImageRequest.isRetryUsePhenixUrl) {
                        alicdnImageProvider.retryRequest(alicdnImageRequest.getUrl(), alicdnImageRequest.getExtraInfo(), alicdnImageRequest);
                        return false;
                    }
                    alicdnImageRequest.changeToOriginUrl();
                    alicdnImageProvider.retryRequest(alicdnImageRequest.getOriginUrl(), alicdnImageRequest.getExtraInfo(), alicdnImageRequest);
                }
            }
            return false;
        }

        private void reportErrorException(int i, String str, AlicdnImageRequest alicdnImageRequest) {
            if (alicdnImageRequest != null) {
                try {
                    String str2 = alicdnImageRequest.getParameters().get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.INSTANCE_ID);
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    WeexPlatformCommonBridge.reportExceptionInnerInfo(Integer.parseInt(str2), WeexErrorType.IMAGE_ERROR.errCode, "IMG_" + i, str);
                } catch (Exception unused) {
                    MUSLog.m78524e("image report exception");
                }
            }
        }
    }

    public class AlicdnImageRequest implements ExternalAdapterImageProvider.Request {
        private Map<String, String> extraInfo;
        private boolean isRetryUsePhenixUrl;
        private final String originUrl;
        private Map<String, String> parameters;
        private final ExternalAdapterImageProvider.Response response;
        private WeakReference<PhenixTicket> ticket;
        private String url;
        private boolean canceled = false;
        private boolean isImagePrintLog = false;

        public AlicdnImageRequest(@NonNull String str, @NonNull String str2, @NonNull Map<String, String> map, @NonNull ExternalAdapterImageProvider.Response response, Map<String, String> map2) {
            this.url = str;
            this.originUrl = str2;
            this.extraInfo = map;
            this.response = response;
            this.parameters = map2;
        }

        public void setTicket(@NonNull PhenixTicket phenixTicket) {
            if (this.canceled) {
                return;
            }
            this.ticket = new WeakReference<>(phenixTicket);
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.Request
        public void cancel() {
            this.canceled = true;
            WeakReference<PhenixTicket> weakReference = this.ticket;
            if (weakReference != null) {
                PhenixTicket phenixTicket = weakReference.get();
                if (phenixTicket != null) {
                    phenixTicket.cancel();
                }
                this.ticket = null;
            }
        }

        public void finish(ExternalAdapterImageProvider.Image image) {
            if (!this.isImagePrintLog) {
                this.isImagePrintLog = true;
            }
            this.response.finish(image);
        }

        public String getUrl() {
            return this.url;
        }

        public void changeToOriginUrl() {
            this.url = this.originUrl;
        }

        public String getOriginUrl() {
            return this.originUrl;
        }

        public Map<String, String> getExtraInfo() {
            return this.extraInfo;
        }

        public Map<String, String> getParameters() {
            return this.parameters;
        }

        public boolean canTryOriginUrl() {
            return !this.originUrl.equals(this.url);
        }

        public void setIsRetryUsePhenixUrl(boolean z) {
            this.isRetryUsePhenixUrl = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0175  */
    @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ExternalAdapterImageProvider.Request request(@NonNull String str, int i, int i2, Map<String, String> map, Map<String, String> map2, @NonNull ExternalAdapterImageProvider.Response response) {
        boolean z;
        boolean zContains;
        int i3;
        boolean z2;
        int i4;
        String strDecideUrl;
        String str2;
        String str3;
        String str4;
        String str5 = str;
        if (str5.startsWith("//")) {
            str5 = "https:" + str5;
        }
        String str6 = str5;
        ImageStrategyConfig.Builder builderNewBuilderWithName = ImageStrategyConfig.newBuilderWithName("AliFlutter");
        boolean z3 = true;
        if (map != null) {
            String str7 = map.get("sharp");
            if (str7 != null) {
                if (str7.equals("Always")) {
                    builderNewBuilderWithName.enableSharpen(true);
                } else if (str7.equals("Never")) {
                    builderNewBuilderWithName.enableSharpen(false);
                }
            }
            String str8 = map.get(MUSConstants.QUALITY);
            if (str8 != null) {
                if (!str8.equals("Original")) {
                    if (str8.equals("Low")) {
                        builderNewBuilderWithName.setFinalImageQuality(TaobaoImageUrlStrategy.ImageQuality.q30);
                    } else if (str8.equals("Normal")) {
                        builderNewBuilderWithName.setFinalImageQuality(TaobaoImageUrlStrategy.ImageQuality.q60);
                    } else if (str8.equals("Medium")) {
                        builderNewBuilderWithName.setFinalImageQuality(TaobaoImageUrlStrategy.ImageQuality.q75);
                    } else if (str8.equals("High")) {
                        builderNewBuilderWithName.setFinalImageQuality(TaobaoImageUrlStrategy.ImageQuality.q90);
                    }
                    z = false;
                    str3 = map.get("webp");
                    if (str3 != null) {
                    }
                    str4 = map.get("blur-mode");
                    if (str4 != null) {
                    }
                } else {
                    z = true;
                    str3 = map.get("webp");
                    if (str3 != null) {
                    }
                    str4 = map.get("blur-mode");
                    if (str4 != null) {
                    }
                }
            } else {
                z = false;
                str3 = map.get("webp");
                if (str3 != null) {
                    if (str3.equals("Always")) {
                        builderNewBuilderWithName.enableWebP(true);
                        builderNewBuilderWithName.forceWebPOn(true);
                    } else if (str3.equals("Never")) {
                        builderNewBuilderWithName.enableWebP(false);
                    }
                }
                str4 = map.get("blur-mode");
                if (str4 != null) {
                    zContains = str4.contains("cdn");
                    switch (str4) {
                        case "cdn_b100":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b100);
                            break;
                        case "cdn_b150":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b150);
                            break;
                        case "cdn_b200":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b200);
                            break;
                        case "cdn_b250":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b250);
                            break;
                        case "cdn_b10":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b10);
                            break;
                        case "cdn_b20":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b20);
                            break;
                        case "cdn_b30":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b30);
                            break;
                        case "cdn_b40":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b40);
                            break;
                        case "cdn_b50":
                            builderNewBuilderWithName.setImageBlur(TaobaoImageUrlStrategy.ImageBlur.b50);
                            break;
                    }
                } else {
                    zContains = false;
                }
            }
        } else {
            z = false;
            zContains = false;
        }
        double d = this.density;
        if (map2 != null && (str2 = map2.get("scale")) != null) {
            try {
                d = Double.parseDouble(str2);
                if (d <= 0.0d) {
                    d = this.density;
                }
            } catch (NumberFormatException unused) {
                d = this.density;
            }
        }
        String lowerCase = str6.toLowerCase();
        if (lowerCase.endsWith("gif") || lowerCase.endsWith("apng")) {
            builderNewBuilderWithName.skip(true);
        }
        if (i2 != 0 && i != 0) {
            z3 = z;
        }
        if (Process.is64Bit()) {
            i3 = i;
            z2 = z3;
            i4 = i2;
        } else {
            i4 = i2 / 2;
            i3 = i / 2;
            builderNewBuilderWithName.setFinalImageQuality(TaobaoImageUrlStrategy.ImageQuality.q30);
            z2 = false;
        }
        if (z2) {
            strDecideUrl = str6;
        } else {
            strDecideUrl = ImageStrategyDecider.decideUrl(str6, Integer.valueOf(i3 <= 0 ? -1 : (int) (((double) i3) * d)), Integer.valueOf(i4 > 0 ? (int) (((double) i4) * d) : -1), builderNewBuilderWithName.build());
        }
        map2.get("id");
        TLog.loge(getTLogModule(map2), "Request", "[AliCDN] " + strDecideUrl);
        PhenixCreator phenixCreatorReleasableDrawable = Phenix.instance().load(strDecideUrl).releasableDrawable(false);
        String str9 = map.get("biz-name");
        if (TextUtils.isEmpty(str9)) {
            str9 = BIZ_ID;
        }
        phenixCreatorReleasableDrawable.addLoaderExtra("bundle_biz_code", str9);
        phenixCreatorReleasableDrawable.executorService(sExecuteService);
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            phenixCreatorReleasableDrawable.addLoaderExtra(entry.getKey(), entry.getValue());
        }
        if (!z2 && i3 > 0 && i4 > 0) {
            phenixCreatorReleasableDrawable.limitSize(null, (int) (((double) i3) * d), (int) (((double) i4) * d));
        }
        WeexTracing.sysTraceBegin("WeexImgStart#" + strDecideUrl);
        AlicdnImageRequest alicdnImageRequest = new AlicdnImageRequest(strDecideUrl, str6, map2, response, map);
        alicdnImageRequest.setIsRetryUsePhenixUrl(zContains);
        phenixCreatorReleasableDrawable.succListener(new AlicdnPhenixSuccListener(alicdnImageRequest, strDecideUrl));
        phenixCreatorReleasableDrawable.failListener(new AlicdnPhenixFailListener(alicdnImageRequest, this));
        alicdnImageRequest.setTicket(phenixCreatorReleasableDrawable.fetch());
        WeexTracing.sysTraceEnd();
        return alicdnImageRequest;
    }

    @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider
    public void dispatchAsyncThread(final long j) {
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: com.taobao.android.weex_ability.AlicdnImageProvider.2
            @Override // java.lang.Runnable
            public void run() {
                ExternalAdapterImageBridge.dispatchAsyncRequest(j);
            }
        });
    }

    public void retryRequest(@NonNull String str, Map<String, String> map, final AlicdnImageRequest alicdnImageRequest) {
        TLog.loge(getTLogModule(map), "onHappen/retryRequest", "[AliCDN] retryRequest. " + str);
        final PhenixCreator phenixCreatorReleasableDrawable = Phenix.instance().load(str).releasableDrawable(false);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                phenixCreatorReleasableDrawable.addLoaderExtra(entry.getKey(), entry.getValue());
            }
        }
        phenixCreatorReleasableDrawable.succListener(new AlicdnPhenixSuccListener(alicdnImageRequest, str));
        phenixCreatorReleasableDrawable.failListener(new AlicdnPhenixFailListener(alicdnImageRequest, null));
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.taobao.android.weex_ability.AlicdnImageProvider.3
            @Override // java.lang.Runnable
            public void run() {
                alicdnImageRequest.setTicket(phenixCreatorReleasableDrawable.fetch());
            }
        });
    }

    @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider
    public void log(String str) {
        TLog.loge(TLOG_MODULE, "AlicdnImageProvider", "[AliCDN] log. %s" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTLogModule(Map<String, String> map) {
        return TLOG_MODULE + getEngineId(map);
    }

    private String getEngineId(Map<String, String> map) {
        if (map != null) {
            return map.get("engine_id");
        }
        return "unknown";
    }
}
