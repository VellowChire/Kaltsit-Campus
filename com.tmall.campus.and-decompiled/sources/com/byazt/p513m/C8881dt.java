package com.byazt.p513m;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.m.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FEED_PACKET_UNTIL_EMPTY, 71})
public class C8881dt extends BaseException {

    /* JADX INFO: renamed from: a */
    public final long f39294a;

    /* JADX INFO: renamed from: vf */
    public final long f39295vf;

    public C8881dt(long j, long j2) {
        super(1006, String.format("space is not enough required space is : %s but available space is :%s", String.valueOf(j2), String.valueOf(j)));
        this.f39295vf = j;
        this.f39294a = j2;
    }

    /* JADX INFO: renamed from: vf */
    public long m41297vf() {
        return this.f39295vf;
    }

    /* JADX INFO: renamed from: a */
    public long m41296a() {
        return this.f39294a;
    }
}
