package com.ubix.ssp.p1504ad.p1509e.p1555w;

import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23355a {

    /* JADX INFO: renamed from: a */
    public int f73089a;

    /* JADX INFO: renamed from: b */
    public LinkedHashMap f73090b;

    /* JADX INFO: renamed from: c */
    public String f73091c;

    /* JADX INFO: renamed from: d */
    public HashMap<String, String> f73092d;

    /* JADX INFO: renamed from: e */
    public boolean f73093e;

    public C23355a(Object obj) {
        this.f73090b = new LinkedHashMap();
        this.f73091c = "";
        this.f73092d = new HashMap<>();
        this.f73093e = false;
        this.f73090b.put("URL_KEY_DEFAULT", obj);
        this.f73089a = 0;
    }

    public C23355a(String str) {
        this.f73090b = new LinkedHashMap();
        this.f73091c = "";
        this.f73092d = new HashMap<>();
        this.f73093e = false;
        this.f73090b.put("URL_KEY_DEFAULT", str);
        this.f73089a = 0;
    }

    public C23355a(String str, String str2) {
        this.f73090b = new LinkedHashMap();
        this.f73091c = "";
        this.f73092d = new HashMap<>();
        this.f73093e = false;
        this.f73090b.put("URL_KEY_DEFAULT", str);
        this.f73091c = str2;
        this.f73089a = 0;
    }

    public C23355a(LinkedHashMap linkedHashMap) {
        this.f73090b = new LinkedHashMap();
        this.f73091c = "";
        this.f73092d = new HashMap<>();
        this.f73093e = false;
        this.f73090b.clear();
        this.f73090b.putAll(linkedHashMap);
        this.f73089a = 0;
    }

    public C23355a(LinkedHashMap linkedHashMap, String str) {
        this.f73090b = new LinkedHashMap();
        this.f73091c = "";
        this.f73092d = new HashMap<>();
        this.f73093e = false;
        this.f73090b.clear();
        this.f73090b.putAll(linkedHashMap);
        this.f73091c = str;
        this.f73089a = 0;
    }

    /* JADX INFO: renamed from: a */
    public Object m80324a() {
        return m80325a(this.f73089a);
    }

    /* JADX INFO: renamed from: a */
    public Object m80325a(int i) {
        int i2 = 0;
        for (Object obj : this.f73090b.keySet()) {
            if (i2 == i) {
                return this.f73090b.get(obj);
            }
            i2++;
        }
        return null;
    }
}
