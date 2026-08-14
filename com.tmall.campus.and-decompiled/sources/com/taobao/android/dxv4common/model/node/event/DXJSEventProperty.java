package com.taobao.android.dxv4common.model.node.event;

import android.util.Pair;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dxv4common.logic.p1455js.DXJSLogicBytesTask;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.IDXLogicEngine;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXJSEventProperty extends DXEventProperty {
    String methodName;
    String moduleName;
    String packageName;

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public int getEventArgsExprIndex() {
        return -1;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public long getEventNameExprIndex() {
        return -1L;
    }

    public DXJSEventProperty(String str, String str2, String str3) {
        this.moduleName = str;
        this.methodName = str2;
        this.packageName = str3;
        this.eventType = (byte) 1;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public String getMethodName() {
        return this.methodName;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public boolean executeEvent(DXEvent dXEvent, DXRuntimeContext dXRuntimeContext) {
        DXRuntimeContext dXRuntimeContextFindRootRuntimeContext = findRootRuntimeContext(dXRuntimeContext.getWidgetNode());
        if (dXRuntimeContextFindRootRuntimeContext == null || dXRuntimeContext.getEngineContext() == null || dXRuntimeContext.getEngineContext().getEngine() == null || dXRuntimeContext.getEngineContext().getEngine().getDxLogicEngine() == null || dXRuntimeContextFindRootRuntimeContext.getWidgetNode() == null) {
            DXLog.m78477e("DinamicX", "call logic 失败 rootRuntimeContext == null");
            return false;
        }
        if (dXRuntimeContext.getDxTemplateItem() == null) {
            DXLog.m78477e("DinamicX", "call logic 失败 runtimeContext.getDxTemplateItem() == null");
            return false;
        }
        IDXLogicEngine dxLogicEngine = dXRuntimeContext.getEngineContext().getEngine().getDxLogicEngine();
        int iHashCode = dXRuntimeContextFindRootRuntimeContext.getDxTemplateItem().getIdentifier().hashCode();
        if (!dxLogicEngine.contains(iHashCode)) {
            List<Pair<String, byte[]>> logicData = dXRuntimeContextFindRootRuntimeContext.getWidgetNode().getDxv4Properties().getLogicData();
            if (logicData == null || logicData.isEmpty()) {
                DXLog.print("主线程加载 " + dXRuntimeContext.getDxTemplateItem().getIdentifier() + " 的 logic 文件");
                DXJSLogicBytesTask.syncLoadData(dXRuntimeContextFindRootRuntimeContext.getWidgetNode());
                logicData = dXRuntimeContextFindRootRuntimeContext.getWidgetNode().getDxv4Properties().getLogicData();
            }
            dxLogicEngine.createInstance(iHashCode, dXRuntimeContext, logicData);
        }
        dxLogicEngine.run(iHashCode, dXRuntimeContext, this.moduleName, this.methodName, 1, new DXExpressionVar[]{DXExpressionVar.ofJavaObject(dXEvent)});
        return true;
    }

    private DXRuntimeContext findRootRuntimeContext(DXWidgetNode dXWidgetNode) {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
        if (dXWidgetNode == null || (dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode()) == null) {
            return null;
        }
        if ((dXWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) dXWidgetNodeQueryRootWidgetNode.getParentWidget()).get__StorageType() == 1) {
            return findRootRuntimeContext(dXWidgetNodeQueryRootWidgetNode.getParentWidget());
        }
        return dXWidgetNodeQueryRootWidgetNode.getDXRuntimeContext();
    }
}
