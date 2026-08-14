package com.anythink.core.p215e;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p120g.InterfaceC4599d;
import com.anythink.core.common.p121h.C4680v;
import com.anythink.core.common.p157m.C4903g;
import com.anythink.core.common.p157m.C4907k;
import com.anythink.core.common.p157m.C4912p;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.p216a.AbstractC5262a;

/* JADX INFO: renamed from: com.anythink.core.e.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5264c {

    /* JADX INFO: renamed from: a */
    private static final String f18385a = "c";

    /* JADX INFO: renamed from: a */
    public final void m15346a(Context context, C4680v c4680v, InterfaceC4915s interfaceC4915s) {
        if (context == null) {
            return;
        }
        C4569s.m8182b().m8244V();
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        C4685i.m10824a();
        final String strM10829a = C4685i.m10829a(true);
        C4685i.m10824a();
        byte b = 0;
        final String strM10829a2 = C4685i.m10829a(false);
        long jM15212aF = c5263bM15374b != null ? c5263bM15374b.m15212aF() : 10000L;
        long jM15214aH = c5263bM15374b != null ? c5263bM15374b.m15214aH() : 10000L;
        final a aVar = new a(b);
        aVar.f18398a = context;
        aVar.f18399b = c4680v;
        aVar.f18400c = strM10829a;
        aVar.f18401d = strM10829a2;
        aVar.f18404g = jM15212aF;
        aVar.f18405h = jM15214aH;
        if (!ATSDK.isCnSDK()) {
            final C4912p c4912p = new C4912p(interfaceC4915s);
            m15344a(false, aVar, (InterfaceC4915s) c4912p);
            C4598c.m8739a().m8783a(new InterfaceC4599d() { // from class: com.anythink.core.e.c.1
                @Override // com.anythink.core.common.p120g.InterfaceC4599d
                /* JADX INFO: renamed from: a */
                public final void mo8794a(String str, String str2) {
                    c4912p.m11792a();
                    String strM14677e = C5202p.m14677e(strM10829a);
                    String strM14677e2 = C5202p.m14677e(strM10829a2);
                    boolean z = (TextUtils.isEmpty(str) || str.equals(strM14677e)) ? false : true;
                    boolean z2 = (TextUtils.isEmpty(str2) || str2.equals(strM14677e2)) ? false : true;
                    if (z || z2) {
                        C4598c.m8739a().m8784a(str, str2, strM10829a, false, "");
                    }
                    C4598c.m8739a();
                    aVar.f18403f = C4598c.m8754b(strM10829a2, str2);
                    if (z) {
                        C4598c.m8739a();
                        String strM8754b = C4598c.m8754b(strM10829a, str);
                        a aVar2 = aVar;
                        aVar2.f18402e = strM8754b;
                        C5264c.this.m15344a(true, aVar2, (InterfaceC4915s) c4912p);
                        return;
                    }
                    String str3 = String.format("The cdnMainDomain(%s) is not equal to curMainDomain(%s).", str, strM14677e);
                    c4912p.onLoadError(0, str3, ErrorCode.getErrorCode(ErrorCode.appIdError, "", str3));
                }
            });
            return;
        }
        m15344a(false, aVar, interfaceC4915s);
    }

    /* JADX INFO: renamed from: b */
    public static void m15345b(Context context, C4680v c4680v, InterfaceC4915s interfaceC4915s) {
        if (context == null) {
            return;
        }
        new C4907k(context, c4680v).mo7194a(0, interfaceC4915s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15344a(final boolean z, final a aVar, final InterfaceC4915s interfaceC4915s) {
        final String strM10399f = aVar.f18399b.m10399f();
        final String strM15347a = aVar.m15347a(z);
        final String strM15348b = aVar.m15348b(z);
        new AbstractC5262a(z, interfaceC4915s) { // from class: com.anythink.core.e.c.2
            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: a */
            public final void mo15059a(int i, C4912p c4912p) {
                boolean z2 = i == 0;
                String str = z2 ? strM15347a : strM15348b;
                a aVar2 = aVar;
                new C4903g(aVar2.f18398a, aVar2.f18399b).m11783b(str).m11782a(z).mo7194a(i, (InterfaceC4915s) c4912p);
                C5160f.m14134a(strM10399f, z2 ? 1 : 2, str, 1, m15068h(), m15069i(), z, aVar.f18399b.m10390a());
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: b */
            public final boolean mo15062b() {
                if (TextUtils.equals(strM15348b, aVar.f18406i)) {
                    return false;
                }
                aVar.f18406i = strM15348b;
                return true;
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: c */
            public final long mo15063c() {
                return aVar.f18404g;
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: d */
            public final long mo15064d() {
                return aVar.f18405h;
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: e */
            public final void mo15065e() {
                C5160f.m14134a(strM10399f, 0, "", 4, m15068h(), m15069i(), z, aVar.f18399b.m10390a());
                if (interfaceC4915s != null) {
                    String str = "request timeout for main(backup) strategy (" + aVar.f18404g + "/" + aVar.f18405h + ")";
                    interfaceC4915s.onLoadError(0, str, ErrorCode.getErrorCode("9999", "", str));
                }
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: b */
            public final void mo15061b(int i, Object obj) {
                C5265d.m15352a(aVar.f18398a).m15372a(aVar.f18398a, obj, C4569s.m8182b().m8334p());
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: a */
            public final void mo15060a(boolean z2, int i) {
                boolean z3 = i == 0;
                C5160f.m14134a(strM10399f, z3 ? 1 : 2, z3 ? strM15347a : strM15348b, z2 ? 2 : 3, m15068h(), m15069i(), z, aVar.f18399b.m10390a());
            }
        }.m15066f();
    }

    /* JADX INFO: renamed from: com.anythink.core.e.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        Context f18398a;

        /* JADX INFO: renamed from: b */
        C4680v f18399b;

        /* JADX INFO: renamed from: c */
        String f18400c;

        /* JADX INFO: renamed from: d */
        String f18401d;

        /* JADX INFO: renamed from: e */
        String f18402e;

        /* JADX INFO: renamed from: f */
        String f18403f;

        /* JADX INFO: renamed from: g */
        long f18404g;

        /* JADX INFO: renamed from: h */
        long f18405h;

        /* JADX INFO: renamed from: i */
        String f18406i;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m15347a(boolean z) {
            if (z) {
                return this.f18402e;
            }
            return this.f18400c;
        }

        /* JADX INFO: renamed from: b */
        public final String m15348b(boolean z) {
            if (z) {
                return this.f18403f;
            }
            if (!TextUtils.isEmpty(this.f18403f)) {
                return this.f18403f;
            }
            return this.f18401d;
        }
    }
}
