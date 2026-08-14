package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.p170c.C4960e;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5012d {

    /* JADX INFO: renamed from: a */
    public static final C5012d f16233a;

    /* JADX INFO: renamed from: b */
    public static final C5012d f16234b;

    /* JADX INFO: renamed from: c */
    String f16235c;

    /* JADX INFO: renamed from: d */
    private final boolean f16236d;

    /* JADX INFO: renamed from: e */
    private final boolean f16237e;

    /* JADX INFO: renamed from: f */
    private final int f16238f;

    /* JADX INFO: renamed from: g */
    private final int f16239g;

    /* JADX INFO: renamed from: h */
    private final boolean f16240h;

    /* JADX INFO: renamed from: i */
    private final boolean f16241i;

    /* JADX INFO: renamed from: j */
    private final boolean f16242j;

    /* JADX INFO: renamed from: k */
    private final int f16243k;

    /* JADX INFO: renamed from: l */
    private final int f16244l;

    /* JADX INFO: renamed from: m */
    private final boolean f16245m;

    /* JADX INFO: renamed from: n */
    private final boolean f16246n;

    /* JADX INFO: renamed from: o */
    private final boolean f16247o;

    static {
        a aVar = new a();
        aVar.f16248a = true;
        f16233a = aVar.m12673a();
        a aVar2 = new a();
        aVar2.f16253f = true;
        long seconds = TimeUnit.SECONDS.toSeconds(2147483647L);
        aVar2.f16251d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
        f16234b = aVar2.m12673a();
    }

    private C5012d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f16236d = z;
        this.f16237e = z2;
        this.f16238f = i;
        this.f16239g = i2;
        this.f16240h = z3;
        this.f16241i = z4;
        this.f16242j = z5;
        this.f16243k = i3;
        this.f16244l = i4;
        this.f16245m = z6;
        this.f16246n = z7;
        this.f16247o = z8;
        this.f16235c = str;
    }

    public C5012d(a aVar) {
        this.f16236d = aVar.f16248a;
        this.f16237e = aVar.f16249b;
        this.f16238f = aVar.f16250c;
        this.f16239g = -1;
        this.f16240h = false;
        this.f16241i = false;
        this.f16242j = false;
        this.f16243k = aVar.f16251d;
        this.f16244l = aVar.f16252e;
        this.f16245m = aVar.f16253f;
        this.f16246n = aVar.f16254g;
        this.f16247o = aVar.f16255h;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12656a() {
        return this.f16236d;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12657b() {
        return this.f16237e;
    }

    /* JADX INFO: renamed from: c */
    public final int m12658c() {
        return this.f16238f;
    }

    /* JADX INFO: renamed from: j */
    private int m12652j() {
        return this.f16239g;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12659d() {
        return this.f16240h;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12660e() {
        return this.f16241i;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12661f() {
        return this.f16242j;
    }

    /* JADX INFO: renamed from: g */
    public final int m12662g() {
        return this.f16243k;
    }

    /* JADX INFO: renamed from: h */
    public final int m12663h() {
        return this.f16244l;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m12664i() {
        return this.f16245m;
    }

    /* JADX INFO: renamed from: k */
    private boolean m12653k() {
        return this.f16246n;
    }

    /* JADX INFO: renamed from: l */
    private boolean m12654l() {
        return this.f16247o;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5012d m12651a(C5029u c5029u) {
        int i;
        int iM12119a;
        String strTrim;
        C5029u c5029u2 = c5029u;
        int iM12818a = c5029u.m12818a();
        int i2 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iM12131b = -1;
        int iM12131b2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iM12131b3 = -1;
        int iM12131b4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i2 < iM12818a) {
            String strM12819a = c5029u2.m12819a(i2);
            String strM12822b = c5029u2.m12822b(i2);
            if (!strM12819a.equalsIgnoreCase("Cache-Control")) {
                if (!strM12819a.equalsIgnoreCase("Pragma")) {
                    i2++;
                    c5029u2 = c5029u;
                }
            } else {
                if (str == null) {
                    str = strM12822b;
                }
                for (i = 0; i < strM12822b.length(); i = iM12119a) {
                    int iM12119a2 = C4960e.m12119a(strM12822b, i, "=,;");
                    String strTrim2 = strM12822b.substring(i, iM12119a2).trim();
                    if (iM12119a2 == strM12822b.length() || strM12822b.charAt(iM12119a2) == ',' || strM12822b.charAt(iM12119a2) == ';') {
                        iM12119a = iM12119a2 + 1;
                        strTrim = null;
                    } else {
                        int iM12118a = C4960e.m12118a(strM12822b, iM12119a2 + 1);
                        if (iM12118a < strM12822b.length() && strM12822b.charAt(iM12118a) == '\"') {
                            int i3 = iM12118a + 1;
                            int iM12119a3 = C4960e.m12119a(strM12822b, i3, "\"");
                            strTrim = strM12822b.substring(i3, iM12119a3);
                            iM12119a = iM12119a3 + 1;
                        } else {
                            iM12119a = C4960e.m12119a(strM12822b, iM12118a, ",;");
                            strTrim = strM12822b.substring(iM12118a, iM12119a).trim();
                        }
                    }
                    if (HttpHeaderConstant.NO_CACHE.equalsIgnoreCase(strTrim2)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(strTrim2)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(strTrim2)) {
                        iM12131b = C4960e.m12131b(strTrim, -1);
                    } else if ("s-maxage".equalsIgnoreCase(strTrim2)) {
                        iM12131b2 = C4960e.m12131b(strTrim, -1);
                    } else if ("private".equalsIgnoreCase(strTrim2)) {
                        z4 = true;
                    } else if (AtomString.ATOM_public.equalsIgnoreCase(strTrim2)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(strTrim2)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(strTrim2)) {
                        iM12131b3 = C4960e.m12131b(strTrim, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(strTrim2)) {
                        iM12131b4 = C4960e.m12131b(strTrim, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(strTrim2)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(strTrim2)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(strTrim2)) {
                        z9 = true;
                    }
                }
                i2++;
                c5029u2 = c5029u;
            }
            z = false;
            while (i < strM12822b.length()) {
            }
            i2++;
            c5029u2 = c5029u;
        }
        return new C5012d(z2, z3, iM12131b, iM12131b2, z4, z5, z6, iM12131b3, iM12131b4, z7, z8, z9, !z ? null : str);
    }

    public final String toString() {
        String string;
        String str = this.f16235c;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f16236d) {
            sb.append("no-cache, ");
        }
        if (this.f16237e) {
            sb.append("no-store, ");
        }
        if (this.f16238f != -1) {
            sb.append("max-age=");
            sb.append(this.f16238f);
            sb.append(", ");
        }
        if (this.f16239g != -1) {
            sb.append("s-maxage=");
            sb.append(this.f16239g);
            sb.append(", ");
        }
        if (this.f16240h) {
            sb.append("private, ");
        }
        if (this.f16241i) {
            sb.append("public, ");
        }
        if (this.f16242j) {
            sb.append("must-revalidate, ");
        }
        if (this.f16243k != -1) {
            sb.append("max-stale=");
            sb.append(this.f16243k);
            sb.append(", ");
        }
        if (this.f16244l != -1) {
            sb.append("min-fresh=");
            sb.append(this.f16244l);
            sb.append(", ");
        }
        if (this.f16245m) {
            sb.append("only-if-cached, ");
        }
        if (this.f16246n) {
            sb.append("no-transform, ");
        }
        if (this.f16247o) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            string = "";
        } else {
            sb.delete(sb.length() - 2, sb.length());
            string = sb.toString();
        }
        this.f16235c = string;
        return string;
    }

    /* JADX INFO: renamed from: m */
    private String m12655m() {
        StringBuilder sb = new StringBuilder();
        if (this.f16236d) {
            sb.append("no-cache, ");
        }
        if (this.f16237e) {
            sb.append("no-store, ");
        }
        if (this.f16238f != -1) {
            sb.append("max-age=");
            sb.append(this.f16238f);
            sb.append(", ");
        }
        if (this.f16239g != -1) {
            sb.append("s-maxage=");
            sb.append(this.f16239g);
            sb.append(", ");
        }
        if (this.f16240h) {
            sb.append("private, ");
        }
        if (this.f16241i) {
            sb.append("public, ");
        }
        if (this.f16242j) {
            sb.append("must-revalidate, ");
        }
        if (this.f16243k != -1) {
            sb.append("max-stale=");
            sb.append(this.f16243k);
            sb.append(", ");
        }
        if (this.f16244l != -1) {
            sb.append("min-fresh=");
            sb.append(this.f16244l);
            sb.append(", ");
        }
        if (this.f16245m) {
            sb.append("only-if-cached, ");
        }
        if (this.f16246n) {
            sb.append("no-transform, ");
        }
        if (this.f16247o) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        boolean f16248a;

        /* JADX INFO: renamed from: b */
        boolean f16249b;

        /* JADX INFO: renamed from: c */
        int f16250c = -1;

        /* JADX INFO: renamed from: d */
        int f16251d = -1;

        /* JADX INFO: renamed from: e */
        int f16252e = -1;

        /* JADX INFO: renamed from: f */
        boolean f16253f;

        /* JADX INFO: renamed from: g */
        boolean f16254g;

        /* JADX INFO: renamed from: h */
        boolean f16255h;

        /* JADX INFO: renamed from: b */
        private a m12667b() {
            this.f16248a = true;
            return this;
        }

        /* JADX INFO: renamed from: c */
        private a m12669c() {
            this.f16249b = true;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12665a(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("maxAge < 0: ".concat(String.valueOf(i)));
            }
            long seconds = timeUnit.toSeconds(i);
            this.f16250c = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12666a(TimeUnit timeUnit) {
            long seconds = timeUnit.toSeconds(2147483647L);
            this.f16251d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12668b(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("minFresh < 0: ".concat(String.valueOf(i)));
            }
            long seconds = timeUnit.toSeconds(i);
            this.f16252e = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        /* JADX INFO: renamed from: d */
        private a m12670d() {
            this.f16253f = true;
            return this;
        }

        /* JADX INFO: renamed from: e */
        private a m12671e() {
            this.f16254g = true;
            return this;
        }

        /* JADX INFO: renamed from: f */
        private a m12672f() {
            this.f16255h = true;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C5012d m12673a() {
            return new C5012d(this);
        }
    }
}
