package com.huawei.hms.opendevice;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.t */
/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12696t {
    /* JADX INFO: renamed from: a */
    public static boolean m57153a(String... strArr) {
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
        }
        return true;
    }
}
