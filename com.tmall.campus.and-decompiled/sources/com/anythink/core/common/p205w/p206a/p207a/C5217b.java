package com.anythink.core.common.p205w.p206a.p207a;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4585j;
import com.anythink.core.common.p121h.C4610ai;
import com.anythink.core.common.p121h.C4612ak;
import com.anythink.core.common.p121h.C4613al;
import com.anythink.core.common.p121h.C4614am;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.p205w.p206a.C5215a;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d;
import com.anythink.core.common.p205w.p206a.p210d.C5227a;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.w.a.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5217b implements InterfaceC5224d {

    /* JADX INFO: renamed from: a */
    private static final String f17889a = "b";

    /* JADX INFO: renamed from: b */
    private final String f17890b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5223c f17891c;

    /* JADX INFO: renamed from: d */
    private final C5218c f17892d = new C5218c();

    /* JADX INFO: renamed from: e */
    private C4585j f17893e;

    public C5217b(String str, InterfaceC5223c interfaceC5223c) {
        this.f17890b = str;
        this.f17891c = interfaceC5223c;
        try {
            this.f17893e = C4585j.m8550a(C4569s.m8182b().m8317g());
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d
    /* JADX INFO: renamed from: a */
    public final C4614am mo14786a(String str) {
        C4585j c4585j = this.f17893e;
        if (c4585j != null) {
            return c4585j.m8553a(str);
        }
        return null;
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d
    /* JADX INFO: renamed from: b */
    public final void mo14788b(String str) {
        C4585j c4585j = this.f17893e;
        if (c4585j != null) {
            c4585j.m8555b(str);
        }
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d
    /* JADX INFO: renamed from: a */
    public final void mo14787a(final C4613al c4613al) {
        C5218c c5218c;
        C4672n c4672nM9014i;
        String strM14810a;
        InterfaceC5223c interfaceC5223c = this.f17891c;
        C4610ai c4610aiMo14780a = interfaceC5223c != null ? interfaceC5223c.mo14780a() : null;
        if (c4610aiMo14780a == null || c4610aiMo14780a.m8979a() || c4613al == null || !c4613al.m9007b().equals(this.f17890b)) {
            return;
        }
        if (c4613al.m9009d() == C5215a.b.f17886c && (c4672nM9014i = c4613al.m9014i()) != null) {
            if (c4610aiMo14780a.m8985e() != null) {
                strM14810a = C5227a.m14810a(c4613al.m9010e(), c4610aiMo14780a.m8985e().get(Integer.valueOf(c4613al.m9008c())));
            } else {
                strM14810a = "";
            }
            boolean zM9015j = c4613al.m9015j();
            if (!TextUtils.isEmpty(strM14810a)) {
                C5185d.m14395a().m14404a(new AnonymousClass2(c4672nM9014i, zM9015j, strM14810a));
            }
        }
        Map<Integer, C4612ak> mapM8985e = c4610aiMo14780a.m8985e();
        C4612ak c4612ak = mapM8985e != null ? mapM8985e.get(Integer.valueOf(c4613al.m9008c())) : null;
        if (c4612ak == null) {
            return;
        }
        c4613al.m9004a(c4612ak.m9000b());
        if (c4610aiMo14780a.m8982b() && (c5218c = this.f17892d) != null) {
            c5218c.m14793a(c4613al, c4612ak, c4610aiMo14780a);
        }
        C5185d.m14395a().m14411c(new Runnable() { // from class: com.anythink.core.common.w.a.a.b.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C5217b.this.f17893e != null) {
                    C5217b.this.f17893e.m8554a(c4613al);
                }
            }
        });
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5222b
    /* JADX INFO: renamed from: b */
    public final void mo14783b() {
        C5218c c5218c = this.f17892d;
        if (c5218c != null) {
            c5218c.m14792a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14785a(C4613al c4613al, C4610ai c4610ai) {
        C4672n c4672nM9014i;
        String strM14810a;
        if (c4613al == null || c4613al.m9009d() != C5215a.b.f17886c || (c4672nM9014i = c4613al.m9014i()) == null) {
            return;
        }
        if (c4610ai != null && c4610ai.m8985e() != null) {
            strM14810a = C5227a.m14810a(c4613al.m9010e(), c4610ai.m8985e().get(Integer.valueOf(c4613al.m9008c())));
        } else {
            strM14810a = "";
        }
        boolean zM9015j = c4613al.m9015j();
        if (TextUtils.isEmpty(strM14810a)) {
            return;
        }
        C5185d.m14395a().m14404a(new AnonymousClass2(c4672nM9014i, zM9015j, strM14810a));
    }

    /* JADX INFO: renamed from: com.anythink.core.common.w.a.a.b$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4672n f17896a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f17897b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f17898c;

        public AnonymousClass2(C4672n c4672n, boolean z, String str) {
            this.f17896a = c4672n;
            this.f17897b = z;
            this.f17898c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f17896a.m10205ad(this.f17897b ? 1 : 2);
            this.f17896a.m10124A(this.f17898c);
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14055a(3, this.f17896a);
        }
    }
}
