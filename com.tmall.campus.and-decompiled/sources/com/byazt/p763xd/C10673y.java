package com.byazt.p763xd;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.byazt.cxp.C7465w;
import com.byazt.kva.C8729t;
import com.byazt.mad.C8890a;
import com.byazt.p278bf.C7172g;
import com.byazt.p290bv.C7282a;
import com.byazt.p290bv.C7285t;
import com.byazt.p353ep.C7669a;
import com.byazt.p415hn.C8140vf;
import com.byazt.p466jq.C8554t;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p670ta.C10095a;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p794yq.C10944h;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11118f;
import com.byazt.p817zn.C11133n;
import com.byazt.p817zn.C11135p;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11143tn;
import com.byazt.p817zn.DeviceUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xd.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10673y extends AbstractRunnableC10183mj {

    /* JADX INFO: renamed from: dt */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C10673y f48676dt;

    /* JADX INFO: renamed from: a */
    public final Context f48680a;

    /* JADX INFO: renamed from: mj */
    public volatile Runnable f48681mj;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC10667i f48682vf;

    /* JADX INFO: renamed from: t */
    public static final AtomicLong f48678t = new AtomicLong(0);

    /* JADX INFO: renamed from: i */
    public static boolean f48677i = true;

    /* JADX INFO: renamed from: w */
    public static volatile boolean f48679w = false;

    /* JADX INFO: renamed from: vf */
    public static C10673y m52179vf(InterfaceC10667i interfaceC10667i) {
        if (f48676dt == null) {
            synchronized (C10673y.class) {
                try {
                    if (f48676dt == null) {
                        f48676dt = new C10673y(interfaceC10667i);
                    }
                } finally {
                }
            }
        }
        return f48676dt;
    }

    /* JADX INFO: renamed from: a */
    public static void m52170a() {
        try {
            C11133n.m54445vf("tt_sdk_settings_other").clear();
            C11133n.m54445vf("tt_sdk_settings_other_bst").clear();
            C11133n.m54445vf("tt_sdk_settings_slot").clear();
            C11133n.m54445vf("tt_sdk_settings_slot_bst").clear();
            C11133n.m54445vf("tt_sdk_settings_slot_splash").clear();
            C11133n.m54445vf("tt_sdk_settings_slot_splash_bst").clear();
        } catch (Throwable unused) {
        }
    }

    private C10673y(InterfaceC10667i interfaceC10667i) {
        super("SdkSettingsHelper");
        this.f48682vf = interfaceC10667i == null ? C9390c.m44357a() : interfaceC10667i;
        Context context = C9390c.getContext();
        this.f48680a = context;
        if (C7669a.m33293vf()) {
            try {
                context.registerReceiver(new vf(), new IntentFilter("com.bytedance.openadsdk.settingReceiver"), C11136po.m54542td(), C8811fo.m41000vf());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.xd.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 305, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public class vf extends BroadcastReceiver {
        private vf() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            C8826qa.m41136vf("SdkSettingsHelper", "onReceive: ");
            int intExtra = intent.getIntExtra("b_msg_id", -1);
            if (intExtra == 1) {
                long longExtra = intent.getLongExtra("b_msg_time", -1L);
                if (longExtra > 0) {
                    C10673y.f48678t.set(longExtra);
                    return;
                }
                return;
            }
            if (intExtra == 2) {
                try {
                    if (C10673y.this.f48682vf != null) {
                        C10673y.this.f48682vf.mo52116vf();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m52177t() {
        if (C9390c.getContext() != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(C11136po.m54582y());
                intent.setAction("com.bytedance.openadsdk.settingReceiver");
                intent.putExtra("b_msg_id", 2);
                C9390c.getContext().sendBroadcast(intent, C11136po.m54582y() + ".openadsdk.permission.TT_PANGOLIN");
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m52183vf(long j) {
        if (j > 0 && C9390c.getContext() != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(C11136po.m54582y());
                intent.setAction("com.bytedance.openadsdk.settingReceiver");
                intent.putExtra("b_msg_id", 1);
                intent.putExtra("b_msg_time", j);
                C9390c.getContext().sendBroadcast(intent, C11136po.m54542td());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m52188dt() {
        m52189vf(false);
    }

    /* JADX INFO: renamed from: vf */
    public void m52189vf(boolean z) {
        try {
            if (m52174g()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z) {
                if (jCurrentTimeMillis - f48678t.get() < 600000) {
                    return;
                }
                m52171a(jCurrentTimeMillis);
            } else {
                if (this.f48681mj != null) {
                    C8826qa.m41121a("SdkSettingsHelper", "current task is not null !");
                    return;
                }
                long j = (f48678t.get() + 60000) - jCurrentTimeMillis;
                if (j > 0) {
                    this.f48681mj = new Runnable() { // from class: com.byazt.xd.y.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C10673y.this.f48681mj = null;
                            C10673y.this.m52171a(System.currentTimeMillis());
                        }
                    };
                    C8811fo.m41000vf().postDelayed(this.f48681mj, j);
                } else {
                    this.f48681mj = null;
                    m52171a(jCurrentTimeMillis);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m52171a(long j) {
        f48678t.set(j);
        if (C7669a.m33293vf()) {
            m52183vf(j);
        }
        C10182i.m49728vf(this, 10);
    }

    /* JADX INFO: renamed from: g */
    private boolean m52174g() {
        return TextUtils.isEmpty(C9420y.m44864qa().m44925ot());
    }

    /* JADX INFO: renamed from: i */
    public static boolean m52175i() {
        return f48679w;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!C8816jq.m41021vf(this.f48680a)) {
            try {
                this.f48682vf.mo52116vf();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        if (m52174g()) {
            return;
        }
        if (!C10666g.m52113vf() || C9400jq.f41844vf) {
            JSONObject jSONObjectM52190w = m52190w();
            C11118f c11118f = new C11118f(C9530i.m45672vf().m45673a().m53998w());
            c11118f.m50510vf(C8554t.m39439vf(c11118f, C11136po.m54588z("/api/ad/union/sdk/settings/")));
            c11118f.m50504a(RequestParamsUtils.USER_AGENT_KEY, ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getWebViewUA(false));
            c11118f.m54337a(jSONObjectM52190w, "settings");
            C8554t.m39440vf(jSONObjectM52190w, 1);
            c11118f.m50520vf(new AbstractC10149vf() { // from class: com.byazt.xd.y.2
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    if (c11065a == null || !c11065a.m53977g()) {
                        try {
                            C10673y.this.f48682vf.mo52116vf();
                            C9390c.m44357a().m52277gn();
                        } catch (Throwable unused2) {
                        }
                        C9400jq.m44650a();
                        return;
                    }
                    try {
                        try {
                            final JSONObject jSONObject = (JSONObject) C7465w.m31837vf(c11065a, "settings", false).second;
                            if (jSONObject == null) {
                                return;
                            }
                            try {
                                if (!C10673y.this.m52186vf(jSONObject)) {
                                    C8826qa.m41121a("SdkSettingsHelper", "can not update settings");
                                    return;
                                }
                            } catch (Throwable unused3) {
                            }
                            C10673y.this.f48682vf.mo52117vf(jSONObject);
                            if (C10665fo.m52108t() || C10665fo.m52111w() || C10665fo.m52105dt()) {
                                C7285t.m30305vf();
                            }
                            if (C9414td.f41933mj) {
                                C10673y.this.f48682vf.mo52114a(jSONObject);
                            }
                            new C10095a(64).m49108vf(5).m49109vf(new Runnable() { // from class: com.byazt.xd.y.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    JSONArray jSONArrayOptJSONArray;
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("plugins");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        C8729t.m40463vf().m40483vf(jSONArrayOptJSONArray2);
                                    }
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
                                    if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("plugins")) == null) {
                                        return;
                                    }
                                    C8729t.m40463vf().m40483vf(jSONArrayOptJSONArray);
                                }
                            });
                            try {
                                C10673y.this.f48682vf.mo52115t(jSONObject);
                                C9400jq.m44655vf();
                                if (!C10673y.f48679w) {
                                    boolean unused4 = C10673y.f48679w = true;
                                }
                                C9420y.m44864qa().m44928pw().m41950i();
                                C8140vf.m36744a();
                            } catch (Throwable th) {
                                C10944h.m53426vf().m53489vf("setting_saveData_failed", C10673y.this.m52182vf(th), th);
                            }
                            C10944h.m53426vf().m53436a();
                            if (C7669a.m33293vf()) {
                                C10673y.m52177t();
                            }
                            C8554t.m39438a(jSONObject, 1);
                        } catch (Throwable th2) {
                            C10944h.m53426vf().m53487vf("setting_decrypt", th2);
                        }
                    } catch (Throwable th3) {
                        C10944h.m53426vf().m53487vf("setting_parse", th3);
                    }
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    try {
                        Iterator<String> itKeys = C9420y.m44864qa().m44964xj().keys();
                        while (itKeys.hasNext()) {
                            C8729t.m40463vf().m40481vf(itKeys.next(), 1007);
                        }
                    } catch (Throwable unused2) {
                    }
                    try {
                        C10673y.this.f48682vf.mo52116vf();
                        C9390c.m44357a().m52277gn();
                    } catch (Throwable unused3) {
                    }
                    C9400jq.m44650a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m52186vf(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("active_control", 1);
                C10666g.m52112vf(iOptInt);
                C8826qa.m41136vf("SdkSettingsHelper", "sdk status: ".concat(String.valueOf(iOptInt)));
                return iOptInt == 1;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public JSONObject m52190w() {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
            jSONObject.put(TbAuthConstants.f4322IP, C11143tn.m54635vf());
            jSONObject.put("ipv6", C11143tn.m54631a());
            jSONObject.put("oaid", interfaceC9824t.getOAID(false));
            jSONObject.put("oaid_source", C11135p.m54460vf());
            jSONObject.put("model", interfaceC9811ju.getDeviceModel());
            jSONObject.put(Constants.KEY_CONN_TYPE, C8816jq.m41016a(this.f48680a));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 0);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("os_version", String.valueOf(Build.VERSION.RELEASE));
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, C9414td.f41932i);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            jSONObject.put("is_plugin", C9414td.m44760vf());
            jSONObject.put("is_boost", true);
            jSONObject.put("sdk_boost_type", C10096vf.m49112i());
            jSONObject.put("download_sdk_version", C7172g.m29371t());
            jSONObject.put("package_name", C11136po.m54582y());
            jSONObject.put("position", C11136po.m54489dt() ? 1 : 2);
            jSONObject.put("app_version", C11136po.m54494fo());
            jSONObject.put("app_code", C11136po.m54497g());
            String str = Build.MANUFACTURER;
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, str);
            jSONObject.put("app_id", C9420y.m44864qa().m44925ot());
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, jCurrentTimeMillis);
            String strConcat = "";
            if (C9420y.m44864qa().m44925ot() != null) {
                strConcat = C9420y.m44864qa().m44925ot().concat(String.valueOf(jCurrentTimeMillis)).concat(C9414td.f41932i);
            }
            jSONObject.put("req_sign", C8832w.m41168a(strConcat));
            C8826qa.m41136vf("isApplicationForeground", "app_version:" + C11136po.m54494fo() + "，vendor:" + str);
            jSONObject.put("locale_language", interfaceC9811ju.getLocalLanguage());
            jSONObject.put("channel", C9414td.f41937y);
            jSONObject.put("applog_did", interfaceC9824t.getDid());
            jSONObject.put("can_use_sensor", C9420y.m44864qa().m44901i());
            C8890a.m41316vf(jSONObject);
            C8890a.m41310t(jSONObject);
            jSONObject.put("system_app", C9414td.m44758t());
            if (C9414td.m44760vf()) {
                jSONObject.put("plugins", m52173fo());
            }
            jSONObject.put("imei", DeviceUtils.m54189vf((Boolean) null));
            jSONObject.put("source", 1);
            jSONObject.put("device_abi", C7282a.m30267vf());
            String strM44922o = C9420y.m44864qa().m44922o();
            if (!TextUtils.isEmpty(strM44922o)) {
                jSONObject.put("rit_list", strM44922o);
            }
            long jM52239dd = C9390c.m44357a().m52239dd();
            if (jM52239dd > 0) {
                jSONObject.put("data_time", jM52239dd);
            }
            Object objM52220au = C9390c.m44357a().m52220au();
            if (objM52220au != null) {
                jSONObject.put("digest", objM52220au);
            }
            try {
                jSONObject.put("device_score", Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", ((C10674z) this.f48682vf).m52214a())));
            } catch (Exception unused) {
                jSONObject.put("device_score", -1);
            }
            jSONObject.put("csj_type", C9420y.m44864qa().m44920mp() ? 1 : 0);
        } catch (Throwable unused2) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: fo */
    private static JSONObject m52173fo() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectM44964xj = C9420y.m44864qa().m44964xj();
        if (jSONObjectM44964xj == null) {
            return new JSONObject();
        }
        Iterator<String> itKeys = jSONObjectM44964xj.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject = jSONObjectM44964xj.optJSONObject(next)) != null) {
                try {
                    jSONObjectOptJSONObject.put("plugin_update_network", C9420y.m44864qa().m44928pw().m41954vf(next));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return jSONObjectM44964xj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public JSONObject m52182vf(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        if (th == null) {
            return jSONObject;
        }
        int i = 0;
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            i++;
            if (stackTraceElement != null) {
                try {
                    jSONObject.putOpt(String.valueOf(i), stackTraceElement.toString());
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }
}
