package com.anythink.odopt.p222a.p223a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.i */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5560i extends IInterface {

    /* JADX INFO: renamed from: a */
    public static final String f20233a = "com.hihonor.cloudservice.oaid.IOAIDCallBack";

    /* JADX INFO: renamed from: a */
    void mo17088a(int i, long j, boolean z, float f, double d, String str);

    /* JADX INFO: renamed from: a */
    void mo17089a(int i, Bundle bundle);

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.i$a */
    public static abstract class a extends Binder implements InterfaceC5560i {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, InterfaceC5560i.f20233a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC5560i m17090a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5560i.f20233a);
            if (iInterfaceQueryLocalInterface instanceof InterfaceC5560i) {
                return (InterfaceC5560i) iInterfaceQueryLocalInterface;
            }
            return new C25909a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC5560i.f20233a);
                mo17088a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString(InterfaceC5560i.f20233a);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(InterfaceC5560i.f20233a);
            mo17089a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.anythink.odopt.a.a.i$a$a, reason: collision with other inner class name */
        public static class C25909a implements InterfaceC5560i {

            /* JADX INFO: renamed from: b */
            private IBinder f20234b;

            public C25909a(IBinder iBinder) {
                this.f20234b = iBinder;
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5560i
            /* JADX INFO: renamed from: a */
            public final void mo17088a(int i, long j, boolean z, float f, double d, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5560i.f20233a);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeDouble(d);
                    parcelObtain.writeString(str);
                    this.f20234b.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5560i
            /* JADX INFO: renamed from: a */
            public final void mo17089a(int i, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5560i.f20233a);
                    parcelObtain.writeInt(i);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f20234b.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f20234b;
            }
        }
    }
}
