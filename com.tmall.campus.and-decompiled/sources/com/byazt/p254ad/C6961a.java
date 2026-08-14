package com.byazt.p254ad;

import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.ad.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 63})
public class C6961a {
    /* JADX INFO: renamed from: vf */
    public static void m26520vf(AtomicLong atomicLong, int i, InterfaceC7877i interfaceC7877i) {
        InterfaceC7874dt interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt();
        if (interfaceC7874dtMo34785dt == null || !interfaceC7874dtMo34785dt.mo34771t() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i);
    }
}
