package com.baidu.passbqt.http;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class HttpHashMap {

    /* JADX INFO: renamed from: a */
    public Map<String, String> f22035a = new HashMap();

    /* JADX INFO: renamed from: a */
    public Map m18852a() {
        return this.f22035a;
    }

    /* JADX INFO: renamed from: a */
    public void m18853a(String str, String str2) {
        this.f22035a.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m18854a(Map<? extends String, ? extends String> map) {
        this.f22035a.putAll(map);
    }
}
