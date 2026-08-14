package com.byazt.p797yu;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.byazt.p265ar.C7040fo;
import com.byazt.p633ro.C9786a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2153})
public class ClickSlideUpShakeView extends SlideUpView {

    /* JADX INFO: renamed from: vf */
    public ShakeClickView f50147vf;

    public ClickSlideUpShakeView(Context context, C7040fo c7040fo, boolean z, int i) {
        super(context);
        m53594vf(context, c7040fo, z, i);
    }

    /* JADX INFO: renamed from: vf */
    private void m53594vf(Context context, C7040fo c7040fo, boolean z, int i) {
        ShakeClickView shakeClickView = new ShakeClickView(context, C9786a.m47170t(context), c7040fo, z, i);
        this.f50147vf = shakeClickView;
        addView(shakeClickView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.f50147vf.setLayoutParams(layoutParams);
    }

    public ShakeClickView getShakeView() {
        return this.f50147vf;
    }

    public void setShakeText(String str) {
        if (this.f50147vf == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.f50147vf.setShakeText("");
        } else {
            this.f50147vf.setShakeText(str);
        }
    }
}
