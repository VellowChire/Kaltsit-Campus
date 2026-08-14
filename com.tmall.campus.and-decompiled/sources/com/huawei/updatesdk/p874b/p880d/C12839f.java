package com.huawei.updatesdk.p874b.p880d;

import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12817c;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12818d;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.InterfaceC12815a;
import com.huawei.updatesdk.p874b.p883g.C12849b;
import com.huawei.updatesdk.service.appmgr.bean.C12860a;
import com.huawei.updatesdk.service.appmgr.bean.C12861b;
import com.huawei.updatesdk.service.otaupdate.C12888f;
import com.huawei.updatesdk.service.otaupdate.InterfaceC12884b;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.d.f */
/* JADX INFO: loaded from: classes5.dex */
public class C12839f {

    /* JADX INFO: renamed from: a */
    private static InterfaceC12884b f54055a;

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.d.f$b */
    public static class b implements InterfaceC12815a {
        private b() {
        }

        @Override // com.huawei.updatesdk.p860a.p869b.p872c.p873c.InterfaceC12815a
        /* JADX INFO: renamed from: a */
        public void mo57747a(C12817c c12817c, C12818d c12818d) {
        }

        @Override // com.huawei.updatesdk.p860a.p869b.p872c.p873c.InterfaceC12815a
        /* JADX INFO: renamed from: b */
        public void mo57748b(C12817c c12817c, C12818d c12818d) {
            if (C12839f.f54055a == null) {
                return;
            }
            if (!(c12818d instanceof C12861b)) {
                C12839f.f54055a.mo57988a(c12818d.m57765d());
                return;
            }
            C12861b c12861b = (C12861b) c12818d;
            if (c12818d.m57765d() != 0 || c12818d.m57766e() != 0) {
                C12839f.f54055a.mo57990b(c12818d.m57765d());
            } else if (c12861b.m57927g() == null) {
                C12839f.f54055a.mo57988a(c12818d.m57765d());
            } else {
                C12839f.f54055a.mo57989a(c12861b.m57927g());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57850a(InterfaceC12884b interfaceC12884b) {
        f54055a = interfaceC12884b;
    }

    /* JADX INFO: renamed from: a */
    public static void m57851a(boolean z) {
        C12849b.m57875a(new C12860a(z ? C12888f.m58015f().m58020c() : null), new b());
    }
}
