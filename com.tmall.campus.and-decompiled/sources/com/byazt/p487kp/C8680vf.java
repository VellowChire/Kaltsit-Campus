package com.byazt.p487kp;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.oqi.PlayableEndcardFrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p273ba.RewardLpBottomView;
import com.byazt.p326dk.C7521vf;
import com.byazt.p339dz.C7589i;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8571mj;
import com.byazt.p505ln.C8819lg;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9420y;
import com.byazt.p587pl.C9488fo;
import com.byazt.p662ss.AbstractC10005vf;
import com.byazt.p662ss.InterfaceC10000a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.sgf.C9916vf;
import com.byazt.sql.C9989a;
import com.byazt.sql.C9990dt;
import com.byazt.sto.C10008a;
import com.byazt.ymt.InterfaceC10937vf;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.kp.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, 16})
public class C8680vf extends C8673a {

    /* JADX INFO: renamed from: c */
    public String f38415c;

    /* JADX INFO: renamed from: cp */
    public AtomicBoolean f38416cp;

    /* JADX INFO: renamed from: cz */
    public C9916vf f38417cz;

    /* JADX INFO: renamed from: e */
    public C7589i f38418e;

    /* JADX INFO: renamed from: h */
    public C7521vf f38419h;

    /* JADX INFO: renamed from: jq */
    public C9989a f38420jq;

    /* JADX INFO: renamed from: lg */
    public C8571mj f38421lg;

    /* JADX INFO: renamed from: ot */
    public RewardLpBottomView f38422ot;

    /* JADX INFO: renamed from: p */
    public AtomicBoolean f38423p;

    /* JADX INFO: renamed from: pw */
    public boolean f38424pw;

    /* JADX INFO: renamed from: qa */
    public C9990dt f38425qa;

    /* JADX INFO: renamed from: tn */
    public AtomicBoolean f38426tn;

    public C8680vf(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z, C8571mj c8571mj, C7589i c7589i) {
        super(tTBaseVideoActivity, c7088k, z);
        this.f38419h = c7088k.m28165dg();
        this.f38421lg = c8571mj;
        this.f38351a.m35910mj(0);
        this.f38426tn = new AtomicBoolean();
        this.f38416cp = new AtomicBoolean();
        this.f38423p = new AtomicBoolean();
        this.f38418e = c7589i;
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        super.mo40138vf();
        this.f38415c = C11136po.m54552vf(C11136po.m54487dt(this.f38360vf));
        C7521vf c7521vf = this.f38419h;
        if (c7521vf == null) {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.kp.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    C8680vf.this.f38351a.m35910mj(8);
                    C8680vf.this.f38351a.m35896jq();
                }
            });
            return;
        }
        int iM32185dt = c7521vf.m32185dt();
        if (iM32185dt == 2) {
            m40217cz();
            return;
        }
        if (iM32185dt == 3) {
            m40220jq();
        } else if (iM32185dt == 4) {
            m40222tn();
        } else {
            this.f38351a.m35910mj(8);
            this.f38351a.m35896jq();
        }
    }

    /* JADX INFO: renamed from: cz */
    private void m40217cz() {
        C9990dt c9990dt = new C9990dt(this.f38351a, this.f38358mj, this.f38421lg, this.f38359t, this.f38415c, C11136po.m54487dt(this.f38360vf));
        this.f38425qa = c9990dt;
        c9990dt.m48307a(true);
        this.f38425qa.m48315vf(new InterfaceC10937vf() { // from class: com.byazt.kp.vf.2
            @Override // com.byazt.ymt.InterfaceC10937vf
            /* JADX INFO: renamed from: vf */
            public void mo40238vf(View view) {
                C8680vf.this.f38351a.m35910mj(8);
                C8680vf.this.f38426tn.set(true);
            }

            @Override // com.byazt.ymt.InterfaceC10937vf
            /* JADX INFO: renamed from: vf */
            public void mo40237vf(int i) {
                C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.kp.vf.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8680vf.this.f38351a.m35910mj(8);
                        C8680vf.this.f38351a.m35896jq();
                    }
                });
                C8680vf.this.f38426tn.set(false);
            }
        });
        this.f38425qa.mo48216l();
    }

    /* JADX INFO: renamed from: jq */
    private void m40220jq() {
        FrameLayout frameLayout = new FrameLayout(this.f38351a);
        this.f38358mj.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        C9989a c9989a = new C9989a(this.f38351a, frameLayout, this.f38421lg, this.f38359t, this.f38415c, C11136po.m54487dt(this.f38360vf));
        this.f38420jq = c9989a;
        c9989a.m48307a(true);
        this.f38420jq.m48313vf(new InterfaceC10000a() { // from class: com.byazt.kp.vf.3
            @Override // com.byazt.p662ss.InterfaceC10000a
            /* JADX INFO: renamed from: vf */
            public void mo40240vf() {
                C8680vf.this.f38351a.m35884f();
            }

            @Override // com.byazt.p662ss.InterfaceC10000a
            /* JADX INFO: renamed from: a */
            public void mo40239a() {
                C8680vf.this.f38351a.m35907m();
                C8680vf.this.f38416cp.set(true);
                C8680vf.this.f38420jq.m48221tn();
            }
        });
        this.f38420jq.m48315vf(new InterfaceC10937vf() { // from class: com.byazt.kp.vf.4
            @Override // com.byazt.ymt.InterfaceC10937vf
            /* JADX INFO: renamed from: vf */
            public void mo40238vf(View view) {
                C8680vf.this.f38351a.m35910mj(8);
                C8680vf.this.f38426tn.set(true);
            }

            @Override // com.byazt.ymt.InterfaceC10937vf
            /* JADX INFO: renamed from: vf */
            public void mo40237vf(int i) {
                C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.kp.vf.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8680vf.this.f38351a.m35910mj(8);
                        C8680vf.this.f38420jq.m48218qa();
                        C8680vf.this.f38420jq.m48225vf("\"暂无更多内容，奖励已发放\"");
                        C8680vf.this.f38351a.mo35880dt(0);
                    }
                });
                C8680vf.this.f38426tn.set(false);
            }
        });
        this.f38420jq.m48314vf(new AbstractC10005vf.vf() { // from class: com.byazt.kp.vf.5
            @Override // com.byazt.p662ss.AbstractC10005vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo40241vf() {
                C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.kp.vf.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C8680vf.this.f38351a.m35913o()) {
                            C8680vf.this.f38420jq.m48225vf("\"暂无更多内容，奖励已发放\"");
                        } else {
                            C8680vf.this.f38420jq.m48225vf(String.format("\"暂无更多内容，继续浏览%1$s秒可得奖励\"", Integer.valueOf(C8680vf.this.f38351a.m35871b().m30435ab())));
                        }
                    }
                });
            }
        });
        this.f38420jq.mo48216l();
        C9420y.m44864qa().m44932t().m54664t(new C11144vf.a() { // from class: com.byazt.kp.vf.6
            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppBackground() {
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppExit() {
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppStart() {
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppForeground() {
                if (C8680vf.this.f38416cp.get() || !C8680vf.this.f38420jq.m48309ju()) {
                    C8680vf.this.f38423p.set(false);
                } else {
                    C8680vf.this.f38423p.set(true);
                }
            }
        });
        if (TextUtils.equals(this.f38419h.m32188vf(), "3")) {
            return;
        }
        m40226a();
    }

    /* JADX INFO: renamed from: a */
    public void m40226a() {
        final ImageView imageView = new ImageView(this.f38351a);
        float fM54256t = C11112ab.m54256t(this.f38351a, 18.0f);
        float fM54256t2 = C11112ab.m54256t(this.f38351a, 20.0f);
        int i = (int) fM54256t;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = 53;
        int i2 = (int) fM54256t2;
        layoutParams.setMargins(i2, i2, i2, i2);
        this.f38358mj.addView(imageView, layoutParams);
        C8819lg.m41042vf((Context) this.f38351a, "tt_unmute", imageView, 320);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.kp.vf.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8680vf.this.f38424pw = !r4.f38424pw;
                C8680vf c8680vf = C8680vf.this;
                C8819lg.m41042vf((Context) c8680vf.f38351a, c8680vf.f38424pw ? "tt_mute" : "tt_unmute", imageView, 320);
                C8680vf.this.f38420jq.m48220t(C8680vf.this.f38424pw);
            }
        });
    }

    /* JADX INFO: renamed from: tn */
    private void m40222tn() {
        C9916vf c9916vf = new C9916vf(this.f38351a, m40216c(), this.f38419h, this.f38359t);
        this.f38417cz = c9916vf;
        c9916vf.m47915vf(this.f38351a.m35901k());
        this.f38417cz.m47914vf(new InterfaceC10937vf() { // from class: com.byazt.kp.vf.8
            @Override // com.byazt.ymt.InterfaceC10937vf
            /* JADX INFO: renamed from: vf */
            public void mo40238vf(View view) {
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.kp.vf.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8680vf.this.f38351a.m35910mj(8);
                        C8680vf.this.f38426tn.set(true);
                        if (C8680vf.this.f38422ot != null) {
                            C8680vf.this.f38422ot.m29254vf();
                        }
                    }
                });
            }

            @Override // com.byazt.ymt.InterfaceC10937vf
            /* JADX INFO: renamed from: vf */
            public void mo40237vf(int i) {
                C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.kp.vf.8.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C8680vf.this.f38351a.m35910mj(8);
                        C8680vf.this.f38351a.m35896jq();
                    }
                });
                C8680vf.this.f38426tn.set(false);
            }
        });
        this.f38417cz.m47911vf();
    }

    /* JADX INFO: renamed from: c */
    private ViewGroup m40216c() {
        if (this.f38358mj == null) {
            return null;
        }
        PlayableEndcardFrameLayout playableEndcardFrameLayout = new PlayableEndcardFrameLayout(this.f38351a);
        this.f38358mj.addView(playableEndcardFrameLayout);
        this.f38422ot = new RewardLpBottomView(this.f38351a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f38358mj.addView(this.f38422ot, layoutParams);
        this.f38422ot.m29255vf(this.f38359t, this.f38415c);
        playableEndcardFrameLayout.m44212vf(new PlayableEndcardFrameLayout.InterfaceC9351vf() { // from class: com.byazt.kp.vf.9
            @Override // com.byazt.oqi.PlayableEndcardFrameLayout.InterfaceC9351vf
            /* JADX INFO: renamed from: vf */
            public void mo40242vf() {
                if (C8680vf.this.f38422ot != null) {
                    C8680vf.this.f38422ot.m29253a();
                }
            }
        });
        return playableEndcardFrameLayout;
    }

    /* JADX INFO: renamed from: t */
    public boolean m40232t() {
        return this.f38423p.get();
    }

    /* JADX INFO: renamed from: vf */
    public void m40234vf(boolean z) {
        this.f38423p.set(z);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40141vf(C10008a c10008a, C10008a c10008a2) {
        super.mo40141vf(c10008a, c10008a2);
        C9990dt c9990dt = this.f38425qa;
        if (c9990dt != null) {
            c9990dt.m48316vf(this.f38351a.m35901k());
        }
        C9989a c9989a = this.f38420jq;
        if (c9989a != null) {
            c9989a.m48316vf(this.f38351a.m35901k());
        }
        C9916vf c9916vf = this.f38417cz;
        if (c9916vf != null) {
            c9916vf.m47913vf(c10008a);
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m40228dt() {
        C9989a c9989a = this.f38420jq;
        if (c9989a != null) {
            return c9989a.m48309ju();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public AtomicInteger m40230i() {
        return new AtomicInteger(0);
    }

    /* JADX INFO: renamed from: vf */
    public void m40233vf(int i) {
        if (this.f38425qa == null || !C9488fo.m45368i(this.f38359t)) {
            return;
        }
        this.f38425qa.m48233w(i);
    }

    /* JADX INFO: renamed from: a */
    public void m40227a(boolean z) {
        if (this.f38420jq == null || !C9488fo.m45366dt(this.f38359t)) {
            return;
        }
        this.f38420jq.m48220t(z);
    }

    /* JADX INFO: renamed from: w */
    public boolean m40235w() {
        return this.f38426tn.get();
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40139vf(DownloadListener downloadListener) {
        C9916vf c9916vf = this.f38417cz;
        if (c9916vf != null) {
            c9916vf.m47912vf(downloadListener);
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m40231mj() {
        C9989a c9989a = this.f38420jq;
        if (c9989a != null) {
            c9989a.m48215jq();
        }
    }

    /* JADX INFO: renamed from: y */
    public void m40236y() {
        C9989a c9989a = this.f38420jq;
        if (c9989a != null) {
            c9989a.m48212cz();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m40229g() {
        C9989a c9989a = this.f38420jq;
        if (c9989a != null) {
            c9989a.m48211c();
        }
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: fo */
    public void mo40129fo() {
        C9916vf c9916vf = this.f38417cz;
        if (c9916vf != null) {
            c9916vf.m47910a();
        }
        C9989a c9989a = this.f38420jq;
        if (c9989a != null) {
            c9989a.mo48217lg();
        }
        RewardLpBottomView rewardLpBottomView = this.f38422ot;
        if (rewardLpBottomView != null) {
            rewardLpBottomView.m29253a();
        }
    }
}
