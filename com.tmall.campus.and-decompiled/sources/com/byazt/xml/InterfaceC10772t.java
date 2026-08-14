package com.byazt.xml;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.InterfaceC10764dt;

/* JADX INFO: renamed from: com.byazt.xml.t */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10772t extends IInterface {
    /* JADX INFO: renamed from: a */
    int mo52832a(String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo52833vf(int i) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo52834vf(int i, InterfaceC10764dt interfaceC10764dt) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo52835vf(String str) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    boolean mo52836vf(String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.xml.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1066, 77})
    public static abstract class vf extends Binder implements InterfaceC10772t {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.pangle.IPackageManager");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10772t m52838vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.pangle.IPackageManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC10772t)) {
                return (InterfaceC10772t) iInterfaceQueryLocalInterface;
            }
            return new C26068vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
                boolean zMo52835vf = mo52835vf(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zMo52835vf ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
                int iMo52832a = mo52832a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo52832a);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
                boolean zMo52836vf = mo52836vf(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zMo52836vf ? 1 : 0);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
                mo52834vf(parcel.readInt(), InterfaceC10764dt.vf.m52829vf(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 5) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.pangle.IPackageManager");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
            mo52833vf(parcel.readInt());
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.xml.t$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 1066, 1522})
        public static class C26068vf implements InterfaceC10772t {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC10772t f49244vf;

            /* JADX INFO: renamed from: a */
            public IBinder f49245a;

            public C26068vf(IBinder iBinder) {
                this.f49245a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f49245a;
            }

            @Override // com.byazt.xml.InterfaceC10772t
            /* JADX INFO: renamed from: vf */
            public boolean mo52835vf(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    parcelObtain.writeString(str);
                    if (!this.f49245a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m52837vf() != null) {
                        return vf.m52837vf().mo52835vf(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.xml.InterfaceC10772t
            /* JADX INFO: renamed from: a */
            public int mo52832a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    parcelObtain.writeString(str);
                    if (!this.f49245a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m52837vf() != null) {
                        return vf.m52837vf().mo52832a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.xml.InterfaceC10772t
            /* JADX INFO: renamed from: vf */
            public boolean mo52836vf(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f49245a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m52837vf() != null) {
                        return vf.m52837vf().mo52836vf(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.xml.InterfaceC10772t
            /* JADX INFO: renamed from: vf */
            public void mo52834vf(int i, InterfaceC10764dt interfaceC10764dt) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(interfaceC10764dt != null ? interfaceC10764dt.asBinder() : null);
                    if (!this.f49245a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m52837vf() != null) {
                        vf.m52837vf().mo52834vf(i, interfaceC10764dt);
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

            @Override // com.byazt.xml.InterfaceC10772t
            /* JADX INFO: renamed from: vf */
            public void mo52833vf(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    parcelObtain.writeInt(i);
                    if (!this.f49245a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m52837vf() != null) {
                        vf.m52837vf().mo52833vf(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10772t m52837vf() {
            return C26068vf.f49244vf;
        }
    }
}
