package p007cj.mobile.p013jt.common.oaid.repeackage.com.heytap.openid;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.heytap.openid.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2265b extends Binder implements InterfaceC2266c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3174a = 0;

    public AbstractBinderC2265b() {
        attachInterface(this, "com.heytap.openid.IOpenID");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.heytap.openid.IOpenID");
            return true;
        }
        parcel.enforceInterface("com.heytap.openid.IOpenID");
        String strMo1429a = mo1429a(parcel.readString(), parcel.readString(), parcel.readString());
        parcel2.writeNoException();
        parcel2.writeString(strMo1429a);
        return true;
    }
}
