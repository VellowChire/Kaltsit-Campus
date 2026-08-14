package com.taobao.android.dinamicx;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.FtsOptions;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXPerformBaselineUtil;
import com.taobao.android.dinamicx.monitor.DXTraceContant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.util.DXCrashUtil;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.view.DXRootNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DXSimpleRenderPipeline extends DXRenderPipelineBase {
    public static final String RENDER_TEMPLATE = "renderTemplateTime";
    private final boolean isDefaultCreateRootView;

    public DXSimpleRenderPipeline(@NonNull DXEngineContext dXEngineContext, int i, String str) {
        this(dXEngineContext, i, str, false);
    }

    public DXSimpleRenderPipeline(@NonNull DXEngineContext dXEngineContext, int i, String str, boolean z) {
        super(dXEngineContext, i, str);
        if (DXABGlobalManager.isOpenFlattenOpt()) {
            setPipelineFlow(new DXOptRenderPipelineSimpleFlow());
        } else {
            setPipelineFlow(new DXRenderPipelineSimpleFlow());
        }
        this.isDefaultCreateRootView = z;
    }

    public ItemSize sizeWithWidgetNode(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, int i, int i2, int i3) {
        if (dXWidgetNode == null) {
            return new ItemSize(0, 0);
        }
        if (i == 0) {
            i = DXScreenTool.getDefaultWidthSpec();
        }
        if (i2 == 0) {
            i2 = DXScreenTool.getDefaultHeightSpec();
        }
        int pipelineStageInWidget = getPipelineStageInWidget(dXWidgetNode, 2);
        DXRenderPipelineFlow dXRenderPipelineFlow = this.pipelineFlow;
        dXRenderPipelineFlow.widgetNode = dXWidgetNode;
        dXRenderPipelineFlow.widthSpec = i;
        dXRenderPipelineFlow.heightSpec = i2;
        dXRenderPipelineFlow.runtimeContext = dXRuntimeContext;
        dXRenderPipelineFlow.pipelineMode = 1;
        long jNanoTime = System.nanoTime();
        SimplePipelineMonitorMap simplePipelineMonitorMap = new SimplePipelineMonitorMap();
        this.pipelineFlow.run(pipelineStageInWidget, 3, null, simplePipelineMonitorMap);
        simplePipelineMonitorMap.consumeTimeMapPut("renderTemplateTime", Long.valueOf(System.nanoTime() - jNanoTime));
        trackerPerform(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_SIZE, System.nanoTime() - jNanoTime, simplePipelineMonitorMap, dXWidgetNode);
        return new ItemSize(dXWidgetNode.getMeasuredWidth(), dXWidgetNode.getMeasuredHeight());
    }

    public View renderWidgetNode(DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2, View view, DXRuntimeContext dXRuntimeContext, int i, int i2, int i3, int i4, int i5) {
        if (dXRuntimeContext != null && dXRuntimeContext.getDxTemplateItem() != null) {
            DXCrashUtil.resetInfo(dXRuntimeContext.getDxTemplateItem().getName(), dXRuntimeContext.getDxTemplateItem().getVersion(), dXRuntimeContext.getBizType(), Thread.currentThread().getName(), FtsOptions.TOKENIZER_SIMPLE);
        }
        return renderWidgetNode(dXWidgetNode, dXWidgetNode2, view, dXRuntimeContext, new DXRenderOptions.Builder().withFromStage(i).withToStage(i2).withWidthSpec(i3).withHeightSpec(i4).build(), i5);
    }

    public View renderWidgetNode(@Nullable DXWidgetNode dXWidgetNode, @Nullable DXWidgetNode dXWidgetNode2, @Nullable View view, @NonNull DXRuntimeContext dXRuntimeContext, @NonNull DXRenderOptions dXRenderOptions, int i) {
        DXTraceUtil.beginSection(DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT, " : ", dXWidgetNode.getDXRuntimeContext().getTemplateId());
        long jNanoTime = System.nanoTime();
        View viewCreateDefaultRootView = view == null ? createDefaultRootView(dXRuntimeContext.getContext()) : view;
        int pipelineStageInWidget = getPipelineStageInWidget(dXWidgetNode, dXRenderOptions.getFromStage(), dXRenderOptions.getRenderType() == 1);
        this.pipelineFlow.widthSpec = dXRenderOptions.getWidthSpec();
        this.pipelineFlow.heightSpec = dXRenderOptions.getHeightSpec();
        this.pipelineFlow.setRootView(viewCreateDefaultRootView);
        DXRenderPipelineFlow dXRenderPipelineFlow = this.pipelineFlow;
        dXRenderPipelineFlow.runtimeContext = dXRuntimeContext;
        dXRenderPipelineFlow.widgetNode = dXWidgetNode;
        dXRenderPipelineFlow.flattenWidgetNode = dXWidgetNode2;
        dXRenderPipelineFlow.pipelineMode = 0;
        if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
            Log.e("RecyclerPrefetch", "node hash " + dXWidgetNode.hashCode() + " pos " + i + " 开始渲染 from " + pipelineStageInWidget + "  to  " + dXRenderOptions.getToStage() + "  thread " + Thread.currentThread().getName());
        }
        SimplePipelineMonitorMap simplePipelineMonitorMap = new SimplePipelineMonitorMap();
        this.pipelineFlow.run(pipelineStageInWidget, dXRenderOptions.getToStage(), dXRenderOptions, simplePipelineMonitorMap);
        simplePipelineMonitorMap.consumeTimeMapPut("renderTemplateTime", Long.valueOf(System.nanoTime() - jNanoTime));
        trackerPerform(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, System.nanoTime() - jNanoTime, simplePipelineMonitorMap, dXWidgetNode);
        DXPerformBaselineUtil.trace(DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT, System.nanoTime() - jNanoTime, dXRuntimeContext.getDxTemplateItem());
        DXTraceUtil.endSection();
        trackerViewChildrenEmptyError(viewCreateDefaultRootView, dXRuntimeContext);
        return viewCreateDefaultRootView;
    }

    public void trackerPerform(DXRuntimeContext dXRuntimeContext, String str, long j, SimplePipelineMonitorMap simplePipelineMonitorMap, DXWidgetNode dXWidgetNode) {
        try {
            if (dXWidgetNode instanceof DXTemplateWidgetNode) {
                DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNode;
                DXTemplateItem dXTemplateItem = new DXTemplateItem();
                dXTemplateItem.name = dXTemplateWidgetNode.getName();
                dXTemplateItem.version = Long.parseLong(dXTemplateWidgetNode.getVersion());
                dXTemplateItem.templateUrl = dXTemplateWidgetNode.getUrl();
                DXAppMonitor.trackerPerformForSimplePipeline(0, dXRuntimeContext.getBizType(), DXMonitorConstant.DX_MONITOR_SIMPLE_PIPELINE, str, dXTemplateItem, simplePipelineMonitorMap, j, true);
            } else {
                DXAppMonitor.trackerPerformForSimplePipeline(0, dXRuntimeContext.getBizType(), DXMonitorConstant.DX_MONITOR_SIMPLE_PIPELINE, str, dXRuntimeContext.getDxTemplateItem(), simplePipelineMonitorMap, j, true);
            }
        } catch (Exception e) {
            if (DinamicXEngine.isDebug()) {
                e.printStackTrace();
            }
        }
    }

    public View createDefaultRootView(@NonNull Context context) {
        return this.isDefaultCreateRootView ? new DXRootNativeFrameLayout(context) : new DXNativeFrameLayout(context);
    }

    public int getPipelineStageInWidget(DXWidgetNode dXWidgetNode, int i, boolean z) {
        if (!DXConfigCenter.isOpenFixTmallTempScroll()) {
            return super.getPipelineStageInWidget(dXWidgetNode, i);
        }
        if ((dXWidgetNode instanceof DXTemplateWidgetNode) && ((dXWidgetNode.getParentWidget() instanceof DXAbsContainerBaseLayout) || z)) {
            if (dXWidgetNode.getChildrenCount() <= 0 || super.getPipelineStageInWidget(dXWidgetNode, i) == 2) {
                return 2;
            }
            return super.getPipelineStageInWidget(dXWidgetNode.getChildAt(0), i);
        }
        return super.getPipelineStageInWidget(dXWidgetNode, i);
    }

    private void trackerViewChildrenEmptyError(@NonNull View view, DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null || !DXConfigCenter.isEnableRenderViewChildEmptyMonitor(dXRuntimeContext.getBizType())) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            measuredWidth = layoutParams.width;
            measuredHeight = layoutParams.height;
        }
        if (measuredWidth <= 0 || measuredHeight <= 0 || !(view instanceof ViewGroup) || ((ViewGroup) view).getChildCount() != 0) {
            return;
        }
        DXError dXError = new DXError(dXRuntimeContext.getBizType());
        dXError.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
        dXError.dxErrorInfoList = new ArrayList();
        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_RENDER_WIDGET, DXError.DX_SIMPLE_RENDER_VIEW_CHILD_EMPTY);
        dXErrorInfo.reason = "view 宽高不为 0，但 childrenCount == 0";
        dXError.dxErrorInfoList.add(dXErrorInfo);
        if (dXRuntimeContext.getDxError() != null && dXRuntimeContext.getDxError().dxErrorInfoList != null) {
            dXError.dxErrorInfoList.addAll(dXRuntimeContext.getDxError().dxErrorInfoList);
        }
        DXAppMonitor.trackerError(dXError);
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXSimpleRenderMonitor", dXErrorInfo.reason);
        }
    }
}
