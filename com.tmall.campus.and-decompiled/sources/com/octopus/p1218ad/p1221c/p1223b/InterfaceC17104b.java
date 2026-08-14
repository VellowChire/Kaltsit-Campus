package com.octopus.p1218ad.p1221c.p1223b;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;

/* JADX INFO: renamed from: com.octopus.ad.c.b.b */
/* JADX INFO: compiled from: IOAIDCallBack.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17104b extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo74145a(int i, long j, boolean z, float f, double d, String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo74146a(int i, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.c.b.b$a */
    /* JADX INFO: compiled from: IOAIDCallBack.java */
    public static abstract class a extends Binder implements InterfaceC17104b {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, InterfaceC5560i.f20233a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17104b m74149a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5560i.f20233a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17104b)) {
                return (InterfaceC17104b) iInterfaceQueryLocalInterface;
            }
            return new C26207a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC5560i.f20233a);
                mo74145a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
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
            mo74146a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.c.b.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IOAIDCallBack.java */
        public static class C26207a implements InterfaceC17104b {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17104b f62851a;

            /* JADX INFO: renamed from: b */
            private IBinder f62852b;

            public C26207a(IBinder iBinder) {
                this.f62852b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62852b;
            }

            @Override // com.octopus.p1218ad.p1221c.p1223b.InterfaceC17104b
            /* JADX INFO: renamed from: a */
            public void mo74145a(int i, long j, boolean z, float f, double d, String str) throws Throwable {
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
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (!this.f62852b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74148a() != null) {
                        a.m74148a().mo74145a(i, j, z, f, d, str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1223b.InterfaceC17104b
            /* JADX INFO: renamed from: a */
            public void mo74146a(int i, Bundle bundle) throws RemoteException {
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
                    if (!this.f62852b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74148a() != null) {
                        a.m74148a().mo74146a(i, bundle);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17104b m74148a() {
            return C26207a.f62851a;
        }
    }
}
