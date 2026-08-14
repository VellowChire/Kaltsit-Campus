package com.taobao.android.dxv4common.model.node.event;

import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dxv4common.model.node.IDXEventProperty;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXEventProperty implements IDXEventProperty {
    byte eventType;

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public byte getEventType() {
        return this.eventType;
    }

    public IDXExpressionEngine.EngineResult exeExprWithIndex(DXWidgetNode dXWidgetNode, int i, Map map) {
        IDXExpressionEngine idxExpressionEngine = dXWidgetNode.getDXRuntimeContext().getEngineContext().getEngine().getIdxExpressionEngine();
        if (idxExpressionEngine == null) {
            return null;
        }
        IDXExpressionEngine.EngineResult engineResultRun = idxExpressionEngine.run(dXWidgetNode.getDXRuntimeContext(), i, DXGlobalCenter.getIdxv4Protocol().getIdxVariableProvider(), map);
        if (!DinamicXEngine.isDebug() || (engineResultRun != null && engineResultRun.success)) {
            return engineResultRun;
        }
        throw new RuntimeException(engineResultRun.errorMsg);
    }
}
