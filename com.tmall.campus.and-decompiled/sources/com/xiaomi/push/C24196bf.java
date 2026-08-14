package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.bf */
/* JADX INFO: loaded from: classes8.dex */
public class C24196bf {

    /* JADX INFO: renamed from: a */
    public int f76149a;

    /* JADX INFO: renamed from: a */
    public String f76150a;

    /* JADX INFO: renamed from: a */
    public Map<String, String> f76151a = new HashMap();

    /* JADX INFO: renamed from: a */
    public String m84137a() {
        return this.f76150a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.f76149a), this.f76151a.toString(), this.f76150a);
    }
}
