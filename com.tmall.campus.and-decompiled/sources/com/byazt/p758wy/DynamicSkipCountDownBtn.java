package com.byazt.p758wy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p454ja.InterfaceC8492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2513})
public class DynamicSkipCountDownBtn extends DynamicButton implements InterfaceC8492t {

    /* JADX INFO: renamed from: a */
    public int f48299a;

    /* JADX INFO: renamed from: c */
    public int f48300c;

    /* JADX INFO: renamed from: vf */
    public int[] f48301vf;

    public DynamicSkipCountDownBtn(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.byazt.p758wy.DynamicButton, com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        ((TextView) this.f48222lg).setText("");
        return true;
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: i */
    public void mo51686i() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.f48222lg).getText())) {
            setMeasuredDimension(0, this.f48230y);
        } else {
            setMeasuredDimension(this.f48223mj, this.f48230y);
        }
    }

    @Override // com.byazt.p454ja.InterfaceC8492t
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: vf */
    public void mo38847vf(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (i == 0) {
            this.f48222lg.setVisibility(0);
            ((TextView) this.f48222lg).setText("| 跳过");
            this.f48222lg.measure(-2, -2);
            this.f48301vf = new int[]{this.f48222lg.getMeasuredWidth() + 1, this.f48222lg.getMeasuredHeight()};
            View view = this.f48222lg;
            int[] iArr = this.f48301vf;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.f48222lg).setGravity(17);
            ((TextView) this.f48222lg).setIncludeFontPadding(false);
            m51725g();
            this.f48222lg.setPadding(this.f48221l.m27176t(), this.f48299a, this.f48221l.m27136dt(), this.f48300c);
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: g */
    private void m51725g() {
        int iM54956vf = (int) C11201y.m54956vf(this.f48231z, this.f48221l.m27148i());
        this.f48299a = ((this.f48230y - iM54956vf) / 2) - this.f48221l.m27182vf();
        this.f48300c = 0;
    }
}
