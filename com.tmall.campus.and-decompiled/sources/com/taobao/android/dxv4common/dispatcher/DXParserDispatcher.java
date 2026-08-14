package com.taobao.android.dxv4common.dispatcher;

import androidx.annotation.RestrictTo;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXTemplateParser;
import com.taobao.android.dinamicx.DXWidgetNodeParser;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dxv4common.v4protocol.IDXNodeParser;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DXParserDispatcher {
    public static final int TYPE_FROM_MAIN = 1;
    public static final int TYPE_FROM_SIMPLE = 2;
    IDXNodeParser idxV4NodeParser;
    DXWidgetNodeParser nodeParser;
    DXTemplateParser templateParser;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public DXParserDispatcher(IDXNodeParser iDXNodeParser, DXTemplateParser dXTemplateParser) {
        this.templateParser = dXTemplateParser;
        this.idxV4NodeParser = iDXNodeParser;
        if (dXTemplateParser == null) {
            this.templateParser = new DXTemplateParser();
        }
        this.nodeParser = new DXWidgetNodeParser();
        if (this.idxV4NodeParser != null || DXGlobalCenter.getIdxv4Protocol() == null || DXGlobalCenter.getIdxv4Protocol().getIdxNodeParser() == null) {
            return;
        }
        this.idxV4NodeParser = DXGlobalCenter.getIdxv4Protocol().getIdxNodeParser().create();
    }

    public DXParserDispatcher(IDXNodeParser iDXNodeParser, DXWidgetNodeParser dXWidgetNodeParser) {
        this.idxV4NodeParser = iDXNodeParser;
        this.nodeParser = dXWidgetNodeParser;
        if (dXWidgetNodeParser == null) {
            this.nodeParser = new DXWidgetNodeParser();
        }
        this.templateParser = new DXTemplateParser();
        if (this.idxV4NodeParser != null || DXGlobalCenter.getIdxv4Protocol() == null || DXGlobalCenter.getIdxv4Protocol().getIdxNodeParser() == null) {
            return;
        }
        this.idxV4NodeParser = DXGlobalCenter.getIdxv4Protocol().getIdxNodeParser().create();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setNodeParser(DXWidgetNodeParser dXWidgetNodeParser) {
        this.nodeParser = dXWidgetNodeParser;
    }

    public DXWidgetNode parseWT(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        if (dXWidgetNode.isV4Node()) {
            return this.idxV4NodeParser.parseWT(dXWidgetNode, 1, dXRenderOptions);
        }
        return this.templateParser.parseWT(dXWidgetNode, dXRuntimeContext, dXRenderOptions);
    }

    public DXWidgetNode parseWTWithButter(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        return this.templateParser.parseWTWithButter(dXWidgetNode, dXRuntimeContext, dXRenderOptions);
    }

    public DXWidgetNode parseWTSimplePipeline(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        if (dXWidgetNode.isV4Node()) {
            return this.idxV4NodeParser.parseWT(dXWidgetNode, 2, dXRenderOptions);
        }
        return this.nodeParser.parseWT(dXWidgetNode, dXRenderOptions);
    }
}
