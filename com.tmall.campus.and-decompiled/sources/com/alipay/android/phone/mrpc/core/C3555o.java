package com.alipay.android.phone.mrpc.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C3555o extends AbstractC3560t {

    /* JADX INFO: renamed from: b */
    public String f4739b;

    /* JADX INFO: renamed from: c */
    public byte[] f4740c;

    /* JADX INFO: renamed from: g */
    public boolean f4744g;

    /* JADX INFO: renamed from: e */
    public ArrayList<Header> f4742e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public Map<String, String> f4743f = new HashMap();

    /* JADX INFO: renamed from: d */
    public String f4741d = "application/x-www-form-urlencoded";

    public C3555o(String str) {
        this.f4739b = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m2182a() {
        return this.f4739b;
    }

    /* JADX INFO: renamed from: a */
    public final void m2183a(String str) {
        this.f4741d = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m2184a(String str, String str2) {
        if (this.f4743f == null) {
            this.f4743f = new HashMap();
        }
        this.f4743f.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m2185a(Header header) {
        this.f4742e.add(header);
    }

    /* JADX INFO: renamed from: a */
    public final void m2186a(boolean z) {
        this.f4744g = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m2187a(byte[] bArr) {
        this.f4740c = bArr;
    }

    /* JADX INFO: renamed from: b */
    public final String m2188b(String str) {
        Map<String, String> map = this.f4743f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m2189b() {
        return this.f4740c;
    }

    /* JADX INFO: renamed from: c */
    public final String m2190c() {
        return this.f4741d;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<Header> m2191d() {
        return this.f4742e;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2192e() {
        return this.f4744g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3555o.class != obj.getClass()) {
            return false;
        }
        C3555o c3555o = (C3555o) obj;
        byte[] bArr = this.f4740c;
        if (bArr == null) {
            if (c3555o.f4740c != null) {
                return false;
            }
        } else if (!bArr.equals(c3555o.f4740c)) {
            return false;
        }
        String str = this.f4739b;
        String str2 = c3555o.f4739b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Map<String, String> map = this.f4743f;
        int iHashCode = ((map == null || !map.containsKey("id")) ? 1 : this.f4743f.get("id").hashCode() + 31) * 31;
        String str = this.f4739b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f4739b, this.f4742e);
    }
}
