package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile._a */
/* JADX INFO: loaded from: classes.dex */
public final class C1449_a implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f213_a;

    /* JADX INFO: renamed from: _b */
    public _a4 f214_b;

    /* JADX INFO: renamed from: _c */
    public _a f215_c = new _a();

    /* JADX INFO: renamed from: cj.mobile._a$_a */
    public class _a implements ServiceConnection {
        public _a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String string;
            try {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    iBinder.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                    th.printStackTrace();
                    string = null;
                }
                parcelObtain.recycle();
                parcelObtain2.recycle();
                _a4 _a4Var = C1449_a.this.f214_b;
                if (_a4Var != null) {
                    _a4Var.mo379_a(string);
                }
                C1449_a c1449_a = C1449_a.this;
                c1449_a.f213_a.unbindService(c1449_a.f215_c);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            try {
                _a4 _a4Var = C1449_a.this.f214_b;
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
                C1449_a c1449_a = C1449_a.this;
                c1449_a.f213_a.unbindService(c1449_a.f215_c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C1449_a(Context context) {
        this.f213_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        this.f214_b = _a4Var;
        try {
            if (this.f213_a == null) {
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
            } else {
                Intent intent = new Intent();
                intent.setAction("com.asus.msa.action.ACCESS_DID");
                intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
                this.f213_a.bindService(intent, this.f215_c, 1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
