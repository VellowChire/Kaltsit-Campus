package com.byazt.xaa;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.byazt.aze.C7132fo;
import com.byazt.ohi.C9293a;
import com.byazt.ohi.C9295i;
import com.byazt.p348ek.C7642vf;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p581pe.C9454y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.ubixnow.ooooo.oO00OOOo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xaa.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, GLMapStaticValue.AM_PARAMETERNAME_SETCOLORBLINDSTATUS, 16})
public class C10642vf {

    /* JADX INFO: renamed from: vf */
    public static volatile JSONObject f48485vf;

    /* JADX INFO: renamed from: vf */
    public static void m51900vf(InterfaceC10641a interfaceC10641a) {
        Map<String, Object> mapM33119vf = C9454y.m45125vf().m33119vf();
        if (mapM33119vf == null && mapM33119vf.get(oO00OOOo.OooO0OO) == null) {
            return;
        }
        try {
            C9293a.m43906vf(new C9295i.vf().m43924vf(C9293a.m43901a(mapM33119vf) + "?device_platform=android&version_code=138&iid=iid&aid=" + mapM33119vf.get(oO00OOOo.OooO0OO)).m43925vf(true).m43926vf(m51899vf(mapM33119vf).toString().getBytes("UTF-8")).m43927vf());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m51898vf() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    /* JADX INFO: renamed from: vf */
    private static JSONObject m51899vf(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        if (f48485vf == null) {
            Context contextM45119dt = C9454y.m45119dt();
            try {
                JSONObject jSONObject2 = new JSONObject();
                f48485vf = jSONObject2;
                jSONObject2.put("os", MUSConfig.ANDROID);
                f48485vf.put("platform", MUSConfig.ANDROID);
                f48485vf.put("sdk_lib", MUSConfig.ANDROID);
                f48485vf.put("os_version", m51898vf());
                f48485vf.put("os_api", Build.VERSION.SDK_INT);
                f48485vf.put("use_apm_sdk", "1");
                f48485vf.put(PluginConstants.KEY_SDK_VERSION, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
                f48485vf.put("sdk_version_code", MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
                f48485vf.put("sdk_version_name", "0.0.1-alpha.18-cloud");
                String str = Build.MODEL;
                String str2 = Build.BRAND;
                if (str == null) {
                    str = str2;
                } else if (str2 != null && !str.contains(str2)) {
                    str = str2 + ' ' + str;
                }
                f48485vf.put("device_model", str);
                f48485vf.put("device_brand", str2);
                f48485vf.put("device_manufacturer", Build.MANUFACTURER);
                if (map != null) {
                    f48485vf.put(oO00OOOo.OooO0OO, String.valueOf(map.get(oO00OOOo.OooO0OO)));
                    f48485vf.put("app_version", map.get("app_version"));
                    f48485vf.put("version_code", map.get("version_code"));
                    f48485vf.put("update_version_code", map.get("update_version_code"));
                    f48485vf.put("manifest_version_code", map.get("version_code"));
                    f48485vf.put("channel", map.get("channel"));
                }
                f48485vf.put("bd_did", C9454y.m45124t().m33121vf());
                f48485vf.put("package", contextM45119dt.getPackageName());
                f48485vf.put("display_name", contextM45119dt.getApplicationInfo().name);
                m51901vf(f48485vf);
            } catch (Exception unused) {
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        jSONObject.put(ProtocolConst.VAL_POSITION_HEADER, f48485vf);
        jSONObject.put("local_time", jCurrentTimeMillis);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        jSONObject3.put("local_time_ms", jCurrentTimeMillis2);
        jSONObject3.put("tea_event_index", 10001);
        jSONObject3.put("session_id", UUID.randomUUID().toString());
        jSONObject3.put(MUSConstants.DATETIME, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(jCurrentTimeMillis2)));
        jSONArray.put(jSONObject3);
        jSONObject.put("launch", jSONArray);
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private static void m51901vf(JSONObject jSONObject) {
        Map<String, Object> mapM33115a;
        Object obj;
        C7642vf c7642vfM45125vf = C9454y.m45125vf();
        if (c7642vfM45125vf == null || jSONObject == null || (mapM33115a = c7642vfM45125vf.m33115a()) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (String str : mapM33115a.keySet()) {
                if (!TextUtils.isEmpty(str) && (obj = mapM33115a.get(str)) != null) {
                    jSONObject2.put(str, obj);
                }
            }
            jSONObject.put("custom", jSONObject2);
        } catch (Exception e) {
            C7132fo.m29143a(e);
        }
    }
}
