package com.beizi.fusion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.beizi.fusion.fi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6202fi extends IInterface {

    /* JADX INFO: renamed from: com.beizi.fusion.fi$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends Binder implements InterfaceC6202fi {

        /* JADX INFO: renamed from: com.beizi.fusion.fi$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25929a implements InterfaceC6202fi {

            /* JADX INFO: renamed from: b */
            public static InterfaceC6202fi f23997b;

            /* JADX INFO: renamed from: a */
            private IBinder f23998a;

            public C25929a(IBinder iBinder) {
                this.f23998a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23998a;
            }

            @Override // com.beizi.fusion.InterfaceC6202fi
            public String getOAID() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f23998a.transact(3, parcelObtain, parcelObtain2, 0) && a.m21207b() != null) {
                        return a.m21207b().getOAID();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.beizi.fusion.InterfaceC6202fi
            public boolean isSupported() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f23998a.transact(1, parcelObtain, parcelObtain2, 0) && a.m21207b() != null) {
                        return a.m21207b().isSupported();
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
        public static InterfaceC6202fi m21206a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC6202fi)) ? new C25929a(iBinder) : (InterfaceC6202fi) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6202fi m21207b() {
            return C25929a.f23997b;
        }
    }

    String getOAID();

    boolean isSupported();
}
