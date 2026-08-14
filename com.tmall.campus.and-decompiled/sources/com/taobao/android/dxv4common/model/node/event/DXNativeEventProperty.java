package com.taobao.android.dxv4common.model.node.event;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.IDXEventHandler;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dxv4common.exception.DXEventException;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeEventProperty extends DXEventProperty {
    int eventArgsExprIndex;
    long eventNameHash;

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public String getMethodName() {
        return null;
    }

    public DXNativeEventProperty(long j, int i) {
        this.eventNameHash = j;
        this.eventArgsExprIndex = i;
        this.eventType = (byte) 2;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public long getEventNameExprIndex() {
        return this.eventNameHash;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public int getEventArgsExprIndex() {
        return this.eventArgsExprIndex;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public boolean executeEvent(DXEvent dXEvent, DXRuntimeContext dXRuntimeContext) {
        IDXEventHandler eventHandlerWithId;
        if (dXRuntimeContext == null || (eventHandlerWithId = dXRuntimeContext.getEventHandlerWithId(this.eventNameHash)) == null) {
            return false;
        }
        HashMap map = new HashMap();
        map.put(IDXV4Function.EXTRA_PARAMS_EVENT, dXEvent);
        if (this.eventArgsExprIndex >= 0) {
            IDXExpressionEngine.EngineResult engineResultExeExprWithIndex = exeExprWithIndex(dXRuntimeContext.getWidgetNode(), this.eventArgsExprIndex, map);
            if (engineResultExeExprWithIndex != null && engineResultExeExprWithIndex.success) {
                if (engineResultExeExprWithIndex.result.isArray()) {
                    eventHandlerWithId.handleEvent(dXEvent, engineResultExeExprWithIndex.result.getArray().toArray(), dXRuntimeContext);
                } else {
                    eventHandlerWithId.handleEvent(dXEvent, null, dXRuntimeContext);
                }
                return true;
            }
            throw new DXEventException("执行事件失败: " + this.eventNameHash);
        }
        eventHandlerWithId.handleEvent(dXEvent, null, dXRuntimeContext);
        return true;
    }
}
