package com.taobao.android.dxv4common.model.node.event;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.IDXEventHandler;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.template.utils.DXHashUtil;
import com.taobao.android.dxv4common.exception.DXEventException;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeEventExprProperty extends DXEventProperty {
    int eventArgsExprIndex;
    int eventNameExprIndex;

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public String getMethodName() {
        return null;
    }

    public DXNativeEventExprProperty(int i, int i2) {
        this.eventNameExprIndex = i;
        this.eventArgsExprIndex = i2;
        this.eventType = (byte) 3;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public long getEventNameExprIndex() {
        return this.eventNameExprIndex;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public int getEventArgsExprIndex() {
        return this.eventArgsExprIndex;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public boolean executeEvent(DXEvent dXEvent, DXRuntimeContext dXRuntimeContext) {
        long jHash;
        if (dXRuntimeContext != null && dXRuntimeContext.getWidgetNode() != null) {
            HashMap map = new HashMap();
            map.put(IDXV4Function.EXTRA_PARAMS_EVENT, dXEvent);
            IDXExpressionEngine.EngineResult engineResultExeExprWithIndex = exeExprWithIndex(dXRuntimeContext.getWidgetNode(), this.eventNameExprIndex, map);
            if (engineResultExeExprWithIndex != null && engineResultExeExprWithIndex.success) {
                if (engineResultExeExprWithIndex.result.isString()) {
                    jHash = DXHashUtil.hash(engineResultExeExprWithIndex.result.convertToString());
                } else {
                    jHash = engineResultExeExprWithIndex.result.getLong();
                }
                IDXEventHandler eventHandlerWithId = dXRuntimeContext.getEventHandlerWithId(jHash);
                if (eventHandlerWithId == null) {
                    return false;
                }
                if (this.eventArgsExprIndex >= 0) {
                    IDXExpressionEngine.EngineResult engineResultExeExprWithIndex2 = exeExprWithIndex(dXRuntimeContext.getWidgetNode(), this.eventArgsExprIndex, map);
                    if (engineResultExeExprWithIndex2 != null && engineResultExeExprWithIndex2.success) {
                        if (engineResultExeExprWithIndex2.result.isArray()) {
                            eventHandlerWithId.handleEvent(dXEvent, engineResultExeExprWithIndex2.result.getArray().toArray(), dXRuntimeContext);
                        } else {
                            eventHandlerWithId.handleEvent(dXEvent, null, dXRuntimeContext);
                        }
                        return true;
                    }
                    throw new DXEventException("执行事件失败: " + jHash);
                }
                eventHandlerWithId.handleEvent(dXEvent, null, dXRuntimeContext);
                return true;
            }
        }
        return false;
    }
}
