package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16129w;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.C16267f;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.meishu_ad.splash.ViewOnAttachStateChangeListenerC16268g;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;
import com.meishu.sdk.platform.p1179ms.splash.ShakeResult;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.y */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16304y implements C16516g.d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean[] f61113a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16264c f61114b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC16262a f61115c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SplashSkipView f61116d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16276v f61117e;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.y$a */
    /* JADX INFO: compiled from: AdNative.java */
    public class a implements ShakeUtil.InterfaceC16509c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f61118a;

        public a(long j) {
            this.f61118a = j;
        }

        @Override // com.meishu.sdk.platform.p1179ms.splash.ShakeUtil.InterfaceC16509c
        public void onShake(int i, boolean z, int i2, ShakeResult shakeResult) {
            ShakeUtil.getInstance().m72282a(C16304y.this.f61117e.f60868b);
            if (C16304y.this.f61114b.getInteractionListener() != null && C16304y.this.f61114b.f60813b.getCbc() == 0) {
                C16304y.this.f61114b.getInteractionListener().onAdClicked();
            }
            InterfaceC16262a interfaceC16262a = C16304y.this.f61115c;
            if (interfaceC16262a != null) {
                ((C16516g) interfaceC16262a).f61481h = true;
            }
            if (shakeResult != null) {
                shakeResult.setTotalTurnTime(System.currentTimeMillis() - this.f61118a);
            }
            C16265d c16265d = C16304y.this.f61114b.f60813b;
            c16265d.setClkActType(i);
            c16265d.setDynamic(z);
            c16265d.setClkPower(i2);
            c16265d.setShakeResult(shakeResult);
            C16078f.m71862a(C16304y.this.f61114b, i2 >= 50);
            C16304y c16304y = C16304y.this;
            C16276v.m72147a(c16304y.f61117e, c16304y.f61116d);
        }
    }

    public C16304y(C16276v c16276v, boolean[] zArr, C16264c c16264c, InterfaceC16262a interfaceC16262a, SplashSkipView splashSkipView) {
        this.f61117e = c16276v;
        this.f61113a = zArr;
        this.f61114b = c16264c;
        this.f61115c = interfaceC16262a;
        this.f61116d = splashSkipView;
    }

    /* JADX INFO: renamed from: a */
    public void m72214a() {
        boolean[] zArr = this.f61113a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        C16264c c16264c = this.f61114b;
        if (c16264c != null) {
            try {
                C16129w c16129w = new C16129w();
                C16267f c16267f = new C16267f(c16264c, c16129w);
                c16264c.f60816e.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC16268g(c16267f, c16129w));
                try {
                    if (AdSdk.adConfig() != null && AdSdk.adConfig().enableInstallBroadcast()) {
                        AdSdk.getContext().registerReceiver(c16129w.f60334b, c16129w.f60333a);
                        c16129w.f60337e = true;
                    }
                } catch (Throwable th) {
                    LogUtil.dev("HW", th);
                }
                C16043d.m71785a(c16267f);
            } catch (Exception unused) {
            }
        }
        if (C16084h.m71899e(this.f61114b.f60813b.getAct_type()) || C16084h.m71898d(this.f61114b.f60813b.getAct_type())) {
            C16265d c16265d = this.f61114b.f60813b;
            int i = c16265d.f60823F;
            int power_index2 = c16265d.getPower_index2();
            this.f61114b.f60813b.getClass();
            if (ShakeUtil.getInstance().indexLocal != 0 && AdSdk.adConfig().isTest()) {
                i = ShakeUtil.getInstance().indexLocal;
            }
            int i2 = i;
            C16276v c16276v = this.f61117e;
            if (c16276v.f60868b == 0) {
                c16276v.f60868b = ShakeUtil.getInstance().m72289b();
            }
            int iM71896b = C16084h.m71896b(this.f61114b.f60813b.getAct_type());
            long jCurrentTimeMillis = System.currentTimeMillis();
            ShakeUtil.getInstance().m72286a(this.f61114b.f60813b.getPosId(), this.f61114b.f60813b.getLoadedTime(), this.f61114b.f60813b.getDclk());
            ShakeUtil.getInstance().m72283a(power_index2, i2, iM71896b, this.f61114b.f60813b.getPower_delay(), this.f61114b.f60813b.getPower_count(), this.f61117e.f60868b, this.f61114b.f60813b.getEcpm(), new a(jCurrentTimeMillis));
            if (C16084h.m71897c(this.f61114b.f60813b.getAct_type())) {
                ShakeUtil.getInstance().m72287a(true);
                ShakeUtil.getInstance().m72294f();
            }
        }
    }
}
