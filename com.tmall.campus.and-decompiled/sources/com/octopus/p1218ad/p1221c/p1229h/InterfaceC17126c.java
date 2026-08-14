package com.octopus.p1218ad.p1221c.p1229h;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.octopus.ad.c.h.c */
/* JADX INFO: compiled from: IOpenID.java */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17126c extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo74202a(String str, String str2, String str3) throws RemoteException;

    /* JADX INFO: renamed from: com.octopus.ad.c.h.c$a */
    /* JADX INFO: compiled from: IOpenID.java */
    public static abstract class a extends Binder implements InterfaceC17126c {

        /* JADX INFO: renamed from: com.octopus.ad.c.h.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IOpenID.java */
        public static class C26210a implements InterfaceC17126c {

            /* JADX INFO: renamed from: b */
            public static InterfaceC17126c f62905b;

            /* JADX INFO: renamed from: a */
            public IBinder f62906a;

            public C26210a(IBinder iBinder) {
                this.f62906a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62906a;
            }

            @Override // com.octopus.p1218ad.p1221c.p1229h.InterfaceC17126c
            /* JADX INFO: renamed from: a */
            public String mo74202a(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f62906a.transact(1, parcelObtain, parcelObtain2, 0) && a.m74203a() != null) {
                        return a.m74203a().mo74202a(str, str2, str3);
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
        public static InterfaceC17126c m74203a() {
            return C26210a.f62905b;
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17126c m74204a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC17126c)) {
                return (InterfaceC17126c) iInterfaceQueryLocalInterface;
            }
            return new C26210a(iBinder);
        }
    }
}
