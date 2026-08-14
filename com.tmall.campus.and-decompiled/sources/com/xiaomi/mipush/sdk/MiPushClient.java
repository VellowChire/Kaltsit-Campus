package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.taobao.android.weex_framework.util.AtomString;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.manager.C24093a;
import com.xiaomi.clientreport.manager.ClientReportClient;
import com.xiaomi.mipush.sdk.MiTinyDataClient;
import com.xiaomi.push.AbstractC24416n;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24188ay;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24252dk;
import com.xiaomi.push.C24253dl;
import com.xiaomi.push.C24275ei;
import com.xiaomi.push.C24276ej;
import com.xiaomi.push.C24277ek;
import com.xiaomi.push.C24318g;
import com.xiaomi.push.C24355hj;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24371hz;
import com.xiaomi.push.C24372i;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24378if;
import com.xiaomi.push.C24382ij;
import com.xiaomi.push.C24384il;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.C24421r;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.EnumC24286ev;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.EnumC24365ht;
import com.xiaomi.push.service.C24457ar;
import com.xiaomi.push.service.C24460au;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MiPushClient {
    public static Context sContext;
    public static long sCurMsgId = System.currentTimeMillis();

    public interface ICallbackResult<R> {
    }

    @Deprecated
    public static abstract class MiPushClientCallback {
        public String category;

        public String getCategory() {
            return this.category;
        }

        public void onCommandResult(String str, long j, String str2, List<String> list) {
        }

        public void onInitializeResult(long j, String str, String str2) {
        }

        public void onReceiveMessage(MiPushMessage miPushMessage) {
        }

        public void onReceiveMessage(String str, String str2, String str3, boolean z) {
        }

        public void onSubscribeResult(long j, String str, String str2) {
        }

        public void onUnsubscribeResult(long j, String str, String str2) {
        }
    }

    public static long accountSetTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("account_" + str, -1L);
    }

    public static synchronized void addAcceptTime(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putString("accept_time", str + SymbolExpUtil.SYMBOL_COMMA + str2);
        C24421r.m85873a(editorEdit);
    }

    public static synchronized void addAccount(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("account_" + str, System.currentTimeMillis()).commit();
    }

    public static synchronized void addAlias(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("alias_" + str, System.currentTimeMillis()).commit();
    }

    public static void addPullNotificationTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_pull_notification", System.currentTimeMillis());
        C24421r.m85873a(editorEdit);
    }

    public static void addRegRequestTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_reg_request", System.currentTimeMillis());
        C24421r.m85873a(editorEdit);
    }

    public static synchronized void addTopic(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("topic_" + str, System.currentTimeMillis()).commit();
    }

    public static long aliasSetTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("alias_" + str, -1L);
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalArgumentException("param " + str + " is not nullable");
    }

    public static void clearExtras(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    public static void clearLocalNotificationType(Context context) {
        C24129an.m83860a(context).m83906e();
    }

    public static void clearNotification(Context context) {
        C24129an.m83860a(context).m83871a(-1);
    }

    public static void clearNotification(Context context, int i) {
        C24129an.m83860a(context).m83871a(i);
    }

    public static void clearNotification(Context context, String str, String str2) {
        C24129an.m83860a(context).m83887a(str, str2);
    }

    public static void disablePush(Context context) {
        C24129an.m83860a(context).m83888a(true);
    }

    public static void enablePush(Context context) {
        C24129an.m83860a(context).m83888a(false);
    }

    public static String getAcceptTime(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getString("accept_time", "00:00-23:59");
    }

    public static List<String> getAllAlias(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("alias_")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllTopic(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("topic_") && !str.contains("**ALL**")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllUserAccount(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("account_")) {
                arrayList.add(str.substring(8));
            }
        }
        return arrayList;
    }

    public static boolean getDefaultSwitch() {
        return C24414l.m85856b();
    }

    public static boolean getOpenFCMPush(Context context) {
        checkNotNull(context, AtomString.ATOM_EXT_context);
        return C24142f.m83957a(context).m83966b(EnumC24141e.ASSEMBLE_PUSH_FCM);
    }

    public static boolean getOpenHmsPush(Context context) {
        checkNotNull(context, AtomString.ATOM_EXT_context);
        return C24142f.m83957a(context).m83966b(EnumC24141e.ASSEMBLE_PUSH_HUAWEI);
    }

    public static boolean getOpenOPPOPush(Context context) {
        checkNotNull(context, AtomString.ATOM_EXT_context);
        return C24142f.m83957a(context).m83966b(EnumC24141e.ASSEMBLE_PUSH_COS);
    }

    public static boolean getOpenVIVOPush(Context context) {
        return C24142f.m83957a(context).m83966b(EnumC24141e.ASSEMBLE_PUSH_FTOS);
    }

    public static String getRegId(Context context) {
        if (C24138b.m83918a(context).m83935c()) {
            return C24138b.m83918a(context).m83933c();
        }
        return null;
    }

    public static void initEventPerfLogic(final Context context) {
        C24277ek.m84711a(new C24277ek.a() { // from class: com.xiaomi.mipush.sdk.MiPushClient.5
            @Override // com.xiaomi.push.C24277ek.a
            public void uploader(Context context2, C24355hj c24355hj) {
                MiTinyDataClient.upload(context2, c24355hj);
            }
        });
        Config configM84699a = C24277ek.m84699a(context);
        C24093a.m83721a(context).m83736a("3_8_6");
        ClientReportClient.init(context, configM84699a, new C24275ei(context), new C24276ej(context));
        C24116a.m83824a(context);
        C24155s.m83993a(context, configM84699a);
        C24457ar.m86099a(context).m86105a(new C24457ar.a(100, "perf event job update") { // from class: com.xiaomi.mipush.sdk.MiPushClient.6
            @Override // com.xiaomi.push.service.C24457ar.a
            public void onCallback() {
                C24277ek.m84707a(context);
            }
        });
    }

    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback, String str3, ICallbackResult iCallbackResult) {
        try {
            AbstractC24090b.m83707a(context.getApplicationContext());
            AbstractC24090b.m83719e("sdk_version = 3_8_6");
            if (miPushClientCallback != null) {
                PushMessageHandler.m83815a(miPushClientCallback);
            }
            if (iCallbackResult != null) {
                PushMessageHandler.m83814a(iCallbackResult);
            }
            if (C24526t.m86357a(sContext)) {
                C24157u.m83995a(sContext);
            }
            boolean z = C24138b.m83918a(sContext).m83919a() != Constants.m83777a();
            if (!z && !shouldSendRegRequest(sContext)) {
                C24129an.m83860a(sContext).m83870a();
                AbstractC24090b.m83710a("Could not send  register message within 5s repeatly .");
                return;
            }
            if (z || !C24138b.m83918a(sContext).m83928a(str, str2) || C24138b.m83918a(sContext).m83940f()) {
                String strM84193a = C24204bn.m84193a(6);
                C24138b.m83918a(sContext).m83921a();
                C24138b.m83918a(sContext).m83922a(Constants.m83777a());
                C24138b.m83918a(sContext).m83925a(str, str2, strM84193a);
                MiTinyDataClient.C24114a.m83787a().m83793b("com.xiaomi.xmpushsdk.tinydataPending.appId");
                clearExtras(sContext);
                clearNotification(context);
                C24378if c24378if = new C24378if();
                c24378if.m85549a(C24460au.m86117a());
                c24378if.m85556b(str);
                c24378if.m85568e(str2);
                c24378if.m85565d(sContext.getPackageName());
                c24378if.m85571f(strM84193a);
                Context context2 = sContext;
                c24378if.m85561c(C24318g.m84966a(context2, context2.getPackageName()));
                Context context3 = sContext;
                c24378if.m85555b(C24318g.m84959a(context3, context3.getPackageName()));
                c24378if.m85577h("3_8_6");
                c24378if.m85547a(30806);
                c24378if.m85548a(EnumC24365ht.Init);
                if (!TextUtils.isEmpty(str3)) {
                    c24378if.m85574g(str3);
                }
                if (!C24414l.m85860d()) {
                    String strM85442g = C24372i.m85442g(sContext);
                    if (!TextUtils.isEmpty(strM85442g)) {
                        c24378if.m85580i(C24204bn.m84194a(strM85442g) + SymbolExpUtil.SYMBOL_COMMA + C24372i.m85445j(sContext));
                    }
                }
                int iM85414a = C24372i.m85414a();
                if (iM85414a >= 0) {
                    c24378if.m85560c(iM85414a);
                }
                C24129an.m83860a(sContext).m83876a(c24378if, z);
                sContext.getSharedPreferences("mipush_extra", 4).getBoolean("mipush_registed", true);
            } else {
                if (1 == PushMessageHelper.getPushMode(sContext)) {
                    checkNotNull(miPushClientCallback, "callback");
                    miPushClientCallback.onInitializeResult(0L, null, C24138b.m83918a(sContext).m83933c());
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(C24138b.m83918a(sContext).m83933c());
                    PushMessageHelper.sendCommandMessageBroadcast(sContext, PushMessageHelper.generateCommandMessage(EnumC24286ev.COMMAND_REGISTER.f76528a, arrayList, 0L, null, null));
                }
                C24129an.m83860a(sContext).m83870a();
                if (C24138b.m83918a(sContext).m83927a()) {
                    C24377ie c24377ie = new C24377ie();
                    c24377ie.m85522b(C24138b.m83918a(sContext).m83920a());
                    c24377ie.m85526c(EnumC24361hp.ClientInfoUpdate.f77187a);
                    c24377ie.m85509a(C24460au.m86117a());
                    HashMap map = new HashMap();
                    c24377ie.f77460a = map;
                    Context context4 = sContext;
                    map.put("app_version", C24318g.m84966a(context4, context4.getPackageName()));
                    Map<String, String> map2 = c24377ie.f77460a;
                    Context context5 = sContext;
                    map2.put("app_version_code", Integer.toString(C24318g.m84959a(context5, context5.getPackageName())));
                    c24377ie.f77460a.put("push_sdk_vn", "3_8_6");
                    c24377ie.f77460a.put("push_sdk_vc", Integer.toString(30806));
                    C24372i.m85422a(sContext, c24377ie.f77460a);
                    String strM83938e = C24138b.m83918a(sContext).m83938e();
                    if (!TextUtils.isEmpty(strM83938e)) {
                        c24377ie.f77460a.put("deviceid", strM83938e);
                    }
                    C24129an.m83860a(sContext).m83880a(c24377ie, EnumC24351hf.Notification, false, (C24364hs) null);
                }
                if (!AbstractC24416n.m85865a(sContext, "update_devId", false)) {
                    updateImeiOrOaid();
                    AbstractC24416n.m85863a(sContext, "update_devId", true);
                }
                String strM85434c = C24372i.m85434c(sContext);
                if (!TextUtils.isEmpty(strM85434c)) {
                    C24371hz c24371hz = new C24371hz();
                    c24371hz.m85389a(C24460au.m86117a());
                    c24371hz.m85397b(str);
                    c24371hz.m85400c(EnumC24286ev.COMMAND_CHK_VDEVID.f76528a);
                    ArrayList arrayList2 = new ArrayList();
                    String strM85428b = C24372i.m85428b(sContext);
                    if (!TextUtils.isEmpty(strM85428b)) {
                        arrayList2.add(strM85428b);
                    }
                    if (strM85434c == null) {
                        strM85434c = "";
                    }
                    arrayList2.add(strM85434c);
                    String str4 = Build.MODEL;
                    if (str4 == null) {
                        str4 = "";
                    }
                    arrayList2.add(str4);
                    String str5 = Build.BOARD;
                    arrayList2.add(str5 != null ? str5 : "");
                    c24371hz.m85390a(arrayList2);
                    C24129an.m83860a(sContext).m83880a(c24371hz, EnumC24351hf.Command, false, (C24364hs) null);
                }
                if (shouldUseMIUIPush(sContext) && shouldPullNotification(sContext)) {
                    C24377ie c24377ie2 = new C24377ie();
                    c24377ie2.m85522b(C24138b.m83918a(sContext).m83920a());
                    c24377ie2.m85526c(EnumC24361hp.PullOfflineMessage.f77187a);
                    c24377ie2.m85509a(C24460au.m86117a());
                    c24377ie2.m85512a(false);
                    C24129an.m83860a(sContext).m83881a(c24377ie2, EnumC24351hf.Notification, false, (C24364hs) null, false);
                    addPullNotificationTime(sContext);
                }
            }
            addRegRequestTime(sContext);
            scheduleOcVersionCheckJob();
            scheduleDataCollectionJobs(sContext);
            initEventPerfLogic(sContext);
            C24136au.m83911a(sContext);
            if (!sContext.getPackageName().equals("com.xiaomi.xmsf")) {
                if (Logger.getUserLogger() != null) {
                    Logger.setLogger(sContext, Logger.getUserLogger());
                }
                AbstractC24090b.m83703a(2);
            }
            operateSyncAction(context);
        } catch (Throwable th) {
            AbstractC24090b.m83713a(th);
        }
    }

    public static void operateSyncAction(Context context) {
        if ("syncing".equals(C24121ae.m83825a(sContext).m83827a(EnumC24135at.DISABLE_PUSH))) {
            disablePush(sContext);
        }
        if ("syncing".equals(C24121ae.m83825a(sContext).m83827a(EnumC24135at.ENABLE_PUSH))) {
            enablePush(sContext);
        }
        if ("syncing".equals(C24121ae.m83825a(sContext).m83827a(EnumC24135at.UPLOAD_HUAWEI_TOKEN))) {
            syncAssemblePushToken(sContext);
        }
        if ("syncing".equals(C24121ae.m83825a(sContext).m83827a(EnumC24135at.UPLOAD_FCM_TOKEN))) {
            syncAssembleFCMPushToken(sContext);
        }
        if ("syncing".equals(C24121ae.m83825a(sContext).m83827a(EnumC24135at.UPLOAD_COS_TOKEN))) {
            syncAssembleCOSPushToken(context);
        }
        if ("syncing".equals(C24121ae.m83825a(sContext).m83827a(EnumC24135at.UPLOAD_FTOS_TOKEN))) {
            syncAssembleFTOSPushToken(context);
        }
    }

    public static void reInitialize(Context context, EnumC24365ht enumC24365ht) {
        AbstractC24090b.m83719e("re-register reason: " + enumC24365ht);
        String strM84193a = C24204bn.m84193a(6);
        String strM83920a = C24138b.m83918a(context).m83920a();
        String strM83929b = C24138b.m83918a(context).m83929b();
        C24138b.m83918a(context).m83921a();
        clearNotification(context);
        C24138b.m83918a(context).m83922a(Constants.m83777a());
        C24138b.m83918a(context).m83925a(strM83920a, strM83929b, strM84193a);
        C24378if c24378if = new C24378if();
        c24378if.m85549a(C24460au.m86117a());
        c24378if.m85556b(strM83920a);
        c24378if.m85568e(strM83929b);
        c24378if.m85571f(strM84193a);
        c24378if.m85565d(context.getPackageName());
        c24378if.m85561c(C24318g.m84966a(context, context.getPackageName()));
        c24378if.m85555b(C24318g.m84959a(context, context.getPackageName()));
        c24378if.m85577h("3_8_6");
        c24378if.m85547a(30806);
        c24378if.m85548a(enumC24365ht);
        int iM85414a = C24372i.m85414a();
        if (iM85414a >= 0) {
            c24378if.m85560c(iM85414a);
        }
        C24129an.m83860a(context).m83876a(c24378if, false);
    }

    public static void registerNetworkReceiver(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            context.getApplicationContext().registerReceiver(new NetworkStatusReceiver(null), intentFilter);
        } catch (Throwable th) {
            AbstractC24090b.m83713a(th);
        }
    }

    public static void registerPush(Context context, String str, String str2) {
        registerPush(context, str, str2, new PushConfiguration());
    }

    public static void registerPush(Context context, String str, String str2, PushConfiguration pushConfiguration) {
        registerPush(context, str, str2, pushConfiguration, null, null);
    }

    public static void registerPush(Context context, final String str, final String str2, PushConfiguration pushConfiguration, final String str3, final ICallbackResult iCallbackResult) {
        checkNotNull(context, AtomString.ATOM_EXT_context);
        checkNotNull(str, "appID");
        checkNotNull(str2, "appToken");
        Context applicationContext = context.getApplicationContext();
        sContext = applicationContext;
        if (applicationContext == null) {
            sContext = context;
        }
        Context context2 = sContext;
        C24526t.m86355a(context2);
        if (!NetworkStatusReceiver.m86331a()) {
            registerNetworkReceiver(sContext);
        }
        C24142f.m83957a(sContext).m83962a(pushConfiguration);
        C24173aj.m84029a(context2).m84034a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.1
            @Override // java.lang.Runnable
            public void run() {
                MiPushClient.initialize(MiPushClient.sContext, str, str2, null, str3, iCallbackResult);
            }
        });
    }

    public static synchronized void removeAcceptTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.remove("accept_time");
        C24421r.m85873a(editorEdit);
    }

    public static synchronized void removeAccount(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("account_" + str).commit();
    }

    public static synchronized void removeAlias(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("alias_" + str).commit();
    }

    public static synchronized void removeAllAccounts(Context context) {
        Iterator<String> it = getAllUserAccount(context).iterator();
        while (it.hasNext()) {
            removeAccount(context, it.next());
        }
    }

    public static synchronized void removeAllAliases(Context context) {
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            removeAlias(context, it.next());
        }
    }

    public static synchronized void removeAllTopics(Context context) {
        Iterator<String> it = getAllTopic(context).iterator();
        while (it.hasNext()) {
            removeTopic(context, it.next());
        }
    }

    public static synchronized void removeTopic(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("topic_" + str).commit();
    }

    public static void reportIgnoreRegMessageClicked(Context context, String str, C24364hs c24364hs, String str2, String str3) {
        C24377ie c24377ie = new C24377ie();
        if (TextUtils.isEmpty(str3)) {
            AbstractC24090b.m83718d("do not report clicked message");
            return;
        }
        c24377ie.m85522b(str3);
        c24377ie.m85526c("bar:click");
        c24377ie.m85509a(str);
        c24377ie.m85512a(false);
        C24129an.m83860a(context).m83883a(c24377ie, EnumC24351hf.Notification, false, true, c24364hs, true, str2, str3);
    }

    public static void reportMessageClicked(Context context, String str, C24364hs c24364hs, String str2) {
        C24377ie c24377ie = new C24377ie();
        if (TextUtils.isEmpty(str2)) {
            if (!C24138b.m83918a(context).m83932b()) {
                AbstractC24090b.m83718d("do not report clicked message");
                return;
            }
            str2 = C24138b.m83918a(context).m83920a();
        }
        c24377ie.m85522b(str2);
        c24377ie.m85526c("bar:click");
        c24377ie.m85509a(str);
        c24377ie.m85512a(false);
        C24129an.m83860a(context).m83880a(c24377ie, EnumC24351hf.Notification, false, c24364hs);
    }

    public static void scheduleDataCollectionJobs(Context context) {
        if (C24457ar.m86099a(sContext).m86107a(EnumC24356hk.DataCollectionSwitch.m85185a(), getDefaultSwitch())) {
            C24252dk.m84430a().m84432a(new C24154r(context));
            C24173aj.m84029a(sContext).m84035a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.2
                @Override // java.lang.Runnable
                public void run() {
                    C24253dl.m84433a(MiPushClient.sContext);
                }
            }, 10);
        }
    }

    public static void scheduleOcVersionCheckJob() {
        C24173aj.m84029a(sContext).m84038a(new C24120ad(sContext), C24457ar.m86099a(sContext).m86100a(EnumC24356hk.OcVersionCheckFrequency.m85185a(), 86400), 5);
    }

    public static void setAlias(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setCommand(context, EnumC24286ev.COMMAND_SET_ALIAS.f76528a, str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (1 == com.xiaomi.mipush.sdk.PushMessageHelper.getPushMode(r11)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        com.xiaomi.mipush.sdk.PushMessageHandler.m83813a(r11, r14, r12, 0, null, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        com.xiaomi.mipush.sdk.PushMessageHelper.sendCommandMessageBroadcast(r11, com.xiaomi.mipush.sdk.PushMessageHelper.generateCommandMessage(r0.f76528a, r6, 0, null, r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a7, code lost:
    
        if (1 == com.xiaomi.mipush.sdk.PushMessageHelper.getPushMode(r11)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void setCommand(Context context, String str, String str2, String str3) {
        StringBuilder sb;
        String str4;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        EnumC24286ev enumC24286ev = EnumC24286ev.COMMAND_SET_ALIAS;
        if (!enumC24286ev.f76528a.equalsIgnoreCase(str) || Math.abs(System.currentTimeMillis() - aliasSetTime(context, str2)) >= 86400000) {
            if (!EnumC24286ev.COMMAND_UNSET_ALIAS.f76528a.equalsIgnoreCase(str) || aliasSetTime(context, str2) >= 0) {
                enumC24286ev = EnumC24286ev.COMMAND_SET_ACCOUNT;
                if (!enumC24286ev.f76528a.equalsIgnoreCase(str) || Math.abs(System.currentTimeMillis() - accountSetTime(context, str2)) >= C12930bg.f54279s) {
                    if (!EnumC24286ev.COMMAND_UNSET_ACCOUNT.f76528a.equalsIgnoreCase(str) || accountSetTime(context, str2) >= 0) {
                        setCommand(context, str, (ArrayList<String>) arrayList, str3);
                        return;
                    } else {
                        sb = new StringBuilder();
                        str4 = "Don't cancel account for ";
                    }
                }
            } else {
                sb = new StringBuilder();
                str4 = "Don't cancel alias for ";
            }
            sb.append(str4);
            sb.append(C24204bn.m84195a(arrayList.toString(), 3));
            sb.append(" is unseted");
            AbstractC24090b.m83710a(sb.toString());
        }
    }

    public static void setCommand(Context context, String str, ArrayList<String> arrayList, String str2) {
        if (TextUtils.isEmpty(C24138b.m83918a(context).m83920a())) {
            return;
        }
        C24371hz c24371hz = new C24371hz();
        String strM86117a = C24460au.m86117a();
        c24371hz.m85389a(strM86117a);
        c24371hz.m85397b(C24138b.m83918a(context).m83920a());
        c24371hz.m85400c(str);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            c24371hz.m85393a(it.next());
        }
        c24371hz.m85405e(str2);
        c24371hz.m85403d(context.getPackageName());
        AbstractC24090b.m83719e("cmd:" + str + ", " + strM86117a);
        C24129an.m83860a(context).m83878a(c24371hz, EnumC24351hf.Command, (C24364hs) null);
    }

    public static void setUserAccount(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setCommand(context, EnumC24286ev.COMMAND_SET_ACCOUNT.f76528a, str, str2);
    }

    public static boolean shouldPullNotification(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification", -1L)) > 300000;
    }

    public static boolean shouldSendRegRequest(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_reg_request", -1L)) > 5000;
    }

    public static boolean shouldUseMIUIPush(Context context) {
        return C24129an.m83860a(context).m83890a();
    }

    public static void subscribe(Context context, String str, String str2) {
        if (TextUtils.isEmpty(C24138b.m83918a(context).m83920a()) || TextUtils.isEmpty(str)) {
            return;
        }
        if (Math.abs(System.currentTimeMillis() - topicSubscribedTime(context, str)) <= 86400000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.m83812a(context, str2, 0L, null, str);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(EnumC24286ev.COMMAND_SUBSCRIBE_TOPIC.f76528a, arrayList, 0L, null, null));
            return;
        }
        C24382ij c24382ij = new C24382ij();
        String strM86117a = C24460au.m86117a();
        c24382ij.m85663a(strM86117a);
        c24382ij.m85667b(C24138b.m83918a(context).m83920a());
        c24382ij.m85669c(str);
        c24382ij.m85671d(context.getPackageName());
        c24382ij.m85673e(str2);
        AbstractC24090b.m83719e("cmd:" + EnumC24286ev.COMMAND_SUBSCRIBE_TOPIC + ", " + strM86117a);
        C24129an.m83860a(context).m83878a(c24382ij, EnumC24351hf.Subscription, (C24364hs) null);
    }

    public static void syncAssembleCOSPushToken(Context context) {
        C24129an.m83860a(context).m83885a((String) null, EnumC24135at.UPLOAD_COS_TOKEN, EnumC24141e.ASSEMBLE_PUSH_COS);
    }

    public static void syncAssembleFCMPushToken(Context context) {
        C24129an.m83860a(context).m83885a((String) null, EnumC24135at.UPLOAD_FCM_TOKEN, EnumC24141e.ASSEMBLE_PUSH_FCM);
    }

    public static void syncAssembleFTOSPushToken(Context context) {
        C24129an.m83860a(context).m83885a((String) null, EnumC24135at.UPLOAD_FTOS_TOKEN, EnumC24141e.ASSEMBLE_PUSH_FTOS);
    }

    public static void syncAssemblePushToken(Context context) {
        C24129an.m83860a(context).m83885a((String) null, EnumC24135at.UPLOAD_HUAWEI_TOKEN, EnumC24141e.ASSEMBLE_PUSH_HUAWEI);
    }

    public static long topicSubscribedTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("topic_" + str, -1L);
    }

    public static void unregisterPush(Context context) {
        C24145i.m83974c(context);
        C24457ar.m86099a(context).m86103a();
        if (C24138b.m83918a(context).m83932b()) {
            C24384il c24384il = new C24384il();
            c24384il.m85695a(C24460au.m86117a());
            c24384il.m85700b(C24138b.m83918a(context).m83920a());
            c24384il.m85703c(C24138b.m83918a(context).m83933c());
            c24384il.m85707e(C24138b.m83918a(context).m83929b());
            c24384il.m85705d(context.getPackageName());
            C24129an.m83860a(context).m83877a(c24384il);
            PushMessageHandler.m83804a();
            PushMessageHandler.m83817b();
            C24138b.m83918a(context).m83930b();
            clearLocalNotificationType(context);
            clearNotification(context);
            clearExtras(context);
        }
    }

    public static void updateImeiOrOaid() {
        new Thread(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.3
            @Override // java.lang.Runnable
            public void run() {
                if (C24414l.m85860d()) {
                    return;
                }
                if (C24372i.m85441f(MiPushClient.sContext) != null || C24188ay.m84091a(MiPushClient.sContext).mo84068a()) {
                    C24377ie c24377ie = new C24377ie();
                    c24377ie.m85522b(C24138b.m83918a(MiPushClient.sContext).m83920a());
                    c24377ie.m85526c(EnumC24361hp.ClientInfoUpdate.f77187a);
                    c24377ie.m85509a(C24460au.m86117a());
                    c24377ie.m85511a(new HashMap());
                    String strM85441f = C24372i.m85441f(MiPushClient.sContext);
                    String str = "";
                    if (!TextUtils.isEmpty(strM85441f)) {
                        str = "" + C24204bn.m84194a(strM85441f);
                    }
                    String strM85443h = C24372i.m85443h(MiPushClient.sContext);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM85443h)) {
                        str = str + SymbolExpUtil.SYMBOL_COMMA + strM85443h;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        c24377ie.m85515a().put("imei_md5", str);
                    }
                    C24188ay.m84091a(MiPushClient.sContext).m84093a(c24377ie.m85515a());
                    C24372i.m85422a(MiPushClient.sContext, c24377ie.f77460a);
                    int iM85414a = C24372i.m85414a();
                    if (iM85414a >= 0) {
                        c24377ie.m85515a().put("space_id", Integer.toString(iM85414a));
                    }
                    C24129an.m83860a(MiPushClient.sContext).m83880a(c24377ie, EnumC24351hf.Notification, false, (C24364hs) null);
                }
            }
        }).start();
    }
}
