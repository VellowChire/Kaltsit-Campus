package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6527qk;
import com.beizi.fusion.ServiceConnectionC6175ek;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: renamed from: com.beizi.fusion.q9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6516q9 implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f25930a;

    /* JADX INFO: renamed from: b */
    private String f25931b;

    /* JADX INFO: renamed from: com.beizi.fusion.q9$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6175ek.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6175ek.a
        /* JADX INFO: renamed from: a */
        public String mo20068a(IBinder iBinder) {
            InterfaceC6527qk interfaceC6527qkM24016a = InterfaceC6527qk.a.m24016a(iBinder);
            if (interfaceC6527qkM24016a.isOaidTrackLimited()) {
                throw new C6738wj("User has disabled advertising identifier");
            }
            return interfaceC6527qkM24016a.getOaid();
        }
    }

    public C6516q9(Context context) {
        this.f25930a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f25930a;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.f25931b = "com.huawei.hwid";
                return true;
            }
            if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.f25931b = "com.huawei.hwid.tv";
                return true;
            }
            this.f25931b = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
            return packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        Context context = this.f25930a;
        if (context == null || interfaceC6391mc == null) {
            return;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
            if (!TextUtils.isEmpty(string)) {
                AbstractC6092bk.m20226a("Get oaid from global settings: " + string);
                interfaceC6391mc.mo23005a(string);
                return;
            }
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
        }
        if (TextUtils.isEmpty(this.f25931b) && !mo19516a()) {
            interfaceC6391mc.mo23004a(new C6738wj("Huawei Advertising ID not available"));
            return;
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage(this.f25931b);
        ServiceConnectionC6175ek.m21082a(this.f25930a, intent, interfaceC6391mc, new a());
    }
}
