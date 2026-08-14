package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.view.DXNativeButterFastText;
import com.taobao.android.dinamicx.view.DXNativeFastText;

/* JADX INFO: loaded from: classes6.dex */
public class DXButterFastTextWidgetNode extends DXFastTextWidgetNode {
    @Override // com.taobao.android.dinamicx.widget.DXFastTextWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        DXNativeButterFastText dXNativeButterFastText = new DXNativeButterFastText(context);
        dXNativeButterFastText.setWidgetNode(this);
        DXAppMonitor.setApmViewInvalid(dXNativeButterFastText);
        return dXNativeButterFastText;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void measureWithButter(int i, int i2) {
        getNativeView().measure(i, i2);
    }

    public float getFastTranslateY() {
        return this.translateY + this.realPaddingTop;
    }

    public float getFastTranslateX() {
        return getPaddingLeft();
    }

    @Override // com.taobao.android.dinamicx.widget.DXFastTextWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXFastTextWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        DXAppMonitor.setApmViewValid(view);
        view.requestLayout();
        view.invalidate();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void layoutWithButter(int i, int i2, int i3, int i4) {
        ((DXNativeFastText) getNativeView()).layout(i, i2, i3, i4);
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXButterFastTextWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXFastTextWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXButterFastTextWidgetNode();
    }
}
