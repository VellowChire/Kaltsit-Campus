package com.byazt.p601qb;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.ckr.C7387t;
import com.byazt.kmn.C8661a;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 427, 1664})
public abstract class BaseSaasEnvelope extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f42902a;

    /* JADX INFO: renamed from: t */
    public AnimatorSet f42903t;

    /* JADX INFO: renamed from: vf */
    public View f42904vf;

    /* JADX INFO: renamed from: vf */
    public abstract void mo45858vf();

    public BaseSaasEnvelope(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m45859vf(Context context, String str, RelativeLayout relativeLayout) {
        View viewM45855vf = m45855vf(context, str);
        this.f42904vf = viewM45855vf;
        relativeLayout.addView(viewM45855vf);
        relativeLayout.addView(m45853a(context));
        this.f42904vf.setTag(TTAdConstant.KEY_CLICK_AREA, 2917);
        addView(m45854vf(context, relativeLayout));
        ImageView imageView = new ImageView(context);
        this.f42902a = imageView;
        C8819lg.m41042vf(context, "tt_saas_close", imageView, 320);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(3, relativeLayout.getId());
        layoutParams.topMargin = C11112ab.m54256t(context, 25.0f);
        addView(this.f42902a, layoutParams);
    }

    /* JADX INFO: renamed from: vf */
    private View m45855vf(Context context, String str) {
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C11112ab.m54256t(context, 166.0f), C11112ab.m54256t(context, 40.0f));
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = C11112ab.m54256t(context, 26.0f);
        textView.setLayoutParams(layoutParams);
        textView.setTextSize(2, 16.0f);
        textView.setGravity(17);
        textView.setText(str);
        textView.setTextColor(Color.parseColor("#9D301A"));
        textView.setTypeface(null, 1);
        int iM54256t = C11112ab.m54256t(context, 40.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float f = iM54256t;
        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, f, f, f, f});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setColors(new int[]{Color.parseColor("#F2AC5F"), Color.parseColor("#FFEECC")});
        textView.setBackground(gradientDrawable);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "scaleX", 1.0f, 1.05f, 1.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setDuration(800L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "scaleY", 1.0f, 1.05f, 1.0f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setDuration(800L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f42903t = animatorSet;
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        this.f42903t.start();
        return textView;
    }

    /* JADX INFO: renamed from: a */
    private View m45853a(Context context) {
        String strM54488dt = C11136po.m54488dt(getContext());
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = C11112ab.m54256t(context, 80.0f);
        textView.setLayoutParams(layoutParams);
        textView.setTextSize(2, 10.0f);
        textView.setGravity(17);
        textView.setText("关联后" + strM54488dt + "将获取你的抖音头像和昵称");
        textView.setTextColor(Color.parseColor("#AAFFFFFF"));
        return textView;
    }

    /* JADX INFO: renamed from: vf */
    public RelativeLayout m45857vf(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C11112ab.m54256t(getContext(), 301.0f), C11112ab.m54256t(getContext(), 344.0f));
        layoutParams.addRule(13);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setId(2114387458);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: vf */
    private View m45854vf(Context context, View view) {
        ImageView imageView = new ImageView(context);
        C8661a.m40084vf(C7387t.m31143vf("saas_reward_title.webp")).mo35633to(imageView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(2, view.getId());
        layoutParams.setMargins(0, 0, 0, C11112ab.m54256t(context, 20.0f));
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    /* JADX INFO: renamed from: a */
    public void mo45856a() {
        AnimatorSet animatorSet = this.f42903t;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f42903t = null;
        }
    }

    public void setOnButtonClickListener(final View.OnClickListener onClickListener) {
        View view = this.f42904vf;
        if (view == null || onClickListener == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.qb.BaseSaasEnvelope.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BaseSaasEnvelope.this.mo45856a();
                onClickListener.onClick(view2);
            }
        });
    }

    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f42902a;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }
}
