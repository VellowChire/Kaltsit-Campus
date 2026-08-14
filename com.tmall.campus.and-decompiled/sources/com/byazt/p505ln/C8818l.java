package com.byazt.p505ln;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.byazt.ln.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8818l {

    /* JADX INFO: renamed from: a */
    public static final byte[] f39101a;

    /* JADX INFO: renamed from: dt */
    public static final byte[] f39102dt;

    /* JADX INFO: renamed from: i */
    public static final byte[] f39103i;

    /* JADX INFO: renamed from: mj */
    public static final int f39104mj;

    /* JADX INFO: renamed from: t */
    public static final byte[] f39105t;

    /* JADX INFO: renamed from: vf */
    public static final byte[] f39106vf;

    /* JADX INFO: renamed from: w */
    public static final byte[] f39107w;

    static {
        byte[] bArr = {-1, -40, -1};
        f39106vf = bArr;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        f39101a = bArr2;
        byte[] bArr3 = {0, 0, 1, 0};
        f39105t = bArr3;
        byte[] bArrM41034vf = m41034vf("BM");
        f39102dt = bArrM41034vf;
        f39103i = m41034vf("GIF87a");
        f39107w = m41034vf("GIF89a");
        f39104mj = ((Integer) Collections.max(Arrays.asList(Integer.valueOf(bArr.length), Integer.valueOf(bArr2.length), Integer.valueOf(bArr3.length), Integer.valueOf(bArrM41034vf.length), 6))).intValue();
    }

    /* JADX INFO: renamed from: vf */
    public static int m41030vf() {
        return f39104mj;
    }

    /* JADX INFO: renamed from: vf */
    public static final String m41031vf(byte[] bArr) {
        if (m41026a(bArr)) {
            return "jpeg";
        }
        if (m41029t(bArr)) {
            return "png";
        }
        if (m41027dt(bArr)) {
            return "gif";
        }
        if (m41028i(bArr)) {
            return "bmp";
        }
        if (m41035w(bArr)) {
            return "ico";
        }
        return "other";
    }

    /* JADX INFO: renamed from: a */
    private static boolean m41026a(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f39106vf;
        return length >= bArr2.length && m41032vf(bArr, bArr2);
    }

    /* JADX INFO: renamed from: t */
    private static boolean m41029t(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f39101a;
        return length >= bArr2.length && m41032vf(bArr, bArr2);
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m41027dt(byte[] bArr) {
        return (bArr.length >= 6 && m41032vf(bArr, f39103i)) || m41032vf(bArr, f39107w);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m41028i(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f39102dt;
        return length >= bArr2.length && m41032vf(bArr, bArr2);
    }

    /* JADX INFO: renamed from: w */
    private static boolean m41035w(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f39105t;
        return length >= bArr2.length && m41032vf(bArr, bArr2);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m41032vf(byte[] bArr, byte[] bArr2) {
        return m41033vf(bArr, bArr2, 0);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m41033vf(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static byte[] m41034vf(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("ASCII not found!", e);
        }
    }
}
