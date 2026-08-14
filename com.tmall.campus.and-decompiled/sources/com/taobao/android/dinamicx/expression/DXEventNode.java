package com.taobao.android.dinamicx.expression;

import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.IDXEventHandler;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventNode extends DXExprNode {
    DXRuntimeContext expandedWTRuntimeContext;

    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public byte getType() {
        return (byte) 6;
    }

    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public Object evaluate(@Nullable DXEvent dXEvent, DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext != null) {
            try {
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
                DXError dXError = new DXError(dXRuntimeContext.getBizType());
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_AST_NODE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_AST_NODE_EVENT_HANDLER, DXError.DX_ERROR_CODE_AST_EVENT_EXECUTE_EXCEPTION);
                dXError.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                if (dXEvent != null) {
                    dXErrorInfo.reason = "eventId: " + dXEvent.getEventId() + " isPrepareBind: " + dXEvent.isPrepareBind() + "  stack： " + DXExceptionUtil.getStackTrace(e);
                }
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
            }
            if (dXRuntimeContext.getWidgetNode() != null) {
                IDXEventHandler eventHandlerWithId = dXRuntimeContext.getEventHandlerWithId(this.exprId);
                if (eventHandlerWithId == null) {
                    if (dXEvent != null && !dXEvent.isPrepareBind()) {
                        DXError dXError2 = new DXError(dXRuntimeContext.getBizType());
                        if (dXRuntimeContext.getDxTemplateItem() != null) {
                            dXError2.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                        }
                        DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_AST_NODE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_AST_NODE_EVENT_HANDLER, DXError.DX_ERROR_CODE_AST_EVENT_HANDLER_NOT_FOUND);
                        dXErrorInfo2.reason = "找不到用户注册的eventHandle  hashcode 为: " + this.exprId;
                        dXError2.dxErrorInfoList.add(dXErrorInfo2);
                        DXAppMonitor.trackerError(dXError2);
                    }
                    return null;
                }
                List<DXExprNode> list = this.children;
                int size = list != null ? list.size() : 0;
                Object[] objArr = new Object[size];
                for (int i = 0; i < size; i++) {
                    objArr[i] = this.children.get(i).evaluate(dXEvent, dXRuntimeContext);
                }
                if (dXEvent != null && dXEvent.isPrepareBind()) {
                    eventHandlerWithId.prepareBindEventWithArgs(objArr, dXRuntimeContext.getWidgetNode().getDXRuntimeContext());
                } else {
                    eventHandlerWithId.handleEvent(dXEvent, objArr, dXRuntimeContext.getWidgetNode().getDXRuntimeContext());
                }
                if (dXRuntimeContext.isOpenNewFastReturnLogic()) {
                    return new Object();
                }
            }
        }
        return null;
    }

    private DXRuntimeContext getExpandedRuntimeContext(DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode expandWidgetNode;
        DXWidgetNode dXWidgetNodeQueryWidgetNodeByAutoId;
        DXRootView rootView = dXRuntimeContext.getRootView();
        if (rootView == null || (expandWidgetNode = rootView.getExpandWidgetNode()) == null || (dXWidgetNodeQueryWidgetNodeByAutoId = expandWidgetNode.queryWidgetNodeByAutoId(dXRuntimeContext.getWidgetNode().getAutoId())) == null) {
            return null;
        }
        return dXWidgetNodeQueryWidgetNodeByAutoId.getDXRuntimeContext();
    }
}
