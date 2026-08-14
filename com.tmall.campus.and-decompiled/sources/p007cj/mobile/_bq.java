package p007cj.mobile;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile._eh;

/* JADX INFO: loaded from: classes.dex */
public final class _bq implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f405_a;

    /* JADX INFO: renamed from: cj.mobile._bq$_a */
    public class ServiceConnectionC1472_a implements ServiceConnection {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _a4 f406_a;

        public ServiceConnectionC1472_a(_a4 _a4Var) {
            this.f406_a = _a4Var;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            _eh _aVar;
            try {
                int i = _eh.AbstractBinderC1516_a.f841_a;
                if (iBinder == null) {
                    _aVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                    _aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof _eh)) ? new _eh.AbstractBinderC1516_a._a(iBinder) : (_eh) iInterfaceQueryLocalInterface;
                }
                if (this.f406_a != null) {
                    this.f406_a.mo379_a(_aVar != null ? _aVar.mo611_a(_bq.this.f405_a.getPackageName()) : "");
                }
                _bq.this.f405_a.unbindService(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            try {
                _a4 _a4Var = this.f406_a;
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
                _bq.this.f405_a.unbindService(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public _bq(Context context) {
        this.f405_a = context instanceof Application ? context : context.getApplicationContext();
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        try {
            if (this.f405_a == null) {
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
            } else {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
                this.f405_a.bindService(intent, new ServiceConnectionC1472_a(_a4Var), 1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
