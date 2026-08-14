package com.huawei.hms.hatool;

import android.util.Pair;
import com.huawei.secure.android.common.encrypt.aes.AesCbc;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.huawei.hms.hatool.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12620d {

    /* JADX INFO: renamed from: a */
    public static final Charset f53281a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static Pair<byte[], String> m56746a(String str) {
        if (str == null || str.length() < 32) {
            return new Pair<>(new byte[0], str);
        }
        String strSubstring = str.substring(0, 32);
        return new Pair<>(HexUtil.hexStr2ByteArray(strSubstring), str.substring(32));
    }

    /* JADX INFO: renamed from: a */
    public static String m56747a(String str, String str2) {
        Pair<byte[], String> pairM56746a = m56746a(str);
        return new String(AesCbc.decrypt(HexUtil.hexStr2ByteArray((String) pairM56746a.second), HexUtil.hexStr2ByteArray(str2), (byte[]) pairM56746a.first), f53281a);
    }

    /* JADX INFO: renamed from: b */
    public static String m56748b(String str, String str2) {
        return HexUtil.byteArray2HexStr(AesCbc.encrypt(str.getBytes(f53281a), HexUtil.hexStr2ByteArray(str2)));
    }
}
