package com.taobao.android.dxng.bridge;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dxv4common.model.node.DXV4Properties;
import com.taobao.android.dxv4common.model.responsive.IDXStateProtocol;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.model.variable.DXRuntimeContextVariable;
import com.taobao.android.dxv4common.model.variable.DXVariableInfo;
import com.taobao.android.dxv4common.model.variable.result.DXVariableResult;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionFunctionManager;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXNativeLogicBridge.kt */
/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bJ\u001c\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u000e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cJ\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0003J \u0010 \u001a\u0004\u0018\u00010!2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\"H\u0002J \u0010#\u001a\u0004\u0018\u00010\u00162\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\"H\u0002J%\u0010$\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\"H\u0002¢\u0006\u0002\u0010%J \u0010&\u001a\u0004\u0018\u00010\u00112\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0004J\u001a\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u0011H\u0002J\u001c\u0010)\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004J\u001c\u0010*\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004J\u001c\u0010+\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004J\u001e\u0010,\u001a\u00020\u000e2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\"J\u001c\u0010-\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004J\u001e\u0010.\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004R&\u0010\u0003\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, m86443d2 = {"Lcom/taobao/android/dxng/bridge/DXNativeLogicBridge;", "Ljava/io/Serializable;", "()V", "needRefreshStateProtocolMap", "", "", "", "Ljava/lang/ref/WeakReference;", "Lcom/taobao/android/dxv4common/model/responsive/IDXStateProtocol;", "addStateProtocolNode", "", "key", "idxStateProtocol", "asyncCallMegaAbility", "", "params", "", "", "buildAbilityContext", "iAbilityContext", "Lcom/alibaba/ability/env/IAbilityContext;", "runtimeContext", "Lcom/taobao/android/dinamicx/DXRuntimeContext;", "convert", "value", "Lcom/taobao/android/dxv4common/model/variable/DXVariableInfo;", "doRefresh", "node", "Lcom/taobao/android/dinamicx/widget/DXWidgetNode;", "evaluateExprWithNameAndArgs", "getAbilityHubAdapter", "Lcom/alibaba/ability/hub/AbilityHubAdapter;", "getDXEventFromParams", "Lcom/taobao/android/dinamicx/expression/event/DXEvent;", "", "getDXRuntimeCtxFromParams", "getStateId", "(Ljava/util/Map;)Ljava/lang/Integer;", IDXExpressionFunctionManager.CONST_FUNC_GET_VAR, IMUSWeexWatchAdapter.RECORD_INVOKE_CALLBACK, "callbackWrapper", "log", "markReactActionBegin", "markReactActionEnd", "onExceptionCaught", AtomString.ATOM_EXT_setState, "syncCallMegaAbility", "TBDinamicX_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class DXNativeLogicBridge implements Serializable {
    private final Map<Integer, List<WeakReference<IDXStateProtocol>>> needRefreshStateProtocolMap = new LinkedHashMap();

    public final void doRefresh(@NotNull DXWidgetNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    public final void log(@NotNull Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("tag");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        Object obj2 = params.get("content");
        String str2 = (String) (obj2 instanceof String ? obj2 : null);
        if (TextUtils.isEmpty(str)) {
            DXLog.m78471d(str2);
        } else {
            DXLog.m78472d(str, str2);
        }
    }

    public final void asyncCallMegaAbility(@NotNull Map<String, Object> params) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(params, "params");
        DXRuntimeContext dXRuntimeCtxFromParams = getDXRuntimeCtxFromParams(params);
        AbilityHubAdapter abilityHubAdapter = getAbilityHubAdapter(dXRuntimeCtxFromParams);
        if (abilityHubAdapter != null) {
            Object obj = params.get("name");
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String str = (String) obj;
            Object obj2 = params.get("api");
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String str2 = (String) obj2;
            Map<String, ? extends Object> object = JSON.parseObject(JSON.toJSONString(params.get("params")));
            final Object obj3 = params.get("callback");
            try {
                if (dXRuntimeCtxFromParams == null) {
                    if (DinamicXEngine.isDebug()) {
                        throw new RuntimeException(" asyncCallMegaAbility runtimeContext == null ");
                    }
                } else {
                    IAbilityContext abilityContext = new AbilityContext();
                    buildAbilityContext(abilityContext, dXRuntimeCtxFromParams);
                    abilityHubAdapter.asyncCall(str, str2, abilityContext, object, new IOnCallbackListener() { // from class: com.taobao.android.dxng.bridge.DXNativeLogicBridge.asyncCallMegaAbility.1
                        @Override // com.alibaba.ability.callback.IOnCallbackListener
                        public void onCallback(@NotNull ExecuteResult executeResult) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
                            Intrinsics.checkNotNullParameter(executeResult, "executeResult");
                            if (obj3 != null) {
                                DXNativeLogicBridge.this.invokeCallback(obj3, new JSONObject(executeResult.toFormattedData()));
                            }
                        }
                    });
                }
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
                if (obj3 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "result");
                    jSONObject.put("statusCode", 199);
                    jSONObject.put("msg", e.getMessage());
                    invokeCallback(obj3, jSONObject);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeCallback(Object callbackWrapper, Object params) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method method = callbackWrapper.getClass().getMethod("onCallback", Map.class);
        Intrinsics.checkNotNullExpressionValue(method, "callbackWrapper.javaClas…llback\", Map::class.java)");
        method.invoke(callbackWrapper, params);
    }

    @Nullable
    public final Object evaluateExprWithNameAndArgs(@NotNull Map<String, Object> params) {
        DXExpressionVar[] dXExpressionVarArr;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.get(BridgeContant.KEY_PASS_PARAMS) != null) {
            DXRuntimeContext dXRuntimeCtxFromParams = getDXRuntimeCtxFromParams(params);
            if (dXRuntimeCtxFromParams == null) {
                if (DinamicXEngine.isDebug()) {
                    throw new RuntimeException(" evaluateExprWithNameAndArgs runtimeContext == null ");
                }
                return null;
            }
            Object obj = params.get("argsObj");
            Object obj2 = params.get("exprName");
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            String str = (String) obj2;
            if (obj instanceof Collection) {
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(DXExpressionVar.convertObjectToVar(it.next()));
                }
                Object[] array = arrayList.toArray(new DXExpressionVar[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                dXExpressionVarArr = (DXExpressionVar[]) array;
            } else {
                dXExpressionVarArr = new DXExpressionVar[0];
            }
            DXExpressionVar[] dXExpressionVarArr2 = dXExpressionVarArr;
            try {
                DXEvent dXEventFromParams = getDXEventFromParams(params);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(IDXV4Function.EXTRA_PARAMS_EVENT, dXEventFromParams);
                if (dXRuntimeCtxFromParams.getEngineContext() != null) {
                    DXEngineContext engineContext = dXRuntimeCtxFromParams.getEngineContext();
                    Intrinsics.checkNotNullExpressionValue(engineContext, "dxRuntimeContext.engineContext");
                    if (engineContext.getEngine() != null) {
                        DXEngineContext engineContext2 = dXRuntimeCtxFromParams.getEngineContext();
                        Intrinsics.checkNotNullExpressionValue(engineContext2, "dxRuntimeContext.engineContext");
                        DinamicXEngine engine = engineContext2.getEngine();
                        Intrinsics.checkNotNullExpressionValue(engine, "dxRuntimeContext.engineContext.engine");
                        if (engine.getIdxExpressionEngine() != null) {
                            DXEngineContext engineContext3 = dXRuntimeCtxFromParams.getEngineContext();
                            Intrinsics.checkNotNullExpressionValue(engineContext3, "dxRuntimeContext.engineContext");
                            DinamicXEngine engine2 = engineContext3.getEngine();
                            Intrinsics.checkNotNullExpressionValue(engine2, "dxRuntimeContext.engineContext.engine");
                            DXExpressionVar ret = engine2.getIdxExpressionEngine().callFunction(dXRuntimeCtxFromParams, str, DXExpressionVar.ofNull(), dXExpressionVarArr2.length, dXExpressionVarArr2, linkedHashMap);
                            Intrinsics.checkNotNullExpressionValue(ret, "ret");
                            if (ret.isNullOrUndefined()) {
                                return null;
                            }
                            return ret.toObject();
                        }
                    }
                }
                return null;
            } catch (DXExprFunctionError e) {
                DXExceptionUtil.printStack(e);
            }
        }
        return null;
    }

    public final void setState(@NotNull Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Integer stateId = getStateId(params);
        int iIntValue = stateId != null ? stateId.intValue() : -1;
        DXRuntimeContext dXRuntimeCtxFromParams = getDXRuntimeCtxFromParams(params);
        Object obj = params.get("key");
        Object obj2 = params.get("value");
        if (dXRuntimeCtxFromParams instanceof DXRuntimeContext) {
            DXWidgetNode widgetNode = dXRuntimeCtxFromParams.getWidgetNode();
            Intrinsics.checkNotNullExpressionValue(widgetNode, "dxRuntimeContext.widgetNode");
            DXV4Properties dxv4Properties = widgetNode.getDxv4Properties();
            if (dxv4Properties == null || dxv4Properties.getStateMap() == null) {
                return;
            }
            Map<String, IDXStateProtocol> stateMap = dxv4Properties.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "properties.stateMap");
            IDXStateProtocol iDXStateProtocol = stateMap.get(obj);
            if (iDXStateProtocol != null) {
                if (!this.needRefreshStateProtocolMap.containsKey(Integer.valueOf(iIntValue))) {
                    iDXStateProtocol.setState(obj2);
                } else {
                    iDXStateProtocol.setState(obj2, false);
                    addStateProtocolNode(iIntValue, iDXStateProtocol);
                }
            }
        }
    }

    @Nullable
    public final Object getVariableByName(@Nullable Map<String, Object> params) {
        Map<String, DXVariableInfo> variableNameMap;
        DXVariableInfo dXRuntimeContextVariable = null;
        if (params == null) {
            if (DinamicXEngine.isDebug()) {
                throw new RuntimeException(" DXNativeLogicBridge  getVariableByName params can not be null");
            }
            return null;
        }
        Object obj = params.get("varName");
        DXRuntimeContext dXRuntimeCtxFromParams = getDXRuntimeCtxFromParams(params);
        if (dXRuntimeCtxFromParams == null) {
            if (DinamicXEngine.isDebug()) {
                throw new RuntimeException(" getVariableByName runtimeContext == null ");
            }
            return null;
        }
        DXWidgetNode widgetNode = dXRuntimeCtxFromParams.getWidgetNode();
        if (widgetNode != null && (variableNameMap = widgetNode.getVariableNameMap()) != null) {
            if (Intrinsics.areEqual("runtimeContext", obj)) {
                dXRuntimeContextVariable = new DXRuntimeContextVariable(dXRuntimeCtxFromParams);
            } else {
                dXRuntimeContextVariable = variableNameMap.get(obj);
            }
        }
        return convert(dXRuntimeContextVariable);
    }

    private final Object convert(DXVariableInfo value) {
        short variableValueType;
        if (value == null || (variableValueType = value.getVariableValueType()) == 0) {
            return null;
        }
        if (variableValueType == 1 || variableValueType == 2) {
            DXVariableResult variableResult = value.getVariableResult();
            Intrinsics.checkNotNullExpressionValue(variableResult, "value.variableResult");
            return Integer.valueOf(variableResult.getIntValue());
        }
        if (variableValueType == 3) {
            DXVariableResult variableResult2 = value.getVariableResult();
            Intrinsics.checkNotNullExpressionValue(variableResult2, "value.variableResult");
            return Double.valueOf(variableResult2.getDoubleValue());
        }
        if (variableValueType == 4) {
            DXVariableResult variableResult3 = value.getVariableResult();
            Intrinsics.checkNotNullExpressionValue(variableResult3, "value.variableResult");
            return variableResult3.getValue().toString();
        }
        if (variableValueType == 8 || variableValueType == 9) {
            DXVariableResult variableResult4 = value.getVariableResult();
            Intrinsics.checkNotNullExpressionValue(variableResult4, "value.variableResult");
            if (variableResult4.getValue() == null) {
                return null;
            }
            DXVariableResult variableResult5 = value.getVariableResult();
            Intrinsics.checkNotNullExpressionValue(variableResult5, "value.variableResult");
            return variableResult5.getValue();
        }
        if (variableValueType == 15) {
            DXVariableResult variableResult6 = value.getVariableResult();
            Intrinsics.checkNotNullExpressionValue(variableResult6, "value.variableResult");
            return Boolean.valueOf(variableResult6.getBoolValue());
        }
        if (!DinamicXEngine.isDebug()) {
            return null;
        }
        throw new RuntimeException(" unknow type: " + ((int) variableValueType));
    }

    public final void onExceptionCaught(@Nullable Map<String, ? extends Object> params) {
        if (DinamicXEngine.isDebug()) {
            String jSONString = JSON.toJSONString(params);
            DXLog.m78477e(BridgeContant.TAG, jSONString);
            throw new RuntimeException(jSONString);
        }
    }

    @Nullable
    public final Object syncCallMegaAbility(@NotNull Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final DXRuntimeContext dXRuntimeCtxFromParams = getDXRuntimeCtxFromParams(params);
        final AbilityHubAdapter abilityHubAdapter = getAbilityHubAdapter(dXRuntimeCtxFromParams);
        if (abilityHubAdapter == null) {
            return null;
        }
        Object obj = params.get("name");
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        final String str = (String) obj;
        Object obj2 = params.get("api");
        if (obj2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        final String str2 = (String) obj2;
        final JSONObject object = JSON.parseObject(JSON.toJSONString(params.get("params")));
        final JSONObject[] jSONObjectArr = {new JSONObject()};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        Thread threadCurrentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "Looper.getMainLooper()");
        if (Intrinsics.areEqual(threadCurrentThread, mainLooper.getThread())) {
            try {
                AbilityContext abilityContext = new AbilityContext();
                Intrinsics.checkNotNull(dXRuntimeCtxFromParams);
                buildAbilityContext(abilityContext, dXRuntimeCtxFromParams);
                ExecuteResult executeResultSyncCall = abilityHubAdapter.syncCall(str, str2, abilityContext, object, new IOnCallbackListener() { // from class: com.taobao.android.dxng.bridge.DXNativeLogicBridge$syncCallMegaAbility$executeResult$1
                    @Override // com.alibaba.ability.callback.IOnCallbackListener
                    public void onCallback(@NotNull ExecuteResult ignored) {
                        Intrinsics.checkNotNullParameter(ignored, "ignored");
                    }
                });
                Intrinsics.checkNotNullExpressionValue(executeResultSyncCall, "mAdapter.syncCall(abilit…{}\n                    })");
                if (executeResultSyncCall != null) {
                    jSONObjectArr[0] = new JSONObject(executeResultSyncCall.toFormattedData());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.dxng.bridge.DXNativeLogicBridge.syncCallMegaAbility.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        AbilityContext abilityContext2 = new AbilityContext();
                        DXNativeLogicBridge dXNativeLogicBridge = DXNativeLogicBridge.this;
                        DXRuntimeContext dXRuntimeContext = dXRuntimeCtxFromParams;
                        Intrinsics.checkNotNull(dXRuntimeContext);
                        dXNativeLogicBridge.buildAbilityContext(abilityContext2, dXRuntimeContext);
                        ExecuteResult executeResultSyncCall2 = abilityHubAdapter.syncCall(str, str2, abilityContext2, object, new IOnCallbackListener() { // from class: com.taobao.android.dxng.bridge.DXNativeLogicBridge$syncCallMegaAbility$1$executeResult$1
                            @Override // com.alibaba.ability.callback.IOnCallbackListener
                            public void onCallback(@NotNull ExecuteResult ignored) {
                                Intrinsics.checkNotNullParameter(ignored, "ignored");
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(executeResultSyncCall2, "mAdapter.syncCall(abilit…                       })");
                        if (executeResultSyncCall2 != null) {
                            jSONObjectArr[0] = new JSONObject(executeResultSyncCall2.toFormattedData());
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
            try {
                countDownLatch.await(C3774b.f5560a, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return jSONObjectArr[0];
    }

    @SuppressLint({"RestrictedApi"})
    private final AbilityHubAdapter getAbilityHubAdapter(DXRuntimeContext runtimeContext) {
        DinamicXEngine engine;
        if (runtimeContext == null || (engine = runtimeContext.getEngine()) == null) {
            return null;
        }
        return engine.getAbilityHubAdapter();
    }

    private final DXRuntimeContext getDXRuntimeCtxFromParams(Map<String, ? extends Object> params) {
        Map map = (Map) params.get(BridgeContant.KEY_PASS_PARAMS);
        Object obj = map != null ? map.get("params") : null;
        if (!(obj instanceof Map)) {
            obj = null;
        }
        Map map2 = (Map) obj;
        Object obj2 = map2 != null ? map2.get("dx_runtimeContext") : null;
        return (DXRuntimeContext) (obj2 instanceof DXRuntimeContext ? obj2 : null);
    }

    private final DXEvent getDXEventFromParams(Map<String, ? extends Object> params) {
        Map map = (Map) params.get(BridgeContant.KEY_PASS_PARAMS);
        Object obj = map != null ? map.get("params") : null;
        if (!(obj instanceof Map)) {
            obj = null;
        }
        Map map2 = (Map) obj;
        Object obj2 = map2 != null ? map2.get(BridgeContant.KEY_DX_EVENT) : null;
        return (DXEvent) (obj2 instanceof DXEvent ? obj2 : null);
    }

    private final Integer getStateId(Map<String, ? extends Object> params) {
        Object obj;
        String string;
        try {
            Map map = (Map) params.get(BridgeContant.KEY_PASS_PARAMS);
            Object obj2 = map != null ? map.get("params") : null;
            if (!(obj2 instanceof Map)) {
                obj2 = null;
            }
            Map map2 = (Map) obj2;
            if (map2 == null || (obj = map2.get(BridgeContant.KEY_STATE_ID)) == null || (string = obj.toString()) == null) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(string));
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void buildAbilityContext(IAbilityContext iAbilityContext, DXRuntimeContext runtimeContext) {
        if (runtimeContext instanceof DXRuntimeContext) {
            DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext = new DXUIAbilityRuntimeContext();
            dXUIAbilityRuntimeContext.setContext(runtimeContext.getContext());
            dXUIAbilityRuntimeContext.setView(runtimeContext.getNativeView());
            DXEngineContext engineContext = runtimeContext.getEngineContext();
            Intrinsics.checkNotNullExpressionValue(engineContext, "runtimeContext.engineContext");
            DinamicXEngine engine = engineContext.getEngine();
            Intrinsics.checkNotNullExpressionValue(engine, "runtimeContext.engineContext.engine");
            dXUIAbilityRuntimeContext.setAbilityEngine(engine.getAbilityEngine());
            dXUIAbilityRuntimeContext.setDXRootView(runtimeContext.getRootView());
            dXUIAbilityRuntimeContext.setWidgetNode(runtimeContext.getWidgetNode());
            iAbilityContext.setUserContext(dXUIAbilityRuntimeContext);
            AbilityEnv abilityEnv = new AbilityEnv(runtimeContext.getBizType(), "DX");
            abilityEnv.withContext(runtimeContext.getContext());
            iAbilityContext.setEnv(abilityEnv);
        }
    }

    public final void markReactActionEnd(@NotNull Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Integer stateId = getStateId(params);
        int iIntValue = stateId != null ? stateId.intValue() : -1;
        try {
            List<WeakReference<IDXStateProtocol>> list = this.needRefreshStateProtocolMap.get(Integer.valueOf(iIntValue));
            this.needRefreshStateProtocolMap.remove(Integer.valueOf(iIntValue));
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    IDXStateProtocol iDXStateProtocol = (IDXStateProtocol) ((WeakReference) it.next()).get();
                    if (iDXStateProtocol != null) {
                        iDXStateProtocol.markReactActionEnd();
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            this.needRefreshStateProtocolMap.remove(Integer.valueOf(iIntValue));
            throw th;
        }
        this.needRefreshStateProtocolMap.remove(Integer.valueOf(iIntValue));
    }

    public final void markReactActionBegin(@NotNull Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Integer stateId = getStateId(params);
        this.needRefreshStateProtocolMap.put(Integer.valueOf(stateId != null ? stateId.intValue() : -1), new ArrayList());
    }

    public final boolean addStateProtocolNode(int key, @NotNull IDXStateProtocol idxStateProtocol) {
        Intrinsics.checkNotNullParameter(idxStateProtocol, "idxStateProtocol");
        if (this.needRefreshStateProtocolMap.get(Integer.valueOf(key)) == null) {
            this.needRefreshStateProtocolMap.put(Integer.valueOf(key), new ArrayList());
        }
        List<WeakReference<IDXStateProtocol>> list = this.needRefreshStateProtocolMap.get(Integer.valueOf(key));
        Intrinsics.checkNotNull(list);
        List<WeakReference<IDXStateProtocol>> list2 = list;
        Iterator<WeakReference<IDXStateProtocol>> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().get(), idxStateProtocol)) {
                return true;
            }
        }
        list2.add(new WeakReference<>(idxStateProtocol));
        return true;
    }
}
