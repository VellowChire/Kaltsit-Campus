package com.baidu.oauth.sdkbqt.p233a;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5831c {

    /* JADX INFO: renamed from: k */
    public static int f21925k = 1;

    /* JADX INFO: renamed from: a */
    public static String m18723a(String str) {
        int i = f21925k;
        String str2 = "aHR0cHM6Ly9vcGVuYXBpLmJhaWR1LmNvbQ==";
        if (i != 1 && (i == 2 || i == 3)) {
            str2 = "aHR0cHM6Ly9jcTAxLXBhc3Nwb3J0LW1pczAwLmNxMDEuYmFpZHUuY29tOjg1ODM=";
        }
        return m18724b(str2) + m18724b(str);
    }

    /* JADX INFO: renamed from: c */
    public static String m18725c() {
        return m18724b("aHR0cHM6Ly9uc2NsaWNrLmJhaWR1LmNvbS92LmdpZg==");
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList<String> m18726d() {
        ArrayList<String> arrayList = new ArrayList<>(3);
        arrayList.add(m18724b("aHR0cHM6Ly9wYXNzcG9ydC5iYWlkdS5jb20=").replace("https://", ""));
        arrayList.add(m18724b("aHR0cHM6Ly93YXBwYXNzLmJhaWR1LmNvbQ==").replace("https://", ""));
        arrayList.add(m18724b("aHR0cHM6Ly9uc2NsaWNrLmJhaWR1LmNvbS92LmdpZg==").replace("https://", ""));
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static String m18727g() {
        return m18724b("aHR0cHM6Ly93d3cuYmFpZHUuY29t");
    }

    /* JADX INFO: renamed from: b */
    public static String m18724b(String str) {
        return C5835h.m18746b(str);
    }
}
