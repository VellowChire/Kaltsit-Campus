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

/* JADX INFO: renamed from: com.smartdigimkt.n.c */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18264c implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f67822a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18194a f67823b;

    public ServiceConnectionC18264c(Context context) {
        this.f67822a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77314a(C18195b c18195b) {
        if (this.f67822a == null) {
            return;
        }
        try {
            this.f67823b = c18195b;
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
            if (this.f67822a.bindService(intent, this, 1)) {
                return;
            }
            c18195b.mo77269a("Service binding failed.");
        } catch (Throwable th) {
            InterfaceC18194a interfaceC18194a = this.f67823b;
            if (interfaceC18194a != null) {
                interfaceC18194a.mo77269a(th.getMessage());
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC18294v c18292t;
        try {
            int i = AbstractBinderC18293u.f67864a;
            if (iBinder == null) {
                c18292t = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                c18292t = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC18294v)) ? new C18292t(iBinder) : (InterfaceC18294v) iInterfaceQueryLocalInterface;
            }
            if (c18292t != null) {
                InterfaceC18194a interfaceC18194a = this.f67823b;
                String packageName = this.f67822a.getPackageName();
                C18292t c18292t2 = (C18292t) c18292t;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(packageName);
                    c18292t2.f67863a.transact(2, parcelObtain, parcelObtain2, 0);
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
                this.f67823b.mo77269a("CoolpadIdsSupplier == null");
            }
            try {
                this.f67822a.unbindService(this);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            try {
                InterfaceC18194a interfaceC18194a2 = this.f67823b;
                if (interfaceC18194a2 != null) {
                    interfaceC18194a2.mo77269a(th3.getMessage());
                }
                try {
                    this.f67822a.unbindService(this);
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            } catch (Throwable th5) {
                try {
                    this.f67822a.unbindService(this);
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
