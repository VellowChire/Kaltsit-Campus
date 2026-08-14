package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.kw.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8736g extends C8732c {

    /* JADX INFO: renamed from: vf */
    public C8732c f38777vf;

    public C8736g(C8732c c8732c) {
        if (c8732c == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f38777vf = c8732c;
    }

    /* JADX INFO: renamed from: vf */
    public final C8732c m40547vf() {
        return this.f38777vf;
    }

    /* JADX INFO: renamed from: vf */
    public final C8736g m40548vf(C8732c c8732c) {
        if (c8732c == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f38777vf = c8732c;
        return this;
    }

    @Override // com.byazt.p492kw.C8732c
    /* JADX INFO: renamed from: vf */
    public C8732c mo40515vf(long j, TimeUnit timeUnit) {
        return this.f38777vf.mo40515vf(j, timeUnit);
    }

    @Override // com.byazt.p492kw.C8732c
    /* JADX INFO: renamed from: n_ */
    public long mo40511n_() {
        return this.f38777vf.mo40511n_();
    }

    @Override // com.byazt.p492kw.C8732c
    /* JADX INFO: renamed from: t */
    public boolean mo40513t() {
        return this.f38777vf.mo40513t();
    }

    @Override // com.byazt.p492kw.C8732c
    /* JADX INFO: renamed from: o_ */
    public long mo40512o_() {
        return this.f38777vf.mo40512o_();
    }

    @Override // com.byazt.p492kw.C8732c
    /* JADX INFO: renamed from: vf */
    public C8732c mo40514vf(long j) {
        return this.f38777vf.mo40514vf(j);
    }

    @Override // com.byazt.p492kw.C8732c
    /* JADX INFO: renamed from: i */
    public C8732c mo40509i() {
        return this.f38777vf.mo40509i();
    }

    @Override // com.byazt.p492kw.C8732c
    /* JADX INFO: renamed from: w */
    public C8732c mo40516w() {
        return this.f38777vf.mo40516w();
    }

    @Override // com.byazt.p492kw.C8732c
    /* JADX INFO: renamed from: mj */
    public void mo40510mj() throws IOException {
        this.f38777vf.mo40510mj();
    }
}
