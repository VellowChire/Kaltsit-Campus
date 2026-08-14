package p007cj.mobile.p013jt.common.oaid.repeackage.com.coolpad.deviceidsupport;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.coolpad.deviceidsupport.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2258a implements InterfaceC2260c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3169a;

    public C2258a(IBinder iBinder) {
        this.f3169a = iBinder;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.coolpad.deviceidsupport.InterfaceC2260c
    /* JADX INFO: renamed from: a */
    public final String mo1420a(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            parcelObtain.writeString(str);
            if (!this.f3169a.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2259b.f3170a;
            }
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3169a;
    }
}
