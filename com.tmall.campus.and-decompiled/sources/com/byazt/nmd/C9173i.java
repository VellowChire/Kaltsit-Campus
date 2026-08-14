package com.byazt.nmd;

import com.byazt.p492kw.C8749w;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.nmd.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 73})
public final class C9173i {

    /* JADX INFO: renamed from: vf */
    public static final C8749w f40732vf = C8749w.m40648vf("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: dt */
    public static final String[] f40730dt = {SecureSignatureDefine.SG_KEY_SIGN_DATA, "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: a */
    public static final String[] f40729a = new String[64];

    /* JADX INFO: renamed from: t */
    public static final String[] f40731t = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = f40731t;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = C9649t.m46150vf("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = f40729a;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i3 = 0; i3 <= 0; i3++) {
            int i4 = iArr[i3];
            String[] strArr3 = f40729a;
            strArr3[i4 | 8] = strArr3[i4] + "|PADDED";
        }
        String[] strArr4 = f40729a;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 <= 0; i7++) {
                int i8 = iArr[i7];
                String[] strArr5 = f40729a;
                int i9 = i8 | i6;
                strArr5[i9] = strArr5[i8] + '|' + strArr5[i6];
                strArr5[i9 | 8] = strArr5[i8] + '|' + strArr5[i6] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr6 = f40729a;
            if (i >= strArr6.length) {
                return;
            }
            if (strArr6[i] == null) {
                strArr6[i] = f40731t[i];
            }
            i++;
        }
    }

    private C9173i() {
    }

    /* JADX INFO: renamed from: vf */
    public static IllegalArgumentException m43174vf(String str, Object... objArr) {
        throw new IllegalArgumentException(C9649t.m46150vf(str, objArr));
    }

    /* JADX INFO: renamed from: a */
    public static IOException m43173a(String str, Object... objArr) throws IOException {
        throw new IOException(C9649t.m46150vf(str, objArr));
    }

    /* JADX INFO: renamed from: vf */
    public static String m43176vf(boolean z, int i, int i2, byte b, byte b2) {
        String[] strArr = f40730dt;
        String strM46150vf = b < strArr.length ? strArr[b] : C9649t.m46150vf("0x%02x", Byte.valueOf(b));
        String strM43175vf = m43175vf(b, b2);
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = strM46150vf;
        objArr[4] = strM43175vf;
        return C9649t.m46150vf("%s 0x%08x %5d %-13s %s", objArr);
    }

    /* JADX INFO: renamed from: vf */
    public static String m43175vf(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        if (b != 2 && b != 3) {
            if (b == 4 || b == 6) {
                return b2 == 1 ? "ACK" : f40731t[b2];
            }
            if (b != 7 && b != 8) {
                String[] strArr = f40729a;
                String str = b2 < strArr.length ? strArr[b2] : f40731t[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return f40731t[b2];
    }
}
