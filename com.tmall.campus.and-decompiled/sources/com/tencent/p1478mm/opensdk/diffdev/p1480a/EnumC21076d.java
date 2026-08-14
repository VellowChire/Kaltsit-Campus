package com.tencent.p1478mm.opensdk.diffdev.p1480a;

/* JADX INFO: renamed from: com.tencent.mm.opensdk.diffdev.a.d */
/* JADX INFO: loaded from: classes7.dex */
public enum EnumC21076d {
    UUID_EXPIRED(402),
    UUID_CANCELED(403),
    UUID_SCANED(404),
    UUID_CONFIRM(405),
    UUID_KEEP_CONNECT(408),
    UUID_ERROR(500);


    /* JADX INFO: renamed from: a */
    private int f71390a;

    EnumC21076d(int i) {
        this.f71390a = i;
    }

    /* JADX INFO: renamed from: a */
    public int m78637a() {
        return this.f71390a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UUIDStatusCode:" + this.f71390a;
    }
}
