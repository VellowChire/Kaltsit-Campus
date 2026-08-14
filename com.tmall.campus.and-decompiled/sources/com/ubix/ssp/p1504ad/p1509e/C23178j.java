package com.ubix.ssp.p1504ad.p1509e;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.j */
/* JADX INFO: loaded from: classes7.dex */
public class C23178j extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private double f72150a;

    /* JADX INFO: renamed from: b */
    private int f72151b;

    /* JADX INFO: renamed from: c */
    private int f72152c;

    /* JADX INFO: renamed from: d */
    private int f72153d;

    /* JADX INFO: renamed from: e */
    private float f72154e;

    /* JADX INFO: renamed from: f */
    private AnimatorSet f72155f;

    /* JADX INFO: renamed from: g */
    private ImageView f72156g;

    /* JADX INFO: renamed from: h */
    private ImageView f72157h;

    /* JADX INFO: renamed from: i */
    private int f72158i;

    /* JADX INFO: renamed from: j */
    private String f72159j;

    /* JADX INFO: renamed from: k */
    private String f72160k;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.j$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C23178j.this.f72155f != null) {
                C23178j.this.f72155f.start();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public C23178j(Context context, boolean z, boolean z2) {
        super(context);
        this.f72150a = 4.0d;
        this.f72154e = 250.0f;
        this.f72155f = null;
        this.f72158i = SecExceptionCode.SEC_ERROR_MALDETECT;
        this.f72159j = "向上滑动!";
        this.f72160k = "跳转详情或第三方应用!";
        double dM80168a = C23326q.m80161a().m80168a(context);
        this.f72150a = dM80168a;
        int i = (int) (dM80168a * 54.0d);
        this.f72151b = i;
        double d = i;
        this.f72152c = (int) (0.65d * d);
        this.f72153d = (int) (d * 0.8d);
        m79235a(z, z2);
        m79236b();
        setLayoutParams(new RelativeLayout.LayoutParams(-2, MediaPlayer.MEDIA_PLAYER_OPTION_ROTATION));
    }

    /* JADX INFO: renamed from: a */
    private void m79235a(boolean z, boolean z2) {
        if (z2) {
            double d = this.f72151b;
            this.f72154e = (float) (0.8d * d);
            int i = (int) (d * 0.7d);
            this.f72151b = i;
            this.f72152c = (int) (((double) i) * 0.6d);
        }
        TextView textView = new TextView(getContext());
        TextView textView2 = new TextView(getContext());
        textView.setId(910203);
        textView2.setId(910204);
        textView.setText(this.f72159j);
        textView2.setText(this.f72160k);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
        textView.getPaint().setFakeBoldText(true);
        textView.setTextSize(16.0f);
        if (!z) {
            textView.setVisibility(4);
            textView2.setVisibility(4);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(2, 910204);
        layoutParams.addRule(14);
        layoutParams.bottomMargin = (int) (this.f72150a * 8.0d);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(12);
        layoutParams2.addRule(14);
        layoutParams2.bottomMargin = (int) (this.f72150a * 8.0d);
        addView(textView2, layoutParams2);
        addView(textView, layoutParams);
        this.f72156g = new ImageView(getContext());
        ImageView imageView = new ImageView(getContext());
        this.f72157h = imageView;
        imageView.setAlpha(0.0f);
        this.f72156g.setImageDrawable(C23180l.m79245a("ubix/ic_hand_common.webp"));
        this.f72157h.setBackgroundDrawable(C23312c.m79975a(Color.parseColor("#bbffffff"), Color.parseColor("#00ffffff"), 12));
        int i2 = this.f72151b;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i2, i2);
        if (z) {
            layoutParams3.addRule(2, 910203);
        } else {
            layoutParams3.addRule(12);
        }
        layoutParams3.addRule(14);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(this.f72152c, this.f72153d);
        if (z) {
            layoutParams4.addRule(2, 910203);
        } else {
            layoutParams4.addRule(12);
        }
        layoutParams4.addRule(14);
        double d2 = this.f72150a;
        layoutParams3.bottomMargin = (int) (((double) (z2 ? 2 : 4)) * d2);
        layoutParams4.bottomMargin = (int) (d2 * ((double) (z2 ? 2 : 4)));
        addView(this.f72157h, layoutParams4);
        addView(this.f72156g, layoutParams3);
    }

    /* JADX INFO: renamed from: b */
    private void m79236b() {
        if (this.f72156g == null || this.f72157h == null) {
            return;
        }
        if (this.f72155f == null) {
            this.f72155f = new AnimatorSet();
        }
        float f = this.f72154e;
        float f2 = -((float) ((((double) f) * 0.95d) / 8.0d));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f72156g, "translationY", 0.0f, f2, 2.0f * f2, 3.0f * f2, 4.0f * f2, 5.0f * f2, 6.0f * f2, 7.0f * f2, 8.0f * f2, -f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f72156g, "alpha", 0.3f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.7f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f72157h, "alpha", 0.0f, 0.0f, 0.7f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.3f, 0.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f72157h, "scaleY", 0.75f, this.f72154e / 100.0f);
        this.f72157h.setPivotY(this.f72153d);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f72156g, "alpha", 0.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f72158i);
        objectAnimatorOfFloat2.setDuration(this.f72158i);
        objectAnimatorOfFloat3.setDuration(this.f72158i);
        objectAnimatorOfFloat4.setDuration(this.f72158i);
        objectAnimatorOfFloat5.setDuration(400L);
        this.f72155f.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).after(objectAnimatorOfFloat5);
        this.f72155f.setInterpolator(new DecelerateInterpolator());
        this.f72155f.addListener(new a());
    }

    /* JADX INFO: renamed from: a */
    public void m79237a() {
        AnimatorSet animatorSet = this.f72155f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f72155f.removeAllListeners();
        }
        this.f72155f = null;
    }

    /* JADX INFO: renamed from: c */
    public void m79238c() {
        if (this.f72155f == null) {
            m79236b();
        }
        this.f72155f.start();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            m79238c();
        } else {
            m79237a();
        }
    }

    public void setDuration(int i) {
        this.f72158i = i;
    }

    public void setMoveDistance(float f) {
        this.f72154e = f;
    }
}
