package com.meishu.sdk.core.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m;
import com.meishu.sdk.core.oaid.repeackage.com.zui.deviceidservice.InterfaceC16024a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.h */
/* JADX INFO: compiled from: LenovoImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16007h implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59993a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.h$a */
    /* JADX INFO: compiled from: LenovoImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a(C16007h c16007h) {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            InterfaceC16024a c26184a;
            int i = InterfaceC16024a.a.f60023a;
            if (iBinder == null) {
                c26184a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3765a.a.f5476a);
                c26184a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC16024a)) ? new InterfaceC16024a.a.C26184a(iBinder) : (InterfaceC16024a) iInterfaceQueryLocalInterface;
            }
            if (c26184a == null) {
                throw new OAIDException("IDeviceidInterface is null");
            }
            if (c26184a.mo71778b()) {
                return c26184a.mo71777a();
            }
            throw new OAIDException("IDeviceidInterface#isSupport return false");
        }
    }

    public C16007h(Context context) {
        this.f59993a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f59993a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.zui.deviceidservice", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59993a == null || interfaceC15995a == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        ServiceConnectionC16012m.m71764a(this.f59993a, intent, interfaceC15995a, new a(this));
    }
}
