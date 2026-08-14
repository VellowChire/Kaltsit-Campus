package com.byazt.p794yq;

import com.byazt.p312cu.InterfaceC7430i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p809zf.C11065a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.yq.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10953z implements InterfaceC7430i {

    /* JADX INFO: renamed from: vf */
    public C11065a f50047vf;

    public C10953z(C11065a c11065a) {
        this.f50047vf = c11065a;
    }

    @Override // com.byazt.p312cu.InterfaceC7430i
    /* JADX INFO: renamed from: vf */
    public boolean mo31335vf() {
        C11065a c11065a = this.f50047vf;
        if (c11065a != null) {
            return c11065a.m53977g();
        }
        return false;
    }

    @Override // com.byazt.p312cu.InterfaceC7430i
    /* JADX INFO: renamed from: a */
    public String mo31331a() {
        C11065a c11065a = this.f50047vf;
        if (c11065a != null) {
            return c11065a.m53978i();
        }
        return "";
    }

    @Override // com.byazt.p312cu.InterfaceC7430i
    /* JADX INFO: renamed from: t */
    public int mo31334t() {
        C11065a c11065a = this.f50047vf;
        if (c11065a != null) {
            return c11065a.m53974a();
        }
        return -1;
    }

    @Override // com.byazt.p312cu.InterfaceC7430i
    /* JADX INFO: renamed from: dt */
    public String mo31332dt() {
        C11065a c11065a = this.f50047vf;
        if (c11065a != null) {
            return c11065a.m53981t();
        }
        return "";
    }

    @Override // com.byazt.p312cu.InterfaceC7430i
    /* JADX INFO: renamed from: i */
    public Map<String, String> mo31333i() {
        C11065a c11065a = this.f50047vf;
        if (c11065a != null) {
            return c11065a.m53975dt();
        }
        return new HashMap();
    }
}
