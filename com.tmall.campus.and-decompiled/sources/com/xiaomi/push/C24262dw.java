package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.push.dw */
/* JADX INFO: loaded from: classes8.dex */
public class C24262dw {
    /* JADX INFO: renamed from: a */
    public static void m84651a(Context context, String str, int i, String str2) {
        C24173aj.m84029a(context).m84034a(new RunnableC24263dx(context, str, i, str2));
    }

    /* JADX INFO: renamed from: a */
    public static void m84652a(Context context, HashMap<String, String> map) {
        InterfaceC24271ee interfaceC24271eeM84680a = C24267ea.m84676a(context).m84680a();
        if (interfaceC24271eeM84680a != null) {
            interfaceC24271eeM84680a.mo83952a(context, map);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m84654b(Context context, HashMap<String, String> map) {
        InterfaceC24271ee interfaceC24271eeM84680a = C24267ea.m84676a(context).m84680a();
        if (interfaceC24271eeM84680a != null) {
            interfaceC24271eeM84680a.mo83954c(context, map);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m84655c(Context context, String str, int i, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("awake_info", str);
            map.put(C4576a.a.f11990b, String.valueOf(i));
            map.put("description", str2);
            int iM84679a = C24267ea.m84676a(context).m84679a();
            if (iM84679a == 1) {
                m84652a(context, map);
            } else if (iM84679a == 2) {
                m84656c(context, map);
            } else if (iM84679a == 3) {
                m84652a(context, map);
                m84656c(context, map);
            }
            m84654b(context, map);
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m84656c(Context context, HashMap<String, String> map) {
        InterfaceC24271ee interfaceC24271eeM84680a = C24267ea.m84676a(context).m84680a();
        if (interfaceC24271eeM84680a != null) {
            interfaceC24271eeM84680a.mo83953b(context, map);
        }
    }
}
