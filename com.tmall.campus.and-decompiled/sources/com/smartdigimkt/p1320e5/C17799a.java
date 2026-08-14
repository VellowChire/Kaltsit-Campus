package com.smartdigimkt.p1320e5;

import android.os.SystemClock;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1306c5.C17623d;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1359l1.InterfaceC18169f;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.e5.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17799a implements InterfaceC18169f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17852f f65905a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17620a f65906b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17800b f65907c;

    public C17799a(C17800b c17800b, AbstractC17852f abstractC17852f, C17620a c17620a) {
        this.f65907c = c17800b;
        this.f65905a = abstractC17852f;
        this.f65906b = c17620a;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: a */
    public final void mo76784a() {
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: b */
    public final void mo76786b() {
        C17724a c17724a;
        if (!AbstractC17852f.m76829a(this.f65905a.m76831b())) {
            this.f65906b.m76588a(AbstractC17996b.m77003a(C4691b.f13849d, "load fill but ad not ready."));
            this.f65907c.m76592d(this.f65906b);
            return;
        }
        C17623d c17623d = new C17623d();
        AbstractC17852f abstractC17852f = this.f65905a;
        c17623d.f65345a = abstractC17852f;
        C17620a c17620a = this.f65906b;
        c17620a.f65337r = c17623d;
        C18238a c18238a = c17620a.f65338s;
        if (c18238a != null && (c17724a = c17620a.f65328i) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c18238a.f67710c0 = System.currentTimeMillis() - c17724a.f65610a;
            c18238a.f67714e0 = jElapsedRealtime;
            c18238a.f67712d0 = System.currentTimeMillis() - c17724a.f65610a;
            c18238a.f67716f0 = jElapsedRealtime;
            c18238a.f67718g0 = AbstractC19080z.m77986a(abstractC17852f.f66030e, abstractC17852f.f66028c);
        }
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(2, this.f65906b.f65338s);
        if (!this.f65906b.f65330k) {
            C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(12, this.f65906b.f65338s);
        }
        this.f65907c.m76593e(this.f65906b);
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: a */
    public final void mo76785a(C17633f c17633f) {
        if (c17633f != null) {
            this.f65906b.m76588a(AbstractC17996b.m77003a("10010", c17633f.m76608a()));
        } else {
            this.f65906b.m76588a(AbstractC17996b.m77003a("10010", "The ad load failed."));
        }
        this.f65907c.m76592d(this.f65906b);
    }
}
