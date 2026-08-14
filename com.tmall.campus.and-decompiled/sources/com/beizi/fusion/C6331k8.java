package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.InterfaceC6394mf;
import com.beizi.fusion.ServiceConnectionC6175ek;

/* JADX INFO: renamed from: com.beizi.fusion.k8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6331k8 implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f24846a;

    /* JADX INFO: renamed from: com.beizi.fusion.k8$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6175ek.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6175ek.a
        /* JADX INFO: renamed from: a */
        public String mo20068a(IBinder iBinder) {
            InterfaceC6394mf interfaceC6394mfM23006a = InterfaceC6394mf.a.m23006a(iBinder);
            if (interfaceC6394mfM23006a != null) {
                return interfaceC6394mfM23006a.getOAID();
            }
            throw new C6738wj("IdsSupplier is null");
        }
    }

    public C6331k8(Context context) {
        this.f24846a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f24846a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f24846a == null || interfaceC6391mc == null) {
            return;
        }
        Intent intent = new Intent("android.service.action.msa");
        intent.setPackage("com.android.creator");
        ServiceConnectionC6175ek.m21082a(this.f24846a, intent, interfaceC6391mc, new a());
    }
}
