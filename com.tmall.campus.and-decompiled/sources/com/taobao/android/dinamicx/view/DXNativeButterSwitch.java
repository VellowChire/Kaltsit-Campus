package com.taobao.android.dinamicx.view;

import android.content.Context;
import android.util.AttributeSet;
import com.taobao.android.dinamicx.widget.DXButterSwitchWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeButterSwitch extends DXNativeSwitch {
    private DXButterSwitchWidgetNode widgetNode;

    public void setWidgetNode(DXButterSwitchWidgetNode dXButterSwitchWidgetNode) {
        this.widgetNode = dXButterSwitchWidgetNode;
    }

    public DXNativeButterSwitch(Context context) {
        super(context);
    }

    public DXNativeButterSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DXNativeButterSwitch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        DXButterSwitchWidgetNode dXButterSwitchWidgetNode = this.widgetNode;
        if (dXButterSwitchWidgetNode != null && dXButterSwitchWidgetNode.getLayoutHeight() <= 0) {
            this.widgetNode.setBackground(getContext(), this, getMeasuredHeight());
        }
    }
}
