package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import java.util.concurrent.CountDownLatch;
import p007cj.mobile.C1444_5;

/* JADX INFO: loaded from: classes.dex */
public final class _e5 implements ServiceConnection {

    /* JADX INFO: renamed from: _a */
    public Context f800_a;

    /* JADX INFO: renamed from: _b */
    public C1444_5._a f801_b = new C1444_5._a();

    /* JADX INFO: renamed from: _c */
    public BinderC1510_b f802_c = new BinderC1510_b();

    /* JADX INFO: renamed from: _d */
    public BinderC1509_a f803_d = new BinderC1509_a();

    /* JADX INFO: renamed from: _e */
    public CountDownLatch f804_e = new CountDownLatch(2);

    /* JADX INFO: renamed from: cj.mobile._e5$_a */
    public class BinderC1509_a extends _ek {
        public BinderC1509_a() {
        }

        @Override // p007cj.mobile._ek
        /* JADX INFO: renamed from: _a */
        public final void mo595_a(int i, Bundle bundle) {
            if (i == 0 && bundle != null && _e5.this.f801_b != null) {
                _e5.this.f801_b.f209_b = bundle.getBoolean("oa_id_limit_state");
            }
            _e5.this.f804_e.countDown();
        }

        @Override // p007cj.mobile._ek
        /* JADX INFO: renamed from: _c */
        public final void mo596_c() {
        }
    }

    /* JADX INFO: renamed from: cj.mobile._e5$_b */
    public class BinderC1510_b extends _ek {
        public BinderC1510_b() {
        }

        @Override // p007cj.mobile._ek
        /* JADX INFO: renamed from: _a */
        public final void mo595_a(int i, Bundle bundle) {
            if (i == 0 && bundle != null && _e5.this.f801_b != null) {
                String string = bundle.getString("oa_id_flag");
                _e5.this.f801_b.f208_a = string;
                try {
                    _a3 _a3VarM378_a = _a3.m378_a();
                    Context context = _e5.this.f800_a;
                    _a3VarM378_a.getClass();
                    try {
                        _kj.m841_a(context, "ptg_ids_sp_honor_oaid", string);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } catch (Throwable unused) {
                }
            }
            _e5.this.f804_e.countDown();
        }

        @Override // p007cj.mobile._ek
        /* JADX INFO: renamed from: _c */
        public final void mo596_c() {
        }
    }

    /* JADX INFO: renamed from: cj.mobile._e5$_c */
    public class RunnableC1511_c implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final IBinder f807_a;

        public RunnableC1511_c(IBinder iBinder) {
            this.f807_a = iBinder;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x001d, code lost:
        
            r0 = null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            _el _elVar;
            IBinder iBinder;
            try {
                Binder.getCallingPid();
                iBinder = this.f807_a;
            } catch (Exception unused) {
                _elVar = null;
            }
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5561j.f20235a);
                _elVar = iInterfaceQueryLocalInterface instanceof _el ? (_el) iInterfaceQueryLocalInterface : new _el(this.f807_a);
            } else {
                _elVar = null;
            }
            try {
                _elVar.m615_a(_e5.this.f802_c);
                _elVar.m614_a(_e5.this.f803_d);
            } catch (Exception unused2) {
                _e5.this.f804_e.countDown();
                _e5.this.f804_e.countDown();
                _e5 _e5Var = _e5.this;
                _e5Var.getClass();
                try {
                    _e5Var.f800_a.unbindService(_e5Var);
                } catch (Exception unused3) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m594_a(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.hihonor.id", 0);
            new Intent("com.hihonor.id.HnOaIdService").setPackage("com.hihonor.id");
            return !r4.queryIntentServices(r2, 0).isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        new Thread(new RunnableC1511_c(iBinder)).start();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f804_e.countDown();
        this.f804_e.countDown();
    }
}
