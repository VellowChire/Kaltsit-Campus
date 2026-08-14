package com.tmall.campus.scancode.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.embed.WVEVManager;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.scancode.FlashMode;
import com.tmall.campus.scancode.bean.ScanResultEvent;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.EmbedViewExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EmbedCameraView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\n\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0015J\b\u0010\u0015\u001a\u00020\rH\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J1\u0010\u001b\u001a\u00020\u00172\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\u001d2\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u0017H\u0016J\b\u0010!\u001a\u00020\u0017H\u0016J\b\u0010\"\u001a\u00020\u0017H\u0002J\b\u0010#\u001a\u00020\u0017H\u0002J\b\u0010$\u001a\u00020\u0017H\u0002J\b\u0010%\u001a\u00020\u0017H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/scancode/widget/EmbedCameraView;", "Landroid/taobao/windvane/embed/BaseEmbedView;", "()V", "cameraView", "Lcom/tmall/campus/scancode/widget/CameraView;", "interVal", "", "Ljava/lang/Long;", "isFlashOn", "", "Ljava/lang/Boolean;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "generateView", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getViewType", "initParams", "", "onAttachedToWebView", MessageID.onDestroy, "onDetachedFromWebView", "onParamChanged", "keys", "", AtomString.ATOM_values, "([Ljava/lang/String;[Ljava/lang/String;)V", MessageID.onPause, "onResume", "registerEventListener", "updateCameraView", "updateInterval", "updateTorch", "Companion", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nEmbedCameraView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbedCameraView.kt\ncom/tmall/campus/scancode/widget/EmbedCameraView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,140:1\n1#2:141\n13374#3,3:142\n*S KotlinDebug\n*F\n+ 1 EmbedCameraView.kt\ncom/tmall/campus/scancode/widget/EmbedCameraView\n*L\n127#1:142,3\n*E\n"})
public final class EmbedCameraView extends BaseEmbedView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public CameraView cameraView;

    @Nullable
    public Long interVal;

    @Nullable
    public Boolean isFlashOn;

    /* JADX INFO: compiled from: EmbedCameraView.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/scancode/widget/EmbedCameraView$Companion;", "", "()V", "EVENT_SCAN_RESULT", "", "KEY_FLASH", "KEY_INTERVAL", "TAG", "TYPE", "register", "", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void register() {
            WVEVManager.registerEmbedView("camera", EmbedCameraView.class, false);
        }
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView
    @NotNull
    public String getViewType() {
        return "camera";
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView
    @SuppressLint({"SuspiciousIndentation"})
    @NotNull
    public View generateView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        this.cameraView = new CameraView(context);
        if (appCompatActivity != null) {
            CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C228301(null), 2, (Object) null);
        }
        CameraView cameraView = this.cameraView;
        if (cameraView != null) {
            return cameraView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraView");
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.scancode.widget.EmbedCameraView$generateView$1 */
    /* JADX INFO: compiled from: EmbedCameraView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.scancode.widget.EmbedCameraView$generateView$1", m86453f = "EmbedCameraView.kt", m86454i = {}, m86455l = {53}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C228301(Continuation<? super C228301> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EmbedCameraView.this.new C228301(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RTPermissions.requestCamera(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            EmbedCameraView.this.initParams();
            EmbedCameraView.this.registerEventListener();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initParams() {
        this.isFlashOn = Boolean.valueOf(Intrinsics.areEqual(EmbedViewExtensionsKt.parseStringParams(this, "flash"), FlashMode.TORCH_ON.getValue()));
        this.interVal = Long.valueOf(EmbedViewExtensionsKt.parseLongParams(this, "interval"));
        updateCameraView();
    }

    public final void updateCameraView() {
        updateTorch();
        updateInterval();
    }

    public final void updateTorch() {
        Boolean bool = this.isFlashOn;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            CameraView cameraView = this.cameraView;
            if (cameraView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraView");
                cameraView = null;
            }
            cameraView.setTorch(zBooleanValue);
        }
    }

    public final void updateInterval() {
        Long l = this.interVal;
        if ((l != null ? l.longValue() : 0L) < 2000) {
            this.interVal = 2000L;
        }
        Long l2 = this.interVal;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            CameraView cameraView = this.cameraView;
            if (cameraView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraView");
                cameraView = null;
            }
            cameraView.updateInterval(jLongValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerEventListener() {
        CameraView cameraView = this.cameraView;
        if (cameraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraView");
            cameraView = null;
        }
        cameraView.setOnScanResultListener(new Function1<String, Unit>() { // from class: com.tmall.campus.scancode.widget.EmbedCameraView.registerEventListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                WVStandardEventCenter.postNotificationToJS(EmbedCameraView.this.webView, "onScanCode", JSON.toJSONString(new ScanResultEvent(new ScanResultEvent.Detail(it))));
            }
        });
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView, android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        return super.execute(action, params, callback);
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onAttachedToWebView() {
        Log.d("EmbedCameraView", "onAttachedToWebView: ");
        super.onAttachedToWebView();
        CameraView cameraView = this.cameraView;
        if (cameraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraView");
            cameraView = null;
        }
        cameraView.onResume();
        Logger.INSTANCE.info("mixComponent", "camera", AVMDLDataLoader.KeyIsForbidByPassCookie, true, new String[0]);
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDetachedFromWebView() {
        Log.d("EmbedCameraView", "onDetachedFromWebView: ");
        super.onDetachedFromWebView();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onResume() {
        Log.d("EmbedCameraView", "onResume: ");
        super.onResume();
        CameraView cameraView = this.cameraView;
        if (cameraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraView");
            cameraView = null;
        }
        cameraView.onResume();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onPause() {
        Log.d("EmbedCameraView", "onPause: ");
        super.onPause();
        CameraView cameraView = this.cameraView;
        if (cameraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraView");
            cameraView = null;
        }
        cameraView.onPause();
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView, android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        Log.d("EmbedCameraView", "onDestroy: ");
        super.onDestroy();
        CameraView cameraView = this.cameraView;
        CameraView cameraView2 = null;
        if (cameraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraView");
            cameraView = null;
        }
        cameraView.onPause();
        CameraView cameraView3 = this.cameraView;
        if (cameraView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraView");
        } else {
            cameraView2 = cameraView3;
        }
        cameraView2.onDestroy();
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView, com.uc.webview.export.extension.IEmbedViewContainer.OnParamChangedListener
    public void onParamChanged(@Nullable String[] keys, @Nullable String[] values) {
        Log.d("EmbedCameraView", "onParamChanged: ");
        super.onParamChanged(keys, values);
        if (keys != null) {
            int length = keys.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                String str = keys[i];
                int i3 = i2 + 1;
                if (Intrinsics.areEqual(str, "flash")) {
                    this.isFlashOn = Boolean.valueOf(Intrinsics.areEqual(values != null ? values[i2] : null, FlashMode.TORCH_ON.getValue()));
                    updateTorch();
                } else if (Intrinsics.areEqual(str, "interval")) {
                    this.interVal = StringsKt__StringNumberConversionsKt.toLongOrNull(String.valueOf(values != null ? values[i2] : null));
                    updateInterval();
                }
                i++;
                i2 = i3;
            }
        }
    }
}
