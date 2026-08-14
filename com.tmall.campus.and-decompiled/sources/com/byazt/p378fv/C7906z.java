package com.byazt.p378fv;

import com.byazt.p430ib.C8265yz;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fv.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7906z {

    /* JADX INFO: renamed from: a */
    public long f33872a;

    /* JADX INFO: renamed from: dt */
    public long f33873dt;

    /* JADX INFO: renamed from: i */
    public long f33874i;

    /* JADX INFO: renamed from: mj */
    public long f33875mj;

    /* JADX INFO: renamed from: t */
    public long f33876t;

    /* JADX INFO: renamed from: vf */
    public long f33877vf;

    /* JADX INFO: renamed from: w */
    public long f33878w;

    public C7906z() {
        this.f33877vf = System.currentTimeMillis();
    }

    public C7906z(Object obj) {
        this.f33877vf = System.currentTimeMillis();
        try {
            if (obj instanceof C8265yz) {
                C8265yz c8265yz = (C8265yz) obj;
                this.f33877vf = c8265yz.m37683dt();
                this.f33872a = c8265yz.m37684fo();
                this.f33876t = c8265yz.m37686i();
                this.f33873dt = c8265yz.m37691w();
                this.f33874i = c8265yz.m37687mj();
                this.f33878w = c8265yz.m37692y();
                this.f33875mj = c8265yz.m37685g();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35013vf() {
        this.f33876t = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public void m35009a() {
        this.f33873dt = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: t */
    public void m35012t() {
        this.f33874i = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    public void m35014vf(long j) {
        this.f33878w = j;
    }

    /* JADX INFO: renamed from: a */
    public void m35010a(long j) {
        this.f33875mj = j;
    }

    /* JADX INFO: renamed from: dt */
    public void m35011dt() {
        this.f33872a = System.currentTimeMillis();
    }
}
