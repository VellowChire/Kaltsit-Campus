package com.anythink.core.common.p164n.p166b;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p176i.C4988a;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5030v {

    /* JADX INFO: renamed from: a */
    static final String f16450a = " \"':;<=>@[]^`{}|/\\?#";

    /* JADX INFO: renamed from: b */
    static final String f16451b = " \"':;<=>@[]^`{}|/\\?#";

    /* JADX INFO: renamed from: c */
    static final String f16452c = " \"<>^`{}|/\\?#";

    /* JADX INFO: renamed from: d */
    static final String f16453d = "[]";

    /* JADX INFO: renamed from: e */
    static final String f16454e = " \"'<>#";

    /* JADX INFO: renamed from: f */
    static final String f16455f = " \"'<>#&=";

    /* JADX INFO: renamed from: g */
    static final String f16456g = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";

    /* JADX INFO: renamed from: h */
    static final String f16457h = "\\^`{|}";

    /* JADX INFO: renamed from: i */
    static final String f16458i = " \"':;<=>@[]^`{}|/\\?#&!$(),~";

    /* JADX INFO: renamed from: j */
    static final String f16459j = "";

    /* JADX INFO: renamed from: k */
    static final String f16460k = " \"#<>\\^`{|}";

    /* JADX INFO: renamed from: o */
    private static final char[] f16461o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: l */
    final String f16462l;

    /* JADX INFO: renamed from: m */
    final String f16463m;

    /* JADX INFO: renamed from: n */
    final int f16464n;

    /* JADX INFO: renamed from: p */
    private final String f16465p;

    /* JADX INFO: renamed from: q */
    private final String f16466q;

    /* JADX INFO: renamed from: r */
    private final List<String> f16467r;

    /* JADX INFO: renamed from: s */
    private final List<String> f16468s;

    /* JADX INFO: renamed from: t */
    private final String f16469t;

    /* JADX INFO: renamed from: u */
    private final String f16470u;

    public C5030v(a aVar) {
        this.f16462l = aVar.f16472a;
        this.f16465p = m12846a(aVar.f16473b, false);
        this.f16466q = m12846a(aVar.f16474c, false);
        this.f16463m = aVar.f16475d;
        this.f16464n = aVar.m12920a();
        this.f16467r = m12847a(aVar.f16477f, false);
        List<String> list = aVar.f16478g;
        this.f16468s = list != null ? m12847a(list, true) : null;
        String str = aVar.f16479h;
        this.f16469t = str != null ? m12846a(str, false) : null;
        this.f16470u = aVar.toString();
    }

    /* JADX INFO: renamed from: m */
    private URL m12860m() {
        try {
            return new URL(this.f16470u);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m12872b() {
        return this.f16462l;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12874c() {
        return this.f16462l.equals("https");
    }

    /* JADX INFO: renamed from: d */
    public final String m12875d() {
        if (this.f16465p.isEmpty()) {
            return "";
        }
        int length = this.f16462l.length() + 3;
        String str = this.f16470u;
        return this.f16470u.substring(length, C4955c.m12068a(str, length, str.length(), ":@"));
    }

    /* JADX INFO: renamed from: n */
    private String m12861n() {
        return this.f16465p;
    }

    /* JADX INFO: renamed from: e */
    public final String m12876e() {
        if (this.f16466q.isEmpty()) {
            return "";
        }
        return this.f16470u.substring(this.f16470u.indexOf(58, this.f16462l.length() + 3) + 1, this.f16470u.indexOf(64));
    }

    /* JADX INFO: renamed from: o */
    private String m12862o() {
        return this.f16466q;
    }

    /* JADX INFO: renamed from: f */
    public final String m12877f() {
        return this.f16463m;
    }

    /* JADX INFO: renamed from: g */
    public final int m12878g() {
        return this.f16464n;
    }

    /* JADX INFO: renamed from: a */
    public static int m12838a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX INFO: renamed from: p */
    private int m12863p() {
        return this.f16467r.size();
    }

    /* JADX INFO: renamed from: h */
    public final String m12879h() {
        int iIndexOf = this.f16470u.indexOf(47, this.f16462l.length() + 3);
        String str = this.f16470u;
        return this.f16470u.substring(iIndexOf, C4955c.m12068a(str, iIndexOf, str.length(), "?#"));
    }

    /* JADX INFO: renamed from: a */
    public static void m12850a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(list.get(i));
        }
    }

    /* JADX INFO: renamed from: i */
    public final List<String> m12880i() {
        int iIndexOf = this.f16470u.indexOf(47, this.f16462l.length() + 3);
        String str = this.f16470u;
        int iM12068a = C4955c.m12068a(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iM12068a) {
            int i = iIndexOf + 1;
            int iM12067a = C4955c.m12067a(this.f16470u, i, iM12068a, DXTemplateNamePathUtil.DIR);
            arrayList.add(this.f16470u.substring(i, iM12067a));
            iIndexOf = iM12067a;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    private List<String> m12864q() {
        return this.f16467r;
    }

    /* JADX INFO: renamed from: j */
    public final String m12881j() {
        if (this.f16468s == null) {
            return null;
        }
        int iIndexOf = this.f16470u.indexOf(63) + 1;
        String str = this.f16470u;
        return this.f16470u.substring(iIndexOf, C4955c.m12067a(str, iIndexOf, str.length(), '#'));
    }

    /* JADX INFO: renamed from: b */
    public static void m12854b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append(C3734a.f5362h);
                sb.append(str2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m12853b(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final String m12882k() {
        if (this.f16468s == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m12854b(sb, this.f16468s);
        return sb.toString();
    }

    /* JADX INFO: renamed from: r */
    private int m12865r() {
        List<String> list = this.f16468s;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    private String m12856e(String str) {
        List<String> list = this.f16468s;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            if (str.equals(this.f16468s.get(i))) {
                return this.f16468s.get(i + 1);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private Set<String> m12866s() {
        if (this.f16468s == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.f16468s.size();
        for (int i = 0; i < size; i += 2) {
            linkedHashSet.add(this.f16468s.get(i));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* JADX INFO: renamed from: f */
    private List<String> m12857f(String str) {
        if (this.f16468s == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f16468s.size();
        for (int i = 0; i < size; i += 2) {
            if (str.equals(this.f16468s.get(i))) {
                arrayList.add(this.f16468s.get(i + 1));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private String m12841a(int i) {
        List<String> list = this.f16468s;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        return list.get(i * 2);
    }

    /* JADX INFO: renamed from: b */
    private String m12852b(int i) {
        List<String> list = this.f16468s;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        return list.get((i * 2) + 1);
    }

    /* JADX INFO: renamed from: t */
    private String m12867t() {
        if (this.f16469t == null) {
            return null;
        }
        return this.f16470u.substring(this.f16470u.indexOf(35) + 1);
    }

    /* JADX INFO: renamed from: u */
    private String m12868u() {
        return this.f16469t;
    }

    /* JADX INFO: renamed from: l */
    public final String m12883l() {
        a aVarM12858g = m12858g("/...");
        aVarM12858g.f16473b = m12845a("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        aVarM12858g.f16474c = m12845a("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return aVarM12858g.m12924b().toString();
    }

    /* JADX INFO: renamed from: c */
    public final C5030v m12873c(String str) {
        a aVarM12858g = m12858g(str);
        if (aVarM12858g != null) {
            return aVarM12858g.m12924b();
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    private a m12869v() {
        a aVar = new a();
        aVar.f16472a = this.f16462l;
        aVar.f16473b = m12875d();
        aVar.f16474c = m12876e();
        aVar.f16475d = this.f16463m;
        aVar.f16476e = this.f16464n != m12838a(this.f16462l) ? this.f16464n : -1;
        aVar.f16477f.clear();
        aVar.f16477f.addAll(m12880i());
        aVar.m12923b(m12881j());
        aVar.f16479h = this.f16469t == null ? null : this.f16470u.substring(this.f16470u.indexOf(35) + 1);
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    private a m12858g(String str) {
        try {
            return new a().m12921a(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private static C5030v m12859h(String str) {
        try {
            return m12855d(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C5030v m12855d(String str) {
        return new a().m12921a((C5030v) null, str).m12924b();
    }

    /* JADX INFO: renamed from: a */
    private static C5030v m12840a(URL url) {
        return m12859h(url.toString());
    }

    /* JADX INFO: renamed from: a */
    private static C5030v m12839a(URI uri) {
        return m12859h(uri.toString());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5030v) && ((C5030v) obj).f16470u.equals(this.f16470u);
    }

    public final int hashCode() {
        return this.f16470u.hashCode();
    }

    public final String toString() {
        return this.f16470u;
    }

    /* JADX INFO: renamed from: w */
    private String m12870w() {
        if (C4955c.m12100c(this.f16463m)) {
            return null;
        }
        return C4988a.m12426a().m12432a(this.f16463m);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.v$a */
    public static final class a {

        /* JADX INFO: renamed from: i */
        static final String f16471i = "Invalid URL host";

        /* JADX INFO: renamed from: a */
        String f16472a;

        /* JADX INFO: renamed from: d */
        String f16475d;

        /* JADX INFO: renamed from: f */
        final List<String> f16477f;

        /* JADX INFO: renamed from: g */
        List<String> f16478g;

        /* JADX INFO: renamed from: h */
        String f16479h;

        /* JADX INFO: renamed from: b */
        String f16473b = "";

        /* JADX INFO: renamed from: c */
        String f16474c = "";

        /* JADX INFO: renamed from: e */
        int f16476e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f16477f = arrayList;
            arrayList.add("");
        }

        /* JADX INFO: renamed from: c */
        private a m12896c(String str) {
            if (str.equalsIgnoreCase("http")) {
                this.f16472a = "http";
            } else if (str.equalsIgnoreCase("https")) {
                this.f16472a = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        private a m12899d(String str) {
            this.f16473b = C5030v.m12845a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        /* JADX INFO: renamed from: e */
        private a m12902e(String str) {
            if (str == null) {
                throw new NullPointerException("encodedUsername == null");
            }
            this.f16473b = C5030v.m12845a(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
            return this;
        }

        /* JADX INFO: renamed from: f */
        private a m12905f(String str) {
            this.f16474c = C5030v.m12845a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        /* JADX INFO: renamed from: g */
        private a m12906g(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPassword == null");
            }
            this.f16474c = C5030v.m12845a(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12922a(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strM12903e = m12903e(str, 0, str.length());
            if (strM12903e == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.f16475d = strM12903e;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12884a(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: ".concat(String.valueOf(i)));
            }
            this.f16476e = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final int m12920a() {
            int i = this.f16476e;
            return i != -1 ? i : C5030v.m12838a(this.f16472a);
        }

        /* JADX INFO: renamed from: h */
        private a m12907h(String str) {
            if (str == null) {
                throw new NullPointerException("pathSegment == null");
            }
            m12889a(str, 0, str.length(), false, false);
            return this;
        }

        /* JADX INFO: renamed from: i */
        private a m12908i(String str) {
            if (str == null) {
                throw new NullPointerException("pathSegments == null");
            }
            return m12887a(str, false);
        }

        /* JADX INFO: renamed from: j */
        private a m12909j(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPathSegment == null");
            }
            m12889a(str, 0, str.length(), false, true);
            return this;
        }

        /* JADX INFO: renamed from: k */
        private a m12910k(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPathSegments == null");
            }
            return m12887a(str, true);
        }

        /* JADX INFO: renamed from: a */
        private a m12887a(String str, boolean z) {
            int i = 0;
            do {
                int iM12068a = C4955c.m12068a(str, i, str.length(), "/\\");
                m12889a(str, i, iM12068a, iM12068a < str.length(), z);
                i = iM12068a + 1;
            } while (i <= str.length());
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12885a(int i, String str) {
            if (str == null) {
                throw new NullPointerException("pathSegment == null");
            }
            String strM12842a = C5030v.m12842a(str, 0, str.length(), C5030v.f16452c, false, false, false, true, null);
            if (m12918s(strM12842a) || m12919t(strM12842a)) {
                throw new IllegalArgumentException("unexpected path segment: ".concat(str));
            }
            this.f16477f.set(i, strM12842a);
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12892b(int i, String str) {
            if (str == null) {
                throw new NullPointerException("encodedPathSegment == null");
            }
            String strM12842a = C5030v.m12842a(str, 0, str.length(), C5030v.f16452c, true, false, false, true, null);
            this.f16477f.set(i, strM12842a);
            if (m12918s(strM12842a) || m12919t(strM12842a)) {
                throw new IllegalArgumentException("unexpected path segment: ".concat(str));
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12891b(int i) {
            this.f16477f.remove(i);
            if (this.f16477f.isEmpty()) {
                this.f16477f.add("");
            }
            return this;
        }

        /* JADX INFO: renamed from: l */
        private a m12911l(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPath == null");
            }
            if (!str.startsWith("/")) {
                throw new IllegalArgumentException("unexpected encodedPath: ".concat(str));
            }
            m12888a(str, 0, str.length());
            return this;
        }

        /* JADX INFO: renamed from: m */
        private a m12912m(String str) {
            this.f16478g = str != null ? C5030v.m12853b(C5030v.m12845a(str, C5030v.f16454e, false, false, true, true)) : null;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m12923b(String str) {
            this.f16478g = str != null ? C5030v.m12853b(C5030v.m12845a(str, C5030v.f16454e, true, false, true, true)) : null;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12886a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (this.f16478g == null) {
                this.f16478g = new ArrayList();
            }
            this.f16478g.add(C5030v.m12845a(str, C5030v.f16456g, false, false, true, true));
            this.f16478g.add(str2 != null ? C5030v.m12845a(str2, C5030v.f16456g, false, false, true, true) : null);
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12893b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.f16478g == null) {
                this.f16478g = new ArrayList();
            }
            this.f16478g.add(C5030v.m12845a(str, C5030v.f16455f, true, false, true, true));
            this.f16478g.add(str2 != null ? C5030v.m12845a(str2, C5030v.f16455f, true, false, true, true) : null);
            return this;
        }

        /* JADX INFO: renamed from: n */
        private a m12913n(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (this.f16478g == null) {
                return this;
            }
            m12915p(C5030v.m12845a(str, C5030v.f16456g, false, false, true, true));
            return this;
        }

        /* JADX INFO: renamed from: o */
        private a m12914o(String str) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.f16478g == null) {
                return this;
            }
            m12915p(C5030v.m12845a(str, C5030v.f16455f, true, false, true, true));
            return this;
        }

        /* JADX INFO: renamed from: p */
        private void m12915p(String str) {
            for (int size = this.f16478g.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.f16478g.get(size))) {
                    this.f16478g.remove(size + 1);
                    this.f16478g.remove(size);
                    if (this.f16478g.isEmpty()) {
                        this.f16478g = null;
                        return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: q */
        private a m12916q(String str) {
            this.f16479h = str != null ? C5030v.m12845a(str, "", false, false, false, false) : null;
            return this;
        }

        /* JADX INFO: renamed from: r */
        private a m12917r(String str) {
            this.f16479h = str != null ? C5030v.m12845a(str, "", true, false, false, false) : null;
            return this;
        }

        /* JADX INFO: renamed from: c */
        private a m12895c() {
            int size = this.f16477f.size();
            for (int i = 0; i < size; i++) {
                this.f16477f.set(i, C5030v.m12845a(this.f16477f.get(i), C5030v.f16453d, true, true, false, true));
            }
            List<String> list = this.f16478g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.f16478g.get(i2);
                    if (str != null) {
                        this.f16478g.set(i2, C5030v.m12845a(str, C5030v.f16457h, true, true, true, true));
                    }
                }
            }
            String str2 = this.f16479h;
            if (str2 != null) {
                this.f16479h = C5030v.m12845a(str2, C5030v.f16460k, true, true, false, false);
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C5030v m12924b() {
            if (this.f16472a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f16475d == null) {
                throw new IllegalStateException("host == null");
            }
            return new C5030v(this);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f16472a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f16473b.isEmpty() || !this.f16474c.isEmpty()) {
                sb.append(this.f16473b);
                if (!this.f16474c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f16474c);
                }
                sb.append(DinamicTokenizer.TokenDLR);
            }
            String str2 = this.f16475d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f16475d);
                    sb.append(']');
                } else {
                    sb.append(this.f16475d);
                }
            }
            if (this.f16476e != -1 || this.f16472a != null) {
                int iM12920a = m12920a();
                String str3 = this.f16472a;
                if (str3 == null || iM12920a != C5030v.m12838a(str3)) {
                    sb.append(':');
                    sb.append(iM12920a);
                }
            }
            C5030v.m12850a(sb, this.f16477f);
            if (this.f16478g != null) {
                sb.append('?');
                C5030v.m12854b(sb, this.f16478g);
            }
            if (this.f16479h != null) {
                sb.append('#');
                sb.append(this.f16479h);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: a */
        public final a m12921a(C5030v c5030v, String str) {
            int i;
            int iM12068a;
            int i2;
            char c;
            char cCharAt;
            int iM12066a = C4955c.m12066a(str, 0, str.length());
            int iM12096b = C4955c.m12096b(str, iM12066a, str.length());
            char c2 = ':';
            byte b = -1;
            if (iM12096b - iM12066a < 2 || (((cCharAt = str.charAt(iM12066a)) < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z'))) {
                i = -1;
            } else {
                int i3 = iM12066a + 1;
                while (true) {
                    if (i3 >= iM12096b) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i3);
                    if ((cCharAt2 >= 'a' && cCharAt2 <= 'z') || ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || ((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '+' || cCharAt2 == '-' || cCharAt2 == '.'))) {
                        i3++;
                    } else if (cCharAt2 == ':') {
                        i = i3;
                    }
                }
                i = -1;
            }
            if (i != -1) {
                if (str.regionMatches(true, iM12066a, "https:", 0, 6)) {
                    this.f16472a = "https";
                    iM12066a += 6;
                } else if (str.regionMatches(true, iM12066a, "http:", 0, 5)) {
                    this.f16472a = "http";
                    iM12066a += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i) + DXBindingXConstant.SINGLE_QUOTE);
                }
            } else if (c5030v != null) {
                this.f16472a = c5030v.f16462l;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int iM12894c = m12894c(str, iM12066a, iM12096b);
            byte b2 = InterfaceC5106c.f17082c;
            byte b3 = 35;
            if (iM12894c >= 2 || c5030v == null || !c5030v.f16462l.equals(this.f16472a)) {
                boolean z = false;
                boolean z2 = false;
                int i4 = iM12066a + iM12894c;
                while (true) {
                    iM12068a = C4955c.m12068a(str, i4, iM12096b, "@/\\?#");
                    byte bCharAt = iM12068a != iM12096b ? str.charAt(iM12068a) : b;
                    if (bCharAt == b || bCharAt == b3 || bCharAt == 47 || bCharAt == 92 || bCharAt == b2) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z) {
                            int iM12067a = C4955c.m12067a(str, i4, iM12068a, c2);
                            i2 = iM12068a;
                            String strM12842a = C5030v.m12842a(str, i4, iM12067a, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strM12842a = this.f16473b + "%40" + strM12842a;
                            }
                            this.f16473b = strM12842a;
                            if (iM12067a != i2) {
                                this.f16474c = C5030v.m12842a(str, iM12067a + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i2 = iM12068a;
                            this.f16474c += "%40" + C5030v.m12842a(str, i4, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i4 = i2 + 1;
                        b3 = 35;
                        c2 = ':';
                        b = -1;
                        b2 = InterfaceC5106c.f17082c;
                    }
                }
                int iM12898d = m12898d(str, i4, iM12068a);
                int i5 = iM12898d + 1;
                if (i5 < iM12068a) {
                    this.f16475d = m12903e(str, i4, iM12898d);
                    int iM12904f = m12904f(str, i5, iM12068a);
                    this.f16476e = iM12904f;
                    if (iM12904f == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i5, iM12068a) + Typography.quote);
                    }
                } else {
                    this.f16475d = m12903e(str, i4, iM12898d);
                    this.f16476e = C5030v.m12838a(this.f16472a);
                }
                if (this.f16475d == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i4, iM12898d) + Typography.quote);
                }
                iM12066a = iM12068a;
            } else {
                this.f16473b = c5030v.m12875d();
                this.f16474c = c5030v.m12876e();
                this.f16475d = c5030v.f16463m;
                this.f16476e = c5030v.f16464n;
                this.f16477f.clear();
                this.f16477f.addAll(c5030v.m12880i());
                if (iM12066a == iM12096b || str.charAt(iM12066a) == '#') {
                    m12923b(c5030v.m12881j());
                }
            }
            int iM12068a2 = C4955c.m12068a(str, iM12066a, iM12096b, "?#");
            m12888a(str, iM12066a, iM12068a2);
            if (iM12068a2 >= iM12096b || str.charAt(iM12068a2) != '?') {
                c = '#';
            } else {
                c = '#';
                int iM12067a2 = C4955c.m12067a(str, iM12068a2, iM12096b, '#');
                this.f16478g = C5030v.m12853b(C5030v.m12842a(str, iM12068a2 + 1, iM12067a2, C5030v.f16454e, true, false, true, true, null));
                iM12068a2 = iM12067a2;
            }
            if (iM12068a2 < iM12096b && str.charAt(iM12068a2) == c) {
                this.f16479h = C5030v.m12842a(str, iM12068a2 + 1, iM12096b, "", true, false, false, false, null);
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        private void m12888a(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f16477f.clear();
                this.f16477f.add("");
                i++;
            } else {
                List<String> list = this.f16477f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = C4955c.m12068a(str, i3, i2, "/\\");
                boolean z = i < i2;
                m12889a(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private void m12889a(String str, int i, int i2, boolean z, boolean z2) {
            String strM12842a = C5030v.m12842a(str, i, i2, C5030v.f16452c, z2, false, false, true, null);
            if (m12918s(strM12842a)) {
                return;
            }
            if (m12919t(strM12842a)) {
                m12901d();
                return;
            }
            if (this.f16477f.get(r11.size() - 1).isEmpty()) {
                this.f16477f.set(r11.size() - 1, strM12842a);
            } else {
                this.f16477f.add(strM12842a);
            }
            if (z) {
                this.f16477f.add("");
            }
        }

        /* JADX INFO: renamed from: s */
        private static boolean m12918s(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        /* JADX INFO: renamed from: t */
        private static boolean m12919t(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* JADX INFO: renamed from: d */
        private void m12901d() {
            if (this.f16477f.remove(r0.size() - 1).isEmpty() && !this.f16477f.isEmpty()) {
                this.f16477f.set(r0.size() - 1, "");
            } else {
                this.f16477f.add("");
            }
        }

        /* JADX INFO: renamed from: b */
        private static int m12890b(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: c */
        private static int m12894c(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        /* JADX INFO: renamed from: d */
        private static int m12898d(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        /* JADX INFO: renamed from: e */
        private static String m12903e(String str, int i, int i2) {
            return C4955c.m12072a(C5030v.m12843a(str, i, i2, false));
        }

        /* JADX INFO: renamed from: f */
        private static int m12904f(String str, int i, int i2) {
            int i3;
            try {
                i3 = Integer.parseInt(C5030v.m12842a(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }

        /* JADX INFO: renamed from: c */
        private a m12897c(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (this.f16478g != null) {
                m12915p(C5030v.m12845a(str, C5030v.f16456g, false, false, true, true));
            }
            if (this.f16478g == null) {
                this.f16478g = new ArrayList();
            }
            this.f16478g.add(C5030v.m12845a(str, C5030v.f16456g, false, false, true, true));
            this.f16478g.add(str2 != null ? C5030v.m12845a(str2, C5030v.f16456g, false, false, true, true) : null);
            return this;
        }

        /* JADX INFO: renamed from: d */
        private a m12900d(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.f16478g != null) {
                m12915p(C5030v.m12845a(str, C5030v.f16455f, true, false, true, true));
            }
            if (this.f16478g == null) {
                this.f16478g = new ArrayList();
            }
            this.f16478g.add(C5030v.m12845a(str, C5030v.f16455f, true, false, true, true));
            this.f16478g.add(str2 != null ? C5030v.m12845a(str2, C5030v.f16455f, true, false, true, true) : null);
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m12846a(String str, boolean z) {
        return m12843a(str, 0, str.length(), z);
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m12847a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m12846a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static String m12843a(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                C5037c c5037c = new C5037c();
                c5037c.mo13086b(str, i, i3);
                m12849a(c5037c, str, i3, i2, z);
                return c5037c.mo13141u();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m12849a(C5037c c5037c, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iM12065a = C4955c.m12065a(str.charAt(i + 1));
                int iM12065a2 = C4955c.m12065a(str.charAt(i3));
                if (iM12065a != -1 && iM12065a2 != -1) {
                    c5037c.mo13125l((iM12065a << 4) + iM12065a2);
                    i = i3;
                }
            } else if (iCodePointAt == 43 && z) {
                c5037c.mo13125l(32);
            } else {
                c5037c.mo13129m(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12851a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && C4955c.m12065a(str.charAt(i + 1)) != -1 && C4955c.m12065a(str.charAt(i3)) != -1;
    }

    /* JADX INFO: renamed from: a */
    public static String m12842a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || m12851a(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3)))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                C5037c c5037c = new C5037c();
                c5037c.mo13086b(str, i, iCharCount);
                C5037c c5037c2 = null;
                while (iCharCount < i2) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            c5037c.mo13085b(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && z4) || str2.indexOf(iCodePointAt2) != -1 || (iCodePointAt2 == 37 && (!z || (z2 && !m12851a(str, iCharCount, i2)))))) {
                            if (c5037c2 == null) {
                                c5037c2 = new C5037c();
                            }
                            if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                                c5037c2.mo13129m(iCodePointAt2);
                            } else {
                                c5037c2.mo13087b(str, iCharCount, Character.charCount(iCodePointAt2) + iCharCount, charset);
                            }
                            while (!c5037c2.mo13111g()) {
                                byte bMo13121k = c5037c2.mo13121k();
                                c5037c.mo13125l(37);
                                char[] cArr = f16461o;
                                c5037c.mo13125l((int) cArr[((bMo13121k & 255) >> 4) & 15]);
                                c5037c.mo13125l((int) cArr[bMo13121k & 15]);
                            }
                        } else {
                            c5037c.mo13129m(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return c5037c.mo13141u();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX INFO: renamed from: a */
    private static void m12848a(C5037c c5037c, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        C5037c c5037c2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    c5037c.mo13085b(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !m12851a(str, i, i2)))))) {
                    if (c5037c2 == null) {
                        c5037c2 = new C5037c();
                    }
                    if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                        c5037c2.mo13129m(iCodePointAt);
                    } else {
                        c5037c2.mo13087b(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!c5037c2.mo13111g()) {
                        byte bMo13121k = c5037c2.mo13121k();
                        c5037c.mo13125l(37);
                        char[] cArr = f16461o;
                        c5037c.mo13125l((int) cArr[((bMo13121k & 255) >> 4) & 15]);
                        c5037c.mo13125l((int) cArr[bMo13121k & 15]);
                    }
                } else {
                    c5037c.mo13129m(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m12844a(String str, String str2, boolean z, Charset charset) {
        return m12842a(str, 0, str.length(), str2, z, false, true, true, charset);
    }

    /* JADX INFO: renamed from: a */
    public static String m12845a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m12842a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    /* JADX INFO: renamed from: a */
    public final URI m12871a() {
        a aVar = new a();
        aVar.f16472a = this.f16462l;
        aVar.f16473b = m12875d();
        aVar.f16474c = m12876e();
        aVar.f16475d = this.f16463m;
        aVar.f16476e = this.f16464n != m12838a(this.f16462l) ? this.f16464n : -1;
        aVar.f16477f.clear();
        aVar.f16477f.addAll(m12880i());
        aVar.m12923b(m12881j());
        aVar.f16479h = this.f16469t == null ? null : this.f16470u.substring(this.f16470u.indexOf(35) + 1);
        int size = aVar.f16477f.size();
        for (int i = 0; i < size; i++) {
            aVar.f16477f.set(i, m12845a(aVar.f16477f.get(i), f16453d, true, true, false, true));
        }
        List<String> list = aVar.f16478g;
        if (list != null) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str = aVar.f16478g.get(i2);
                if (str != null) {
                    aVar.f16478g.set(i2, m12845a(str, f16457h, true, true, true, true));
                }
            }
        }
        String str2 = aVar.f16479h;
        if (str2 != null) {
            aVar.f16479h = m12845a(str2, f16460k, true, true, false, false);
        }
        String string = aVar.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }
}
