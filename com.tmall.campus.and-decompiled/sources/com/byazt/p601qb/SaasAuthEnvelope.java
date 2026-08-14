package com.byazt.p601qb;

import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.byazt.ckr.C7387t;
import com.byazt.kmn.C8661a;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 427, 428})
public class SaasAuthEnvelope extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f42908a;

    /* JADX INFO: renamed from: t */
    public ImageView f42909t;

    /* JADX INFO: renamed from: vf */
    public AnimationSet f42910vf;

    public SaasAuthEnvelope(@NonNull Context context) {
        super(context);
        m45861vf(context);
        setVisibility(8);
    }

    /* JADX INFO: renamed from: vf */
    private void m45861vf(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setId(2114387464);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        addView(linearLayout);
        this.f42909t = new ImageView(context);
        try {
            C8661a.m40084vf(C7387t.m31143vf("saas_red_envelope.webp")).mo35633to(this.f42909t);
        } catch (Error unused) {
        }
        linearLayout.addView(this.f42909t, new LinearLayout.LayoutParams(-2, -2));
        ImageView imageView = new ImageView(context);
        this.f42908a = imageView;
        try {
            C8819lg.m41042vf(context, "tt_saas_close", imageView, 320);
        } catch (Error unused2) {
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = C11112ab.m54256t(context, 25.0f);
        linearLayout.addView(this.f42908a, layoutParams2);
    }

    /* JADX INFO: renamed from: vf */
    public void m45863vf() {
        setVisibility(0);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(800L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
        alphaAnimation.setDuration(800L);
        AnimationSet animationSet = new AnimationSet(true);
        this.f42910vf = animationSet;
        animationSet.addAnimation(alphaAnimation);
        this.f42910vf.addAnimation(scaleAnimation);
        startAnimation(this.f42910vf);
    }

    /* JADX INFO: renamed from: a */
    public void m45862a() {
        AnimationSet animationSet = this.f42910vf;
        if (animationSet != null) {
            animationSet.cancel();
            this.f42910vf = null;
        }
        setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m45862a();
    }

    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f42908a;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }
}
