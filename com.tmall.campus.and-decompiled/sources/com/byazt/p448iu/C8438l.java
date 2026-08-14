package com.byazt.p448iu;

import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7355l;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8977qa;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.iu.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8438l implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final C7348a f37134a;

    /* JADX INFO: renamed from: dt */
    public final C7355l f37135dt;

    /* JADX INFO: renamed from: i */
    public final boolean f37136i;

    /* JADX INFO: renamed from: t */
    public final C7348a f37137t;

    /* JADX INFO: renamed from: vf */
    public final String f37138vf;

    public C8438l(String str, C7348a c7348a, C7348a c7348a2, C7355l c7355l, boolean z) {
        this.f37138vf = str;
        this.f37134a = c7348a;
        this.f37137t = c7348a2;
        this.f37135dt = c7355l;
        this.f37136i = z;
    }

    /* JADX INFO: renamed from: vf */
    public String m38577vf() {
        return this.f37138vf;
    }

    /* JADX INFO: renamed from: a */
    public C7348a m38573a() {
        return this.f37134a;
    }

    /* JADX INFO: renamed from: t */
    public C7348a m38576t() {
        return this.f37137t;
    }

    /* JADX INFO: renamed from: dt */
    public C7355l m38574dt() {
        return this.f37135dt;
    }

    /* JADX INFO: renamed from: i */
    public boolean m38575i() {
        return this.f37136i;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8977qa(c8318y, abstractC7487t, this);
    }
}
