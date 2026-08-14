package com.huawei.hms.push;

import android.os.Bundle;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.push.c */
/* JADX INFO: compiled from: BundleUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12701c {
    /* JADX INFO: renamed from: a */
    public static byte[] m57179a(Bundle bundle, String str) {
        try {
            byte[] byteArray = bundle.getByteArray(str);
            return byteArray == null ? new byte[0] : byteArray;
        } catch (Exception e) {
            HMSLog.m57339i("BundleUtil", "getByteArray exception" + e.getMessage());
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m57180b(Bundle bundle, String str) {
        try {
            return bundle.getString(str);
        } catch (Exception e) {
            HMSLog.m57339i("BundleUtil", "getString exception" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m57181c(Bundle bundle, String str) {
        try {
            String string = bundle.getString(str);
            return string == null ? "" : string;
        } catch (Exception e) {
            HMSLog.m57339i("BundleUtil", "getString exception" + e.getMessage());
            return "";
        }
    }
}
