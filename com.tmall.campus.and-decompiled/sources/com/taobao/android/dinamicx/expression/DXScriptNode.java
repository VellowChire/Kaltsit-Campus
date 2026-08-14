package com.taobao.android.dinamicx.expression;

import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprEngine;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXScriptNode extends DXExprNode {
    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public byte getType() {
        return (byte) 7;
    }

    public DXScriptNode() {
        this.type = (byte) 7;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[Catch: all -> 0x000a, TryCatch #0 {all -> 0x000a, blocks: (B:4:0x0003, B:9:0x000e, B:15:0x0022, B:19:0x0032, B:21:0x0038, B:23:0x003e, B:25:0x0053, B:27:0x0059, B:29:0x006e, B:32:0x0075, B:33:0x0079, B:35:0x0080, B:37:0x0086, B:38:0x008d, B:40:0x0093, B:18:0x002a, B:12:0x0016), top: B:51:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0021 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0022 A[Catch: all -> 0x000a, TryCatch #0 {all -> 0x000a, blocks: (B:4:0x0003, B:9:0x000e, B:15:0x0022, B:19:0x0032, B:21:0x0038, B:23:0x003e, B:25:0x0053, B:27:0x0059, B:29:0x006e, B:32:0x0075, B:33:0x0079, B:35:0x0080, B:37:0x0086, B:38:0x008d, B:40:0x0093, B:18:0x002a, B:12:0x0016), top: B:51:0x0003 }] */
    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object evaluate(@Nullable DXEvent dXEvent, DXRuntimeContext dXRuntimeContext) {
        DXExprEngine dXExprEngine;
        if (dXEvent != null) {
            try {
                if (dXEvent.isPrepareBind()) {
                    return null;
                }
                dXExprEngine = dXRuntimeContext.getEngineContext() != null ? null : dXRuntimeContext.getEngineContext().getDXExprEngine();
                if (dXExprEngine != null) {
                    return null;
                }
                String identifier = dXRuntimeContext.getDxTemplateItem() == null ? null : dXRuntimeContext.getDxTemplateItem().getIdentifier();
                if (!dXExprEngine.containsExprEngineDecode(identifier)) {
                    DXWidgetNode widgetNode = dXRuntimeContext.getWidgetNode();
                    if (widgetNode == null) {
                        DXLog.errorScriptExpr(identifier + " 执行表达式失败: thisNode == null");
                        return null;
                    }
                    DXWidgetNode dXWidgetNodeQueryRootWidgetNode = widgetNode.queryRootWidgetNode();
                    if (dXWidgetNodeQueryRootWidgetNode == null) {
                        DXLog.errorScriptExpr(identifier + " 执行表达式失败: rootNode == null)");
                        return null;
                    }
                    byte[] dxExprBytes = dXWidgetNodeQueryRootWidgetNode.getDxExprBytes();
                    if (dxExprBytes == null) {
                        return null;
                    }
                    dXExprEngine.decode(identifier, dxExprBytes, 0);
                }
                HashMap map = new HashMap();
                if (dXEvent != null && dXEvent.getArgs() != null) {
                    map.putAll(dXEvent.getArgs());
                }
                Map<String, DXExprVar> env = dXRuntimeContext.getEnv();
                if (env != null) {
                    map.putAll(env);
                }
                try {
                    DXExprEngine.EngineResult engineResultRun = dXExprEngine.run(dXRuntimeContext, dXEvent, identifier, (int) this.exprId, dXRuntimeContext.getData(), null, null, map, dXRuntimeContext.getEngineContext().getDXExprImpl(), dXRuntimeContext.getEngineContext().getDXExprImpl(), dXRuntimeContext.getEngineContext().getDXExprImpl());
                    if (engineResultRun.success) {
                        return DXExprVar.toJava(engineResultRun.result);
                    }
                    DXLog.errorScriptExpr(identifier + " 模板中执行表达式失败: " + engineResultRun.errorMsg);
                    return null;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (dXRuntimeContext.getEngineContext() != null) {
            }
            if (dXExprEngine != null) {
            }
        }
        DXExceptionUtil.printStack(th);
        DXAppMonitor.trackerError(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SCRIPT, DXMonitorConstant.DX_MONITOR_SCRIPT_ERROR, DXError.DXSCRIPT_SCRIPT_NODE_ERROR, DXExceptionUtil.getStackTrace(th));
        return null;
    }
}
