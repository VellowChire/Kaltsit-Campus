package com.byazt.p433if;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.if.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public final class C8309l<V> {

    /* JADX INFO: renamed from: a */
    public final Throwable f36605a;

    /* JADX INFO: renamed from: vf */
    public final V f36606vf;

    public C8309l(V v) {
        this.f36606vf = v;
        this.f36605a = null;
    }

    public C8309l(Throwable th) {
        this.f36605a = th;
        this.f36606vf = null;
    }

    /* JADX INFO: renamed from: vf */
    public V m37995vf() {
        return this.f36606vf;
    }

    /* JADX INFO: renamed from: a */
    public Throwable m37994a() {
        return this.f36605a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8309l)) {
            return false;
        }
        C8309l c8309l = (C8309l) obj;
        if (m37995vf() != null && m37995vf().equals(c8309l.m37995vf())) {
            return true;
        }
        if (m37994a() == null || c8309l.m37994a() == null) {
            return false;
        }
        return m37994a().toString().equals(m37994a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m37995vf(), m37994a()});
    }
}
