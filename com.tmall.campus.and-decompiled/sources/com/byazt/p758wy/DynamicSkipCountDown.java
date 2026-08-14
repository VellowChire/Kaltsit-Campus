package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p454ja.InterfaceC8492t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2064})
public class DynamicSkipCountDown extends DynamicButton implements InterfaceC8492t {
    public DynamicSkipCountDown(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.byazt.p758wy.DynamicButton, com.byazt.p758wy.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.f48222lg).getText())) {
            setMeasuredDimension(0, this.f48230y);
        }
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: i */
    public void mo51686i() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
        int i = this.f48216g;
        layoutParams.leftMargin = i;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.byazt.p454ja.InterfaceC8492t
    /* JADX INFO: renamed from: vf */
    public void mo38847vf(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (i == 0) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
        } else {
            ((TextView) this.f48222lg).setText(" | " + String.format("%1$ss后可跳过", Integer.valueOf(i)));
        }
        requestLayout();
    }
}
