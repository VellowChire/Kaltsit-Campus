package com.taobao.android.dinamicx.widget;

/* JADX INFO: loaded from: classes6.dex */
public class DXUnKnownNode extends DXFrameLayoutWidgetNode {
    public static final long DXVIEW_DOWNGRADEUNKNOWNLAYOUT = 4719561797427227199L;
    private boolean downgradeUnknownLayout = false;

    public DXUnKnownNode() {
        setVisibility(2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        this.downgradeUnknownLayout = ((DXUnKnownNode) dXWidgetNode).downgradeUnknownLayout;
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (DXVIEW_DOWNGRADEUNKNOWNLAYOUT == j) {
            this.downgradeUnknownLayout = i == 1;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public boolean isDowngradeUnknownLayout() {
        return this.downgradeUnknownLayout;
    }
}
