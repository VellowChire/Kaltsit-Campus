package com.anythink.core.common.p164n.p166b.p167a.p170c;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5016h;
import com.anythink.core.common.p164n.p166b.C5021m;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.C5030v;
import com.anythink.core.common.p164n.p166b.InterfaceC5022n;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4960e {

    /* JADX INFO: renamed from: a */
    private static final C5040f f15686a = C5040f.m13154a("\"\\");

    /* JADX INFO: renamed from: b */
    private static final C5040f f15687b = C5040f.m13154a("\t ,=");

    private C4960e() {
    }

    /* JADX INFO: renamed from: a */
    public static long m12120a(C5004af c5004af) {
        return m12122a(c5004af.m12570f().m12820a(Constants.Protocol.CONTENT_LENGTH));
    }

    /* JADX INFO: renamed from: a */
    private static long m12121a(C5029u c5029u) {
        return m12122a(c5029u.m12820a(Constants.Protocol.CONTENT_LENGTH));
    }

    /* JADX INFO: renamed from: a */
    private static long m12122a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12132b(C5004af c5004af) {
        return m12136c(c5004af.m12570f()).contains(AtomString.ATOM__star_);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m12133b(C5029u c5029u) {
        return m12136c(c5029u).contains(AtomString.ATOM__star_);
    }

    /* JADX INFO: renamed from: e */
    private static Set<String> m12139e(C5004af c5004af) {
        return m12136c(c5004af.m12570f());
    }

    /* JADX INFO: renamed from: c */
    private static Set<String> m12136c(C5029u c5029u) {
        Set<String> setEmptySet = Collections.emptySet();
        int iM12818a = c5029u.m12818a();
        for (int i = 0; i < iM12818a; i++) {
            if ("Vary".equalsIgnoreCase(c5029u.m12819a(i))) {
                String strM12822b = c5029u.m12822b(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strM12822b.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    /* JADX INFO: renamed from: c */
    public static C5029u m12134c(C5004af c5004af) {
        C5029u c5029uM12522c = c5004af.m12573i().m12564a().m12522c();
        Set<String> setM12136c = m12136c(c5004af.m12570f());
        if (setM12136c.isEmpty()) {
            return C4955c.f15667c;
        }
        C5029u.a aVar = new C5029u.a();
        int iM12818a = c5029uM12522c.m12818a();
        for (int i = 0; i < iM12818a; i++) {
            String strM12819a = c5029uM12522c.m12819a(i);
            if (setM12136c.contains(strM12819a)) {
                aVar.m12831a(strM12819a, c5029uM12522c.m12822b(i));
            }
        }
        return aVar.m12832a();
    }

    /* JADX INFO: renamed from: a */
    private static C5029u m12123a(C5029u c5029u, C5029u c5029u2) {
        Set<String> setM12136c = m12136c(c5029u2);
        if (setM12136c.isEmpty()) {
            return C4955c.f15667c;
        }
        C5029u.a aVar = new C5029u.a();
        int iM12818a = c5029u.m12818a();
        for (int i = 0; i < iM12818a; i++) {
            String strM12819a = c5029u.m12819a(i);
            if (setM12136c.contains(strM12819a)) {
                aVar.m12831a(strM12819a, c5029u.m12822b(i));
            }
        }
        return aVar.m12832a();
    }

    /* JADX INFO: renamed from: a */
    public static List<C5016h> m12125a(C5029u c5029u, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c5029u.m12818a(); i++) {
            if (str.equalsIgnoreCase(c5029u.m12819a(i))) {
                m12127a(arrayList, new C5037c().mo13085b(c5029u.m12822b(i)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c1, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m12127a(List<C5016h> list, C5037c c5037c) {
        String strM12137d;
        int iM12130b;
        LinkedHashMap linkedHashMap;
        String strM12137d2;
        while (true) {
            String strM12137d3 = null;
            while (true) {
                if (strM12137d3 == null) {
                    m12129a(c5037c);
                    strM12137d3 = m12137d(c5037c);
                    if (strM12137d3 == null) {
                        return;
                    }
                }
                boolean zM12129a = m12129a(c5037c);
                strM12137d = m12137d(c5037c);
                if (strM12137d == null) {
                    if (c5037c.mo13111g()) {
                        list.add(new C5016h(strM12137d3, (Map<String, String>) Collections.emptyMap()));
                        return;
                    }
                    return;
                }
                iM12130b = m12130b(c5037c);
                boolean zM12129a2 = m12129a(c5037c);
                if (zM12129a || (!zM12129a2 && !c5037c.mo13111g())) {
                    linkedHashMap = new LinkedHashMap();
                    int iM12130b2 = iM12130b + m12130b(c5037c);
                    while (true) {
                        if (strM12137d == null) {
                            strM12137d = m12137d(c5037c);
                            if (!m12129a(c5037c)) {
                                iM12130b2 = m12130b(c5037c);
                                if (iM12130b2 == 0) {
                                    if (iM12130b2 > 1 || m12129a(c5037c)) {
                                        return;
                                    }
                                    if (!c5037c.mo13111g() && c5037c.m13092c(0L) == 34) {
                                        strM12137d2 = m12135c(c5037c);
                                    } else {
                                        strM12137d2 = m12137d(c5037c);
                                    }
                                    if (strM12137d2 == null || ((String) linkedHashMap.put(strM12137d, strM12137d2)) != null) {
                                        return;
                                    }
                                    if (!m12129a(c5037c) && !c5037c.mo13111g()) {
                                        return;
                                    } else {
                                        strM12137d = null;
                                    }
                                }
                            }
                        } else if (iM12130b2 == 0) {
                            break;
                        }
                    }
                }
                list.add(new C5016h(strM12137d3, linkedHashMap));
                strM12137d3 = strM12137d;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strM12137d);
            char[] cArr = new char[iM12130b];
            Arrays.fill(cArr, C3734a.f5362h);
            sb.append(new String(cArr));
            list.add(new C5016h(strM12137d3, (Map<String, String>) Collections.singletonMap(null, sb.toString())));
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12129a(C5037c c5037c) {
        boolean z = false;
        while (!c5037c.mo13111g()) {
            byte bM13092c = c5037c.m13092c(0L);
            if (bM13092c != 44) {
                if (bM13092c != 32 && bM13092c != 9) {
                    break;
                }
                c5037c.mo13121k();
            } else {
                c5037c.mo13121k();
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    private static int m12130b(C5037c c5037c) {
        int i = 0;
        while (!c5037c.mo13111g() && c5037c.m13092c(0L) == 61) {
            i++;
            c5037c.mo13121k();
        }
        return i;
    }

    /* JADX INFO: renamed from: c */
    private static String m12135c(C5037c c5037c) {
        if (c5037c.mo13121k() != 34) {
            throw new IllegalArgumentException();
        }
        C5037c c5037c2 = new C5037c();
        while (true) {
            long jMo13093c = c5037c.mo13093c(f15686a);
            if (jMo13093c == -1) {
                return null;
            }
            if (c5037c.m13092c(jMo13093c) == 34) {
                c5037c2.mo11955a(c5037c, jMo13093c);
                c5037c.mo13121k();
                return c5037c2.mo13141u();
            }
            if (c5037c.m13080b() == jMo13093c + 1) {
                return null;
            }
            c5037c2.mo11955a(c5037c, jMo13093c);
            c5037c.mo13121k();
            c5037c2.mo11955a(c5037c, 1L);
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m12137d(C5037c c5037c) {
        try {
            long jMo13093c = c5037c.mo13093c(f15687b);
            if (jMo13093c == -1) {
                jMo13093c = c5037c.m13080b();
            }
            if (jMo13093c != 0) {
                return c5037c.mo13105e(jMo13093c);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m12124a(int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, C3734a.f5362h);
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m12126a(InterfaceC5022n interfaceC5022n, C5030v c5030v, C5029u c5029u) {
        if (interfaceC5022n == InterfaceC5022n.f16426a) {
            return;
        }
        C5021m.m12718a(c5030v, c5029u).isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m12138d(C5004af c5004af) {
        if (c5004af.m12564a().m12520b().equals("HEAD")) {
            return false;
        }
        int iM12567c = c5004af.m12567c();
        return (((iM12567c >= 100 && iM12567c < 200) || iM12567c == 204 || iM12567c == 304) && m12120a(c5004af) == -1 && !"chunked".equalsIgnoreCase(c5004af.m12565a("Transfer-Encoding"))) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static int m12119a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static int m12118a(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public static int m12131b(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12128a(C5004af c5004af, C5029u c5029u, C5002ad c5002ad) {
        for (String str : m12136c(c5004af.m12570f())) {
            if (!Objects.equals(c5029u.m12823b(str), c5002ad.m12521b(str))) {
                return false;
            }
        }
        return true;
    }
}
