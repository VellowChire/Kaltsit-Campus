package com.meizu.cloud.pushsdk.p1186c.p1189c;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16591c {

    /* JADX INFO: renamed from: a */
    public final String[] f61729a;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final List<String> f61730a = new ArrayList(20);

        /* JADX INFO: renamed from: a */
        public a m72570a(String str, String str2) {
            m72573c(str, str2);
            return m72572b(str, str2);
        }

        /* JADX INFO: renamed from: a */
        public C16591c m72571a() {
            return new C16591c(this);
        }

        /* JADX INFO: renamed from: b */
        public a m72572b(String str, String str2) {
            this.f61730a.add(str);
            this.f61730a.add(str2.trim());
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final void m72573c(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt <= 31 || cCharAt >= 127) {
                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            }
            int length2 = str2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                char cCharAt2 = str2.charAt(i2);
                if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str, str2));
                }
            }
        }
    }

    public C16591c(a aVar) {
        this.f61729a = (String[]) aVar.f61730a.toArray(new String[aVar.f61730a.size()]);
    }

    public C16591c(String[] strArr) {
        this.f61729a = strArr;
    }

    /* JADX INFO: renamed from: a */
    public static C16591c m72561a(String... strArr) {
        if (strArr == null || strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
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
            if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                throw new IllegalArgumentException("Unexpected header: " + str2 + ResponseProtocolType.COMMENT + str3);
            }
        }
        return new C16591c(strArr2);
    }

    /* JADX INFO: renamed from: a */
    public static String m72562a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int m72563a() {
        return this.f61729a.length / 2;
    }

    /* JADX INFO: renamed from: a */
    public String m72564a(int i) {
        return this.f61729a[i * 2];
    }

    /* JADX INFO: renamed from: a */
    public String m72565a(String str) {
        return m72562a(this.f61729a, str);
    }

    /* JADX INFO: renamed from: b */
    public String m72566b(int i) {
        return this.f61729a[(i * 2) + 1];
    }

    /* JADX INFO: renamed from: b */
    public Set<String> m72567b() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int iM72563a = m72563a();
        for (int i = 0; i < iM72563a; i++) {
            treeSet.add(m72564a(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    /* JADX INFO: renamed from: c */
    public a m72568c() {
        a aVar = new a();
        Collections.addAll(aVar.f61730a, this.f61729a);
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int iM72563a = m72563a();
        for (int i = 0; i < iM72563a; i++) {
            sb.append(m72564a(i));
            sb.append(ResponseProtocolType.COMMENT);
            sb.append(m72566b(i));
            sb.append("\n");
        }
        return sb.toString();
    }
}
