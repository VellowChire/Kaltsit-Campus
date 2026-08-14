package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1535a.p1536a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Base64;
import android.util.Log;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1535a.p1536a.C23294a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.C23297b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23296a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23298c;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.a.a.b */
/* JADX INFO: loaded from: classes7.dex */
public class ServiceConnectionC23295b implements ServiceConnection {

    /* JADX INFO: renamed from: b */
    public Context f72733b;

    /* JADX INFO: renamed from: a */
    public C23294a.a f72732a = new C23294a.a();

    /* JADX INFO: renamed from: c */
    public b f72734c = new b();

    /* JADX INFO: renamed from: d */
    public c f72735d = new c();

    /* JADX INFO: renamed from: e */
    public CountDownLatch f72736e = new CountDownLatch(2);

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.a.a.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IBinder f72737a;

        public a(IBinder iBinder) {
            this.f72737a = iBinder;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC23298c c23297b;
            try {
                Binder.getCallingPid();
                IBinder iBinder = this.f72737a;
                if (iBinder == null) {
                    c23297b = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5561j.f20235a);
                    c23297b = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23298c)) ? new C23297b(this.f72737a) : (InterfaceC23298c) iInterfaceQueryLocalInterface;
                }
                try {
                    C23329t.m80223e("AdvertisingIdPlatform", "onServiceConnected-debug4-" + c23297b);
                    c23297b.mo79893a(ServiceConnectionC23295b.this.f72734c);
                    C23329t.m80223e("AdvertisingIdPlatform", "onServiceConnected-debug5-");
                    c23297b.mo79894b(ServiceConnectionC23295b.this.f72735d);
                    C23329t.m80223e("AdvertisingIdPlatform", "onServiceConnected-debug6-");
                } catch (Exception e) {
                    e = e;
                    C23329t.m80223e("AdvertisingIdPlatform", "onServiceConnected4");
                    Log.e("AdvertisingIdPlatform", "onServiceConnected error:" + e.getMessage());
                    ServiceConnectionC23295b.this.f72736e.countDown();
                    ServiceConnectionC23295b.this.f72736e.countDown();
                    ServiceConnectionC23295b.this.m79889a();
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.a.a.b$b */
    public class b extends InterfaceC23296a.a {
        public b() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23296a
        /* JADX INFO: renamed from: a */
        public void mo79891a(int i, long j, boolean z, float f, double d, String str) {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23296a
        /* JADX INFO: renamed from: a */
        public void mo79892a(int i, Bundle bundle) {
            Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult retCode=" + i + " retInfo=" + bundle);
            if (i != 0 || bundle == null) {
                Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult error retCode=$ " + i);
            } else if (ServiceConnectionC23295b.this.f72732a != null) {
                String string = bundle.getString("oa_id_flag");
                ServiceConnectionC23295b.this.f72732a.f72730a = string;
                C23329t.m80223e("AdvertisingIdPlatform", "OAIDCallBack handleResult success " + string);
                try {
                    Context context = ServiceConnectionC23295b.this.f72733b;
                    Context applicationContext = context != null ? context.getApplicationContext() : C23312c.m80008e();
                    C23330u.m80232b(applicationContext, "ubix_sp_special_seed", "seed", Base64.encodeToString(string.getBytes(), 10));
                    C23330u.m80227a(applicationContext, "ubix_sp_special_seed", "seed_time", System.currentTimeMillis());
                } catch (Throwable unused) {
                }
            }
            ServiceConnectionC23295b.this.f72736e.countDown();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.a.a.b$c */
    public class c extends InterfaceC23296a.a {
        public c() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23296a
        /* JADX INFO: renamed from: a */
        public void mo79891a(int i, long j, boolean z, float f, double d, String str) {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23296a
        /* JADX INFO: renamed from: a */
        public void mo79892a(int i, Bundle bundle) {
            Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult retCode=" + i + " retInfo= " + bundle);
            if (i != 0 || bundle == null) {
                Log.e("AdvertisingIdPlatform", "OAIDLimitCallback handleResult error retCode= " + i);
            } else if (ServiceConnectionC23295b.this.f72732a != null) {
                boolean z = bundle.getBoolean("oa_id_limit_state");
                ServiceConnectionC23295b.this.f72732a.f72731b = z;
                C23329t.m80223e("AdvertisingIdPlatform", "OAIDLimitCallback handleResult success  isLimit=" + z);
            }
            ServiceConnectionC23295b.this.f72736e.countDown();
        }
    }

    public ServiceConnectionC23295b() {
        C23329t.m80223e("AdvertisingIdPlatform", "HonorSC");
    }

    /* JADX INFO: renamed from: a */
    public final void m79889a() {
        C23329t.m80223e("AdvertisingIdPlatform", "disconnect");
        try {
            this.f72733b.unbindService(this);
        } catch (Exception e) {
            Log.e("AdvertisingIdPlatform", "OAIDClientImpl#disconnect#Disconnect error::" + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m79890a(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.hihonor.id", 0);
            new Intent("com.hihonor.id.HnOaIdService").setPackage("com.hihonor.id");
            return !r5.queryIntentServices(r2, 0).isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C23329t.m80223e("AdvertisingIdPlatform", "onServiceConnected ");
        new Thread(new a(iBinder)).start();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C23329t.m80223e("AdvertisingIdPlatform", "onServiceDisconnected ");
        this.f72736e.countDown();
        this.f72736e.countDown();
    }
}
