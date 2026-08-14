package com.taobao.android.dinamicx.widget;

/* JADX INFO: loaded from: classes6.dex */
public class DXNodeMargin {
    int marginBottom;
    int marginLeft;
    int marginRight;
    int marginTop;

    public DXNodeMargin deepClone(boolean z) {
        if (!z) {
            return this;
        }
        DXNodeMargin dXNodeMargin = new DXNodeMargin();
        dXNodeMargin.marginLeft = this.marginLeft;
        dXNodeMargin.marginTop = this.marginTop;
        dXNodeMargin.marginRight = this.marginRight;
        dXNodeMargin.marginBottom = this.marginBottom;
        return dXNodeMargin;
    }
}
