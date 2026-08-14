package com.cmic.sso.sdk;

import com.mobile.auth.O000o;
import com.mobile.auth.O0O000o;
import com.mobile.auth.O0O0O;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.cmic.sso.sdk.a */
/* JADX INFO: loaded from: classes4.dex */
public class C11513a {

    /* JADX INFO: renamed from: a */
    private ConcurrentHashMap<String, Object> f52458a;

    public C11513a(int i) {
        this.f52458a = new ConcurrentHashMap<>(i);
    }

    /* JADX INFO: renamed from: a */
    public O0O000o m55677a() {
        O0O000o o0O000o = (O0O000o) this.f52458a.get("logBean");
        return o0O000o != null ? o0O000o : new O0O000o();
    }

    /* JADX INFO: renamed from: a */
    public void m55678a(O000o o000o) {
        if (o000o != null) {
            this.f52458a.put("current_config", o000o);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55679a(O0O000o o0O000o) {
        if (o0O000o != null) {
            this.f52458a.put("logBean", o0O000o);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55680a(String str, int i) {
        if (str != null) {
            this.f52458a.put(str, Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55681a(String str, long j) {
        if (str != null) {
            this.f52458a.put(str, Long.valueOf(j));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55682a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.f52458a.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m55683a(String str, boolean z) {
        if (str != null) {
            this.f52458a.put(str, Boolean.valueOf(z));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55684a(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return;
        }
        this.f52458a.put(str, bArr);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m55685a(String str) {
        if (str != null) {
            return (byte[]) this.f52458a.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int m55686b(String str, int i) {
        return (str == null || !this.f52458a.containsKey(str)) ? i : ((Integer) this.f52458a.get(str)).intValue();
    }

    /* JADX INFO: renamed from: b */
    public long m55687b(String str, long j) {
        return (str == null || !this.f52458a.containsKey(str)) ? j : ((Long) this.f52458a.get(str)).longValue();
    }

    /* JADX INFO: renamed from: b */
    public O000o m55688b() {
        O000o o000o = (O000o) this.f52458a.get("current_config");
        if (o000o != null) {
            return o000o;
        }
        O0O0O.O000000o("UmcConfigBean为空", "请核查");
        return new O000o.O000000o().O000000o();
    }

    /* JADX INFO: renamed from: b */
    public String m55689b(String str) {
        return m55690b(str, "");
    }

    /* JADX INFO: renamed from: b */
    public String m55690b(String str, String str2) {
        return (str == null || !this.f52458a.containsKey(str)) ? str2 : (String) this.f52458a.get(str);
    }

    /* JADX INFO: renamed from: b */
    public boolean m55691b(String str, boolean z) {
        return (str == null || !this.f52458a.containsKey(str)) ? z : ((Boolean) this.f52458a.get(str)).booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public int m55692c(String str) {
        return m55686b(str, 0);
    }
}
