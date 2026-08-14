package com.tmall.campus.p1490dx.base;

import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.didi.drouter.annotation.Router;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamic.tempate.DTemplateManager;
import com.taobao.android.dinamicx.DXAbsEventHandler;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.notification.DXNotificationResult;
import com.taobao.android.dinamicx.notification.DXTemplateUpdateRequest;
import com.taobao.android.dinamicx.notification.IDXNotificationListener;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1490dx.R$id;
import com.tmall.campus.p1490dx.R$layout;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DxPreviewActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/dx/dxPreview")
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b(\u0010\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\tR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/dx/base/DxPreviewActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/alibaba/fastjson/JSONObject;", "jsonObject", "Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "getDinamicTemplate", "(Lcom/alibaba/fastjson/JSONObject;)Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "", "initView", "()V", WeexContainerFragment.KEY_INIT_DATA, "", "getLayoutId", "()I", "", "getTrackPageName", "()Ljava/lang/Void;", "downLoadData", "downLoadTemplate", "Lcom/taobao/android/dinamicx/DinamicXEngine;", "engine", "Lcom/taobao/android/dinamicx/DinamicXEngine;", "Lcom/taobao/android/dinamic/tempate/DTemplateManager$CacheStrategy;", "cacheStrategy", "Lcom/taobao/android/dinamic/tempate/DTemplateManager$CacheStrategy;", "Landroidx/recyclerview/widget/RecyclerView;", "templateRecyclerView$delegate", "Lkotlin/Lazy;", "getTemplateRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "templateRecyclerView", "Lcom/tmall/campus/dx/base/NormalDxAdapter;", "templateAdapter", "Lcom/tmall/campus/dx/base/NormalDxAdapter;", "Lcom/alibaba/fastjson/JSONArray;", "jsonArray", "Lcom/alibaba/fastjson/JSONArray;", "", "dataUrl", "Ljava/lang/String;", "<init>", "Companion", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DxPreviewActivity extends BaseActivity {

    @Nullable
    public DTemplateManager.CacheStrategy cacheStrategy;
    public DinamicXEngine engine;

    @Nullable
    public JSONArray jsonArray;
    public NormalDxAdapter templateAdapter;

    /* JADX INFO: renamed from: templateRecyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy templateRecyclerView = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.dx.base.DxPreviewActivity$templateRecyclerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final RecyclerView invoke() {
            return (RecyclerView) this.this$0.findViewById(R$id.rv_template);
        }
    });

    @NotNull
    public String dataUrl = "";

    @Nullable
    /* JADX INFO: renamed from: getTrackPageName, reason: collision with other method in class */
    public Void m87380getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    public /* bridge */ /* synthetic */ String getTrackPageName() {
        return (String) m87380getTrackPageName();
    }

    public final RecyclerView getTemplateRecyclerView() {
        Object value = this.templateRecyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        this.engine = new DinamicXEngine(new DXEngineConfig.Builder("campus").withDowngradeType(2).build());
        getTemplateRecyclerView().setLayoutManager(new LinearLayoutManager(this));
        DinamicXEngine dinamicXEngine = this.engine;
        DinamicXEngine dinamicXEngine2 = null;
        if (dinamicXEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            dinamicXEngine = null;
        }
        this.templateAdapter = new NormalDxAdapter(this, dinamicXEngine);
        RecyclerView templateRecyclerView = getTemplateRecyclerView();
        NormalDxAdapter normalDxAdapter = this.templateAdapter;
        if (normalDxAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateAdapter");
            normalDxAdapter = null;
        }
        templateRecyclerView.setAdapter(normalDxAdapter);
        DinamicXEngine dinamicXEngine3 = this.engine;
        if (dinamicXEngine3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            dinamicXEngine3 = null;
        }
        dinamicXEngine3.registerNotificationListener(new IDXNotificationListener() { // from class: com.tmall.campus.dx.base.DxPreviewActivity$$ExternalSyntheticLambda0
            @Override // com.taobao.android.dinamicx.notification.IDXNotificationListener
            public final void onNotificationListener(DXNotificationResult dXNotificationResult) {
                DxPreviewActivity.initView$lambda$0(this.f$0, dXNotificationResult);
            }
        });
        DinamicXEngine dinamicXEngine4 = this.engine;
        if (dinamicXEngine4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
        } else {
            dinamicXEngine2 = dinamicXEngine4;
        }
        dinamicXEngine2.registerEventHandler(19617645772065L, new DXAbsEventHandler() { // from class: com.tmall.campus.dx.base.DxPreviewActivity.initView.2
            @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.IDXEventHandler
            public void handleEvent(@NotNull DXEvent event, @Nullable Object[] args, @NotNull DXRuntimeContext runtimeContext) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(runtimeContext, "runtimeContext");
                String string = null;
                if (args != null) {
                    Iterator it = ArrayIteratorKt.iterator(args);
                    while (it.hasNext()) {
                        Object next = it.next();
                        StringBuilder sb = new StringBuilder();
                        sb.append(next);
                        sb.append(DinamicTokenizer.TokenCMA);
                        string = sb.toString();
                    }
                }
                Toast.makeText(DxPreviewActivity.this, "收到点击参数为：" + string, 1).show();
            }
        });
        this.cacheStrategy = DTemplateManager.CacheStrategy.STRATEGY_DEFAULT;
        DTemplateManager.templateManagerWithModule("campus").setCacheStrategy(this.cacheStrategy);
        DXAppMonitor.setMonitorLevel(1);
    }

    public static final void initView$lambda$0(DxPreviewActivity this$0, DXNotificationResult result) {
        NormalDxAdapter normalDxAdapter;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.templateUpdateRequestList.size() > 0 || result.finishedTemplateItems.size() > 0) {
            Iterator<DXTemplateUpdateRequest> it = result.templateUpdateRequestList.iterator();
            while (true) {
                normalDxAdapter = null;
                if (!it.hasNext()) {
                    break;
                }
                DXTemplateUpdateRequest next = it.next();
                if (next.reason == 1000) {
                    NormalDxAdapter normalDxAdapter2 = this$0.templateAdapter;
                    if (normalDxAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("templateAdapter");
                    } else {
                        normalDxAdapter = normalDxAdapter2;
                    }
                    String identifier = next.item.getIdentifier();
                    Intrinsics.checkNotNullExpressionValue(identifier, "getIdentifier(...)");
                    normalDxAdapter.removeTemplate2Type(identifier);
                }
            }
            NormalDxAdapter normalDxAdapter3 = this$0.templateAdapter;
            if (normalDxAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateAdapter");
            } else {
                normalDxAdapter = normalDxAdapter3;
            }
            normalDxAdapter.setData(this$0.jsonArray);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        String stringExtra = getIntent().getStringExtra("previewUrl");
        if (stringExtra != null && !StringsKt__StringsJVMKt.isBlank(stringExtra)) {
            this.dataUrl = stringExtra;
        }
        downLoadData();
    }

    /* JADX INFO: renamed from: com.tmall.campus.dx.base.DxPreviewActivity$downLoadData$1 */
    /* JADX INFO: compiled from: DxPreviewActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.dx.base.DxPreviewActivity$downLoadData$1", m86453f = "DxPreviewActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222091(Continuation<? super C222091> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DxPreviewActivity.this.new C222091(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String strDownloadMockData = DxUtilKt.downloadMockData(DxPreviewActivity.this.dataUrl);
                DxPreviewActivity.this.jsonArray = JSON.parseArray(strDownloadMockData);
                NormalDxAdapter normalDxAdapter = DxPreviewActivity.this.templateAdapter;
                if (normalDxAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templateAdapter");
                    normalDxAdapter = null;
                }
                normalDxAdapter.setData(DxPreviewActivity.this.jsonArray);
                DxPreviewActivity.this.downLoadTemplate();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void downLoadData() {
        try {
            showLoading();
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C222091(null), 3, (Object) null);
            hideLoading();
        } catch (Throwable th) {
            Logger.e$default(Logger.INSTANCE, "DX", "downLoadData error " + this.dataUrl + ", " + th.getMessage(), null, 4, null);
            hideLoading();
        }
    }

    public final void downLoadTemplate() {
        JSONArray jSONArray = this.jsonArray;
        if (jSONArray == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : jSONArray) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
            arrayList.add(getDinamicTemplate((JSONObject) obj));
        }
        Logger.e$default(Logger.INSTANCE, "DX", "downLoadTemplate", null, 4, null);
        DinamicXEngine dinamicXEngine = this.engine;
        if (dinamicXEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            dinamicXEngine = null;
        }
        dinamicXEngine.downLoadTemplates(arrayList);
    }

    private final DXTemplateItem getDinamicTemplate(JSONObject jsonObject) {
        DXTemplateItem dXTemplateItem = new DXTemplateItem();
        JSONObject jSONObject = jsonObject.getJSONObject("template");
        dXTemplateItem.name = jSONObject.getString("name");
        String string = jSONObject.getString("version");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dXTemplateItem.version = Long.parseLong(string);
        dXTemplateItem.templateUrl = jSONObject.getString("url");
        return dXTemplateItem;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_dx_preview;
    }
}
