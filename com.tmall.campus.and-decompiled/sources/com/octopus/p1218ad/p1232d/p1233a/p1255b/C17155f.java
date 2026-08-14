package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1250g.p1251a.p1252a.InterfaceC17147a;
import com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.f */
/* JADX INFO: compiled from: HuaweiImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17155f implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63041a;

    /* JADX INFO: renamed from: b */
    private String f63042b;

    public C17155f(Context context) {
        this.f63041a = context;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        Context context = this.f63041a;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.f63042b = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.f63042b = "com.huawei.hwid.tv";
            } else {
                this.f63042b = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        Context context = this.f63041a;
        if (context == null || interfaceC17166c == null) {
            return;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
            if (!TextUtils.isEmpty(string)) {
                C17169f.m74406a("Get oaid from global settings: " + string);
                interfaceC17166c.mo74332a(string);
                return;
            }
        } catch (Exception e) {
            C17169f.m74406a(e);
        }
        if (TextUtils.isEmpty(this.f63042b) && !mo74393a()) {
            interfaceC17166c.mo74331a(new C17168e("Huawei Advertising ID not available"));
            return;
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage(this.f63042b);
        ServiceConnectionC17161l.m74400a(this.f63041a, intent, interfaceC17166c, new ServiceConnectionC17161l.a() { // from class: com.octopus.ad.d.a.b.f.1
            @Override // com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l.a
            /* JADX INFO: renamed from: a */
            public String mo74394a(IBinder iBinder) throws RemoteException, C17168e {
                InterfaceC17147a interfaceC17147aM74374a = InterfaceC17147a.a.m74374a(iBinder);
                if (interfaceC17147aM74374a.mo74373b()) {
                    throw new C17168e("User has disabled advertising identifier");
                }
                return interfaceC17147aM74374a.mo74372a();
            }
        });
    }
}
