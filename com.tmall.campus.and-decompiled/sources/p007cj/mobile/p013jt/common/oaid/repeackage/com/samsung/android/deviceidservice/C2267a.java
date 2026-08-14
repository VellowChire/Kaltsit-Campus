package p007cj.mobile.p013jt.common.oaid.repeackage.com.samsung.android.deviceidservice;

import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.samsung.android.deviceidservice.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2267a implements InterfaceC2269c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3175a;

    public C2267a(IBinder iBinder) {
        this.f3175a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3175a;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.samsung.android.deviceidservice.InterfaceC2269c
    /* JADX INFO: renamed from: c */
    public final String mo1430c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
            if (!this.f3175a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2268b.f3176a;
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
}
