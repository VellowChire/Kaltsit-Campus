package com.taobao.android.tbabilitykit.p1464dx.webview;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXWebViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXWebViewAbilityAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DXWebViewAbilityAbility extends AKBaseAbility<DXUIAbilityRuntimeContext> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String DXWEBVIEWABILITY = "-3676317293436189901";

    /* JADX INFO: compiled from: DXWebViewAbilityAbility.kt */
    public static final class Builder implements AKIBuilderAbility<Object> {
        @Override // com.taobao.android.abilitykit.AKIBuilderAbility
        @NotNull
        public DXWebViewAbilityAbility build(@Nullable Object obj) {
            return new DXWebViewAbilityAbility();
        }
    }

    /* JADX INFO: compiled from: DXWebViewAbilityAbility.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable final AKBaseAbilityData aKBaseAbilityData, @Nullable final DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, @Nullable final AKIAbilityCallback aKIAbilityCallback) {
        DXWidgetNode widgetNode;
        DXWebViewWidgetNode dXWebViewWidgetNode;
        DXWidgetNode realRootExpandWidget;
        if (aKBaseAbilityData != null) {
            String string = aKBaseAbilityData.getString("targetNodeId");
            final String string2 = aKBaseAbilityData.getString("action");
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                return new AKAbilityErrorResult(new AKAbilityError(-1999, "TsWebViewAbilityAbility empty userId or type or akCtx"), false);
            }
            if (dXUIAbilityRuntimeContext != null && (widgetNode = dXUIAbilityRuntimeContext.getWidgetNode()) != null) {
                if (!StringsKt__StringsJVMKt.equals$default(string, widgetNode.getUserId(), false, 2, null)) {
                    DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId = widgetNode.queryWidgetNodeByUserId(string);
                    if (dXWidgetNodeQueryWidgetNodeByUserId != null) {
                        widgetNode = dXWidgetNodeQueryWidgetNodeByUserId;
                    } else {
                        DXRuntimeContext dXRuntimeContext = widgetNode.getDXRuntimeContext();
                        if (dXRuntimeContext != null && (realRootExpandWidget = dXRuntimeContext.getRealRootExpandWidget()) != null) {
                            widgetNode = realRootExpandWidget.queryWidgetNodeByUserId(string);
                        }
                    }
                }
                if (!(widgetNode instanceof DXWebViewWidgetNode)) {
                }
                dXWebViewWidgetNode = (DXWebViewWidgetNode) widgetNode;
                if (dXWebViewWidgetNode != null) {
                }
            } else {
                widgetNode = null;
                if (!(widgetNode instanceof DXWebViewWidgetNode)) {
                    widgetNode = null;
                }
                dXWebViewWidgetNode = (DXWebViewWidgetNode) widgetNode;
                if (dXWebViewWidgetNode != null) {
                    if (StringsKt__StringsJVMKt.equals$default(string2, ProtocolConst.KEY_RELOAD, false, 2, null)) {
                        dXWebViewWidgetNode.reload();
                    } else if (StringsKt__StringsJVMKt.equals$default(string2, "loadUrl", false, 2, null)) {
                        dXWebViewWidgetNode.loadUrl(aKBaseAbilityData.getString("url"));
                    } else if (StringsKt__StringsJVMKt.equals$default(string2, "destroy", false, 2, null)) {
                        dXWebViewWidgetNode.destroy();
                    } else if (StringsKt__StringsJVMKt.equals$default(string2, "callJS", false, 2, null)) {
                        String string3 = aKBaseAbilityData.getString("functionName");
                        if (string3 == null) {
                            return new AKAbilityErrorResult(new AKAbilityError(-1999, "TsWebViewAbilityAbility callJS no functionName"), false);
                        }
                        dXWebViewWidgetNode.callJS(string3, new ValueCallback<String>() { // from class: com.taobao.android.tbabilitykit.dx.webview.DXWebViewAbilityAbility$onExecuteWithData$$inlined$let$lambda$1
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(@Nullable String str) {
                                if (str == null || str.length() == 0) {
                                    AKIAbilityCallback aKIAbilityCallback2 = aKIAbilityCallback;
                                    if (aKIAbilityCallback2 != null) {
                                        aKIAbilityCallback2.callback("onFail", new AKAbilityFinishedResult());
                                        return;
                                    }
                                    return;
                                }
                                AKIAbilityCallback aKIAbilityCallback3 = aKIAbilityCallback;
                                if (aKIAbilityCallback3 != null) {
                                    aKIAbilityCallback3.callback("onSucceed", new AKAbilityFinishedResult(new JSONObject((Map<String, Object>) MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("result", str)))));
                                }
                            }
                        });
                    }
                }
            }
        }
        return new AKAbilityFinishedResult();
    }
}
