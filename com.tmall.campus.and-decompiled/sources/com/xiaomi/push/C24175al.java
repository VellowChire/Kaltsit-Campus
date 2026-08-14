package com.xiaomi.push;

import com.xiaomi.push.C24173aj;

/* JADX INFO: renamed from: com.xiaomi.push.al */
/* JADX INFO: loaded from: classes8.dex */
public class C24175al extends C24173aj.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24173aj f76061a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24175al(C24173aj c24173aj, C24173aj.a aVar) {
        super(aVar);
        this.f76061a = c24173aj;
    }

    @Override // com.xiaomi.push.C24173aj.b
    /* JADX INFO: renamed from: b */
    public void mo84043b() {
        synchronized (this.f76061a.f76054a) {
            this.f76061a.f76055a.remove(super.f76057a.mo83747a());
        }
    }
}
