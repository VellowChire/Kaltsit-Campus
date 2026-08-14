package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4913q;
import com.p1574uc.webview.base.cyclone.BSError;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.C23781k;
import com.p1574uc.webview.internal.setup.component.C23785o;
import com.p1574uc.webview.internal.setup.component.InterfaceC23777g;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23772b extends InterfaceC23777g.b {

    /* JADX INFO: renamed from: a */
    final boolean f74383a;

    /* JADX INFO: renamed from: f */
    volatile boolean f74388f;

    /* JADX INFO: renamed from: h */
    private C23784n f74390h;

    /* JADX INFO: renamed from: g */
    private final C23788r f74389g = new C23788r("U4BaseM", 120, C23773c.m81890f());

    /* JADX INFO: renamed from: b */
    final Set<C23784n> f74384b = new HashSet();

    /* JADX INFO: renamed from: c */
    final Set<C23784n> f74385c = new HashSet();

    /* JADX INFO: renamed from: d */
    final Set<C23784n> f74386d = new HashSet();

    /* JADX INFO: renamed from: e */
    final Map<String, C23784n> f74387e = new HashMap();

    /* JADX INFO: renamed from: i */
    private int f74391i = C4913q.f15306l;

    public C23772b(boolean z) {
        this.f74383a = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m81870a(int i) {
        mo81871a(-101, new C23774d.j("", i));
        AbstractCallableC23708c.m81665a("U4BaseM", new Runnable() { // from class: com.uc.webview.internal.setup.component.b.1
            @Override // java.lang.Runnable
            public final void run() {
                C23772b c23772b = C23772b.this;
                C23784n c23784nM81853a = C23771a.m81853a(c23772b);
                if (c23784nM81853a != null) {
                    c23772b.f74384b.add(c23784nM81853a);
                    c23772b.f74387e.put(c23784nM81853a.f74509a.f74532f, c23784nM81853a);
                }
                int[] iArrM81991b = C23784n.m81991b();
                byte b = 0;
                for (int i2 = 0; i2 < 2; i2++) {
                    C23784n c23784nM81996f = C23784n.m81996f(iArrM81991b[i2]);
                    c23772b.f74384b.add(c23784nM81996f);
                    c23772b.f74387e.put(c23784nM81996f.f74509a.f74532f, c23784nM81996f);
                }
                int[] iArrM81993c = C23784n.m81993c();
                for (int i3 = 0; i3 < 2; i3++) {
                    C23784n c23784nM81996f2 = C23784n.m81996f(iArrM81993c[i3]);
                    c23772b.f74385c.add(c23784nM81996f2);
                    c23772b.f74387e.put(c23784nM81996f2.f74509a.f74532f, c23784nM81996f2);
                }
                C23784n c23784nM81996f3 = C23784n.m81996f(C23784n.m81990b(C23784n.m81986a()));
                c23772b.f74386d.add(c23784nM81996f3);
                c23772b.f74387e.put(c23784nM81996f3.f74509a.f74532f, c23784nM81996f3);
                C23784n c23784nM81996f4 = C23784n.m81996f(C23784n.m81992c(C23784n.m81986a()));
                c23772b.f74386d.add(c23784nM81996f4);
                c23772b.f74387e.put(c23784nM81996f4.f74509a.f74532f, c23784nM81996f4);
                if (c23772b.f74383a) {
                    C23781k.a.m81964a(C23773c.m81885a()).m81973a("U4BaseM", new a(c23772b, b));
                    return;
                }
                c23772b.m81872a(C23781k.m81953a());
                if (c23772b.f74388f) {
                    return;
                }
                c23772b.m81869a();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final boolean m81872a(Map<String, C23781k.e> map) {
        C23784n c23784n;
        C23784n c23784n2;
        C23776f c23776f;
        int iM81999a;
        if (this.f74388f) {
            return true;
        }
        if (map == null || map.isEmpty()) {
            return false;
        }
        Iterator<String> it = map.keySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            C23781k.e eVar = map.get(it.next());
            if (eVar != null && !TextUtils.isEmpty(eVar.f74501d) && (c23784n2 = this.f74387e.get(eVar.f74499b)) != null && (iM81999a = c23784n2.m81999a("U4BaseM", (c23776f = new C23776f(eVar.f74501d)), this)) != 0 && iM81999a != -1) {
                if (this.f74386d.contains(c23784n2) && !C23773c.f74399c.equals(c23776f.f74441j)) {
                    C23778h.m81927b("U4BaseM", "不是我要的 %s", eVar);
                } else {
                    c23784n2.f74512d = c23776f;
                    mo81871a(-454, new C23774d.f(c23784n2));
                    z = true;
                }
            }
        }
        if (!z) {
            return false;
        }
        m81866c();
        this.f74390h = null;
        for (C23784n c23784n3 : this.f74386d) {
            C23776f c23776f2 = c23784n3.f74512d;
            if (c23776f2 != null && ((c23784n = this.f74390h) == null || C23795y.m82063b(c23776f2.f74440i, c23784n.f74512d.f74440i) > 0)) {
                this.f74390h = c23784n3;
            }
        }
        this.f74388f = m81867d() != null;
        if (this.f74388f) {
            m81868e();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m81864b() {
        Iterator<C23784n> it = this.f74384b.iterator();
        while (it.hasNext()) {
            if (it.next().f74512d == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m81866c() {
        if (m81864b()) {
            for (C23784n c23784n : this.f74385c) {
                C23776f c23776f = c23784n.f74512d;
                if (c23776f != null && m81863b(c23776f.f74438g, false) == null) {
                    C23778h.m81924a("U4BaseM", "忽略 %s（未找到匹配的 Base）", c23784n);
                    c23784n.f74512d = null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private String m81867d() {
        C23776f c23776f;
        C23784n c23784n = this.f74390h;
        if (c23784n == null) {
            return null;
        }
        String strM81913b = c23784n.f74512d.m81913b();
        Set[] setArr = {this.f74384b, this.f74385c};
        for (int i = 0; i < 2; i++) {
            for (C23784n c23784n2 : setArr[i]) {
                if (c23784n2 != null && (c23776f = c23784n2.f74512d) != null && c23776f.f74441j.equals(strM81913b)) {
                    return c23784n2.f74512d.f74440i;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private C23784n m81858a(C23784n c23784n) {
        for (C23784n c23784n2 : this.f74385c) {
            C23776f c23776f = c23784n2.f74512d;
            if (c23776f != null && c23776f.f74438g.equals(c23784n.f74512d.f74441j)) {
                return c23784n2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private C23784n m81859a(String str) {
        for (C23784n c23784n : this.f74385c) {
            C23776f c23776f = c23784n.f74512d;
            if (c23776f != null && c23776f.f74440i.equals(str)) {
                return c23784n;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private C23784n m81860a(String str, boolean z) {
        for (C23784n c23784n : this.f74384b) {
            if (!z || c23784n.m82003e()) {
                C23776f c23776f = c23784n.f74512d;
                if (c23776f != null && c23776f.f74440i.equals(str)) {
                    return c23784n;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private C23784n m81863b(String str, boolean z) {
        for (C23784n c23784n : this.f74384b) {
            if (!z || c23784n.m82003e()) {
                C23776f c23776f = c23784n.f74512d;
                if (c23776f != null && c23776f.f74441j.equals(str)) {
                    return c23784n;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private void m81868e() {
        AbstractCallableC23708c.m81665a("U4BaseM", new Runnable() { // from class: com.uc.webview.internal.setup.component.b.2
            @Override // java.lang.Runnable
            public final void run() {
                C23772b.m81861a(C23772b.this);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private boolean m81862a(Set<C23784n> set, String str, boolean z) {
        C23784n c23784nM81859a = m81859a(str);
        if (c23784nM81859a == null) {
            return false;
        }
        C23784n c23784nM81863b = m81863b(c23784nM81859a.f74512d.f74438g, z);
        if (c23784nM81863b != null) {
            C23784n c23784nM81860a = m81860a(c23784nM81859a.f74512d.f74440i, z);
            if (c23784nM81860a != null) {
                C23778h.m81924a("U4BaseM", "排除 %s（%s 已下载）", c23784nM81859a, c23784nM81860a);
            } else {
                set.add(c23784nM81863b);
                set.add(c23784nM81859a);
                C23778h.m81924a("U4BaseM", "选中 %s", c23784nM81863b);
                C23778h.m81924a("U4BaseM", "选中 %s", c23784nM81859a);
                return true;
            }
        } else if (z) {
            C23778h.m81924a("U4BaseM", "排除 %s(对应的 Base 未下载)", c23784nM81859a);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m81869a() {
        m81866c();
        m81868e();
    }

    @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.b, com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
    /* JADX INFO: renamed from: b */
    public final void mo81873b(int i) {
        mo81871a(i, (C23774d.h) null);
    }

    @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.b, com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
    /* JADX INFO: renamed from: a */
    public final void mo81871a(int i, C23774d.h hVar) {
        C23774d.m81897a("U4BaseM", i, hVar);
        this.f74391i = i;
        this.f74389g.mo82008a(i, hVar);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.b$a */
    /* JADX INFO: compiled from: U4Source */
    public class a implements C23781k.b {

        /* JADX INFO: renamed from: b */
        private boolean f74396b;

        private a() {
        }

        public /* synthetic */ a(C23772b c23772b, byte b) {
            this();
        }

        /* JADX INFO: renamed from: c */
        private boolean m81877c() {
            return C23772b.this.f74388f || this.f74396b;
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: a */
        public final boolean mo81880a(int i) {
            if (m81877c()) {
                return true;
            }
            C23774d.d dVar = new C23774d.d("", i);
            C23795y.m82064b();
            dVar.m82010b();
            C23772b.this.mo81871a(-451, dVar);
            return false;
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: a */
        public final boolean mo81881a(int i, boolean z) {
            if (m81877c()) {
                return true;
            }
            C23772b.this.mo81871a(-455, new C23774d.b(C23772b.this.m81872a(C23781k.m81953a()), C23772b.this.f74388f, C23772b.m81865b(C23772b.this), i, z));
            if (!m81877c() && C23781k.m81956a(i)) {
                mo81882b();
            }
            return C23772b.this.f74388f;
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: a */
        public final boolean mo81879a() {
            return !m81877c();
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: b */
        public final void mo81882b() {
            if (m81877c()) {
                return;
            }
            this.f74396b = true;
            if (C23772b.this.f74388f) {
                return;
            }
            C23772b.this.m81869a();
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: a */
        public final void mo81878a(C23774d.h hVar) {
            if (m81877c()) {
                return;
            }
            C23772b.this.mo81871a(-450, hVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m81861a(C23772b c23772b) {
        String str;
        int i;
        C23774d.h dVar;
        long j;
        C23784n c23784n;
        C23776f c23776f;
        HashSet hashSet = new HashSet();
        String strM81867d = c23772b.m81867d();
        boolean z = true;
        if (strM81867d == null) {
            try {
                c23784n = c23772b.f74390h;
            } catch (Throwable unused) {
            }
            long j2 = (c23784n == null || (c23776f = c23784n.f74512d) == null) ? 0L : Long.parseLong(c23776f.m81913b());
            C23784n c23784n2 = null;
            for (C23784n c23784n3 : c23772b.f74384b) {
                C23776f c23776f2 = c23784n3.f74512d;
                if (c23776f2 != null) {
                    if (j2 > 0) {
                        try {
                            j = Long.parseLong(c23776f2.f74441j);
                        } catch (Throwable unused2) {
                            j = -1;
                        }
                        if (j < j2) {
                            String str2 = c23784n3.f74512d.f74441j;
                            C23784n c23784n4 = c23772b.f74390h;
                            C23778h.m81924a("U4BaseM", "忽略 %s, %s < %s(%s)", c23784n3, str2, c23784n4.f74512d.f74438g, c23784n4);
                        }
                    }
                    if (c23784n2 == null || C23795y.m82063b(c23784n3.f74512d.f74440i, c23784n2.f74512d.f74440i) < 0) {
                        c23784n2 = c23784n3;
                    }
                }
            }
            if (c23784n2 != null) {
                C23784n c23784nM81860a = c23772b.m81860a(c23784n2.f74512d.f74440i, true);
                if (c23784nM81860a != null) {
                    c23784n2 = c23784nM81860a;
                }
                hashSet.add(c23784n2);
                C23778h.m81924a("U4BaseM", "选中 %s", c23784n2);
                C23784n c23784nM81858a = c23772b.m81858a(c23784n2);
                if (c23784nM81858a != null) {
                    hashSet.add(c23784nM81858a);
                    C23778h.m81924a("U4BaseM", "选中 %s", c23784nM81858a);
                }
            }
        } else {
            if (!c23772b.m81862a((Set<C23784n>) hashSet, strM81867d, true)) {
                C23784n c23784nM81860a2 = c23772b.m81860a(strM81867d, true);
                if (c23784nM81860a2 == null) {
                    c23784nM81860a2 = c23772b.m81860a(strM81867d, false);
                }
                if (c23784nM81860a2 != null) {
                    hashSet.add(c23784nM81860a2);
                    C23778h.m81924a("U4BaseM", "选中 %s", c23784nM81860a2);
                } else if (!c23772b.m81862a((Set<C23784n>) hashSet, strM81867d, false)) {
                    C23778h.m81924a("U4BaseM", "未选中升级需要的包（base: %s, patch: %s）", strM81867d, c23772b.f74390h);
                }
            }
            for (C23784n c23784n5 : c23772b.f74385c) {
                C23776f c23776f3 = c23784n5.f74512d;
                if (c23776f3 != null) {
                    int iM82063b = C23795y.m82063b(c23776f3.f74440i, strM81867d);
                    if (iM82063b > 0) {
                        if (c23772b.m81863b(c23784n5.f74512d.f74438g, true) == null) {
                            C23778h.m81924a("U4BaseM", "排除 %s（对应的 Base 未下载）", c23784n5);
                        } else {
                            hashSet.add(c23784n5);
                            C23778h.m81924a("U4BaseM", "选中预发的 %s", c23784n5);
                        }
                    } else if (iM82063b == 0) {
                        if (!hashSet.contains(c23784n5)) {
                            C23778h.m81924a("U4BaseM", "保留 %s（升级要用）", c23784n5);
                        }
                    } else if (c23784n5.m82003e()) {
                        C23778h.m81927b("U4BaseM", "保留旧的 %s（%s < %s）", c23784n5, c23784n5.f74512d.f74440i, strM81867d);
                    }
                }
            }
            for (C23784n c23784n6 : c23772b.f74384b) {
                C23776f c23776f4 = c23784n6.f74512d;
                if (c23776f4 != null && !c23784n6.f74510b) {
                    int iM82063b2 = C23795y.m82063b(c23776f4.f74440i, strM81867d);
                    if (iM82063b2 > 0) {
                        C23784n c23784nM81859a = c23772b.m81859a(c23784n6.f74512d.f74440i);
                        str = "已下载";
                        if (c23784nM81859a != null && hashSet.contains(c23784nM81859a)) {
                            Object[] objArr = new Object[3];
                            objArr[0] = c23784n6;
                            objArr[z ? 1 : 0] = c23784nM81859a;
                            objArr[2] = c23784nM81859a.f74512d.f74434c == null ? "将下载" : "已下载";
                            C23778h.m81924a("U4BaseM", "排除预发的 %s（%s %s）", objArr);
                        } else {
                            C23784n c23784nM81860a3 = c23772b.m81860a(c23784n6.f74512d.f74440i, z);
                            if (c23784nM81860a3 != null && c23784nM81860a3 != c23784n6 && c23784nM81860a3.m82003e()) {
                                Object[] objArr2 = new Object[3];
                                objArr2[0] = c23784n6;
                                objArr2[z ? 1 : 0] = c23784nM81860a3;
                                if (c23784nM81860a3.f74509a.f74528b == 99) {
                                    str = "已存在";
                                } else if (c23784nM81860a3.f74512d.f74434c == null) {
                                    str = "未下载";
                                }
                                objArr2[2] = str;
                                C23778h.m81924a("U4BaseM", "排除预发的 %s（%s %s）", objArr2);
                            } else {
                                hashSet.add(c23784n6);
                                C23778h.m81924a("U4BaseM", "选中预发的 %s", c23784n6);
                            }
                        }
                    } else if (iM82063b2 == 0) {
                        if (!hashSet.contains(c23784n6)) {
                            C23778h.m81924a("U4BaseM", "保留 %s（升级要用）", c23784n6);
                        }
                    } else {
                        C23784n c23784nM81858a2 = c23772b.m81858a(c23784n6);
                        if (c23784nM81858a2 != null) {
                            C23778h.m81924a("U4BaseM", "保留旧的 %s（%s 依赖它）", c23784n6, c23784nM81858a2);
                        } else if (c23784n6.m82003e()) {
                            C23778h.m81927b("U4BaseM", "保留旧的 %s（%s < %s）", c23784n6, c23784n6.f74512d.f74440i, strM81867d);
                        }
                    }
                    z = true;
                }
            }
        }
        if (strM81867d != null) {
            i = BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED;
        } else {
            i = c23772b.f74390h != null ? -147 : -148;
        }
        if (hashSet.isEmpty()) {
            C23784n c23784n7 = c23772b.f74390h;
            if (c23784n7 != null) {
                dVar = new C23774d.f(c23784n7);
            } else {
                dVar = new C23774d.d("未找到 Patch");
            }
            dVar.m82014e(i);
            C23795y.m82064b();
            dVar.m82010b();
            c23772b.mo81871a(-303, dVar);
            return;
        }
        C23774d.g gVar = new C23774d.g(hashSet);
        C23795y.m82064b();
        gVar.m82010b();
        c23772b.mo81871a(i, gVar);
        new C23785o("U4BaseM", hashSet, new C23785o.c() { // from class: com.uc.webview.internal.setup.component.b.3
            @Override // com.p1574uc.webview.internal.setup.component.C23785o.c
            /* JADX INFO: renamed from: a */
            public final void mo81875a(Set<C23784n> set) {
                C23772b.this.mo81871a(-300, new C23774d.g(set));
            }

            @Override // com.p1574uc.webview.internal.setup.component.C23785o.c
            /* JADX INFO: renamed from: a */
            public final void mo81876a(boolean z2, Set<C23784n> set) {
                C23772b.this.mo81871a(z2 ? -302 : -301, new C23774d.g(set));
                C23773c.m81891g();
            }

            @Override // com.p1574uc.webview.internal.setup.component.C23785o.c
            /* JADX INFO: renamed from: a */
            public final void mo81874a(int i2, C23774d.h hVar) {
                C23772b.this.mo81871a(i2, hVar);
            }
        }).m82007a();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m81865b(C23772b c23772b) {
        Iterator<C23784n> it = c23772b.f74384b.iterator();
        while (it.hasNext()) {
            if (it.next().f74512d != null) {
                return true;
            }
        }
        return false;
    }
}
