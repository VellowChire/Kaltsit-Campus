package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24199bi;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.n */
/* JADX INFO: loaded from: classes8.dex */
public class C24150n {

    /* JADX INFO: renamed from: a */
    public static int f76019a = -1;

    /* JADX INFO: renamed from: a */
    public static EnumC24122af m83981a(Context context) {
        try {
            return (context.getPackageManager().getServiceInfo(new ComponentName("com.huawei.hwid", "com.huawei.hms.core.service.HMSCoreService"), 128) == null || !m83982a()) ? EnumC24122af.OTHER : EnumC24122af.HUAWEI;
        } catch (Exception unused) {
            return EnumC24122af.OTHER;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83982a() {
        try {
            String str = (String) C24199bi.m84167a("android.os.SystemProperties", "get", "ro.build.hw_emui_api_level", "");
            if (!TextUtils.isEmpty(str)) {
                if (Integer.parseInt(str) >= 9) {
                    return true;
                }
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83983a(Context context) {
        Object objM84165a = C24199bi.m84165a(C24199bi.m84167a("com.google.android.gms.common.GoogleApiAvailability", "getInstance", new Object[0]), "isGooglePlayServicesAvailable", context);
        Object objM84166a = C24199bi.m84166a("com.google.android.gms.common.ConnectionResult", "SUCCESS");
        if (objM84166a == null || !(objM84166a instanceof Integer)) {
            AbstractC24090b.m83717c("google service is not avaliable");
            f76019a = 0;
            return false;
        }
        int iIntValue = ((Integer) Integer.class.cast(objM84166a)).intValue();
        if (objM84165a != null) {
            if (objM84165a instanceof Integer) {
                f76019a = ((Integer) Integer.class.cast(objM84165a)).intValue() == iIntValue ? 1 : 0;
            } else {
                f76019a = 0;
                AbstractC24090b.m83717c("google service is not avaliable");
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("is google service can be used");
        sb.append(f76019a > 0);
        AbstractC24090b.m83717c(sb.toString());
        return f76019a > 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m83984b(Context context) {
        Object objM84167a = C24199bi.m84167a("com.xiaomi.assemble.control.COSPushManager", "isSupportPush", context);
        boolean zBooleanValue = (objM84167a == null || !(objM84167a instanceof Boolean)) ? false : ((Boolean) Boolean.class.cast(objM84167a)).booleanValue();
        AbstractC24090b.m83717c("color os push  is avaliable ? :" + zBooleanValue);
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m83985c(Context context) {
        Object objM84167a = C24199bi.m84167a("com.xiaomi.assemble.control.FTOSPushManager", "isSupportPush", context);
        boolean zBooleanValue = (objM84167a == null || !(objM84167a instanceof Boolean)) ? false : ((Boolean) Boolean.class.cast(objM84167a)).booleanValue();
        AbstractC24090b.m83717c("fun touch os push  is avaliable ? :" + zBooleanValue);
        return zBooleanValue;
    }
}
