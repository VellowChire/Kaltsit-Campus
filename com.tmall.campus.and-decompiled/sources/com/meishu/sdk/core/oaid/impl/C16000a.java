package com.meishu.sdk.core.oaid.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m;
import com.meishu.sdk.core.oaid.repeackage.com.asus.msa.SupplementaryDID.InterfaceC16018a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.a */
/* JADX INFO: compiled from: AsusImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16000a implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59984a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.a$a */
    /* JADX INFO: compiled from: AsusImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a(C16000a c16000a) {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            InterfaceC16018a c26178a;
            int i = InterfaceC16018a.a.f60011a;
            if (iBinder == null) {
                c26178a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                c26178a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC16018a)) ? new InterfaceC16018a.a.C26178a(iBinder) : (InterfaceC16018a) iInterfaceQueryLocalInterface;
            }
            if (c26178a == null) {
                throw new OAIDException("IDidAidlInterface is null");
            }
            if (c26178a.mo71769b()) {
                return c26178a.mo71768a();
            }
            throw new OAIDException("IDidAidlInterface#isSupport return false");
        }
    }

    public C16000a(Context context) {
        this.f59984a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f59984a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59984a == null || interfaceC15995a == null) {
            return;
        }
        Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        ServiceConnectionC16012m.m71764a(this.f59984a, intent, interfaceC15995a, new a(this));
    }
}
