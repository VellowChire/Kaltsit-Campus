package com.byazt.p823zt;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.zt.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 16})
public class C11199vf {

    /* JADX INFO: renamed from: vf */
    public static final byte[] f51312vf = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: a */
    public static final byte[] f51311a = {97, 99, 84, 76};

    /* JADX INFO: renamed from: vf */
    public static boolean m54940vf(byte[] bArr) {
        try {
            if (!m54941vf(bArr, f51312vf)) {
                return false;
            }
            int i = 8;
            while (i >= 0) {
                if (i + 12 > bArr.length) {
                    break;
                }
                int iM54939vf = m54939vf(bArr, i);
                byte[] bArr2 = new byte[4];
                System.arraycopy(bArr, i + 4, bArr2, 0, 4);
                int i2 = i + 8;
                if (Arrays.equals(bArr2, f51311a)) {
                    return true;
                }
                i = i2 + iM54939vf + 4;
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m54941vf(byte[] bArr, byte[] bArr2) {
        if (bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static int m54939vf(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
