package com.taobao.android.dinamicx.eventchain;

import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChainExpressionSourceContext {
    private AKAbilityRuntimeContext abilityRuntimeContext;
    private DXEvent event;
    private Object eventChainData;
    private Object eventChainEventData;
    private boolean isCancel;
    private Object lastData;

    public void setAbilityRuntimeContext(AKAbilityRuntimeContext aKAbilityRuntimeContext) {
        this.abilityRuntimeContext = aKAbilityRuntimeContext;
    }

    public AKAbilityRuntimeContext getAbilityRuntimeContext() {
        return this.abilityRuntimeContext;
    }

    public Object getLastData() {
        return this.lastData;
    }

    public void setLastData(Object obj) {
        this.lastData = obj;
    }

    public Object getEventChainData() {
        return this.eventChainData;
    }

    public void setEventChainData(Object obj) {
        this.eventChainData = obj;
    }

    public Object getEventChainEventData() {
        return this.eventChainEventData;
    }

    public void setEventChainEventData(Object obj) {
        this.eventChainEventData = obj;
    }

    public DXEvent getEvent() {
        return this.event;
    }

    public void setEvent(DXEvent dXEvent) {
        this.event = dXEvent;
    }

    public boolean isCancel() {
        return this.isCancel;
    }

    public void setCancel(boolean z) {
        this.isCancel = z;
    }
}
