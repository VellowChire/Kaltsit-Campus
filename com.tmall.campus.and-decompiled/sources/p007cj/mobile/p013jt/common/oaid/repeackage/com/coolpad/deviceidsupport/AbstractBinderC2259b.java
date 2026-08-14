package p007cj.mobile.p013jt.common.oaid.repeackage.com.coolpad.deviceidsupport;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.coolpad.deviceidsupport.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2259b extends Binder implements InterfaceC2260c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3170a = 0;

    public AbstractBinderC2259b() {
        attachInterface(this, "com.coolpad.deviceidsupport.IDeviceIdManager");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1598968902) {
            parcel2.writeString("com.coolpad.deviceidsupport.IDeviceIdManager");
            return true;
        }
        switch (i) {
            case 1:
                parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                parcel.readString();
                String strM1423d = m1423d();
                parcel2.writeNoException();
                parcel2.writeString(strM1423d);
                return true;
            case 2:
                parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                String strMo1420a = mo1420a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo1420a);
                return true;
            case 3:
                parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                parcel.readString();
                String strM1422b = m1422b();
                parcel2.writeNoException();
                parcel2.writeString(strM1422b);
                return true;
            case 4:
                parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                parcel.readString();
                String strM1421a = m1421a();
                parcel2.writeNoException();
                parcel2.writeString(strM1421a);
                return true;
            case 5:
                parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                parcel.readString();
                String strM1424h = m1424h();
                parcel2.writeNoException();
                parcel2.writeString(strM1424h);
                return true;
            case 6:
                parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                boolean zM1426n = m1426n();
                parcel2.writeNoException();
                parcel2.writeInt(zM1426n ? 1 : 0);
                return true;
            case 7:
                parcel.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                String strM1425j = m1425j();
                parcel2.writeNoException();
                parcel2.writeString(strM1425j);
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
