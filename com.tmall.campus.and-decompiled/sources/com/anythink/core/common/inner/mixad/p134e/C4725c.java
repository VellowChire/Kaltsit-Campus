package com.anythink.core.common.inner.mixad.p134e;

import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p145l.p156g.C4848d;
import com.anythink.core.common.p145l.p156g.InterfaceC4845a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.e.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4725c extends AbstractC4683y implements Serializable {

    /* JADX INFO: renamed from: o */
    private final int f14013o;

    /* JADX INFO: renamed from: p */
    private final int f14014p;

    /* JADX INFO: renamed from: q */
    private final int f14015q;

    /* JADX INFO: renamed from: r */
    private boolean f14016r;

    /* JADX INFO: renamed from: s */
    private final int f14017s;

    public C4725c(InterfaceC4845a interfaceC4845a) {
        m10813v(interfaceC4845a.mo11517d());
        m10786o(interfaceC4845a.mo11516c());
        m10729b(interfaceC4845a.mo11515b() * 1000);
        m10790p(interfaceC4845a.mo11514a());
        m10819x(interfaceC4845a.mo11519f());
        m10816w(interfaceC4845a.mo11520g());
        m10746e(interfaceC4845a.mo11529p());
        this.f14015q = interfaceC4845a.mo11524k();
        int iMo11526m = interfaceC4845a.mo11526m();
        this.f14013o = iMo11526m;
        this.f14014p = interfaceC4845a.mo11528o();
        this.f14017s = interfaceC4845a.mo11525l();
        if (interfaceC4845a instanceof C4848d) {
            this.f14016r = ((C4848d) interfaceC4845a).m11539r();
        }
        m10751f(String.valueOf(iMo11526m));
        m10713am(interfaceC4845a.mo11530q());
        m10686a(interfaceC4845a.mo11518e());
    }

    /* JADX INFO: renamed from: ae */
    public final boolean m11005ae() {
        return this.f14015q == 1;
    }

    /* JADX INFO: renamed from: af */
    public final int m11006af() {
        return this.f14013o;
    }

    /* JADX INFO: renamed from: ag */
    public final int m11007ag() {
        return this.f14014p;
    }

    /* JADX INFO: renamed from: ah */
    public final boolean m11008ah() {
        return this.f14016r;
    }

    /* JADX INFO: renamed from: ai */
    public final int m11009ai() {
        return this.f14017s;
    }

    public final String toString() {
        return "ThirdPartyAdSetting{adSourceInterType=" + this.f14013o + ", adSourceShakeType=" + this.f14014p + ", nativeRenderingType=" + this.f14015q + ", isShowCloseButton=" + this.f14016r + ", probabilityForDelayShowCloseButtonInEndCard=" + this.f13787e + ", MinDelayTimeWhenShowCloseButton=" + this.f13788f + ", MaxDelayTimeWhenShowCloseButton=" + this.f13789g + ", interstitialType='" + this.f13790h + DinamicTokenizer.TokenSQ + ", rewardTime=" + this.f13791i + ", isRewardForPlayFail=" + this.f13792j + ", closeClickType=" + this.f13793k + ", splashImageScaleType=" + this.f13794l + ", impressionMonitorTime=" + this.f13795m + DinamicTokenizer.TokenRBR;
    }
}
