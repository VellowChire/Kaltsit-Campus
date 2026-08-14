package com.xiaomi.push;

import com.xiaomi.push.C24176am;
import com.xiaomi.push.C24244dc;

/* JADX INFO: renamed from: com.xiaomi.push.de */
/* JADX INFO: loaded from: classes8.dex */
public class C24246de extends C24176am.b {

    /* JADX INFO: renamed from: a */
    public C24176am.b f76303a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24244dc f76304a;

    public C24246de(C24244dc c24244dc) {
        this.f76304a = c24244dc;
    }

    @Override // com.xiaomi.push.C24176am.b
    /* JADX INFO: renamed from: b */
    public void mo84055b() {
        C24244dc.b bVar = (C24244dc.b) this.f76304a.f76284a.peek();
        if (bVar == null || !bVar.mo84421a()) {
            return;
        }
        if (this.f76304a.f76284a.remove(bVar)) {
            this.f76303a = bVar;
        }
        C24176am.b bVar2 = this.f76303a;
        if (bVar2 != null) {
            bVar2.mo84055b();
        }
    }

    @Override // com.xiaomi.push.C24176am.b
    /* JADX INFO: renamed from: c */
    public void mo84056c() {
        C24176am.b bVar = this.f76303a;
        if (bVar != null) {
            bVar.mo84056c();
        }
    }
}
