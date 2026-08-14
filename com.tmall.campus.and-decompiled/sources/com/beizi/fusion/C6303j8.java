package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.ServiceConnectionC6204fk;
import com.beizi.fusion.p247sm.repeackage.com.android.creator.IdsSupplier;

/* JADX INFO: renamed from: com.beizi.fusion.j8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6303j8 implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f24778a;

    /* JADX INFO: renamed from: com.beizi.fusion.j8$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6204fk.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6204fk.a
        /* JADX INFO: renamed from: a */
        public String mo19444a(IBinder iBinder) {
            IdsSupplier idsSupplierAsInterface = IdsSupplier.Stub.asInterface(iBinder);
            if (idsSupplierAsInterface != null) {
                return idsSupplierAsInterface.getOAID();
            }
            throw new C6665vj("IdsSupplier is null");
        }
    }

    public C6303j8(Context context) {
        this.f24778a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        Context context = this.f24778a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f24778a == null || interfaceC6363lc == null) {
            return;
        }
        Intent intent = new Intent("android.service.action.msa");
        intent.setPackage("com.android.creator");
        ServiceConnectionC6204fk.m21218a(this.f24778a, intent, interfaceC6363lc, new a());
    }
}
