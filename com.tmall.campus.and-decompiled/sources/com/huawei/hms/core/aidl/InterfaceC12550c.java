package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.huawei.hms.core.aidl.c */
/* JADX INFO: compiled from: IAIDLCallback.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC12550c extends IInterface {

    /* JADX INFO: renamed from: com.huawei.hms.core.aidl.c$a */
    /* JADX INFO: compiled from: IAIDLCallback.java */
    public static abstract class a extends Binder implements InterfaceC12550c {

        /* JADX INFO: renamed from: com.huawei.hms.core.aidl.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IAIDLCallback.java */
        public static class C26082a implements InterfaceC12550c {

            /* JADX INFO: renamed from: b */
            public static InterfaceC12550c f53111b;

            /* JADX INFO: renamed from: a */
            private IBinder f53112a;

            public C26082a(IBinder iBinder) {
                this.f53112a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f53112a;
            }
        }

        public a() {
            attachInterface(this, "com.huawei.hms.core.aidl.IAIDLCallback");
        }

        public static InterfaceC12550c asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC12550c)) ? new C26082a(iBinder) : (InterfaceC12550c) iInterfaceQueryLocalInterface;
        }

        public static InterfaceC12550c getDefaultImpl() {
            return C26082a.f53111b;
        }

        public static boolean setDefaultImpl(InterfaceC12550c interfaceC12550c) {
            if (C26082a.f53111b != null || interfaceC12550c == null) {
                return false;
            }
            C26082a.f53111b = interfaceC12550c;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.huawei.hms.core.aidl.IAIDLCallback");
                call(parcel.readInt() != 0 ? C12549b.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.huawei.hms.core.aidl.IAIDLCallback");
            return true;
        }
    }

    void call(C12549b c12549b) throws RemoteException;
}
