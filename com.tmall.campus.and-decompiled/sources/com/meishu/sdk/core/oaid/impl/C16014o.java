package com.meishu.sdk.core.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m;
import com.meishu.sdk.core.oaid.repeackage.com.samsung.android.deviceidservice.InterfaceC16023a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.o */
/* JADX INFO: compiled from: SamsungImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16014o implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f60004a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.o$a */
    /* JADX INFO: compiled from: SamsungImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a(C16014o c16014o) {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            InterfaceC16023a c26183a;
            int i = InterfaceC16023a.a.f60021a;
            if (iBinder == null) {
                c26183a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3720a.a.f5171a);
                c26183a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC16023a)) ? new InterfaceC16023a.a.C26183a(iBinder) : (InterfaceC16023a) iInterfaceQueryLocalInterface;
            }
            if (c26183a != null) {
                return c26183a.mo71776a();
            }
            throw new OAIDException("IDeviceIdService is null");
        }
    }

    public C16014o(Context context) {
        this.f60004a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f60004a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f60004a == null || interfaceC15995a == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        ServiceConnectionC16012m.m71764a(this.f60004a, intent, interfaceC15995a, new a(this));
    }
}
