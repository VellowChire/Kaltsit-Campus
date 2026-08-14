package com.beizi.fusion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.beizi.fusion.bc */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6084bc extends IInterface {

    /* JADX INFO: renamed from: com.beizi.fusion.bc$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends Binder implements InterfaceC6084bc {

        /* JADX INFO: renamed from: com.beizi.fusion.bc$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25923a implements InterfaceC6084bc {

            /* JADX INFO: renamed from: b */
            public static InterfaceC6084bc f23201b;

            /* JADX INFO: renamed from: a */
            private IBinder f23202a;

            public C25923a(IBinder iBinder) {
                this.f23202a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23202a;
            }

            @Override // com.beizi.fusion.InterfaceC6084bc
            public String getOAID() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (!this.f23202a.transact(1, parcelObtain, parcelObtain2, 0) && a.m20131b() != null) {
                        return a.m20131b().getOAID();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.beizi.fusion.InterfaceC6084bc
            public boolean isSupport() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    if (!this.f23202a.transact(3, parcelObtain, parcelObtain2, 0) && a.m20131b() != null) {
                        return a.m20131b().isSupport();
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
        public static InterfaceC6084bc m20130a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3765a.a.f5476a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC6084bc)) ? new C25923a(iBinder) : (InterfaceC6084bc) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6084bc m20131b() {
            return C25923a.f23201b;
        }
    }

    String getOAID();

    boolean isSupport();
}
