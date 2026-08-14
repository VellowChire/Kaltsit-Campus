package com.beizi.fusion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.beizi.fusion.mf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6394mf extends IInterface {

    /* JADX INFO: renamed from: com.beizi.fusion.mf$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends Binder implements InterfaceC6394mf {

        /* JADX INFO: renamed from: com.beizi.fusion.mf$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25934a implements InterfaceC6394mf {

            /* JADX INFO: renamed from: b */
            public static InterfaceC6394mf f25207b;

            /* JADX INFO: renamed from: a */
            private IBinder f25208a;

            public C25934a(IBinder iBinder) {
                this.f25208a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25208a;
            }

            @Override // com.beizi.fusion.InterfaceC6394mf
            public String getOAID() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f25208a.transact(3, parcelObtain, parcelObtain2, 0) && a.m23007b() != null) {
                        return a.m23007b().getOAID();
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
        public static InterfaceC6394mf m23006a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC6394mf)) ? new C25934a(iBinder) : (InterfaceC6394mf) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6394mf m23007b() {
            return C25934a.f25207b;
        }
    }

    String getOAID();
}
