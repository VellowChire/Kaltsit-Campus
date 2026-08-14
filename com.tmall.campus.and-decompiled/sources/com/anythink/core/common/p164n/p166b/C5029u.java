package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4959d;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5029u {

    /* JADX INFO: renamed from: a */
    private final String[] f16448a;

    public C5029u(a aVar) {
        List<String> list = aVar.f16449a;
        this.f16448a = (String[]) list.toArray(new String[list.size()]);
    }

    private C5029u(String[] strArr) {
        this.f16448a = strArr;
    }

    /* JADX INFO: renamed from: a */
    public final String m12820a(String str) {
        String[] strArr = this.f16448a;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private Date m12815d(String str) {
        String strM12820a = m12820a(str);
        if (strM12820a != null) {
            return C4959d.m12116a(strM12820a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m12818a() {
        return this.f16448a.length / 2;
    }

    /* JADX INFO: renamed from: a */
    public final String m12819a(int i) {
        return this.f16448a[i * 2];
    }

    /* JADX INFO: renamed from: b */
    public final String m12822b(int i) {
        return this.f16448a[(i * 2) + 1];
    }

    /* JADX INFO: renamed from: c */
    private Set<String> m12812c() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int length = this.f16448a.length / 2;
        for (int i = 0; i < length; i++) {
            treeSet.add(m12819a(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    /* JADX INFO: renamed from: d */
    private long m12814d() {
        String[] strArr = this.f16448a;
        long length = strArr.length * 2;
        int length2 = strArr.length;
        for (int i = 0; i < length2; i++) {
            length += (long) this.f16448a[i].length();
        }
        return length;
    }

    /* JADX INFO: renamed from: b */
    public final a m12821b() {
        a aVar = new a();
        Collections.addAll(aVar.f16449a, this.f16448a);
        return aVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5029u) && Arrays.equals(((C5029u) obj).f16448a, this.f16448a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16448a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.f16448a.length / 2;
        for (int i = 0; i < length; i++) {
            sb.append(m12819a(i));
            sb.append(ResponseProtocolType.COMMENT);
            sb.append(m12822b(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    private Map<String, List<String>> m12817e() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int length = this.f16448a.length / 2;
        for (int i = 0; i < length; i++) {
            String lowerCase = m12819a(i).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m12822b(i));
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: a */
    private static String m12810a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C5029u m12809a(String... strArr) {
        String[] strArr2 = (String[]) strArr.clone();
        for (int i = 0; i < strArr2.length; i++) {
            String str = strArr2[i];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i] = str.trim();
        }
        for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
            String str2 = strArr2[i2];
            String str3 = strArr2[i2 + 1];
            m12813c(str2);
            m12811a(str3, str2);
        }
        return new C5029u(strArr2);
    }

    /* JADX INFO: renamed from: a */
    private static C5029u m12808a(Map<String, String> map) {
        if (map == null) {
            throw new NullPointerException("headers == null");
        }
        String[] strArr = new String[map.size() * 2];
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            String strTrim = entry.getKey().trim();
            String strTrim2 = entry.getValue().trim();
            m12813c(strTrim);
            m12811a(strTrim2, strTrim);
            strArr[i] = strTrim;
            strArr[i + 1] = strTrim2;
            i += 2;
        }
        return new C5029u(strArr);
    }

    /* JADX INFO: renamed from: c */
    public static void m12813c(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                throw new IllegalArgumentException(C4955c.m12074a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m12811a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("value for name " + str2 + " == null");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                throw new IllegalArgumentException(C4955c.m12074a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str));
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.u$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        final List<String> f16449a = new ArrayList(20);

        /* JADX INFO: renamed from: a */
        public final a m12830a(String str) {
            int iIndexOf = str.indexOf(SymbolExpUtil.SYMBOL_COLON, 1);
            if (iIndexOf != -1) {
                return m12835c(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
            }
            if (str.startsWith(SymbolExpUtil.SYMBOL_COLON)) {
                return m12835c("", str.substring(1));
            }
            return m12835c("", str);
        }

        /* JADX INFO: renamed from: d */
        private a m12829d(String str) {
            int iIndexOf = str.indexOf(SymbolExpUtil.SYMBOL_COLON);
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(str));
            }
            return m12831a(str.substring(0, iIndexOf).trim(), str.substring(iIndexOf + 1));
        }

        /* JADX INFO: renamed from: a */
        public final a m12831a(String str, String str2) {
            C5029u.m12813c(str);
            C5029u.m12811a(str2, str);
            return m12835c(str, str2);
        }

        /* JADX INFO: renamed from: b */
        public final a m12834b(String str, String str2) {
            C5029u.m12813c(str);
            return m12835c(str, str2);
        }

        /* JADX INFO: renamed from: a */
        private a m12824a(C5029u c5029u) {
            int iM12818a = c5029u.m12818a();
            for (int i = 0; i < iM12818a; i++) {
                m12835c(c5029u.m12819a(i), c5029u.m12822b(i));
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12826a(String str, Date date) {
            m12831a(str, C4959d.m12115a(date));
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12825a(String str, Instant instant) {
            if (instant == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            return m12826a(str, new Date(instant.toEpochMilli()));
        }

        /* JADX INFO: renamed from: b */
        private a m12828b(String str, Date date) {
            m12837d(str, C4959d.m12115a(date));
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12827b(String str, Instant instant) {
            if (instant == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            m12837d(str, C4959d.m12115a(new Date(instant.toEpochMilli())));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m12835c(String str, String str2) {
            this.f16449a.add(str);
            this.f16449a.add(str2.trim());
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m12833b(String str) {
            int i = 0;
            while (i < this.f16449a.size()) {
                if (str.equalsIgnoreCase(this.f16449a.get(i))) {
                    this.f16449a.remove(i);
                    this.f16449a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m12837d(String str, String str2) {
            C5029u.m12813c(str);
            C5029u.m12811a(str2, str);
            m12833b(str);
            m12835c(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final String m12836c(String str) {
            for (int size = this.f16449a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f16449a.get(size))) {
                    return this.f16449a.get(size + 1);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final C5029u m12832a() {
            return new C5029u(this);
        }
    }

    /* JADX INFO: renamed from: e */
    private Instant m12816e(String str) {
        String strM12820a = m12820a(str);
        Date dateM12116a = strM12820a != null ? C4959d.m12116a(strM12820a) : null;
        if (dateM12116a != null) {
            return dateM12116a.toInstant();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m12823b(String str) {
        int length = this.f16448a.length / 2;
        ArrayList arrayList = null;
        for (int i = 0; i < length; i++) {
            if (str.equalsIgnoreCase(m12819a(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m12822b(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }
}
