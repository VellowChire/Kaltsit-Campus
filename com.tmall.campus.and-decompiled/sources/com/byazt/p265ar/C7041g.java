package com.byazt.p265ar;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.ar.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1994, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7041g {

    /* JADX INFO: renamed from: a */
    public float f28586a;

    /* JADX INFO: renamed from: vf */
    public float f28587vf;

    public C7041g(float f, float f2) {
        this.f28587vf = f;
        this.f28586a = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C7041g c7041g = (C7041g) obj;
            if (Float.compare(c7041g.f28587vf, this.f28587vf) == 0 && Float.compare(c7041g.f28586a, this.f28586a) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f28587vf), Float.valueOf(this.f28586a)});
    }
}
