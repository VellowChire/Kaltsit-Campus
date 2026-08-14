package p007cj.mobile.p013jt.common.oaid.repeackage.com.zui.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.zui.deviceidservice.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2274b extends Binder implements InterfaceC2275c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3180a = 0;

    public AbstractBinderC2274b() {
        attachInterface(this, InterfaceC3765a.a.f5476a);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1598968902) {
            parcel2.writeString(InterfaceC3765a.a.f5476a);
            return true;
        }
        switch (i) {
            case 1:
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                String strMo1435c = mo1435c();
                parcel2.writeNoException();
                parcel2.writeString(strMo1435c);
                return true;
            case 2:
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                String strM1439d = m1439d();
                parcel2.writeNoException();
                parcel2.writeString(strM1439d);
                return true;
            case 3:
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                boolean zMo1436f = mo1436f();
                parcel2.writeNoException();
                parcel2.writeInt(zMo1436f ? 1 : 0);
                return true;
            case 4:
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                parcel.readString();
                String strM1438b = m1438b();
                parcel2.writeNoException();
                parcel2.writeString(strM1438b);
                return true;
            case 5:
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                parcel.readString();
                String strM1437a = m1437a();
                parcel2.writeNoException();
                parcel2.writeString(strM1437a);
                return true;
            case 6:
                parcel.enforceInterface(InterfaceC3765a.a.f5476a);
                parcel.readString();
                String strM1440m = m1440m();
                parcel2.writeNoException();
                parcel2.writeString(strM1440m);
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
