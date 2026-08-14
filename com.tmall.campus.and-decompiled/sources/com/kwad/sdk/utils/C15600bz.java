package com.kwad.sdk.utils;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bz */
/* JADX INFO: loaded from: classes5.dex */
public final class C15600bz {
    /* JADX INFO: renamed from: aE */
    public static boolean m71285aE(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        for (int i = 0; i < strArrSplit.length && i < strArrSplit2.length; i++) {
            try {
                int i2 = Integer.parseInt(strArrSplit[i]) - Integer.parseInt(strArrSplit2[i]);
                if (i2 > 0) {
                    return true;
                }
                if (i2 < 0) {
                    return false;
                }
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return strArrSplit.length >= strArrSplit2.length;
    }
}
