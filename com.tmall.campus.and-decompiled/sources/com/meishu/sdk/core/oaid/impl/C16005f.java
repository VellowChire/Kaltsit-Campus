package com.meishu.sdk.core.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.anythink.core.common.p202v.C5201o;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m;
import com.meishu.sdk.core.oaid.repeackage.com.google.android.gms.ads.identifier.internal.InterfaceC16021a;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.f */
/* JADX INFO: compiled from: GmsImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16005f implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59990a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.f$a */
    /* JADX INFO: compiled from: GmsImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a(C16005f c16005f) {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            InterfaceC16021a c26181a;
            int i = InterfaceC16021a.a.f60017a;
            if (iBinder == null) {
                c26181a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                c26181a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC16021a)) ? new InterfaceC16021a.a.C26181a(iBinder) : (InterfaceC16021a) iInterfaceQueryLocalInterface;
            }
            c26181a.mo71773a(true);
            return c26181a.mo71774c();
        }
    }

    public C16005f(Context context) {
        this.f59990a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f59990a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(C5201o.a.f17775a, 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59990a == null || interfaceC15995a == null) {
            return;
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        ServiceConnectionC16012m.m71764a(this.f59990a, intent, interfaceC15995a, new a(this));
    }
}
