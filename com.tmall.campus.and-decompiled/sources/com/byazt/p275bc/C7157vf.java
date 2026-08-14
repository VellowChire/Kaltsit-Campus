package com.byazt.p275bc;

import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C12930bg;

/* JADX INFO: renamed from: com.byazt.bc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2152, 16})
public class C7157vf {
    /* JADX INFO: renamed from: vf */
    public static String m29275vf(byte[] bArr, int i) {
        StringBuilder sb = new StringBuilder(".");
        for (int i2 = 0; i2 < bArr.length; i2++) {
            sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            if (i2 > 0 && i2 % i == 0 && i2 != bArr.length - 1) {
                sb.append(C12930bg.f54270j);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static byte[] m29276vf(String str) {
        String strReplaceAll = str.replaceAll("/", "").replaceAll("\\.", "");
        int length = strReplaceAll.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(strReplaceAll.charAt(i), 16) << 4) + Character.digit(strReplaceAll.charAt(i + 1), 16));
        }
        return bArr;
    }
}
