package com.beizi.fusion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: com.beizi.fusion.zb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6814zb extends IInterface {

    /* JADX INFO: renamed from: com.beizi.fusion.zb$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends Binder implements InterfaceC6814zb {

        /* JADX INFO: renamed from: com.beizi.fusion.zb$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25951a implements InterfaceC6814zb {

            /* JADX INFO: renamed from: b */
            public static InterfaceC6814zb f27999b;

            /* JADX INFO: renamed from: a */
            private IBinder f28000a;

            public C25951a(IBinder iBinder) {
                this.f28000a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f28000a;
            }

            @Override // com.beizi.fusion.InterfaceC6814zb
            public String getOAID() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    if (!this.f28000a.transact(1, parcelObtain, parcelObtain2, 0) && a.m26304b() != null) {
                        return a.m26304b().getOAID();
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
        public static InterfaceC6814zb m26303a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3720a.a.f5171a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC6814zb)) ? new C25951a(iBinder) : (InterfaceC6814zb) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6814zb m26304b() {
            return C25951a.f27999b;
        }
    }

    String getOAID();
}
