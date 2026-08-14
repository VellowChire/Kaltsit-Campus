package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;
import p007cj.mobile._ei;

/* JADX INFO: loaded from: classes.dex */
public final class _fk implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f1016_a;

    /* JADX INFO: renamed from: _b */
    public _a4 f1017_b;

    /* JADX INFO: renamed from: _c */
    public ServiceConnectionC1530_a f1018_c = new ServiceConnectionC1530_a();

    /* JADX INFO: renamed from: cj.mobile._fk$_a */
    public class ServiceConnectionC1530_a implements ServiceConnection {
        public ServiceConnectionC1530_a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String string;
            IInterface iInterfaceQueryLocalInterface;
            try {
                int i = _ei.AbstractBinderC1517_a.f843_a;
                if (iBinder != null && (iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3765a.a.f5476a)) != null && (iInterfaceQueryLocalInterface instanceof _ei)) {
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        string = null;
                    } catch (Throwable th2) {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th2;
                    }
                }
                parcelObtain2.recycle();
                parcelObtain.recycle();
                _a4 _a4Var = _fk.this.f1017_b;
                if (_a4Var != null) {
                    _a4Var.mo379_a(string);
                }
                _fk _fkVar = _fk.this;
                _fkVar.f1016_a.unbindService(_fkVar.f1018_c);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            try {
                _a4 _a4Var = _fk.this.f1017_b;
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
                _fk _fkVar = _fk.this;
                _fkVar.f1016_a.unbindService(_fkVar.f1018_c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public _fk(Context context) {
        this.f1016_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        try {
            this.f1017_b = _a4Var;
            if (this.f1016_a == null) {
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
            } else {
                Intent intent = new Intent();
                intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
                this.f1016_a.bindService(intent, this.f1018_c, 1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
