package com.baidu.oauth.sdkbqt.p233a;

import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5830b {

    /* JADX INFO: renamed from: d */
    public static LinkedHashMap<String, String> f21923d;

    /* JADX INFO: renamed from: e */
    public static LinkedHashMap<String, String> f21924e = new LinkedHashMap<>(2);

    static {
        f21923d = new LinkedHashMap<>(6);
        f21923d.put("Y29tLmJhaWR1LnNhcGkyLiguKik=", "ZGUzMDhkNzk3M2I1MTcxODgzMzMzYTk3MjUzMzI3ZTQ=");
        f21923d.put("Y29tLmJhaWR1LnNlYXJjaGJveA==", "YzJiMGI0OTdkMDM4OWU2ZGUxNTA1ZTdmZDhmNGQ1Mzk=");
        f21923d.put("Y29tLmJhaWR1LkJhaWR1TWFw", "YzJiMGI0OTdkMDM4OWU2ZGUxNTA1ZTdmZDhmNGQ1Mzk=");
        f21923d.put("Y29tLmJhaWR1Lm5ldGRpc2s=", "YWU1ODIxNDQwZmFiNWUxYTYxYTAyNWYwMTRiZDg5NzI=");
        f21923d.put("Y29tLmJhaWR1LnRpZWJh", "NjczMDA0Y2YyZjZlZmRlYzIzODVjODExNmMxZThjMTQ=");
        f21923d.put("Y29tLmJhaWR1Lmhhb2thbg==", "N2ZkMzcyNzg1MmQyOWViNmY0MjgzOTg4ZGMwZDYxNTA=");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>(6);
        for (String str : f21923d.keySet()) {
            linkedHashMap.put(C5835h.m18746b(str), C5835h.m18746b(f21923d.get(str)));
        }
        f21923d = linkedHashMap;
        Object[] array = linkedHashMap.keySet().toArray();
        f21924e.put(array[0].toString(), f21923d.get(array[0]));
        f21924e.put(array[1].toString(), f21923d.get(array[1]));
    }
}
