package com.taobao.android.dinamicx.widget;

/* JADX INFO: loaded from: classes6.dex */
public class DXFlattenRootWidget extends DXFrameLayoutWidgetNode implements IDXFlattenNode {
    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode queryWidgetNodeByUserId(String str) {
        if (getFlattenNode() == null) {
            return null;
        }
        return getFlattenNode().queryNodeByUserId(str);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    @Deprecated
    public DXWidgetNode queryWTByUserId(String str) {
        if (getFlattenNode() == null) {
            return null;
        }
        return getFlattenNode().queryWTByUserId(str);
    }
}
