package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXEventChainManager;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserAbilityHub extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_ABILITYHUB = -8392059985777200873L;

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        DinamicXEngine engine;
        DXEventChainManager eventChainManager;
        AKAbilityEngine abilityEngine;
        Object jSONObject;
        JSONObject jSONObject2 = new JSONObject(0);
        DXEngineContext engineContext = dXRuntimeContext.getEngineContext();
        if (engineContext != null && (engine = engineContext.getEngine()) != null && (eventChainManager = engine.getEventChainManager()) != null && (abilityEngine = eventChainManager.getAbilityEngine()) != null && objArr != null && objArr.length >= 1) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                Object obj2 = (String) obj;
                if (objArr.length > 1) {
                    Object obj3 = objArr[1];
                    if (obj3 instanceof JSONObject) {
                        jSONObject = (JSONObject) obj3;
                    } else {
                        jSONObject = new JSONObject(0);
                    }
                    JSONObject jSONObject3 = new JSONObject(2);
                    jSONObject3.put("type", obj2);
                    jSONObject3.put("params", jSONObject);
                    DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext = new DXUIAbilityRuntimeContext();
                    dXUIAbilityRuntimeContext.setContext(dXRuntimeContext.getContext());
                    dXUIAbilityRuntimeContext.setView(dXRuntimeContext.getNativeView());
                    dXUIAbilityRuntimeContext.setAbilityEngine(abilityEngine);
                    dXUIAbilityRuntimeContext.setDXRootView(dXRuntimeContext.getRootView());
                    dXUIAbilityRuntimeContext.setWidgetNode(dXRuntimeContext.getWidgetNode());
                    AKAbilityExecuteResult aKAbilityExecuteResultExecuteAbility = abilityEngine.executeAbility(jSONObject3, dXUIAbilityRuntimeContext, new AKIAbilityCallback() { // from class: com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserAbilityHub.1
                        @Override // com.taobao.android.abilitykit.AKIAbilityCallback
                        public void callback(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
                        }
                    });
                    if (aKAbilityExecuteResultExecuteAbility instanceof AKAbilityFinishedResult) {
                        return aKAbilityExecuteResultExecuteAbility.getResult();
                    }
                }
            }
        }
        return jSONObject2;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "abilityHub";
    }
}
