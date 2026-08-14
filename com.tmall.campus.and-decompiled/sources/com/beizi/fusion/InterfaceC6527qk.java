package com.beizi.fusion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p053c.C3658b;

/* JADX INFO: renamed from: com.beizi.fusion.qk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6527qk extends IInterface {

    /* JADX INFO: renamed from: com.beizi.fusion.qk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends Binder implements InterfaceC6527qk {

        /* JADX INFO: renamed from: com.beizi.fusion.qk$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25939a implements InterfaceC6527qk {

            /* JADX INFO: renamed from: b */
            public static InterfaceC6527qk f25953b;

            /* JADX INFO: renamed from: a */
            private IBinder f25954a;

            public C25939a(IBinder iBinder) {
                this.f25954a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25954a;
            }

            @Override // com.beizi.fusion.InterfaceC6527qk
            public String getOaid() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(C3658b.f4934a);
                    if (!this.f25954a.transact(1, parcelObtain, parcelObtain2, 0) && a.m24017b() != null) {
                        return a.m24017b().getOaid();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.beizi.fusion.InterfaceC6527qk
            public boolean isOaidTrackLimited() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(C3658b.f4934a);
                    if (!this.f25954a.transact(2, parcelObtain, parcelObtain2, 0) && a.m24017b() != null) {
                        return a.m24017b().isOaidTrackLimited();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC6527qk m24016a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(C3658b.f4934a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC6527qk)) ? new C25939a(iBinder) : (InterfaceC6527qk) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6527qk m24017b() {
            return C25939a.f25953b;
        }
    }

    String getOaid();

    boolean isOaidTrackLimited();
}
