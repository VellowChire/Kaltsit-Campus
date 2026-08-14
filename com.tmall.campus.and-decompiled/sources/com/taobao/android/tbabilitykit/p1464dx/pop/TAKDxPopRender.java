package com.taobao.android.tbabilitykit.p1464dx.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.render.BaseRender;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRenderCallback;
import com.taobao.android.abilitykit.ability.pop.render.PopErrorView;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.nsmap.TbNsMapUtils;
import com.taobao.android.tbabilitykit.p1464dx.pop.TAKDxPopParams;
import com.taobao.android.uilike.p1465dx.DxConfig;
import com.taobao.android.uilike.p1465dx.DxViewWrapper;
import com.taobao.android.uilike.p1465dx.IDxViewWrapperCallback;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TAKDxPopRender.kt */
/* JADX INFO: loaded from: classes6.dex */
public class TAKDxPopRender<PARAMS extends TAKDxPopParams, CONTEXT extends AKUIAbilityRuntimeContext> extends BaseRender<PARAMS, CONTEXT> {

    @NotNull
    public static final String BIZ_STD_DX_POP = "DxStdPop";

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "TAKDxPopRender";

    @Nullable
    private CONTEXT mAkCtx;

    @Nullable
    private DXRootView mDxRootView;

    @Nullable
    private DxViewWrapper mDxViewWrapper;
    private int mHeight;

    @Nullable
    private IAKPopRenderCallback mRenderCallback;
    private int mWidth;

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public boolean canContentViewScrollVertically(@NotNull View contentView, int i) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        return false;
    }

    @Nullable
    public final DXRootView getMDxRootView() {
        return this.mDxRootView;
    }

    public final void setMDxRootView(@Nullable DXRootView dXRootView) {
        this.mDxRootView = dXRootView;
    }

    @Nullable
    public final CONTEXT getMAkCtx() {
        return this.mAkCtx;
    }

    public final void setMAkCtx(@Nullable CONTEXT context) {
        this.mAkCtx = context;
    }

    public final int getMWidth() {
        return this.mWidth;
    }

    public final void setMWidth(int i) {
        this.mWidth = i;
    }

    public final int getMHeight() {
        return this.mHeight;
    }

    public final void setMHeight(int i) {
        this.mHeight = i;
    }

    @Nullable
    public final IAKPopRenderCallback getMRenderCallback() {
        return this.mRenderCallback;
    }

    public final void setMRenderCallback(@Nullable IAKPopRenderCallback iAKPopRenderCallback) {
        this.mRenderCallback = iAKPopRenderCallback;
    }

    @Nullable
    public final DxViewWrapper getMDxViewWrapper() {
        return this.mDxViewWrapper;
    }

    public final void setMDxViewWrapper(@Nullable DxViewWrapper dxViewWrapper) {
        this.mDxViewWrapper = dxViewWrapper;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.BaseRender
    public void onCreateView(@NotNull CONTEXT akCtx, @NotNull PARAMS params, @Nullable View view, @NotNull final IAKPopRenderCallback callback) {
        DinamicXEngine engine;
        AbilityEnv megaEnv;
        DXEngineContext engineContext;
        Intrinsics.checkNotNullParameter(akCtx, "akCtx");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreateView((AKUIAbilityRuntimeContext) akCtx, params, view, callback);
        this.mAkCtx = akCtx;
        this.mRenderCallback = callback;
        final Context context = akCtx.getContext();
        String namespace = null;
        if (context == null) {
            callback.onRenderFailed(new AKAbilityError(90001, "DxPopNoAppCtx"), null);
            return;
        }
        if (params.dxConfig.getShareEngine() && (akCtx instanceof DXUIAbilityRuntimeContext)) {
            DXRuntimeContext dXRootViewRuntimeContext = ((DXUIAbilityRuntimeContext) akCtx).getDXRootViewRuntimeContext();
            engine = (dXRootViewRuntimeContext == null || (engineContext = dXRootViewRuntimeContext.getEngineContext()) == null) ? null : engineContext.getEngine();
        } else {
            engine = null;
        }
        String bizId = TextUtils.isEmpty(params.bizId) ? BIZ_STD_DX_POP : params.bizId;
        AKAbilityEngine abilityEngine = akCtx.getAbilityEngine();
        String str = params.namespace;
        if (str != null) {
            namespace = str;
        } else if (abilityEngine != null && (megaEnv = abilityEngine.getMegaEnv()) != null) {
            namespace = megaEnv.getNamespace();
        }
        String str2 = namespace != null ? namespace : "AbilityKit";
        DxConfig dxConfig = params.dxConfig;
        Intrinsics.checkNotNullExpressionValue(dxConfig, "params.dxConfig");
        Intrinsics.checkNotNullExpressionValue(bizId, "bizId");
        DxViewWrapper dxViewWrapper = new DxViewWrapper(context, dxConfig, bizId, str2, engine, abilityEngine);
        dxViewWrapper.createView(new IDxViewWrapperCallback() { // from class: com.taobao.android.tbabilitykit.dx.pop.TAKDxPopRender$onCreateView$$inlined$apply$lambda$1
            @Override // com.taobao.android.uilike.p1465dx.IDxViewWrapperCallback
            public void onError(@NotNull String msg, @Nullable DXError dXError) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                callback.onRenderFailed(new AKAbilityError(90001, msg + "|DxError=" + dXError), new PopErrorView(context, ((BaseRender) this.this$0).mParams));
            }

            @Override // com.taobao.android.uilike.p1465dx.IDxViewWrapperCallback
            public void onCreateView(@NotNull DXRootView dxRootView) {
                Intrinsics.checkNotNullParameter(dxRootView, "dxRootView");
                this.this$0.setMDxRootView(dxRootView);
                IAKPopRenderCallback mRenderCallback = this.this$0.getMRenderCallback();
                Intrinsics.checkNotNull(mRenderCallback);
                mRenderCallback.onRenderSuccess(dxRootView);
            }
        });
        TbNsMapUtils.assembleDx(MegaDesignDxNsBuilder.NAME_SPACE_MEGA_DESIGN, dxViewWrapper.getDxEngine());
        Unit unit = Unit.INSTANCE;
        this.mDxViewWrapper = dxViewWrapper;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onSizeChanged(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        tryRender();
    }

    private final void tryRender() {
        DXRootView dXRootView;
        CONTEXT context;
        DXRootView dXRootView2;
        DXRuntimeContext dXRootViewRuntimeContext;
        if (this.mDxViewWrapper == null || (dXRootView = this.mDxRootView) == null || (context = this.mAkCtx) == null || this.mParams == null || dXRootView == null || this.mWidth <= 0 || this.mHeight <= 0) {
            return;
        }
        Context context2 = context != null ? context.getContext() : null;
        if (context2 == null) {
            return;
        }
        DXRenderOptions.Builder builderWithHeightSpec = new DXRenderOptions.Builder().withWidthSpec(DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.mWidth, 1073741824)).withHeightSpec(DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.mHeight, 1073741824));
        CONTEXT context3 = this.mAkCtx;
        if (!(context3 instanceof DXUIAbilityRuntimeContext)) {
            context3 = null;
        }
        DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext = (DXUIAbilityRuntimeContext) context3;
        DXRenderOptions dXRenderOptionsBuild = builderWithHeightSpec.withUserContext((dXUIAbilityRuntimeContext == null || (dXRootViewRuntimeContext = dXUIAbilityRuntimeContext.getDXRootViewRuntimeContext()) == null) ? null : dXRootViewRuntimeContext.getUserContext()).build();
        DxViewWrapper dxViewWrapper = this.mDxViewWrapper;
        Intrinsics.checkNotNull(dxViewWrapper);
        DinamicXEngine dxEngine = dxViewWrapper.getDxEngine();
        DXRootView dXRootView3 = this.mDxRootView;
        Intrinsics.checkNotNull(dXRootView3);
        DXTemplateItem dxTemplateItem = dXRootView3.getDxTemplateItem();
        AKPopParams aKPopParams = this.mParams;
        Intrinsics.checkNotNull(aKPopParams);
        DXResult<DXRootView> dXResultRenderTemplate = dxEngine.renderTemplate(context2, dXRootView3, dxTemplateItem, aKPopParams.content, -1, dXRenderOptionsBuild);
        if (dXResultRenderTemplate == null || dXResultRenderTemplate.hasError() || (dXRootView2 = dXResultRenderTemplate.result) == null) {
            IAKPopRenderCallback iAKPopRenderCallback = this.mRenderCallback;
            if (iAKPopRenderCallback != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("DxRenderError|DxError=");
                sb.append(dXResultRenderTemplate != null ? dXResultRenderTemplate.getDxError() : null);
                iAKPopRenderCallback.onRenderFailed(new AKAbilityError(90001, sb.toString()), null);
                return;
            }
            return;
        }
        this.mDxRootView = dXRootView2;
        DxViewWrapper dxViewWrapper2 = this.mDxViewWrapper;
        Intrinsics.checkNotNull(dxViewWrapper2);
        dxViewWrapper2.getDxEngine().onRootViewAppear(dXResultRenderTemplate.result);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onViewDetached(@Nullable View view) {
        DxViewWrapper dxViewWrapper = this.mDxViewWrapper;
        if (dxViewWrapper != null) {
            dxViewWrapper.getDxEngine().onRootViewDisappear(this.mDxRootView);
            dxViewWrapper.release();
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.BaseRender, com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onLifecycleCallback(@NotNull String type, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        super.onLifecycleCallback(type, jSONObject);
        DxViewWrapper dxViewWrapper = this.mDxViewWrapper;
        if (dxViewWrapper != null) {
            Intrinsics.checkNotNull(dxViewWrapper);
            dxViewWrapper.getDxEngine().getAbilityEngine().sendEngineMsg(type, jSONObject);
        }
    }

    /* JADX INFO: compiled from: TAKDxPopRender.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
