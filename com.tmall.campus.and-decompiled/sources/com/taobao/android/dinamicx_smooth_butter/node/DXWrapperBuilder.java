package com.taobao.android.dinamicx_smooth_butter.node;

import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.IDXWidgetNodeStrategy;

/* JADX INFO: loaded from: classes6.dex */
public class DXWrapperBuilder implements IDXBuilderWidgetNode {
    private IDXWidgetNodeStrategy butterStrategy;
    private IDXBuilderWidgetNode realBuilder;

    public DXWrapperBuilder(IDXBuilderWidgetNode iDXBuilderWidgetNode, IDXWidgetNodeStrategy iDXWidgetNodeStrategy) {
        this.realBuilder = iDXBuilderWidgetNode;
        this.butterStrategy = iDXWidgetNodeStrategy;
    }

    @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        DXWidgetNode dXWidgetNodeBuild = this.realBuilder.build(obj);
        dXWidgetNodeBuild.setEnableButter(true);
        dXWidgetNodeBuild.setStrategy(this.butterStrategy);
        return dXWidgetNodeBuild;
    }
}
