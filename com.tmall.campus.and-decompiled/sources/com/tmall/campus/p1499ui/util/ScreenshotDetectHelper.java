package com.tmall.campus.p1499ui.util;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import com.alibaba.fastjson.JSON;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScreenshotDetectHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0006\u0018\u0000 &2\u00020\u0001:\u0002&'B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J\u0006\u0010\u001f\u001a\u00020\u001aJ\u0018\u0010 \u001a\u0004\u0018\u00010\u00122\u0006\u0010!\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020\u001aH\u0002J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010%\u001a\u00020\u001aR\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0017`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/ui/util/ScreenshotDetectHelper;", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "contentObserver", "com/tmall/campus/ui/util/ScreenshotDetectHelper$contentObserver$1", "Lcom/tmall/campus/ui/util/ScreenshotDetectHelper$contentObserver$1;", "getContext", "()Landroid/content/Context;", "handler", "Landroid/os/Handler;", "handlerThread", "Landroid/os/HandlerThread;", "listener", "Lcom/tmall/campus/ui/util/ScreenshotDetectHelper$ScreenshotDetectionListener;", "pathKeywords", "", "", "uriChangeJob", "Lkotlinx/coroutines/Job;", "uriJobMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "handleImageData", "", "data", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "isScreenshot", "registerScreenshotDetection", "resolveContentUri", "contentUri", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "safeParseKeyword", "setOnScreenshotListener", "unRegisterScreenshotDetection", "Companion", "ScreenshotDetectionListener", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ScreenshotDetectHelper {

    @NotNull
    public final ScreenshotDetectHelper$contentObserver$1 contentObserver;

    @NotNull
    public final Context context;

    @Nullable
    public Handler handler;

    @NotNull
    public HandlerThread handlerThread;

    @Nullable
    public ScreenshotDetectionListener listener;

    @NotNull
    public final List<String> pathKeywords;

    @Nullable
    public Job uriChangeJob;

    @NotNull
    public final HashMap<String, Boolean> uriJobMap;

    /* JADX INFO: compiled from: ScreenshotDetectHelper.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m86443d2 = {"Lcom/tmall/campus/ui/util/ScreenshotDetectHelper$ScreenshotDetectionListener;", "", "onScreenCaptureSuccess", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface ScreenshotDetectionListener {
        void onScreenCaptureSuccess();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.tmall.campus.ui.util.ScreenshotDetectHelper$contentObserver$1] */
    public ScreenshotDetectHelper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.handlerThread = new HandlerThread("content_observer");
        this.pathKeywords = new ArrayList();
        this.uriJobMap = new HashMap<>();
        this.handlerThread.start();
        final Handler handler = new Handler(this.handlerThread.getLooper());
        this.handler = handler;
        this.contentObserver = new ContentObserver(handler) { // from class: com.tmall.campus.ui.util.ScreenshotDetectHelper$contentObserver$1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange, @Nullable Uri uri) {
                Job job;
                Job job2;
                super.onChange(selfChange, uri);
                if (uri == null) {
                    return;
                }
                if (this.this$0.uriJobMap.containsKey(uri.toString()) && Intrinsics.areEqual(this.this$0.uriJobMap.get(uri.toString()), Boolean.TRUE)) {
                    return;
                }
                if (this.this$0.uriChangeJob != null && (((job = this.this$0.uriChangeJob) == null || !job.isCompleted()) && (job2 = this.this$0.uriChangeJob) != null)) {
                    Job.DefaultImpls.cancel$default(job2, null, 1, null);
                }
                ScreenshotDetectHelper screenshotDetectHelper = this.this$0;
                screenshotDetectHelper.uriChangeJob = CoroutineExtensionsKt.launch$default(screenshotDetectHelper.getContext(), Dispatchers.getMain(), (CoroutineStart) null, new ScreenshotDetectHelper$contentObserver$1$onChange$1(this.this$0, uri, null), 2, (Object) null);
            }
        };
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final void registerScreenshotDetection() {
        ContentResolver contentResolver = this.context.getContentResolver();
        if (contentResolver != null) {
            contentResolver.registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.contentObserver);
        }
    }

    public final void unRegisterScreenshotDetection() {
        this.uriJobMap.clear();
        ContentResolver contentResolver = this.context.getContentResolver();
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.contentObserver);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.util.ScreenshotDetectHelper$resolveContentUri$2 */
    /* JADX INFO: compiled from: ScreenshotDetectHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.util.ScreenshotDetectHelper$resolveContentUri$2", m86453f = "ScreenshotDetectHelper.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Uri $contentUri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C228662(Uri uri, Continuation<? super C228662> continuation) {
            super(2, continuation);
            this.$contentUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ScreenshotDetectHelper.this.new C228662(this.$contentUri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C228662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenshotDetectHelper.this.safeParseKeyword();
                return FileUtils.readFileFromUri$default(FileUtils.INSTANCE, ScreenshotDetectHelper.this.getContext(), this.$contentUri, null, "date_added desc limit 1", 4, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object resolveContentUri(Uri uri, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C228662(uri, null), continuation);
    }

    public final void handleImageData(String data, Uri uri) {
        if (data != null && isScreenshot(data)) {
            ScreenshotDetectionListener screenshotDetectionListener = this.listener;
            if (screenshotDetectionListener != null) {
                screenshotDetectionListener.onScreenCaptureSuccess();
            }
            KVPreferences.INSTANCE.put("last_screenshot_uri", uri.toString());
        }
    }

    public final void safeParseKeyword() {
        try {
            List array = JSON.parseArray(ConfigUtils.readStringConfig("screenshot_keyword", ""), String.class);
            this.pathKeywords.clear();
            List<String> list = this.pathKeywords;
            Intrinsics.checkNotNull(array);
            list.addAll(array);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean isScreenshot(String data) {
        String lowerCase = data.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Iterator<String> it = this.pathKeywords.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final void setOnScreenshotListener(@NotNull ScreenshotDetectionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
