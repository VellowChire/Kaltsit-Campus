package com.taobao.android.uilike.p1465dx;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.abilitykit.IWidgetCallback;
import com.taobao.android.abilitykit.IWidgetService;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.abilitykit.utils.Utils;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.tbabilitykit.C20185R;
import com.taobao.android.tbabilitykit.p1464dx.pop.MegaDesignDxNsBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DxWidgetService.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DxWidgetService implements IWidgetService {
    private final String TYPE_TOAST = "toast";
    private final String TYPE_LOADING = DXRecyclerLayout.LOAD_MORE_LOADING_STRING;
    private final String DX_ENGINE_BIZ = "megaability";
    private final WeakHashMap<Context, DinamicXEngine> engineMap = new WeakHashMap<>();

    @Override // com.taobao.android.abilitykit.IWidgetService
    public void createWidget(@NotNull String type, @Nullable JSONObject jSONObject, @NotNull Context ctx, @NotNull IWidgetCallback callback) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = 1;
        if (Intrinsics.areEqual(type, this.TYPE_TOAST)) {
            if (checkTemplateUrl(OrangeUtil.getToastTemplateUrl(), callback)) {
                JSONObject jSONObject2 = new JSONObject();
                String toastTemplateUrl = OrangeUtil.getToastTemplateUrl();
                listSplit$default = toastTemplateUrl != null ? StringsKt__StringsKt.split$default((CharSequence) toastTemplateUrl, new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null) : null;
                jSONObject2.put("name", "toast_ability");
                if (listSplit$default != null && listSplit$default.size() >= 2) {
                    obj = listSplit$default.get(1);
                }
                jSONObject2.put("version", obj);
                if (listSplit$default != null && (!listSplit$default.isEmpty())) {
                    toastTemplateUrl = (String) listSplit$default.get(0);
                }
                jSONObject2.put("url", toastTemplateUrl);
                Unit unit = Unit.INSTANCE;
                dxCreate(jSONObject, ctx, callback, jSONObject2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(type, this.TYPE_LOADING) && checkTemplateUrl(OrangeUtil.getLoadingTemplateUrl(), callback)) {
            JSONObject jSONObject3 = new JSONObject();
            String loadingTemplateUrl = OrangeUtil.getLoadingTemplateUrl();
            listSplit$default = loadingTemplateUrl != null ? StringsKt__StringsKt.split$default((CharSequence) loadingTemplateUrl, new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null) : null;
            jSONObject3.put("name", "loading_ability_ui");
            if (listSplit$default != null && listSplit$default.size() >= 2) {
                obj = listSplit$default.get(1);
            }
            jSONObject3.put("version", obj);
            if (listSplit$default != null && (!listSplit$default.isEmpty())) {
                loadingTemplateUrl = (String) listSplit$default.get(0);
            }
            jSONObject3.put("url", loadingTemplateUrl);
            Unit unit2 = Unit.INSTANCE;
            dxCreate(jSONObject, ctx, callback, jSONObject3);
        }
    }

    private final boolean checkTemplateUrl(String str, IWidgetCallback iWidgetCallback) {
        if (str != null && str.length() != 0 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) SymbolExpUtil.SYMBOL_COMMA, false, 2, (Object) null)) {
            return true;
        }
        if (iWidgetCallback != null) {
            iWidgetCallback.onFailed("template info empty");
        }
        return false;
    }

    @Override // com.taobao.android.abilitykit.IWidgetService
    public void destroy() {
        WeakHashMap<Context, DinamicXEngine> weakHashMap = this.engineMap;
        if (weakHashMap == null || weakHashMap.isEmpty()) {
            return;
        }
        Iterator<DinamicXEngine> it = this.engineMap.values().iterator();
        while (it.hasNext()) {
            try {
                it.next().onDestroy();
            } catch (Throwable unused) {
            }
        }
        this.engineMap.clear();
    }

    @Override // com.taobao.android.abilitykit.IWidgetService
    public void release(@Nullable Context context) {
        try {
            DinamicXEngine dinamicXEngineRemove = this.engineMap.remove(context);
            if (dinamicXEngineRemove != null) {
                dinamicXEngineRemove.onDestroy();
            }
        } catch (Throwable unused) {
        }
    }

    private final void dxCreate(final JSONObject jSONObject, final Context context, final IWidgetCallback iWidgetCallback, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("refreshType", "renderFirst");
        jSONObject3.put("downgradeType", "useCache");
        jSONObject3.put("template", jSONObject2);
        if (this.engineMap.get(context) == null) {
            DinamicXEngine dinamicXEngine = Utils.isLargeScreen(context) ? new DinamicXEngine(new DXEngineConfig.Builder(this.DX_ENGINE_BIZ).enableBusinessEnableDesignScale(true, true).build()) : new DinamicXEngine(new DXEngineConfig(this.DX_ENGINE_BIZ));
            dinamicXEngine.registerEventHandler(DXAbilityEventHandlerEventHandler.DX_EVENT_ABILITYEVENTHANDLER, new DXAbilityEventHandlerEventHandler());
            this.engineMap.put(context, dinamicXEngine);
        }
        DxConfig dxConfig = new DxConfig(jSONObject3);
        String str = this.DX_ENGINE_BIZ;
        DinamicXEngine dinamicXEngine2 = this.engineMap.get(context);
        Intrinsics.checkNotNull(dinamicXEngine2);
        final DxViewWrapper dxViewWrapper = new DxViewWrapper(context, dxConfig, str, MegaDesignDxNsBuilder.NAME_SPACE_MEGA_DESIGN, dinamicXEngine2, null);
        dxViewWrapper.createView(new IDxViewWrapperCallback() { // from class: com.taobao.android.uilike.dx.DxWidgetService.dxCreate.1
            @Override // com.taobao.android.uilike.p1465dx.IDxViewWrapperCallback
            public void onCreateView(@NotNull DXRootView dxRootView) {
                DXError dxError;
                Intrinsics.checkNotNullParameter(dxRootView, "dxRootView");
                DXResult<DXRootView> dXResultRenderTemplate = dxViewWrapper.getDxEngine().renderTemplate(context, dxRootView, dxRootView.getDxTemplateItem(), new JSONObject(jSONObject), -1, new DXRenderOptions.Builder().build());
                String string = null;
                if ((dXResultRenderTemplate != null ? dXResultRenderTemplate.result : null) != null && !dXResultRenderTemplate.hasError()) {
                    DXRootView dXRootView = dXResultRenderTemplate.result;
                    Intrinsics.checkNotNull(dXRootView);
                    dXRootView.setTag(C20185R.id.mega_dx_widget_id, iWidgetCallback);
                    IWidgetCallback iWidgetCallback2 = iWidgetCallback;
                    DXRootView dXRootView2 = dXResultRenderTemplate.result;
                    Intrinsics.checkNotNull(dXRootView2);
                    iWidgetCallback2.onCreateView(dXRootView2);
                    return;
                }
                iWidgetCallback.onFailed("render template error");
                StringBuilder sb = new StringBuilder();
                sb.append("renderError-");
                if (dXResultRenderTemplate != null && (dxError = dXResultRenderTemplate.getDxError()) != null) {
                    string = dxError.toString();
                }
                sb.append(string);
                AppMonitor.Counter.commit("AbilityKit", "dxCreateViewError", sb.toString(), 1.0d);
            }

            @Override // com.taobao.android.uilike.p1465dx.IDxViewWrapperCallback
            public void onError(@NotNull String msg, @Nullable DXError dXError) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                iWidgetCallback.onFailed(msg);
                StringBuilder sb = new StringBuilder();
                sb.append("dxError-");
                sb.append(dXError != null ? dXError.toString() : null);
                AppMonitor.Counter.commit("AbilityKit", "dxCreateViewError", sb.toString(), 1.0d);
            }
        });
    }
}
