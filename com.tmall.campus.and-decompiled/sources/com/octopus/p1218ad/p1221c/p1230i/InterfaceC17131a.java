package com.octopus.p1218ad.p1221c.p1230i;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: com.octopus.ad.c.i.a */
/* JADX INFO: compiled from: IDeviceIdService.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17131a extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74212a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo74213a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo74214b(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.c.i.a$a */
    /* JADX INFO: compiled from: IDeviceIdService.java */
    public static abstract class a extends Binder implements InterfaceC17131a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17131a m74215a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3720a.a.f5171a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17131a)) {
                return (InterfaceC17131a) iInterfaceQueryLocalInterface;
            }
            return new C26211a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                String strMo74212a = mo74212a();
                parcel2.writeNoException();
                parcel2.writeString(strMo74212a);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC3720a.a.f5171a);
                String strMo74213a = mo74213a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo74213a);
                return true;
            }
            if (i != 3) {
                if (i == 1598968902) {
                    parcel2.writeString(InterfaceC3720a.a.f5171a);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(InterfaceC3720a.a.f5171a);
            String strMo74214b = mo74214b(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo74214b);
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.c.i.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IDeviceIdService.java */
        public static class C26211a implements InterfaceC17131a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17131a f62912a;

            /* JADX INFO: renamed from: b */
            private IBinder f62913b;

            public C26211a(IBinder iBinder) {
                this.f62913b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62913b;
            }

            @Override // com.octopus.p1218ad.p1221c.p1230i.InterfaceC17131a
            /* JADX INFO: renamed from: a */
            public String mo74212a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    if (!this.f62913b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74216b() != null) {
                        String strMo74212a = a.m74216b().mo74212a();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74212a;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1230i.InterfaceC17131a
            /* JADX INFO: renamed from: a */
            public String mo74213a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    parcelObtain.writeString(str);
                    if (!this.f62913b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74216b() != null) {
                        String strMo74213a = a.m74216b().mo74213a(str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74213a;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.octopus.p1218ad.p1221c.p1230i.InterfaceC17131a
            /* JADX INFO: renamed from: b */
            public String mo74214b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    parcelObtain.writeString(str);
                    if (!this.f62913b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74216b() != null) {
                        String strMo74214b = a.m74216b().mo74214b(str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strMo74214b;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC17131a m74216b() {
            return C26211a.f62912a;
        }
    }
}
