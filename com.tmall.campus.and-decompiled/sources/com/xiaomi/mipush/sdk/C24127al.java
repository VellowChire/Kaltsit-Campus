package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.common.p120g.C4598c;
import com.kwad.library.solder.lib.ext.PluginError;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24212bv;
import com.xiaomi.push.C24240cz;
import com.xiaomi.push.C24277ek;
import com.xiaomi.push.C24278el;
import com.xiaomi.push.C24363hr;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24367hv;
import com.xiaomi.push.C24368hw;
import com.xiaomi.push.C24372i;
import com.xiaomi.push.C24373ia;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24375ic;
import com.xiaomi.push.C24376id;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24379ig;
import com.xiaomi.push.C24381ii;
import com.xiaomi.push.C24383ik;
import com.xiaomi.push.C24385im;
import com.xiaomi.push.C24387io;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24394iv;
import com.xiaomi.push.C24421r;
import com.xiaomi.push.EnumC24286ev;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.EnumC24365ht;
import com.xiaomi.push.InterfaceC24389iq;
import com.xiaomi.push.service.AbstractC24467ba;
import com.xiaomi.push.service.C24445ad;
import com.xiaomi.push.service.C24457ar;
import com.xiaomi.push.service.C24458as;
import com.xiaomi.push.service.C24474bh;
import com.xiaomi.push.service.C24502d;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.al */
/* JADX INFO: loaded from: classes8.dex */
public class C24127al {

    /* JADX INFO: renamed from: a */
    public static C24127al f75946a;

    /* JADX INFO: renamed from: a */
    public static Object f75947a = new Object();

    /* JADX INFO: renamed from: a */
    public static Queue<String> f75948a;

    /* JADX INFO: renamed from: a */
    public Context f75949a;

    public C24127al(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f75949a = applicationContext;
        if (applicationContext == null) {
            this.f75949a = context;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Intent m83841a(Context context, String str, Map<String, String> map, int i) {
        Intent launchIntentForPackage;
        String str2;
        Intent intent;
        StringBuilder sb;
        String message;
        if (map == null) {
            return null;
        }
        if (i != 0) {
            return C24445ad.m85969a(context, str, map, i);
        }
        if (!map.containsKey("notify_effect")) {
            return null;
        }
        String str3 = map.get("notify_effect");
        String str4 = map.get("intent_flag");
        int i2 = -1;
        try {
            if (!TextUtils.isEmpty(str4)) {
                i2 = Integer.parseInt(str4);
            }
        } catch (NumberFormatException e) {
            AbstractC24090b.m83718d("Cause by intent_flag: " + e.getMessage());
        }
        if (AbstractC24467ba.f77996a.equals(str3)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e2) {
                AbstractC24090b.m83718d("Cause: " + e2.getMessage());
                launchIntentForPackage = null;
            }
        } else if (AbstractC24467ba.f77997b.equals(str3)) {
            if (map.containsKey("intent_uri")) {
                String str5 = map.get("intent_uri");
                if (str5 != null) {
                    try {
                        intent = Intent.parseUri(str5, 1);
                    } catch (URISyntaxException e3) {
                        e = e3;
                        intent = null;
                    }
                    try {
                        intent.setPackage(str);
                    } catch (URISyntaxException e4) {
                        e = e4;
                        sb = new StringBuilder();
                        sb.append("Cause: ");
                        message = e.getMessage();
                        sb.append(message);
                        AbstractC24090b.m83718d(sb.toString());
                    }
                    launchIntentForPackage = intent;
                }
            } else if (map.containsKey("class_name")) {
                String str6 = map.get("class_name");
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str, str6));
                launchIntentForPackage = intent2;
            }
            launchIntentForPackage = null;
        } else {
            if (AbstractC24467ba.f77998c.equals(str3) && (str2 = map.get("web_uri")) != null) {
                String strTrim = str2.trim();
                if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                    strTrim = "http://" + strTrim;
                }
                try {
                    String protocol = new URL(strTrim).getProtocol();
                    if (!"http".equals(protocol)) {
                        if ("https".equals(protocol)) {
                        }
                    }
                    intent = new Intent("android.intent.action.VIEW");
                    try {
                        intent.setData(Uri.parse(strTrim));
                    } catch (MalformedURLException e5) {
                        e = e5;
                        sb = new StringBuilder();
                        sb.append("Cause: ");
                        message = e.getMessage();
                        sb.append(message);
                        AbstractC24090b.m83718d(sb.toString());
                    }
                } catch (MalformedURLException e6) {
                    e = e6;
                    intent = null;
                }
                launchIntentForPackage = intent;
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            if (i2 >= 0) {
                launchIntentForPackage.setFlags(i2);
            }
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
                AbstractC24090b.m83710a("not resolve activity:" + launchIntentForPackage);
            } catch (Exception e7) {
                AbstractC24090b.m83718d("Cause: " + e7.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C24127al m83842a(Context context) {
        if (f75946a == null) {
            f75946a = new C24127al(context);
        }
        return f75946a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83843a(Context context, String str) {
        synchronized (f75947a) {
            try {
                C24138b.m83918a(context);
                SharedPreferences sharedPreferencesM83917a = C24138b.m83917a(context);
                if (f75948a == null) {
                    String[] strArrSplit = sharedPreferencesM83917a.getString("pref_msg_ids", "").split(SymbolExpUtil.SYMBOL_COMMA);
                    f75948a = new LinkedList();
                    for (String str2 : strArrSplit) {
                        f75948a.add(str2);
                    }
                }
                if (f75948a.contains(str)) {
                    return true;
                }
                f75948a.add(str);
                if (f75948a.size() > 25) {
                    f75948a.poll();
                }
                String strM84196a = C24204bn.m84196a(f75948a, SymbolExpUtil.SYMBOL_COMMA);
                SharedPreferences.Editor editorEdit = sharedPreferencesM83917a.edit();
                editorEdit.putString("pref_msg_ids", strM84196a);
                C24421r.m85873a(editorEdit);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public PushMessageHandler.InterfaceC24115a m83844a(Intent intent) {
        String str;
        C24278el c24278elM84713a;
        String packageName;
        String str2;
        C24278el c24278elM84713a2;
        String packageName2;
        String str3;
        String action = intent.getAction();
        AbstractC24090b.m83710a("receive an intent from server, action=" + action);
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
            if (byteArrayExtra == null) {
                AbstractC24090b.m83718d("receiving an empty message, drop");
                C24278el.m84713a(this.f75949a).m84717a(this.f75949a.getPackageName(), intent, AgooConstants.ACK_PACK_NULL);
                return null;
            }
            C24374ib c24374ib = new C24374ib();
            try {
                C24388ip.m85765a(c24374ib, byteArrayExtra);
                C24138b c24138bM83918a = C24138b.m83918a(this.f75949a);
                C24364hs c24364hsM85472a = c24374ib.m85472a();
                EnumC24351hf enumC24351hfM85471a = c24374ib.m85471a();
                EnumC24351hf enumC24351hf = EnumC24351hf.SendMessage;
                if (enumC24351hfM85471a == enumC24351hf && c24364hsM85472a != null && !c24138bM83918a.m83939e() && !booleanExtra) {
                    c24364hsM85472a.m85270a("mrt", stringExtra);
                    c24364hsM85472a.m85270a("mat", Long.toString(System.currentTimeMillis()));
                    if (m83854a(c24374ib)) {
                        AbstractC24090b.m83716b("this is a mina's message, ack later");
                        c24364hsM85472a.m85270a("__hybrid_message_ts", String.valueOf(c24364hsM85472a.m85262a()));
                        c24364hsM85472a.m85270a("__hybrid_device_status", String.valueOf((int) C24388ip.m85764a(this.f75949a, c24374ib)));
                    } else {
                        m83856b(c24374ib);
                    }
                }
                if (c24374ib.m85471a() == enumC24351hf && !c24374ib.m85489b()) {
                    if (C24445ad.m85996a(c24374ib)) {
                        Object[] objArr = new Object[2];
                        objArr[0] = c24374ib.m85487b();
                        objArr[1] = c24364hsM85472a != null ? c24364hsM85472a.m85267a() : "";
                        AbstractC24090b.m83710a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", objArr));
                        c24278elM84713a2 = C24278el.m84713a(this.f75949a);
                        packageName2 = this.f75949a.getPackageName();
                        str3 = String.format("13: %1$s", c24374ib.m85487b());
                    } else {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = c24374ib.m85487b();
                        objArr2[1] = c24364hsM85472a != null ? c24364hsM85472a.m85267a() : "";
                        AbstractC24090b.m83710a(String.format("drop an un-encrypted messages. %1$s, %2$s", objArr2));
                        c24278elM84713a2 = C24278el.m84713a(this.f75949a);
                        packageName2 = this.f75949a.getPackageName();
                        str3 = String.format("14: %1$s", c24374ib.m85487b());
                    }
                    c24278elM84713a2.m84717a(packageName2, intent, str3);
                    return null;
                }
                if (c24374ib.m85471a() == enumC24351hf && c24374ib.m85489b() && C24445ad.m85996a(c24374ib) && (!booleanExtra || c24364hsM85472a == null || c24364hsM85472a.m85268a() == null || !c24364hsM85472a.m85268a().containsKey("notify_effect"))) {
                    Object[] objArr3 = new Object[2];
                    objArr3[0] = c24374ib.m85487b();
                    objArr3[1] = c24364hsM85472a != null ? c24364hsM85472a.m85267a() : "";
                    AbstractC24090b.m83710a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", objArr3));
                    C24278el.m84713a(this.f75949a).m84717a(this.f75949a.getPackageName(), intent, String.format("25: %1$s", c24374ib.m85487b()));
                    return null;
                }
                if (c24138bM83918a.m83935c() || c24374ib.f77424a == EnumC24351hf.Registration) {
                    if (!c24138bM83918a.m83935c() || !c24138bM83918a.m83940f()) {
                        return m83845a(c24374ib, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                    if (c24374ib.f77424a == EnumC24351hf.UnRegistration) {
                        c24138bM83918a.m83921a();
                        MiPushClient.clearExtras(this.f75949a);
                        PushMessageHandler.m83804a();
                    } else {
                        MiPushClient.unregisterPush(this.f75949a);
                    }
                } else {
                    if (C24445ad.m85996a(c24374ib)) {
                        return m83845a(c24374ib, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                    boolean zM83937d = c24138bM83918a.m83937d();
                    AbstractC24090b.m83718d("receive message without registration. need re-register!registered?" + zM83937d);
                    C24278el.m84713a(this.f75949a).m84717a(this.f75949a.getPackageName(), intent, AgooConstants.ACK_PACK_ERROR);
                    if (zM83937d) {
                        m83848a();
                    }
                }
            } catch (C24394iv e) {
                e = e;
                c24278elM84713a = C24278el.m84713a(this.f75949a);
                packageName = this.f75949a.getPackageName();
                str2 = "16";
                c24278elM84713a.m84717a(packageName, intent, str2);
                AbstractC24090b.m83713a(e);
            } catch (Exception e2) {
                e = e2;
                c24278elM84713a = C24278el.m84713a(this.f75949a);
                packageName = this.f75949a.getPackageName();
                str2 = "17";
                c24278elM84713a.m84717a(packageName, intent, str2);
                AbstractC24090b.m83713a(e);
            }
        } else {
            if ("com.xiaomi.mipush.ERROR".equals(action)) {
                MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
                C24374ib c24374ib2 = new C24374ib();
                try {
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                    if (byteArrayExtra2 != null) {
                        C24388ip.m85765a(c24374ib2, byteArrayExtra2);
                    }
                } catch (C24394iv unused) {
                }
                miPushCommandMessage.setCommand(String.valueOf(c24374ib2.m85471a()));
                miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
                miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
                AbstractC24090b.m83718d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
                return miPushCommandMessage;
            }
            if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra3 == null) {
                    AbstractC24090b.m83718d("message arrived: receiving an empty message, drop");
                    return null;
                }
                C24374ib c24374ib3 = new C24374ib();
                try {
                    C24388ip.m85765a(c24374ib3, byteArrayExtra3);
                    C24138b c24138bM83918a2 = C24138b.m83918a(this.f75949a);
                    if (C24445ad.m85996a(c24374ib3)) {
                        str = "message arrived: receive ignore reg message, ignore!";
                    } else if (!c24138bM83918a2.m83935c()) {
                        str = "message arrived: receive message without registration. need unregister or re-register!";
                    } else {
                        if (!c24138bM83918a2.m83935c() || !c24138bM83918a2.m83940f()) {
                            return m83846a(c24374ib3, byteArrayExtra3);
                        }
                        str = "message arrived: app info is invalidated";
                    }
                    AbstractC24090b.m83718d(str);
                } catch (Exception e3) {
                    AbstractC24090b.m83718d("fail to deal with arrived message. " + e3);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0170  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PushMessageHandler.InterfaceC24115a m83845a(C24374ib c24374ib, boolean z, byte[] bArr, String str, int i, Intent intent) {
        C24278el c24278elM84713a;
        String packageName;
        String strM84706a;
        String str2;
        String strM85233a;
        String str3;
        MiPushMessage miPushMessage;
        C24278el c24278elM84713a2;
        String packageName2;
        String strM84706a2;
        int i2;
        String str4;
        ArrayList arrayList = null;
        try {
            InterfaceC24389iq interfaceC24389iqM83836a = C24123ah.m83836a(this.f75949a, c24374ib);
            if (interfaceC24389iqM83836a == null) {
                AbstractC24090b.m83718d("receiving an un-recognized message. " + c24374ib.f77424a);
                C24278el.m84713a(this.f75949a).m84721b(this.f75949a.getPackageName(), C24277ek.m84706a(i), str, "18");
                return null;
            }
            EnumC24351hf enumC24351hfM85471a = c24374ib.m85471a();
            AbstractC24090b.m83710a("processing a message, action=" + enumC24351hfM85471a);
            switch (C24128am.f75950a[enumC24351hfM85471a.ordinal()]) {
                case 1:
                    if (!c24374ib.m85489b()) {
                        AbstractC24090b.m83718d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    }
                    if (C24138b.m83918a(this.f75949a).m83939e() && !z) {
                        AbstractC24090b.m83710a("receive a message in pause state. drop it");
                        C24278el.m84713a(this.f75949a).m84720a(this.f75949a.getPackageName(), C24277ek.m84706a(i), str, AgooConstants.ACK_PACK_NULL);
                        return null;
                    }
                    C24381ii c24381ii = (C24381ii) interfaceC24389iqM83836a;
                    C24363hr c24363hrM85640a = c24381ii.m85640a();
                    if (c24363hrM85640a == null) {
                        AbstractC24090b.m83718d("receive an empty message without push content, drop it");
                        C24278el.m84713a(this.f75949a).m84721b(this.f75949a.getPackageName(), C24277ek.m84706a(i), str, AgooConstants.REPORT_ENCRYPT_FAIL);
                        return null;
                    }
                    int intExtra = intent.getIntExtra("notification_click_button", 0);
                    if (z) {
                        if (C24445ad.m85996a(c24374ib)) {
                            MiPushClient.reportIgnoreRegMessageClicked(this.f75949a, c24363hrM85640a.m85233a(), c24374ib.m85472a(), c24374ib.f77431b, c24363hrM85640a.m85238b());
                        } else {
                            C24364hs c24364hs = c24374ib.m85472a() != null ? new C24364hs(c24374ib.m85472a()) : new C24364hs();
                            if (c24364hs.m85268a() == null) {
                                c24364hs.m85266a(new HashMap());
                            }
                            c24364hs.m85268a().put("notification_click_button", String.valueOf(intExtra));
                            MiPushClient.reportMessageClicked(this.f75949a, c24363hrM85640a.m85233a(), c24364hs, c24363hrM85640a.m85238b());
                        }
                    }
                    if (!z) {
                        if (!TextUtils.isEmpty(c24381ii.m85650d()) && MiPushClient.aliasSetTime(this.f75949a, c24381ii.m85650d()) < 0) {
                            MiPushClient.addAlias(this.f75949a, c24381ii.m85650d());
                        } else if (!TextUtils.isEmpty(c24381ii.m85648c()) && MiPushClient.topicSubscribedTime(this.f75949a, c24381ii.m85648c()) < 0) {
                            MiPushClient.addTopic(this.f75949a, c24381ii.m85648c());
                        }
                    }
                    C24364hs c24364hs2 = c24374ib.f77425a;
                    if (c24364hs2 == null || c24364hs2.m85268a() == null) {
                        strM85233a = null;
                        str3 = null;
                    } else {
                        strM85233a = c24374ib.f77425a.f77260a.get("jobkey");
                        str3 = strM85233a;
                    }
                    if (TextUtils.isEmpty(strM85233a)) {
                        strM85233a = c24363hrM85640a.m85233a();
                    }
                    if (z || !m83843a(this.f75949a, strM85233a)) {
                        MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(c24381ii, c24374ib.m85472a(), z);
                        if (miPushMessageGenerateMessage.getPassThrough() == 0 && !z && C24445ad.m85998a(miPushMessageGenerateMessage.getExtra())) {
                            C24445ad.m85978a(this.f75949a, c24374ib, bArr);
                            return null;
                        }
                        AbstractC24090b.m83710a("receive a message, msgid=" + c24363hrM85640a.m85233a() + ", jobkey=" + strM85233a + ", btn=" + intExtra);
                        String strM85982a = C24445ad.m85982a(miPushMessageGenerateMessage.getExtra(), intExtra);
                        if (z && miPushMessageGenerateMessage.getExtra() != null && !TextUtils.isEmpty(strM85982a)) {
                            Map<String, String> extra = miPushMessageGenerateMessage.getExtra();
                            if (intExtra != 0 && c24374ib.m85472a() != null) {
                                C24129an.m83860a(this.f75949a).m83872a(c24374ib.m85472a().m85282c(), intExtra);
                            }
                            if (C24445ad.m85996a(c24374ib)) {
                                Intent intentM83841a = m83841a(this.f75949a, c24374ib.f77431b, extra, intExtra);
                                intentM83841a.putExtra("eventMessageType", i);
                                intentM83841a.putExtra("messageId", str);
                                intentM83841a.putExtra("jobkey", str3);
                                String strM85241c = c24363hrM85640a.m85241c();
                                if (!TextUtils.isEmpty(strM85241c)) {
                                    intentM83841a.putExtra("payload", strM85241c);
                                }
                                this.f75949a.startActivity(intentM83841a);
                                C24278el.m84713a(this.f75949a).m84719a(this.f75949a.getPackageName(), C24277ek.m84706a(i), str, PluginError.ERROR_INS_INSTALL_PATH, strM85982a);
                                return null;
                            }
                            Context context = this.f75949a;
                            Intent intentM83841a2 = m83841a(context, context.getPackageName(), extra, intExtra);
                            if (intentM83841a2 == null) {
                                return null;
                            }
                            if (!strM85982a.equals(AbstractC24467ba.f77998c)) {
                                intentM83841a2.putExtra("key_message", miPushMessageGenerateMessage);
                                intentM83841a2.putExtra("eventMessageType", i);
                                intentM83841a2.putExtra("messageId", str);
                                intentM83841a2.putExtra("jobkey", str3);
                            }
                            this.f75949a.startActivity(intentM83841a2);
                            AbstractC24090b.m83710a("start activity succ");
                            C24278el.m84713a(this.f75949a).m84719a(this.f75949a.getPackageName(), C24277ek.m84706a(i), str, 1006, strM85982a);
                            if (!strM85982a.equals(AbstractC24467ba.f77998c)) {
                                return null;
                            }
                            C24278el.m84713a(this.f75949a).m84720a(this.f75949a.getPackageName(), C24277ek.m84706a(i), str, AgooConstants.ACK_FLAG_NULL);
                            return null;
                        }
                        miPushMessage = miPushMessageGenerateMessage;
                    } else {
                        AbstractC24090b.m83710a("drop a duplicate message, key=" + strM85233a);
                        C24278el.m84713a(this.f75949a).m84722c(this.f75949a.getPackageName(), C24277ek.m84706a(i), str, "2:" + strM85233a);
                        miPushMessage = null;
                    }
                    if (c24374ib.m85472a() == null && !z) {
                        m83852a(c24381ii, c24374ib);
                    }
                    return miPushMessage;
                case 2:
                    C24379ig c24379ig = (C24379ig) interfaceC24389iqM83836a;
                    String str5 = C24138b.m83918a(this.f75949a).f75983a;
                    if (TextUtils.isEmpty(str5) || !TextUtils.equals(str5, c24379ig.m85601a())) {
                        AbstractC24090b.m83710a("bad Registration result:");
                        C24278el.m84713a(this.f75949a).m84721b(this.f75949a.getPackageName(), C24277ek.m84706a(i), str, AgooConstants.REPORT_MESSAGE_NULL);
                        return null;
                    }
                    C24138b.m83918a(this.f75949a).f75983a = null;
                    if (c24379ig.f77551a == 0) {
                        C24138b.m83918a(this.f75949a).m83931b(c24379ig.f77561e, c24379ig.f77562f, c24379ig.f77568l);
                        c24278elM84713a2 = C24278el.m84713a(this.f75949a);
                        packageName2 = this.f75949a.getPackageName();
                        strM84706a2 = C24277ek.m84706a(i);
                        i2 = 6006;
                        str4 = "1";
                    } else {
                        c24278elM84713a2 = C24278el.m84713a(this.f75949a);
                        packageName2 = this.f75949a.getPackageName();
                        strM84706a2 = C24277ek.m84706a(i);
                        i2 = 6006;
                        str4 = "2";
                    }
                    c24278elM84713a2.m84719a(packageName2, strM84706a2, str, i2, str4);
                    if (!TextUtils.isEmpty(c24379ig.f77561e)) {
                        arrayList = new ArrayList();
                        arrayList.add(c24379ig.f77561e);
                    }
                    MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(EnumC24286ev.COMMAND_REGISTER.f76528a, arrayList, c24379ig.f77551a, c24379ig.f77560d, null);
                    C24129an.m83860a(this.f75949a).m83902d();
                    return miPushCommandMessageGenerateCommandMessage;
                case 3:
                    if (((C24385im) interfaceC24389iqM83836a).f77684a == 0) {
                        C24138b.m83918a(this.f75949a).m83921a();
                        MiPushClient.clearExtras(this.f75949a);
                    }
                    PushMessageHandler.m83804a();
                    return null;
                case 4:
                    C24383ik c24383ik = (C24383ik) interfaceC24389iqM83836a;
                    if (c24383ik.f77638a == 0) {
                        MiPushClient.addTopic(this.f75949a, c24383ik.m85684b());
                    }
                    if (!TextUtils.isEmpty(c24383ik.m85684b())) {
                        arrayList = new ArrayList();
                        arrayList.add(c24383ik.m85684b());
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("resp-cmd:");
                    EnumC24286ev enumC24286ev = EnumC24286ev.COMMAND_SUBSCRIBE_TOPIC;
                    sb.append(enumC24286ev);
                    sb.append(", ");
                    sb.append(c24383ik.m85679a());
                    AbstractC24090b.m83719e(sb.toString());
                    return PushMessageHelper.generateCommandMessage(enumC24286ev.f76528a, arrayList, c24383ik.f77638a, c24383ik.f77644d, c24383ik.m85686c());
                case 5:
                    C24387io c24387io = (C24387io) interfaceC24389iqM83836a;
                    if (c24387io.f77721a == 0) {
                        MiPushClient.removeTopic(this.f75949a, c24387io.m85754b());
                    }
                    if (!TextUtils.isEmpty(c24387io.m85754b())) {
                        arrayList = new ArrayList();
                        arrayList.add(c24387io.m85754b());
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("resp-cmd:");
                    EnumC24286ev enumC24286ev2 = EnumC24286ev.COMMAND_UNSUBSCRIBE_TOPIC;
                    sb2.append(enumC24286ev2);
                    sb2.append(", ");
                    sb2.append(c24387io.m85749a());
                    AbstractC24090b.m83719e(sb2.toString());
                    return PushMessageHelper.generateCommandMessage(enumC24286ev2.f76528a, arrayList, c24387io.f77721a, c24387io.f77727d, c24387io.m85756c());
                case 6:
                    C24240cz.m84394a(this.f75949a.getPackageName(), this.f75949a, interfaceC24389iqM83836a, EnumC24351hf.Command, bArr.length);
                    C24373ia c24373ia = (C24373ia) interfaceC24389iqM83836a;
                    String strM85458b = c24373ia.m85458b();
                    List<String> listM85453a = c24373ia.m85453a();
                    if (c24373ia.f77404a == 0) {
                        if (TextUtils.equals(strM85458b, EnumC24286ev.COMMAND_SET_ACCEPT_TIME.f76528a) && listM85453a != null && listM85453a.size() > 1) {
                            MiPushClient.addAcceptTime(this.f75949a, listM85453a.get(0), listM85453a.get(1));
                            if ("00:00".equals(listM85453a.get(0)) && "00:00".equals(listM85453a.get(1))) {
                                C24138b.m83918a(this.f75949a).m83926a(true);
                            } else {
                                C24138b.m83918a(this.f75949a).m83926a(false);
                            }
                            listM85453a = m83847a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), listM85453a);
                        } else if (TextUtils.equals(strM85458b, EnumC24286ev.COMMAND_SET_ALIAS.f76528a) && listM85453a != null && listM85453a.size() > 0) {
                            MiPushClient.addAlias(this.f75949a, listM85453a.get(0));
                        } else if (TextUtils.equals(strM85458b, EnumC24286ev.COMMAND_UNSET_ALIAS.f76528a) && listM85453a != null && listM85453a.size() > 0) {
                            MiPushClient.removeAlias(this.f75949a, listM85453a.get(0));
                        } else if (TextUtils.equals(strM85458b, EnumC24286ev.COMMAND_SET_ACCOUNT.f76528a) && listM85453a != null && listM85453a.size() > 0) {
                            MiPushClient.addAccount(this.f75949a, listM85453a.get(0));
                        } else if (TextUtils.equals(strM85458b, EnumC24286ev.COMMAND_UNSET_ACCOUNT.f76528a) && listM85453a != null && listM85453a.size() > 0) {
                            MiPushClient.removeAccount(this.f75949a, listM85453a.get(0));
                        } else if (TextUtils.equals(strM85458b, EnumC24286ev.COMMAND_CHK_VDEVID.f76528a)) {
                            if (listM85453a != null && listM85453a.size() > 0) {
                                C24372i.m85421a(this.f75949a, listM85453a.get(0));
                            }
                            return null;
                        }
                    }
                    AbstractC24090b.m83719e("resp-cmd:" + strM85458b + ", " + c24373ia.m85452a());
                    return PushMessageHelper.generateCommandMessage(strM85458b, listM85453a, c24373ia.f77404a, c24373ia.f77412d, c24373ia.m85461c());
                case 7:
                    C24240cz.m84394a(this.f75949a.getPackageName(), this.f75949a, interfaceC24389iqM83836a, EnumC24351hf.Notification, bArr.length);
                    if (interfaceC24389iqM83836a instanceof C24368hw) {
                        C24368hw c24368hw = (C24368hw) interfaceC24389iqM83836a;
                        String strM85354a = c24368hw.m85354a();
                        AbstractC24090b.m83719e("resp-type:" + c24368hw.m85361b() + ", code:" + c24368hw.f77342a + ", " + strM85354a);
                        if (EnumC24361hp.DisablePushMessage.f77187a.equalsIgnoreCase(c24368hw.f77349d)) {
                            if (c24368hw.f77342a == 0) {
                                synchronized (C24121ae.class) {
                                    try {
                                        if (C24121ae.m83825a(this.f75949a).m83830a(strM85354a)) {
                                            C24121ae.m83825a(this.f75949a).m83832c(strM85354a);
                                            C24121ae c24121aeM83825a = C24121ae.m83825a(this.f75949a);
                                            EnumC24135at enumC24135at = EnumC24135at.DISABLE_PUSH;
                                            if ("syncing".equals(c24121aeM83825a.m83827a(enumC24135at))) {
                                                C24121ae.m83825a(this.f75949a).m83828a(enumC24135at, "synced");
                                                MiPushClient.clearNotification(this.f75949a);
                                                MiPushClient.clearLocalNotificationType(this.f75949a);
                                                PushMessageHandler.m83804a();
                                                C24129an.m83860a(this.f75949a).m83893b();
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } else if ("syncing".equals(C24121ae.m83825a(this.f75949a).m83827a(EnumC24135at.DISABLE_PUSH))) {
                                synchronized (C24121ae.class) {
                                    try {
                                        if (C24121ae.m83825a(this.f75949a).m83830a(strM85354a)) {
                                            if (C24121ae.m83825a(this.f75949a).m83826a(strM85354a) < 10) {
                                                C24121ae.m83825a(this.f75949a).m83831b(strM85354a);
                                                C24129an.m83860a(this.f75949a).m83889a(true, strM85354a);
                                            } else {
                                                C24121ae.m83825a(this.f75949a).m83832c(strM85354a);
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } else {
                                C24121ae.m83825a(this.f75949a).m83832c(strM85354a);
                            }
                            break;
                        } else if (EnumC24361hp.EnablePushMessage.f77187a.equalsIgnoreCase(c24368hw.f77349d)) {
                            if (c24368hw.f77342a == 0) {
                                synchronized (C24121ae.class) {
                                    try {
                                        if (C24121ae.m83825a(this.f75949a).m83830a(strM85354a)) {
                                            C24121ae.m83825a(this.f75949a).m83832c(strM85354a);
                                            C24121ae c24121aeM83825a2 = C24121ae.m83825a(this.f75949a);
                                            EnumC24135at enumC24135at2 = EnumC24135at.ENABLE_PUSH;
                                            if ("syncing".equals(c24121aeM83825a2.m83827a(enumC24135at2))) {
                                                C24121ae.m83825a(this.f75949a).m83828a(enumC24135at2, "synced");
                                            }
                                        }
                                    } finally {
                                    }
                                    break;
                                }
                            } else if ("syncing".equals(C24121ae.m83825a(this.f75949a).m83827a(EnumC24135at.ENABLE_PUSH))) {
                                synchronized (C24121ae.class) {
                                    try {
                                        if (C24121ae.m83825a(this.f75949a).m83830a(strM85354a)) {
                                            if (C24121ae.m83825a(this.f75949a).m83826a(strM85354a) < 10) {
                                                C24121ae.m83825a(this.f75949a).m83831b(strM85354a);
                                                C24129an.m83860a(this.f75949a).m83889a(false, strM85354a);
                                            } else {
                                                C24121ae.m83825a(this.f75949a).m83832c(strM85354a);
                                            }
                                        }
                                    } finally {
                                    }
                                    break;
                                }
                            }
                        } else if (EnumC24361hp.ThirdPartyRegUpdate.f77187a.equalsIgnoreCase(c24368hw.f77349d)) {
                            m83855b(c24368hw);
                        } else if (EnumC24361hp.UploadTinyData.f77187a.equalsIgnoreCase(c24368hw.f77349d)) {
                            m83849a(c24368hw);
                        }
                    } else if (interfaceC24389iqM83836a instanceof C24377ie) {
                        C24377ie c24377ie = (C24377ie) interfaceC24389iqM83836a;
                        if ("registration id expired".equalsIgnoreCase(c24377ie.f77465d)) {
                            List<String> allAlias = MiPushClient.getAllAlias(this.f75949a);
                            List<String> allTopic = MiPushClient.getAllTopic(this.f75949a);
                            List<String> allUserAccount = MiPushClient.getAllUserAccount(this.f75949a);
                            String acceptTime = MiPushClient.getAcceptTime(this.f75949a);
                            AbstractC24090b.m83719e("resp-type:" + c24377ie.f77465d + ", " + c24377ie.m85514a());
                            MiPushClient.reInitialize(this.f75949a, EnumC24365ht.RegIdExpired);
                            for (String str6 : allAlias) {
                                MiPushClient.removeAlias(this.f75949a, str6);
                                MiPushClient.setAlias(this.f75949a, str6, null);
                            }
                            for (String str7 : allTopic) {
                                MiPushClient.removeTopic(this.f75949a, str7);
                                MiPushClient.subscribe(this.f75949a, str7, null);
                            }
                            for (String str8 : allUserAccount) {
                                MiPushClient.removeAccount(this.f75949a, str8);
                                MiPushClient.setUserAccount(this.f75949a, str8, null);
                            }
                            String[] strArrSplit = acceptTime.split(SymbolExpUtil.SYMBOL_COMMA);
                            if (strArrSplit.length == 2) {
                                MiPushClient.removeAcceptTime(this.f75949a);
                                MiPushClient.addAcceptTime(this.f75949a, strArrSplit[0], strArrSplit[1]);
                            }
                        } else if (EnumC24361hp.ClientInfoUpdateOk.f77187a.equalsIgnoreCase(c24377ie.f77465d)) {
                            if (c24377ie.m85515a() != null && c24377ie.m85515a().containsKey("app_version")) {
                                C24138b.m83918a(this.f75949a).m83923a(c24377ie.m85515a().get("app_version"));
                            }
                        } else if (!EnumC24361hp.AwakeApp.f77187a.equalsIgnoreCase(c24377ie.f77465d)) {
                            try {
                                if (EnumC24361hp.NormalClientConfigUpdate.f77187a.equalsIgnoreCase(c24377ie.f77465d)) {
                                    C24376id c24376id = new C24376id();
                                    C24388ip.m85765a(c24376id, c24377ie.m85521a());
                                    C24458as.m86116a(C24457ar.m86099a(this.f75949a), c24376id);
                                } else if (EnumC24361hp.CustomClientConfigUpdate.f77187a.equalsIgnoreCase(c24377ie.f77465d)) {
                                    C24375ic c24375ic = new C24375ic();
                                    C24388ip.m85765a(c24375ic, c24377ie.m85521a());
                                    C24458as.m86115a(C24457ar.m86099a(this.f75949a), c24375ic);
                                } else if (EnumC24361hp.SyncInfoResult.f77187a.equalsIgnoreCase(c24377ie.f77465d)) {
                                    C24136au.m83912a(this.f75949a, c24377ie);
                                } else if (EnumC24361hp.ForceSync.f77187a.equalsIgnoreCase(c24377ie.f77465d)) {
                                    AbstractC24090b.m83710a("receive force sync notification");
                                    C24136au.m83913a(this.f75949a, false);
                                } else if (EnumC24361hp.CancelPushMessage.f77187a.equals(c24377ie.f77465d)) {
                                    AbstractC24090b.m83719e("resp-type:" + c24377ie.f77465d + ", " + c24377ie.m85514a());
                                    if (c24377ie.m85515a() != null) {
                                        int i3 = -2;
                                        if (c24377ie.m85515a().containsKey(AbstractC24467ba.f77995L)) {
                                            String str9 = c24377ie.m85515a().get(AbstractC24467ba.f77995L);
                                            if (!TextUtils.isEmpty(str9)) {
                                                try {
                                                    i3 = Integer.parseInt(str9);
                                                } catch (NumberFormatException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
                                        if (i3 >= -1) {
                                            MiPushClient.clearNotification(this.f75949a, i3);
                                        } else {
                                            MiPushClient.clearNotification(this.f75949a, c24377ie.m85515a().containsKey(AbstractC24467ba.f77993J) ? c24377ie.m85515a().get(AbstractC24467ba.f77993J) : "", c24377ie.m85515a().containsKey(AbstractC24467ba.f77994K) ? c24377ie.m85515a().get(AbstractC24467ba.f77994K) : "");
                                        }
                                    }
                                    m83851a(c24377ie);
                                    break;
                                } else {
                                    try {
                                        if (EnumC24361hp.HybridRegisterResult.f77187a.equals(c24377ie.f77465d)) {
                                            C24379ig c24379ig2 = new C24379ig();
                                            C24388ip.m85765a(c24379ig2, c24377ie.m85521a());
                                            MiPushClient4Hybrid.onReceiveRegisterResult(this.f75949a, c24379ig2);
                                        } else if (EnumC24361hp.HybridUnregisterResult.f77187a.equals(c24377ie.f77465d)) {
                                            C24385im c24385im = new C24385im();
                                            C24388ip.m85765a(c24385im, c24377ie.m85521a());
                                            MiPushClient4Hybrid.onReceiveUnregisterResult(this.f75949a, c24385im);
                                        } else if (!EnumC24361hp.PushLogUpload.f77187a.equals(c24377ie.f77465d) && C24502d.m86222a(c24377ie)) {
                                            AbstractC24090b.m83716b("receive notification handle by cpra");
                                        }
                                    } catch (C24394iv e2) {
                                        AbstractC24090b.m83713a(e2);
                                    }
                                }
                                break;
                            } catch (C24394iv unused) {
                            }
                        } else if (c24374ib.m85489b() && c24377ie.m85515a() != null && c24377ie.m85515a().containsKey("awake_info")) {
                            String str10 = c24377ie.m85515a().get("awake_info");
                            Context context2 = this.f75949a;
                            C24151o.m83990a(context2, C24138b.m83918a(context2).m83920a(), C24457ar.m86099a(this.f75949a).m86100a(EnumC24356hk.AwakeInfoUploadWaySwitch.m85185a(), 0), str10);
                        }
                    }
                    return null;
                default:
                    return null;
            }
        } catch (C24156t e3) {
            AbstractC24090b.m83713a(e3);
            m83850a(c24374ib);
            c24278elM84713a = C24278el.m84713a(this.f75949a);
            packageName = this.f75949a.getPackageName();
            strM84706a = C24277ek.m84706a(i);
            str2 = "19";
            c24278elM84713a.m84721b(packageName, strM84706a, str, str2);
            return null;
        } catch (C24394iv e4) {
            AbstractC24090b.m83713a(e4);
            AbstractC24090b.m83718d("receive a message which action string is not valid. is the reg expired?");
            c24278elM84713a = C24278el.m84713a(this.f75949a);
            packageName = this.f75949a.getPackageName();
            strM84706a = C24277ek.m84706a(i);
            str2 = "20";
            c24278elM84713a.m84721b(packageName, strM84706a, str, str2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final PushMessageHandler.InterfaceC24115a m83846a(C24374ib c24374ib, byte[] bArr) {
        String str;
        String str2 = null;
        try {
            InterfaceC24389iq interfaceC24389iqM83836a = C24123ah.m83836a(this.f75949a, c24374ib);
            if (interfaceC24389iqM83836a == null) {
                AbstractC24090b.m83718d("message arrived: receiving an un-recognized message. " + c24374ib.f77424a);
                return null;
            }
            EnumC24351hf enumC24351hfM85471a = c24374ib.m85471a();
            AbstractC24090b.m83710a("message arrived: processing an arrived message, action=" + enumC24351hfM85471a);
            if (C24128am.f75950a[enumC24351hfM85471a.ordinal()] != 1) {
                return null;
            }
            if (c24374ib.m85489b()) {
                C24381ii c24381ii = (C24381ii) interfaceC24389iqM83836a;
                C24363hr c24363hrM85640a = c24381ii.m85640a();
                if (c24363hrM85640a != null) {
                    C24364hs c24364hs = c24374ib.f77425a;
                    if (c24364hs != null && c24364hs.m85268a() != null) {
                        str2 = c24374ib.f77425a.f77260a.get("jobkey");
                    }
                    MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(c24381ii, c24374ib.m85472a(), false);
                    miPushMessageGenerateMessage.setArrivedMessage(true);
                    AbstractC24090b.m83710a("message arrived: receive a message, msgid=" + c24363hrM85640a.m85233a() + ", jobkey=" + str2);
                    return miPushMessageGenerateMessage;
                }
                str = "message arrived: receive an empty message without push content, drop it";
            } else {
                str = "message arrived: receiving an un-encrypt message(SendMessage).";
            }
        } catch (C24156t e) {
            AbstractC24090b.m83713a(e);
            str = "message arrived: receive a message but decrypt failed. report when click.";
        } catch (C24394iv e2) {
            AbstractC24090b.m83713a(e2);
            str = "message arrived: receive a message which action string is not valid. is the reg expired?";
        }
        AbstractC24090b.m83718d(str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m83847a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long j = Long.parseLong(list.get(0).split(SymbolExpUtil.SYMBOL_COLON)[0]);
        long j2 = ((((j * 60) + Long.parseLong(list.get(0).split(SymbolExpUtil.SYMBOL_COLON)[1])) - rawOffset) + 1440) % 1440;
        long j3 = ((((Long.parseLong(list.get(1).split(SymbolExpUtil.SYMBOL_COLON)[0]) * 60) + Long.parseLong(list.get(1).split(SymbolExpUtil.SYMBOL_COLON)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60)));
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m83848a() {
        SharedPreferences sharedPreferences = this.f75949a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - sharedPreferences.getLong("last_reinitialize", 0L)) > C4598c.f12292a) {
            MiPushClient.reInitialize(this.f75949a, EnumC24365ht.PackageUnregistered);
            sharedPreferences.edit().putLong("last_reinitialize", jCurrentTimeMillis).commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83849a(C24368hw c24368hw) {
        String strM85354a = c24368hw.m85354a();
        AbstractC24090b.m83716b("receive ack " + strM85354a);
        Map<String, String> mapM85355a = c24368hw.m85355a();
        if (mapM85355a != null) {
            String str = mapM85355a.get("real_source");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            AbstractC24090b.m83716b("receive ack : messageId = " + strM85354a + "  realSource = " + str);
            C24212bv.m84222a(this.f75949a).m84230a(strM85354a, str, Boolean.valueOf(c24368hw.f77342a == 0));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83850a(C24374ib c24374ib) {
        AbstractC24090b.m83710a("receive a message but decrypt failed. report now.");
        C24377ie c24377ie = new C24377ie(c24374ib.m85472a().f77258a, false);
        c24377ie.m85526c(EnumC24361hp.DecryptMessageFail.f77187a);
        c24377ie.m85522b(c24374ib.m85479a());
        c24377ie.m85530d(c24374ib.f77431b);
        HashMap map = new HashMap();
        c24377ie.f77460a = map;
        map.put(com.taobao.accs.common.Constants.SP_KEY_REG_ID, MiPushClient.getRegId(this.f75949a));
        C24129an.m83860a(this.f75949a).m83880a(c24377ie, EnumC24351hf.Notification, false, (C24364hs) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m83851a(C24377ie c24377ie) {
        C24368hw c24368hw = new C24368hw();
        c24368hw.m85363c(EnumC24361hp.CancelPushMessageACK.f77187a);
        c24368hw.m85353a(c24377ie.m85514a());
        c24368hw.m85352a(c24377ie.m85508a());
        c24368hw.m85360b(c24377ie.m85523b());
        c24368hw.m85367e(c24377ie.m85527c());
        c24368hw.m85351a(0L);
        c24368hw.m85365d("success clear push message.");
        C24129an.m83860a(this.f75949a).m83884a(c24368hw, EnumC24351hf.Notification, false, true, null, false, this.f75949a.getPackageName(), C24138b.m83918a(this.f75949a).m83920a(), false);
    }

    /* JADX INFO: renamed from: a */
    public final void m83852a(C24381ii c24381ii, C24374ib c24374ib) {
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        if (c24364hsM85472a != null) {
            c24364hsM85472a = C24474bh.m86176a(c24364hsM85472a.m85263a());
        }
        C24367hv c24367hv = new C24367hv();
        c24367hv.m85324b(c24381ii.m85646b());
        c24367hv.m85318a(c24381ii.m85641a());
        c24367hv.m85317a(c24381ii.m85640a().m85232a());
        if (!TextUtils.isEmpty(c24381ii.m85648c())) {
            c24367hv.m85327c(c24381ii.m85648c());
        }
        if (!TextUtils.isEmpty(c24381ii.m85650d())) {
            c24367hv.m85330d(c24381ii.m85650d());
        }
        c24367hv.m85319a(C24388ip.m85764a(this.f75949a, c24374ib));
        C24129an.m83860a(this.f75949a).m83878a(c24367hv, EnumC24351hf.AckMessage, c24364hsM85472a);
    }

    /* JADX INFO: renamed from: a */
    public final void m83853a(String str, long j, EnumC24141e enumC24141e) {
        EnumC24135at enumC24135atM83977a = C24148l.m83977a(enumC24141e);
        if (enumC24135atM83977a == null) {
            return;
        }
        if (j == 0) {
            synchronized (C24121ae.class) {
                try {
                    if (C24121ae.m83825a(this.f75949a).m83830a(str)) {
                        C24121ae.m83825a(this.f75949a).m83832c(str);
                        if ("syncing".equals(C24121ae.m83825a(this.f75949a).m83827a(enumC24135atM83977a))) {
                            C24121ae.m83825a(this.f75949a).m83828a(enumC24135atM83977a, "synced");
                        }
                    }
                } finally {
                }
            }
            return;
        }
        if (!"syncing".equals(C24121ae.m83825a(this.f75949a).m83827a(enumC24135atM83977a))) {
            C24121ae.m83825a(this.f75949a).m83832c(str);
            return;
        }
        synchronized (C24121ae.class) {
            try {
                if (C24121ae.m83825a(this.f75949a).m83830a(str)) {
                    if (C24121ae.m83825a(this.f75949a).m83826a(str) < 10) {
                        C24121ae.m83825a(this.f75949a).m83831b(str);
                        C24129an.m83860a(this.f75949a).m83885a(str, enumC24135atM83977a, enumC24141e);
                    } else {
                        C24121ae.m83825a(this.f75949a).m83832c(str);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m83854a(C24374ib c24374ib) {
        Map<String, String> mapM85268a = c24374ib.m85472a() == null ? null : c24374ib.m85472a().m85268a();
        if (mapM85268a == null) {
            return false;
        }
        String str = mapM85268a.get("push_server_action");
        return TextUtils.equals(str, "hybrid_message") || TextUtils.equals(str, "platform_message");
    }

    /* JADX INFO: renamed from: b */
    public final void m83855b(C24368hw c24368hw) {
        Context context;
        EnumC24141e enumC24141e;
        AbstractC24090b.m83717c("ASSEMBLE_PUSH : " + c24368hw.toString());
        String strM85354a = c24368hw.m85354a();
        Map<String, String> mapM85355a = c24368hw.m85355a();
        if (mapM85355a != null) {
            String str = mapM85355a.get("RegInfo");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("brand:" + EnumC24122af.FCM.name())) {
                AbstractC24090b.m83710a("ASSEMBLE_PUSH : receive fcm token sync ack");
                context = this.f75949a;
                enumC24141e = EnumC24141e.ASSEMBLE_PUSH_FCM;
            } else {
                if (str.contains("brand:" + EnumC24122af.HUAWEI.name())) {
                    AbstractC24090b.m83710a("ASSEMBLE_PUSH : receive hw token sync ack");
                    context = this.f75949a;
                    enumC24141e = EnumC24141e.ASSEMBLE_PUSH_HUAWEI;
                } else {
                    if (str.contains("brand:" + EnumC24122af.OPPO.name())) {
                        AbstractC24090b.m83710a("ASSEMBLE_PUSH : receive COS token sync ack");
                        context = this.f75949a;
                        enumC24141e = EnumC24141e.ASSEMBLE_PUSH_COS;
                    } else {
                        if (!str.contains("brand:" + EnumC24122af.VIVO.name())) {
                            return;
                        }
                        AbstractC24090b.m83710a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                        context = this.f75949a;
                        enumC24141e = EnumC24141e.ASSEMBLE_PUSH_FTOS;
                    }
                }
            }
            C24145i.m83973b(context, enumC24141e, str);
            m83853a(strM85354a, c24368hw.f77342a, enumC24141e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m83856b(C24374ib c24374ib) {
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        if (c24364hsM85472a != null) {
            c24364hsM85472a = C24474bh.m86176a(c24364hsM85472a.m85263a());
        }
        C24367hv c24367hv = new C24367hv();
        c24367hv.m85324b(c24374ib.m85479a());
        c24367hv.m85318a(c24364hsM85472a.m85267a());
        c24367hv.m85317a(c24364hsM85472a.m85262a());
        if (!TextUtils.isEmpty(c24364hsM85472a.m85277b())) {
            c24367hv.m85327c(c24364hsM85472a.m85277b());
        }
        c24367hv.m85319a(C24388ip.m85764a(this.f75949a, c24374ib));
        C24129an.m83860a(this.f75949a).m83880a(c24367hv, EnumC24351hf.AckMessage, false, c24364hsM85472a);
    }
}
