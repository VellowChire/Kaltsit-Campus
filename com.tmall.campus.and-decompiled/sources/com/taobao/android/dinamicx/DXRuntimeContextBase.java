package com.taobao.android.dinamicx;

import android.content.Context;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.android.dinamicx.expression.parser.IDXDataParser;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.notification.DXNotificationCenter;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.event.DXControlEventCenter;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXRuntimeContextBase {
    String bizType;
    WeakReference<Context> contextWeakReference;
    WeakReference<DXButterV35RenderPipeline> dxButterV35RenderPipelineWeakReference;
    WeakReference<DXControlEventCenter> dxControlEventCenterWeakReference;
    WeakReference<DXNotificationCenter> dxNotificationCenterWeakReference;
    Map<String, String> dxPerformTrackerData;
    WeakReference<DXRenderPipeline> dxRenderPipelineWeakReference;

    @Deprecated
    protected Object dxUserContext;
    protected DXEngineContext engineContext;
    WeakReference<DXLongSparseArray<IDXEventHandler>> eventHandlerMapWeakReference;
    FalcoContainerSpan openTracerSpan;
    DXLongSparseArray<IDXDataParser> parserMap;
    int renderType;
    int rootHeightSpec;
    WeakReference<DXRootView> rootViewWeakReference;
    int rootWidthSpec;
    protected DXUserContext userContext;
    DXLongSparseArray<IDXBuilderWidgetNode> widgetNodeMap;

    public DXRuntimeContextBase(DXEngineContext dXEngineContext) {
        this.engineContext = dXEngineContext;
        DXEngineConfig config = dXEngineContext.getConfig();
        if (config != null) {
            this.bizType = config.getBizType();
        }
    }

    public DXRuntimeContextBase cloneContextBase() {
        DXRuntimeContextBase dXRuntimeContextBase = new DXRuntimeContextBase(this.engineContext);
        dXRuntimeContextBase.rootHeightSpec = this.rootHeightSpec;
        dXRuntimeContextBase.rootWidthSpec = this.rootWidthSpec;
        dXRuntimeContextBase.renderType = this.renderType;
        dXRuntimeContextBase.bizType = this.bizType;
        dXRuntimeContextBase.widgetNodeMap = this.widgetNodeMap;
        dXRuntimeContextBase.parserMap = this.parserMap;
        dXRuntimeContextBase.eventHandlerMapWeakReference = this.eventHandlerMapWeakReference;
        dXRuntimeContextBase.contextWeakReference = this.contextWeakReference;
        dXRuntimeContextBase.dxControlEventCenterWeakReference = this.dxControlEventCenterWeakReference;
        dXRuntimeContextBase.dxButterV35RenderPipelineWeakReference = this.dxButterV35RenderPipelineWeakReference;
        dXRuntimeContextBase.dxRenderPipelineWeakReference = this.dxRenderPipelineWeakReference;
        dXRuntimeContextBase.dxNotificationCenterWeakReference = this.dxNotificationCenterWeakReference;
        dXRuntimeContextBase.dxUserContext = this.dxUserContext;
        dXRuntimeContextBase.userContext = this.userContext;
        dXRuntimeContextBase.openTracerSpan = this.openTracerSpan;
        dXRuntimeContextBase.dxPerformTrackerData = this.dxPerformTrackerData;
        dXRuntimeContextBase.rootViewWeakReference = this.rootViewWeakReference;
        return dXRuntimeContextBase;
    }
}
