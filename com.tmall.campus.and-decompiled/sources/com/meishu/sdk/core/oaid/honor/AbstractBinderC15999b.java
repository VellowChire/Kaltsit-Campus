package com.meishu.sdk.core.oaid.honor;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;
import com.meishu.sdk.core.oaid.honor.C15998a;
import com.meishu.sdk.core.utils.C16096l;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.honor.b */
/* JADX INFO: compiled from: IHonorBinder.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractBinderC15999b extends Binder implements IInterface {
    public AbstractBinderC15999b() {
        attachInterface(this, InterfaceC5560i.f20233a);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface(InterfaceC5560i.f20233a);
            parcel.readInt();
            parcel.readLong();
            parcel.readInt();
            parcel.readFloat();
            parcel.readDouble();
            parcel.readString();
        } else {
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString(InterfaceC5560i.f20233a);
                    return true;
                }
                try {
                    return super.onTransact(i, parcel, parcel2, i2);
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            }
            parcel.enforceInterface(InterfaceC5560i.f20233a);
            int i3 = parcel.readInt();
            Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
            C15998a.b bVar = (C15998a.b) this;
            if (i3 == 0) {
                try {
                    bundle.keySet();
                    String string = bundle.getString("oa_id_flag");
                    LogUtil.m71801d("HonorOaidUtil", "honorOaid=" + string);
                    C15998a.c cVar = C15998a.this.f59980a;
                    if (cVar != null) {
                        ((C16096l.a) cVar).m71927a(string);
                    }
                } catch (Exception e2) {
                    try {
                        Log.i("AdvertisingIdPlatform", "OAIDCallBack handleResult error: " + e2.getMessage());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } catch (Throwable unused) {
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
