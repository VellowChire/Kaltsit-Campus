package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.p1574uc.webview.base.cyclone.BSError;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.internal.setup.component.C23773c;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.C23779i;
import com.p1574uc.webview.internal.setup.component.C23781k;
import com.p1574uc.webview.internal.setup.component.C23785o;
import com.p1574uc.webview.internal.setup.component.InterfaceC23777g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.x */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
class C23794x {

    /* JADX INFO: renamed from: l */
    static final /* synthetic */ boolean f74576l = true;

    /* JADX INFO: renamed from: a */
    final String f74577a;

    /* JADX INFO: renamed from: b */
    boolean f74578b;

    /* JADX INFO: renamed from: c */
    final InterfaceC23777g.a f74579c;

    /* JADX INFO: renamed from: d */
    final C23793w[] f74580d;

    /* JADX INFO: renamed from: e */
    final C23774d.k f74581e;

    /* JADX INFO: renamed from: f */
    long f74582f;

    /* JADX INFO: renamed from: h */
    C23793w f74584h;

    /* JADX INFO: renamed from: i */
    boolean f74585i;

    /* JADX INFO: renamed from: j */
    Runnable f74586j;

    /* JADX INFO: renamed from: m */
    private final InterfaceC23791u f74588m;

    /* JADX INFO: renamed from: g */
    boolean f74583g = true;

    /* JADX INFO: renamed from: k */
    final AtomicBoolean f74587k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Runnable m82044b(C23794x c23794x) {
        c23794x.f74586j = null;
        return null;
    }

    public C23794x(String str, InterfaceC23777g.a aVar, C23793w[] c23793wArr, InterfaceC23791u interfaceC23791u, C23774d.k kVar) {
        this.f74577a = str;
        this.f74579c = aVar;
        this.f74580d = c23793wArr;
        this.f74588m = interfaceC23791u;
        this.f74581e = kVar;
    }

    /* JADX INFO: renamed from: a */
    public final Collection<C23784n> m82053a() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            C23793w[] c23793wArr = this.f74580d;
            if (i >= c23793wArr.length) {
                return arrayList;
            }
            arrayList.addAll(c23793wArr[i].m82036a());
            i++;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.x$a */
    /* JADX INFO: compiled from: U4Source */
    public class a implements C23781k.b {

        /* JADX INFO: renamed from: b */
        private boolean f74593b;

        private a() {
        }

        public /* synthetic */ a(C23794x c23794x, byte b) {
            this();
        }

        /* JADX INFO: renamed from: c */
        private boolean m82055c() {
            return C23794x.this.f74585i || C23794x.this.f74578b || this.f74593b;
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: a */
        public final boolean mo81880a(int i) {
            if (m82055c()) {
                return true;
            }
            C23774d.d dVar = new C23774d.d("", i);
            C23795y.m82064b();
            dVar.m82010b();
            C23794x.this.f74579c.mo81871a(-451, dVar);
            return false;
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: a */
        public final boolean mo81881a(int i, boolean z) {
            boolean z2;
            C23784n c23784n;
            if (m82055c()) {
                return true;
            }
            C23794x c23794x = C23794x.this;
            Map<String, C23781k.e> mapM81953a = C23781k.m81953a();
            if (c23794x.f74585i) {
                z2 = true;
            } else {
                int i2 = 0;
                if (mapM81953a != null && !mapM81953a.isEmpty()) {
                    Iterator<String> it = mapM81953a.keySet().iterator();
                    boolean z3 = false;
                    while (it.hasNext()) {
                        C23781k.e eVar = mapM81953a.get(it.next());
                        if (!c23794x.f74578b && eVar != null) {
                            if (TextUtils.isEmpty(eVar.f74501d)) {
                                C23793w[] c23793wArr = c23794x.f74580d;
                                int length = c23793wArr.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length) {
                                        break;
                                    }
                                    C23784n c23784nM82035a = c23793wArr[i3].m82035a(eVar.f74499b);
                                    if (c23784nM82035a != null) {
                                        c23794x.f74579c.mo81871a(-407, new C23774d.f(c23784nM82035a));
                                        break;
                                    }
                                    i3++;
                                }
                            } else {
                                C23776f c23776f = new C23776f(eVar.f74501d);
                                C23793w[] c23793wArr2 = c23794x.f74580d;
                                int length2 = c23793wArr2.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= length2) {
                                        break;
                                    }
                                    C23793w c23793w = c23793wArr2[i4];
                                    C23784n c23784nM82035a2 = c23793w.m82035a(eVar.f74499b);
                                    if (c23784nM82035a2 == null) {
                                        i4++;
                                    } else if (!c23776f.f74436e.equals(eVar.f74499b)) {
                                        c23794x.f74579c.mo81871a(-408, new C23774d.f(c23784nM82035a2, eVar.f74501d));
                                    } else {
                                        int iM81999a = c23784nM82035a2.m81999a(c23794x.f74577a, c23776f, c23794x.f74579c);
                                        if (iM81999a == 1 || iM81999a == 2) {
                                            c23784nM82035a2.f74512d.f74432a = eVar.f74498a;
                                            c23794x.f74579c.mo81871a(iM81999a == 1 ? -279 : -280, new C23774d.f(c23784nM82035a2));
                                            if (c23793w.m82038a(c23794x.f74579c)) {
                                                z3 = true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (z3) {
                        if (!C23794x.f74576l && c23794x.f74584h != null) {
                            throw new AssertionError();
                        }
                        String str = null;
                        for (C23793w c23793w2 : c23794x.f74580d) {
                            if (c23793w2.m82041c() && C23795y.m82063b(c23793w2.f74570c.f74512d.f74440i, str) > 0) {
                                str = c23793w2.f74570c.f74512d.f74440i;
                            }
                        }
                        if (str != null) {
                            C23793w[] c23793wArr3 = c23794x.f74580d;
                            int length3 = c23793wArr3.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= length3) {
                                    break;
                                }
                                C23793w c23793w3 = c23793wArr3[i5];
                                if (c23793w3.m82041c() && str.equals(c23793w3.f74570c.f74512d.f74440i) && (c23784n = c23793w3.f74569b.f74450c.f74455a) != null && c23784n.m82003e()) {
                                    c23794x.f74584h = c23793w3;
                                    break;
                                }
                                i5++;
                            }
                            if (c23794x.f74584h == null) {
                                C23793w[] c23793wArr4 = c23794x.f74580d;
                                int length4 = c23793wArr4.length;
                                while (true) {
                                    if (i2 >= length4) {
                                        break;
                                    }
                                    C23793w c23793w4 = c23793wArr4[i2];
                                    if (c23793w4.m82041c() && str.equals(c23793w4.f74570c.f74512d.f74440i) && c23793w4.m82041c()) {
                                        c23794x.f74584h = c23793w4;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            C23793w c23793w5 = c23794x.f74584h;
                            if (c23793w5 != null) {
                                C23778h.m81924a(c23793w5.f74568a, "setFocus, %s", c23793w5);
                                if (!C23793w.f74567g && c23793w5.f74569b.f74450c.f74455a == null) {
                                    throw new AssertionError();
                                }
                                C23779i.b bVar = c23793w5.f74569b.f74450c;
                                c23793w5.m82037a(bVar.f74455a, bVar.f74456b);
                                c23794x.f74585i = true;
                            }
                        }
                        z2 = true;
                    }
                }
                z2 = false;
            }
            C23794x.this.f74579c.mo81871a(-455, new C23774d.b(z2, C23794x.this.f74585i, C23794x.this.m82054b(), i, z));
            if (C23794x.this.f74585i) {
                C23774d.n nVar = new C23774d.n(C23794x.this.f74584h);
                nVar.m82014e(i);
                C23794x.this.f74579c.mo81871a(BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA, nVar);
                C23794x.m82050h(C23794x.this);
            } else {
                int i6 = C23781k.f74479c;
                if (i % i6 == 0) {
                    C23778h.m81924a(C23794x.this.f74577a, ".\n.升级信息未就绪，checkUpgrade 第 %d 轮完成，触发 NotFound 打点\n.", Integer.valueOf(i / i6));
                    C23794x.m82052j(C23794x.this);
                }
            }
            return C23794x.this.f74585i;
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: a */
        public final boolean mo81879a() {
            return !m82055c();
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: b */
        public final void mo81882b() {
            if (m82055c()) {
                return;
            }
            this.f74593b = true;
            int iM82052j = C23794x.m82052j(C23794x.this);
            if (iM82052j != 0) {
                C23794x.this.f74579c.mo81871a(-148, new C23774d.m(C23794x.this.m82053a(), iM82052j));
            }
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.b
        /* JADX INFO: renamed from: a */
        public final void mo81878a(C23774d.h hVar) {
            if (m82055c()) {
                return;
            }
            C23794x.this.f74579c.mo81871a(-450, hVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m82054b() {
        if (this.f74585i) {
            return true;
        }
        for (C23793w c23793w : this.f74580d) {
            C23779i c23779i = c23793w.f74569b;
            if (!c23779i.m81932a()) {
                for (C23784n c23784n : c23779i.f74449b) {
                    if (c23784n.f74512d != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m82047e(C23794x c23794x) {
        String str = c23794x.f74577a;
        C23793w c23793w = c23794x.f74584h;
        HashSet hashSet = new HashSet();
        C23784n c23784n = c23793w.f74569b.f74450c.f74455a;
        if (c23784n != null) {
            hashSet.add(c23784n);
        }
        C23784n c23784n2 = c23793w.f74569b.f74450c.f74456b;
        if (c23784n2 != null) {
            hashSet.add(c23784n2);
        }
        C23784n c23784n3 = c23793w.f74570c;
        if (c23784n3 != null) {
            hashSet.add(c23784n3);
        }
        new C23785o(str, hashSet, new C23785o.c() { // from class: com.uc.webview.internal.setup.component.x.2
            @Override // com.p1574uc.webview.internal.setup.component.C23785o.c
            /* JADX INFO: renamed from: a */
            public final void mo81875a(Set<C23784n> set) {
            }

            @Override // com.p1574uc.webview.internal.setup.component.C23785o.c
            /* JADX INFO: renamed from: a */
            public final void mo81876a(boolean z, Set<C23784n> set) {
                C23794x.m82043a(C23794x.this, z);
            }

            @Override // com.p1574uc.webview.internal.setup.component.C23785o.c
            /* JADX INFO: renamed from: a */
            public final void mo81874a(int i, C23774d.h hVar) {
                C23794x.this.f74579c.mo81871a(i, hVar);
                if (i == -406) {
                    C23794x.this.f74579c.mo81871a(-149, hVar);
                }
            }
        }).m82007a();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82043a(C23794x c23794x, boolean z) {
        c23794x.f74579c.mo81871a(BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB, new C23774d.n(c23794x.f74584h, z));
        if (c23794x.f74584h.m82038a(c23794x.f74579c)) {
            c23794x.f74584h.m82039a(c23794x.f74579c, c23794x.f74588m);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m82050h(C23794x c23794x) {
        int i;
        long j;
        if (!f74576l && !c23794x.f74585i) {
            throw new AssertionError();
        }
        C23773c.f fVar = new C23773c.f();
        if (c23794x.f74588m.mo82030a(c23794x.f74584h.f74570c.f74512d)) {
            i = BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC;
        } else {
            i = fVar.f74407c.equals(c23794x.f74584h.f74570c.f74512d.f74440i) ? -162 : 0;
        }
        final C23774d.n nVar = new C23774d.n(c23794x.f74584h);
        if (i != 0) {
            c23794x.f74579c.mo81871a(i, nVar);
            return;
        }
        synchronized (c23794x) {
            try {
                c23794x.f74586j = new Runnable() { // from class: com.uc.webview.internal.setup.component.x.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C23794x.this.f74586j == null) {
                            return;
                        }
                        synchronized (C23794x.this) {
                            try {
                                if (C23794x.this.f74586j == null) {
                                    return;
                                }
                                C23794x.m82044b(C23794x.this);
                                if (C23794x.this.f74578b) {
                                    return;
                                }
                                C23794x.this.f74579c.mo81871a(-161, nVar);
                                C23794x.m82047e(C23794x.this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                };
                if (c23794x.f74583g) {
                    long jM81884a = C23773c.m81884a(c23794x.f74582f);
                    int iM81887c = C23773c.m81887c();
                    j = jM81884a / ((long) ((iM81887c >= 10 ? iM81887c / 10 : 0) + 1));
                } else {
                    j = 0;
                }
                nVar.m82014e(j);
                c23794x.f74579c.mo81871a(-160, nVar);
                C23778h.m81924a(c23794x.f74577a, "%.1f 秒后开始下载（%s）", Float.valueOf(j / 1000.0f), C23795y.m82057a(j));
                AbstractCallableC23708c.m81667a(c23794x.f74577a, c23794x.f74586j, new C23789s(c23794x.f74579c), j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int m82052j(C23794x c23794x) {
        int i = 0;
        if (c23794x.f74585i) {
            return 0;
        }
        C23793w[] c23793wArr = c23794x.f74580d;
        int length = c23793wArr.length;
        int i2 = 0;
        while (i < length) {
            C23793w c23793w = c23793wArr[i];
            int iM82040b = c23793w.m82040b();
            if (iM82040b == 0) {
                iM82040b = c23793w.f74570c.f74512d == null ? -263 : -264;
            }
            c23794x.f74579c.mo81871a(-269, new C23774d.l(c23793w, iM82040b));
            i++;
            i2 = iM82040b;
        }
        return i2;
    }
}
