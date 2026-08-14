package com.octopus.p1218ad;

import com.ali.user.mobile.login.action.LoginResActions;

/* JADX INFO: renamed from: com.octopus.ad.b */
/* JADX INFO: compiled from: AdSize.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17094b {

    /* JADX INFO: renamed from: a */
    public static final C17094b f62769a = new C17094b(320, 50, "320x50_mb");

    /* JADX INFO: renamed from: b */
    public static final C17094b f62770b = new C17094b(468, 60, "468x60_as");

    /* JADX INFO: renamed from: c */
    public static final C17094b f62771c = new C17094b(320, 100, "320x100_as");

    /* JADX INFO: renamed from: d */
    public static final C17094b f62772d = new C17094b(LoginResActions.LoginFailCode.AUTO_LOGIN_LIMIT, 90, "728x90_as");

    /* JADX INFO: renamed from: e */
    public static final C17094b f62773e = new C17094b(300, 250, "300x250_as");

    /* JADX INFO: renamed from: f */
    public static final C17094b f62774f = new C17094b(160, 600, "160x600_as");

    /* JADX INFO: renamed from: g */
    public static final C17094b f62775g = new C17094b(-1, -2, "smart_banner");

    /* JADX INFO: renamed from: h */
    public static final C17094b f62776h = new C17094b(-3, -4, "fluid");

    /* JADX INFO: renamed from: i */
    public static final C17094b f62777i = new C17094b(-3, 0, "search_v2");

    /* JADX INFO: renamed from: j */
    private final int f62778j;

    /* JADX INFO: renamed from: k */
    private final int f62779k;

    /* JADX INFO: renamed from: l */
    private final String f62780l;

    public C17094b(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i == -1 ? "FULL" : String.valueOf(i));
        sb.append("x");
        sb.append(i2 == -2 ? "AUTO" : String.valueOf(i2));
        sb.append("_as");
        this(i, i2, sb.toString());
    }

    private C17094b(int i, int i2, String str) {
        if (i < 0 && i != -1 && i != -3) {
            throw new IllegalArgumentException("Invalid width for AdSize: " + i);
        }
        if (i2 < 0 && i2 != -2 && i2 != -4) {
            throw new IllegalArgumentException("Invalid height for AdSize: " + i2);
        }
        this.f62778j = i;
        this.f62779k = i2;
        this.f62780l = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C17094b)) {
            return false;
        }
        C17094b c17094b = (C17094b) obj;
        return this.f62778j == c17094b.f62778j && this.f62779k == c17094b.f62779k && this.f62780l.equals(c17094b.f62780l);
    }

    public int hashCode() {
        return this.f62780l.hashCode();
    }

    public String toString() {
        return this.f62780l;
    }
}
