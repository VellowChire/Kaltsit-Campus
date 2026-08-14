package com.beizi.fusion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.beizi.fusion.ce */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6114ce extends IInterface {

    /* JADX INFO: renamed from: com.beizi.fusion.ce$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends Binder implements InterfaceC6114ce {

        /* JADX INFO: renamed from: com.beizi.fusion.ce$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25926a implements InterfaceC6114ce {

            /* JADX INFO: renamed from: b */
            public static InterfaceC6114ce f23364b;

            /* JADX INFO: renamed from: a */
            private IBinder f23365a;

            public C25926a(IBinder iBinder) {
                this.f23365a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23365a;
            }

            @Override // com.beizi.fusion.InterfaceC6114ce
            public String getSerID(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f23365a.transact(1, parcelObtain, parcelObtain2, 0) && a.m20442b() != null) {
                        return a.m20442b().getSerID(str, str2, str3);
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
        public static InterfaceC6114ce m20441a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC6114ce)) ? new C25926a(iBinder) : (InterfaceC6114ce) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6114ce m20442b() {
            return C25926a.f23364b;
        }
    }

    String getSerID(String str, String str2, String str3);
}
