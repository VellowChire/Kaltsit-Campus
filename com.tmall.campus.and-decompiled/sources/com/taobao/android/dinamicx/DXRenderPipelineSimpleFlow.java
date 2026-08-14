package com.taobao.android.dinamicx;

import android.view.View;
import com.taobao.android.dinamicx.DXRenderPipelineFlow;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXFlattenNode;
import com.taobao.android.dxv4common.dispatcher.DXParserDispatcher;
import com.taobao.android.dxv4common.v4protocol.IDXNodeParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXRenderPipelineSimpleFlow extends DXRenderPipelineFlow {
    protected DXLayoutManager dxLayoutManager;
    DXParserDispatcher dxParserDispatcher;
    protected DXSimpleRenderManager dxRenderManager;
    protected DXWidgetNodeParser dxTemplateParser;

    public DXRenderPipelineSimpleFlow() {
        this.dxTemplateParser = new DXWidgetNodeParser();
        this.dxLayoutManager = new DXLayoutManager();
        this.dxRenderManager = new DXSimpleRenderManager();
        this.dxParserDispatcher = new DXParserDispatcher((IDXNodeParser) null, this.dxTemplateParser);
    }

    public DXRenderPipelineSimpleFlow(DXRenderPipelineFlow.RenderPipelineFlowListener renderPipelineFlowListener) {
        super(renderPipelineFlowListener);
        this.dxTemplateParser = new DXWidgetNodeParser();
        this.dxLayoutManager = new DXLayoutManager();
        this.dxRenderManager = new DXSimpleRenderManager();
        this.dxParserDispatcher = new DXParserDispatcher((IDXNodeParser) null, this.dxTemplateParser);
    }

    @Override // com.taobao.android.dinamicx.DXRenderPipelineFlow
    public DXWidgetNode onParse() {
        DXWidgetNode dXWidgetNode = this.widgetNode;
        if (dXWidgetNode == null || this.runtimeContext == null) {
            return dXWidgetNode;
        }
        if (this.pipelineMode == 1) {
            this.dxTemplateParser.parseInMeasure(dXWidgetNode);
        } else {
            this.dxParserDispatcher.parseWTSimplePipeline(dXWidgetNode, dXWidgetNode.getDXRuntimeContext(), null);
        }
        return this.widgetNode;
    }

    @Override // com.taobao.android.dinamicx.DXRenderPipelineFlow
    public DXWidgetNode onMeasure() {
        DXRuntimeContext dXRuntimeContext;
        DXWidgetNode dXWidgetNode = this.widgetNode;
        if (dXWidgetNode == null || (dXRuntimeContext = this.runtimeContext) == null) {
            return dXWidgetNode;
        }
        this.dxLayoutManager.performMeasure(dXWidgetNode, this.widthSpec, this.heightSpec, dXRuntimeContext);
        return this.widgetNode;
    }

    @Override // com.taobao.android.dinamicx.DXRenderPipelineFlow
    public DXWidgetNode onLayout() {
        DXRuntimeContext dXRuntimeContext;
        DXWidgetNode dXWidgetNode = this.widgetNode;
        if (dXWidgetNode == null || (dXRuntimeContext = this.runtimeContext) == null) {
            return dXWidgetNode;
        }
        this.dxLayoutManager.performLayout(dXWidgetNode, dXRuntimeContext);
        return this.widgetNode;
    }

    @Override // com.taobao.android.dinamicx.DXRenderPipelineFlow
    public IDXFlattenNode onFlatten() {
        DXRuntimeContext dXRuntimeContext;
        DXWidgetNode dXWidgetNode = this.widgetNode;
        if (dXWidgetNode == null || (dXRuntimeContext = this.runtimeContext) == null) {
            return dXWidgetNode;
        }
        return this.dxLayoutManager.performFlatten(this.widgetNode, this.runtimeContext, (dXRuntimeContext.getEngineContext() == null || this.runtimeContext.getEngineContext().getConfig() == null) ? false : this.runtimeContext.getEngineContext().getConfig().isDisabledFlatten());
    }

    @Override // com.taobao.android.dinamicx.DXRenderPipelineFlow
    public IDXFlattenNode onDiff() {
        if (this.widgetNode == null || this.flattenWidgetNode == null || getRootView() == null) {
            return null;
        }
        return this.flattenWidgetNode;
    }

    @Override // com.taobao.android.dinamicx.DXRenderPipelineFlow
    public View onRender(DXRenderOptions dXRenderOptions) {
        IDXFlattenNode iDXFlattenNode;
        DXWidgetNode dXWidgetNode = this.widgetNode;
        if (dXWidgetNode == null || (iDXFlattenNode = this.flattenWidgetNode) == null || this.runtimeContext == null) {
            return null;
        }
        return this.dxRenderManager.renderWidget(dXWidgetNode, (DXWidgetNode) iDXFlattenNode, getRootView(), this.runtimeContext, 1, dXRenderOptions);
    }
}
