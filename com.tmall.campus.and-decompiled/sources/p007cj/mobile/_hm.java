package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.security.MessageDigest;
import p007cj.mobile._hn;

/* JADX INFO: loaded from: classes.dex */
public final class _hm implements _eg {

    /* JADX INFO: renamed from: _a */
    public Context f1322_a;

    /* JADX INFO: renamed from: _b */
    public String f1323_b;

    /* JADX INFO: renamed from: cj.mobile._hm$_a */
    public class ServiceConnectionC1583_a implements ServiceConnection {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _a4 f1324_a;

        public ServiceConnectionC1583_a(_a4 _a4Var) {
            this.f1324_a = _a4Var;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            _hn c1584_a;
            try {
                int i = _hn.AbstractBinderC1585_b.f1327_a;
                if (iBinder == null) {
                    c1584_a = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
                    c1584_a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof _hn)) ? new _hn.C1584_a(iBinder) : (_hn) iInterfaceQueryLocalInterface;
                }
                if (c1584_a == null) {
                    _a4 _a4Var = this.f1324_a;
                    if (_a4Var != null) {
                        _a4Var.mo379_a("");
                    }
                    _hm.this.f1322_a.unbindService(this);
                    return;
                }
                try {
                    String strM755_a = _hm.m755_a(_hm.this, c1584_a);
                    _a4 _a4Var2 = this.f1324_a;
                    if (_a4Var2 != null) {
                        _a4Var2.mo379_a(strM755_a);
                    }
                } catch (Exception e) {
                    _a4 _a4Var3 = this.f1324_a;
                    if (_a4Var3 != null) {
                        _a4Var3.mo379_a("");
                    }
                    e.printStackTrace();
                }
                _hm.this.f1322_a.unbindService(this);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            try {
                _a4 _a4Var = this.f1324_a;
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
                _hm.this.f1322_a.unbindService(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public _hm(Context context) {
        this.f1322_a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m755_a(_hm _hmVar, _hn _hnVar) {
        Signature[] signatureArr;
        String string;
        String packageName = _hmVar.f1322_a.getPackageName();
        String string2 = null;
        if (_hmVar.f1323_b == null) {
            try {
                signatureArr = _hmVar.f1322_a.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Throwable th) {
                th.printStackTrace();
                signatureArr = null;
            }
            if (signatureArr == null || signatureArr.length <= 0) {
                string = null;
                _hmVar.f1323_b = string;
            } else {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                        }
                        string = sb.toString();
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                _hmVar.f1323_b = string;
            }
        }
        _hn.C1584_a c1584_a = (_hn.C1584_a) _hnVar;
        String str = _hmVar.f1323_b;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
            parcelObtain.writeString(packageName);
            parcelObtain.writeString(str);
            parcelObtain.writeString("OUID");
            c1584_a.f1326_a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string2 = parcelObtain2.readString();
        } finally {
            try {
            } finally {
            }
        }
        return string2;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        try {
            if (this.f1322_a == null) {
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
            } else {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                this.f1322_a.bindService(intent, new ServiceConnectionC1583_a(_a4Var), 1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
