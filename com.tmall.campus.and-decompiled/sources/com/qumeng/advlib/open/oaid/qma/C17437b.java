package com.qumeng.advlib.open.oaid.qma;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;
import com.qumeng.advlib.open.oaid.OAIDException;
import com.qumeng.advlib.open.oaid.p1277qm.qmc.p1283qm.p1284qm.InterfaceC17435a;
import com.qumeng.advlib.open.oaid.qma.ServiceConnectionC17441f;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.b */
/* JADX INFO: loaded from: classes6.dex */
class C17437b implements InterfaceC17430b {

    /* JADX INFO: renamed from: a */
    private final Context f64955a;

    /* JADX INFO: renamed from: b */
    private String f64956b;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.b$a */
    public class a implements ServiceConnectionC17441f.a {
        public a() {
        }

        @Override // com.qumeng.advlib.open.oaid.qma.ServiceConnectionC17441f.a
        /* JADX INFO: renamed from: a */
        public String mo76451a(IBinder iBinder) throws RemoteException, OAIDException {
            InterfaceC17435a interfaceC17435aM76447a = InterfaceC17435a.b.m76447a(iBinder);
            if (interfaceC17435aM76447a.mo76446b()) {
                throw new OAIDException("User has disabled advertising identifier");
            }
            return interfaceC17435aM76447a.getOaid();
        }
    }

    public C17437b(Context context) {
        this.f64955a = context;
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public boolean mo76412a() {
        Context context = this.f64955a;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.f64956b = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.f64956b = "com.huawei.hwid.tv";
            } else {
                this.f64956b = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public void mo76411a(InterfaceC17429a interfaceC17429a) {
        Context context = this.f64955a;
        if (context == null || interfaceC17429a == null) {
            return;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
            if (!TextUtils.isEmpty(string)) {
                interfaceC17429a.mo76408a(string);
                return;
            }
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(this.f64956b) && !mo76412a()) {
            interfaceC17429a.mo76407a(new OAIDException("Huawei Advertising ID not available"));
            return;
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage(this.f64956b);
        ServiceConnectionC17441f.m76456a(this.f64955a, intent, interfaceC17429a, new a());
    }
}
