package com.byazt.p797yu;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 701})
public class ClickInteractView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public AnimatorSet f50145a;

    /* JADX INFO: renamed from: vf */
    public ImageView f50146vf;

    public ClickInteractView(Context context) {
        super(context);
        m53591t();
        m53590dt();
    }

    /* JADX INFO: renamed from: t */
    private void m53591t() {
        this.f50146vf = new ImageView(getContext());
        C8819lg.m41042vf(getContext(), "tt_white_hand", this.f50146vf, 320);
        int iM54956vf = (int) C11201y.m54956vf(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM54956vf, iM54956vf);
        layoutParams.gravity = 17;
        addView(this.f50146vf, layoutParams);
    }

    /* JADX INFO: renamed from: dt */
    private void m53590dt() {
        this.f50145a = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50146vf, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50146vf, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(2000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f50145a.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: vf */
    public void m53593vf() {
        AnimatorSet animatorSet = this.f50145a;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53592a() {
        AnimatorSet animatorSet = this.f50145a;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
