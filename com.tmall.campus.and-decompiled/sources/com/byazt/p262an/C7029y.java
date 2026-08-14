package com.byazt.p262an;

import com.byazt.p430ib.AbstractC8243gn;
import com.byazt.p430ib.C8253ot;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.an.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C7029y extends AbstractC8243gn {

    /* JADX INFO: renamed from: a */
    public final long f28527a;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8738i f28528t;

    /* JADX INFO: renamed from: vf */
    public final String f28529vf;

    public C7029y(String str, long j, InterfaceC8738i interfaceC8738i) {
        this.f28529vf = str;
        this.f28527a = j;
        this.f28528t = interfaceC8738i;
    }

    @Override // com.byazt.p430ib.AbstractC8243gn
    /* JADX INFO: renamed from: vf */
    public C8253ot mo27030vf() {
        String str = this.f28529vf;
        if (str != null) {
            return C8253ot.m37523vf(str);
        }
        return null;
    }

    @Override // com.byazt.p430ib.AbstractC8243gn
    /* JADX INFO: renamed from: a */
    public long mo27028a() {
        return this.f28527a;
    }

    @Override // com.byazt.p430ib.AbstractC8243gn
    /* JADX INFO: renamed from: t */
    public InterfaceC8738i mo27029t() {
        return this.f28528t;
    }
}
