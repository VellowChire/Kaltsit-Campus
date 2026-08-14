package com.anythink.core.common.p121h;

/* JADX INFO: renamed from: com.anythink.core.common.h.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4667i {

    /* JADX INFO: renamed from: a */
    private String f13261a;

    /* JADX INFO: renamed from: b */
    private String f13262b;

    /* JADX INFO: renamed from: c */
    private int f13263c;

    public C4667i(String str, String str2, int i) {
        this.f13261a = str;
        this.f13262b = str2;
        this.f13263c = i;
    }

    /* JADX INFO: renamed from: b */
    private String m10033b() {
        return this.f13261a;
    }

    /* JADX INFO: renamed from: a */
    public final String m10035a() {
        return this.f13262b;
    }

    /* JADX INFO: renamed from: c */
    private int m10034c() {
        return this.f13263c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10036a(C4652bx c4652bx) {
        if (c4652bx != null) {
            int i = c4652bx.f12995a;
            if (i != 2) {
                return i == 3 && c4652bx.m9795n() == this.f13263c;
            }
            return c4652bx.m9576G().equals(this.f13261a);
        }
        return false;
    }
}
