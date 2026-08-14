package com.taobao.android.dinamicx.pipeline.opt;

import android.view.View;
import android.view.ViewGroup;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceContant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.pipeline.DXPipelineDiffAbs;
import com.taobao.android.dinamicx.widget.DXFlattenNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXFlattenNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXOptPipelineRender {
    DXPipelineDiffAbs absDiff;

    public DXOptPipelineRender(DXPipelineDiffAbs dXPipelineDiffAbs) {
        this.absDiff = dXPipelineDiffAbs;
    }

    public View performRenderWidget(DXWidgetNode dXWidgetNode, IDXFlattenNode iDXFlattenNode, View view, DXRuntimeContext dXRuntimeContext, int i, DXRenderOptions dXRenderOptions) {
        String str = null;
        if (dXWidgetNode == null || iDXFlattenNode == null || view == null) {
            return null;
        }
        try {
            DXFlattenNode dXFlattenNode = (DXFlattenNode) iDXFlattenNode;
            DXFlattenNode flattenNodeFromView = DXUtils.getFlattenNodeFromView(view);
            long jNanoTime = System.nanoTime();
            if (i == 0) {
                str = DXTraceContant.DX_PIPELINE_RENDER_WT_DIFF;
            } else if (i == 1) {
                str = DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT_DIFF;
            }
            DXTraceUtil.beginSection(str);
            try {
                this.absDiff.diff(dXFlattenNode, flattenNodeFromView, dXRuntimeContext);
                trackerPerform(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SERVICE_ID_DETAIL_RENDER_DIFF, System.nanoTime() - jNanoTime, null);
                DXTraceUtil.endSection();
                dXFlattenNode.setView(view);
                long jNanoTime2 = System.nanoTime();
                renderFlatten(dXRuntimeContext, dXFlattenNode, dXWidgetNode, null, 0, i, dXRenderOptions);
                if (dXFlattenNode.getAccessibility() == 3) {
                    view.setImportantForAccessibility(1);
                } else {
                    view.setImportantForAccessibility(2);
                }
                DXUtils.setFlattenNodeOnView(dXFlattenNode, view);
                if (flattenNodeFromView != null && flattenNodeFromView.getParent() != null) {
                    flattenNodeFromView.getParent().replaceChild(dXFlattenNode, flattenNodeFromView);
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

    private void renderFlatten(DXRuntimeContext dXRuntimeContext, DXFlattenNode dXFlattenNode, DXWidgetNode dXWidgetNode, View view, int i, int i2, DXRenderOptions dXRenderOptions) {
        String str;
        try {
            System.nanoTime();
            String str2 = "";
            if (DXTraceUtil.isTraceEnableSwitch() && dXFlattenNode != null) {
                if (i2 == 0) {
                    str = DXTraceContant.DX_PIPELINE_RENDER_FLATTEN;
                } else {
                    str = i2 == 1 ? DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_FLATTEN : "";
                }
                DXTraceUtil.beginSection(str, "-", dXFlattenNode.getWidget().getClass().getSimpleName());
            }
            View view2 = dXFlattenNode.getView();
            if (view2 != null) {
                if (view == null) {
                    DXUtils.setExpandWidgetNodeOnView(view2, dXWidgetNode);
                }
                DXUtils.setFlattenNodeOnView(dXFlattenNode, view2);
                renderDetail(dXRuntimeContext, dXFlattenNode, dXWidgetNode, view2, i2, dXRenderOptions);
            } else {
                if (i2 == 0) {
                    str2 = DXTraceContant.DX_PIPELINE_CREATE_VIEW;
                } else if (i2 == 1) {
                    str2 = DXTraceContant.DX_SIMPLE_PIPELINE_CREATE_VIEW;
                }
                if (DXTraceUtil.isTraceEnableSwitch()) {
                    DXTraceUtil.beginSection(str2, "-", dXFlattenNode.getWidget().getClass().getSimpleName());
                }
                View viewCreateView = dXFlattenNode.createView(dXRuntimeContext.getContext());
                if (DXTraceUtil.isTraceEnableSwitch()) {
                    DXTraceUtil.endSection();
                }
                if (viewCreateView != null || !DXConfigCenter.isEnableWidgetViewCreateNull(dXFlattenNode.getWidget())) {
                    if (view == null) {
                        DXUtils.setExpandWidgetNodeOnView(viewCreateView, dXWidgetNode);
                    }
                    renderDetail(dXRuntimeContext, dXFlattenNode, dXWidgetNode, viewCreateView, i2, dXRenderOptions);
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
            if (!DXTraceUtil.isTraceEnableSwitch()) {
                return;
            }
        } catch (Throwable th) {
            if (dXRuntimeContext != null) {
                try {
                    if (dXRuntimeContext.getDxError() != null && dXRuntimeContext.getDxError().dxErrorInfoList != null) {
                        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_FLATTEN_CRASH, DXError.DXERROR_RENDER_FLATTEN);
                        dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                        dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
                    }
                } catch (Throwable th2) {
                    if (DXTraceUtil.isTraceEnableSwitch() && dXFlattenNode != null) {
                        DXTraceUtil.endSection();
                    }
                    throw th2;
                }
            }
            DXExceptionUtil.printStack(th);
            if (!DXTraceUtil.isTraceEnableSwitch() || dXFlattenNode == null) {
                return;
            }
        }
        DXTraceUtil.endSection();
    }

    private void renderDetail(DXRuntimeContext dXRuntimeContext, DXFlattenNode dXFlattenNode, DXWidgetNode dXWidgetNode, View view, int i, DXRenderOptions dXRenderOptions) {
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
            if (dXFlattenNode.getStatInPrivateFlags(256)) {
                dXFlattenNode.setRealViewLayoutParam(view);
                dXFlattenNode.bindEvent(dXRuntimeContext.getContext());
                if (dXRenderOptions != null) {
                    dXFlattenNode.bindRenderOption(dXRenderOptions);
                }
                dXFlattenNode.setNeedRender(dXRuntimeContext.getContext());
                dXFlattenNode.unsetStatFlag(256);
            }
        } else {
            dXFlattenNode.setRealViewLayoutParam(view);
            dXFlattenNode.bindEvent(dXRuntimeContext.getContext());
            if (dXRenderOptions != null) {
                dXFlattenNode.bindRenderOption(dXRenderOptions);
            }
            dXFlattenNode.setNeedRender(dXRuntimeContext.getContext());
        }
        DXTraceUtil.endSection();
        List<DXFlattenNode> children = dXFlattenNode.getChildren();
        if (children != null) {
            for (int i2 = 0; i2 < dXFlattenNode.getChildrenCount(); i2++) {
                renderFlatten(dXRuntimeContext, children.get(i2), dXWidgetNode, view, i2, i, dXRenderOptions);
            }
        }
    }

    private void trackerPerform(DXRuntimeContext dXRuntimeContext, String str, long j, Map<String, String> map) {
        try {
            DXAppMonitor.trackerPerform(3, dXRuntimeContext.getBizType(), DXMonitorConstant.DX_MONITOR_SERVICE_ID_RENDER_DETAIL, str, dXRuntimeContext.getDxTemplateItem(), map, j, true);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }
}
