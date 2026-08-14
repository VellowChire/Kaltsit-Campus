package com.byazt.kun;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import com.byazt.kun.InterfaceC8703vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kun.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8702a extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo40339a(InterfaceC8703vf interfaceC8703vf) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo40340vf(int i, long j, boolean z, float f, double d, String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo40341vf(InterfaceC8703vf interfaceC8703vf) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.kun.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1260, 108})
    public static abstract class vf extends Binder implements InterfaceC8702a {
        /* JADX INFO: renamed from: vf */
        public static InterfaceC8702a m40343vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5561j.f20235a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC8702a)) {
                return (InterfaceC8702a) iInterfaceQueryLocalInterface;
            }
            return new C26004vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC5561j.f20235a);
                mo40340vf(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC5561j.f20235a);
                mo40341vf(InterfaceC8703vf.vf.m40347vf(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                if (i == 1598968902) {
                    parcel2.writeString(InterfaceC5561j.f20235a);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(InterfaceC5561j.f20235a);
            mo40339a(InterfaceC8703vf.vf.m40347vf(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.kun.a$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 1260, 1261})
        public static class C26004vf implements InterfaceC8702a {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC8702a f38584vf;

            /* JADX INFO: renamed from: a */
            public IBinder f38585a;

            public C26004vf(IBinder iBinder) {
                this.f38585a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f38585a;
            }

            @Override // com.byazt.kun.InterfaceC8702a
            /* JADX INFO: renamed from: vf */
            public void mo40340vf(int i, long j, boolean z, float f, double d, String str) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeDouble(d);
                    parcelObtain.writeString(str);
                    try {
                        if (!this.f38585a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m40342vf() != null) {
                            vf.m40342vf().mo40340vf(i, j, z, f, d, str);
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

            @Override // com.byazt.kun.InterfaceC8702a
            /* JADX INFO: renamed from: vf */
            public void mo40341vf(InterfaceC8703vf interfaceC8703vf) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                    parcelObtain.writeStrongBinder(interfaceC8703vf != null ? interfaceC8703vf.asBinder() : null);
                    if (!this.f38585a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m40342vf() != null) {
                        vf.m40342vf().mo40341vf(interfaceC8703vf);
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

            @Override // com.byazt.kun.InterfaceC8702a
            /* JADX INFO: renamed from: a */
            public void mo40339a(InterfaceC8703vf interfaceC8703vf) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                    parcelObtain.writeStrongBinder(interfaceC8703vf != null ? interfaceC8703vf.asBinder() : null);
                    if (!this.f38585a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m40342vf() != null) {
                        vf.m40342vf().mo40339a(interfaceC8703vf);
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

        /* JADX INFO: renamed from: vf */
        public static InterfaceC8702a m40342vf() {
            return C26004vf.f38584vf;
        }
    }
}
