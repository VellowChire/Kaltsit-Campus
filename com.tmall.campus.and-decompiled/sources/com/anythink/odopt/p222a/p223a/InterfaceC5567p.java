package com.anythink.odopt.p222a.p223a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.p */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5567p extends IInterface {

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.p$a */
    public static abstract class a extends Binder implements InterfaceC5567p {
        /* JADX INFO: renamed from: a */
        public static InterfaceC5567p m17118a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
                return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC5567p)) ? new C25911a(iBinder) : (InterfaceC5567p) iInterfaceQueryLocalInterface;
            } catch (Throwable unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: com.anythink.odopt.a.a.p$a$a, reason: collision with other inner class name */
        public static class C25911a implements InterfaceC5567p {

            /* JADX INFO: renamed from: a */
            public IBinder f20262a;

            public C25911a(IBinder iBinder) {
                this.f20262a = iBinder;
            }

            /* JADX INFO: renamed from: a */
            public final String m17119a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    try {
                        parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                        parcelObtain.writeString(str);
                        parcelObtain.writeString(str2);
                        parcelObtain.writeString(str3);
                        this.f20262a.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        return parcelObtain2.readString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        parcelObtain.recycle();
                        parcelObtain2.recycle();
                        return "";
                    }
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f20262a;
            }
        }
    }
}
