package com.taobao.android.dinamicx.logic;

import android.os.Handler;
import android.os.Looper;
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
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dxv4common.model.node.DXV4Properties;
import com.taobao.android.dxv4common.model.responsive.IDXStateProtocol;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.model.variable.DXVariableInfo;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;
import com.taobao.android.weex_framework.util.MUSUtils;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class DXLogicModule extends MUSModule {
    private final AbilityHubAdapter mAdapter;

    public DXLogicModule(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
        AbilityEnv abilityEnv = new AbilityEnv(TextUtils.isEmpty(mUSDKInstance.getOriginURLString()) ? mUSDKInstance.getOriginURLString() : "default", "DX");
        this.mAdapter = new AbilityHubAdapter(abilityEnv);
        abilityEnv.withContext(mUSDKInstance.getContext().getUIContext());
    }

    @MUSMethod(uiThread = true)
    public void asyncCall(@Nullable final String str, @Nullable final String str2, @Nullable MUSValue mUSValue, @Nullable final MUSCallback mUSCallback) {
        JSONObject jSONObject = new JSONObject();
        if (mUSValue != null) {
            try {
                if (mUSValue.getType() == 8) {
                    jSONObject = JSON.parseObject(mUSValue.getJSONStringValue());
                }
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
                if (mUSCallback != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", (Object) "result");
                    jSONObject2.put("statusCode", (Object) 199);
                    jSONObject2.put("msg", (Object) e.getMessage());
                    mUSCallback.invokeAndKeepAlive(jSONObject2);
                    return;
                }
                return;
            }
        }
        JSONObject jSONObject3 = jSONObject;
        AbilityContext abilityContext = new AbilityContext();
        buildAbilityContext(abilityContext);
        this.mAdapter.asyncCall(str, str2, abilityContext, jSONObject3, new IOnCallbackListener() { // from class: com.taobao.android.dinamicx.logic.DXLogicModule.1
            @Override // com.alibaba.ability.callback.IOnCallbackListener
            public void onCallback(@NotNull ExecuteResult executeResult) {
                if (mUSCallback != null) {
                    JSONObject jSONObject4 = new JSONObject(executeResult.toFormattedData());
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78477e("mega", str + SymbolExpUtil.SYMBOL_COLON + str2 + " callback " + jSONObject4.toJSONString());
                    }
                    mUSCallback.invokeAndKeepAlive(jSONObject4);
                }
            }
        });
    }

    @MUSMethod(uiThread = false)
    public JSONObject syncCall(@Nullable final String str, @Nullable final String str2, @Nullable MUSValue mUSValue, @Nullable MUSCallback mUSCallback) {
        JSONObject jSONObject = new JSONObject();
        if (mUSValue != null) {
            try {
                if (mUSValue.getType() == 8) {
                    jSONObject = JSON.parseObject(mUSValue.getJSONStringValue());
                }
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        }
        final JSONObject jSONObject2 = jSONObject;
        final JSONObject[] jSONObjectArr = {new JSONObject()};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.dinamicx.logic.DXLogicModule.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbilityContext abilityContext = new AbilityContext();
                    DXLogicModule.this.buildAbilityContext(abilityContext);
                    ExecuteResult executeResultSyncCall = DXLogicModule.this.mAdapter.syncCall(str, str2, abilityContext, jSONObject2, new IOnCallbackListener() { // from class: com.taobao.android.dinamicx.logic.DXLogicModule.2.1
                        @Override // com.alibaba.ability.callback.IOnCallbackListener
                        public void onCallback(@NonNull ExecuteResult executeResult) {
                        }
                    });
                    if (executeResultSyncCall != null) {
                        jSONObjectArr[0] = new JSONObject(executeResultSyncCall.toFormattedData());
                    }
                } catch (Throwable th) {
                    jSONObjectArr[0] = DXLogicModule.this.createExceptionObject(th.getMessage());
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            createExceptionObject(e2.getMessage());
        }
        return jSONObjectArr[0];
    }

    @MUSMethod(uiThread = true)
    public void setStateFromNativeSync(@Nullable String str, @Nullable Object obj, @Nullable MUSCallback mUSCallback) {
        setState(str, obj);
    }

    @MUSMethod(uiThread = false)
    public void setStateFromNativeAsync(@Nullable String str, @Nullable Object obj, @Nullable MUSCallback mUSCallback) {
        setState(str, obj);
    }

    @MUSMethod(uiThread = false)
    public void logNative(@Nullable String str, @Nullable String str2) {
        DXLog.m78477e(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @MUSMethod(uiThread = false)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MUSValue evaluateExprWithNameAndArgs(String str, Object obj) {
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext instanceof DXRuntimeContext) {
            if (obj instanceof String) {
                String str2 = (String) obj;
                JSONArray array = str2.length() > 0 ? JSON.parseArray(str2) : null;
                int size = array == null ? 0 : array.size();
                DXExpressionVar[] dXExpressionVarArr = new DXExpressionVar[size];
                for (int i = 0; i < size; i++) {
                    dXExpressionVarArr[i] = DXExpressionVar.convertObjectToVar(array.get(i));
                }
                try {
                    DXExpressionVar dXExpressionVarCallFunction = dXRuntimeContext.getEngineContext().getEngine().getIdxExpressionEngine().callFunction(dXRuntimeContext, str, DXExpressionVar.ofNull(), size, dXExpressionVarArr, null);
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
    public MUSValue getVariableByName(@Nullable String str) {
        try {
            DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
            if (dXRuntimeContext instanceof DXRuntimeContext) {
                if (Objects.equals(str, "runtimeContext")) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data", (Object) dXRuntimeContext.getData());
                    return MUSUtils.castToMUSValue(jSONObject);
                }
                return convert(DXGlobalCenter.getIdxv4Protocol().getIdxVariableProvider().getVariable(dXRuntimeContext, str));
            }
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
        return MUSValue.ofNill();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildAbilityContext(IAbilityContext iAbilityContext) {
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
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

    private void setState(@Nullable String str, @Nullable Object obj) {
        DXV4Properties dxv4Properties;
        IDXStateProtocol iDXStateProtocol;
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (!(dXRuntimeContext instanceof DXRuntimeContext) || (dxv4Properties = dXRuntimeContext.getWidgetNode().getDxv4Properties()) == null || dxv4Properties.getStateMap() == null || (iDXStateProtocol = dxv4Properties.getStateMap().get(str)) == null) {
            return;
        }
        iDXStateProtocol.setState(obj);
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

    private DXRuntimeContext getDXRuntimeContext() {
        Object executeContext = getInstance().getExecuteContext();
        if (!(executeContext instanceof Map)) {
            return null;
        }
        Object obj = ((Map) executeContext).get("runtimeContext");
        if (obj instanceof DXRuntimeContext) {
            return (DXRuntimeContext) obj;
        }
        return null;
    }
}
