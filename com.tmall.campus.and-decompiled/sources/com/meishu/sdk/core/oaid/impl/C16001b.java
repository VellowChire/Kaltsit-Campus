package com.meishu.sdk.core.oaid.impl;

import android.app.Application;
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
import com.meishu.sdk.core.oaid.repeackage.com.coolpad.deviceidsupport.InterfaceC16020a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.b */
/* JADX INFO: compiled from: CoolpadImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16001b implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59985a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.b$a */
    /* JADX INFO: compiled from: CoolpadImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a() {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            InterfaceC16020a c26180a;
            int i = InterfaceC16020a.a.f60015a;
            if (iBinder == null) {
                c26180a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                c26180a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC16020a)) ? new InterfaceC16020a.a.C26180a(iBinder) : (InterfaceC16020a) iInterfaceQueryLocalInterface;
            }
            if (c26180a != null) {
                return c26180a.mo71772a(C16001b.this.f59985a.getPackageName());
            }
            throw new OAIDException("IDeviceIdManager is null");
        }
    }

    public C16001b(Context context) {
        if (context instanceof Application) {
            this.f59985a = context;
        } else {
            this.f59985a = context.getApplicationContext();
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f59985a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59985a == null || interfaceC15995a == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        ServiceConnectionC16012m.m71764a(this.f59985a, intent, interfaceC15995a, new a());
    }
}
