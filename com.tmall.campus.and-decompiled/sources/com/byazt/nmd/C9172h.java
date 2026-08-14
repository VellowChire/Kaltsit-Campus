package com.byazt.nmd;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.nmd.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 417})
public final class C9172h {

    /* JADX INFO: renamed from: a */
    public final int[] f40727a = new int[10];

    /* JADX INFO: renamed from: vf */
    public int f40728vf;

    /* JADX INFO: renamed from: vf */
    public void m43170vf() {
        this.f40728vf = 0;
        Arrays.fill(this.f40727a, 0);
    }

    /* JADX INFO: renamed from: vf */
    public C9172h m43169vf(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f40727a;
            if (i < iArr.length) {
                this.f40728vf = (1 << i) | this.f40728vf;
                iArr[i] = i2;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43172vf(int i) {
        return ((1 << i) & this.f40728vf) != 0;
    }

    /* JADX INFO: renamed from: a */
    public int m43164a(int i) {
        return this.f40727a[i];
    }

    /* JADX INFO: renamed from: a */
    public int m43163a() {
        return Integer.bitCount(this.f40728vf);
    }

    /* JADX INFO: renamed from: t */
    public int m43167t() {
        if ((this.f40728vf & 2) != 0) {
            return this.f40727a[1];
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    public int m43168t(int i) {
        return (this.f40728vf & 16) != 0 ? this.f40727a[4] : i;
    }

    /* JADX INFO: renamed from: dt */
    public int m43166dt(int i) {
        return (this.f40728vf & 32) != 0 ? this.f40727a[5] : i;
    }

    /* JADX INFO: renamed from: dt */
    public int m43165dt() {
        if ((this.f40728vf & 128) != 0) {
            return this.f40727a[7];
        }
        return 65535;
    }

    /* JADX INFO: renamed from: vf */
    public void m43171vf(C9172h c9172h) {
        for (int i = 0; i < 10; i++) {
            if (c9172h.m43172vf(i)) {
                m43169vf(i, c9172h.m43164a(i));
            }
        }
    }
}
