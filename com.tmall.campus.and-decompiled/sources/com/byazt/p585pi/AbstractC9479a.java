package com.byazt.p585pi;

import com.byazt.p271az.C7125y;
import com.byazt.p539nd.InterfaceC9124i;
import com.byazt.p539nd.InterfaceC9126t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.pi.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 63})
public abstract class AbstractC9479a {

    /* JADX INFO: renamed from: fo */
    public String f42337fo;

    /* JADX INFO: renamed from: g */
    public int f42338g;

    /* JADX INFO: renamed from: i */
    public C7125y.t f42339i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC9126t f42340mj;

    /* JADX INFO: renamed from: w */
    public InterfaceC9126t f42341w;

    /* JADX INFO: renamed from: y */
    public InterfaceC9124i f42342y;

    /* JADX INFO: renamed from: z */
    public int f42343z = -1;

    /* JADX INFO: renamed from: t */
    public void mo45328t() {
    }

    /* JADX INFO: renamed from: vf */
    public void mo45329vf(int i, String str) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo45331vf(boolean z) {
    }

    public AbstractC9479a(InterfaceC9124i interfaceC9124i) {
        this.f42342y = interfaceC9124i;
    }

    /* JADX INFO: renamed from: vf */
    public void m45330vf(InterfaceC9126t interfaceC9126t) {
        this.f42341w = interfaceC9126t;
    }

    /* JADX INFO: renamed from: a */
    public void m45326a(InterfaceC9126t interfaceC9126t) {
        this.f42340mj = interfaceC9126t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m45327dt() {
        return this.f42340mj != null;
    }

    /* JADX INFO: renamed from: a */
    public void m45325a(int i, String str) {
        this.f42338g = i;
        this.f42337fo = str;
    }
}
