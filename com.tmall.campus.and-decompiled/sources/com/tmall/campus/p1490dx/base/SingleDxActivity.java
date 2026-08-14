package com.tmall.campus.p1490dx.base;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.fastjson.JSONObject;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamic.tempate.DTemplateManager;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.notification.DXNotificationResult;
import com.taobao.android.dinamicx.notification.IDXNotificationListener;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.tmall.campus.apicenter.ErrorCodeExtensionsKt;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SingleDxActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/dx")
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b'\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\u000fH&J\u000e\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\bH\u0014J\u0016\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/dx/base/SingleDxActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "engine", "Lcom/taobao/android/dinamicx/DinamicXEngine;", "notificationListener", "Lkotlin/Function1;", "Lcom/taobao/android/dinamicx/notification/DXNotificationResult;", "", "targetData", "Lcom/alibaba/fastjson/JSONObject;", "targetTemplate", "Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "createEngine", "getContainer", "Landroid/view/ViewGroup;", "getDxResponse", "Lcom/tmall/campus/dx/base/DxResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onDestroy, "parseDx", "response", "(Lcom/tmall/campus/dx/base/DxResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitTemplateAndData", "data", "Companion", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class SingleDxActivity extends BaseActivity {
    public DinamicXEngine engine;

    @NotNull
    public final Function1<DXNotificationResult, Unit> notificationListener = new Function1<DXNotificationResult, Unit>() { // from class: com.tmall.campus.dx.base.SingleDxActivity$notificationListener$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DXNotificationResult dXNotificationResult) {
            invoke2(dXNotificationResult);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull DXNotificationResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                return;
            }
            for (DXTemplateItem dXTemplateItem : result.finishedTemplateItems) {
                if (Intrinsics.areEqual(dXTemplateItem, this.this$0.targetTemplate)) {
                    JSONObject jSONObject = this.this$0.targetData;
                    if (jSONObject != null) {
                        SingleDxActivity singleDxActivity = this.this$0;
                        Intrinsics.checkNotNull(dXTemplateItem);
                        singleDxActivity.submitTemplateAndData(dXTemplateItem, jSONObject);
                        return;
                    }
                    return;
                }
            }
        }
    };

    @Nullable
    public JSONObject targetData;

    @Nullable
    public DXTemplateItem targetTemplate;

    /* JADX INFO: renamed from: com.tmall.campus.dx.base.SingleDxActivity$refresh$1 */
    /* JADX INFO: compiled from: SingleDxActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.dx.base.SingleDxActivity", m86453f = "SingleDxActivity.kt", m86454i = {0}, m86455l = {131, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA}, m86456m = "refresh$suspendImpl", m86457n = {"$this"}, m86458s = {"L$0"})
    public static final class C222131 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C222131(Continuation<? super C222131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SingleDxActivity.refresh$suspendImpl(SingleDxActivity.this, false, (Continuation<? super Unit>) this);
        }
    }

    @NotNull
    public abstract ViewGroup getContainer();

    @Nullable
    public abstract Object getDxResponse(@NotNull Continuation<? super DxResponse> continuation);

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        return refresh$suspendImpl(this, z, continuation);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showLoading();
        createEngine();
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C222111(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.dx.base.SingleDxActivity$onCreate$1 */
    /* JADX INFO: compiled from: SingleDxActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.dx.base.SingleDxActivity$onCreate$1", m86453f = "SingleDxActivity.kt", m86454i = {}, m86455l = {59, 60}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222111(Continuation<? super C222111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SingleDxActivity.this.new C222111(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                Logger.error("DX", "parseDx: " + e.getMessage(), new String[0]);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SingleDxActivity singleDxActivity = SingleDxActivity.this;
                this.label = 1;
                obj = singleDxActivity.getDxResponse(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            SingleDxActivity singleDxActivity2 = SingleDxActivity.this;
            this.label = 2;
            if (singleDxActivity2.parseDx((DxResponse) obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.dx.base.SingleDxActivity$parseDx$2 */
    /* JADX INFO: compiled from: SingleDxActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.dx.base.SingleDxActivity$parseDx$2", m86453f = "SingleDxActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DxResponse $response;
        int label;
        final /* synthetic */ SingleDxActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222122(DxResponse dxResponse, SingleDxActivity singleDxActivity, Continuation<? super C222122> continuation) {
            super(2, continuation);
            this.$response = dxResponse;
            this.this$0 = singleDxActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222122(this.$response, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222122) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DXTemplateItem template = this.$response.getTemplate();
            JSONObject data = this.$response.getData();
            if (template != null && DxUtilKt.isValidTarget(template) && data != null) {
                this.this$0.submitTemplateAndData(template, data);
                this.this$0.hideLoading();
                return Unit.INSTANCE;
            }
            this.this$0.hideLoading();
            ErrorCode errCode = this.$response.getErrCode();
            if (errCode == null) {
                return null;
            }
            this.this$0.showErrorView(ErrorCodeExtensionsKt.getErrorIcon(errCode), ErrorCodeExtensionsKt.getErrorMsg(errCode), ErrorCodeExtensionsKt.getErrorTip(errCode), ErrorCodeExtensionsKt.enableRetry(errCode));
            return Unit.INSTANCE;
        }
    }

    public final Object parseDx(DxResponse dxResponse, Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C222122(dxResponse, this, null), continuation);
    }

    public final void createEngine() {
        DinamicXEngine dinamicXEngine = new DinamicXEngine(new DXEngineConfig.Builder("campus").withDowngradeType(2).build());
        this.engine = dinamicXEngine;
        final Function1<DXNotificationResult, Unit> function1 = this.notificationListener;
        dinamicXEngine.registerNotificationListener(new IDXNotificationListener() { // from class: com.tmall.campus.dx.base.SingleDxActivity$$ExternalSyntheticLambda0
            @Override // com.taobao.android.dinamicx.notification.IDXNotificationListener
            public final void onNotificationListener(DXNotificationResult dXNotificationResult) {
                SingleDxActivity.createEngine$lambda$0(function1, dXNotificationResult);
            }
        });
        DTemplateManager.templateManagerWithModule("campus").setCacheStrategy(DTemplateManager.CacheStrategy.STRATEGY_DEFAULT);
        DXAppMonitor.setMonitorLevel(1);
    }

    public static final void createEngine$lambda$0(Function1 tmp0, DXNotificationResult dXNotificationResult) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(dXNotificationResult);
    }

    public final void submitTemplateAndData(DXTemplateItem targetTemplate, JSONObject data) {
        this.targetTemplate = targetTemplate;
        this.targetData = data;
        DinamicXEngine dinamicXEngine = this.engine;
        DinamicXEngine dinamicXEngine2 = null;
        if (dinamicXEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            dinamicXEngine = null;
        }
        DXTemplateItem dXTemplateItemFetchTemplate = dinamicXEngine.fetchTemplate(targetTemplate);
        if (dXTemplateItemFetchTemplate == null) {
            DinamicXEngine dinamicXEngine3 = this.engine;
            if (dinamicXEngine3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
            } else {
                dinamicXEngine2 = dinamicXEngine3;
            }
            dinamicXEngine2.downLoadTemplates(CollectionsKt__CollectionsJVMKt.listOf(targetTemplate));
            return;
        }
        if (dXTemplateItemFetchTemplate.version < targetTemplate.version) {
            DinamicXEngine dinamicXEngine4 = this.engine;
            if (dinamicXEngine4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                dinamicXEngine4 = null;
            }
            dinamicXEngine4.downLoadTemplates(CollectionsKt__CollectionsJVMKt.listOf(targetTemplate));
        }
        DinamicXEngine dinamicXEngine5 = this.engine;
        if (dinamicXEngine5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            dinamicXEngine5 = null;
        }
        DXRootView dXRootView = dinamicXEngine5.createView(this, dXTemplateItemFetchTemplate).result;
        if (dXRootView == null) {
            return;
        }
        DinamicXEngine dinamicXEngine6 = this.engine;
        if (dinamicXEngine6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
        } else {
            dinamicXEngine2 = dinamicXEngine6;
        }
        DXResult<DXRootView> dXResultRenderTemplate = dinamicXEngine2.renderTemplate(dXRootView, data);
        ViewGroup container = getContainer();
        container.removeAllViews();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        DXRootView dXRootView2 = dXResultRenderTemplate.result;
        if (dXRootView2 == null) {
            return;
        }
        container.addView(dXRootView2, layoutParams);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        DinamicXEngine dinamicXEngine = this.engine;
        DinamicXEngine dinamicXEngine2 = null;
        if (dinamicXEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            dinamicXEngine = null;
        }
        dinamicXEngine.onDestroy();
        DinamicXEngine dinamicXEngine3 = this.engine;
        if (dinamicXEngine3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
        } else {
            dinamicXEngine2 = dinamicXEngine3;
        }
        final Function1<DXNotificationResult, Unit> function1 = this.notificationListener;
        dinamicXEngine2.unRegisterNotificationListener(new IDXNotificationListener() { // from class: com.tmall.campus.dx.base.SingleDxActivity$$ExternalSyntheticLambda1
            @Override // com.taobao.android.dinamicx.notification.IDXNotificationListener
            public final void onNotificationListener(DXNotificationResult dXNotificationResult) {
                SingleDxActivity.onDestroy$lambda$1(function1, dXNotificationResult);
            }
        });
    }

    public static final void onDestroy$lambda$1(Function1 tmp0, DXNotificationResult dXNotificationResult) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(dXNotificationResult);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object refresh$suspendImpl(SingleDxActivity singleDxActivity, boolean z, Continuation<? super Unit> continuation) {
        C222131 c222131;
        if (continuation instanceof C222131) {
            c222131 = (C222131) continuation;
            int i = c222131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222131.label = i - Integer.MIN_VALUE;
            } else {
                c222131 = singleDxActivity.new C222131(continuation);
            }
        }
        Object dxResponse = c222131.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222131.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(dxResponse);
            singleDxActivity.showLoading();
            c222131.L$0 = singleDxActivity;
            c222131.label = 1;
            dxResponse = singleDxActivity.getDxResponse(c222131);
            if (dxResponse == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(dxResponse);
                return Unit.INSTANCE;
            }
            singleDxActivity = (SingleDxActivity) c222131.L$0;
            ResultKt.throwOnFailure(dxResponse);
        }
        c222131.L$0 = null;
        c222131.label = 2;
        if (singleDxActivity.parseDx((DxResponse) dxResponse, c222131) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
