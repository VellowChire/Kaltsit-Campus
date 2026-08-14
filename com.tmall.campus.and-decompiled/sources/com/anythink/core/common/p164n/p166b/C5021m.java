package com.anythink.core.common.p164n.p166b;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4959d;
import com.anythink.core.common.p164n.p166b.p167a.p176i.C4988a;
import com.anythink.core.p215e.C5263b;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.LongCompanionObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5021m {

    /* JADX INFO: renamed from: a */
    private static final Pattern f16404a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: b */
    private static final Pattern f16405b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: c */
    private static final Pattern f16406c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: d */
    private static final Pattern f16407d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: e */
    private final String f16408e;

    /* JADX INFO: renamed from: f */
    private final String f16409f;

    /* JADX INFO: renamed from: g */
    private final long f16410g;

    /* JADX INFO: renamed from: h */
    private final String f16411h;

    /* JADX INFO: renamed from: i */
    private final String f16412i;

    /* JADX INFO: renamed from: j */
    private final boolean f16413j;

    /* JADX INFO: renamed from: k */
    private final boolean f16414k;

    /* JADX INFO: renamed from: l */
    private final boolean f16415l;

    /* JADX INFO: renamed from: m */
    private final boolean f16416m;

    private C5021m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f16408e = str;
        this.f16409f = str2;
        this.f16410g = j;
        this.f16411h = str3;
        this.f16412i = str4;
        this.f16413j = z;
        this.f16414k = z2;
        this.f16416m = z3;
        this.f16415l = z4;
    }

    public C5021m(a aVar) {
        String str = aVar.f16417a;
        if (str == null) {
            throw new NullPointerException("builder.name == null");
        }
        String str2 = aVar.f16418b;
        if (str2 == null) {
            throw new NullPointerException("builder.value == null");
        }
        String str3 = aVar.f16420d;
        if (str3 == null) {
            throw new NullPointerException("builder.domain == null");
        }
        this.f16408e = str;
        this.f16409f = str2;
        this.f16410g = aVar.f16419c;
        this.f16411h = str3;
        this.f16412i = aVar.f16421e;
        this.f16413j = aVar.f16422f;
        this.f16414k = aVar.f16423g;
        this.f16415l = aVar.f16424h;
        this.f16416m = aVar.f16425i;
    }

    /* JADX INFO: renamed from: a */
    public final String m12732a() {
        return this.f16408e;
    }

    /* JADX INFO: renamed from: b */
    public final String m12733b() {
        return this.f16409f;
    }

    /* JADX INFO: renamed from: c */
    private boolean m12724c() {
        return this.f16415l;
    }

    /* JADX INFO: renamed from: d */
    private long m12725d() {
        return this.f16410g;
    }

    /* JADX INFO: renamed from: e */
    private boolean m12726e() {
        return this.f16416m;
    }

    /* JADX INFO: renamed from: f */
    private String m12727f() {
        return this.f16411h;
    }

    /* JADX INFO: renamed from: g */
    private String m12728g() {
        return this.f16412i;
    }

    /* JADX INFO: renamed from: h */
    private boolean m12729h() {
        return this.f16414k;
    }

    /* JADX INFO: renamed from: i */
    private boolean m12730i() {
        return this.f16413j;
    }

    /* JADX INFO: renamed from: a */
    private boolean m12719a(C5030v c5030v) {
        boolean zM12721a;
        if (this.f16416m) {
            zM12721a = c5030v.f16463m.equals(this.f16411h);
        } else {
            zM12721a = m12721a(c5030v.f16463m, this.f16411h);
        }
        if (!zM12721a) {
            return false;
        }
        String str = this.f16412i;
        String strM12879h = c5030v.m12879h();
        if (strM12879h.equals(str) || (strM12879h.startsWith(str) && (str.endsWith("/") || strM12879h.charAt(str.length()) == '/'))) {
            return !this.f16413j || c5030v.m12874c();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12721a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !C4955c.m12100c(str);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12720a(C5030v c5030v, String str) {
        String strM12879h = c5030v.m12879h();
        if (strM12879h.equals(str)) {
            return true;
        }
        if (strM12879h.startsWith(str)) {
            return str.endsWith("/") || strM12879h.charAt(str.length()) == '/';
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static C5021m m12722b(C5030v c5030v, String str) {
        return m12717a(System.currentTimeMillis(), c5030v, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023f A[PHI: r0
  0x023f: PHI (r0v15 long) = (r0v3 long), (r0v9 long) binds: [B:121:0x023d, B:132:0x0269] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2 A[Catch: IllegalArgumentException -> 0x00bb, TryCatch #1 {IllegalArgumentException -> 0x00bb, blocks: (B:25:0x0088, B:27:0x0092, B:29:0x009e, B:48:0x011e, B:34:0x00c9, B:36:0x00d5, B:39:0x00e2, B:41:0x00ee, B:45:0x0109, B:47:0x0115), top: B:165:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C5021m m12717a(long j, C5030v c5030v, String str) {
        C5030v c5030v2;
        long j2;
        long j3;
        C5021m c5021m;
        String str2;
        String str3;
        String strSubstring;
        char c;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        String str4 = str;
        int length = str.length();
        ?? r3 = 0;
        char c2 = DinamicTokenizer.TokenSEM;
        int iM12067a = C4955c.m12067a(str4, 0, length, DinamicTokenizer.TokenSEM);
        char c3 = C3734a.f5362h;
        int iM12067a2 = C4955c.m12067a(str4, 0, iM12067a, C3734a.f5362h);
        String str5 = null;
        if (iM12067a2 == iM12067a) {
            return null;
        }
        String strM12099c = C4955c.m12099c(str4, 0, iM12067a2);
        if (!strM12099c.isEmpty()) {
            int i5 = -1;
            if (C4955c.m12095b(strM12099c) == -1) {
                boolean z2 = true;
                String strM12099c2 = C4955c.m12099c(str4, iM12067a2 + 1, iM12067a);
                if (C4955c.m12095b(strM12099c2) != -1) {
                    return null;
                }
                int i6 = iM12067a + 1;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                String str6 = null;
                boolean z6 = true;
                long jM12715a = -1;
                long timeInMillis = 253402300799999L;
                while (i6 < length) {
                    int iM12067a3 = C4955c.m12067a(str4, i6, length, c2);
                    int iM12067a4 = C4955c.m12067a(str4, i6, iM12067a3, c3);
                    String strM12099c3 = C4955c.m12099c(str4, i6, iM12067a4);
                    if (iM12067a4 < iM12067a3) {
                        strSubstring = C4955c.m12099c(str4, iM12067a4 + 1, iM12067a3);
                    } else {
                        strSubstring = "";
                    }
                    if (strM12099c3.equalsIgnoreCase("expires")) {
                        try {
                            int length2 = strSubstring.length();
                            int iM12714a = m12714a(strSubstring, r3, length2, r3);
                            Matcher matcher = f16407d.matcher(strSubstring);
                            int iIndexOf = i5;
                            int i7 = iIndexOf;
                            int i8 = i7;
                            int i9 = i8;
                            int i10 = i9;
                            int i11 = i10;
                            ?? r9 = z2;
                            while (iM12714a < length2) {
                                try {
                                    int iM12714a2 = m12714a(strSubstring, iM12714a + 1, length2, r9);
                                    matcher.region(iM12714a, iM12714a2);
                                    if (i7 != -1) {
                                        i2 = -1;
                                        i3 = i9;
                                    } else if (matcher.usePattern(f16407d).matches()) {
                                        i7 = Integer.parseInt(matcher.group((int) r9));
                                        i10 = Integer.parseInt(matcher.group(2));
                                        i11 = Integer.parseInt(matcher.group(3));
                                        i3 = i9;
                                        i9 = i3;
                                        iM12714a = m12714a(strSubstring, iM12714a2 + 1, length2, false);
                                        r9 = 1;
                                    } else {
                                        i3 = i9;
                                        i2 = -1;
                                    }
                                    if (i3 == i2) {
                                        if (matcher.usePattern(f16406c).matches()) {
                                            i3 = Integer.parseInt(matcher.group(1));
                                        } else {
                                            i2 = -1;
                                            if (iIndexOf != i2) {
                                            }
                                            if (i8 == i4) {
                                                i8 = Integer.parseInt(matcher.group(1));
                                            }
                                        }
                                    } else {
                                        if (iIndexOf != i2) {
                                            Pattern pattern = f16405b;
                                            if (matcher.usePattern(pattern).matches()) {
                                                iIndexOf = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                                            } else {
                                                i4 = -1;
                                            }
                                        } else {
                                            i4 = i2;
                                        }
                                        if (i8 == i4 && matcher.usePattern(f16404a).matches()) {
                                            i8 = Integer.parseInt(matcher.group(1));
                                        }
                                    }
                                    i9 = i3;
                                    iM12714a = m12714a(strSubstring, iM12714a2 + 1, length2, false);
                                    r9 = 1;
                                } catch (IllegalArgumentException unused) {
                                    i = -1;
                                    c = DinamicTokenizer.TokenSEM;
                                    z = true;
                                    i6 = iM12067a3 + 1;
                                    i5 = i;
                                    c2 = c;
                                    c3 = C3734a.f5362h;
                                    str4 = str;
                                    z2 = z;
                                    r3 = 0;
                                }
                            }
                            int i12 = i9;
                            if (i8 >= 70 && i8 <= 99) {
                                i8 += 1900;
                            }
                            if (i8 >= 0 && i8 <= 69) {
                                i8 += 2000;
                            }
                            if (i8 < 1601) {
                                throw new IllegalArgumentException();
                            }
                            i = -1;
                            if (iIndexOf == -1) {
                                throw new IllegalArgumentException();
                            }
                            if (i12 <= 0 || i12 > 31) {
                                throw new IllegalArgumentException();
                            }
                            if (i7 < 0 || i7 > 23) {
                                throw new IllegalArgumentException();
                            }
                            int i13 = i10;
                            c = DinamicTokenizer.TokenSEM;
                            if (i13 < 0 || i13 > 59) {
                                throw new IllegalArgumentException();
                            }
                            int i14 = i11;
                            if (i14 < 0 || i14 > 59) {
                                throw new IllegalArgumentException();
                            }
                            try {
                                GregorianCalendar gregorianCalendar = new GregorianCalendar(C4955c.f15670f);
                                gregorianCalendar.setLenient(false);
                                gregorianCalendar.set(1, i8);
                                gregorianCalendar.set(2, iIndexOf - 1);
                                gregorianCalendar.set(5, i12);
                                gregorianCalendar.set(11, i7);
                                gregorianCalendar.set(12, i13);
                                gregorianCalendar.set(13, i14);
                                gregorianCalendar.set(14, 0);
                                timeInMillis = gregorianCalendar.getTimeInMillis();
                                z = true;
                                z5 = true;
                            } catch (NumberFormatException | IllegalArgumentException unused2) {
                                z = true;
                            }
                        } catch (IllegalArgumentException unused3) {
                            c = c2;
                            i = i5;
                        }
                    } else {
                        c = c2;
                        i = i5;
                        if (strM12099c3.equalsIgnoreCase("max-age")) {
                            jM12715a = m12715a(strSubstring);
                            z = true;
                            z5 = true;
                        } else if (!strM12099c3.equalsIgnoreCase(C5263b.a.f18272H)) {
                            z = true;
                            if (strM12099c3.equalsIgnoreCase(FileProvider.ATTR_PATH)) {
                                str6 = strSubstring;
                            } else if (strM12099c3.equalsIgnoreCase("secure")) {
                                z3 = true;
                            } else if (strM12099c3.equalsIgnoreCase("httponly")) {
                                z4 = true;
                            }
                        } else {
                            if (strSubstring.endsWith(".")) {
                                throw new IllegalArgumentException();
                            }
                            if (strSubstring.startsWith(".")) {
                                z = true;
                                try {
                                    strSubstring = strSubstring.substring(1);
                                } catch (IllegalArgumentException unused4) {
                                    continue;
                                }
                            } else {
                                z = true;
                            }
                            String strM12072a = C4955c.m12072a(strSubstring);
                            if (strM12072a == null) {
                                throw new IllegalArgumentException();
                            }
                            str5 = strM12072a;
                            z6 = false;
                        }
                    }
                    i6 = iM12067a3 + 1;
                    i5 = i;
                    c2 = c;
                    c3 = C3734a.f5362h;
                    str4 = str;
                    z2 = z;
                    r3 = 0;
                }
                long j4 = Long.MIN_VALUE;
                if (jM12715a != Long.MIN_VALUE) {
                    if (jM12715a != -1) {
                        j4 = j + (jM12715a <= 9223372036854775L ? jM12715a * 1000 : LongCompanionObject.MAX_VALUE);
                        if (j4 >= j) {
                            j3 = 253402300799999L;
                            if (j4 <= 253402300799999L) {
                                j2 = j4;
                                c5030v2 = c5030v;
                            }
                        } else {
                            j3 = 253402300799999L;
                        }
                        c5030v2 = c5030v;
                        j2 = j3;
                    } else {
                        c5030v2 = c5030v;
                        j2 = timeInMillis;
                    }
                }
                String str7 = c5030v2.f16463m;
                if (str5 == null) {
                    str2 = str7;
                    c5021m = null;
                } else {
                    if (!m12721a(str7, str5)) {
                        return null;
                    }
                    c5021m = null;
                    str2 = str5;
                }
                if (str7.length() != str2.length() && C4988a.m12426a().m12432a(str2) == null) {
                    return c5021m;
                }
                String strSubstring2 = "/";
                String str8 = str6;
                if (str8 == null || !str8.startsWith("/")) {
                    String strM12879h = c5030v.m12879h();
                    int iLastIndexOf = strM12879h.lastIndexOf(47);
                    if (iLastIndexOf != 0) {
                        strSubstring2 = strM12879h.substring(0, iLastIndexOf);
                    }
                    str3 = strSubstring2;
                } else {
                    str3 = str8;
                }
                return new C5021m(strM12099c, strM12099c2, j2, str2, str3, z3, z4, z6, z5);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m12716a(String str, int i) {
        int iM12714a = m12714a(str, 0, i, false);
        Matcher matcher = f16407d.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int iIndexOf = -1;
        int i5 = -1;
        int i6 = -1;
        while (iM12714a < i) {
            int iM12714a2 = m12714a(str, iM12714a + 1, i, true);
            matcher.region(iM12714a, iM12714a2);
            if (i3 == -1 && matcher.usePattern(f16407d).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
                i5 = Integer.parseInt(matcher.group(2));
                i6 = Integer.parseInt(matcher.group(3));
            } else if (i4 == -1 && matcher.usePattern(f16406c).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
            } else if (iIndexOf == -1) {
                Pattern pattern = f16405b;
                if (matcher.usePattern(pattern).matches()) {
                    iIndexOf = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                } else if (i2 == -1 && matcher.usePattern(f16404a).matches()) {
                    i2 = Integer.parseInt(matcher.group(1));
                }
            }
            iM12714a = m12714a(str, iM12714a2 + 1, i, false);
        }
        if (i2 >= 70 && i2 <= 99) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 <= 69) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            throw new IllegalArgumentException();
        }
        if (iIndexOf == -1) {
            throw new IllegalArgumentException();
        }
        if (i4 <= 0 || i4 > 31) {
            throw new IllegalArgumentException();
        }
        if (i3 < 0 || i3 > 23) {
            throw new IllegalArgumentException();
        }
        if (i5 < 0 || i5 > 59) {
            throw new IllegalArgumentException();
        }
        if (i6 < 0 || i6 > 59) {
            throw new IllegalArgumentException();
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(C4955c.f15670f);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, iIndexOf - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    /* JADX INFO: renamed from: a */
    private static int m12714a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    private static long m12715a(String str) {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                if (str.startsWith("-")) {
                    return Long.MIN_VALUE;
                }
                return LongCompanionObject.MAX_VALUE;
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m12723b(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strM12072a = C4955c.m12072a(str);
        if (strM12072a != null) {
            return strM12072a;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: a */
    public static List<C5021m> m12718a(C5030v c5030v, C5029u c5029u) {
        List<String> listM12823b = c5029u.m12823b("Set-Cookie");
        int size = listM12823b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            C5021m c5021mM12717a = m12717a(System.currentTimeMillis(), c5030v, listM12823b.get(i));
            if (c5021mM12717a != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c5021mM12717a);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.m$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        String f16417a;

        /* JADX INFO: renamed from: b */
        String f16418b;

        /* JADX INFO: renamed from: d */
        String f16420d;

        /* JADX INFO: renamed from: f */
        boolean f16422f;

        /* JADX INFO: renamed from: g */
        boolean f16423g;

        /* JADX INFO: renamed from: h */
        boolean f16424h;

        /* JADX INFO: renamed from: i */
        boolean f16425i;

        /* JADX INFO: renamed from: c */
        long f16419c = 253402300799999L;

        /* JADX INFO: renamed from: e */
        String f16421e = "/";

        /* JADX INFO: renamed from: a */
        private a m12736a(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (!str.trim().equals(str)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.f16417a = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12739b(String str) {
            if (str == null) {
                throw new NullPointerException("value == null");
            }
            if (!str.trim().equals(str)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.f16418b = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12735a(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > 253402300799999L) {
                j = 253402300799999L;
            }
            this.f16419c = j;
            this.f16424h = true;
            return this;
        }

        /* JADX INFO: renamed from: c */
        private a m12740c(String str) {
            return m12737a(str, false);
        }

        /* JADX INFO: renamed from: d */
        private a m12742d(String str) {
            return m12737a(str, true);
        }

        /* JADX INFO: renamed from: a */
        private a m12737a(String str, boolean z) {
            if (str == null) {
                throw new NullPointerException("domain == null");
            }
            String strM12072a = C4955c.m12072a(str);
            if (strM12072a == null) {
                throw new IllegalArgumentException("unexpected domain: ".concat(str));
            }
            this.f16420d = strM12072a;
            this.f16425i = z;
            return this;
        }

        /* JADX INFO: renamed from: e */
        private a m12743e(String str) {
            if (!str.startsWith("/")) {
                throw new IllegalArgumentException("path must start with '/'");
            }
            this.f16421e = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12734a() {
            this.f16422f = true;
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12738b() {
            this.f16423g = true;
            return this;
        }

        /* JADX INFO: renamed from: c */
        private C5021m m12741c() {
            return new C5021m(this);
        }
    }

    /* JADX INFO: renamed from: j */
    private String m12731j() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f16408e);
        sb.append(C3734a.f5362h);
        sb.append(this.f16409f);
        if (this.f16415l) {
            if (this.f16410g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(C4959d.m12115a(new Date(this.f16410g)));
            }
        }
        if (!this.f16416m) {
            sb.append("; domain=");
            sb.append(this.f16411h);
        }
        sb.append("; path=");
        sb.append(this.f16412i);
        if (this.f16413j) {
            sb.append("; secure");
        }
        if (this.f16414k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5021m)) {
            return false;
        }
        C5021m c5021m = (C5021m) obj;
        return c5021m.f16408e.equals(this.f16408e) && c5021m.f16409f.equals(this.f16409f) && c5021m.f16411h.equals(this.f16411h) && c5021m.f16412i.equals(this.f16412i) && c5021m.f16410g == this.f16410g && c5021m.f16413j == this.f16413j && c5021m.f16414k == this.f16414k && c5021m.f16415l == this.f16415l && c5021m.f16416m == this.f16416m;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f16408e.hashCode() + 527) * 31) + this.f16409f.hashCode()) * 31) + this.f16411h.hashCode()) * 31) + this.f16412i.hashCode()) * 31;
        long j = this.f16410g;
        return ((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f16413j ? 1 : 0)) * 31) + (!this.f16414k ? 1 : 0)) * 31) + (!this.f16415l ? 1 : 0)) * 31) + (!this.f16416m ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f16408e);
        sb.append(C3734a.f5362h);
        sb.append(this.f16409f);
        if (this.f16415l) {
            if (this.f16410g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(C4959d.m12115a(new Date(this.f16410g)));
            }
        }
        if (!this.f16416m) {
            sb.append("; domain=");
            sb.append(this.f16411h);
        }
        sb.append("; path=");
        sb.append(this.f16412i);
        if (this.f16413j) {
            sb.append("; secure");
        }
        if (this.f16414k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
