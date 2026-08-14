package com.taobao.android.dinamicx.view;

import android.content.Context;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public class DXMeasuredTextView extends TextView {
    private final long mInitThreadId;

    public DXMeasuredTextView(Context context) {
        super(context);
        this.mInitThreadId = Thread.currentThread().getId();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public long getInitThreadId() {
        return this.mInitThreadId;
    }
}
