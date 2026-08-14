package p007cj.mobile.p013jt.common.oaid.repeackage.com.uodis.opendevice.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p053c.C3658b;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.uodis.opendevice.aidl.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2271b extends Binder implements InterfaceC2272c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3178a = 0;

    public AbstractBinderC2271b() {
        attachInterface(this, C3658b.f4934a);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface(C3658b.f4934a);
            String strMo1434l = mo1434l();
            parcel2.writeNoException();
            parcel2.writeString(strMo1434l);
            return true;
        }
        if (i != 2) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(C3658b.f4934a);
            return true;
        }
        parcel.enforceInterface(C3658b.f4934a);
        boolean zMo1433g = mo1433g();
        parcel2.writeNoException();
        parcel2.writeInt(zMo1433g ? 1 : 0);
        return true;
    }
}
