package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;
import com.ubix.ssp.p1504ad.core.util.myoaid.impl.huawei.AdvertisingIdClient;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1541b.InterfaceC23300a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.h */
/* JADX INFO: loaded from: classes7.dex */
class C23283h implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72708a;

    /* JADX INFO: renamed from: b */
    private String f72709b;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.h$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) {
            InterfaceC23300a interfaceC23300aM79904a = InterfaceC23300a.a.m79904a(iBinder);
            if (interfaceC23300aM79904a.mo79902g()) {
                throw new C23273e("User has disabled advertising identifier");
            }
            return interfaceC23300aM79904a.mo79903j();
        }
    }

    public C23283h(Context context) {
        this.f72708a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        Context context = this.f72708a;
        if (context == null || interfaceC23271c == null) {
            return;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "pps_track_limit");
            C23329t.m80222e("trackLimit=" + string + "; and derestrict=" + interfaceC23271c.mo79841a());
            if (!Boolean.parseBoolean(string) || interfaceC23271c.mo79841a()) {
                String string2 = Settings.Global.getString(this.f72708a.getContentResolver(), "pps_oaid");
                if (TextUtils.isEmpty(string2) || string2.equals("00000000-0000-0000-0000-000000000000")) {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f72708a);
                    if (advertisingIdInfo != null && (interfaceC23271c.mo79841a() || !advertisingIdInfo.isLimitAdTrackingEnabled())) {
                        C23329t.m80223e("HW_OAID", "get huawei oaid1");
                        string2 = advertisingIdInfo.getId();
                    }
                } else {
                    C23329t.m80223e("HW_OAID", "get huawei oaid2");
                }
                interfaceC23271c.mo79840a(string2);
                return;
            }
            C23329t.m80223e("HW_OAID", "use default oaid");
            interfaceC23271c.mo79840a("00000000-0000-0000-0000-000000000000");
        } catch (Exception e) {
            C23274f.m79850a(e);
            if (TextUtils.isEmpty(this.f72709b) && !mo79849a()) {
                interfaceC23271c.mo79839a(new C23273e("Huawei Advertising ID not available"));
                return;
            }
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(this.f72709b);
            ServiceConnectionC23289n.m79880a(this.f72708a, intent, interfaceC23271c, new a());
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72708a;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.f72709b = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.f72709b = "com.huawei.hwid.tv";
            } else {
                this.f72709b = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
