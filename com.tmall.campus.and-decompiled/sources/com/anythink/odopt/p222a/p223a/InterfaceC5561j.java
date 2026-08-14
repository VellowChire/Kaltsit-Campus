package com.anythink.odopt.p222a.p223a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.j */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5561j extends IInterface {

    /* JADX INFO: renamed from: a */
    public static final String f20235a = "com.hihonor.cloudservice.oaid.IOAIDService";

    /* JADX INFO: renamed from: a */
    void mo17091a(int i, long j, boolean z, float f, double d, String str);

    /* JADX INFO: renamed from: a */
    void mo17092a(InterfaceC5560i interfaceC5560i);

    /* JADX INFO: renamed from: b */
    void mo17093b(InterfaceC5560i interfaceC5560i);

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.j$a */
    public static abstract class a extends Binder implements InterfaceC5561j {
        public a() {
            attachInterface(this, InterfaceC5561j.f20235a);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC5561j m17094a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5561j.f20235a);
            if (iInterfaceQueryLocalInterface instanceof InterfaceC5561j) {
                return (InterfaceC5561j) iInterfaceQueryLocalInterface;
            }
            return new C25910a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(InterfaceC5561j.f20235a);
                mo17091a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(InterfaceC5561j.f20235a);
                mo17092a(InterfaceC5560i.a.m17090a(parcel.readStrongBinder()));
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
            mo17093b(InterfaceC5560i.a.m17090a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.anythink.odopt.a.a.j$a$a, reason: collision with other inner class name */
        public static class C25910a implements InterfaceC5561j {

            /* JADX INFO: renamed from: b */
            private IBinder f20236b;

            public C25910a(IBinder iBinder) {
                this.f20236b = iBinder;
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5561j
            /* JADX INFO: renamed from: a */
            public final void mo17091a(int i, long j, boolean z, float f, double d, String str) {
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
                    this.f20236b.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5561j
            /* JADX INFO: renamed from: a */
            public final void mo17092a(InterfaceC5560i interfaceC5560i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                    parcelObtain.writeStrongBinder(interfaceC5560i != null ? interfaceC5560i.asBinder() : null);
                    this.f20236b.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.anythink.odopt.p222a.p223a.InterfaceC5561j
            /* JADX INFO: renamed from: b */
            public final void mo17093b(InterfaceC5560i interfaceC5560i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                    parcelObtain.writeStrongBinder(interfaceC5560i != null ? interfaceC5560i.asBinder() : null);
                    this.f20236b.transact(3, parcelObtain, parcelObtain2, 0);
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
                return this.f20236b;
            }
        }
    }
}
