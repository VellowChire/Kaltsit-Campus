package com.p1450ta.utdid2.android.utils;

import android.content.Context;
import android.text.TextUtils;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class PhoneInfoUtils {
    private static boolean mPrivacyMode = false;

    public static void setPrivacyMode(boolean z) {
        mPrivacyMode = z;
    }

    public static boolean isPrivacyMode() {
        return mPrivacyMode;
    }

    public static String getUniqueID() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bytes = IntUtils.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = IntUtils.getBytes(iNanoTime);
        byte[] bytes3 = IntUtils.getBytes(iNextInt);
        byte[] bytes4 = IntUtils.getBytes(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return Base64.encodeToString(bArr, 2);
    }

    public static String getImei(Context context) {
        String yunOSUuid = StringUtils.isEmpty(null) ? getYunOSUuid() : null;
        return StringUtils.isEmpty(yunOSUuid) ? getUniqueID() : yunOSUuid;
    }

    private static String getYunOSUuid() {
        String str = SystemProperties.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = SystemProperties.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? getYunOSTVUuid() : str;
    }

    private static String getYunOSTVUuid() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    @Deprecated
    public static String getImsi(Context context) {
        return "";
    }
}
