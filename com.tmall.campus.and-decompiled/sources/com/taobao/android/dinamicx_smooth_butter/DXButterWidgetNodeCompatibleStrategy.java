package com.taobao.android.dinamicx_smooth_butter;

import android.view.View;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXButterWidgetNodeCompatibleStrategy extends DXButterWidgetNodeStrategy {
    @Override // com.taobao.android.dinamicx_smooth_butter.DXButterWidgetNodeStrategy, com.taobao.android.dinamicx.widget.IDXWidgetNodeStrategy
    public void measure(DXWidgetNode dXWidgetNode, int i, int i2) {
        View nativeView = dXWidgetNode.getNativeView();
        if (dXWidgetNode instanceof DXLayout) {
            if (nativeView != null) {
                nativeView.measure(i, i2);
                return;
            } else {
                dXWidgetNode.measureWithButter(i, i2);
                return;
            }
        }
        dXWidgetNode.measureWithButter(i, i2);
        dXWidgetNode.getNativeView().measure(View.MeasureSpec.makeMeasureSpec(dXWidgetNode.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(dXWidgetNode.getMeasuredHeight(), 1073741824));
    }

    @Override // com.taobao.android.dinamicx_smooth_butter.DXButterWidgetNodeStrategy, com.taobao.android.dinamicx.widget.IDXWidgetNodeStrategy
    public void layout(DXWidgetNode dXWidgetNode, int i, int i2, int i3, int i4) {
        View nativeView = dXWidgetNode.getNativeView();
        if (nativeView != null) {
            nativeView.layout(i, i2, i3, i4);
        } else {
            dXWidgetNode.layoutWithButter(i, i2, i3, i4);
        }
    }
}
