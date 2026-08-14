package com.byazt.p687tv;

import com.byazt.hqs.C8151vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p786yd.AbstractC10884t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.tv.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_ABR_SWITCH_COST, 63})
public class C10157a extends AbstractC10884t {

    /* JADX INFO: renamed from: vf */
    public C8151vf f45911vf;

    public C10157a(C8151vf c8151vf) {
        this.f45911vf = c8151vf;
    }

    @Override // com.byazt.p786yd.AbstractC10884t
    public void onSelected(int i, String str) {
        C8151vf c8151vf = this.f45911vf;
        if (c8151vf != null) {
            c8151vf.mo31585vf(i, str, false);
        }
    }

    @Override // com.byazt.p786yd.AbstractC10884t
    public void onCancel() {
        C8151vf c8151vf = this.f45911vf;
        if (c8151vf != null) {
            c8151vf.mo31607a();
        }
    }

    @Override // com.byazt.p786yd.AbstractC10884t
    public void onShow() {
        C8151vf c8151vf = this.f45911vf;
        if (c8151vf != null) {
            c8151vf.mo31608vf();
        }
    }
}
