package com.kwad.sdk.commercial;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.anythink.core.common.p119f.C4582g;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.commercial.model.HybridLoadMsg;
import com.kwad.sdk.commercial.model.WebViewCommercialMsg;
import com.kwad.sdk.commercial.model.WebViewLoadMsg;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.commercial.p1090c.C14473b;
import com.kwad.sdk.commercial.p1090c.C14474c;
import com.kwad.sdk.commercial.p1094g.C14490a;
import com.kwad.sdk.core.network.C15089i;
import com.kwad.sdk.core.network.C15094j;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15600bz;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.p1171b.C15573a;
import com.kwai.adclient.kscommerciallogger.C15669a;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;
import com.kwai.adclient.kscommerciallogger.model.C15674b;
import com.kwai.adclient.kscommerciallogger.model.C15675c;
import com.kwai.adclient.kscommerciallogger.model.C15676d;
import com.kwai.adclient.kscommerciallogger.p1174a.InterfaceC15671b;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14471c {
    private static final AtomicBoolean aJA = new AtomicBoolean();
    private static final AtomicBoolean aJB = new AtomicBoolean();
    private static boolean aJC = false;
    private static volatile boolean aJD = false;
    private static List<C14480d> aJE = null;
    private static a aJF = null;
    private static Map<String, C14474c> aJG = null;
    private static Map<String, C14465a> aJH = null;
    private static float aJu = -1.0f;
    private static float aJv = -1.0f;
    private static float aJw = -1.0f;
    private static float aJx = -1.0f;
    private static float aJy = -1.0f;
    private static float aJz = -1.0f;

    /* JADX INFO: renamed from: com.kwad.sdk.commercial.c$a */
    public interface a {
        @WorkerThread
        /* JADX INFO: renamed from: GX */
        boolean mo66834GX();

        @WorkerThread
        /* JADX INFO: renamed from: GY */
        boolean mo66835GY();

        @WorkerThread
        /* JADX INFO: renamed from: GZ */
        JSONObject mo66836GZ();

        @WorkerThread
        /* JADX INFO: renamed from: Ha */
        JSONObject mo66837Ha();

        /* JADX INFO: renamed from: Hb */
        String mo66838Hb();

        @WorkerThread
        /* JADX INFO: renamed from: j */
        void mo66839j(String str, String str2, boolean z);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m66776a(final a aVar, final boolean z) {
        if (aJC) {
            return;
        }
        aJC = true;
        aJF = aVar;
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    C14471c.m66785b(aVar, z);
                    C14471c.m66766Ii();
                    C14471c.m66767Ij();
                    C14471c.aJA.set(true);
                    C14471c.m66819pg();
                } catch (Throwable th) {
                    C14471c.aJB.set(true);
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ii */
    public static void m66766Ii() {
        try {
            aJG = new HashMap();
            JSONObject jSONObjectMo66836GZ = aJF.mo66836GZ();
            if (jSONObjectMo66836GZ == null) {
                return;
            }
            Iterator<String> itKeys = jSONObjectMo66836GZ.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObjectMo66836GZ.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    m66781a(next, jSONObjectOptJSONObject.optJSONArray("ratio"));
                    m66793b(next, jSONObjectOptJSONObject.optJSONArray("ratioApmRL"));
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ij */
    public static void m66767Ij() {
        try {
            aJH = new HashMap();
            JSONObject jSONObjectMo66837Ha = aJF.mo66837Ha();
            if (jSONObjectMo66837Ha == null) {
                return;
            }
            Iterator<String> itKeys = jSONObjectMo66837Ha.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObjectMo66837Ha.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    C14465a c14465a = new C14465a();
                    c14465a.parseJson(jSONObjectOptJSONObject);
                    aJH.put(next, c14465a);
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m66781a(String str, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof String) {
                        C14474c c14474c = new C14474c();
                        String strM66773a = m66773a(c14474c, (String) obj);
                        C14474c c14474c2 = aJG.get(strM66773a);
                        if (c14474c2 != null) {
                            c14474c2.aKm = true;
                            c14474c2.aJV = Double.parseDouble(str);
                        } else {
                            c14474c.aKm = true;
                            c14474c.aJV = Double.parseDouble(str);
                            aJG.put(strM66773a, c14474c);
                        }
                    }
                }
            } catch (JSONException e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m66793b(String str, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof String) {
                        C14474c c14474c = new C14474c();
                        String strM66773a = m66773a(c14474c, (String) obj);
                        C14474c c14474c2 = aJG.get(strM66773a);
                        if (c14474c2 != null) {
                            c14474c2.aKn = true;
                            c14474c2.aKj = Double.parseDouble(str);
                        } else {
                            c14474c.aKn = true;
                            c14474c.aKj = Double.parseDouble(str);
                            aJG.put(strM66773a, c14474c);
                        }
                    }
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m66773a(C14473b c14473b, String str) {
        try {
            int iLastIndexOf = str.lastIndexOf(95);
            int length = str.length() - 1;
            if (str.charAt(length) >= '0' && str.charAt(length) <= '9' && iLastIndexOf != -1) {
                c14473b.aKk = str.substring(iLastIndexOf + 1);
                return str.substring(0, iLastIndexOf);
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static C14473b m66772a(C14480d c14480d) {
        double d;
        double d2;
        Map<String, C14465a> map;
        C14474c c14474c;
        C14474c c14474c2;
        C14473b c14473b = new C14473b();
        try {
            Boolean bool = C14250a.f59543pe;
            if (bool.booleanValue()) {
                c14473b.aJV = c14480d.aJN;
            } else {
                c14473b.aJV = c14480d.aJM;
            }
            c14473b.aKj = c14480d.aJO;
            if (!aJG.containsKey(c14480d.eventId) || (c14474c2 = aJG.get(c14480d.eventId)) == null) {
                d = -1.0d;
                d2 = -1.0d;
            } else {
                d = c14474c2.aKm ? c14474c2.aJV : -1.0d;
                d2 = c14474c2.aKn ? c14474c2.aKj : -1.0d;
                if (!TextUtils.isEmpty(c14474c2.aKk)) {
                    c14473b.aKk = c14474c2.aKk;
                }
            }
            if (TextUtils.isEmpty(c14480d.primaryKey) && bool.booleanValue()) {
                throw new Exception("primaryKey为空");
            }
            String str = c14480d.eventId;
            if (!TextUtils.isEmpty(c14480d.primaryKey)) {
                String str2 = c14480d.msg.has(c14480d.primaryKey) ? str + "_" + c14480d.msg.opt(c14480d.primaryKey) : str + "_" + c14480d.primaryKey;
                if (aJG.containsKey(str2) && (c14474c = aJG.get(str2)) != null) {
                    if (c14474c.aKm) {
                        d = c14474c.aJV;
                    }
                    if (c14474c.aKn) {
                        d2 = c14474c.aKj;
                    }
                    if (!TextUtils.isEmpty(c14474c.aKk)) {
                        c14473b.aKk = c14474c.aKk;
                    }
                }
            }
            map = aJH;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        if (map != null && map.containsKey(c14480d.eventId)) {
            C14994c.m68247d("KCLRefineReport", "命中精细化采样配置 " + c14480d.eventId);
            C14465a c14465a = aJH.get(c14480d.eventId);
            if (c14465a != null && c14465a.aJs > 0.0d) {
                String str3 = c14465a.minVersion;
                c14473b.aKk = str3;
                if (C15600bz.m71285aE(BuildConfig.VERSION_NAME, str3)) {
                    d = c14465a.aJs;
                }
                C14994c.m68247d("KCLRefineReport", "默认采样率： " + c14465a.aJs + "  minVersion: " + c14465a.minVersion);
                List<C14487f> list = c14465a.aJt;
                if (list != null) {
                    for (C14487f c14487f : list) {
                        if (c14487f != null && c14487f.m66928e(c14480d)) {
                            d = c14487f.aJV;
                            d2 = c14487f.aJW;
                            c14473b.aKk = c14487f.minVersion;
                            c14473b.aKl = C15600bz.m71285aE(c14487f.maxVersion, "0") ? c14487f.maxVersion : null;
                            c14473b.aJX = c14487f.aJX;
                            C14994c.m68247d("KCLRefineReport", "命中精细化采样规则: for msg " + c14480d.msg + " minVersion: " + c14487f.minVersion + " maxVersion: " + c14487f.maxVersion + " deviceMode: " + c14487f.aJX + " ratio: " + c14487f.aJV + " convert: " + c14487f.aJW);
                        }
                    }
                    d2 = -1.0d;
                } else {
                    d2 = -1.0d;
                }
                return c14473b;
            }
        }
        if (d != -1.0d) {
            c14473b.aJV = d;
        }
        if (d2 != -1.0d) {
            c14473b.aKj = d2;
        } else {
            c14473b.aKj = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70142FU();
        }
        c14480d.aJM = c14473b.aJV;
        c14480d.aJO = c14473b.aKj;
        return c14473b;
    }

    /* JADX INFO: renamed from: b */
    private static void m66786b(C14480d c14480d) {
        C15675c.a aVarM71619Yp;
        if (aJD) {
            C14473b c14473bM66772a = m66772a(c14480d);
            if (aJu == -1.0f) {
                aJu = new Random().nextFloat();
            }
            if (aJx == -1.0f) {
                aJx = new Random().nextFloat();
            }
            if (aJF.mo66835GY() || !m66784a(c14473bM66772a)) {
                try {
                    if (ILoggerReporter.Category.ERROR_LOG.equals(m66774a(c14480d.category, c14480d))) {
                        aVarM71619Yp = C15675c.a.m71618Yo();
                    } else {
                        aVarM71619Yp = C15675c.a.m71619Yp();
                    }
                    C15669a.m71603Yf().m71608a(aVarM71619Yp.m71632c(c14480d.aJP).m71630b(c14480d.aJQ).m71633iK(TextUtils.isEmpty(c14480d.tag) ? c14480d.eventId : c14480d.tag).m71631b(c14480d.aJR).m71634iL(c14480d.eventId).m71628B(m66775a(c14480d.msg, c14473bM66772a)).m71629Yq());
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m66784a(C14473b c14473b) {
        if (!C15600bz.m71285aE(BuildConfig.VERSION_NAME, c14473b.aKk)) {
            return false;
        }
        if (aJw == -1.0f) {
            aJw = new Random().nextFloat();
        }
        if (aJz == -1.0f) {
            aJz = new Random().nextFloat();
        }
        aJy = new Random().nextFloat();
        float fNextFloat = new Random().nextFloat();
        aJv = fNextFloat;
        if (c14473b.aJX == 0) {
            aJu = fNextFloat;
            aJx = aJy;
        } else {
            aJu = aJw;
            aJx = aJy;
        }
        C14994c.m68247d("KCLRefineReport", " 随机数采样率： " + aJv + " 设备随机采样率：" + aJw + " 随机离线转实时采样率： " + aJy + " 设备随机离线转实时采样率： " + aJz + " 当前采用的采样率： " + aJu + " 采用离线转实时采样率： " + aJx + " 客户端埋点采样率： " + c14473b.aJV);
        return ((double) aJu) > c14473b.aJV;
    }

    /* JADX INFO: renamed from: c */
    private static void m66797c(C14480d c14480d) {
        if (aJE == null) {
            aJE = new CopyOnWriteArrayList();
        }
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (aJE.size() < (interfaceC15530h != null ? interfaceC15530h.mo70160Gm() : 500)) {
            aJE.add(c14480d);
        }
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m66800d(C14480d c14480d) {
        try {
            if (C14250a.f59543pe.booleanValue()) {
                if (c14480d.category.equals(ILoggerReporter.Category.ERROR_LOG)) {
                    C14994c.m68249e("KCLogReporter", "reportItem: " + c14480d);
                } else {
                    C14994c.m68247d("KCLogReporter", "reportItem: " + c14480d);
                }
            }
            if (!aJA.get()) {
                if (!aJB.get()) {
                    m66797c(c14480d);
                }
            } else {
                m66786b(c14480d);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m66785b(final a aVar, boolean z) {
        boolean zMo66834GX = aVar.mo66834GX();
        aJD = zMo66834GX;
        if (zMo66834GX) {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "publish_type", 0);
            C15548ac.putValue(jSONObject, "plug_sdk", z ? 1 : 0);
            C15669a c15669aM71603Yf = C15669a.m71603Yf();
            C14468b c14468b = new C14468b();
            InterfaceC15671b interfaceC15671b = new InterfaceC15671b() { // from class: com.kwad.sdk.commercial.c.3
                @Override // com.kwai.adclient.kscommerciallogger.p1174a.InterfaceC15671b
                /* JADX INFO: renamed from: O */
                public final void mo66833O(@NonNull String str, @NonNull String str2) {
                    m66832P(str, str2);
                }

                /* JADX INFO: renamed from: P */
                private void m66832P(String str, String str2) {
                    aVar.mo66839j(str, str2, false);
                }
            };
            Boolean bool = C14250a.f59543pe;
            c15669aM71603Yf.m71607a(c14468b, interfaceC15671b, jSONObject, bool.booleanValue(), bool.booleanValue());
            C14490a.m66943Iv().m66944dC(aVar.mo66838Hb());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: pg */
    public static synchronized void m66819pg() {
        try {
            List<C14480d> list = aJE;
            if (list == null) {
                return;
            }
            Iterator<C14480d> it = list.iterator();
            while (it.hasNext()) {
                m66786b(it.next());
            }
            aJE.clear();
            aJE = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m66774a(String str, C14480d c14480d) {
        return (!str.equals(ILoggerReporter.Category.APM_LOG) || ((double) aJx) >= c14480d.aJO) ? str : ILoggerReporter.Category.ERROR_LOG;
    }

    /* JADX INFO: renamed from: a */
    public static void m66780a(String str, C15676d c15676d, AbstractC14472a abstractC14472a) {
        String str2;
        try {
            if (ILoggerReporter.Category.ERROR_LOG.equals(str)) {
                str2 = "ad_sdk_init_error_performance";
            } else {
                str2 = "ad_sdk_init_performance";
            }
            m66800d(C14480d.m66884In().m66890do(str).m66892g(0.001d).m66886Q(str2, "init_status").m66889b(BusinessType.AD_SDK_INIT).m66885A(abstractC14472a).m66888a(c15676d));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m66804f(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_reward_check_result", "check_type").m66889b(BusinessType.AD_REWARD).m66885A(abstractC14472a).m66888a(new C15674b("RESULT_CHECK_REWARD")));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66782a(boolean z, AbstractC14472a abstractC14472a, C15676d c15676d) {
        String str;
        if (z) {
            str = "ad_sdk_reward_load";
        } else {
            str = "ad_sdk_fullscreen_load";
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q(str, "load_status").m66889b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).m66885A(abstractC14472a).m66888a(c15676d));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66794b(boolean z, AbstractC14472a abstractC14472a) {
        String str;
        if (z) {
            str = "ad_sdk_reward_download_error";
        } else {
            str = "ad_sdk_fullscreen_download_error";
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q(str, C4582g.a.f12060l).m66889b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).m66885A(abstractC14472a).m66888a(C15674b.buN));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m66798c(boolean z, AbstractC14472a abstractC14472a) {
        String str;
        if (z) {
            str = "ad_sdk_reward_page_show";
        } else {
            str = "ad_sdk_fullscreen_page_show";
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q(str, "page_status").m66889b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).m66885A(abstractC14472a).m66888a(C15673a.buq));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m66801d(boolean z, AbstractC14472a abstractC14472a) {
        String str;
        if (z) {
            str = "ad_sdk_reward_callback_interaction";
        } else {
            str = "ad_sdk_fullscreen_callback_interaction";
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q(str, "callback_type").m66889b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m66803e(boolean z, AbstractC14472a abstractC14472a) {
        String str;
        if (z) {
            str = "ad_sdk_reward_callback_load";
        } else {
            str = "ad_sdk_fullscreen_callback_load";
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q(str, "callback_type").m66889b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m66807g(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.5d).m66886Q("ad_sdk_webview_track", "scene_id").m66889b(BusinessType.AD_WEBVIEW).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m66806f(boolean z, AbstractC14472a abstractC14472a) {
        String str;
        if (z) {
            str = "ad_sdk_reward_play_error";
        } else {
            str = "ad_sdk_fullscreen_play_error";
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q(str, "reward_type").m66889b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).m66885A(abstractC14472a).m66888a(C15674b.buT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66783a(boolean z, String str, AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q(str, "reward_type").m66889b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).m66885A(abstractC14472a).m66888a(C15674b.buT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66790b(String str, AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q(str, "status").m66889b(BusinessType.OTHER).m66885A(abstractC14472a).m66888a(C15674b.buV));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m66809h(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(0.01d).m66886Q("ad_sdk_reward_performance", "reward_type").m66889b(BusinessType.AD_REWARD).m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m66811i(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_reward_performance", "page_status").m66889b(BusinessType.AD_REWARD).m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66777a(String str, HybridLoadMsg hybridLoadMsg) {
        try {
            m66800d(C14480d.m66884In().m66890do(str).m66892g(1.0E-4d).m66886Q("union_web_cache_download_event", "state").m66889b(BusinessType.WEB_CACHE).m66885A(hybridLoadMsg).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66791b(String str, HybridLoadMsg hybridLoadMsg) {
        try {
            m66800d(C14480d.m66884In().m66890do(str).m66892g(ILoggerReporter.Category.ERROR_LOG.equals(str) ? 1.0d : 0.001d).m66886Q("union_web_cache_load_event", "state").m66889b(BusinessType.WEB_CACHE).m66885A(hybridLoadMsg).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66779a(String str, WebViewLoadMsg webViewLoadMsg) {
        try {
            m66800d(C14480d.m66884In().m66890do(str).m66892g(1.0d).m66886Q("union_webview_load_event", "state").m66885A(webViewLoadMsg).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66778a(String str, WebViewCommercialMsg webViewCommercialMsg) {
        try {
            double d = webViewCommercialMsg.rate;
            if (d >= 0.0d) {
                C15548ac.putValue(webViewCommercialMsg.msg, "ratio", d);
            }
            if (TextUtils.isEmpty(webViewCommercialMsg.primaryKey)) {
                webViewCommercialMsg.primaryKey = "web_log";
            }
            m66800d(C14480d.m66884In().m66890do(str).m66892g(webViewCommercialMsg.rate).m66886Q(webViewCommercialMsg.eventId, webViewCommercialMsg.primaryKey).m66889b(webViewCommercialMsg.biz).m66887a(webViewCommercialMsg.subBiz).m66895i(webViewCommercialMsg.msg).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66788b(C15094j c15094j) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(1.0E-5d).m66886Q("ad_perf_monitor_net_success", "network_monitor").m66885A(c15094j).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66787b(C15089i c15089i) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.1d).m66886Q("ad_perf_monitor_net_error", "network_monitor").m66885A(c15089i).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66789b(@NonNull C15573a c15573a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_union_kv_fail_rate", "kv").m66885A(c15573a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m66812j(final AbstractC14472a abstractC14472a) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70158Gk()) {
            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.4
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.1d).m66886Q("ad_sdk_splash_load", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.1d).m66886Q("ad_sdk_splash_load", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m66813k(final AbstractC14472a abstractC14472a) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70158Gk()) {
            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.5
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.1d).m66886Q("ad_sdk_splash_preload", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.1d).m66886Q("ad_sdk_splash_preload", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m66808g(final boolean z, final AbstractC14472a abstractC14472a) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70158Gk()) {
            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.6
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66886Q("ad_sdk_splash_single_cache", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buz));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66886Q("ad_sdk_splash_single_cache", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buz));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m66814l(final AbstractC14472a abstractC14472a) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70158Gk()) {
            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.7
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_splash_cache", "cache").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buz));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_splash_cache", "cache").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buz));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m66815m(final AbstractC14472a abstractC14472a) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70158Gk()) {
            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.8
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_splash_show", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_splash_show", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m66816n(final AbstractC14472a abstractC14472a) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70158Gk()) {
            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.9
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_splash_monitor_view_error", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_splash_monitor_view_error", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m66817o(final AbstractC14472a abstractC14472a) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70158Gk()) {
            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.10
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_splash_monitor_template_data_error", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_splash_monitor_template_data_error", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m66818p(final AbstractC14472a abstractC14472a) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70158Gk()) {
            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.c.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_splash_monitor_errorcode_error", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_splash_monitor_errorcode_error", "status").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m66810h(JSONObject jSONObject) {
        String str;
        try {
            int iOptInt = jSONObject.optInt("load_status");
            if (iOptInt == 3 || iOptInt == 4 || iOptInt == 7) {
                str = ILoggerReporter.Category.ERROR_LOG;
            } else {
                str = ILoggerReporter.Category.APM_LOG;
            }
            m66800d(C14480d.m66884In().m66890do(str).m66892g(1.0d).m66893h(0.1d).m66894i(0.001d).m66886Q("ad_sdk_dynamic_update", "load_status").m66888a(C15673a.buA).m66895i(jSONObject));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m66799d(AbstractC14472a abstractC14472a, boolean z) {
        try {
            m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.001d).m66886Q("ad_sdk_resource_warmup", "warm_up").m66889b(BusinessType.OTHER).m66885A(abstractC14472a).m66888a(C15673a.buy));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66792b(String str, C15676d c15676d, AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(str).m66892g(0.001d).m66886Q("ad_sdk_local_warmup", "warm_up").m66889b(BusinessType.OTHER).m66885A(abstractC14472a).m66888a(c15676d));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m66821q(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_block_info", AtomString.ATOM_EXT_block).m66888a(C15674b.buT).m66885A(abstractC14472a));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m66822r(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_image_load_perf", "image_perf").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m66823s(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(1.0d).m66886Q("ad_thread_monitor", "thread_perf").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m66824t(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.001d).m66886Q("ad_video_load_perf", "video_load_perf").m66891dp("ad_video_load_perf").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m66825u(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.001d).m66886Q("ad_video_load_failed", "video_load_failed").m66891dp("ad_video_load_failed").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m66826v(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(1.0d).m66886Q("ad_sdk_aggregation_monitor", "ranger").m66891dp("ad_sdk_aggregation_monitor").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m66828w(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_wayne_player_vse_monitor", "status").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m66829x(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_installer_info", "status").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m66830y(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_uaid_data_performance", "status").m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m66802e(AbstractC14472a abstractC14472a, boolean z) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(z ? 1.0d : 1.0E-4d).m66886Q("ad_sdk_disk_monitor", "reward_type").m66885A(abstractC14472a).m66888a(C15674b.buV));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m66805f(AbstractC14472a abstractC14472a, boolean z) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_media_configuration_switch", "device_os_id").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66795b(boolean z, AbstractC14472a abstractC14472a, C15676d c15676d) {
        String str;
        if (z) {
            str = "ad_sdk_innerec_error";
        } else {
            str = "ad_sdk_innerec_performance";
        }
        try {
            m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66886Q(str, "status").m66889b(BusinessType.OTHER).m66885A(abstractC14472a).m66888a(c15676d));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m66831z(AbstractC14472a abstractC14472a) {
        try {
            m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_bid_token", "status").m66885A(abstractC14472a).m66888a(C15676d.bvc));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m66775a(JSONObject jSONObject, C14473b c14473b) {
        try {
            C15548ac.putValue(jSONObject, "ratio", c14473b.aJV);
            double d = c14473b.aJV;
            if (d > 0.0d) {
                C15548ac.putValue(jSONObject, "ratio_count", m66771a(1.0d, d, 0));
            }
            C15548ac.putValue(jSONObject, Constants.SP_KEY_DEBUG_MODE, C14250a.f59543pe.booleanValue() ? 1 : 0);
            C15548ac.putValue(jSONObject, "convert_ratio", c14473b.aKj);
            double d2 = c14473b.aKj;
            if (d2 > 0.0d) {
                C15548ac.putValue(jSONObject, "convert_ratio_count", m66771a(1.0d, d2, 0));
            }
            return jSONObject;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    private static double m66771a(double d, double d2, int i) {
        return new BigDecimal(Double.toString(1.0d)).divide(new BigDecimal(Double.toString(d2)), 0, RoundingMode.HALF_UP).doubleValue();
    }
}
