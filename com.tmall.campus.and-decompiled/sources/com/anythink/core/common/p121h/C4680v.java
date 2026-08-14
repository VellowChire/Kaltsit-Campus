package com.anythink.core.common.p121h;

import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.anythink.core.common.h.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C4680v {

    /* JADX INFO: renamed from: a */
    private final String f13557a;

    /* JADX INFO: renamed from: b */
    private final String f13558b;

    /* JADX INFO: renamed from: c */
    private String f13559c;

    /* JADX INFO: renamed from: d */
    private Map<String, String> f13560d;

    /* JADX INFO: renamed from: e */
    private boolean f13561e;

    /* JADX INFO: renamed from: f */
    private String f13562f = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: g */
    private String f13563g;

    public C4680v(String str, String str2) {
        this.f13557a = str;
        this.f13558b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m10390a() {
        return this.f13557a;
    }

    /* JADX INFO: renamed from: b */
    public final String m10393b() {
        return this.f13558b;
    }

    /* JADX INFO: renamed from: c */
    public final String m10395c() {
        return this.f13559c;
    }

    /* JADX INFO: renamed from: d */
    public final Map<String, String> m10397d() {
        return this.f13560d;
    }

    /* JADX INFO: renamed from: h */
    private boolean m10389h() {
        return this.f13561e;
    }

    /* JADX INFO: renamed from: e */
    public final void m10398e() {
        this.f13561e = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m10391a(String str) {
        this.f13559c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m10392a(Map<String, String> map) {
        this.f13560d = map;
    }

    /* JADX INFO: renamed from: b */
    public final void m10394b(String str) {
        this.f13562f = str;
    }

    /* JADX INFO: renamed from: f */
    public final String m10399f() {
        return this.f13562f;
    }

    /* JADX INFO: renamed from: g */
    public final String m10400g() {
        return this.f13563g;
    }

    /* JADX INFO: renamed from: c */
    public final void m10396c(String str) {
        this.f13563g = str;
    }
}
