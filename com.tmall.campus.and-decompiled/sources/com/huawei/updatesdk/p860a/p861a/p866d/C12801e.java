package com.huawei.updatesdk.p860a.p861a.p866d;

import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12801e {
    /* JADX INFO: renamed from: a */
    private static String m57654a(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m57655a(List<String> list, String str) {
        return m57656a(list, str, (String) null, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static String m57656a(List<String> list, String str, String str2, String str3) {
        return (list == null || list.isEmpty()) ? "" : m57658a((String[]) list.toArray(new String[0]), str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static String m57657a(String[] strArr, String str) {
        return m57658a(strArr, str, (String) null, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static String m57658a(String[] strArr, String str, String str2, String str3) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        String strM57654a = m57654a(str);
        String strM57654a2 = m57654a(str2);
        String strM57654a3 = m57654a(str3);
        StringBuilder sb = new StringBuilder();
        sb.append(strM57654a2);
        sb.append(strArr[0]);
        sb.append(strM57654a3);
        for (int i = 1; i < strArr.length; i++) {
            sb.append(strM57654a);
            sb.append(strM57654a2);
            sb.append(strArr[i]);
            sb.append(strM57654a3);
        }
        return sb.toString();
    }
}
