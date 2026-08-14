package com.beizi.fusion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.beizi.fusion.cc */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6112cc extends IInterface {

    /* JADX INFO: renamed from: com.beizi.fusion.cc$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends Binder implements InterfaceC6112cc {

        /* JADX INFO: renamed from: com.beizi.fusion.cc$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25925a implements InterfaceC6112cc {

            /* JADX INFO: renamed from: b */
            public static InterfaceC6112cc f23362b;

            /* JADX INFO: renamed from: a */
            private IBinder f23363a;

            public C25925a(IBinder iBinder) {
                this.f23363a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23363a;
            }

            @Override // com.beizi.fusion.InterfaceC6112cc
            public String getOAID() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f23363a.transact(3, parcelObtain, parcelObtain2, 0) && a.m20440b() != null) {
                        return a.m20440b().getOAID();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.beizi.fusion.InterfaceC6112cc
            public boolean isSupport() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f23363a.transact(1, parcelObtain, parcelObtain2, 0) && a.m20440b() != null) {
                        return a.m20440b().isSupport();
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
        public static InterfaceC6112cc m20439a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC6112cc)) ? new C25925a(iBinder) : (InterfaceC6112cc) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6112cc m20440b() {
            return C25925a.f23362b;
        }
    }

    String getOAID();

    boolean isSupport();
}
