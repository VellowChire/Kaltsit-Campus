package com.byazt.p302ci;

import android.graphics.PointF;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.InterfaceC8442t;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.C10686qa;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ci.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1097, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7355l implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7354ju<PointF, PointF> f31039a;

    /* JADX INFO: renamed from: dt */
    public final C7348a f31040dt;

    /* JADX INFO: renamed from: g */
    public final C7348a f31041g;

    /* JADX INFO: renamed from: i */
    public final C7349dt f31042i;

    /* JADX INFO: renamed from: mj */
    public final C7348a f31043mj;

    /* JADX INFO: renamed from: t */
    public final C7356mj f31044t;

    /* JADX INFO: renamed from: vf */
    public final C7353i f31045vf;

    /* JADX INFO: renamed from: w */
    public final C7348a f31046w;

    /* JADX INFO: renamed from: y */
    public final C7348a f31047y;

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return null;
    }

    public C7355l() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C7355l(C7353i c7353i, InterfaceC7354ju<PointF, PointF> interfaceC7354ju, C7356mj c7356mj, C7348a c7348a, C7349dt c7349dt, C7348a c7348a2, C7348a c7348a3, C7348a c7348a4, C7348a c7348a5) {
        this.f31045vf = c7353i;
        this.f31039a = interfaceC7354ju;
        this.f31044t = c7356mj;
        this.f31040dt = c7348a;
        this.f31042i = c7349dt;
        this.f31047y = c7348a2;
        this.f31041g = c7348a3;
        this.f31046w = c7348a4;
        this.f31043mj = c7348a5;
    }

    /* JADX INFO: renamed from: vf */
    public C7353i m31033vf() {
        return this.f31045vf;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7354ju<PointF, PointF> m31026a() {
        return this.f31039a;
    }

    /* JADX INFO: renamed from: t */
    public C7356mj m31032t() {
        return this.f31044t;
    }

    /* JADX INFO: renamed from: dt */
    public C7348a m31027dt() {
        return this.f31040dt;
    }

    /* JADX INFO: renamed from: i */
    public C7349dt m31030i() {
        return this.f31042i;
    }

    /* JADX INFO: renamed from: w */
    public C7348a m31035w() {
        return this.f31047y;
    }

    /* JADX INFO: renamed from: mj */
    public C7348a m31031mj() {
        return this.f31041g;
    }

    /* JADX INFO: renamed from: y */
    public C7348a m31036y() {
        return this.f31046w;
    }

    /* JADX INFO: renamed from: g */
    public C7348a m31029g() {
        return this.f31043mj;
    }

    /* JADX INFO: renamed from: fo */
    public C10686qa m31028fo() {
        return new C10686qa(this);
    }
}
