package com.beizi.fusion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.beizi.fusion.yb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6786yb extends IInterface {

    /* JADX INFO: renamed from: com.beizi.fusion.yb$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends Binder implements InterfaceC6786yb {

        /* JADX INFO: renamed from: com.beizi.fusion.yb$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25949a implements InterfaceC6786yb {

            /* JADX INFO: renamed from: b */
            public static InterfaceC6786yb f27801b;

            /* JADX INFO: renamed from: a */
            private IBinder f27802a;

            public C25949a(IBinder iBinder) {
                this.f27802a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f27802a;
            }

            @Override // com.beizi.fusion.InterfaceC6786yb
            public String getOAID(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f27802a.transact(2, parcelObtain, parcelObtain2, 0) && a.m26141b() != null) {
                        return a.m26141b().getOAID(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC6786yb m26140a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC6786yb)) ? new C25949a(iBinder) : (InterfaceC6786yb) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6786yb m26141b() {
            return C25949a.f27801b;
        }
    }

    String getOAID(String str);
}
