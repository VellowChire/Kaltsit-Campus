package com.taobao.android.dinamicx.expression.event;

/* JADX INFO: loaded from: classes6.dex */
public class DXRichTextPressEvent extends DXEvent {
    private String data;

    public DXRichTextPressEvent(long j) {
        super(j);
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }
}
