package com.p1574uc.webview.internal.setup.component;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.bykv.p828vk.component.ttvideo.log.LiveError;
import com.p1574uc.webview.internal.C23765d;
import com.p1574uc.webview.internal.setup.C23803g;
import com.p1574uc.webview.internal.setup.component.C23773c;
import com.p1574uc.webview.internal.setup.component.C23788r;
import com.p1574uc.webview.internal.setup.component.InterfaceC23775e;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23774d {

    /* JADX INFO: renamed from: a */
    static final boolean f74412a;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$h */
    /* JADX INFO: compiled from: U4Source */
    public static class h extends C23788r.a {
    }

    static {
        f74412a = C23765d.m81793a("debug.uc.patch.log", 0) > 1;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$d */
    /* JADX INFO: compiled from: U4Source */
    public static class d extends h {

        /* JADX INFO: renamed from: a */
        private final String f74417a;

        public d(String str) {
            this(str, (String) null);
        }

        public d(String str, int i) {
            this(str, Integer.toString(i));
        }

        public d(String str, String str2) {
            this.f74417a = str == null ? "" : str;
            if (str2 != null) {
                this.f74543d[0] = str2;
            }
        }

        public String toString() {
            return this.f74417a;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$j */
    /* JADX INFO: compiled from: U4Source */
    public static class j extends d {
        public j(String str, int i) {
            super(str, i);
        }

        private j(C23773c.e eVar, int i) {
            super("", eVar.f74406b);
            int i2 = eVar.f74405a;
            if (i2 != i) {
                this.f74543d[1] = Integer.toBinaryString(eVar.f74405a) + SymbolExpUtil.SYMBOL_COLON + Integer.toBinaryString(i);
            } else {
                this.f74543d[1] = Integer.toBinaryString(i2);
            }
            m82014e(C23773c.m81886b() ? 1L : 0L);
            C23795y.m82064b();
            m82010b();
        }

        public j(C23773c.e eVar, int i, String str) {
            this(eVar, i);
            this.f74543d[2] = str;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$k */
    /* JADX INFO: compiled from: U4Source */
    public static class k extends d {
        public k(C23773c.g gVar, int i) {
            super(C23774d.m81896a(gVar, i), gVar.f74406b);
            m82011b(gVar.f74411g ? 1L : 0L);
            m82012c(i);
            m82013d(C23773c.f74400d ? 1L : 0L);
            m82014e(C23773c.m81886b() ? 1L : 0L);
            C23795y.m82064b();
            m82010b();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b extends d {

        /* JADX INFO: renamed from: a */
        final boolean f74414a;

        /* JADX INFO: renamed from: b */
        final boolean f74415b;

        /* JADX INFO: renamed from: c */
        final int f74416c;

        public b(boolean z, boolean z2, boolean z3, int i, boolean z4) {
            super("", (String) null);
            this.f74414a = z2;
            this.f74415b = z3;
            this.f74416c = i;
            m82009a(z ? 1L : 0L);
            m82011b(z2 ? 1L : 0L);
            m82012c(z3 ? 1L : 0L);
            m82013d(z4 ? 1L : 0L);
            m82014e(i);
            C23795y.m82064b();
            m82010b();
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23774d.d
        public final String toString() {
            if (C23774d.f74412a) {
                return "CheckUpgradeCB: {foundNewPkg: " + this.f74543d[0] + ", allFound: " + this.f74543d[1] + ", baseFound: " + this.f74543d[2] + ", timeout: " + this.f74543d[3] + ", tryCount: " + this.f74543d[4] + ", net: " + this.f74543d[5] + C3781i.f5608d;
            }
            StringBuilder sb = new StringBuilder(this.f74543d[0]);
            for (int i = 1; i < this.f74543d.length; i++) {
                sb.append(DinamicTokenizer.TokenCMA);
                sb.append(this.f74543d[i]);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$f */
    /* JADX INFO: compiled from: U4Source */
    public static class f extends h {

        /* JADX INFO: renamed from: a */
        protected final C23786p f74418a;

        /* JADX INFO: renamed from: b */
        protected C23776f f74419b;

        public f(C23784n c23784n) {
            this(c23784n.f74509a, c23784n.f74512d);
        }

        public f(C23786p c23786p, C23776f c23776f) {
            this.f74418a = c23786p;
            this.f74419b = c23776f;
            m82009a(c23786p.f74528b);
            m81900c();
        }

        public f(C23784n c23784n, String str) {
            this(c23784n.f74509a, c23784n.f74512d);
            this.f74543d[5] = str;
        }

        /* JADX INFO: renamed from: c */
        private void m81900c() {
            C23776f c23776f = this.f74419b;
            if (c23776f == null) {
                return;
            }
            String str = c23776f.f74440i;
            String[] strArr = this.f74543d;
            strArr[1] = str;
            strArr[2] = c23776f.f74441j;
            File file = c23776f.f74434c;
            if (file != null && file.isFile()) {
                m82013d(this.f74419b.f74434c.length());
            }
            this.f74543d[4] = this.f74419b.f74438g;
        }

        /* JADX INFO: renamed from: a */
        public void mo81899a() {
            m81900c();
        }

        public String toString() {
            if (C23774d.f74412a) {
                if (this.f74419b == null) {
                    return this.f74418a.f74527a + "(" + this.f74418a.f74532f + ")";
                }
                return this.f74418a.f74527a + "(" + this.f74419b + ")";
            }
            C23776f c23776f = this.f74419b;
            if (c23776f != null && c23776f.f74434c != null) {
                return this.f74418a.f74527a + "↓";
            }
            return this.f74418a.f74527a;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a extends f {

        /* JADX INFO: renamed from: c */
        private final long f74413c;

        public a(C23784n c23784n) {
            this(c23784n.f74509a, c23784n.f74512d);
        }

        private a(C23786p c23786p, C23776f c23776f) {
            super(c23786p, c23776f);
            this.f74413c = System.currentTimeMillis();
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23774d.f
        /* JADX INFO: renamed from: a */
        public final void mo81899a() {
            super.mo81899a();
            m82014e(System.currentTimeMillis() - this.f74413c);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$e */
    /* JADX INFO: compiled from: U4Source */
    public static class e extends f {
        public e(C23784n c23784n, int i) {
            this(c23784n.f74509a, c23784n.f74512d, i);
        }

        private e(C23786p c23786p, C23776f c23776f, int i) {
            super(c23786p, c23776f);
            Arrays.fill(this.f74543d, (Object) null);
            m82009a(c23786p.f74528b);
            m82011b(i);
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23774d.f
        public final String toString() {
            return "error: " + this.f74543d[1] + ", " + super.toString();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$g */
    /* JADX INFO: compiled from: U4Source */
    public static class g extends h {

        /* JADX INFO: renamed from: a */
        protected final C23784n[] f74420a;

        public g(Collection<C23784n> collection) {
            this.f74420a = (C23784n[]) collection.toArray(new C23784n[collection.size()]);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            int i = 0;
            while (true) {
                C23784n[] c23784nArr = this.f74420a;
                if (i >= c23784nArr.length) {
                    break;
                }
                C23784n c23784n = c23784nArr[i];
                if (c23784n != null) {
                    sb.append(c23784n.f74509a.f74528b);
                    sb.append(DinamicTokenizer.TokenCMA);
                    if (c23784n.m82003e()) {
                        sb2.append(c23784n.f74509a.f74528b);
                        sb2.append(DinamicTokenizer.TokenCMA);
                    }
                    C23776f c23776f = c23784n.f74512d;
                    if (c23776f != null) {
                        sb3.append(c23776f.m81915d());
                        if (!c23784n.m82002d()) {
                            sb3.append('.');
                            sb3.append(c23784n.f74512d.f74438g);
                        }
                        sb3.append(DinamicTokenizer.TokenCMA);
                    }
                }
                i++;
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
                this.f74543d[0] = sb.toString();
            }
            if (sb2.length() > 0) {
                sb2.setLength(sb2.length() - 1);
                this.f74543d[1] = sb2.toString();
            }
            if (sb3.length() > 0) {
                sb3.setLength(sb3.length() - 1);
                this.f74543d[2] = sb3.toString();
            }
        }

        /* JADX INFO: renamed from: a */
        public String mo81901a() {
            return ", ";
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (C23784n c23784n : this.f74420a) {
                C23774d.m81898a(sb, c23784n);
            }
            sb.append(mo81901a());
            sb.setLength(sb.length() - 2);
            sb.append(']');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$m */
    /* JADX INFO: compiled from: U4Source */
    public static class m extends g {

        /* JADX INFO: renamed from: b */
        final int f74424b;

        public m(Collection<C23784n> collection, int i) {
            super(collection);
            this.f74424b = i;
            m82014e(i);
            C23795y.m82064b();
            m82010b();
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23774d.g
        /* JADX INFO: renamed from: a */
        public final String mo81901a() {
            return "res: " + C23774d.m81895a(this.f74424b) + super.mo81901a();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$l */
    /* JADX INFO: compiled from: U4Source */
    public static class l extends h {

        /* JADX INFO: renamed from: a */
        private final C23793w f74422a;

        /* JADX INFO: renamed from: b */
        private final int f74423b;

        public l(C23793w c23793w, int i) {
            this.f74422a = c23793w;
            this.f74423b = i;
            m82009a(c23793w.f74570c.f74509a.f74528b);
            C23776f c23776f = c23793w.f74570c.f74512d;
            if (c23776f != null) {
                this.f74543d[1] = c23776f.m81915d() + "." + c23793w.f74570c.f74512d.f74438g;
            }
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (C23784n c23784n : c23793w.f74569b.f74449b) {
                if (c23784n.f74512d != null) {
                    sb.append(c23784n.f74509a.f74528b);
                    sb.append(DinamicTokenizer.TokenCMA);
                    sb2.append(c23784n.f74512d.m81915d());
                    sb2.append(DinamicTokenizer.TokenCMA);
                }
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
                sb2.setLength(sb2.length() - 1);
            }
            this.f74543d[2] = sb.toString();
            this.f74543d[3] = sb2.toString();
            m82014e(i);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            C23774d.m81898a(sb, this.f74422a.f74570c);
            for (C23784n c23784n : this.f74422a.f74569b.f74449b) {
                C23774d.m81898a(sb, c23784n);
            }
            sb.append("res: ");
            sb.append(C23774d.m81895a(this.f74423b));
            sb.append(", ");
            sb.setLength(sb.length() - 2);
            sb.append(']');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$n */
    /* JADX INFO: compiled from: U4Source */
    public static class n extends h {

        /* JADX INFO: renamed from: a */
        protected final C23793w f74425a;

        /* JADX INFO: renamed from: b */
        private final int f74426b;

        /* JADX INFO: renamed from: c */
        private final int f74427c;

        /* JADX INFO: renamed from: e */
        private final File f74428e;

        public n(C23793w c23793w) {
            this(c23793w, (byte) 0);
        }

        public n(C23793w c23793w, boolean z) {
            this(c23793w, (byte) 0);
            m82014e(z ? 1L : 0L);
        }

        private n(C23793w c23793w, byte b) {
            this(c23793w, LiveError.PARSE_JSON, LiveError.PARSE_JSON, null);
        }

        public n(C23793w c23793w, int i, int i2, File file) {
            this.f74425a = c23793w;
            this.f74426b = i;
            this.f74427c = i2;
            this.f74428e = file;
            m82009a(c23793w.f74572e);
            m82011b(c23793w.f74570c.f74509a.f74528b);
            if (c23793w.f74569b.f74450c.f74455a != null) {
                m82012c(r6.f74509a.f74528b);
            }
            if (c23793w.f74569b.f74450c.f74456b != null) {
                m82013d(r6.f74509a.f74528b);
            }
            if (i != -100000) {
                this.f74543d[4] = i + SymbolExpUtil.SYMBOL_COLON + i2;
            }
            C23776f c23776f = c23793w.f74570c.f74512d;
            if (c23776f != null) {
                this.f74543d[5] = c23776f.m81914c();
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(DinamicTokenizer.TokenLBR);
            sb.append(this.f74425a.f74572e);
            sb.append(':');
            sb.append('[');
            sb.append(this.f74425a.f74569b.f74450c);
            sb.append(", ");
            sb.append(this.f74425a.f74570c);
            if (this.f74428e != null) {
                sb.append(", ");
                sb.append(C23774d.f74412a ? this.f74428e : this.f74428e.getName());
            }
            sb.append(']');
            if (this.f74426b != -100000) {
                sb.append(", res: ");
                sb.append(this.f74426b);
                sb.append(", err: ");
                sb.append(this.f74427c);
            }
            sb.append(DinamicTokenizer.TokenRBR);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$i */
    /* JADX INFO: compiled from: U4Source */
    public static class i extends n {

        /* JADX INFO: renamed from: b */
        private final long f74421b;

        public i(C23793w c23793w) {
            super(c23793w);
            this.f74421b = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: a */
        public final void m81902a() {
            m82014e(System.currentTimeMillis() - this.f74421b);
            C23776f c23776f = this.f74425a.f74570c.f74512d;
            if (c23776f != null) {
                this.f74543d[5] = c23776f.m81914c();
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.d$c */
    /* JADX INFO: compiled from: U4Source */
    public static class c extends d {
        public c(List<String> list, Map<String, String> map, boolean z, int i) {
            super("PkgNames: " + C23795y.m82059a(list) + ", settings: " + C23795y.m82060a(map), z ? 1 : 0);
            m82011b((long) i);
            m82012c(C23773c.m81886b() ? 1L : 0L);
            C23795y.m82064b();
            m82014e(1L);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81897a(String str, int i2, h hVar) {
        int iM81904b = InterfaceC23775e.a.m81904b(i2);
        if (C23778h.m81925a(iM81904b)) {
            return;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "";
        objArr[1] = InterfaceC23775e.a.m81903a(i2);
        Object obj = hVar;
        if (hVar == null) {
            obj = "";
        }
        objArr[2] = obj;
        objArr[3] = null;
        C23778h.m81921a(iM81904b, str, "%s[%s] %s", objArr);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m81896a(C23773c.g gVar, int i2) {
        String str;
        Locale locale = Locale.getDefault();
        Object[] objArr = new Object[5];
        objArr[0] = C23803g.m82121a(gVar.f74406b);
        objArr[1] = gVar.f74407c;
        objArr[2] = gVar.f74408d;
        objArr[3] = Long.toBinaryString(gVar.f74405a);
        if (gVar.f74406b == 0) {
            str = "";
        } else {
            str = ", " + C23773c.f74398b + "." + C23773c.f74399c;
        }
        objArr[4] = str;
        String str2 = String.format(locale, "Core：%s(%s.%s_%s%s)", objArr);
        if (gVar.f74409e == 3) {
            return str2 + "，动态切核模式，不执行升级";
        }
        return str2 + String.format(Locale.getDefault(), "，expect: %s, mode: %d, nu: %b", Integer.toBinaryString(i2), Integer.valueOf(gVar.f74409e), Boolean.valueOf(gVar.f74411g));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m81898a(StringBuilder sb, C23784n c23784n) {
        if (f74412a) {
            sb.append(c23784n.f74509a.f74527a);
            if (c23784n.f74512d != null) {
                sb.append(DinamicTokenizer.TokenLPR);
                sb.append(c23784n.f74512d);
                sb.append(DinamicTokenizer.TokenRPR);
            }
        } else {
            sb.append(c23784n.f74509a.f74527a);
            if (c23784n.f74512d != null) {
                sb.append(DinamicTokenizer.TokenLPR);
                sb.append(c23784n.f74512d.m81915d());
                if (!c23784n.m82002d()) {
                    sb.append('.');
                    sb.append(c23784n.f74512d.f74438g);
                }
                if (c23784n.f74512d.f74434c != null) {
                    sb.append("↓");
                }
                sb.append(DinamicTokenizer.TokenRPR);
            }
        }
        sb.append(", ");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m81895a(int i2) {
        return i2 == 0 ? "0" : InterfaceC23775e.a.m81903a(i2);
    }
}
