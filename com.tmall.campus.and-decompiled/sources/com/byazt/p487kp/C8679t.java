package com.byazt.p487kp;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p440im.TTRatingBar;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.C10245l;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10008a;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.kp.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, 15})
public class C8679t extends C8673a {

    /* JADX INFO: renamed from: c */
    public TTRatingBar f38406c;

    /* JADX INFO: renamed from: cp */
    public FrameLayout f38407cp;

    /* JADX INFO: renamed from: cz */
    public TextView f38408cz;

    /* JADX INFO: renamed from: h */
    public int f38409h;

    /* JADX INFO: renamed from: jq */
    public TextView f38410jq;

    /* JADX INFO: renamed from: lg */
    public final AtomicBoolean f38411lg;

    /* JADX INFO: renamed from: ot */
    public FrameLayout f38412ot;

    /* JADX INFO: renamed from: qa */
    public TTRoundRectImageView f38413qa;

    /* JADX INFO: renamed from: tn */
    public TextView f38414tn;

    public C8679t(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z) {
        super(tTBaseVideoActivity, c7088k, z);
        this.f38409h = 0;
        this.f38411lg = new AtomicBoolean(false);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        FrameLayout frameLayout;
        super.mo40138vf();
        this.f38362y = (RelativeLayout) this.f38351a.findViewById(2114387649);
        this.f38413qa = (TTRoundRectImageView) this.f38351a.findViewById(2114387793);
        this.f38408cz = (TextView) this.f38351a.findViewById(2114387875);
        this.f38410jq = (TextView) this.f38351a.findViewById(2114387630);
        this.f38414tn = (TextView) this.f38351a.findViewById(2114387830);
        TTRatingBar tTRatingBar = (TTRatingBar) this.f38351a.findViewById(2114387609);
        this.f38406c = tTRatingBar;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.f38406c.setStarFillNum(4);
            this.f38406c.setStarImageWidth(C11112ab.m54256t(this.f38351a, 15.0f));
            this.f38406c.setStarImageHeight(C11112ab.m54256t(this.f38351a, 14.0f));
            this.f38406c.setStarImagePadding(C11112ab.m54256t(this.f38351a, 4.0f));
            this.f38406c.m38338vf();
        }
        this.f38353fo = (TextView) this.f38351a.findViewById(2114387658);
        this.f38354g = (FrameLayout) this.f38351a.findViewById(2114387642);
        this.f38412ot = (FrameLayout) this.f38351a.findViewById(2114387964);
        this.f38407cp = (FrameLayout) this.f38351a.findViewById(2114387925);
        C11112ab.m54280vf(this.f38353fo, this.f38359t);
        try {
            if (this.f38352dt == 2 && this.f38359t.m28219gm() == 1 && (this.f38414tn.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f38414tn.getLayoutParams();
                layoutParams.height = C11112ab.m54256t(this.f38351a, 55.0f);
                layoutParams.topMargin = C11112ab.m54256t(this.f38351a, 20.0f);
                this.f38414tn.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f38362y.getLayoutParams();
                layoutParams2.bottomMargin = C11112ab.m54256t(this.f38351a, 12.0f);
                this.f38362y.setLayoutParams(layoutParams2);
            }
        } catch (Throwable unused) {
        }
        if (this.f38359t.m28219gm() == 1 && (frameLayout = this.f38354g) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f38354g.getLayoutParams();
            int iM54234dt = C11112ab.m54234dt((Context) this.f38351a);
            layoutParams3.width = iM54234dt;
            int i = (iM54234dt * 9) / 16;
            layoutParams3.height = i;
            this.f38354g.setLayoutParams(layoutParams3);
            this.f38409h = (C11112ab.m54244i((Context) this.f38351a) - i) / 2;
        }
        m40208t();
        m40205dt();
        m40206i();
        m40212w();
        m40207mj();
        m40143z();
    }

    /* JADX INFO: renamed from: t */
    private void m40208t() {
        if (this.f38413qa != null) {
            C7109r c7109rM28385su = this.f38359t.m28385su();
            if (c7109rM28385su != null && !TextUtils.isEmpty(c7109rM28385su.m28759vf())) {
                C8661a.m40082vf(c7109rM28385su).mo35633to(this.f38413qa);
            } else {
                C8819lg.m41042vf((Context) this.f38351a, "tt_ad_logo_small", (ImageView) this.f38413qa, 320);
            }
        }
        if (this.f38408cz != null) {
            if (this.f38352dt == 1 && this.f38359t.mo28284lg() != null && !TextUtils.isEmpty(this.f38359t.mo28284lg().m28041t())) {
                this.f38408cz.setText(this.f38359t.mo28284lg().m28041t());
            } else {
                this.f38408cz.setText(this.f38359t.mo28422v_());
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m40205dt() {
        String strValueOf;
        if (this.f38410jq == null) {
            return;
        }
        int iM28047w = this.f38359t.mo28284lg() != null ? this.f38359t.mo28284lg().m28047w() : 6870;
        if (iM28047w > 10000) {
            strValueOf = (iM28047w / 10000) + "万";
        } else {
            strValueOf = String.valueOf(iM28047w);
        }
        this.f38410jq.setText(String.format("%1$s个评分", strValueOf));
    }

    /* JADX INFO: renamed from: i */
    private void m40206i() {
        TextView textView = this.f38414tn;
        if (textView != null) {
            textView.setText(this.f38359t.m28219gm() == 3 ? m40213y() : m40214a());
        }
    }

    /* JADX INFO: renamed from: w */
    private void m40212w() {
        if (this.f38352dt == 1) {
            TextView textView = this.f38408cz;
            if (textView != null) {
                textView.setMaxWidth(C11112ab.m54256t(this.f38351a, 153.0f));
            }
        } else {
            TextView textView2 = this.f38408cz;
            if (textView2 != null) {
                textView2.setMaxWidth(C11112ab.m54256t(this.f38351a, 404.0f));
            }
        }
        if (this.f38361w) {
            return;
        }
        C11112ab.m54270vf((View) this.f38362y, 0);
    }

    /* JADX INFO: renamed from: mj */
    private void m40207mj() {
        if (this.f38359t.m28219gm() == 3) {
            int[] iArr = {Color.parseColor("#0070FF")};
            int iM54256t = C11112ab.m54256t(this.f38351a, 17.0f);
            int color = Color.parseColor("#80000000");
            C10245l.m50034vf((LinearLayout) this.f38351a.findViewById(2114387898), new C10245l.vf().m50039vf(iArr[0]).m50035a(color).m50040vf(iArr).m50038t(iM54256t).m50036dt(0).m50037i(C11112ab.m54256t(this.f38351a, 3.0f)));
        }
    }

    /* JADX INFO: renamed from: a */
    public String m40214a() {
        C7088k c7088k = this.f38359t;
        if (c7088k == null) {
            return "立即下载";
        }
        if (TextUtils.isEmpty(c7088k.m28526yr())) {
            return this.f38359t.mo28209g() != 4 ? "查看详情" : "立即下载";
        }
        return this.f38359t.m28526yr();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m40213y() {
        boolean z;
        boolean zEquals;
        String strM54553vf = C11136po.m54553vf(this.f38351a);
        if (strM54553vf == null) {
            strM54553vf = "";
        }
        try {
            if (strM54553vf.equals(Locale.CHINESE.getLanguage()) || strM54553vf.equals(Locale.CHINA.getLanguage())) {
                z = true;
                try {
                    zEquals = strM54553vf.equals(Locale.ENGLISH.getLanguage());
                } catch (Throwable unused) {
                    zEquals = false;
                }
            } else {
                if (!strM54553vf.equals(Locale.TRADITIONAL_CHINESE.getLanguage())) {
                    z = false;
                }
                zEquals = strM54553vf.equals(Locale.ENGLISH.getLanguage());
            }
        } catch (Throwable unused2) {
            z = true;
        }
        String strM28526yr = "下载";
        if (!z && zEquals) {
            strM28526yr = "Install";
        }
        C7088k c7088k = this.f38359t;
        if (c7088k == null) {
            return strM28526yr;
        }
        if (TextUtils.isEmpty(c7088k.m28526yr())) {
            if (this.f38359t.mo28209g() != 4) {
                if (z) {
                    strM28526yr = "查看";
                } else if (zEquals) {
                    strM28526yr = "View";
                }
            }
        } else {
            strM28526yr = this.f38359t.m28526yr();
            if (strM28526yr != null) {
                if (!C11136po.m54496fo(strM28526yr) || strM28526yr.length() <= 2) {
                    if (!C11136po.m54496fo(strM28526yr) && strM28526yr.length() > 7) {
                        if (z) {
                            strM28526yr = m40209vf(true);
                        } else if (zEquals) {
                            strM28526yr = m40209vf(false);
                        }
                    }
                } else if (z) {
                    strM28526yr = m40209vf(true);
                } else if (zEquals) {
                    strM28526yr = m40209vf(false);
                }
            }
        }
        if (zEquals && !C11136po.m54496fo(strM28526yr)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f38414tn.getLayoutParams();
            layoutParams.bottomMargin = C11112ab.m54256t(this.f38351a, 4.0f);
            this.f38414tn.setLayoutParams(layoutParams);
        }
        return strM28526yr;
    }

    /* JADX INFO: renamed from: vf */
    private String m40209vf(boolean z) {
        C7088k c7088k = this.f38359t;
        if (c7088k == null) {
            return null;
        }
        return z ? c7088k.mo28209g() == 4 ? "下载" : "查看" : c7088k.mo28209g() == 4 ? "Install" : "View";
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40141vf(C10008a c10008a, C10008a c10008a2) {
        if (this.f38359t == null) {
            return;
        }
        C11112ab.m54272vf((View) this.f38414tn, (View.OnClickListener) c10008a, (String) null);
        C11112ab.m54273vf((View) this.f38414tn, (View.OnTouchListener) c10008a, (String) null);
        m40211vf((View.OnTouchListener) c10008a2);
        m40210vf((View.OnClickListener) c10008a2);
        if (this.f38359t.m28219gm() == 1) {
            FrameLayout frameLayout = this.f38412ot;
            if (frameLayout != null) {
                C11112ab.m54270vf((View) frameLayout, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f38412ot.getLayoutParams();
                layoutParams.height = this.f38409h;
                this.f38412ot.setLayoutParams(layoutParams);
            }
            FrameLayout frameLayout2 = this.f38407cp;
            if (frameLayout2 != null) {
                C11112ab.m54270vf((View) frameLayout2, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f38407cp.getLayoutParams();
                layoutParams2.height = this.f38409h;
                this.f38407cp.setLayoutParams(layoutParams2);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m40211vf(View.OnTouchListener onTouchListener) {
        C11112ab.m54273vf(this.f38362y, onTouchListener, "TTBaseVideoActivity#mRlDownloadBar");
        C11112ab.m54273vf(this.f38408cz, onTouchListener, "TTBaseVideoActivity#mTvAppName");
        C11112ab.m54273vf(this.f38413qa, onTouchListener, "TTBaseVideoActivity#mIvIcon");
        C11112ab.m54273vf(this.f38410jq, onTouchListener, "TTBaseVideoActivity#mTvCommentVertical");
        C11112ab.m54273vf(this.f38406c, onTouchListener, "TTBaseVideoActivity#mRbScore");
        C11112ab.m54273vf(this.f38354g, onTouchListener, "TTBaseVideoActivity#mVideoNativeFrame");
        C11112ab.m54273vf(this.f38412ot, onTouchListener, "TTBaseVideoActivity#mClickUpperNonContentArea");
        C11112ab.m54273vf(this.f38407cp, onTouchListener, "TTBaseVideoActivity#mClickLowerNonContentArea");
    }

    /* JADX INFO: renamed from: vf */
    private void m40210vf(View.OnClickListener onClickListener) {
        C11112ab.m54272vf(this.f38362y, onClickListener, "TTBaseVideoActivity#mRlDownloadBar");
        C11112ab.m54272vf(this.f38408cz, onClickListener, "TTBaseVideoActivity#mTvAppName");
        C11112ab.m54272vf(this.f38413qa, onClickListener, "TTBaseVideoActivity#mIvIcon");
        C11112ab.m54272vf(this.f38410jq, onClickListener, "TTBaseVideoActivity#mTvCommentVertical");
        C11112ab.m54272vf(this.f38406c, onClickListener, "TTBaseVideoActivity#mRbScore");
        C11112ab.m54272vf(this.f38354g, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
        C11112ab.m54272vf(this.f38412ot, onClickListener, "TTBaseVideoActivity#mClickUpperNonContentArea");
        C11112ab.m54272vf(this.f38407cp, onClickListener, "TTBaseVideoActivity#mClickLowerNonContentArea");
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: a */
    public void mo40127a(int i) {
        int i2;
        if (this.f38362y == null || (i2 = this.f38356ju) == -1 || i != i2 || this.f38411lg.getAndSet(true)) {
            return;
        }
        C11112ab.m54270vf((View) this.f38362y, 0);
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f38362y, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }
}
