package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile._ee;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _dw implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f765_a;

    /* JADX INFO: renamed from: _b */
    public ServiceConnectionC1505_a f766_b;

    /* JADX INFO: renamed from: _c */
    public volatile boolean f767_c = false;

    /* JADX INFO: renamed from: cj.mobile._dw$_a */
    public class ServiceConnectionC1505_a implements ServiceConnection {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _a4 f768_a;

        /* JADX INFO: renamed from: cj.mobile._dw$_a$_a */
        public class _a implements Runnable {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ _ee f770_a;

            /* JADX INFO: renamed from: cj.mobile._dw$_a$_a$_a, reason: collision with other inner class name */
            public class RunnableC25865_a implements Runnable {

                /* JADX INFO: renamed from: _a */
                public final /* synthetic */ String f772_a;

                public RunnableC25865_a(String str) {
                    this.f772_a = str;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ServiceConnectionC1505_a serviceConnectionC1505_a = ServiceConnectionC1505_a.this;
                    _dw _dwVar = _dw.this;
                    _a4 _a4Var = serviceConnectionC1505_a.f768_a;
                    String str = this.f772_a;
                    _dwVar.getClass();
                    if (_a4Var != null) {
                        _a4Var.mo379_a(str);
                    }
                    _dw.this.m587_a();
                }
            }

            /* JADX INFO: renamed from: cj.mobile._dw$_a$_a$_b */
            public class _b implements Runnable {
                public _b() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ServiceConnectionC1505_a serviceConnectionC1505_a = ServiceConnectionC1505_a.this;
                    _dw _dwVar = _dw.this;
                    _a4 _a4Var = serviceConnectionC1505_a.f768_a;
                    _dwVar.getClass();
                    if (_a4Var != null) {
                        _a4Var.mo379_a("");
                    }
                    _dw.this.m587_a();
                }
            }

            public _a(_ee _eeVar) {
                this.f770_a = _eeVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1976_d.m1231_c(new RunnableC25865_a(this.f770_a.mo609_b()));
                } catch (Throwable unused) {
                    C1976_d.m1231_c(new _b());
                }
            }
        }

        public ServiceConnectionC1505_a(_a4 _a4Var) {
            this.f768_a = _a4Var;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            _ee _aVar;
            _dw.this.f767_c = false;
            try {
                int i = _ee.AbstractBinderC1515_a.f839_a;
                if (iBinder == null) {
                    _aVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    _aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof _ee)) ? new _ee.AbstractBinderC1515_a._a(iBinder) : (_ee) iInterfaceQueryLocalInterface;
                }
                C1976_d.m1230_b(new _a(_aVar));
            } catch (Throwable unused) {
                _dw _dwVar = _dw.this;
                _a4 _a4Var = this.f768_a;
                _dwVar.getClass();
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
                _dw.this.m587_a();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            _dw.this.f767_c = false;
            _dw _dwVar = _dw.this;
            _a4 _a4Var = this.f768_a;
            _dwVar.getClass();
            if (_a4Var != null) {
                _a4Var.mo379_a("");
            }
            _dw.this.m587_a();
        }
    }

    public _dw(Context context) {
        this.f765_a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: _a */
    public final void m587_a() {
        ServiceConnectionC1505_a serviceConnectionC1505_a = this.f766_b;
        if (serviceConnectionC1505_a != null) {
            try {
                this.f765_a.unbindService(serviceConnectionC1505_a);
            } catch (Exception unused) {
            }
            this.f766_b = null;
        }
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        try {
            if (this.f765_a == null) {
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                    return;
                }
                return;
            }
            if (this.f767_c) {
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                    return;
                }
                return;
            }
            this.f766_b = new ServiceConnectionC1505_a(_a4Var);
            this.f767_c = true;
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (this.f765_a.bindService(intent, this.f766_b, 1)) {
                return;
            }
            this.f767_c = false;
            if (_a4Var != null) {
                _a4Var.mo379_a("");
            }
            m587_a();
        } catch (Throwable th) {
            th.printStackTrace();
            this.f767_c = false;
            if (_a4Var != null) {
                _a4Var.mo379_a("");
            }
            m587_a();
        }
    }
}
