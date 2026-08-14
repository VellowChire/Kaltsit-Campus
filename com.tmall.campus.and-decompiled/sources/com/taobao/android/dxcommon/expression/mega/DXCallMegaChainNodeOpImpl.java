package com.taobao.android.dxcommon.expression.mega;

import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXCallMegaChainNodeOpImpl {
    public static DXExpressionVar processMegaNode(String str, String str2, byte b, Map map, Map map2, IDXCallMegaRuntimeContext iDXCallMegaRuntimeContext) {
        AbilityContext abilityContext = new AbilityContext();
        iDXCallMegaRuntimeContext.buildMegaAbilityContext(abilityContext, iDXCallMegaRuntimeContext);
        if (b == 0) {
            iDXCallMegaRuntimeContext.getAbilityAdapter().asyncCall(str, str2, abilityContext, map, new DXMegaCallback(iDXCallMegaRuntimeContext, map2, str, str2));
            return DXExpressionVar.ofVoid();
        }
        if (b == 1) {
            ExecuteResult executeResultSyncCall = iDXCallMegaRuntimeContext.getAbilityAdapter().syncCall(str, str2, abilityContext, map, new DXMegaCallback(iDXCallMegaRuntimeContext, map2, str, str2));
            if (executeResultSyncCall != null && executeResultSyncCall.getMStatusCode() <= 99) {
                if (DXABGlobalManager.isOpenEventChainLog()) {
                    DXLog.logNanoEventChain("DXCallMegaChainNodeOpImpl SYNC CALL " + JSON.toJSONString(executeResultSyncCall));
                }
                if (executeResultSyncCall.getData() != null) {
                    return DXExpressionVar.ofJavaObject(executeResultSyncCall.getData().get("result"));
                }
                return DXExpressionVar.ofNull();
            }
            if (DXABGlobalManager.isOpenEventChainLog()) {
                DXLog.logNanoEventChain("SYNC CALL 失败 ", JSON.toJSONString(executeResultSyncCall));
            }
            return DXExpressionVar.ofNull();
        }
        return DXExpressionVar.ofVoid();
    }
}
