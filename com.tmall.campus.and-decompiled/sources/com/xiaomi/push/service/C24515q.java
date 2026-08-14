package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.taobao.android.abilitykit.utils.AKConst;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24321gc;
import com.xiaomi.push.C24240cz;
import com.xiaomi.push.C24278el;
import com.xiaomi.push.C24292fa;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.C24317fz;
import com.xiaomi.push.C24318g;
import com.xiaomi.push.C24320gb;
import com.xiaomi.push.C24335gq;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24367hv;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24394iv;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.InterfaceC24389iq;
import com.xiaomi.push.service.C24445ad;
import com.xiaomi.push.service.C24462aw;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.service.q */
/* JADX INFO: loaded from: classes8.dex */
public class C24515q {
    /* JADX INFO: renamed from: a */
    public static Intent m86308a(byte[] bArr, long j) {
        C24374ib c24374ibM86310a = m86310a(bArr);
        if (c24374ibM86310a == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(c24374ibM86310a.f77431b);
        return intent;
    }

    /* JADX INFO: renamed from: a */
    public static C24374ib m86309a(Context context, C24374ib c24374ib) {
        C24367hv c24367hv = new C24367hv();
        c24367hv.m85324b(c24374ib.m85479a());
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        if (c24364hsM85472a != null) {
            c24367hv.m85318a(c24364hsM85472a.m85267a());
            c24367hv.m85317a(c24364hsM85472a.m85262a());
            if (!TextUtils.isEmpty(c24364hsM85472a.m85277b())) {
                c24367hv.m85327c(c24364hsM85472a.m85277b());
            }
        }
        c24367hv.m85319a(C24388ip.m85764a(context, c24374ib));
        C24374ib c24374ibM86339a = C24525z.m86339a(c24374ib.m85487b(), c24374ib.m85479a(), c24367hv, EnumC24351hf.AckMessage);
        C24364hs c24364hsM85472a2 = c24374ib.m85472a();
        if (c24364hsM85472a2 != null) {
            c24364hsM85472a2 = C24474bh.m86176a(c24364hsM85472a2.m85263a());
        }
        c24364hsM85472a2.m85270a("mat", Long.toString(System.currentTimeMillis()));
        c24374ibM86339a.m85474a(c24364hsM85472a2);
        return c24374ibM86339a;
    }

    /* JADX INFO: renamed from: a */
    public static C24374ib m86310a(byte[] bArr) {
        C24374ib c24374ib = new C24374ib();
        try {
            C24388ip.m85765a(c24374ib, bArr);
            return c24374ib;
        } catch (Throwable th) {
            AbstractC24090b.m83713a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86311a(Context context, C24374ib c24374ib, byte[] bArr) {
        String strM85981a;
        C24364hs c24364hsM85472a;
        try {
            strM85981a = C24445ad.m85981a(c24374ib);
            c24364hsM85472a = c24374ib.m85472a();
            C24445ad.c cVarM85978a = C24445ad.m85978a(context, c24374ib, bArr);
            if (cVarM85978a.f77892a > 0 && !TextUtils.isEmpty(cVarM85978a.f77893a)) {
                C24335gq.m85066a(context, cVarM85978a.f77893a, cVarM85978a.f77892a, true, false, System.currentTimeMillis());
            }
        } catch (Exception e) {
            AbstractC24090b.m83710a("notify push msg error " + e);
        }
        if (C24445ad.m85996a(c24374ib) || !C24318g.m84968a(context.getApplicationContext(), strM85981a)) {
            return;
        }
        Intent intent = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
        intent.putExtra("mipush_payload", bArr);
        intent.setPackage(c24374ib.f77431b);
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) {
                return;
            }
            AbstractC24090b.m83710a("broadcast message arrived.");
            context.sendBroadcast(intent, C24525z.m86342a(c24374ib.f77431b));
            return;
        } catch (Exception unused) {
            C24278el.m84713a(context.getApplicationContext()).m84721b(c24374ib.m85487b(), C24445ad.m86002b(c24374ib), c24364hsM85472a.m85267a(), "1");
            return;
        }
        AbstractC24090b.m83710a("notify push msg error " + e);
    }

    /* JADX INFO: renamed from: a */
    public static void m86312a(XMPushService xMPushService, C24374ib c24374ib) {
        xMPushService.m85909a(new C24516r(4, xMPushService, c24374ib));
    }

    /* JADX INFO: renamed from: a */
    public static void m86313a(XMPushService xMPushService, C24374ib c24374ib, C24377ie c24377ie) {
        xMPushService.m85909a(new C24523x(4, c24377ie, c24374ib, xMPushService));
    }

    /* JADX INFO: renamed from: a */
    public static void m86314a(XMPushService xMPushService, C24374ib c24374ib, String str) {
        xMPushService.m85909a(new C24521v(4, xMPushService, c24374ib, str));
    }

    /* JADX INFO: renamed from: a */
    public static void m86315a(XMPushService xMPushService, C24374ib c24374ib, String str, String str2) {
        xMPushService.m85909a(new C24522w(4, xMPushService, c24374ib, str, str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0402  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m86316a(XMPushService xMPushService, String str, byte[] bArr, Intent intent) {
        C24278el c24278elM84713a;
        String strM85487b;
        String strM85267a;
        int i;
        String str2;
        String strM86002b;
        C24278el c24278elM84713a2;
        String strM85487b2;
        String strM86002b2;
        String strM85267a2;
        String str3;
        String str4;
        C24374ib c24374ibM86310a = m86310a(bArr);
        C24364hs c24364hsM85472a = c24374ibM86310a.m85472a();
        InterfaceC24389iq interfaceC24389iqM86214a = null;
        if (bArr != null) {
            C24240cz.m84394a(c24374ibM86310a.m85487b(), xMPushService.getApplicationContext(), null, c24374ibM86310a.m85471a(), bArr.length);
        }
        if (m86325c(c24374ibM86310a) && m86319a(xMPushService, str)) {
            if (C24445ad.m86014e(c24374ibM86310a)) {
                C24278el.m84713a(xMPushService.getApplicationContext()).m84720a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), "5");
            }
            m86324c(xMPushService, c24374ibM86310a);
            return;
        }
        if (m86320a(c24374ibM86310a) && !m86319a(xMPushService, str) && !m86323b(c24374ibM86310a)) {
            if (C24445ad.m86014e(c24374ibM86310a)) {
                C24278el.m84713a(xMPushService.getApplicationContext()).m84720a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), "6");
            }
            m86326d(xMPushService, c24374ibM86310a);
            return;
        }
        if ((!C24445ad.m85996a(c24374ibM86310a) || !C24318g.m84972b((Context) xMPushService, c24374ibM86310a.f77431b)) && !m86318a(xMPushService, intent)) {
            if (!C24318g.m84972b((Context) xMPushService, c24374ibM86310a.f77431b)) {
                if (C24445ad.m86014e(c24374ibM86310a)) {
                    C24278el.m84713a(xMPushService.getApplicationContext()).m84721b(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), "2");
                }
                m86312a(xMPushService, c24374ibM86310a);
                return;
            } else {
                AbstractC24090b.m83710a("receive a mipush message, we can see the app, but we can't see the receiver.");
                if (C24445ad.m86014e(c24374ibM86310a)) {
                    C24278el.m84713a(xMPushService.getApplicationContext()).m84721b(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), "3");
                    return;
                }
                return;
            }
        }
        boolean z = false;
        if (EnumC24351hf.Registration == c24374ibM86310a.m85471a()) {
            String strM85487b3 = c24374ibM86310a.m85487b();
            SharedPreferences.Editor editorEdit = xMPushService.getSharedPreferences("pref_registered_pkg_names", 0).edit();
            editorEdit.putString(strM85487b3, c24374ibM86310a.f77427a);
            editorEdit.commit();
            C24512n.m86292a(xMPushService).m86300e(strM85487b3);
            C24512n.m86292a(xMPushService).m86301f(strM85487b3);
            C24278el.m84713a(xMPushService.getApplicationContext()).m84719a(strM85487b3, "E100003", c24364hsM85472a.m85267a(), 6003, null);
            if (!TextUtils.isEmpty(c24364hsM85472a.m85267a())) {
                intent.putExtra("messageId", c24364hsM85472a.m85267a());
                intent.putExtra("eventMessageType", 6000);
            }
        }
        if (C24445ad.m86009c(c24374ibM86310a)) {
            C24278el.m84713a(xMPushService.getApplicationContext()).m84718a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), 1001, System.currentTimeMillis(), null);
            if (!TextUtils.isEmpty(c24364hsM85472a.m85267a())) {
                intent.putExtra("messageId", c24364hsM85472a.m85267a());
                intent.putExtra("eventMessageType", 1000);
            }
        }
        if (C24445ad.m86007b(c24374ibM86310a)) {
            C24278el.m84713a(xMPushService.getApplicationContext()).m84718a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), 2001, System.currentTimeMillis(), null);
            if (!TextUtils.isEmpty(c24364hsM85472a.m85267a())) {
                intent.putExtra("messageId", c24364hsM85472a.m85267a());
                intent.putExtra("eventMessageType", 2000);
            }
        }
        if (C24445ad.m85996a(c24374ibM86310a)) {
            C24278el.m84713a(xMPushService.getApplicationContext()).m84718a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), 3001, System.currentTimeMillis(), null);
            if (!TextUtils.isEmpty(c24364hsM85472a.m85267a())) {
                intent.putExtra("messageId", c24364hsM85472a.m85267a());
                intent.putExtra("eventMessageType", 3000);
            }
        }
        if (c24364hsM85472a != null && !TextUtils.isEmpty(c24364hsM85472a.m85285c()) && !TextUtils.isEmpty(c24364hsM85472a.m85289d()) && c24364hsM85472a.f77262b != 1 && (C24445ad.m85998a(c24364hsM85472a.m85268a()) || !C24445ad.m85994a((Context) xMPushService, c24374ibM86310a.f77431b))) {
            Map<String, String> map = c24364hsM85472a.f77260a;
            String strM85267a3 = map != null ? map.get("jobkey") : null;
            if (TextUtils.isEmpty(strM85267a3)) {
                strM85267a3 = c24364hsM85472a.m85267a();
            }
            if (C24447ag.m86016a(xMPushService, c24374ibM86310a.f77431b, strM85267a3)) {
                C24278el.m84713a(xMPushService.getApplicationContext()).m84722c(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), "1:" + strM85267a3);
                str4 = "drop a duplicate message, key=" + strM85267a3;
            } else if (C24414l.m85851a((Context) xMPushService) && C24524y.m86335a(c24374ibM86310a)) {
                str4 = "receive pull down message";
            } else {
                m86311a(xMPushService, c24374ibM86310a, bArr);
                m86322b(xMPushService, c24374ibM86310a);
            }
            AbstractC24090b.m83710a(str4);
            m86322b(xMPushService, c24374ibM86310a);
        } else if ("com.xiaomi.xmsf".contains(c24374ibM86310a.f77431b) && !c24374ibM86310a.m85489b() && c24364hsM85472a != null && c24364hsM85472a.m85268a() != null && c24364hsM85472a.m85268a().containsKey("ab")) {
            m86322b(xMPushService, c24374ibM86310a);
            AbstractC24090b.m83717c("receive abtest message. ack it." + c24364hsM85472a.m85267a());
        } else if (m86321a(xMPushService, str, c24374ibM86310a, c24364hsM85472a)) {
            if (c24364hsM85472a != null && !TextUtils.isEmpty(c24364hsM85472a.m85267a())) {
                if (C24445ad.m86007b(c24374ibM86310a)) {
                    c24278elM84713a = C24278el.m84713a(xMPushService.getApplicationContext());
                    strM85487b = c24374ibM86310a.m85487b();
                    strM86002b = C24445ad.m86002b(c24374ibM86310a);
                    strM85267a = c24364hsM85472a.m85267a();
                    i = 2002;
                    str2 = null;
                } else {
                    if (C24445ad.m85996a(c24374ibM86310a)) {
                        c24278elM84713a2 = C24278el.m84713a(xMPushService.getApplicationContext());
                        strM85487b2 = c24374ibM86310a.m85487b();
                        strM86002b2 = C24445ad.m86002b(c24374ibM86310a);
                        strM85267a2 = c24364hsM85472a.m85267a();
                        str3 = "7";
                    } else if (C24445ad.m86009c(c24374ibM86310a)) {
                        c24278elM84713a2 = C24278el.m84713a(xMPushService.getApplicationContext());
                        strM85487b2 = c24374ibM86310a.m85487b();
                        strM86002b2 = C24445ad.m86002b(c24374ibM86310a);
                        strM85267a2 = c24364hsM85472a.m85267a();
                        str3 = "8";
                    } else if (C24445ad.m86012d(c24374ibM86310a)) {
                        c24278elM84713a = C24278el.m84713a(xMPushService.getApplicationContext());
                        strM85487b = c24374ibM86310a.m85487b();
                        strM85267a = c24364hsM85472a.m85267a();
                        i = 6004;
                        str2 = null;
                        strM86002b = "E100003";
                    }
                    c24278elM84713a2.m84720a(strM85487b2, strM86002b2, strM85267a2, str3);
                }
                c24278elM84713a.m84719a(strM85487b, strM86002b, strM85267a, i, str2);
            }
            if (EnumC24351hf.Notification == c24374ibM86310a.f77424a) {
                try {
                    interfaceC24389iqM86214a = C24485bs.m86214a(xMPushService, c24374ibM86310a);
                    if (interfaceC24389iqM86214a == null) {
                        AbstractC24090b.m83718d("receiving an un-recognized notification message. " + c24374ibM86310a.f77424a);
                    } else {
                        z = true;
                    }
                } catch (C24394iv e) {
                    AbstractC24090b.m83718d("receive a message which action string is not valid. " + e);
                }
                if (z && (interfaceC24389iqM86214a instanceof C24377ie)) {
                    C24377ie c24377ie = (C24377ie) interfaceC24389iqM86214a;
                    if (EnumC24361hp.CancelPushMessage.f77187a.equals(c24377ie.f77465d) && c24377ie.m85515a() != null) {
                        String str5 = c24377ie.m85515a().get(AbstractC24467ba.f77995L);
                        int i2 = -2;
                        if (!TextUtils.isEmpty(str5)) {
                            try {
                                i2 = Integer.parseInt(str5);
                            } catch (NumberFormatException e2) {
                                AbstractC24090b.m83710a("parse notifyId from STRING to INT failed: " + e2);
                            }
                        }
                        if (i2 >= -1) {
                            AbstractC24090b.m83710a("try to retract a message by notifyId=" + i2);
                            C24445ad.m85987a(xMPushService, c24374ibM86310a.f77431b, i2);
                        } else {
                            String str6 = c24377ie.m85515a().get(AbstractC24467ba.f77993J);
                            String str7 = c24377ie.m85515a().get(AbstractC24467ba.f77994K);
                            AbstractC24090b.m83710a("try to retract a message by title&description.");
                            C24445ad.m85989a(xMPushService, c24374ibM86310a.f77431b, str6, str7);
                        }
                        if (c24364hsM85472a != null && c24364hsM85472a.m85268a() != null && C24414l.m85851a((Context) xMPushService) && "pulldown".equals(C24456aq.m86091a(c24364hsM85472a.m85268a()))) {
                            C24524y.m86333a(c24374ibM86310a);
                        }
                        m86313a(xMPushService, c24374ibM86310a, c24377ie);
                    }
                } else {
                    AbstractC24090b.m83710a("broadcast passthrough message.");
                    xMPushService.sendBroadcast(intent, C24525z.m86342a(c24374ibM86310a.f77431b));
                }
            }
        } else {
            C24278el.m84713a(xMPushService.getApplicationContext()).m84720a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), "9");
        }
        if (c24374ibM86310a.m85471a() != EnumC24351hf.UnRegistration || "com.xiaomi.xmsf".equals(xMPushService.getPackageName())) {
            return;
        }
        xMPushService.stopSelf();
    }

    /* JADX INFO: renamed from: a */
    public static void m86317a(XMPushService xMPushService, byte[] bArr, long j) {
        Map<String, String> mapM85268a;
        C24374ib c24374ibM86310a = m86310a(bArr);
        if (c24374ibM86310a == null) {
            return;
        }
        if (TextUtils.isEmpty(c24374ibM86310a.f77431b)) {
            AbstractC24090b.m83710a("receive a mipush message without package name");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intent intentM86308a = m86308a(bArr, jCurrentTimeMillis);
        String strM85981a = C24445ad.m85981a(c24374ibM86310a);
        C24335gq.m85066a(xMPushService, strM85981a, j, true, true, System.currentTimeMillis());
        C24364hs c24364hsM85472a = c24374ibM86310a.m85472a();
        if (c24364hsM85472a != null && c24364hsM85472a.m85267a() != null) {
            AbstractC24090b.m83719e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", c24374ibM86310a.m85479a(), c24364hsM85472a.m85267a(), c24374ibM86310a.m85471a()));
        }
        if (c24364hsM85472a != null) {
            c24364hsM85472a.m85270a("mrt", Long.toString(jCurrentTimeMillis));
        }
        EnumC24351hf enumC24351hf = EnumC24351hf.SendMessage;
        String strM85267a = "";
        if (enumC24351hf == c24374ibM86310a.m85471a() && C24512n.m86292a(xMPushService).m86294a(c24374ibM86310a.f77431b) && !C24445ad.m85996a(c24374ibM86310a)) {
            if (c24364hsM85472a != null) {
                strM85267a = c24364hsM85472a.m85267a();
                if (C24445ad.m86014e(c24374ibM86310a)) {
                    C24278el.m84713a(xMPushService.getApplicationContext()).m84720a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), strM85267a, "1");
                }
            }
            AbstractC24090b.m83710a("Drop a message for unregistered, msgid=" + strM85267a);
            m86314a(xMPushService, c24374ibM86310a, c24374ibM86310a.f77431b);
            return;
        }
        if (enumC24351hf == c24374ibM86310a.m85471a() && C24512n.m86292a(xMPushService).m86298c(c24374ibM86310a.f77431b) && !C24445ad.m85996a(c24374ibM86310a)) {
            if (c24364hsM85472a != null) {
                strM85267a = c24364hsM85472a.m85267a();
                if (C24445ad.m86014e(c24374ibM86310a)) {
                    C24278el.m84713a(xMPushService.getApplicationContext()).m84720a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), strM85267a, "2");
                }
            }
            AbstractC24090b.m83710a("Drop a message for push closed, msgid=" + strM85267a);
            m86314a(xMPushService, c24374ibM86310a, c24374ibM86310a.f77431b);
            return;
        }
        if (enumC24351hf == c24374ibM86310a.m85471a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), c24374ibM86310a.f77431b)) {
            AbstractC24090b.m83710a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + c24374ibM86310a.f77431b);
            m86315a(xMPushService, c24374ibM86310a, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + c24374ibM86310a.f77431b);
            if (c24364hsM85472a == null || !C24445ad.m86014e(c24374ibM86310a)) {
                return;
            }
            C24278el.m84713a(xMPushService.getApplicationContext()).m84720a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), "3");
            return;
        }
        if (c24364hsM85472a != null && (mapM85268a = c24364hsM85472a.m85268a()) != null && mapM85268a.containsKey(AKConst.API_HIDE) && "true".equalsIgnoreCase(mapM85268a.get(AKConst.API_HIDE))) {
            m86322b(xMPushService, c24374ibM86310a);
            return;
        }
        if (c24364hsM85472a != null && c24364hsM85472a.m85268a() != null && c24364hsM85472a.m85268a().containsKey("__miid")) {
            String str = c24364hsM85472a.m85268a().get("__miid");
            String strM86354a = C24526t.m86354a(xMPushService.getApplicationContext());
            if (TextUtils.isEmpty(strM86354a) || !TextUtils.equals(str, strM86354a)) {
                if (C24445ad.m86014e(c24374ibM86310a)) {
                    C24278el.m84713a(xMPushService.getApplicationContext()).m84720a(c24374ibM86310a.m85487b(), C24445ad.m86002b(c24374ibM86310a), c24364hsM85472a.m85267a(), "4");
                }
                AbstractC24090b.m83710a(str + " should be login, but got " + strM86354a);
                m86315a(xMPushService, c24374ibM86310a, "miid already logout or anther already login", str + " should be login, but got " + strM86354a);
                return;
            }
        }
        m86316a(xMPushService, strM85981a, bArr, intentM86308a);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86318a(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                if (!listQueryBroadcastReceivers.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86319a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 32);
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 32);
            if (listQueryBroadcastReceivers.isEmpty()) {
                if (listQueryIntentServices.isEmpty()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86320a(C24374ib c24374ib) {
        return "com.xiaomi.xmsf".equals(c24374ib.f77431b) && c24374ib.m85472a() != null && c24374ib.m85472a().m85268a() != null && c24374ib.m85472a().m85268a().containsKey("miui_package_name");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86321a(XMPushService xMPushService, String str, C24374ib c24374ib, C24364hs c24364hs) {
        boolean z = true;
        if (c24364hs != null && c24364hs.m85268a() != null && c24364hs.m85268a().containsKey("__check_alive") && c24364hs.m85268a().containsKey("__awake")) {
            C24377ie c24377ie = new C24377ie();
            c24377ie.m85522b(c24374ib.m85479a());
            c24377ie.m85530d(str);
            c24377ie.m85526c(EnumC24361hp.AwakeSystemApp.f77187a);
            c24377ie.m85509a(c24364hs.m85267a());
            c24377ie.f77460a = new HashMap();
            boolean zM84968a = C24318g.m84968a(xMPushService.getApplicationContext(), str);
            c24377ie.f77460a.put("app_running", Boolean.toString(zM84968a));
            if (!zM84968a) {
                boolean z2 = Boolean.parseBoolean(c24364hs.m85268a().get("__awake"));
                c24377ie.f77460a.put("awaked", Boolean.toString(z2));
                if (!z2) {
                    z = false;
                }
            }
            try {
                C24525z.m86344a(xMPushService, C24525z.m86339a(c24374ib.m85487b(), c24374ib.m85479a(), c24377ie, EnumC24351hf.Notification));
            } catch (C24314fw e) {
                AbstractC24090b.m83713a(e);
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static void m86322b(XMPushService xMPushService, C24374ib c24374ib) {
        xMPushService.m85909a(new C24518s(4, xMPushService, c24374ib));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86323b(C24374ib c24374ib) {
        Map<String, String> mapM85268a = c24374ib.m85472a().m85268a();
        return mapM85268a != null && mapM85268a.containsKey("notify_effect");
    }

    /* JADX INFO: renamed from: c */
    public static void m86324c(XMPushService xMPushService, C24374ib c24374ib) {
        xMPushService.m85909a(new C24519t(4, xMPushService, c24374ib));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m86325c(C24374ib c24374ib) {
        if (c24374ib.m85472a() == null || c24374ib.m85472a().m85268a() == null) {
            return false;
        }
        return "1".equals(c24374ib.m85472a().m85268a().get("obslete_ads_message"));
    }

    /* JADX INFO: renamed from: d */
    public static void m86326d(XMPushService xMPushService, C24374ib c24374ib) {
        xMPushService.m85909a(new C24520u(4, xMPushService, c24374ib));
    }

    /* JADX INFO: renamed from: a */
    public void m86327a(Context context, C24462aw.b bVar, boolean z, int i, String str) {
        C24510l c24510lM86283a;
        if (z || (c24510lM86283a = C24511m.m86283a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        C24511m.m86284a(context, c24510lM86283a.f78124f, c24510lM86283a.f78122d, c24510lM86283a.f78123e);
    }

    /* JADX INFO: renamed from: a */
    public void m86328a(XMPushService xMPushService, C24292fa c24292fa, C24462aw.b bVar) {
        try {
            m86317a(xMPushService, c24292fa.m84832a(bVar.f77964h), c24292fa.mo84836c());
        } catch (IllegalArgumentException e) {
            AbstractC24090b.m83713a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86329a(XMPushService xMPushService, AbstractC24321gc abstractC24321gc, C24462aw.b bVar) {
        if (!(abstractC24321gc instanceof C24320gb)) {
            AbstractC24090b.m83710a("not a mipush message");
            return;
        }
        C24320gb c24320gb = (C24320gb) abstractC24321gc;
        C24317fz c24317fzM85005a = c24320gb.m85005a("s");
        if (c24317fzM85005a != null) {
            try {
                m86317a(xMPushService, C24472bf.m86166a(C24472bf.m86165a(bVar.f77964h, c24320gb.m85013j()), c24317fzM85005a.m84957c()), C24335gq.m85058a(abstractC24321gc.mo84978a()));
            } catch (IllegalArgumentException e) {
                AbstractC24090b.m83713a(e);
            }
        }
    }
}
