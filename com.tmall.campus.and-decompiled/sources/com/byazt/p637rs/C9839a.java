package com.byazt.p637rs;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.ckr.C7389w;
import com.byazt.dif.C7517a;
import com.byazt.dif.C7518t;
import com.byazt.kur.C8707vf;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7110s;
import com.byazt.p271az.C7116u;
import com.byazt.p364fe.C7762a;
import com.byazt.p487kp.RewardFullBaseLayout;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9416vf;
import com.byazt.p637rs.InterfaceC9842vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p699ui.C10219vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rs.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 875, 63})
public class C9839a implements InterfaceC9842vf {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9842vf.vf f44150a;

    /* JADX INFO: renamed from: c */
    public TranslateAnimation f44151c;

    /* JADX INFO: renamed from: cz */
    public SmallSlideView f44153cz;

    /* JADX INFO: renamed from: fo */
    public int f44155fo;

    /* JADX INFO: renamed from: g */
    public int f44156g;

    /* JADX INFO: renamed from: h */
    public int f44157h;

    /* JADX INFO: renamed from: i */
    public TextView f44158i;

    /* JADX INFO: renamed from: jq */
    public LinearLayout f44159jq;

    /* JADX INFO: renamed from: ju */
    public TextView f44160ju;

    /* JADX INFO: renamed from: l */
    public TextView f44161l;

    /* JADX INFO: renamed from: lg */
    public LinearLayout f44162lg;

    /* JADX INFO: renamed from: mj */
    public int f44163mj;

    /* JADX INFO: renamed from: qa */
    public boolean f44166qa;

    /* JADX INFO: renamed from: t */
    public C9841t f44167t;

    /* JADX INFO: renamed from: tn */
    public LinearLayout f44168tn;

    /* JADX INFO: renamed from: w */
    public int f44170w;

    /* JADX INFO: renamed from: y */
    public int f44171y;

    /* JADX INFO: renamed from: z */
    public int f44172z;

    /* JADX INFO: renamed from: vf */
    public final AtomicBoolean f44169vf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public boolean f44154dt = true;

    /* JADX INFO: renamed from: ot */
    public boolean f44164ot = false;

    /* JADX INFO: renamed from: cp */
    public boolean f44152cp = false;

    /* JADX INFO: renamed from: p */
    public boolean f44165p = false;

    public C9839a(InterfaceC9842vf.vf vfVar) {
        this.f44150a = vfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        r2.remove(r0);
        r3.m28190f(r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        r1 = r3;
     */
    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo47287vf(C9841t c9841t, int i, C9840dt c9840dt) {
        C7088k c7088k = null;
        try {
            JSONArray jSONArray = new JSONArray(this.f44150a.mo35967t().m28501xc());
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray.length()) {
                    break;
                }
                C7088k c7088kM44827vf = C9416vf.m44827vf(jSONArray.getJSONObject(i2));
                if (m47272vf(c7088kM44827vf, i)) {
                    try {
                        break;
                    } catch (JSONException e) {
                        e = e;
                        c7088k = c7088kM44827vf;
                        C8826qa.m41139vf(e);
                    }
                } else {
                    i2++;
                }
            }
        } catch (JSONException e2) {
            e = e2;
        }
        if (c7088k != null) {
            if (i == 1 && c9840dt != null && c9840dt.f44184vf) {
                if (this.f44152cp) {
                    return;
                }
                this.f44150a.mo35970vf(i, c9840dt.f44181a);
                return;
            }
            if (i == 2 && c9840dt != null && c9840dt.f44184vf) {
                if (this.f44165p) {
                    return;
                }
                this.f44150a.mo35970vf(i, c9840dt.f44181a);
                return;
            }
            if (i == 3 && c9840dt != null && c9840dt.f44184vf) {
                if (this.f44164ot) {
                    return;
                }
                this.f44150a.mo35970vf(i, c9840dt.f44181a);
                return;
            }
            C7762a c7762aM49885vf = C10219vf.m49880vf().m49885vf(c7088k, C11136po.m54554vf(c7088k, ""));
            if (this.f44150a.mo35961a()) {
                C7518t c7518t = new C7518t(C9390c.getContext(), c7088k, c7762aM49885vf);
                c7518t.setInsertAdBundle(c9841t);
                c7518t.showRewardVideoAd(this.f44150a.getActivity());
            } else {
                C7517a c7517a = new C7517a(C9390c.getContext(), c7088k, c7762aM49885vf);
                c7517a.setInsertAdBundle(c9841t);
                c7517a.showFullScreenVideoAd(this.f44150a.getActivity());
            }
            this.f44169vf.set(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m47272vf(C7088k c7088k, int i) {
        if (i != 1) {
            return i != 2 ? i == 3 && C7110s.m28769a(c7088k, true) : C7110s.m28794vf(c7088k, true);
        }
        return C7110s.m28796vf(this.f44150a.mo35961a(), c7088k, true);
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: vf */
    public void mo47286vf(C9841t c9841t) {
        this.f44167t = c9841t;
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: vf */
    public int mo47282vf() {
        C9841t c9841t = this.f44167t;
        if (c9841t != null) {
            return Math.max(0, c9841t.m47292a() - this.f44167t.m47298t());
        }
        return 0;
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: vf */
    public void mo47288vf(boolean z) {
        this.f44154dt = z;
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: a */
    public int mo47275a() {
        C9841t c9841t = this.f44167t;
        if (c9841t != null) {
            return c9841t.m47297mj();
        }
        return 0;
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: vf */
    public int mo47283vf(int i, boolean z) {
        if (!this.f44154dt || mo47289vf(i)) {
            return 0;
        }
        if (i == 1) {
            if (C7110s.m28787vf(this.f44150a.mo35967t()) != 1) {
                return 0;
            }
            if (!z) {
                if (!C7110s.m28797vf(this.f44150a.mo35961a(), mo47277dt() ? this.f44150a.mo35962dt() : C7088k.m28108t(this.f44150a.mo35967t()), this.f44150a.mo35965i())) {
                    return 0;
                }
            }
            return i;
        }
        if (i == 2) {
            if (C7110s.m28765a(this.f44150a.mo35967t()) != 1) {
                return 0;
            }
            if (!z && this.f44150a.mo35966mj() && C7110s.m28780ju() == 0) {
                return 0;
            }
            if (C7110s.m28780ju() == 1) {
                if (this.f44166qa) {
                    return 0;
                }
                if (this.f44150a.mo35964g()) {
                    if (this.f44150a.mo35972y()) {
                        return i;
                    }
                    return 0;
                }
            }
            if (z || C7110s.m28793vf(this.f44150a.mo35965i(), this.f44150a.mo35967t(), this.f44150a.mo35961a())) {
                return i;
            }
            return 0;
        }
        if (i != 3 || C7110s.m28784t(this.f44150a.mo35967t()) != 1 || this.f44150a.mo35972y()) {
            return 0;
        }
        if (z || C7110s.m28792vf(this.f44150a.mo35965i(), this.f44150a.mo35967t())) {
            return i;
        }
        return 0;
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: vf */
    public boolean mo47289vf(int i) {
        if (this.f44150a.mo35964g()) {
            return C7116u.m28904yz(this.f44150a.mo35967t()) == C7389w.f31116i || (C7116u.m28904yz(this.f44150a.mo35967t()) == C7389w.f31119w && !this.f44150a.mo35972y());
        }
        return false;
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: vf */
    public void mo47285vf(FrameLayout frameLayout) {
        if (frameLayout == null) {
            return;
        }
        if (this.f44158i == null) {
            this.f44158i = C11112ab.m54243h(this.f44150a.getActivity());
        }
        if (this.f44158i.getParent() != null) {
            ((ViewGroup) this.f44158i.getParent()).removeView(this.f44158i);
        }
        this.f44170w = C7110s.m28800y() * 2;
        frameLayout.addView(this.f44158i);
        m47291y();
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: vf */
    public void mo47284vf(int i, int i2, int i3) {
        if (i == -1 || i == 1 || i == 2) {
            m47262a(i, i2, i3);
        } else {
            if (i != 3) {
                return;
            }
            m47265fo();
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m47265fo() {
        String str;
        this.f44163mj = this.f44150a.mo35965i() + (C7110s.m28776g() / 1000);
        this.f44159jq = new LinearLayout(this.f44150a.getActivity());
        int iM54256t = C11112ab.m54256t(this.f44150a.getActivity(), 10.0f);
        this.f44159jq.setPadding(iM54256t, iM54256t, iM54256t, iM54256t);
        this.f44159jq.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#242424"));
        gradientDrawable.setCornerRadius(C8707vf.m40352a().mo34860vf(this.f44150a.getActivity(), 12.0f));
        this.f44159jq.setBackground(gradientDrawable);
        this.f44153cz = new SmallSlideView(this.f44150a.getActivity());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C11112ab.m54256t(this.f44150a.getActivity(), 80.0f), C11112ab.m54256t(this.f44150a.getActivity(), 80.0f));
        layoutParams.gravity = 17;
        this.f44159jq.addView(this.f44153cz, layoutParams);
        TextView textView = new TextView(this.f44150a.getActivity());
        if (C7110s.m28775fo() > 0) {
            str = "上滑继续观看\n提前" + C7110s.m28775fo() + "秒领奖";
        } else {
            str = "上滑继续观看\n才能领奖哦";
        }
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setTextSize(2, 18.0f);
        this.f44159jq.addView(textView);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C11112ab.m54256t(this.f44150a.getActivity(), 160.0f), C11112ab.m54256t(this.f44150a.getActivity(), 160.0f));
        layoutParams2.gravity = 17;
        this.f44150a.mo35968vf().addView(this.f44159jq, layoutParams2);
        this.f44168tn = new LinearLayout(this.f44150a.getActivity());
        ImageView imageView = new ImageView(this.f44150a.getActivity());
        C8819lg.m41042vf((Context) this.f44150a.getActivity(), "tt_ic_back_light", imageView, 320);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = C11112ab.m54256t(this.f44150a.getActivity(), 10.0f);
        layoutParams3.bottomMargin = C11112ab.m54256t(this.f44150a.getActivity(), 10.0f);
        this.f44168tn.addView(imageView, layoutParams3);
        this.f44150a.mo35968vf().getSceneFrameContainer().setClipChildren(false);
        this.f44168tn.setVisibility(4);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.gravity = 80;
        this.f44150a.mo35968vf().getSceneFrameContainer().addView(this.f44168tn, layoutParams4);
        this.f44164ot = true;
        this.f44168tn.post(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.byazt.rs.a$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 875, 125})
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C9839a.this.f44150a.mo35968vf().m40123vf(new RewardFullBaseLayout.InterfaceC8672vf() { // from class: com.byazt.rs.a.1.1
                @Override // com.byazt.p487kp.RewardFullBaseLayout.InterfaceC8672vf
                /* JADX INFO: renamed from: vf */
                public void mo40124vf() {
                    C9840dt c9840dt = new C9840dt();
                    c9840dt.f44184vf = false;
                    c9840dt.f44183t = true;
                    c9840dt.f44182dt = true;
                    C9839a.this.f44150a.mo35968vf().m40118vf();
                    C9839a.this.f44150a.getActivity().m35937vf(3, c9840dt);
                }
            });
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) C9839a.this.f44168tn.getLayoutParams();
            layoutParams.bottomMargin = -C9839a.this.f44168tn.getMeasuredHeight();
            C9839a.this.f44168tn.setLayoutParams(layoutParams);
            C9839a.this.f44168tn.setVisibility(0);
            C9839a.this.f44151c = new TranslateAnimation(0.0f, 0.0f, 0.0f, -C9839a.this.f44168tn.getMeasuredHeight());
            C9839a.this.f44151c.setDuration(300L);
            C9839a.this.f44151c.setRepeatCount(3);
            C9839a.this.f44151c.setRepeatMode(2);
            C9839a.this.f44151c.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.rs.a.1.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    C9839a.this.f44153cz.m47259vf();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (C9839a.this.f44164ot) {
                        C9839a.this.f44168tn.postDelayed(new Runnable() { // from class: com.byazt.rs.a.1.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (C9839a.this.f44164ot && C9839a.this.f44151c != null) {
                                    C9839a.this.f44150a.mo35968vf().getSceneFrameContainer().startAnimation(C9839a.this.f44151c);
                                }
                            }
                        }, 2000L);
                    }
                }
            });
            if (C9839a.this.f44151c != null) {
                C9839a.this.f44150a.mo35968vf().getSceneFrameContainer().startAnimation(C9839a.this.f44151c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47262a(final int i, int i2, int i3) {
        if (i == 1) {
            this.f44171y = i2;
        } else if (i == 2) {
            i2++;
            this.f44156g = i2;
        } else if (i == -1) {
            this.f44155fo = i2;
            if (i3 > 0) {
                this.f44172z = i3;
                return;
            }
            this.f44172z = 0;
        } else {
            i2 = 0;
        }
        LinearLayout linearLayout = this.f44162lg;
        if (linearLayout == null) {
            LinearLayout linearLayout2 = new LinearLayout(this.f44150a.getActivity());
            this.f44162lg = linearLayout2;
            linearLayout2.setBackgroundColor(Color.parseColor("#80161823"));
            this.f44162lg.setOrientation(0);
            this.f44162lg.setGravity(16);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            ((ViewGroup) this.f44150a.getActivity().getWindow().getDecorView()).addView(this.f44162lg, layoutParams);
        } else {
            linearLayout.removeAllViews();
        }
        TextView textView = new TextView(this.f44150a.getActivity());
        this.f44161l = textView;
        textView.setTextColor(Color.parseColor("#FFBA33"));
        this.f44161l.setText(String.valueOf(i2));
        TextView textView2 = this.f44161l;
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        this.f44161l.setTextSize(2, 14.0f);
        this.f44162lg.addView(this.f44161l);
        TextView textView3 = new TextView(this.f44150a.getActivity());
        this.f44160ju = textView3;
        textView3.setTextColor(-1);
        this.f44160ju.setTypeface(typeface);
        this.f44160ju.setSingleLine();
        this.f44160ju.setEllipsize(TextUtils.TruncateAt.END);
        this.f44160ju.setText(C7110s.m28799w(this.f44150a.mo35967t()));
        this.f44160ju.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.setMargins(C11112ab.m54256t(this.f44150a.getActivity(), 4.0f), 0, 0, 0);
        layoutParams2.weight = 1.0f;
        this.f44162lg.addView(this.f44160ju, layoutParams2);
        TextView textView4 = new TextView(this.f44150a.getActivity());
        textView4.setText("取消");
        textView4.setTypeface(typeface);
        textView4.setTextSize(2, 13.0f);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.rs.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i4 = i;
                C9839a.this.f44166qa = true;
                int i5 = i;
                if (i5 == 1) {
                    C9839a.this.f44171y = 0;
                } else if (i5 == 2) {
                    C9839a.this.f44156g = 0;
                    C9839a.this.f44157h = 0;
                } else if (i5 == -1) {
                    C9839a.this.f44155fo = 0;
                    i4 = 2;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", i4);
                } catch (JSONException unused) {
                }
                C10944h.m53426vf().m53475vf(C9839a.this.f44150a.mo35967t(), "stats_switch_tip_cancel", jSONObject);
                C9839a.this.mo47290w();
                C9839a.this.f44150a.mo35963fo();
            }
        });
        this.f44162lg.addView(textView4);
        this.f44162lg.setPadding(C11112ab.m54256t(this.f44150a.getActivity(), 20.0f), C11112ab.m54256t(this.f44150a.getActivity(), 16.0f), C11112ab.m54256t(this.f44150a.getActivity(), 20.0f), C11112ab.m54250lg(this.f44150a.getActivity()));
        this.f44162lg.setClickable(false);
        if (i == 1) {
            this.f44152cp = true;
        } else if (i == 2) {
            this.f44165p = true;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, C11112ab.m54256t(this.f44150a.getActivity(), 100.0f), 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        this.f44162lg.startAnimation(translateAnimation);
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: t */
    public void mo47281t() {
        if (C7110s.m28780ju() == 1 && this.f44165p && this.f44161l != null && this.f44160ju != null && !TextUtils.isEmpty(C7110s.m28801z())) {
            this.f44161l.setText("");
            this.f44160ju.setText(C7110s.m28801z());
            int iM28781l = C7110s.m28781l();
            this.f44157h = iM28781l;
            if (iM28781l == 0) {
                this.f44156g = 0;
                mo47290w();
            }
        }
        if (this.f44164ot && mo47289vf(3)) {
            SmallSlideView smallSlideView = this.f44153cz;
            if (smallSlideView != null) {
                smallSlideView.m47258a();
            }
            TranslateAnimation translateAnimation = this.f44151c;
            if (translateAnimation != null) {
                translateAnimation.cancel();
            }
            LinearLayout linearLayout = this.f44159jq;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                this.f44150a.mo35968vf().removeView(this.f44159jq);
            }
            LinearLayout linearLayout2 = this.f44168tn;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
                this.f44150a.mo35968vf().getSceneFrameContainer().removeView(this.f44168tn);
            }
            this.f44150a.mo35968vf().m40118vf();
            this.f44150a.mo35969vf(3);
            this.f44164ot = false;
        }
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: dt */
    public boolean mo47277dt() {
        return this.f44167t != null;
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: i */
    public boolean mo47279i() {
        return this.f44169vf.get();
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: mj */
    public void mo47280mj() {
        int i;
        int i2;
        if (mo47289vf(3)) {
            return;
        }
        if (this.f44163mj > 0 && this.f44150a.mo35965i() >= this.f44163mj) {
            this.f44163mj = 0;
            C9840dt c9840dt = new C9840dt();
            c9840dt.f44184vf = false;
            c9840dt.f44183t = false;
            c9840dt.f44182dt = true;
            this.f44150a.getActivity().m35937vf(3, c9840dt);
        }
        if (this.f44161l != null && (i2 = this.f44171y) > 0) {
            this.f44171y = Math.max(0, i2 - 1);
            TextView textView = this.f44161l;
            StringBuilder sb = new StringBuilder();
            sb.append(this.f44171y);
            textView.setText(sb.toString());
            if (this.f44171y == 0) {
                C9840dt c9840dt2 = new C9840dt();
                c9840dt2.f44184vf = false;
                c9840dt2.f44183t = false;
                c9840dt2.f44182dt = true;
                this.f44150a.getActivity().m35937vf(1, c9840dt2);
                mo47290w();
            }
        }
        if (this.f44161l != null) {
            if (C7110s.m28780ju() == 1 && C7110s.m28787vf(this.f44150a.mo35967t()) != 1 && !this.f44166qa && this.f44150a.mo35964g() && this.f44150a.mo35972y()) {
                C9840dt c9840dt3 = new C9840dt();
                c9840dt3.f44184vf = false;
                c9840dt3.f44183t = false;
                c9840dt3.f44182dt = true;
                this.f44150a.getActivity().m35937vf(2, c9840dt3);
            }
            if (this.f44156g > 0 || this.f44157h > 0) {
                if (C7110s.m28780ju() == 1) {
                    if (this.f44150a.mo35964g()) {
                        int iMax = Math.max(0, this.f44157h - 1);
                        this.f44157h = iMax;
                        if (iMax == 0) {
                            mo47290w();
                        }
                    } else {
                        this.f44156g = Math.max(0, this.f44156g - 1);
                        TextView textView2 = this.f44161l;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.f44156g);
                        textView2.setText(sb2.toString());
                        if (this.f44156g == 0) {
                            C9840dt c9840dt4 = new C9840dt();
                            c9840dt4.f44184vf = false;
                            c9840dt4.f44183t = false;
                            c9840dt4.f44182dt = true;
                            this.f44150a.getActivity().m35937vf(2, c9840dt4);
                            mo47290w();
                        }
                    }
                } else {
                    this.f44156g = Math.max(0, this.f44156g - 1);
                    TextView textView3 = this.f44161l;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(this.f44156g);
                    textView3.setText(sb3.toString());
                    if (this.f44156g == 0) {
                        C9840dt c9840dt5 = new C9840dt();
                        c9840dt5.f44184vf = false;
                        c9840dt5.f44183t = false;
                        c9840dt5.f44182dt = true;
                        this.f44150a.getActivity().m35937vf(2, c9840dt5);
                        mo47290w();
                    }
                }
            }
        }
        int i3 = this.f44172z;
        if (i3 > 0) {
            int iMax2 = Math.max(0, i3 - 1);
            this.f44172z = iMax2;
            if (iMax2 == 0) {
                this.f44150a.mo35970vf(-1, this.f44155fo);
                return;
            }
            return;
        }
        if (this.f44161l == null || (i = this.f44155fo) <= 0) {
            return;
        }
        this.f44155fo = Math.max(0, i - 1);
        TextView textView4 = this.f44161l;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f44155fo);
        textView4.setText(sb4.toString());
        if (this.f44155fo == 0) {
            mo47290w();
            this.f44161l = null;
            this.f44150a.mo35973z();
        }
    }

    /* JADX INFO: renamed from: y */
    public void m47291y() {
        int iMo35971w = this.f44150a.mo35971w();
        String strConcat = "继续看" + iMo35971w + "秒可领取奖励";
        C9841t c9841t = this.f44167t;
        if (c9841t != null) {
            if (c9841t.m47298t() > 0) {
                if (iMo35971w <= 0) {
                    strConcat = "成功加速" + this.f44167t.m47298t() + "秒，奖励已下发";
                } else {
                    strConcat = "加速成功！".concat(String.valueOf(strConcat));
                }
            } else if (iMo35971w <= 0) {
                m47278g();
                return;
            }
        }
        TextView textView = this.f44158i;
        if (textView != null) {
            textView.setText(strConcat);
        }
        int i = this.f44170w;
        if (i <= 0) {
            m47278g();
            return;
        }
        this.f44170w = i - 1;
        TextView textView2 = this.f44158i;
        if (textView2 != null) {
            textView2.postDelayed(new Runnable() { // from class: com.byazt.rs.a.3
                @Override // java.lang.Runnable
                public void run() {
                    C9839a.this.m47291y();
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m47278g() {
        TextView textView = this.f44158i;
        if (textView == null || textView.getParent() == null) {
            return;
        }
        ((ViewGroup) this.f44158i.getParent()).removeView(this.f44158i);
        this.f44158i = null;
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: w */
    public void mo47290w() {
        if (this.f44162lg != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.rs.a.4
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    C9839a.this.f44162lg.removeAllViews();
                }
            });
            this.f44162lg.startAnimation(alphaAnimation);
        }
    }

    @Override // com.byazt.p637rs.InterfaceC9842vf
    /* JADX INFO: renamed from: a */
    public void mo47276a(boolean z) {
        this.f44172z = 0;
        if (z) {
            this.f44155fo = 0;
        }
    }
}
