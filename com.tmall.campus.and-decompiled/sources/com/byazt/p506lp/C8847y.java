package com.byazt.p506lp;

import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.C7900mj;
import com.byazt.p378fv.C7903vf;
import com.byazt.p430ib.C8263ww;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.lp.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1475, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8847y extends AbstractC7894h {

    /* JADX INFO: renamed from: a */
    public C8263ww f39217a;

    public C8847y(C8263ww c8263ww) {
        this.f39217a = c8263ww;
    }

    @Override // com.byazt.p378fv.AbstractC7894h
    /* JADX INFO: renamed from: vf */
    public Object mo34916vf() {
        return this.f39217a.m37658i();
    }

    @Override // com.byazt.p378fv.AbstractC7894h
    /* JADX INFO: renamed from: a */
    public C7900mj mo34911a() {
        return C7900mj.m34952t(this.f39217a.m37661vf().m37618vf().toString());
    }

    @Override // com.byazt.p378fv.AbstractC7894h
    /* JADX INFO: renamed from: t */
    public String mo34915t() {
        return this.f39217a.m37656a();
    }

    @Override // com.byazt.p378fv.AbstractC7894h
    /* JADX INFO: renamed from: dt */
    public Map mo34912dt() {
        return this.f39217a.m37660t().m37454t();
    }

    @Override // com.byazt.p378fv.AbstractC7894h
    /* JADX INFO: renamed from: i */
    public C7903vf mo34913i() {
        return new C7903vf.vf().m35000vf().m34999a();
    }

    public String toString() {
        return this.f39217a.toString();
    }

    @Override // com.byazt.p378fv.AbstractC7894h
    /* JADX INFO: renamed from: mj */
    public AbstractC7894h.vf mo34914mj() {
        return super.mo34914mj();
    }
}
