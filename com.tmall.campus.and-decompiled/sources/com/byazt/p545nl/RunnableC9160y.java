package com.byazt.p545nl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.hwu.C8182a;
import com.byazt.p263ao.C7033t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.uzl.C10295a;
import com.byazt.uzl.C10296dt;
import com.byazt.uzl.C10297i;
import com.byazt.uzl.C10298t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nl.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class RunnableC9160y implements Runnable {

    /* JADX INFO: renamed from: a */
    public String f40641a;

    /* JADX INFO: renamed from: dt */
    public final Map<String, String> f40642dt = C9159w.m43048a();

    /* JADX INFO: renamed from: t */
    public String f40643t;

    /* JADX INFO: renamed from: vf */
    public final Context f40644vf;

    public RunnableC9160y(Context context) {
        this.f40644vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m43068vf() throws Throwable {
        if (C10297i.m50357vf(this.f40644vf)) {
            run();
        }
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        C9155i.m43027vf("plugin_download", "start run");
        String strM27045vf = C7033t.m27041vf().m27045vf(true, "https://api-access.pangolin-sdk-toutiao.com/api/ad/union/sdk/settings/plugins", C10295a.m50351vf(m43063a()).toString().getBytes());
        if (strM27045vf == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM27045vf);
            if (jSONObject.optInt("cypher") == 3) {
                String strM50345a = C10295a.m50345a(jSONObject.optString("message"));
                if (TextUtils.isEmpty(strM50345a)) {
                    return;
                }
                C9157t.m43035vf(this.f40644vf).m43042vf(m43067vf(new JSONObject(strM50345a).optJSONArray("plugins")));
            }
        } catch (JSONException e) {
            C9155i.m43027vf("plugin_download", "failed:".concat(String.valueOf(e)));
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m43063a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.KEY_CONN_TYPE, C10297i.m50355a(this.f40644vf));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, "7.6.1.1");
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            jSONObject.put("app_version", m43064dt());
            jSONObject.put("package_name", this.f40643t);
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, Build.MANUFACTURER);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String str = this.f40642dt.get("appid");
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, jCurrentTimeMillis);
            jSONObject.put("app_id", str);
            String strConcat = "";
            if (str != null) {
                strConcat = str.concat(String.valueOf(jCurrentTimeMillis)).concat("7.6.1.1");
            }
            jSONObject.put("req_sign", C10296dt.m50352vf(strConcat));
            jSONObject.put("channel", "main");
            jSONObject.put("imei", this.f40642dt.get("imei"));
            jSONObject.put("source", 0);
            jSONObject.put("device_abi", C8182a.m37055vf());
            jSONObject.put("pl_update_type", C10298t.m50358a() ? 2 : 1);
            jSONObject.put("plugins", m43065t());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: t */
    private JSONObject m43065t() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("app_id", this.f40642dt.get("appid"));
        jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
        jSONObject2.put(PluginConstants.KEY_SDK_VERSION, "7.6.1.1");
        jSONObject2.put("plugin_update_network", "2");
        jSONObject.put("com.byted.pangle", jSONObject2);
        return jSONObject;
    }

    /* JADX INFO: renamed from: dt */
    private String m43064dt() {
        Context context;
        if (TextUtils.isEmpty(this.f40641a) && (context = this.f40644vf) != null) {
            try {
                this.f40643t = context.getPackageName();
                this.f40641a = this.f40644vf.getPackageManager().getPackageInfo(this.f40643t, 0).versionName;
            } catch (Throwable unused) {
            }
        }
        return this.f40641a;
    }

    /* JADX INFO: renamed from: vf */
    private List<vf> m43067vf(JSONArray jSONArray) {
        C9155i.m43027vf("plugin_download", "parse start");
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                vf vfVar = new vf();
                vfVar.f40652vf = jSONObjectOptJSONObject.optString("package_name");
                vfVar.f40645a = jSONObjectOptJSONObject.optInt("version_code");
                vfVar.f40651t = jSONObjectOptJSONObject.optString("download_url");
                vfVar.f40646dt = jSONObjectOptJSONObject.optString("sign");
                vfVar.f40653w = m43066vf(jSONObjectOptJSONObject.optString("min_version"));
                vfVar.f40650mj = m43066vf(jSONObjectOptJSONObject.optString("max_version"));
                vfVar.f40654y = jSONObjectOptJSONObject.optInt("plugin_update_network");
                arrayList.add(vfVar);
                C9155i.m43027vf("plugin_download", "parse " + i + " : " + vfVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private int m43066vf(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Integer.parseInt(str.replace(".", ""));
            }
        } catch (NumberFormatException unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: com.byazt.nl.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1029, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public int f40645a;

        /* JADX INFO: renamed from: dt */
        public String f40646dt;

        /* JADX INFO: renamed from: fo */
        public boolean f40647fo;

        /* JADX INFO: renamed from: g */
        public String f40648g;

        /* JADX INFO: renamed from: i */
        public String f40649i;

        /* JADX INFO: renamed from: mj */
        public int f40650mj;

        /* JADX INFO: renamed from: t */
        public String f40651t;

        /* JADX INFO: renamed from: vf */
        public String f40652vf;

        /* JADX INFO: renamed from: w */
        public int f40653w;

        /* JADX INFO: renamed from: y */
        public int f40654y;

        public String toString() {
            try {
                return new JSONObject().put("package_name", this.f40652vf).put("version_code", this.f40645a).put("sign", this.f40646dt).put("max_version", this.f40650mj).put("min_version", this.f40653w).put("is_revert", this.f40647fo).put("md5", this.f40649i).put("plugin_file", this.f40648g).toString();
            } catch (JSONException unused) {
                return "";
            }
        }
    }
}
