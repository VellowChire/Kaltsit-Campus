package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.hihonor.ads.identifier.AdvertisingIdClient;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1535a.p1536a.C23294a;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.g */
/* JADX INFO: loaded from: classes7.dex */
class C23282g implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72698a;

    /* JADX INFO: renamed from: b */
    private final Handler f72699b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.g$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC23271c f72700a;

        public a(InterfaceC23271c interfaceC23271c) {
            this.f72700a = interfaceC23271c;
        }

        @Override // java.lang.Runnable
        public void run() {
            C23282g.this.m79875b(this.f72700a);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.g$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC23271c f72702a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f72703b;

        public b(InterfaceC23271c interfaceC23271c, String str) {
            this.f72702a = interfaceC23271c;
            this.f72703b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f72702a.mo79840a(this.f72703b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.g$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC23271c f72705a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23273e f72706b;

        public c(InterfaceC23271c interfaceC23271c, C23273e c23273e) {
            this.f72705a = interfaceC23271c;
            this.f72706b = c23273e;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f72705a.mo79839a(this.f72706b);
        }
    }

    public C23282g(Context context) {
        this.f72698a = context;
    }

    /* JADX INFO: renamed from: a */
    private void m79872a(InterfaceC23271c interfaceC23271c, C23273e c23273e) {
        this.f72699b.post(new c(interfaceC23271c, c23273e));
    }

    /* JADX INFO: renamed from: a */
    private void m79873a(InterfaceC23271c interfaceC23271c, String str) {
        this.f72699b.post(new b(interfaceC23271c, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m79875b(InterfaceC23271c interfaceC23271c) {
        try {
            Class.forName("com.hihonor.ads.identifier.AdvertisingIdClient");
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f72698a);
                if (advertisingIdInfo == null) {
                    m79872a(interfaceC23271c, new C23273e("Advertising identifier info is null"));
                } else if (advertisingIdInfo.isLimit) {
                    m79872a(interfaceC23271c, new C23273e("User has disabled advertising identifier"));
                } else {
                    m79873a(interfaceC23271c, advertisingIdInfo.id);
                }
            } catch (Throwable th) {
                C23274f.m79850a(th);
                try {
                    C23294a.a aVarM79886a = C23294a.m79886a(this.f72698a);
                    if (aVarM79886a == null) {
                        m79872a(interfaceC23271c, new C23273e("Advertising identifier info is null"));
                    } else if (aVarM79886a.f72731b) {
                        m79872a(interfaceC23271c, new C23273e("User has disabled advertising identifier"));
                    } else {
                        m79873a(interfaceC23271c, aVarM79886a.f72730a);
                        m79872a(interfaceC23271c, new C23273e(th));
                    }
                } catch (Throwable th2) {
                    C23274f.m79850a(th2);
                    m79872a(interfaceC23271c, new C23273e(th2));
                }
            }
        } catch (Throwable th3) {
            C23274f.m79850a(th3);
            try {
                C23294a.a aVarM79886a2 = C23294a.m79886a(this.f72698a);
                if (aVarM79886a2 == null) {
                    m79872a(interfaceC23271c, new C23273e("Advertising identifier info is null"));
                } else if (aVarM79886a2.f72731b) {
                    m79872a(interfaceC23271c, new C23273e("User has disabled advertising identifier"));
                } else {
                    m79873a(interfaceC23271c, aVarM79886a2.f72730a);
                }
            } catch (Throwable th4) {
                C23274f.m79850a(th4);
                m79872a(interfaceC23271c, new C23273e(th4));
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72698a == null || interfaceC23271c == null) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new a(interfaceC23271c));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        if (this.f72698a == null) {
            return false;
        }
        try {
            C23329t.m80223e("AdvertisingIdPlatform", "supported in");
            Class.forName("com.hihonor.ads.identifier.AdvertisingIdClient");
            C23329t.m80223e("AdvertisingIdPlatform", "supported in system");
            return AdvertisingIdClient.isAdvertisingIdAvailable(this.f72698a);
        } catch (Throwable th) {
            try {
                C23329t.m80223e("AdvertisingIdPlatform", "supported in custom");
                return C23294a.m79888b(this.f72698a);
            } catch (Throwable th2) {
                C23329t.m80223e("AdvertisingIdPlatform", "supported " + th2.getMessage());
                th.printStackTrace();
                return false;
            }
        }
    }
}
