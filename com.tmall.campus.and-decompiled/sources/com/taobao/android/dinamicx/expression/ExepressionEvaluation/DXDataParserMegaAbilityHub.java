package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXEventChainResult;
import com.taobao.android.dinamicx.eventchain.DXMegaUtil;
import com.taobao.android.dinamicx.eventchain.MegaAbilityFinishResult;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.log.DXLog;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserMegaAbilityHub extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_MEGAABILITYHUB = -1513454629675625835L;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        DinamicXEngine engine;
        AbilityHubAdapter abilityHubAdapter;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject(0);
        DXEngineContext engineContext = dXRuntimeContext.getEngineContext();
        if (engineContext != null && (engine = engineContext.getEngine()) != null && (abilityHubAdapter = engine.getAbilityHubAdapter()) != null && objArr != null && objArr.length >= 2) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                Object obj2 = objArr[1];
                if (obj2 instanceof String) {
                    String str = (String) obj;
                    String str2 = (String) obj2;
                    if (objArr.length > 2) {
                        Object obj3 = objArr[2];
                        if (obj3 instanceof JSONObject) {
                            jSONObject = (JSONObject) obj3;
                        } else {
                            jSONObject = new JSONObject(0);
                        }
                        AbilityContext abilityContext = new AbilityContext();
                        DXMegaUtil.buildAbilityContext(abilityContext, dXRuntimeContext);
                        IOnCallbackListener iOnCallbackListener = new IOnCallbackListener() { // from class: com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMegaAbilityHub.1
                            @Override // com.alibaba.ability.callback.IOnCallbackListener
                            public void onCallback(@NotNull ExecuteResult executeResult) {
                            }
                        };
                        ExecuteResult executeResultCallInnerMega = DXMegaUtil.callInnerMega(str, dXRuntimeContext, str2, abilityContext, jSONObject, iOnCallbackListener);
                        if (executeResultCallInnerMega != null) {
                            return DXEventChainResult.createResult(new MegaAbilityFinishResult(executeResultCallInnerMega));
                        }
                        ExecuteResult executeResultSyncCall = abilityHubAdapter.syncCall(str, str2, abilityContext, jSONObject, iOnCallbackListener);
                        if (executeResultSyncCall != null && executeResultSyncCall.getMStatusCode() <= 99 && executeResultSyncCall.getData() != null) {
                            if (DXABGlobalManager.isOpenEventChainLog()) {
                                DXLog.logEventChain("DXDataParserMegaAbilityHub " + JSON.toJSONString(executeResultSyncCall));
                            }
                            return executeResultSyncCall.getData().get("result");
                        }
                    }
                }
            }
        }
        return jSONObject2;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "megaAbilityHub";
    }
}
