package p007cj.mobile.p013jt.common.oaid.repeackage.com.heytap.openid;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.heytap.openid.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2264a implements InterfaceC2266c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3173a;

    public C2264a(IBinder iBinder) {
        this.f3173a = iBinder;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.heytap.openid.InterfaceC2266c
    /* JADX INFO: renamed from: a */
    public final String mo1429a(String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.f3173a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3173a;
    }
}
