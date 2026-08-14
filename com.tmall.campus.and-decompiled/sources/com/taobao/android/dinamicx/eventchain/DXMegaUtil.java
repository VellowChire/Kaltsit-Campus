package com.taobao.android.dinamicx.eventchain;

import com.alibaba.ability.IAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ExecuteResult;
import com.taobao.android.dinamicx.DXRuntimeContext;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class DXMegaUtil {
    private static final String TAG = "DXMegaUtil";

    public static void buildAbilityContext(IAbilityContext iAbilityContext, DXRuntimeContext dXRuntimeContext) {
        DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext;
        if (iAbilityContext != null && (dXRuntimeContext instanceof DXRuntimeContext)) {
            if (dXRuntimeContext != null && dXRuntimeContext.getEventChainExpressionSourceContext() != null && (dXRuntimeContext.getEventChainExpressionSourceContext().getAbilityRuntimeContext() instanceof DXUIAbilityRuntimeContext)) {
                dXUIAbilityRuntimeContext = (DXUIAbilityRuntimeContext) dXRuntimeContext.getEventChainExpressionSourceContext().getAbilityRuntimeContext();
            } else {
                dXUIAbilityRuntimeContext = new DXUIAbilityRuntimeContext();
                dXUIAbilityRuntimeContext.setContext(dXRuntimeContext.getContext());
                dXUIAbilityRuntimeContext.setView(dXRuntimeContext.getNativeView());
                dXUIAbilityRuntimeContext.setAbilityEngine(dXRuntimeContext.getEngineContext().getEngine().getAbilityEngine());
                dXUIAbilityRuntimeContext.setDXRootView(dXRuntimeContext.getRootView());
                dXUIAbilityRuntimeContext.setWidgetNode(dXRuntimeContext.getWidgetNode());
            }
            iAbilityContext.setUserContext(dXUIAbilityRuntimeContext);
            AbilityEnv megaEnv = dXRuntimeContext.getEngine().getAbilityEngine().getMegaEnv();
            megaEnv.withContext(dXRuntimeContext.getContext());
            iAbilityContext.setEnv(megaEnv);
        }
    }

    public static ExecuteResult callInnerMega(String str, DXRuntimeContext dXRuntimeContext, @NotNull String str2, @NotNull IAbilityContext iAbilityContext, @NotNull Map<String, ?> map, @NotNull IOnCallbackListener iOnCallbackListener) {
        IAbility iAbility;
        if (dXRuntimeContext == null || dXRuntimeContext.getEngine() == null || dXRuntimeContext.getEngine().getMegaAbilityMap() == null || (iAbility = dXRuntimeContext.getEngine().getMegaAbilityMap().get(str)) == null) {
            return null;
        }
        return iAbility.execute(str2, iAbilityContext, map, new AbilityCallback(iOnCallbackListener));
    }
}
