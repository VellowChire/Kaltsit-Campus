package com.taobao.android.dinamicx.widget;

/* JADX INFO: loaded from: classes6.dex */
public class DXNodePadding {
    int paddingBottom;
    int paddingLeft;
    int paddingRight;
    int paddingTop;

    public DXNodePadding deepClone(boolean z) {
        if (!z) {
            return this;
        }
        DXNodePadding dXNodePadding = new DXNodePadding();
        dXNodePadding.paddingLeft = this.paddingLeft;
        dXNodePadding.paddingRight = this.paddingRight;
        dXNodePadding.paddingBottom = this.paddingBottom;
        dXNodePadding.paddingTop = this.paddingTop;
        return dXNodePadding;
    }
}
