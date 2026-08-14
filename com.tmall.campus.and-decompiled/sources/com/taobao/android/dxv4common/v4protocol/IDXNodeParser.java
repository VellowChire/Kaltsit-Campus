package com.taobao.android.dxv4common.v4protocol;

import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXNodeParser {
    IDXNodeParser create();

    DXWidgetNode parseWT(DXWidgetNode dXWidgetNode, int i, DXRenderOptions dXRenderOptions);
}
