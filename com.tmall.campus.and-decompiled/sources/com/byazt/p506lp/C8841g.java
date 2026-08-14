package com.byazt.p506lp;

import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7904w;
import com.byazt.p378fv.C7906z;
import com.byazt.p430ib.C8250mg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.lp.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1475, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8841g extends AbstractC7901qa {

    /* JADX INFO: renamed from: vf */
    public C8250mg f39208vf;

    public C8841g(C8250mg c8250mg) {
        this.f39208vf = c8250mg;
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: vf */
    public long mo34994vf() {
        return this.f39208vf.m37482h();
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: a */
    public long mo34989a() {
        return this.f39208vf.m37484ju();
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: t */
    public int mo34993t() {
        C8250mg c8250mg = this.f39208vf;
        if (c8250mg != null) {
            return c8250mg.m37488t();
        }
        return 0;
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: dt */
    public boolean mo34990dt() {
        return this.f39208vf.m37479dt();
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: i */
    public String mo34991i() {
        return this.f39208vf.m37483i();
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: w */
    public AbstractC7890cz mo34997w() {
        return new C8840fo(this.f39208vf.m37493y());
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: mj */
    public C7904w mo34992mj() {
        return new C7904w(this.f39208vf.m37487mj().f36050vf);
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: vf */
    public String mo34995vf(String str) {
        return this.f39208vf.m37490vf(str);
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: vf */
    public String mo34996vf(String str, String str2) {
        return this.f39208vf.m37491vf(str, str2);
    }

    @Override // com.byazt.p378fv.AbstractC7901qa, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f39208vf.close();
    }

    public String toString() {
        return this.f39208vf.toString();
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: y */
    public C7906z mo34998y() {
        C8250mg c8250mg = this.f39208vf;
        if (c8250mg == null) {
            return null;
        }
        return new C7906z(c8250mg.m37486lg());
    }
}
