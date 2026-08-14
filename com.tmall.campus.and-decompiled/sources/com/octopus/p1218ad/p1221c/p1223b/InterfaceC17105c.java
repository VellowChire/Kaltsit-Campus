package com.octopus.p1218ad.p1221c.p1223b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import com.octopus.p1218ad.p1221c.p1223b.InterfaceC17104b;

/* JADX INFO: renamed from: com.octopus.ad.c.b.c */
/* JADX INFO: compiled from: IOAIDService.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17105c extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo74150a(int i, long j, boolean z, float f, double d, String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo74151a(InterfaceC17104b interfaceC17104b) throws RemoteException;

    /* JADX INFO: renamed from: b */
    void mo74152b(InterfaceC17104b interfaceC17104b) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.c.b.c$a */
    /* JADX INFO: compiled from: IOAIDService.java */
    public static abstract class a extends Binder implements InterfaceC17105c {
        /* JADX INFO: renamed from: a */
        public static InterfaceC17105c m74154a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5561j.f20235a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17105c)) {
                return (InterfaceC17105c) iInterfaceQueryLocalInterface;
            }
            return new C26208a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC5561j.f20235a);
                mo74150a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC5561j.f20235a);
                mo74151a(InterfaceC17104b.a.m74149a(parcel.readStrongBinder()));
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
            mo74152b(InterfaceC17104b.a.m74149a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.octopus.ad.c.b.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IOAIDService.java */
        public static class C26208a implements InterfaceC17105c {

            /* JADX INFO: renamed from: a */
            public static InterfaceC17105c f62853a;

            /* JADX INFO: renamed from: b */
            private IBinder f62854b;

            public C26208a(IBinder iBinder) {
                this.f62854b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62854b;
            }

            @Override // com.octopus.p1218ad.p1221c.p1223b.InterfaceC17105c
            /* JADX INFO: renamed from: a */
            public void mo74150a(int i, long j, boolean z, float f, double d, String str) throws Throwable {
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
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (!this.f62854b.transact(1, parcelObtain, parcelObtain2, 0) && a.m74153a() != null) {
                        a.m74153a().mo74150a(i, j, z, f, d, str);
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

            @Override // com.octopus.p1218ad.p1221c.p1223b.InterfaceC17105c
            /* JADX INFO: renamed from: a */
            public void mo74151a(InterfaceC17104b interfaceC17104b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                    parcelObtain.writeStrongBinder(interfaceC17104b != null ? interfaceC17104b.asBinder() : null);
                    if (!this.f62854b.transact(2, parcelObtain, parcelObtain2, 0) && a.m74153a() != null) {
                        a.m74153a().mo74151a(interfaceC17104b);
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

            @Override // com.octopus.p1218ad.p1221c.p1223b.InterfaceC17105c
            /* JADX INFO: renamed from: b */
            public void mo74152b(InterfaceC17104b interfaceC17104b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                    parcelObtain.writeStrongBinder(interfaceC17104b != null ? interfaceC17104b.asBinder() : null);
                    if (!this.f62854b.transact(3, parcelObtain, parcelObtain2, 0) && a.m74153a() != null) {
                        a.m74153a().mo74152b(interfaceC17104b);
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
        public static InterfaceC17105c m74153a() {
            return C26208a.f62853a;
        }
    }
}
