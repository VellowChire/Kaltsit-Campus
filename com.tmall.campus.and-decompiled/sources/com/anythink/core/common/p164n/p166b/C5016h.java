package com.anythink.core.common.p164n.p166b;

import com.ali.user.open.ucc.util.UccConstants;
import com.alibaba.wireless.security.SecExceptionCode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5016h {

    /* JADX INFO: renamed from: a */
    private final String f16265a;

    /* JADX INFO: renamed from: b */
    private final Map<String, String> f16266b;

    public C5016h(String str, Map<String, String> map) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        }
        if (map == null) {
            throw new NullPointerException("authParams == null");
        }
        this.f16265a = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey() == null ? null : entry.getKey().toLowerCase(Locale.US), entry.getValue());
        }
        this.f16266b = Collections.unmodifiableMap(linkedHashMap);
    }

    private C5016h(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        }
        if (str2 == null) {
            throw new NullPointerException("realm == null");
        }
        this.f16265a = str;
        this.f16266b = Collections.singletonMap(UccConstants.PARAM_REALM, str2);
    }

    /* JADX INFO: renamed from: a */
    private C5016h m12685a(Charset charset) {
        if (charset == null) {
            throw new NullPointerException("charset == null");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.f16266b);
        linkedHashMap.put("charset", charset.name());
        return new C5016h(this.f16265a, linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    private String m12686a() {
        return this.f16265a;
    }

    /* JADX INFO: renamed from: b */
    private Map<String, String> m12687b() {
        return this.f16266b;
    }

    /* JADX INFO: renamed from: c */
    private String m12688c() {
        return this.f16266b.get(UccConstants.PARAM_REALM);
    }

    /* JADX INFO: renamed from: d */
    private Charset m12689d() {
        String str = this.f16266b.get("charset");
        if (str != null) {
            try {
                return Charset.forName(str);
            } catch (Exception unused) {
            }
        }
        return StandardCharsets.ISO_8859_1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5016h)) {
            return false;
        }
        C5016h c5016h = (C5016h) obj;
        return c5016h.f16265a.equals(this.f16265a) && c5016h.f16266b.equals(this.f16266b);
    }

    public final int hashCode() {
        return ((this.f16265a.hashCode() + SecExceptionCode.SEC_ERROR_PKG_VALID_UNKNOWN_ERR) * 31) + this.f16266b.hashCode();
    }

    public final String toString() {
        return this.f16265a + " authParams=" + this.f16266b;
    }
}
