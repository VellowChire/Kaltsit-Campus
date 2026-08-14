package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import com.beizi.fusion.ServiceConnectionC6204fk;
import com.beizi.fusion.p247sm.repeackage.com.uodis.opendevice.aidl.OpenDeviceIdentifierService;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: renamed from: com.beizi.fusion.p9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6488p9 implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f25775a;

    /* JADX INFO: renamed from: b */
    private String f25776b;

    /* JADX INFO: renamed from: com.beizi.fusion.p9$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6204fk.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6204fk.a
        /* JADX INFO: renamed from: a */
        public String mo19444a(IBinder iBinder) {
            OpenDeviceIdentifierService openDeviceIdentifierServiceAsInterface = OpenDeviceIdentifierService.Stub.asInterface(iBinder);
            if (openDeviceIdentifierServiceAsInterface.isOaidTrackLimited()) {
                throw new C6665vj("User has disabled advertising identifier");
            }
            return openDeviceIdentifierServiceAsInterface.getOaid();
        }
    }

    public C6488p9(Context context) {
        this.f25775a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        Context context = this.f25775a;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.f25776b = "com.huawei.hwid";
                return true;
            }
            if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.f25776b = "com.huawei.hwid.tv";
                return true;
            }
            this.f25776b = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
            return packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) != null;
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        Context context = this.f25775a;
        if (context == null || interfaceC6363lc == null) {
            return;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
            if (!TextUtils.isEmpty(string)) {
                AbstractC6007ak.m19535a("Get oaid from global settings: " + string);
                interfaceC6363lc.mo22726a(string);
                return;
            }
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
        }
        if (TextUtils.isEmpty(this.f25776b) && !mo19443a()) {
            interfaceC6363lc.mo22725a(new C6665vj("Huawei Advertising ID not available"));
            return;
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage(this.f25776b);
        ServiceConnectionC6204fk.m21218a(this.f25775a, intent, interfaceC6363lc, new a());
    }
}
