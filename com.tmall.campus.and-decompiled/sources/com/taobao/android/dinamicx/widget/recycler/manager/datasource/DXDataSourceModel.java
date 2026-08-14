package com.taobao.android.dinamicx.widget.recycler.manager.datasource;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataSourceModel {
    private boolean canRepeatExpose;
    private boolean exposed;

    public void setCanRepeatExpose(boolean z) {
        this.canRepeatExpose = z;
    }

    public void setExposed(boolean z) {
        this.exposed = z;
    }

    public boolean isExposed() {
        return this.exposed;
    }

    public boolean isCanRepeatExpose() {
        return this.canRepeatExpose;
    }
}
