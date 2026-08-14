package com.taobao.android.dinamic_v35;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXWrapperNanoContext extends NanoContext {
    protected DXWidgetNode widgetNode = null;

    public void setWidgetNode(@NonNull DXWidgetNode dXWidgetNode) {
        this.widgetNode = dXWidgetNode;
    }

    public DXWidgetNode getWidgetNode() {
        return this.widgetNode;
    }
}
