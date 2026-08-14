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
import com.meishu.sdk.core.oaid.repeackage.com.android.creator.InterfaceC16017a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.e */
/* JADX INFO: compiled from: FreemeImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16004e implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59989a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.e$a */
    /* JADX INFO: compiled from: FreemeImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a(C16004e c16004e) {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            InterfaceC16017a c26177a;
            int i = InterfaceC16017a.a.f60009a;
            if (iBinder == null) {
                c26177a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
                c26177a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC16017a)) ? new InterfaceC16017a.a.C26177a(iBinder) : (InterfaceC16017a) iInterfaceQueryLocalInterface;
            }
            if (c26177a != null) {
                return c26177a.mo71767a();
            }
            throw new OAIDException("IdsSupplier is null");
        }
    }

    public C16004e(Context context) {
        this.f59989a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f59989a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59989a == null || interfaceC15995a == null) {
            return;
        }
        Intent intent = new Intent("android.service.action.msa");
        intent.setPackage("com.android.creator");
        ServiceConnectionC16012m.m71764a(this.f59989a, intent, interfaceC15995a, new a(this));
    }
}
