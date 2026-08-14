package com.taobao.android.dinamicx.widget;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXWidgetNodeStrategy {
    void beforeBindChildData(DXWidgetNode dXWidgetNode);

    void beginParser(DXWidgetNode dXWidgetNode, boolean z);

    void endParser(DXWidgetNode dXWidgetNode, boolean z);

    void layout(DXWidgetNode dXWidgetNode, int i, int i2, int i3, int i4);

    void measure(DXWidgetNode dXWidgetNode, int i, int i2);
}
