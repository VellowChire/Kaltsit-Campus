package com.taobao.android.dinamicx.expression.event;

/* JADX INFO: loaded from: classes6.dex */
public class DXViewEvent extends DXEvent {
    private int itemIndex;

    public int getItemIndex() {
        return this.itemIndex;
    }

    public void setItemIndex(int i) {
        this.itemIndex = i;
    }

    public DXViewEvent(long j) {
        super(j);
    }
}
