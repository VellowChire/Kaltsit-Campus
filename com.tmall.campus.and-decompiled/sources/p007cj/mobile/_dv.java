package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile._er;

/* JADX INFO: loaded from: classes.dex */
public final class _dv implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f762_a;

    /* JADX INFO: renamed from: cj.mobile._dv$_a */
    public class ServiceConnectionC1504_a implements ServiceConnection {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _a4 f763_a;

        public ServiceConnectionC1504_a(_a4 _a4Var) {
            this.f763_a = _a4Var;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            _er _aVar;
            try {
                int i = _er.AbstractBinderC1518_a.f845_a;
                if (iBinder == null) {
                    _aVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
                    _aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof _er)) ? new _er.AbstractBinderC1518_a._a(iBinder) : (_er) iInterfaceQueryLocalInterface;
                }
                if (this.f763_a != null) {
                    this.f763_a.mo379_a(_aVar != null ? _aVar.mo630_a() : "");
                }
                _dv.this.f762_a.unbindService(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            try {
                _a4 _a4Var = this.f763_a;
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
                _dv.this.f762_a.unbindService(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public _dv(Context context) {
        this.f762_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        if (this.f762_a == null) {
            if (_a4Var != null) {
                _a4Var.mo379_a("");
            }
        } else {
            Intent intent = new Intent("android.service.action.msa");
            intent.setPackage("com.android.creator");
            this.f762_a.bindService(intent, new ServiceConnectionC1504_a(_a4Var), 1);
        }
    }
}
