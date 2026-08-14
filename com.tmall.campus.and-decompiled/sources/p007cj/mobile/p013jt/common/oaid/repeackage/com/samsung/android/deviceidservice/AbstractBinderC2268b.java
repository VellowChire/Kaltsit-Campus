package p007cj.mobile.p013jt.common.oaid.repeackage.com.samsung.android.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.samsung.android.deviceidservice.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2268b extends Binder implements InterfaceC2269c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3176a = 0;

    public AbstractBinderC2268b() {
        attachInterface(this, InterfaceC3720a.a.f5171a);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface(InterfaceC3720a.a.f5171a);
            String strMo1430c = mo1430c();
            parcel2.writeNoException();
            parcel2.writeString(strMo1430c);
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface(InterfaceC3720a.a.f5171a);
            parcel.readString();
            String strM1432b = m1432b();
            parcel2.writeNoException();
            parcel2.writeString(strM1432b);
            return true;
        }
        if (i != 3) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(InterfaceC3720a.a.f5171a);
            return true;
        }
        parcel.enforceInterface(InterfaceC3720a.a.f5171a);
        parcel.readString();
        String strM1431a = m1431a();
        parcel2.writeNoException();
        parcel2.writeString(strM1431a);
        return true;
    }
}
