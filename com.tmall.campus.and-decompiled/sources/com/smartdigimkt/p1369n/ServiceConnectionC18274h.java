package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.smartdigimkt.p1363m.C18195b;
import com.smartdigimkt.p1363m.InterfaceC18194a;

/* JADX INFO: renamed from: com.smartdigimkt.n.h */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18274h implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f67836a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18194a f67837b;

    public ServiceConnectionC18274h(Context context) {
        this.f67836a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77319a(C18195b c18195b) {
        if (this.f67836a == null) {
            return;
        }
        this.f67837b = c18195b;
        try {
            Intent intent = new Intent("android.service.action.msa");
            intent.setPackage("com.android.creator");
            if (this.f67836a.bindService(intent, this, 1)) {
                return;
            }
            c18195b.mo77269a("Service binding failed.");
        } catch (Throwable th) {
            c18195b.mo77269a(th.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC18272g c18268e;
        try {
            int i = AbstractBinderC18270f.f67833a;
            if (iBinder == null) {
                c18268e = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.creator.FreemeIdsSupplier");
                c18268e = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC18272g)) ? new C18268e(iBinder) : (InterfaceC18272g) iInterfaceQueryLocalInterface;
            }
            if (c18268e != null) {
                InterfaceC18194a interfaceC18194a = this.f67837b;
                C18268e c18268e2 = (C18268e) c18268e;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.FreemeIdsSupplier");
                    c18268e2.f67827a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    interfaceC18194a.mo77270a(string, false);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            } else {
                this.f67837b.mo77269a("FreemeIdsSupplier == null");
            }
            try {
                this.f67836a.unbindService(this);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            try {
                InterfaceC18194a interfaceC18194a2 = this.f67837b;
                if (interfaceC18194a2 != null) {
                    interfaceC18194a2.mo77269a(th3.getMessage());
                }
                try {
                    this.f67836a.unbindService(this);
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            } catch (Throwable th5) {
                try {
                    this.f67836a.unbindService(this);
                } catch (Throwable th6) {
                    th6.printStackTrace();
                }
                throw th5;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
