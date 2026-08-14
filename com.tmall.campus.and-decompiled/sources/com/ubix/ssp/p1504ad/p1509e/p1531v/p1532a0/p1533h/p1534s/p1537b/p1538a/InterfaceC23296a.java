package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.b.a.a */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23296a extends IInterface {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.b.a.a$a */
    public static abstract class a extends Binder implements InterfaceC23296a {
        public a() {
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
                int i3 = parcel.readInt();
                long j = parcel.readLong();
                boolean z = parcel.readInt() != 0;
                mo79891a(i3, j, z, parcel.readFloat(), parcel.readDouble(), parcel.readString());
            } else {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(InterfaceC5560i.f20233a);
                    return true;
                }
                parcel.enforceInterface(InterfaceC5560i.f20233a);
                mo79892a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo79891a(int i, long j, boolean z, float f, double d, String str);

    /* JADX INFO: renamed from: a */
    void mo79892a(int i, Bundle bundle);
}
