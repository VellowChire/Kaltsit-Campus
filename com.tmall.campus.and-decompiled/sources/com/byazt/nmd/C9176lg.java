package com.byazt.nmd;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.nmd.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 68})
public final class C9176lg extends IOException {

    /* JADX INFO: renamed from: vf */
    public final EnumC9168a f40737vf;

    public C9176lg(EnumC9168a enumC9168a) {
        super("stream was reset: ".concat(String.valueOf(enumC9168a)));
        this.f40737vf = enumC9168a;
    }
}
