package com.byazt.p348ek;

import androidx.lifecycle.LifecycleKt$$ExternalSyntheticBackportWithForwarding0;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.byazt.ek.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, 80})
public class C7643w {

    /* JADX INFO: renamed from: vf */
    public static final AtomicReference<Long> f32572vf = new AtomicReference<>(0L);

    /* JADX INFO: renamed from: vf */
    public static void m33120vf(long j) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= 5) {
                return;
            }
            AtomicReference<Long> atomicReference = f32572vf;
            Long l = atomicReference.get();
            if (LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m320m(atomicReference, l, Long.valueOf(l.longValue() | j))) {
                return;
            } else {
                i = i2;
            }
        }
    }
}
