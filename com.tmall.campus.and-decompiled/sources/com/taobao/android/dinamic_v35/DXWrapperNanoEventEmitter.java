package com.taobao.android.dinamic_v35;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXWrapperNanoEventEmitter extends NanoEventEmitter {
    protected DXWrapperNanoContext nanoContext;

    public DXWrapperNanoEventEmitter(@NonNull DXWrapperNanoContext dXWrapperNanoContext) {
        this.nanoContext = dXWrapperNanoContext;
    }

    public void emit(DXEvent dXEvent) {
        DXWidgetNode widgetNode = this.nanoContext.getWidgetNode();
        if (widgetNode != null) {
            widgetNode.postEvent(dXEvent);
        }
    }

    public void emit(DXWidgetNode dXWidgetNode, DXEvent dXEvent) {
        if (dXWidgetNode != null) {
            dXWidgetNode.postEvent(dXEvent);
        }
    }
}
