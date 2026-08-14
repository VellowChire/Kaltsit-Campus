package com.byazt.kun;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kun.vf */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8703vf extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo40344vf(int i, long j, boolean z, float f, double d, String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo40345vf(int i, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.kun.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1260, 303})
    public static abstract class vf extends Binder implements InterfaceC8703vf {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, InterfaceC5560i.f20233a);
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC8703vf m40347vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5560i.f20233a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC8703vf)) {
                return (InterfaceC8703vf) iInterfaceQueryLocalInterface;
            }
            return new C26005vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC5560i.f20233a);
                mo40344vf(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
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
            mo40345vf(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.kun.vf$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 1260, 608})
        public static class C26005vf implements InterfaceC8703vf {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC8703vf f38586vf;

            /* JADX INFO: renamed from: a */
            public IBinder f38587a;

            public C26005vf(IBinder iBinder) {
                this.f38587a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f38587a;
            }

            @Override // com.byazt.kun.InterfaceC8703vf
            /* JADX INFO: renamed from: vf */
            public void mo40344vf(int i, long j, boolean z, float f, double d, String str) throws Throwable {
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
                    try {
                        if (!this.f38587a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m40346a() != null) {
                            vf.m40346a().mo40344vf(i, j, z, f, d, str);
                        } else {
                            parcelObtain2.readException();
                        }
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.byazt.kun.InterfaceC8703vf
            /* JADX INFO: renamed from: vf */
            public void mo40345vf(int i, Bundle bundle) throws RemoteException {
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
                    if (!this.f38587a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m40346a() != null) {
                        vf.m40346a().mo40345vf(i, bundle);
                    } else {
                        parcelObtain2.readException();
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC8703vf m40346a() {
            return C26005vf.f38586vf;
        }
    }
}
