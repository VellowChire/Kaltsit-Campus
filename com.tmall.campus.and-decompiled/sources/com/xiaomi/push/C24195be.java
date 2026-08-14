package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.be */
/* JADX INFO: loaded from: classes8.dex */
public class C24195be implements InterfaceC24197bg {

    /* JADX INFO: renamed from: a */
    public final String f76147a;

    /* JADX INFO: renamed from: b */
    public final String f76148b;

    public C24195be(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.f76147a = str;
        this.f76148b = str2;
    }

    @Override // com.xiaomi.push.InterfaceC24197bg
    /* JADX INFO: renamed from: a */
    public String mo84135a() {
        return this.f76147a;
    }

    @Override // com.xiaomi.push.InterfaceC24197bg
    /* JADX INFO: renamed from: b */
    public String mo84136b() {
        return this.f76148b;
    }
}
