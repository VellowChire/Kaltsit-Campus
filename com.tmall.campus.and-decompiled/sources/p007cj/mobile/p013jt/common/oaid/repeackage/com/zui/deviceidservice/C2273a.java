package p007cj.mobile.p013jt.common.oaid.repeackage.com.zui.deviceidservice;

import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.zui.deviceidservice.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2273a implements InterfaceC2275c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3179a;

    public C2273a(IBinder iBinder) {
        this.f3179a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3179a;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.zui.deviceidservice.InterfaceC2275c
    /* JADX INFO: renamed from: c */
    public final String mo1435c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
            if (!this.f3179a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2274b.f3180a;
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

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.zui.deviceidservice.InterfaceC2275c
    /* JADX INFO: renamed from: f */
    public final boolean mo1436f() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
            if (!this.f3179a.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2274b.f3180a;
            }
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }
}
