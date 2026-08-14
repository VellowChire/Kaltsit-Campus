package com.octopus.p1218ad.p1221c.p1225d;

import android.content.Context;
import com.octopus.p1218ad.p1221c.InterfaceC17106c;
import com.octopus.p1218ad.p1221c.p1225d.C17111c;

/* JADX INFO: renamed from: com.octopus.ad.c.d.b */
/* JADX INFO: compiled from: LenovoDeviceIdSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17110b implements InterfaceC17106c {

    /* JADX INFO: renamed from: a */
    private C17111c f62859a;

    /* JADX INFO: renamed from: b */
    private boolean f62860b = false;

    /* JADX INFO: renamed from: c */
    private boolean f62861c = false;

    @Override // com.octopus.p1218ad.p1221c.InterfaceC17106c
    /* JADX INFO: renamed from: a */
    public String mo74128a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f62860b) {
            C17111c c17111c = new C17111c();
            this.f62859a = c17111c;
            this.f62861c = c17111c.m74167a(context, (C17111c.a<String>) null) == 1;
            this.f62860b = true;
        }
        if (this.f62861c && this.f62859a.m74169b()) {
            return this.f62859a.m74168a();
        }
        return null;
    }
}
