package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24267ea;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.EnumC24269ec;
import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.InterfaceC24389iq;
import com.xiaomi.push.service.C24457ar;
import com.xiaomi.push.service.C24460au;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.o */
/* JADX INFO: loaded from: classes8.dex */
public class C24151o {
    /* JADX INFO: renamed from: a */
    public static void m83986a(Context context, Intent intent, Uri uri) {
        C24267ea c24267eaM84676a;
        EnumC24269ec enumC24269ec;
        if (context == null) {
            return;
        }
        C24129an.m83860a(context).m83870a();
        if (C24267ea.m84676a(context.getApplicationContext()).m84680a() == null) {
            C24267ea.m84676a(context.getApplicationContext()).m84688a(C24138b.m83918a(context.getApplicationContext()).m83920a(), context.getPackageName(), C24457ar.m86099a(context.getApplicationContext()).m86100a(EnumC24356hk.AwakeInfoUploadWaySwitch.m85185a(), 0), new C24139c());
            C24457ar.m86099a(context).m86105a(new C24153q(102, "awake online config", context));
        }
        if ((context instanceof Activity) && intent != null) {
            c24267eaM84676a = C24267ea.m84676a(context.getApplicationContext());
            enumC24269ec = EnumC24269ec.ACTIVITY;
        } else {
            if (!(context instanceof Service) || intent == null) {
                if (uri == null || TextUtils.isEmpty(uri.toString())) {
                    return;
                }
                C24267ea.m84676a(context.getApplicationContext()).m84684a(EnumC24269ec.PROVIDER, context, (Intent) null, uri.toString());
                return;
            }
            if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                c24267eaM84676a = C24267ea.m84676a(context.getApplicationContext());
                enumC24269ec = EnumC24269ec.SERVICE_COMPONENT;
            } else {
                c24267eaM84676a = C24267ea.m84676a(context.getApplicationContext());
                enumC24269ec = EnumC24269ec.SERVICE_ACTION;
            }
        }
        c24267eaM84676a.m84684a(enumC24269ec, context, intent, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m83987a(Context context, C24377ie c24377ie) {
        boolean zM86107a = C24457ar.m86099a(context).m86107a(EnumC24356hk.AwakeAppPingSwitch.m85185a(), false);
        int iM86100a = C24457ar.m86099a(context).m86100a(EnumC24356hk.AwakeAppPingFrequency.m85185a(), 0);
        if (iM86100a >= 0 && iM86100a < 30) {
            AbstractC24090b.m83717c("aw_ping: frquency need > 30s.");
            iM86100a = 30;
        }
        boolean z = iM86100a >= 0 ? zM86107a : false;
        if (!C24414l.m85850a()) {
            m83988a(context, c24377ie, z, iM86100a);
        } else if (z) {
            C24173aj.m84029a(context.getApplicationContext()).m84037a((C24173aj.a) new C24152p(c24377ie, context), iM86100a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T extends InterfaceC24389iq<T, ?>> void m83988a(Context context, T t, boolean z, int i) {
        byte[] bArrM85766a = C24388ip.m85766a(t);
        if (bArrM85766a == null) {
            AbstractC24090b.m83710a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_help_ping");
        intent.putExtra("extra_help_ping_switch", z);
        intent.putExtra("extra_help_ping_frequency", i);
        intent.putExtra("mipush_payload", bArrM85766a);
        intent.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        C24129an.m83860a(context).m83874a(intent);
    }

    /* JADX INFO: renamed from: a */
    public static void m83989a(Context context, String str) {
        AbstractC24090b.m83710a("aw_ping : send aw_ping cmd and content to push service from 3rd app");
        HashMap map = new HashMap();
        map.put("awake_info", str);
        map.put(C4576a.a.f11990b, String.valueOf(AVMDLDataLoader.KeyIsEnableEventInfo));
        map.put("description", "ping message");
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85522b(C24138b.m83918a(context).m83920a());
        c24377ie.m85530d(context.getPackageName());
        c24377ie.m85526c(EnumC24361hp.AwakeAppResponse.f77187a);
        c24377ie.m85509a(C24460au.m86117a());
        c24377ie.f77460a = map;
        m83987a(context, c24377ie);
    }

    /* JADX INFO: renamed from: a */
    public static void m83990a(Context context, String str, int i, String str2) {
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85522b(str);
        c24377ie.m85511a(new HashMap());
        c24377ie.m85515a().put("extra_aw_app_online_cmd", String.valueOf(i));
        c24377ie.m85515a().put("extra_help_aw_info", str2);
        c24377ie.m85509a(C24460au.m86117a());
        byte[] bArrM85766a = C24388ip.m85766a(c24377ie);
        if (bArrM85766a == null) {
            AbstractC24090b.m83710a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_aw_app_logic");
        intent.putExtra("mipush_payload", bArrM85766a);
        C24129an.m83860a(context).m83874a(intent);
    }
}
