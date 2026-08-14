package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.huawei.hms.core.aidl.d */
/* JADX INFO: compiled from: IAIDLInvoke.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC12551d extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo56416a(C12549b c12549b, InterfaceC12550c interfaceC12550c) throws RemoteException;

    /* JADX INFO: renamed from: com.huawei.hms.core.aidl.d$a */
    /* JADX INFO: compiled from: IAIDLInvoke.java */
    public static abstract class a extends Binder implements InterfaceC12551d {

        /* JADX INFO: renamed from: com.huawei.hms.core.aidl.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IAIDLInvoke.java */
        public static class C26083a implements InterfaceC12551d {

            /* JADX INFO: renamed from: b */
            public static InterfaceC12551d f53113b;

            /* JADX INFO: renamed from: a */
            private IBinder f53114a;

            public C26083a(IBinder iBinder) {
                this.f53114a = iBinder;
            }

            @Override // com.huawei.hms.core.aidl.InterfaceC12551d
            /* JADX INFO: renamed from: a */
            public void mo56416a(C12549b c12549b, InterfaceC12550c interfaceC12550c) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.core.aidl.IAIDLInvoke");
                    if (c12549b != null) {
                        parcelObtain.writeInt(1);
                        c12549b.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(interfaceC12550c != null ? interfaceC12550c.asBinder() : null);
                    if (this.f53114a.transact(2, parcelObtain, null, 1) || a.m56417a() == null) {
                        parcelObtain.recycle();
                    } else {
                        a.m56417a().mo56416a(c12549b, interfaceC12550c);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f53114a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC12551d m56418a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC12551d)) ? new C26083a(iBinder) : (InterfaceC12551d) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC12551d m56417a() {
            return C26083a.f53113b;
        }
    }
}
