package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1535a.p1536a;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.a.a.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23294a {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.a.a.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f72730a;

        /* JADX INFO: renamed from: b */
        public boolean f72731b;
    }

    private C23294a() {
    }

    /* JADX INFO: renamed from: a */
    public static a m79886a(Context context) {
        ServiceConnectionC23295b serviceConnectionC23295b = new ServiceConnectionC23295b();
        serviceConnectionC23295b.f72733b = context;
        if (!serviceConnectionC23295b.m79890a(context)) {
            return null;
        }
        a aVar = serviceConnectionC23295b.f72732a;
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "oaid");
            if (TextUtils.isEmpty(string)) {
                String strM80234d = C23330u.m80234d(context, "ubix_sp_special_seed", "seed");
                string = TextUtils.isEmpty(strM80234d) ? C23330u.m80234d(context, "ubix_sp_special_seed", "oaid") : Base64.encodeToString(strM80234d.getBytes(), 10);
                long jM80233c = C23330u.m80233c(context, "ubix_sp_special_seed", "seed_time");
                if (!TextUtils.isEmpty(string) && (jM80233c <= 0 || System.currentTimeMillis() - jM80233c > 86400000)) {
                    m79887a(context, serviceConnectionC23295b);
                }
            }
            if (TextUtils.isEmpty(string)) {
                m79887a(context, serviceConnectionC23295b);
                return aVar;
            }
            aVar.f72731b = false;
            aVar.f72730a = string;
            C23329t.m80223e("AdvertisingIdPlatform", "use global oaid");
            return aVar;
        } catch (Exception unused) {
            m79887a(context, serviceConnectionC23295b);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m79887a(Context context, ServiceConnectionC23295b serviceConnectionC23295b) {
        try {
            C23329t.m80223e("AdvertisingIdPlatform", "bindService start");
            Intent intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            context.bindService(intent, serviceConnectionC23295b, 1);
            serviceConnectionC23295b.f72736e.await(2000L, TimeUnit.MILLISECONDS);
            serviceConnectionC23295b.m79889a();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("AdvertisingIdPlatform", "getAdvertisingIdInfo error=" + e.getMessage());
            serviceConnectionC23295b.m79889a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79888b(Context context) {
        return new ServiceConnectionC23295b().m79890a(context);
    }
}
