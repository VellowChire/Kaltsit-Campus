package com.taobao.android.dinamicx;

import android.view.View;
import android.view.ViewGroup;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceContant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.render.diff.DXAbsDiff;
import com.taobao.android.dinamicx.render.diff.DXPipelineDiff;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXRenderManager {
    public static final int PIPELINE = 0;
    public static final int SIMPLE_PIPELINE = 1;
    protected DXAbsDiff absDiff = new DXPipelineDiff();

    public View renderWidget(DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2, View view, DXRuntimeContext dXRuntimeContext, int i, DXRenderOptions dXRenderOptions) {
        String str = null;
        if (dXWidgetNode == null || dXWidgetNode2 == null || view == null) {
            return null;
        }
        try {
            DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
            long jNanoTime = System.nanoTime();
            if (i == 0) {
                str = DXTraceContant.DX_PIPELINE_RENDER_WT_DIFF;
            } else if (i == 1) {
                str = DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT_DIFF;
            }
            DXTraceUtil.beginSection(str);
            try {
                this.absDiff.diff(dXWidgetNode2, nodeFromTagWidgetNodeOnView, dXRuntimeContext);
                trackerPerform(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SERVICE_ID_DETAIL_RENDER_DIFF, System.nanoTime() - jNanoTime, null);
                DXTraceUtil.endSection();
                dXWidgetNode2.setWRView(new WeakReference<>(view));
                long jNanoTime2 = System.nanoTime();
                renderFlatten(dXRuntimeContext, dXWidgetNode2, dXWidgetNode, null, 0, i, dXRenderOptions);
                if (dXWidgetNode2.getAccessibility() == 3) {
                    view.setImportantForAccessibility(1);
                } else {
                    view.setImportantForAccessibility(2);
                }
                DXUtils.setTagWidgetNodeOnView(view, dXWidgetNode2);
                if (nodeFromTagWidgetNodeOnView != null && nodeFromTagWidgetNodeOnView.getParentWidget() != null) {
                    nodeFromTagWidgetNodeOnView.getParentWidget().replaceChild(dXWidgetNode2, nodeFromTagWidgetNodeOnView);
                }
                trackerPerform(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SERVICE_ID_DETAIL_RENDER_RECURSION_RENDER_WT, System.nanoTime() - jNanoTime2, null);
            } catch (Exception e) {
                e = e;
                DXExceptionUtil.printStack(e);
                if (dXRuntimeContext != null && dXRuntimeContext.getDxError() != null && dXRuntimeContext.getDxError().dxErrorInfoList != null) {
                    DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_RENDER_DETAIL, 90001);
                    dXErrorInfo.reason = "DXLayoutManager#renderWidget " + DXExceptionUtil.getStackTrace(e);
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return view;
    }

    private void renderFlatten(DXRuntimeContext dXRuntimeContext, DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2, View view, int i, int i2, DXRenderOptions dXRenderOptions) {
        String str;
        String str2;
        try {
            System.nanoTime();
            str = "";
            if (DXTraceUtil.isTraceEnableSwitch() && dXWidgetNode != null) {
                if (i2 == 0) {
                    str2 = DXTraceContant.DX_PIPELINE_RENDER_FLATTEN;
                } else {
                    str2 = i2 == 1 ? DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_FLATTEN : "";
                }
                DXTraceUtil.beginSection(str2, "-", dXWidgetNode.getClass().getSimpleName());
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            View realView = getRealView(dXWidgetNode);
            if (realView != null) {
                if (view == null) {
                    DXUtils.setExpandWidgetNodeOnView(realView, dXWidgetNode2);
                }
                DXUtils.setTagWidgetNodeOnView(realView, dXWidgetNode);
                renderDetail(dXRuntimeContext, dXWidgetNode, dXWidgetNode2, realView, i2, dXRenderOptions);
            } else {
                if (i2 == 0) {
                    str = DXTraceContant.DX_PIPELINE_CREATE_VIEW;
                } else if (i2 == 1) {
                    str = DXTraceContant.DX_SIMPLE_PIPELINE_CREATE_VIEW;
                }
                if (DXTraceUtil.isTraceEnableSwitch()) {
                    DXTraceUtil.beginSection(str, "-", dXWidgetNode.getClass().getSimpleName());
                }
                View viewCreateView = dXWidgetNode.createView(dXRuntimeContext.getContext());
                if (DXTraceUtil.isTraceEnableSwitch()) {
                    DXTraceUtil.endSection();
                }
                if (viewCreateView != null || !DXConfigCenter.isEnableWidgetViewCreateNull(dXWidgetNode)) {
                    if (view == null) {
                        DXUtils.setExpandWidgetNodeOnView(viewCreateView, dXWidgetNode2);
                    }
                    renderDetail(dXRuntimeContext, dXWidgetNode, dXWidgetNode2, viewCreateView, i2, dXRenderOptions);
                    if (view != null && (view instanceof ViewGroup)) {
                        if (!DXConfigCenter.isFixRenderManagerIndexOut() || i <= ((ViewGroup) view).getChildCount()) {
                            ((ViewGroup) view).addView(viewCreateView, i);
                        } else {
                            ((ViewGroup) view).addView(viewCreateView);
                            DXAppMonitor.trackerError(dXRuntimeContext.getBizType(), dXRuntimeContext.getDxTemplateItem(), DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_ERROR, DXError.DX_ADD_VIEW_ERROR, "renderManager addView error");
                        }
                    }
                } else {
                    if (DXTraceUtil.isTraceEnableSwitch()) {
                        DXTraceUtil.endSection();
                        return;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (dXRuntimeContext != null) {
                try {
                    if (dXRuntimeContext.getDxError() != null && dXRuntimeContext.getDxError().dxErrorInfoList != null) {
                        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_FLATTEN_CRASH, DXError.DXERROR_RENDER_FLATTEN);
                        dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                        dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
                    }
                } finally {
                    if (DXTraceUtil.isTraceEnableSwitch() && dXWidgetNode != null) {
                        DXTraceUtil.endSection();
                    }
                }
            }
            DXExceptionUtil.printStack(th);
            if (!DXTraceUtil.isTraceEnableSwitch() || dXWidgetNode == null) {
            }
        }
    }

    private void renderDetail(DXRuntimeContext dXRuntimeContext, DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2, View view, int i, DXRenderOptions dXRenderOptions) {
        String str;
        System.nanoTime();
        if (i == 0) {
            str = DXTraceContant.DX_PIPELINE_RENDER_DETAIL;
        } else if (i != 1) {
            str = "";
        } else {
            str = DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_DETAIL;
        }
        DXTraceUtil.beginSection(str);
        if (dXRuntimeContext != null && dXRuntimeContext.isRefreshPart()) {
            if (dXWidgetNode.getStatInPrivateFlags(256)) {
                dXWidgetNode.setRealViewLayoutParam(view);
                dXWidgetNode.bindEvent(dXRuntimeContext.getContext());
                if (dXRenderOptions != null && dXWidgetNode.getReferenceNode() != null) {
                    dXWidgetNode.getReferenceNode().bindRenderOptions(dXRenderOptions);
                }
                dXWidgetNode.setNeedRender(dXRuntimeContext.getContext());
                dXWidgetNode.unsetStatFlag(256);
                if (dXWidgetNode.getReferenceNode() != null) {
                    dXWidgetNode.getReferenceNode().unsetStatFlag(256);
                }
            }
        } else {
            dXWidgetNode.setRealViewLayoutParam(view);
            dXWidgetNode.bindEvent(dXRuntimeContext.getContext());
            if (dXRenderOptions != null && dXWidgetNode.getReferenceNode() != null) {
                dXWidgetNode.getReferenceNode().bindRenderOptions(dXRenderOptions);
            }
            dXWidgetNode.setNeedRender(dXRuntimeContext.getContext());
        }
        DXTraceUtil.endSection();
        List<DXWidgetNode> children = dXWidgetNode.getChildren();
        if (children != null) {
            for (int i2 = 0; i2 < dXWidgetNode.getChildrenCount(); i2++) {
                renderFlatten(dXRuntimeContext, children.get(i2), dXWidgetNode2, view, i2, i, dXRenderOptions);
            }
        }
    }

    private View getRealView(DXWidgetNode dXWidgetNode) {
        WeakReference<View> wRView;
        if (dXWidgetNode == null || (wRView = dXWidgetNode.getWRView()) == null) {
            return null;
        }
        return wRView.get();
    }

    private void trackerPerform(DXRuntimeContext dXRuntimeContext, String str, long j, Map<String, String> map) {
        try {
            DXAppMonitor.trackerPerform(3, dXRuntimeContext.getBizType(), DXMonitorConstant.DX_MONITOR_SERVICE_ID_RENDER_DETAIL, str, dXRuntimeContext.getDxTemplateItem(), map, j, true);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }
}
