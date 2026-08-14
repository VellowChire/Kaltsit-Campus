package com.byazt.bfn;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.bfn.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7184l {
    /* JADX INFO: renamed from: vf */
    public static void m29445vf(C7185mj c7185mj) throws IOException {
        c7185mj.m29446a(1835009, 0);
        int i = c7185mj.readInt();
        int i2 = c7185mj.readInt();
        int i3 = c7185mj.readInt();
        c7185mj.m29447vf();
        int i4 = c7185mj.readInt();
        int i5 = c7185mj.readInt();
        c7185mj.skipBytes(i2 * 4);
        if (i3 != 0) {
            c7185mj.skipBytes(i3 * 4);
        }
        c7185mj.skipBytes((i5 == 0 ? i : i5) - i4);
        if (i5 == 0) {
            return;
        }
        int i6 = i - i5;
        c7185mj.skipBytes(i6);
        int i7 = i6 % 4;
        if (i7 <= 0) {
            return;
        }
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                return;
            }
            c7185mj.readByte();
            i7 = i8;
        }
    }
}
