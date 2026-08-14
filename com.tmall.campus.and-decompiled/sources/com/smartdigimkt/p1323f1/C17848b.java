package com.smartdigimkt.p1323f1;

import com.anythink.core.bridge.C4489a;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1320e5.C17799a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1359l1.InterfaceC18169f;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1419v.AbstractC19080z;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.f1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17848b implements InterfaceC18169f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC18169f f66019a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC17852f f66020b;

    public C17848b(AbstractC17852f abstractC17852f, C17799a c17799a) {
        this.f66020b = abstractC17852f;
        this.f66019a = c17799a;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: a */
    public final void mo76784a() {
        InterfaceC18169f interfaceC18169f = this.f66019a;
        if (interfaceC18169f != null) {
            interfaceC18169f.mo76784a();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: b */
    public final void mo76786b() {
        C18238a c18238a;
        AbstractC17852f abstractC17852f = this.f66020b;
        Map map = abstractC17852f.f66033h;
        if (map != null) {
            map.put(C4489a.b.f10530a, Integer.valueOf(AbstractC19080z.m77986a(abstractC17852f.f66030e, abstractC17852f.f66028c)));
            C18073b c18073b = abstractC17852f.f66030e;
            if (c18073b != null && (c18238a = abstractC17852f.f66037l) != null && c18238a.f67735v) {
                abstractC17852f.f66033h.put(C4489a.b.f10542m, c18073b.f66769c);
                abstractC17852f.f66033h.put(C4489a.b.f10543n, abstractC17852f.f66030e.f66771d);
                abstractC17852f.f66033h.put(C4489a.b.f10544o, abstractC17852f.f66030e.f67001f0);
                abstractC17852f.f66033h.put(C4489a.b.f10545p, abstractC17852f.f66030e.f66777i);
                abstractC17852f.f66033h.put(C4489a.b.f10546q, abstractC17852f.f66030e.f66780l);
                abstractC17852f.f66033h.put(C4489a.b.f10547r, abstractC17852f.f66030e.f66781m);
            }
        }
        InterfaceC18169f interfaceC18169f = this.f66019a;
        if (interfaceC18169f != null) {
            interfaceC18169f.mo76786b();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: a */
    public final void mo76785a(C17633f c17633f) {
        InterfaceC18169f interfaceC18169f = this.f66019a;
        if (interfaceC18169f != null) {
            interfaceC18169f.mo76785a(c17633f);
        }
    }
}
