package com.meishu.sdk.core.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m;
import com.meishu.sdk.core.oaid.repeackage.com.bun.lib.InterfaceC16019a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.j */
/* JADX INFO: compiled from: MsaImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16009j implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59995a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.j$a */
    /* JADX INFO: compiled from: MsaImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a(C16009j c16009j) {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            InterfaceC16019a c26179a;
            int i = InterfaceC16019a.a.f60013a;
            if (iBinder == null) {
                c26179a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
                c26179a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC16019a)) ? new InterfaceC16019a.a.C26179a(iBinder) : (InterfaceC16019a) iInterfaceQueryLocalInterface;
            }
            if (c26179a == null) {
                throw new OAIDException("MsaIdInterface is null");
            }
            if (c26179a.mo71771d()) {
                return c26179a.mo71770a();
            }
            throw new OAIDException("MsaIdInterface#isSupported return false");
        }
    }

    public C16009j(Context context) {
        this.f59995a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f59995a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59995a == null || interfaceC15995a == null) {
            return;
        }
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.f59995a.getPackageName());
            this.f59995a.startForegroundService(intent);
        } catch (Exception unused) {
        }
        Intent intent2 = new Intent("com.bun.msa.action.bindto.service");
        intent2.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent2.putExtra("com.bun.msa.param.pkgname", this.f59995a.getPackageName());
        ServiceConnectionC16012m.m71764a(this.f59995a, intent2, interfaceC15995a, new a(this));
    }
}
