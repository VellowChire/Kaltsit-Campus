package p007cj.mobile.p013jt.common.oaid.repeackage.com.bun.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.bun.lib.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2256b extends Binder implements InterfaceC2257c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3168a = 0;

    public AbstractBinderC2256b() {
        attachInterface(this, "com.bun.lib.MsaIdInterface");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1598968902) {
            parcel2.writeString("com.bun.lib.MsaIdInterface");
            return true;
        }
        switch (i) {
            case 1:
                parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                boolean zMo1415e = mo1415e();
                parcel2.writeNoException();
                parcel2.writeInt(zMo1415e ? 1 : 0);
                return true;
            case 2:
                parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                boolean zM1419o = m1419o();
                parcel2.writeNoException();
                parcel2.writeInt(zM1419o ? 1 : 0);
                return true;
            case 3:
                parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                String strMo1414c = mo1414c();
                parcel2.writeNoException();
                parcel2.writeString(strMo1414c);
                return true;
            case 4:
                parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                String strM1417b = m1417b();
                parcel2.writeNoException();
                parcel2.writeString(strM1417b);
                return true;
            case 5:
                parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                String strM1416a = m1416a();
                parcel2.writeNoException();
                parcel2.writeString(strM1416a);
                return true;
            case 6:
                parcel.enforceInterface("com.bun.lib.MsaIdInterface");
                m1418k();
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
