package com.byazt.p601qb;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.byazt.ckr.C7387t;
import com.byazt.kmn.C8661a;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7074f;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8811fo;
import com.byazt.p575oy.C9397gn;
import com.byazt.p582pf.C9455vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10012vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 427, 2393})
public class SaasAuthRewardDialog extends RelativeLayout implements Runnable {

    /* JADX INFO: renamed from: fo */
    public static boolean f42911fo = false;

    /* JADX INFO: renamed from: a */
    public BaseSaasEnvelope f42912a;

    /* JADX INFO: renamed from: dt */
    public RotateAnimation f42913dt;

    /* JADX INFO: renamed from: g */
    public int f42914g;

    /* JADX INFO: renamed from: i */
    public ScaleAnimation f42915i;

    /* JADX INFO: renamed from: mj */
    public C7088k f42916mj;

    /* JADX INFO: renamed from: t */
    public ImageView f42917t;

    /* JADX INFO: renamed from: vf */
    public SaasAuthEnvelope f42918vf;

    /* JADX INFO: renamed from: w */
    public boolean f42919w;

    /* JADX INFO: renamed from: y */
    public String f42920y;

    /* JADX INFO: renamed from: com.byazt.qb.SaasAuthRewardDialog$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 427, 2341})
    public static class C9565vf implements InterfaceC10782e {
        private C9565vf() {
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onFailed(int i, String str, Throwable th) {
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
        }
    }

    public SaasAuthRewardDialog(@NonNull Context context) {
        super(context);
        this.f42919w = false;
        m45870vf(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m45873vf(C7088k c7088k, String str, int i) {
        if (c7088k == null || C9285a.m43852vf().m43861t() != 2) {
            setVisibility(8);
            return;
        }
        C7074f c7074fMo28533z = c7088k.mo28533z();
        if (c7074fMo28533z == null || ((c7074fMo28533z.m27837z() == null && c7074fMo28533z.m27829fo() == null) || !c7074fMo28533z.m27830g())) {
            setVisibility(8);
            return;
        }
        this.f42916mj = c7088k;
        this.f42920y = str;
        this.f42914g = i;
        setBackgroundColor(Color.parseColor("#aa000000"));
        C8811fo.m40998a().postDelayed(this, 5000L);
        m45870vf(getContext());
        m45868t();
    }

    /* JADX INFO: renamed from: vf */
    private void m45870vf(Context context) {
        this.f42917t = new ImageView(context);
        try {
            C8661a.m40084vf(C7387t.m31143vf("saas_light_shine.webp")).mo35633to(this.f42917t);
            this.f42917t.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } catch (Error unused) {
        }
        int iM54234dt = C11112ab.m54234dt(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM54234dt, iM54234dt);
        layoutParams.addRule(13);
        addView(this.f42917t, layoutParams);
        SaasAuthEnvelope saasAuthEnvelope = new SaasAuthEnvelope(context);
        this.f42918vf = saasAuthEnvelope;
        saasAuthEnvelope.setId(2114387464);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        addView(this.f42918vf, layoutParams2);
        this.f42918vf.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.qb.SaasAuthRewardDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SaasAuthRewardDialog.this.m45866a();
                C8811fo.m40998a().removeCallbacks(SaasAuthRewardDialog.this);
            }
        });
        this.f42918vf.setOnCloseClickListener(new View.OnClickListener() { // from class: com.byazt.qb.SaasAuthRewardDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SaasAuthRewardDialog.this.m45872vf();
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        if (getVisibility() != 0) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
            this.f42915i = scaleAnimation;
            scaleAnimation.setDuration(600L);
            this.f42915i.setFillAfter(true);
            this.f42915i.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.qb.SaasAuthRewardDialog.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    SaasAuthRewardDialog.this.f42913dt = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                    SaasAuthRewardDialog.this.f42913dt.setDuration(5000L);
                    SaasAuthRewardDialog.this.f42913dt.setRepeatCount(-1);
                    SaasAuthRewardDialog.this.f42913dt.setFillAfter(true);
                    SaasAuthRewardDialog.this.f42913dt.setInterpolator(new LinearInterpolator());
                    SaasAuthRewardDialog.this.f42917t.startAnimation(SaasAuthRewardDialog.this.f42913dt);
                }
            });
            this.f42917t.startAnimation(this.f42915i);
            C9397gn.m44479a(true);
            setVisibility(0);
            this.f42918vf.m45863vf();
            C8811fo.m40998a().postDelayed(this, 2000L);
            return;
        }
        if (!this.f42919w) {
            C8811fo.m40998a().postDelayed(this, 5000L);
            m45866a();
        } else {
            setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45866a() {
        this.f42919w = true;
        C7074f c7074fMo28533z = this.f42916mj.mo28533z();
        if (c7074fMo28533z.m27829fo() != null) {
            this.f42912a = new SaasAuthCouponEnvelope(getContext(), c7074fMo28533z.m27829fo());
        } else if (c7074fMo28533z.m27837z() != null) {
            this.f42912a = new SaasAuthProductEnvelope(getContext(), c7074fMo28533z.m27837z());
        }
        BaseSaasEnvelope baseSaasEnvelope = this.f42912a;
        if (baseSaasEnvelope != null) {
            addView(baseSaasEnvelope, new RelativeLayout.LayoutParams(-1, -1));
            this.f42912a.mo45858vf();
            C10012vf c10012vf = new C10012vf(getContext(), this.f42916mj, this.f42920y, this.f42914g);
            setTag(TTAdConstant.KEY_CLICK_AREA, 2917);
            C9455vf.m45130vf().m45131vf(this.f42916mj.hashCode() + this.f42916mj.mo28151cp()).put("live_saas_interaction_type", 101);
            setOnClickListener(c10012vf);
            this.f42912a.setOnCloseClickListener(new View.OnClickListener() { // from class: com.byazt.qb.SaasAuthRewardDialog.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SaasAuthRewardDialog.this.m45872vf();
                }
            });
            this.f42912a.setOnButtonClickListener(c10012vf);
        }
        SaasAuthEnvelope saasAuthEnvelope = this.f42918vf;
        if (saasAuthEnvelope != null) {
            saasAuthEnvelope.m45862a();
        }
        removeView(this.f42918vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m45872vf() {
        SaasAuthEnvelope saasAuthEnvelope = this.f42918vf;
        if (saasAuthEnvelope != null) {
            saasAuthEnvelope.m45862a();
        }
        BaseSaasEnvelope baseSaasEnvelope = this.f42912a;
        if (baseSaasEnvelope != null) {
            baseSaasEnvelope.mo45856a();
        }
        RotateAnimation rotateAnimation = this.f42913dt;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
            this.f42913dt = null;
        }
        ScaleAnimation scaleAnimation = this.f42915i;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
            this.f42915i = null;
        }
        C8811fo.m40998a().removeCallbacks(this);
        setVisibility(8);
        C9397gn.m44479a(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C9397gn.m44479a(false);
    }

    /* JADX INFO: renamed from: t */
    private void m45868t() {
        try {
            if (f42911fo) {
                return;
            }
            C9565vf c9565vf = new C9565vf();
            C8661a.m40084vf(C7387t.m31143vf("saas_light_shine.webp")).mo35634to(c9565vf);
            C8661a.m40084vf(C7387t.m31143vf("saas_red_envelope.webp")).mo35634to(c9565vf);
            C8661a.m40084vf(C7387t.m31143vf("saas_reward_goods_bg.webp")).mo35634to(c9565vf);
            C8661a.m40084vf(C7387t.m31143vf("saas_reward_coupon_bg.webp")).mo35634to(c9565vf);
            C8661a.m40084vf(C7387t.m31143vf("saas_reward_title.webp")).mo35634to(c9565vf);
            f42911fo = true;
        } catch (Throwable unused) {
        }
    }
}
