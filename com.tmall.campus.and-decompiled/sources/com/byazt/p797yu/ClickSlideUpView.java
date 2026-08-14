package com.byazt.p797yu;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.byazt.p633ro.C9786a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1385})
public class ClickSlideUpView extends SlideUpView {

    /* JADX INFO: renamed from: a */
    public View f50148a;

    /* JADX INFO: renamed from: t */
    public AnimatorSet f50149t;

    /* JADX INFO: renamed from: vf */
    public TextView f50150vf;

    @Override // com.byazt.p797yu.SlideUpView
    /* JADX INFO: renamed from: vf */
    public void mo53599vf(Context context) {
    }

    public ClickSlideUpView(Context context) {
        super(context);
        this.f50149t = new AnimatorSet();
        m53595a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m53595a(Context context) {
        View viewM47171vf = C9786a.m47171vf(context);
        this.f50148a = viewM47171vf;
        addView(viewM47171vf);
        setClipChildren(false);
        this.f50150vf = (TextView) findViewById(2097610748);
    }

    public void setButtonText(String str) {
        if (this.f50150vf == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f50150vf.setText(str);
    }

    /* JADX INFO: renamed from: dt */
    private void m53596dt() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50148a, "translationY", 0.0f, C11201y.m54956vf(getContext(), -3.0f));
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50148a, "alpha", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f50149t.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.f50149t.setDuration(1000L);
        this.f50149t.start();
    }

    @Override // com.byazt.p797yu.SlideUpView
    /* JADX INFO: renamed from: vf */
    public void mo53598vf() {
        m53596dt();
    }

    @Override // com.byazt.p797yu.SlideUpView
    /* JADX INFO: renamed from: a */
    public void mo53597a() {
        this.f50149t.cancel();
    }
}
