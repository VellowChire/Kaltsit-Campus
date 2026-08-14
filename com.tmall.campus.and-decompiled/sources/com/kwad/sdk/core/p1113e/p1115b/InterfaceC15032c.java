package com.kwad.sdk.core.p1113e.p1115b;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.b.c */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15032c extends IInterface {

    /* JADX INFO: renamed from: com.kwad.sdk.core.e.b.c$a */
    public static abstract class a extends Binder implements InterfaceC15032c {
        /* JADX INFO: renamed from: a */
        public abstract void mo68466a(int i, Bundle bundle);

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, InterfaceC5560i.f20233a);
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
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC5560i.f20233a);
                mo68466a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(InterfaceC5560i.f20233a);
            return true;
        }
    }
}
