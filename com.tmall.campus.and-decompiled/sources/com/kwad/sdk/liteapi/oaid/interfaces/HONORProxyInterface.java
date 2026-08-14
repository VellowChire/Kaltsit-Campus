package com.kwad.sdk.liteapi.oaid.interfaces;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.Keep;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface HONORProxyInterface extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo70225a(int i, long j, boolean z, float f, double d, String str);

    /* JADX INFO: renamed from: a */
    void mo70226a(int i, Bundle bundle);

    /* JADX INFO: renamed from: com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface$a */
    public static abstract class AbstractBinderC15427a extends Binder implements HONORProxyInterface {
        /* JADX INFO: renamed from: a */
        public abstract void mo70225a(int i, long j, boolean z, float f, double d, String str);

        /* JADX INFO: renamed from: a */
        public abstract void mo70226a(int i, Bundle bundle);

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC15427a() {
            attachInterface(this, InterfaceC5560i.f20233a);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC5560i.f20233a);
                mo70225a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC5560i.f20233a);
                mo70226a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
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
