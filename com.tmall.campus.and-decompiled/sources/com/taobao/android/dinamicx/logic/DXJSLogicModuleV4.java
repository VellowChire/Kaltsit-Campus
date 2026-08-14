package com.taobao.android.dinamicx.logic;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dxng.bridge.BridgeContant;
import com.taobao.android.dxv4common.model.node.DXV4Properties;
import com.taobao.android.dxv4common.model.responsive.IDXStateProtocol;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.model.variable.DXVariableInfo;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;
import com.taobao.android.weex_framework.util.MUSUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class DXJSLogicModuleV4 extends MUSModule {
    private final AbilityHubAdapter mAdapter;
    private Map<Integer, List<WeakReference<IDXStateProtocol>>> needRefreshStateProtocolMap;

    public DXJSLogicModuleV4(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
        this.needRefreshStateProtocolMap = new HashMap();
        AbilityEnv abilityEnv = new AbilityEnv(TextUtils.isEmpty(mUSDKInstance.getOriginURLString()) ? mUSDKInstance.getOriginURLString() : "default", "DX");
        this.mAdapter = new AbilityHubAdapter(abilityEnv);
        abilityEnv.withContext(mUSDKInstance.getContext().getUIContext());
    }

    @MUSMethod(uiThread = true)
    public void asyncCall(@Nullable final String str, @Nullable final String str2, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable final MUSCallback mUSCallback) {
        try {
            AbilityContext abilityContext = new AbilityContext();
            buildAbilityContext(abilityContext, getDXRuntimeContextFromEnvArgs(jSONObject2));
            this.mAdapter.asyncCall(str, str2, abilityContext, jSONObject, new IOnCallbackListener() { // from class: com.taobao.android.dinamicx.logic.DXJSLogicModuleV4.1
                @Override // com.alibaba.ability.callback.IOnCallbackListener
                public void onCallback(@NotNull ExecuteResult executeResult) {
                    if (mUSCallback != null) {
                        JSONObject jSONObject3 = new JSONObject(executeResult.toFormattedData());
                        if (DinamicXEngine.isDebug()) {
                            DXLog.m78477e("mega", str + SymbolExpUtil.SYMBOL_COLON + str2 + " callback " + jSONObject3.toJSONString());
                        }
                        mUSCallback.invokeAndKeepAlive(jSONObject3);
                    }
                }
            });
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            if (mUSCallback != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("type", (Object) "result");
                jSONObject3.put("statusCode", (Object) 199);
                jSONObject3.put("msg", (Object) e.getMessage());
                mUSCallback.invokeAndKeepAlive(jSONObject3);
            }
        }
    }

    @MUSMethod(uiThread = false)
    public Object syncCall(@Nullable final String str, @Nullable final String str2, @Nullable final JSONObject jSONObject, @Nullable final JSONObject jSONObject2) {
        final JSONObject[] jSONObjectArr = {new JSONObject()};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.logic.DXJSLogicModuleV4.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbilityContext abilityContext = new AbilityContext();
                    DXJSLogicModuleV4 dXJSLogicModuleV4 = DXJSLogicModuleV4.this;
                    dXJSLogicModuleV4.buildAbilityContext(abilityContext, dXJSLogicModuleV4.getDXRuntimeContextFromEnvArgs(jSONObject2));
                    ExecuteResult executeResultSyncCall = DXJSLogicModuleV4.this.mAdapter.syncCall(str, str2, abilityContext, jSONObject, new IOnCallbackListener() { // from class: com.taobao.android.dinamicx.logic.DXJSLogicModuleV4.2.1
                        @Override // com.alibaba.ability.callback.IOnCallbackListener
                        public void onCallback(@NonNull ExecuteResult executeResult) {
                        }
                    });
                    if (executeResultSyncCall != null) {
                        jSONObjectArr[0] = new JSONObject(executeResultSyncCall.toFormattedData());
                    }
                } catch (Throwable th) {
                    jSONObjectArr[0] = DXJSLogicModuleV4.this.createExceptionObject(th.getMessage());
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            createExceptionObject(e.getMessage());
        }
        return jSONObjectArr[0];
    }

    @MUSMethod(uiThread = true)
    public void setState(@Nullable String str, @Nullable Object obj, JSONObject jSONObject) {
        try {
            if (obj instanceof String) {
                obj = JSON.parse((String) obj);
            }
        } catch (JSONException e) {
            DXExceptionUtil.printStack(e);
        }
        _setState(str, obj, jSONObject);
    }

    @MUSMethod(uiThread = false)
    public void onExceptionCaught(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String jSONString = jSONObject.toJSONString();
        if (DinamicXEngine.isDebug()) {
            DXLog.m78473e(jSONString);
            throw new RuntimeException(jSONString);
        }
    }

    @MUSMethod(uiThread = false)
    public void log(@Nullable String str, @Nullable String str2) {
        DXLog.m78477e(str, str2);
    }

    @MUSMethod(uiThread = true)
    public void markReactActionEnd(int i) {
        try {
            List<WeakReference<IDXStateProtocol>> list = this.needRefreshStateProtocolMap.get(Integer.valueOf(i));
            this.needRefreshStateProtocolMap.remove(Integer.valueOf(i));
            if (list != null) {
                Iterator<WeakReference<IDXStateProtocol>> it = list.iterator();
                while (it.hasNext()) {
                    IDXStateProtocol iDXStateProtocol = it.next().get();
                    if (iDXStateProtocol != null) {
                        iDXStateProtocol.markReactActionEnd();
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            this.needRefreshStateProtocolMap.remove(Integer.valueOf(i));
            throw th;
        }
        this.needRefreshStateProtocolMap.remove(Integer.valueOf(i));
    }

    @MUSMethod(uiThread = true)
    public void markReactActionBegin(int i) {
        this.needRefreshStateProtocolMap.put(Integer.valueOf(i), new ArrayList());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @MUSMethod(uiThread = false)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MUSValue evaluateExprWithNameAndArgs(String str, Object obj, JSONObject jSONObject) {
        DXRuntimeContext dXRuntimeContextFromEnvArgs = getDXRuntimeContextFromEnvArgs(jSONObject);
        if (dXRuntimeContextFromEnvArgs instanceof DXRuntimeContext) {
            if (obj instanceof String) {
                String str2 = (String) obj;
                JSONArray array = str2.length() > 0 ? JSON.parseArray(str2) : null;
                int size = array == null ? 0 : array.size();
                DXExpressionVar[] dXExpressionVarArr = new DXExpressionVar[size];
                for (int i = 0; i < size; i++) {
                    dXExpressionVarArr[i] = DXExpressionVar.convertObjectToVar(array.get(i));
                }
                try {
                    DXEvent dXEventFormEnvArgs = getDXEventFormEnvArgs(jSONObject);
                    HashMap map = new HashMap();
                    map.put(IDXV4Function.EXTRA_PARAMS_EVENT, dXEventFormEnvArgs);
                    DXExpressionVar dXExpressionVarCallFunction = dXRuntimeContextFromEnvArgs.getEngineContext().getEngine().getIdxExpressionEngine().callFunction(dXRuntimeContextFromEnvArgs, str, DXExpressionVar.ofNull(), size, dXExpressionVarArr, map);
                    if (dXExpressionVarCallFunction.isNullOrUndefined()) {
                        return MUSValue.ofNill();
                    }
                    return MUSUtils.castToMUSValue(dXExpressionVarCallFunction.toObject());
                } catch (DXExprFunctionError e) {
                    DXExceptionUtil.printStack(e);
                }
            }
        }
        return MUSValue.ofNill();
    }

    @MUSMethod(uiThread = false)
    public MUSValue getVariableByName(@Nullable String str, JSONObject jSONObject) {
        try {
            DXRuntimeContext dXRuntimeContextFromEnvArgs = getDXRuntimeContextFromEnvArgs(jSONObject);
            if (dXRuntimeContextFromEnvArgs instanceof DXRuntimeContext) {
                if (Objects.equals(str, "runtimeContext")) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("data", (Object) dXRuntimeContextFromEnvArgs.getData());
                    return MUSUtils.castToMUSValue(jSONObject2);
                }
                return convert(DXGlobalCenter.getIdxv4Protocol().getIdxVariableProvider().getVariable(dXRuntimeContextFromEnvArgs, str));
            }
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
        return MUSValue.ofNill();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildAbilityContext(IAbilityContext iAbilityContext, DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null) {
            dXRuntimeContext = (DXRuntimeContext) getInstance().getExecuteContext();
        }
        if (dXRuntimeContext instanceof DXRuntimeContext) {
            DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext = new DXUIAbilityRuntimeContext();
            dXUIAbilityRuntimeContext.setContext(dXRuntimeContext.getContext());
            dXUIAbilityRuntimeContext.setView(dXRuntimeContext.getNativeView());
            dXUIAbilityRuntimeContext.setAbilityEngine(dXRuntimeContext.getEngineContext().getEngine().getAbilityEngine());
            dXUIAbilityRuntimeContext.setDXRootView(dXRuntimeContext.getRootView());
            dXUIAbilityRuntimeContext.setWidgetNode(dXRuntimeContext.getWidgetNode());
            iAbilityContext.setUserContext(dXUIAbilityRuntimeContext);
            AbilityEnv abilityEnv = new AbilityEnv(dXRuntimeContext.getBizType(), "DX");
            abilityEnv.withContext(dXRuntimeContext.getContext());
            iAbilityContext.setEnv(abilityEnv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject createExceptionObject(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", (Object) "result");
        jSONObject.put("statusCode", (Object) 199);
        jSONObject.put("msg", (Object) str);
        return jSONObject;
    }

    private void _setState(@Nullable String str, @Nullable Object obj, JSONObject jSONObject) {
        DXV4Properties dxv4Properties;
        IDXStateProtocol iDXStateProtocol;
        DXRuntimeContext dXRuntimeContextFromEnvArgs = getDXRuntimeContextFromEnvArgs(jSONObject);
        if (!(dXRuntimeContextFromEnvArgs instanceof DXRuntimeContext) || (dxv4Properties = dXRuntimeContextFromEnvArgs.getWidgetNode().getDxv4Properties()) == null || dxv4Properties.getStateMap() == null || (iDXStateProtocol = dxv4Properties.getStateMap().get(str)) == null) {
            return;
        }
        try {
            int intValue = jSONObject.getJSONObject("params").getJSONObject("dx_runtimeContext").getIntValue(BridgeContant.KEY_STATE_ID);
            if (!this.needRefreshStateProtocolMap.containsKey(Integer.valueOf(intValue))) {
                iDXStateProtocol.setState(obj);
            } else {
                addStateProtocolNode(intValue, iDXStateProtocol);
                iDXStateProtocol.setState(obj, false);
            }
        } catch (Exception unused) {
            iDXStateProtocol.setState(obj);
        }
    }

    private void addStateProtocolNode(int i, IDXStateProtocol iDXStateProtocol) {
        List<WeakReference<IDXStateProtocol>> arrayList = this.needRefreshStateProtocolMap.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.needRefreshStateProtocolMap.put(Integer.valueOf(i), arrayList);
        }
        Iterator<WeakReference<IDXStateProtocol>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().get() == iDXStateProtocol) {
                return;
            }
        }
        arrayList.add(new WeakReference<>(iDXStateProtocol));
    }

    private static MUSValue convert(DXVariableInfo dXVariableInfo) {
        if (dXVariableInfo == null) {
            return MUSValue.ofNill();
        }
        short variableValueType = dXVariableInfo.getVariableValueType();
        if (variableValueType == 0) {
            return MUSValue.ofNill();
        }
        if (variableValueType == 1 || variableValueType == 2) {
            return MUSValue.ofInt(dXVariableInfo.getVariableResult().getIntValue());
        }
        if (variableValueType == 3) {
            return MUSValue.ofFloat(dXVariableInfo.getVariableResult().getDoubleValue());
        }
        if (variableValueType == 4) {
            return MUSValue.ofString(dXVariableInfo.getVariableResult().getValue().toString());
        }
        if (variableValueType == 8 || variableValueType == 9) {
            return MUSValue.ofJSON(dXVariableInfo.getVariableResult().getValue() == null ? null : dXVariableInfo.getVariableResult().getValue());
        }
        if (variableValueType == 15) {
            return MUSValue.ofBool(dXVariableInfo.getVariableResult().getBoolValue());
        }
        return MUSValue.ofNill();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DXRuntimeContext getDXRuntimeContextFromEnvArgs(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return (DXRuntimeContext) ((WeakReference) ((Map) getInstance().getExecuteContext()).get(jSONObject.getJSONObject("params").getJSONObject("dx_runtimeContext").getString("identifier"))).get();
        } catch (Exception unused) {
            DXRemoteLog.remoteLoge(" getDXRuntimeContextFromEnvArgs return null");
            return null;
        }
    }

    private DXEvent getDXEventFormEnvArgs(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return (DXEvent) ((WeakReference) ((Map) getInstance().getExecuteContext()).get(jSONObject.getJSONObject("params").getJSONObject(BridgeContant.KEY_DX_EVENT).getString("identifier"))).get();
        } catch (Exception unused) {
            DXRemoteLog.remoteLoge(" getDXEventFormEnvArgs return null");
            return null;
        }
    }
}
