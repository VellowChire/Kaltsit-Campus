package com.byazt.p430ib;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.ib.yz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 434})
public class C8265yz {

    /* JADX INFO: renamed from: a */
    public long f36276a;

    /* JADX INFO: renamed from: dt */
    public long f36277dt;

    /* JADX INFO: renamed from: i */
    public long f36278i;

    /* JADX INFO: renamed from: mj */
    public long f36279mj;

    /* JADX INFO: renamed from: t */
    public long f36280t;

    /* JADX INFO: renamed from: vf */
    public long f36281vf = System.currentTimeMillis();

    /* JADX INFO: renamed from: w */
    public long f36282w;

    /* JADX INFO: renamed from: vf */
    public void m37689vf() {
        this.f36280t = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public void m37681a() {
        this.f36277dt = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: t */
    public void m37688t() {
        this.f36278i = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: dt */
    public long m37683dt() {
        return this.f36281vf;
    }

    /* JADX INFO: renamed from: i */
    public long m37686i() {
        return this.f36280t;
    }

    /* JADX INFO: renamed from: w */
    public long m37691w() {
        return this.f36277dt;
    }

    /* JADX INFO: renamed from: mj */
    public long m37687mj() {
        return this.f36278i;
    }

    /* JADX INFO: renamed from: y */
    public long m37692y() {
        return this.f36282w;
    }

    /* JADX INFO: renamed from: vf */
    public void m37690vf(long j) {
        this.f36282w = j;
    }

    /* JADX INFO: renamed from: g */
    public long m37685g() {
        return this.f36279mj;
    }

    /* JADX INFO: renamed from: a */
    public void m37682a(long j) {
        this.f36279mj = j;
    }

    /* JADX INFO: renamed from: fo */
    public long m37684fo() {
        return this.f36276a;
    }

    /* JADX INFO: renamed from: z */
    public void m37693z() {
        this.f36276a = System.currentTimeMillis();
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.f36281vf + ", asyncCallExecTs=" + this.f36276a + ", requestStartExecTs=" + this.f36280t + ", requestConnectStartTs=" + this.f36277dt + ", requestConnectFinishTs=" + this.f36278i + ", reqCallServerStartTs=" + this.f36282w + ", reqCallServerFinishTs=" + this.f36279mj + DinamicTokenizer.TokenRBR;
    }
}
