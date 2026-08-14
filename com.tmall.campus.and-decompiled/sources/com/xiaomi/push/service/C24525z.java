package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24303fl;
import com.xiaomi.push.AbstractC24321gc;
import com.xiaomi.push.C24240cz;
import com.xiaomi.push.C24292fa;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24366hu;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24394iv;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.InterfaceC24389iq;
import com.xiaomi.push.service.C24462aw;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.service.z */
/* JADX INFO: loaded from: classes8.dex */
public final class C24525z {
    /* JADX INFO: renamed from: a */
    public static C24292fa m86336a(XMPushService xMPushService, byte[] bArr) {
        C24374ib c24374ib = new C24374ib();
        try {
            C24388ip.m85765a(c24374ib, bArr);
            return m86337a(C24511m.m86283a((Context) xMPushService), xMPushService, c24374ib);
        } catch (C24394iv e) {
            AbstractC24090b.m83713a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24292fa m86337a(C24510l c24510l, Context context, C24374ib c24374ib) {
        try {
            C24292fa c24292fa = new C24292fa();
            c24292fa.m84824a(5);
            c24292fa.m84838c(c24510l.f78119a);
            c24292fa.m84835b(m86341a(c24374ib));
            c24292fa.m84827a("SECMSG", "message");
            String str = c24510l.f78119a;
            c24374ib.f77426a.f77283a = str.substring(0, str.indexOf(DinamicConstant.DINAMIC_PREFIX_AT));
            c24374ib.f77426a.f77287c = str.substring(str.indexOf("/") + 1);
            c24292fa.m84829a(C24388ip.m85766a(c24374ib), c24510l.f78121c);
            c24292fa.m84828a((short) 1);
            AbstractC24090b.m83710a("try send mi push message. packagename:" + c24374ib.f77431b + " action:" + c24374ib.f77424a);
            return c24292fa;
        } catch (NullPointerException e) {
            AbstractC24090b.m83713a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24374ib m86338a(String str, String str2) {
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85522b(str2);
        c24377ie.m85526c("package uninstalled");
        c24377ie.m85509a(AbstractC24321gc.m85003i());
        c24377ie.m85512a(false);
        return m86339a(str, str2, c24377ie, EnumC24351hf.Notification);
    }

    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC24389iq<T, ?>> C24374ib m86339a(String str, String str2, T t, EnumC24351hf enumC24351hf) {
        return m86340a(str, str2, t, enumC24351hf, true);
    }

    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC24389iq<T, ?>> C24374ib m86340a(String str, String str2, T t, EnumC24351hf enumC24351hf, boolean z) {
        byte[] bArrM85766a = C24388ip.m85766a(t);
        C24374ib c24374ib = new C24374ib();
        C24366hu c24366hu = new C24366hu();
        c24366hu.f77282a = 5L;
        c24366hu.f77283a = "fakeid";
        c24374ib.m85475a(c24366hu);
        c24374ib.m85477a(ByteBuffer.wrap(bArrM85766a));
        c24374ib.m85473a(enumC24351hf);
        c24374ib.m85486b(z);
        c24374ib.m85485b(str);
        c24374ib.m85478a(false);
        c24374ib.m85476a(str2);
        return c24374ib;
    }

    /* JADX INFO: renamed from: a */
    public static String m86341a(C24374ib c24374ib) {
        Map<String, String> map;
        C24364hs c24364hs = c24374ib.f77425a;
        if (c24364hs != null && (map = c24364hs.f77264b) != null) {
            String str = map.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return c24374ib.f77431b;
    }

    /* JADX INFO: renamed from: a */
    public static String m86342a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }

    /* JADX INFO: renamed from: a */
    public static void m86343a(XMPushService xMPushService) {
        C24510l c24510lM86283a = C24511m.m86283a(xMPushService.getApplicationContext());
        if (c24510lM86283a != null) {
            C24462aw.b bVarM86280a = C24511m.m86283a(xMPushService.getApplicationContext()).m86280a(xMPushService);
            m86345a(xMPushService, bVarM86280a);
            C24462aw.m86124a().m86135a(bVarM86280a);
            C24480bn.m86197a(xMPushService).m86201a(new C24442aa("GAID", 172800L, xMPushService, c24510lM86283a));
            m86346a(xMPushService, c24510lM86283a, 172800);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86344a(XMPushService xMPushService, C24374ib c24374ib) {
        C24240cz.m84393a(c24374ib.m85487b(), xMPushService.getApplicationContext(), c24374ib, -1);
        AbstractC24303fl abstractC24303flM85897a = xMPushService.m85897a();
        if (abstractC24303flM85897a == null) {
            throw new C24314fw("try send msg while connection is null.");
        }
        if (!abstractC24303flM85897a.mo84875a()) {
            throw new C24314fw("Don't support XMPP connection.");
        }
        C24292fa c24292faM86337a = m86337a(C24511m.m86283a((Context) xMPushService), xMPushService, c24374ib);
        if (c24292faM86337a != null) {
            abstractC24303flM85897a.mo84877b(c24292faM86337a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86345a(XMPushService xMPushService, C24462aw.b bVar) {
        bVar.m86149a((Messenger) null);
        bVar.m86150a(new C24444ac(xMPushService));
    }

    /* JADX INFO: renamed from: a */
    public static void m86346a(XMPushService xMPushService, C24510l c24510l, int i) {
        C24480bn.m86197a(xMPushService).m86201a(new C24443ab("MSAID", i, xMPushService, c24510l));
    }

    /* JADX INFO: renamed from: a */
    public static void m86347a(XMPushService xMPushService, String str, byte[] bArr) throws C24314fw {
        C24240cz.m84395a(str, xMPushService.getApplicationContext(), bArr);
        AbstractC24303fl abstractC24303flM85897a = xMPushService.m85897a();
        if (abstractC24303flM85897a == null) {
            throw new C24314fw("try send msg while connection is null.");
        }
        if (!abstractC24303flM85897a.mo84875a()) {
            throw new C24314fw("Don't support XMPP connection.");
        }
        C24292fa c24292faM86336a = m86336a(xMPushService, bArr);
        if (c24292faM86336a != null) {
            abstractC24303flM85897a.mo84877b(c24292faM86336a);
        } else {
            C24514p.m86303a(xMPushService, str, bArr, 70000003, "not a valid message");
        }
    }

    /* JADX INFO: renamed from: b */
    public static C24374ib m86348b(String str, String str2) {
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85522b(str2);
        c24377ie.m85526c(EnumC24361hp.AppDataCleared.f77187a);
        c24377ie.m85509a(C24460au.m86117a());
        c24377ie.m85512a(false);
        return m86339a(str, str2, c24377ie, EnumC24351hf.Notification);
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC24389iq<T, ?>> C24374ib m86349b(String str, String str2, T t, EnumC24351hf enumC24351hf) {
        return m86340a(str, str2, t, enumC24351hf, false);
    }
}
