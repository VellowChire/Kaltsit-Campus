package com.byazt.p662ss;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.bfq.InterfaceC7192dt;
import com.byazt.ckr.C7387t;
import com.byazt.ckr.InterfaceC7384a;
import com.byazt.kmn.C8661a;
import com.byazt.lra.C8857vf;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7081h;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p278bf.C7178y;
import com.byazt.p326dk.C7521vf;
import com.byazt.p365ff.C7767a;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p419hr.C8154vf;
import com.byazt.p443ip.C8391vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8571mj;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9416vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p587pl.C9488fo;
import com.byazt.p595pw.C9528a;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p658so.C9957vf;
import com.byazt.p662ss.C10002i;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p797yu.GifView;
import com.byazt.p806zc.C11053t;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11138qa;
import com.byazt.p817zn.C11147xj;
import com.byazt.rok.C9791t;
import com.byazt.rok.C9793w;
import com.byazt.sql.C9990dt;
import com.byazt.sql.C9992vf;
import com.byazt.sql.ViewOnTouchListenerC9991t;
import com.byazt.sto.C10012vf;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.vdc.C10319a;
import com.byazt.ymt.InterfaceC10937vf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ss.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 229, 16})
public abstract class AbstractC10005vf implements InterfaceC7845z, InterfaceC10001dt, InterfaceC10004t, InterfaceC10007y {

    /* JADX INFO: renamed from: a */
    public Context f45002a;

    /* JADX INFO: renamed from: c */
    public vf f45003c;

    /* JADX INFO: renamed from: cz */
    public int f45005cz;

    /* JADX INFO: renamed from: dt */
    public C8571mj f45006dt;

    /* JADX INFO: renamed from: e */
    public C10006w f45007e;

    /* JADX INFO: renamed from: g */
    public List<C9791t> f45009g;

    /* JADX INFO: renamed from: h */
    public JSONObject f45010h;

    /* JADX INFO: renamed from: i */
    public C7088k f45011i;

    /* JADX INFO: renamed from: jq */
    public int f45012jq;

    /* JADX INFO: renamed from: ju */
    public Map<String, Object> f45013ju;

    /* JADX INFO: renamed from: l */
    public String f45014l;

    /* JADX INFO: renamed from: lg */
    public int f45015lg;

    /* JADX INFO: renamed from: mj */
    public AbstractViewOnTouchListenerC8137t<View> f45016mj;

    /* JADX INFO: renamed from: pw */
    public FrameLayout f45019pw;

    /* JADX INFO: renamed from: qa */
    public int f45020qa;

    /* JADX INFO: renamed from: t */
    public ViewGroup f45021t;

    /* JADX INFO: renamed from: tn */
    public InterfaceC10000a f45022tn;

    /* JADX INFO: renamed from: vf */
    public C7521vf f45023vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC10937vf f45024w;

    /* JADX INFO: renamed from: ww */
    public boolean f45025ww;

    /* JADX INFO: renamed from: y */
    public AbstractViewOnTouchListenerC8137t<View> f45026y;

    /* JADX INFO: renamed from: cp */
    public boolean f45004cp = true;

    /* JADX INFO: renamed from: p */
    public boolean f45018p = true;

    /* JADX INFO: renamed from: ot */
    public AtomicInteger f45017ot = new AtomicInteger(2);

    /* JADX INFO: renamed from: fo */
    public AtomicInteger f45008fo = new AtomicInteger();

    /* JADX INFO: renamed from: z */
    public Map<Integer, Boolean> f45027z = new HashMap();

    /* JADX INFO: renamed from: com.byazt.ss.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo40241vf();
    }

    /* JADX INFO: renamed from: z */
    public abstract List<C9791t> mo48228z();

    public AbstractC10005vf(Context context, ViewGroup viewGroup, C8571mj c8571mj, C7088k c7088k, String str, int i) {
        this.f45002a = context;
        this.f45021t = viewGroup;
        this.f45006dt = c8571mj;
        this.f45011i = c7088k;
        this.f45014l = str;
        this.f45023vf = c7088k.m28165dg();
        C10006w c10006w = new C10006w(this.f45002a, this.f45006dt, c7088k, str, i);
        this.f45007e = c10006w;
        c10006w.m48330vf((InterfaceC10001dt) this);
        this.f45007e.m48331vf((InterfaceC10004t) this);
        if (this.f45011i.m28249ir() != null) {
            this.f45007e.m48332vf((InterfaceC10007y) this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48315vf(InterfaceC10937vf interfaceC10937vf) {
        this.f45024w = interfaceC10937vf;
    }

    /* JADX INFO: renamed from: a */
    public void m48307a(boolean z) {
        this.f45025ww = z;
    }

    /* JADX INFO: renamed from: l */
    public void mo48216l() {
        try {
            this.f45009g = mo48228z();
            C10002i.m48295vf(this.f45023vf, new C10002i.vf() { // from class: com.byazt.ss.vf.1
                @Override // com.byazt.p662ss.C10002i.vf
                /* JADX INFO: renamed from: vf */
                public void mo48229vf(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        AbstractC10005vf.this.f45006dt.m39598vf(-1, "template info load fail");
                        InterfaceC10937vf interfaceC10937vf = AbstractC10005vf.this.f45024w;
                        if (interfaceC10937vf != null) {
                            interfaceC10937vf.mo40237vf(-1);
                            return;
                        }
                        return;
                    }
                    AbstractC10005vf abstractC10005vf = AbstractC10005vf.this;
                    abstractC10005vf.m48318vf(jSONObject, abstractC10005vf.f45009g);
                }
            });
        } catch (Exception e) {
            this.f45006dt.m39598vf(-3, e.getMessage());
            InterfaceC10937vf interfaceC10937vf = this.f45024w;
            if (interfaceC10937vf != null) {
                interfaceC10937vf.mo40237vf(-3);
            }
        }
    }

    /* JADX INFO: renamed from: ju */
    public boolean m48309ju() {
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt;
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f45016mj;
        return (abstractViewOnTouchListenerC8137t == null || (abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("interactionWebView")) == 0 || abstractViewOnTouchListenerC8137tM36670dt.m36677g() == null || abstractViewOnTouchListenerC8137tM36670dt.m36677g().getVisibility() != 0) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public void m48318vf(JSONObject jSONObject, List<C9791t> list) {
        this.f45006dt.m39592a();
        this.f45007e.m48328vf((InterfaceC7845z) this);
        this.f45007e.m48333vf(jSONObject, list, new InterfaceC10003mj() { // from class: com.byazt.ss.vf.4
            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39931vf(int i, String str) {
                InterfaceC10937vf interfaceC10937vf = AbstractC10005vf.this.f45024w;
                if (interfaceC10937vf != null) {
                    interfaceC10937vf.mo40237vf(i);
                }
            }

            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39932vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                AbstractC10005vf abstractC10005vf = AbstractC10005vf.this;
                abstractC10005vf.f45016mj = abstractViewOnTouchListenerC8137t;
                abstractC10005vf.f45026y = abstractC10005vf.f45007e.m48327vf();
                AbstractC10005vf.this.f45021t.addView(abstractViewOnTouchListenerC8137t.m36677g(), new FrameLayout.LayoutParams(abstractViewOnTouchListenerC8137t.m36702s(), abstractViewOnTouchListenerC8137t.m36734xj()));
                if (AbstractC10005vf.this.f45025ww) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C11112ab.m54256t(AbstractC10005vf.this.f45002a, 200.0f), C11112ab.m54256t(AbstractC10005vf.this.f45002a, 200.0f));
                    layoutParams.gravity = 17;
                    AbstractC10005vf abstractC10005vf2 = AbstractC10005vf.this;
                    abstractC10005vf2.f45021t.addView(abstractC10005vf2.m48301qa(), layoutParams);
                }
                InterfaceC10937vf interfaceC10937vf = AbstractC10005vf.this.f45024w;
                if (interfaceC10937vf != null) {
                    interfaceC10937vf.mo40238vf(abstractViewOnTouchListenerC8137t.m36677g());
                }
                AbstractC10005vf abstractC10005vf3 = AbstractC10005vf.this;
                C8567dt.m39492vf(abstractC10005vf3.f45011i, abstractC10005vf3.f45014l, "ugeno_coin_eCommerce_page_show_success", (InterfaceC10342vf) null);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m48313vf(InterfaceC10000a interfaceC10000a) {
        this.f45022tn = interfaceC10000a;
        C10006w c10006w = this.f45007e;
        if (c10006w != null) {
            c10006w.m48329vf(interfaceC10000a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: qa */
    public View m48301qa() {
        this.f45019pw = new FrameLayout(this.f45002a);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(18.0f);
        gradientDrawable.setColor(Color.parseColor("#99000000"));
        gradientDrawable.setShape(0);
        this.f45019pw.setBackground(gradientDrawable);
        final GifView gifView = new GifView(this.f45002a);
        C8661a.m40084vf(C7387t.m31143vf("shop_page_guide_gif.gif")).type(3).config(Bitmap.Config.RGB_565).mo35634to(new InterfaceC10782e() { // from class: com.byazt.ss.vf.5
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i, String str, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                Object result = interfaceC10800qa.getResult();
                try {
                    if (result instanceof byte[]) {
                        if (interfaceC10800qa.isGif()) {
                            gifView.m53632vf((byte[]) result, false);
                        } else {
                            gifView.setImageDrawable(C11138qa.m54612vf((byte[]) result, 0));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
        int iM54256t = C11112ab.m54256t(this.f45002a, 120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM54256t, iM54256t);
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = C11112ab.m54256t(this.f45002a, 10.0f);
        gifView.setLayoutParams(layoutParams);
        this.f45019pw.addView(gifView);
        TextView textView = new TextView(this.f45002a);
        textView.setText("需要浏览页面才能领取奖励");
        textView.setTextSize(14.0f);
        textView.setTypeface(Typeface.SERIF, 1);
        textView.setTextColor(Color.parseColor("#ffffff"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = C11112ab.m54256t(this.f45002a, 70.0f);
        textView.setLayoutParams(layoutParams2);
        this.f45019pw.addView(textView);
        this.f45019pw.setOnTouchListener(new ViewOnTouchListenerC9991t(this.f45002a, new ViewOnTouchListenerC9991t.vf() { // from class: com.byazt.ss.vf.6
            @Override // com.byazt.sql.ViewOnTouchListenerC9991t.vf
            /* JADX INFO: renamed from: vf */
            public void mo48235vf() {
                AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = AbstractC10005vf.this.f45026y;
                if ((abstractViewOnTouchListenerC8137t instanceof C9793w) && abstractViewOnTouchListenerC8137t.m36677g() != null) {
                    ((RecyclerView) AbstractC10005vf.this.f45026y.m36677g()).m48408a(1);
                }
                AbstractC10005vf abstractC10005vf = AbstractC10005vf.this;
                abstractC10005vf.m48312vf(abstractC10005vf.f45026y);
                AbstractC10005vf.this.f45019pw.setVisibility(8);
                C8567dt.m39492vf(AbstractC10005vf.this.f45011i, "landingpage", "in_web_click", (InterfaceC10342vf) null);
            }

            @Override // com.byazt.sql.ViewOnTouchListenerC9991t.vf
            /* JADX INFO: renamed from: a */
            public void mo48234a() {
                AbstractC10005vf.this.f45019pw.setVisibility(8);
            }
        }, 200));
        this.f45019pw.postDelayed(new Runnable() { // from class: com.byazt.ss.vf.7
            @Override // java.lang.Runnable
            public void run() {
                AbstractC10005vf.this.f45019pw.setVisibility(8);
            }
        }, C3774b.f5560a);
        return this.f45019pw;
    }

    /* JADX INFO: renamed from: com.byazt.ss.vf$8, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 229, 40})
    public class AnonymousClass8 extends AbstractRunnableC10183mj {

        /* JADX INFO: renamed from: vf */
        public final /* synthetic */ AbstractViewOnTouchListenerC8137t f45047vf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(String str, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
            super(str);
            this.f45047vf = abstractViewOnTouchListenerC8137t;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC10005vf abstractC10005vf = AbstractC10005vf.this;
            C9528a.m45665vf(abstractC10005vf.f45011i, abstractC10005vf.f45010h, new InterfaceC7192dt() { // from class: com.byazt.ss.vf.8.1
                @Override // com.byazt.bfq.InterfaceC7192dt
                /* JADX INFO: renamed from: vf */
                public void mo29481vf(boolean z, List<C7088k> list, boolean z2) {
                    if (list == null || list.size() <= 0) {
                        if (AbstractC10005vf.this.f45017ot.get() <= 0) {
                            vf vfVar = AbstractC10005vf.this.f45003c;
                            if (vfVar != null) {
                                vfVar.mo40241vf();
                                return;
                            }
                            return;
                        }
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        AbstractC10005vf.this.m48312vf(anonymousClass8.f45047vf);
                        AbstractC10005vf.this.f45017ot.decrementAndGet();
                        return;
                    }
                    AbstractC10005vf.this.f45020qa = list.size();
                    AbstractC10005vf.this.f45005cz += list.size();
                    AbstractC10005vf abstractC10005vf2 = AbstractC10005vf.this;
                    abstractC10005vf2.f45012jq = abstractC10005vf2.m48308h();
                    C7088k c7088k = list.get(0);
                    if (c7088k != null) {
                        AbstractC10005vf.this.f45010h = c7088k.m28256jg();
                    }
                    final List<C9791t> listM48310vf = AbstractC10005vf.this.m48310vf(list);
                    C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.ss.vf.8.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = AnonymousClass8.this.f45047vf;
                            if (abstractViewOnTouchListenerC8137t == null || !(abstractViewOnTouchListenerC8137t instanceof C9793w)) {
                                return;
                            }
                            ((C9793w) abstractViewOnTouchListenerC8137t).m47219a(listM48310vf);
                        }
                    });
                }
            }, AbstractC10005vf.this.f45011i.m28208fy());
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48312vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        C10182i.m49719a(new AnonymousClass8("shop_page", abstractViewOnTouchListenerC8137t));
    }

    /* JADX INFO: renamed from: h */
    public int m48308h() {
        int i;
        int i2 = this.f45020qa;
        int i3 = this.f45015lg;
        if (i2 < i3) {
            i = this.f45005cz - i2;
        } else {
            i = this.f45005cz - i3;
        }
        return Math.max(i, 0);
    }

    /* JADX INFO: renamed from: vf */
    public List<C9791t> m48310vf(List<C7088k> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C7088k c7088k : list) {
            C9791t c9791t = new C9791t();
            JSONObject jSONObjectM28288ll = c7088k.m28288ll();
            try {
                jSONObjectM28288ll.put("voice_btn_position", C7115tn.m28848cz(this.f45011i));
            } catch (JSONException unused) {
            }
            c9791t.m47210vf(-2134548432);
            c9791t.m47211vf(jSONObjectM28288ll);
            arrayList.add(c9791t);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m48311vf(final C7088k c7088k, final AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (TextUtils.equals(abstractViewOnTouchListenerC8137t.m36693n(), "mute")) {
            C8138vf c8138vfM36679gn = abstractViewOnTouchListenerC8137t.m36679gn();
            if (c8138vfM36679gn != null) {
                AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt = c8138vfM36679gn.m36670dt("video_" + c7088k.m28539zc());
                if (abstractViewOnTouchListenerC8137tM36670dt instanceof C10319a) {
                    C10319a c10319a = (C10319a) abstractViewOnTouchListenerC8137tM36670dt;
                    if (c10319a.m50425y()) {
                        c10319a.m50416dt(false);
                        if (abstractViewOnTouchListenerC8137t instanceof C7767a) {
                            C8819lg.m41043vf(this.f45002a, "tt_unmute", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.ss.vf.9
                                @Override // com.byazt.p743wj.InterfaceC10458vf
                                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo26956vf(Bitmap bitmap) {
                                    ((C7767a) abstractViewOnTouchListenerC8137t).m34213a(new BitmapDrawable(AbstractC10005vf.this.f45002a.getResources(), bitmap));
                                }
                            }, 320);
                            return;
                        }
                        return;
                    }
                    c10319a.m50416dt(true);
                    if (abstractViewOnTouchListenerC8137t instanceof C7767a) {
                        C8819lg.m41043vf(this.f45002a, "tt_mute", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.ss.vf.10
                            @Override // com.byazt.p743wj.InterfaceC10458vf
                            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo26956vf(Bitmap bitmap) {
                                ((C7767a) abstractViewOnTouchListenerC8137t).m34213a(new BitmapDrawable(AbstractC10005vf.this.f45002a.getResources(), bitmap));
                            }
                        }, 320);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.f45004cp) {
            if (!C9488fo.m45377w(this.f45011i)) {
                m48304vf(this.f45011i, this.f45013ju);
            }
            C8567dt.m39492vf(c7088k, this.f45014l, "ugeno_coin_eCommerce_click_content", (InterfaceC10342vf) null);
            C8567dt.m39492vf(c7088k, this.f45014l, "page_click", (InterfaceC10342vf) null);
            this.f45004cp = false;
        }
        m48297a(c7088k);
        if (this instanceof C9990dt) {
            c7088k.m28534z(1);
            C7088k c7088k2 = this.f45011i;
            if (c7088k2 != null) {
                c7088k.m28470vf(c7088k2.m28165dg());
            }
        }
        if (C11053t.m53965vf((InterfaceC10279g) c7088k, true)) {
            C11053t c11053t = new C11053t(c7088k, c7088k.mo28407tn(), this.f45002a, new HashMap());
            c11053t.m53968vf(new C11053t.a() { // from class: com.byazt.ss.vf.11
                @Override // com.byazt.p806zc.C11053t.a
                /* JADX INFO: renamed from: vf */
                public void mo48319vf() {
                    C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.ss.vf.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C7088k c7088k3 = c7088k;
                            if (c7088k3 == null || c7088k3.mo28407tn() == null) {
                                return;
                            }
                            AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                            C8820mg.m41054vf(AbstractC10005vf.this.f45002a, c7088k.mo28407tn().m28003dt(), 0);
                        }
                    });
                    AbstractC10005vf.this.m48298a(c7088k, abstractViewOnTouchListenerC8137t);
                }

                @Override // com.byazt.p806zc.C11053t.a
                /* JADX INFO: renamed from: vf */
                public void mo48320vf(final String str, final boolean z) {
                    C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.ss.vf.11.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (z && "has_applied".equals(str)) {
                                C8820mg.m41054vf(AbstractC10005vf.this.f45002a, "你已领券，快去直播间下单吧", 0);
                            } else {
                                C8820mg.m41054vf(AbstractC10005vf.this.f45002a, "领券失败", 0);
                            }
                        }
                    });
                    AbstractC10005vf.this.m48298a(c7088k, abstractViewOnTouchListenerC8137t);
                }
            });
            c11053t.m53966vf(new C11053t.vf() { // from class: com.byazt.ss.vf.2
                @Override // com.byazt.p806zc.C11053t.vf
                /* JADX INFO: renamed from: vf */
                public void mo35722vf() {
                }
            });
            return;
        }
        m48298a(c7088k, abstractViewOnTouchListenerC8137t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48298a(C7088k c7088k, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        String strM54473a = C11136po.m54473a(this.f45011i);
        C10012vf c10012vf = new C10012vf(this.f45002a, c7088k, strM54473a, C11136po.m54487dt(strM54473a));
        Map<String, Object> mapM36847i = ((C8154vf) c10012vf.m48344vf(C8154vf.class)).m36847i();
        mapM36847i.put("click_element_type", abstractViewOnTouchListenerC8137t.m36693n());
        Map<String, Object> map = this.f45013ju;
        if (map != null) {
            mapM36847i.putAll(map);
        }
        final String strMo28171dt = c7088k.mo28171dt();
        InterfaceC8941t interfaceC8941tM29414a = C7178y.m29414a(this.f45002a, c7088k, strM54473a);
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48087vf(interfaceC8941tM29414a);
        c10012vf.mo30494vf(null, new C7076fo());
        if (interfaceC8941tM29414a != null) {
            interfaceC8941tM29414a.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.ss.vf.3
                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: vf */
                public void mo29633vf() {
                    C8857vf.m41245vf(strMo28171dt);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: vf */
                public void mo29634vf(long j, long j2, String str, String str2) {
                    C8857vf.m41246vf(strMo28171dt, j, j2);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: a */
                public void mo29631a(long j, long j2, String str, String str2) {
                    C8857vf.m41242a(strMo28171dt, j, j2);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: t */
                public void mo29632t(long j, long j2, String str, String str2) {
                    C8857vf.m41244t(strMo28171dt, j, j2);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: vf */
                public void mo29635vf(long j, String str, String str2) {
                    C8857vf.m41241a(strMo28171dt);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: vf */
                public void mo29636vf(String str, String str2) {
                    C8857vf.m41243t(strMo28171dt);
                }
            });
        }
        Object obj = this.f45002a;
        if (obj instanceof InterfaceC7384a) {
            ((InterfaceC7384a) obj).mo31124vf(2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48297a(C7088k c7088k) {
        C9992vf c9992vfM28290ls;
        JSONObject jSONObjectM48236a;
        C7081h c7081hM28000vf;
        if (c7088k == null || (c9992vfM28290ls = c7088k.m28290ls()) == null || (jSONObjectM48236a = c9992vfM28290ls.m48236a()) == null || (c7081hM28000vf = C7081h.m28000vf(jSONObjectM48236a)) == null) {
            return;
        }
        if (c7081hM28000vf.m28004t() == 0 || c7081hM28000vf.m28004t() == 5) {
            c7088k.m28441vf(c7081hM28000vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48317vf(JSONObject jSONObject) {
        C7088k c7088kM44827vf;
        if (jSONObject == null || (c7088kM44827vf = C9416vf.m44827vf(jSONObject)) == null) {
            return;
        }
        String strM54473a = C11136po.m54473a(this.f45011i);
        HashMap map = new HashMap();
        map.put("is_slide", this.f45008fo);
        C8567dt.m39500vf(c7088kM44827vf, strM54473a, map, (Double) null);
        C8391vf.m38418vf().m38421dt();
        C7088k c7088k = this.f45011i;
        C11147xj.m54692vf(c7088k != null ? c7088k.m28315n() : 0);
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (this.f45018p && this.f45008fo.get() == 0) {
                return;
            }
            jSONObject2.put("is_slide", this.f45008fo);
            jSONObject2.put("timestamp", System.currentTimeMillis());
            C8567dt.m39497vf(c7088kM44827vf, strM54473a, "is_slide", jSONObject2, (InterfaceC10342vf) null);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48316vf(Map<String, Object> map) {
        this.f45013ju = map;
    }

    @Override // com.byazt.p662ss.InterfaceC10007y
    /* JADX INFO: renamed from: a */
    public void mo48306a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        C7088k c7088k = this.f45011i;
        if (c7088k == null || c7088k.m28249ir() == null) {
            return;
        }
        abstractViewOnTouchListenerC8137t.m36660a(0);
    }

    /* JADX INFO: renamed from: lg */
    public void mo48217lg() {
        C7088k c7088k = this.f45011i;
        C11147xj.m54689a(c7088k != null ? c7088k.m28315n() : 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m48314vf(vf vfVar) {
        this.f45003c = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    private void m48304vf(C7088k c7088k, Map<String, Object> map) {
        if (c7088k == null) {
            return;
        }
        String strM54473a = C11136po.m54473a(c7088k);
        int displayDpi = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi();
        C8567dt.m39506vf("click", c7088k, new C7077g.vf().m27957w(-1.0f).m27940i(-1.0f).m27935dt(-1.0f).m27944t(-1.0f).m27932a(-1L).m27951vf(-1L).m27936dt(-1).m27941i(-1).m27958w(-1024).m27945t(C9420y.m44864qa().m44872a() ? 1 : 2).m27931a(displayDpi).m27949vf(C11112ab.m54288w(C9390c.getContext())).m27930a(C11112ab.m54251mj(C9390c.getContext())).m27950vf(C10635y.m51835a(c7088k)).m27956vf(), strM54473a, true, map, -1, false, false);
    }
}
