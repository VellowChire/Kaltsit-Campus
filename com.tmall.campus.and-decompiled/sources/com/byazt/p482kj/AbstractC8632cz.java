package com.byazt.p482kj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10370t;
import com.byazt.p729vv.EnumC10372w;
import com.byazt.p729vv.InterfaceC10369i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.kj.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public abstract class AbstractC8632cz implements InterfaceC10322vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC10322vf f38263a;

    /* JADX INFO: renamed from: t */
    public EnumC10370t f38264t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10322vf f38265vf;

    public AbstractC8632cz(EnumC10370t enumC10370t) {
        this.f38264t = enumC10370t;
    }

    /* JADX INFO: renamed from: vf */
    public void m39991vf(InterfaceC10322vf interfaceC10322vf) {
        this.f38265vf = interfaceC10322vf;
    }

    /* JADX INFO: renamed from: a */
    public void m39990a(InterfaceC10322vf interfaceC10322vf) {
        this.f38263a = interfaceC10322vf;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC10369i mo39987vf() {
        return EnumC10372w.OPERATOR_RESULT;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: a */
    public String mo39986a() {
        return this.f38265vf.mo39986a() + this.f38264t.m50628vf() + this.f38263a.mo39986a();
    }

    public String toString() {
        return mo39986a();
    }
}
