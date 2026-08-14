package com.byazt.p557nz;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.bvr.C7294t;
import com.byazt.fal.AbstractC7748vf;
import com.byazt.ivl.C8460w;
import com.byazt.kmn.C8661a;
import com.byazt.oqi.FullRewardExpressView;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p440im.TTRatingBar;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.nz.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 73})
public class C9264i extends RecyclerView.AbstractC10038p implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: ab */
    public final AnimatorSet f41116ab;

    /* JADX INFO: renamed from: c */
    public FrameLayout f41117c;

    /* JADX INFO: renamed from: cp */
    public FrameLayout f41118cp;

    /* JADX INFO: renamed from: cz */
    public FullRewardExpressView f41119cz;

    /* JADX INFO: renamed from: e */
    public TTProgressBar f41120e;

    /* JADX INFO: renamed from: fj */
    public final HandlerC8813gn f41121fj;

    /* JADX INFO: renamed from: gn */
    public boolean f41122gn;

    /* JADX INFO: renamed from: jq */
    public ViewGroup f41123jq;

    /* JADX INFO: renamed from: mg */
    public boolean f41124mg;

    /* JADX INFO: renamed from: mp */
    public int f41125mp;

    /* JADX INFO: renamed from: n */
    public C9262a f41126n;

    /* JADX INFO: renamed from: ot */
    public FrameLayout f41127ot;

    /* JADX INFO: renamed from: p */
    public FrameLayout f41128p;

    /* JADX INFO: renamed from: po */
    public LinearLayout f41129po;

    /* JADX INFO: renamed from: pw */
    public C9263dt f41130pw;

    /* JADX INFO: renamed from: r */
    public boolean f41131r;

    /* JADX INFO: renamed from: s */
    public int f41132s;

    /* JADX INFO: renamed from: td */
    public final AtomicBoolean f41133td;

    /* JADX INFO: renamed from: tn */
    public FrameLayout f41134tn;

    /* JADX INFO: renamed from: ww */
    public final AtomicBoolean f41135ww;

    /* JADX INFO: renamed from: xj */
    public C7294t.vf f41136xj;

    /* JADX INFO: renamed from: yz */
    public boolean f41137yz;

    /* JADX INFO: renamed from: com.byazt.nz.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 304})
    public static class vf implements Interpolator {
        private vf() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.38f ? f * 2.631579f : (f * (-1.6129032f)) + 1.6129032f;
        }
    }

    public C9264i(View view) {
        super(view);
        this.f41121fj = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f41116ab = new AnimatorSet();
        this.f41135ww = new AtomicBoolean(false);
        this.f41133td = new AtomicBoolean(false);
        this.f41125mp = Integer.MAX_VALUE;
        this.f41123jq = (ViewGroup) view.findViewById(2114387892);
        this.f41134tn = (FrameLayout) view.findViewById(2114387778);
        this.f41117c = (FrameLayout) view.findViewById(2114387812);
        this.f41127ot = (FrameLayout) view.findViewById(2114387670);
        this.f41118cp = (FrameLayout) view.findViewById(2114387821);
        this.f41128p = (FrameLayout) view.findViewById(2114387679);
        this.f41120e = (TTProgressBar) view.findViewById(2114387767);
        m43724vf(view.getContext());
    }

    /* JADX INFO: renamed from: vf */
    public void m43743vf(final C9262a c9262a, float f, float f2) {
        this.f41126n = c9262a;
        this.f41120e.setVisibility(0);
        m43721mp();
        FullRewardExpressView fullRewardExpressViewM43695a = c9262a.m43695a(f, f2);
        this.f41119cz = fullRewardExpressViewM43695a;
        if (c9262a.f41095i) {
            if (fullRewardExpressViewM43695a.m34438ot()) {
                this.f41118cp.setVisibility(8);
                this.f41128p.addView(m43739vf(this.f45280vf.getContext(), c9262a));
                this.f41128p.setVisibility(0);
            } else {
                this.f41119cz.m44210vf((ViewGroup) this.f41134tn, false);
            }
            this.f41132s = this.f41119cz.getDynamicShowType();
            this.f41122gn = true;
            m43731gn();
            this.f41120e.setVisibility(8);
        } else {
            fullRewardExpressViewM43695a.setExpressInteractionListener(new AbstractC7841vf() { // from class: com.byazt.nz.i.1
                @Override // com.byazt.p370fm.AbstractC7841vf
                /* JADX INFO: renamed from: vf */
                public void mo30496vf(View view, float f3, float f4) {
                    if (C9264i.this.f41119cz.m34438ot()) {
                        C9264i.this.f41118cp.setVisibility(8);
                        C9264i c9264i = C9264i.this;
                        c9264i.f41128p.addView(c9264i.m43739vf(view.getContext(), c9262a));
                        C9264i.this.f41128p.setVisibility(0);
                    } else {
                        C9264i c9264i2 = C9264i.this;
                        c9264i2.f41119cz.m44210vf((ViewGroup) c9264i2.f41134tn, false);
                    }
                    C9264i c9264i3 = C9264i.this;
                    c9264i3.f41132s = c9264i3.f41119cz.getDynamicShowType();
                    C9264i.this.f41122gn = true;
                    C9264i.this.m43731gn();
                    C9264i.this.f41120e.setVisibility(8);
                }
            });
        }
        this.f41119cz.setExpressVideoListenerProxy(new InterfaceC7845z() { // from class: com.byazt.nz.i.2
            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30477dt(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: fo */
            public void mo30478fo() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: g */
            public void mo30479g() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: i */
            public void mo30480i() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: i */
            public void mo30481i(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: mj */
            public void mo30482mj() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            public void setPauseFromExpressView(boolean z) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public void mo30484t(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30486vf(float f3) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30489vf(int i, String str) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30490vf(C7088k c7088k) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30491vf(boolean z) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: w */
            public void mo30492w() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: y */
            public void mo30493y() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30488vf(int i) {
                C9264i c9264i = C9264i.this;
                C9263dt c9263dt = c9264i.f41130pw;
                if (c9263dt == null) {
                    return;
                }
                if (i == 2) {
                    c9263dt.m43714mj(true);
                    if (C9264i.this.f41124mg) {
                        C9264i.this.f41136xj.mo30425vf();
                        C9264i.this.m43735r();
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    return;
                }
                c9264i.f41133td.set(false);
                C9264i.this.f41130pw.m43714mj(false);
                if (C9264i.this.f41124mg) {
                    C9264i.this.f41136xj.mo30422a();
                    C9264i.this.m43736s();
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public long mo30485vf() {
                return C9264i.this.f41130pw.mo33219z();
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public int mo30474a() {
                if (C9264i.this.f41135ww.get()) {
                    return 4;
                }
                C9264i c9264i = C9264i.this;
                if (c9264i.f41130pw == null || !c9264i.f41131r) {
                    return 2;
                }
                if (C9264i.this.f41130pw.m34022oi()) {
                    return 5;
                }
                if (C9264i.this.f41130pw.mo34005cp()) {
                    return 1;
                }
                if (C9264i.this.f41130pw.m34026sh()) {
                    return 2;
                }
                C9264i.this.f41130pw.m43713e();
                return 3;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public int mo30483t() {
                C9263dt c9263dt = C9264i.this.f41130pw;
                if (c9263dt == null) {
                    return 0;
                }
                return (int) (c9263dt.mo33219z() / 1000);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30487vf(float f3, float f4, float f5, float f6, int i) {
                C9264i.this.m43740vf(f3, f4, f5, f6, i);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30476dt() {
                C9264i.this.f41133td.set(true);
                if (C9264i.this.f41124mg) {
                    C9264i.this.f41136xj.mo30425vf();
                    C9264i.this.f41126n.m43697a(false);
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public void mo30475a(int i) {
                C9264i.this.f41136xj.mo30426vf(i);
            }
        });
        this.f41119cz.setOnVideoSizeChangeListener(new FullRewardExpressView.InterfaceC9350vf() { // from class: com.byazt.nz.i.3
            @Override // com.byazt.oqi.FullRewardExpressView.InterfaceC9350vf
            /* JADX INFO: renamed from: vf */
            public void mo43746vf(int i) {
                C9264i.this.f41125mp = i;
            }
        });
        this.f41118cp.addView(this.f41119cz);
        C9263dt c9263dt = new C9263dt(this.f41123jq.getContext(), this.f41117c, c9262a.m43705vf());
        this.f41130pw = c9263dt;
        this.f41119cz.setVideoController(c9263dt);
        c9262a.m43707vf(this.f41117c, this.f41127ot, this.f41119cz);
        this.f41130pw.m34033vf(new a(c9262a.m43701i(), C7086jr.m28090t(this.f41126n.m43705vf()), new a.vf() { // from class: com.byazt.nz.i.4
            @Override // com.byazt.p557nz.C9264i.a.vf
            /* JADX INFO: renamed from: vf */
            public void mo43749vf(boolean z) {
                C9264i.this.m43720dt(z);
            }

            @Override // com.byazt.p557nz.C9264i.a.vf
            /* JADX INFO: renamed from: vf */
            public void mo43747vf() {
                C9264i.this.f41136xj.mo30423dt();
            }

            @Override // com.byazt.p557nz.C9264i.a.vf
            /* JADX INFO: renamed from: vf */
            public void mo43748vf(long j, long j2) {
                C9264i.this.f41136xj.mo30427vf(j, j2);
            }
        }, this.f41121fj));
        this.f41130pw.mo33175a(this.f41126n.m43712z());
        this.f41119cz.m34434cz();
    }

    /* JADX INFO: renamed from: vf */
    public View m43739vf(Context context, C9262a c9262a) {
        String strM28526yr;
        String strValueOf;
        View viewM38702h = C8460w.m38702h(context);
        RelativeLayout relativeLayout = (RelativeLayout) viewM38702h.findViewById(2114387649);
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView) viewM38702h.findViewById(2114387793);
        TextView textView = (TextView) viewM38702h.findViewById(2114387875);
        TextView textView2 = (TextView) viewM38702h.findViewById(2114387630);
        TextView textView3 = (TextView) viewM38702h.findViewById(2114387830);
        TTRatingBar tTRatingBar = (TTRatingBar) viewM38702h.findViewById(2114387609);
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            tTRatingBar.setStarFillNum(4);
            tTRatingBar.setStarImageWidth(C11112ab.m54256t(context, 15.0f));
            tTRatingBar.setStarImageHeight(C11112ab.m54256t(context, 14.0f));
            tTRatingBar.setStarImagePadding(C11112ab.m54256t(context, 4.0f));
            tTRatingBar.m38338vf();
        }
        if (tTRoundRectImageView != null) {
            C7109r c7109rM28385su = c9262a.m43705vf().m28385su();
            if (c7109rM28385su != null && !TextUtils.isEmpty(c7109rM28385su.m28759vf())) {
                C8661a.m40082vf(c7109rM28385su).mo35633to(tTRoundRectImageView);
            } else {
                C8819lg.m41042vf(context, "tt_ad_logo_small", (ImageView) tTRoundRectImageView, 320);
            }
        }
        if (textView != null) {
            if (c9262a.m43705vf().mo28284lg() != null && !TextUtils.isEmpty(c9262a.m43705vf().mo28284lg().m28041t())) {
                textView.setText(c9262a.m43705vf().mo28284lg().m28041t());
            } else {
                textView.setText(c9262a.m43705vf().mo28422v_());
            }
        }
        if (textView2 != null) {
            int iM28047w = c9262a.m43705vf().mo28284lg() != null ? c9262a.m43705vf().mo28284lg().m28047w() : 6870;
            if (iM28047w > 10000) {
                strValueOf = (iM28047w / 10000) + "万";
            } else {
                strValueOf = String.valueOf(iM28047w);
            }
            textView2.setText(String.format("%1$s个评分", strValueOf));
        }
        if (textView3 != null) {
            if (TextUtils.isEmpty(c9262a.m43705vf().m28526yr())) {
                if (c9262a.m43705vf().mo28209g() == 4) {
                    strM28526yr = "立即下载";
                } else {
                    strM28526yr = "查看详情";
                }
            } else {
                strM28526yr = c9262a.m43705vf().m28526yr();
            }
            textView3.setText(strM28526yr);
        }
        C11112ab.m54272vf((View) relativeLayout, (View.OnClickListener) c9262a.m43704t(), "reward_draw_listener");
        return viewM38702h;
    }

    /* JADX INFO: renamed from: mp */
    private void m43721mp() {
        FullRewardExpressView fullRewardExpressView = this.f41119cz;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.mo34384l();
        }
        this.f41125mp = Integer.MAX_VALUE;
        this.f41122gn = false;
        this.f41124mg = false;
        this.f41131r = false;
        this.f41117c.removeAllViews();
        this.f41127ot.removeAllViews();
        this.f41118cp.removeAllViews();
        this.f41128p.removeAllViews();
        this.f41135ww.set(false);
        this.f41133td.set(false);
        this.f41134tn.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        C9263dt c9263dt = this.f41130pw;
        if (c9263dt != null) {
            c9263dt.mo34011fo();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43728a(boolean z) {
        if (this.f41124mg == z) {
            return;
        }
        this.f41124mg = z;
        if (z) {
            m43731gn();
            return;
        }
        m43735r();
        C11112ab.m54270vf((View) this.f41129po, 8);
        this.f41116ab.cancel();
    }

    /* JADX INFO: renamed from: td */
    public void m43738td() {
        if (this.f41116ab.isStarted() && this.f41116ab.isRunning()) {
            this.f41116ab.pause();
        }
    }

    /* JADX INFO: renamed from: yz */
    public void m43745yz() {
        if (this.f41116ab.isStarted() && this.f41116ab.isPaused()) {
            this.f41116ab.resume();
        }
    }

    /* JADX INFO: renamed from: mg */
    public void m43732mg() {
        if (this.f41116ab.isStarted() && this.f41116ab.isRunning()) {
            this.f41116ab.cancel();
        }
    }

    /* JADX INFO: renamed from: gn */
    public void m43731gn() {
        if (this.f41130pw != null && this.f41124mg && this.f41122gn) {
            this.f41126n.m43700g();
            this.f41119cz.m34436lg();
            if (this.f41131r && this.f41130pw.m43713e()) {
                m43737t(this.f41126n.m43710w());
                m43736s();
            } else {
                this.f41131r = true;
                this.f41121fj.sendEmptyMessageDelayed(101, 5000L);
                this.f41126n.mo43708vf(this.f41119cz);
                this.f41130pw.mo34044vf(this.f41126n.mo43699fo());
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public long m43733n() {
        C9262a c9262a = this.f41126n;
        if (c9262a == null) {
            return -1L;
        }
        return c9262a.m43712z();
    }

    /* JADX INFO: renamed from: r */
    public void m43735r() {
        C9263dt c9263dt = this.f41130pw;
        if (c9263dt != null) {
            c9263dt.mo34045w();
        }
    }

    /* JADX INFO: renamed from: s */
    public void m43736s() {
        C9263dt c9263dt = this.f41130pw;
        if (c9263dt != null) {
            c9263dt.mo34047y();
        }
    }

    /* JADX INFO: renamed from: xj */
    public void m43744xj() {
        FullRewardExpressView fullRewardExpressView = this.f41119cz;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.mo34384l();
        }
        C9263dt c9263dt = this.f41130pw;
        if (c9263dt != null) {
            c9263dt.mo34012g();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m43737t(boolean z) {
        C9263dt c9263dt = this.f41130pw;
        if (c9263dt != null) {
            c9263dt.mo33180a(z);
        }
    }

    /* JADX INFO: renamed from: fj */
    public InterfaceC8551t m43730fj() {
        return this.f41130pw;
    }

    /* JADX INFO: renamed from: po */
    public boolean m43734po() {
        C9263dt c9263dt = this.f41130pw;
        if (c9263dt == null) {
            return false;
        }
        return c9263dt.m43715pw();
    }

    /* JADX INFO: renamed from: ab */
    public boolean m43729ab() {
        return this.f41133td.get();
    }

    /* JADX INFO: renamed from: vf */
    private void m43724vf(Context context) {
        if (this.f41137yz) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.f41129po = linearLayout;
            linearLayout.setClipChildren(false);
            this.f41129po.setGravity(1);
            this.f41129po.setOrientation(1);
            ImageView imageView = new ImageView(context);
            C8819lg.m41042vf(context, "tt_ic_back_light", imageView, 320);
            this.f41129po.addView(imageView, -1, -2);
            ImageView imageView2 = new ImageView(context);
            C8819lg.m41042vf(context, "tt_ic_back_light", imageView2, 320);
            imageView2.setAlpha(0.7f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = C11112ab.m54256t(context, -8.0f);
            this.f41129po.addView(imageView2, layoutParams);
            TextView textView = new TextView(context);
            textView.setGravity(1);
            textView.setTextColor(-1);
            textView.setText("上滑浏览更多内容");
            this.f41129po.addView(textView);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 81;
            layoutParams2.bottomMargin = C11112ab.m54256t(context, 156.0f);
            this.f41123jq.addView(this.f41129po, layoutParams2);
            this.f41123jq.setClipChildren(false);
            this.f41129po.setVisibility(8);
            m43725vf(imageView, imageView2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m43725vf(View view, View view2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new vf());
        objectAnimatorOfFloat.setDuration(1300L);
        objectAnimatorOfFloat.setStartDelay(700L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, C11112ab.m54256t(this.f41123jq.getContext(), -5.0f));
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.2f, 0.0f, -0.3f, 1.0f));
        objectAnimatorOfFloat2.setDuration(1300L);
        objectAnimatorOfFloat2.setStartDelay(700L);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new vf());
        objectAnimatorOfFloat3.setDuration(1300L);
        objectAnimatorOfFloat3.setStartDelay(500L);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        objectAnimatorOfFloat3.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "translationY", C11112ab.m54256t(this.f41123jq.getContext(), -6.0f));
        objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.2f, 0.0f, -0.3f, 1.0f));
        objectAnimatorOfFloat4.setDuration(1300L);
        objectAnimatorOfFloat4.setStartDelay(500L);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setRepeatMode(1);
        this.f41116ab.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2, objectAnimatorOfFloat4);
    }

    /* JADX INFO: renamed from: vf */
    public void m43741vf(View view) {
        C9262a c9262a = this.f41126n;
        if (c9262a == null || c9262a.m43704t() == null) {
            return;
        }
        this.f41126n.m43704t().onClick(view);
    }

    /* JADX INFO: renamed from: vf */
    public void m43740vf(float f, float f2, float f3, float f4, int i) {
        FullRewardExpressView fullRewardExpressView = this.f41119cz;
        if (fullRewardExpressView == null || fullRewardExpressView.getVideoFrameLayout() == null) {
            return;
        }
        int measuredWidth = this.f41119cz.getVideoFrameLayout().getMeasuredWidth();
        int measuredHeight = this.f41119cz.getVideoFrameLayout().getMeasuredHeight();
        if (this.f41130pw.m34004bp()) {
            this.f41119cz.getVideoFrameLayout().animate().translationY(-(measuredHeight * (1.0f - f2))).setDuration(i).start();
        } else {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f, 1.0f, f2, measuredWidth * f3, measuredHeight * f4);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setDuration(i);
            this.f41119cz.getVideoFrameLayout().startAnimation(scaleAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m43720dt(boolean z) {
        if (this.f41124mg) {
            if (this.f41125mp > C11112ab.m54244i(this.f45280vf.getContext()) * 0.7f) {
                C11112ab.m54270vf((View) this.f41129po, 0);
                this.f41116ab.start();
            }
            if (!z || this.f41135ww.get()) {
                return;
            }
            this.f41135ww.set(true);
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what != 101) {
            return;
        }
        m43720dt(true);
        C9262a c9262a = this.f41126n;
        if (c9262a != null) {
            c9262a.m43703mj();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43742vf(C7294t.vf vfVar) {
        C9263dt c9263dt;
        this.f41136xj = vfVar;
        if (vfVar == null || (c9263dt = this.f41130pw) == null) {
            return;
        }
        c9263dt.mo34003a(vfVar.mo30424t());
    }

    /* JADX INFO: renamed from: com.byazt.nz.i$a */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 842})
    public static class a implements AbstractC7748vf.vf {

        /* JADX INFO: renamed from: a */
        public final vf f41143a;

        /* JADX INFO: renamed from: dt */
        public final int f41144dt;

        /* JADX INFO: renamed from: i */
        public final HandlerC8813gn f41145i;

        /* JADX INFO: renamed from: t */
        public boolean f41146t = false;

        /* JADX INFO: renamed from: vf */
        public final AbstractC7748vf.vf f41147vf;

        /* JADX INFO: renamed from: com.byazt.nz.i$a$vf */
        public interface vf {
            /* JADX INFO: renamed from: vf */
            void mo43747vf();

            /* JADX INFO: renamed from: vf */
            void mo43748vf(long j, long j2);

            /* JADX INFO: renamed from: vf */
            void mo43749vf(boolean z);
        }

        public a(AbstractC7748vf.vf vfVar, int i, vf vfVar2, HandlerC8813gn handlerC8813gn) {
            this.f41147vf = vfVar;
            this.f41143a = vfVar2;
            this.f41144dt = i;
            this.f41145i = handlerC8813gn;
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo34051vf() {
            this.f41146t = false;
            AbstractC7748vf.vf vfVar = this.f41147vf;
            if (vfVar != null) {
                vfVar.mo34051vf();
            }
            vf vfVar2 = this.f41143a;
            if (vfVar2 != null) {
                vfVar2.mo43747vf();
            }
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo34052vf(int i, String str) {
            m43750vf(true);
            this.f41146t = false;
            AbstractC7748vf.vf vfVar = this.f41147vf;
            if (vfVar != null) {
                vfVar.mo34052vf(i, str);
            }
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: a */
        public void mo34049a() {
            m43750vf(true);
            AbstractC7748vf.vf vfVar = this.f41147vf;
            if (vfVar != null) {
                vfVar.mo34049a();
            }
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo34053vf(long j, long j2) {
            this.f41145i.removeMessages(101);
            if (j2 > 20000 && j > Math.min(((long) this.f41144dt) * 1000, j2) * 0.75f) {
                m43750vf(false);
                this.f41146t = true;
            }
            AbstractC7748vf.vf vfVar = this.f41147vf;
            if (vfVar != null) {
                vfVar.mo34053vf(j, j2);
            }
            vf vfVar2 = this.f41143a;
            if (vfVar2 != null) {
                vfVar2.mo43748vf(j, j2);
            }
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: t */
        public void mo34050t() {
            AbstractC7748vf.vf vfVar = this.f41147vf;
            if (vfVar != null) {
                vfVar.mo34050t();
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m43750vf(boolean z) {
            vf vfVar;
            if (this.f41146t || (vfVar = this.f41143a) == null) {
                return;
            }
            vfVar.mo43749vf(z);
        }
    }
}
