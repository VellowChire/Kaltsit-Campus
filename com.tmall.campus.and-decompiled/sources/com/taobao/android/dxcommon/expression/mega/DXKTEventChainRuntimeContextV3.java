package com.taobao.android.dxcommon.expression.mega;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.eventchain.DXMegaUtil;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dxcommon.IDXRuntimeContext;
import com.taobao.android.dxcommon.expression.DXNanoExprEngine;
import com.taobao.android.dxcommon.expression.IDXExprContext;

/* JADX INFO: loaded from: classes6.dex */
public class DXKTEventChainRuntimeContextV3 implements IDXCallMegaRuntimeContext {
    AbilityHubAdapter abilityHubAdapter;
    AKAbilityRuntimeContext akAbilityRuntimeContext;
    IDXExprContext exprContext;
    DXNanoExprEngine exprEngine;
    DXRuntimeContext runtimeContext;

    public DXKTEventChainRuntimeContextV3(IDXExprContext iDXExprContext) {
        DXRuntimeContext dXRuntimeContext = (DXRuntimeContext) iDXExprContext.getDXRuntimeContext();
        this.runtimeContext = dXRuntimeContext;
        this.abilityHubAdapter = dXRuntimeContext.getEngine().getAbilityHubAdapter();
        this.exprEngine = iDXExprContext.getExprEngine();
        this.exprContext = iDXExprContext;
    }

    @Override // com.taobao.android.dxcommon.expression.mega.IDXCallMegaRuntimeContext
    public AbilityHubAdapter getAbilityAdapter() {
        return this.abilityHubAdapter;
    }

    @Override // com.taobao.android.dxcommon.expression.mega.IDXCallMegaRuntimeContext
    public IDXRuntimeContext getDXRuntimeContext() {
        return this.runtimeContext;
    }

    @Override // com.taobao.android.dxcommon.expression.mega.IKTChainInterface
    public void buildMegaAbilityContext(IAbilityContext iAbilityContext, IDXCallMegaRuntimeContext iDXCallMegaRuntimeContext) {
        DXMegaUtil.buildAbilityContext(iAbilityContext, (DXRuntimeContext) iDXCallMegaRuntimeContext.getDXRuntimeContext());
    }

    @Override // com.taobao.android.dxcommon.expression.mega.IDXCallMegaRuntimeContext
    public AKAbilityEngine getAKAbilityEngine() {
        return ((DXRuntimeContext) getDXRuntimeContext()).getEngine().getAbilityEngine();
    }

    @Override // com.taobao.android.dxcommon.expression.mega.IDXCallMegaRuntimeContext
    public IDXExprContext getIDXExprContext() {
        return this.exprContext;
    }

    @Override // com.taobao.android.dxcommon.expression.mega.IDXCallMegaRuntimeContext
    public AKAbilityRuntimeContext getAKAbilityRuntimeContext() {
        return createAKAbilityRuntimeContext();
    }

    private AKAbilityRuntimeContext createAKAbilityRuntimeContext() {
        DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext = new DXUIAbilityRuntimeContext();
        this.akAbilityRuntimeContext.setContext(this.runtimeContext.getContext());
        dXUIAbilityRuntimeContext.setView(this.runtimeContext.getNativeView());
        dXUIAbilityRuntimeContext.setAbilityEngine(getAKAbilityEngine());
        dXUIAbilityRuntimeContext.setDXRootView(this.runtimeContext.getRootView());
        dXUIAbilityRuntimeContext.setWidgetNode(this.runtimeContext.getWidgetNode());
        return dXUIAbilityRuntimeContext;
    }
}
