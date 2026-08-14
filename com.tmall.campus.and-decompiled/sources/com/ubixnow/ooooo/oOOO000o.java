package com.ubixnow.ooooo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;
import com.ubixnow.ooooo.InterfaceC23642e;
import com.ubixnow.ooooo.oOOO0OOO;
import com.ubixnow.utils.myoaid.impl.huawei.AdvertisingIdClient;

/* JADX INFO: compiled from: HuaweiImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOO000o implements oOO0O00O {
    private final Context OooO00o;
    private String OooO0O0;

    /* JADX INFO: compiled from: HuaweiImpl.java */
    public class OooO00o implements oOOO0OOO.OooO00o {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.oOOO0OOO.OooO00o
        public String OooO00o(IBinder iBinder) throws oOO0O0, RemoteException {
            InterfaceC23642e interfaceC23642eOooO00o = InterfaceC23642e.OooO0O0.OooO00o(iBinder);
            if (interfaceC23642eOooO00o.OooO0oO()) {
                throw new oOO0O0("User has disabled advertising identifier");
            }
            return interfaceC23642eOooO00o.OooOO0O();
        }
    }

    public oOOO000o(Context context) {
        this.OooO00o = context;
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        Context context = this.OooO00o;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.OooO0O0 = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.OooO0O0 = "com.huawei.hwid.tv";
            } else {
                this.OooO0O0 = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
            return false;
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        Context context = this.OooO00o;
        if (context == null || ooo0o000 == null) {
            return;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
            if (!Boolean.parseBoolean(Settings.Global.getString(this.OooO00o.getContentResolver(), "pps_track_limit"))) {
                if (!TextUtils.isEmpty(string) && !string.equals("00000000-0000-0000-0000-000000000000")) {
                    ooo0o000.OooO00o(string);
                    return;
                }
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.OooO00o);
                if (advertisingIdInfo != null) {
                    ooo0o000.OooO00o(advertisingIdInfo.getId());
                    return;
                } else {
                    ooo0o000.OooO00o("00000000-0000-0000-0000-000000000000");
                    return;
                }
            }
            ooo0o000.OooO00o("00000000-0000-0000-0000-000000000000");
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
            if (TextUtils.isEmpty(this.OooO0O0) && !OooO00o()) {
                ooo0o000.OooO00o(new oOO0O0("Huawei Advertising ID not available"));
                return;
            }
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(this.OooO0O0);
            oOOO0OOO.OooO00o(this.OooO00o, intent, ooo0o000, new OooO00o());
        }
    }
}
