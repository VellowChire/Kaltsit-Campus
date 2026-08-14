package com.octopus.p1218ad.p1221c.p1229h;

import android.content.Context;
import com.octopus.p1218ad.p1221c.InterfaceC17106c;

/* JADX INFO: renamed from: com.octopus.ad.c.h.f */
/* JADX INFO: compiled from: OppoDeviceIdSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17129f implements InterfaceC17106c {

    /* JADX INFO: renamed from: a */
    private boolean f62908a = false;

    @Override // com.octopus.p1218ad.p1221c.InterfaceC17106c
    /* JADX INFO: renamed from: a */
    public String mo74128a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f62908a) {
            C17128e.m74205a(context);
            this.f62908a = true;
        }
        if (C17128e.m74206a()) {
            return C17128e.m74207b(context);
        }
        return null;
    }
}
