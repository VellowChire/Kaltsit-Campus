package com.byazt.p797yu;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.byazt.p265ar.C7040fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2307})
public class ShakeClickView extends ShakeAnimationView {

    /* JADX INFO: renamed from: a */
    public TextView f50323a;

    public ShakeClickView(Context context, View view, C7040fo c7040fo, boolean z, int i) {
        super(context, view, c7040fo, z, i);
    }

    @Override // com.byazt.p797yu.ShakeAnimationView
    /* JADX INFO: renamed from: vf */
    public void mo53688vf(Context context, View view) {
        addView(view);
        this.f50323a = (TextView) findViewById(2097610747);
    }

    @Override // com.byazt.p797yu.ShakeAnimationView
    public void setShakeText(String str) {
        if (this.f50323a == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                this.f50323a.setText("摇一摇或点击了解更多");
                return;
            } catch (Exception e) {
                C8826qa.m41125dt("shakeClickView", e.getMessage());
                return;
            }
        }
        this.f50323a.setText(str);
    }
}
