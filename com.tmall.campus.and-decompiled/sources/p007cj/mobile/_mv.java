package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: loaded from: classes.dex */
public final class _mv implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f2026_a;

    /* JADX INFO: renamed from: _b */
    public _a4 f2027_b;

    /* JADX INFO: renamed from: _c */
    public ServiceConnectionC1668_a f2028_c = new ServiceConnectionC1668_a();

    /* JADX INFO: renamed from: cj.mobile._mv$_a */
    public class ServiceConnectionC1668_a implements ServiceConnection {
        public ServiceConnectionC1668_a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String string;
            try {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    th.printStackTrace();
                    string = null;
                }
                parcelObtain2.recycle();
                parcelObtain.recycle();
                _a4 _a4Var = _mv.this.f2027_b;
                if (_a4Var != null) {
                    _a4Var.mo379_a(string);
                }
                _mv _mvVar = _mv.this;
                _mvVar.f2026_a.unbindService(_mvVar.f2028_c);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            try {
                _a4 _a4Var = _mv.this.f2027_b;
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
                _mv _mvVar = _mv.this;
                _mvVar.f2026_a.unbindService(_mvVar.f2028_c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public _mv(Context context) {
        this.f2026_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        this.f2027_b = _a4Var;
        if (this.f2026_a == null) {
            if (_a4Var != null) {
                _a4Var.mo379_a("");
            }
        } else {
            try {
                Intent intent = new Intent();
                intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
                this.f2026_a.bindService(intent, this.f2028_c, 1);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
