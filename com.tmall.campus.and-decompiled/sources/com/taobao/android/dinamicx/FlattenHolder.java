package com.taobao.android.dinamicx;

/* JADX INFO: loaded from: classes6.dex */
public class FlattenHolder {
    private int indexCursor;

    public int getCurrentIndexCursor() {
        return this.indexCursor;
    }

    public void incrementCursorIndex() {
        this.indexCursor++;
    }

    public void resetCursorIndex() {
        this.indexCursor = 0;
    }
}
