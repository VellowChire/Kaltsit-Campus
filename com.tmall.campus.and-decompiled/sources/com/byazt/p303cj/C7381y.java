package com.byazt.p303cj;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.byazt.p479kg.C8609y;
import com.byazt.p545nl.C9151a;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p600qa.C9554mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p742wi.AbstractC10455vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7381y {

    /* JADX INFO: renamed from: a */
    public final C8609y f31089a;

    /* JADX INFO: renamed from: dt */
    public final SharedPreferences f31090dt;

    /* JADX INFO: renamed from: i */
    public final SharedPreferences f31091i;

    /* JADX INFO: renamed from: mj */
    public volatile JSONObject f31092mj;

    /* JADX INFO: renamed from: t */
    public final SharedPreferences f31093t;

    /* JADX INFO: renamed from: vf */
    public final Context f31094vf;

    /* JADX INFO: renamed from: w */
    public volatile JSONObject f31095w;

    /* JADX INFO: renamed from: pw */
    public String m31105pw() {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m31116vf(ArrayList<AbstractC10455vf> arrayList) {
        return true;
    }

    public C7381y(Context context, C8609y c8609y) {
        this.f31094vf = context;
        this.f31089a = c8609y;
        this.f31091i = C9151a.m42942a(context, "embed_applog_stats", 0);
        this.f31093t = C9151a.m42942a(context, "embed_header_custom", 0);
        this.f31090dt = C9151a.m42942a(context, "embed_last_sp_session", 0);
    }

    /* JADX INFO: renamed from: vf */
    public static String m31074vf() {
        return "embed_applog_stats";
    }

    /* JADX INFO: renamed from: a */
    public String m31075a() {
        return this.f31089a.m39876mj();
    }

    /* JADX INFO: renamed from: t */
    public String m31110t() {
        return this.f31090dt.getString("session_last_day", "");
    }

    /* JADX INFO: renamed from: vf */
    public void m31114vf(String str, int i) {
        this.f31090dt.edit().putString("session_last_day", str).putInt("session_order", i).apply();
    }

    /* JADX INFO: renamed from: dt */
    public int m31082dt() {
        return this.f31090dt.getInt("session_order", 0);
    }

    /* JADX INFO: renamed from: i */
    public SharedPreferences m31090i() {
        return this.f31091i;
    }

    /* JADX INFO: renamed from: w */
    public boolean m31117w() {
        return this.f31089a.m39858a();
    }

    /* JADX INFO: renamed from: mj */
    public JSONObject m31098mj() {
        return this.f31092mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m31115vf(JSONObject jSONObject) {
        if (C9549fo.f42876a) {
            C9549fo.m45787vf("setConfig, " + jSONObject.toString(), null);
        }
        this.f31092mj = jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.f31091i.edit();
        long jOptInt = jSONObject.optInt("session_interval", 0);
        if (jOptInt > 0 && jOptInt <= 604800) {
            editorEdit.putLong("session_interval", jOptInt * 1000);
        } else {
            editorEdit.remove("session_interval");
        }
        long jOptInt2 = jSONObject.optInt("batch_event_interval", 0);
        if (jOptInt2 > 0 && jOptInt2 <= 604800) {
            editorEdit.putLong("batch_event_interval", jOptInt2 * 1000);
        } else {
            editorEdit.remove("batch_event_interval");
        }
        int iOptInt = jSONObject.optInt("send_launch_timely", 0);
        if (iOptInt > 0 && iOptInt <= 604800) {
            editorEdit.putInt("send_launch_timely", iOptInt);
        } else {
            editorEdit.remove("send_launch_timely");
        }
        long jOptInt3 = jSONObject.optInt("abtest_fetch_interval", 0);
        if (jOptInt3 > 20 && jOptInt3 <= 604800) {
            editorEdit.putLong("abtest_fetch_interval", jOptInt3 * 1000);
        } else {
            editorEdit.remove("abtest_fetch_interval");
        }
        boolean zOptBoolean = jSONObject.optBoolean("bav_log_collect", true);
        if (zOptBoolean) {
            editorEdit.putBoolean("bav_log_collect", true);
        } else {
            editorEdit.remove("bav_log_collect");
        }
        C9549fo.f42877vf = zOptBoolean;
        if (jSONObject.optBoolean("bav_ab_config", false)) {
            editorEdit.putBoolean("bav_ab_config", true);
        } else {
            editorEdit.remove("bav_ab_config");
        }
        int iOptInt2 = jSONObject.optInt("bav_monitor_rate", 0);
        if (iOptInt2 > 0 && iOptInt2 <= 100) {
            editorEdit.putInt("bav_monitor_rate", iOptInt2);
            C9554mj.m45818vf(true);
        } else {
            editorEdit.remove("bav_monitor_rate");
            C9554mj.m45818vf(false);
        }
        editorEdit.putLong("app_log_last_config_time", jCurrentTimeMillis);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: y */
    public long m31120y() {
        return this.f31091i.getLong("app_log_last_config_time", 0L);
    }

    /* JADX INFO: renamed from: g */
    public int m31087g() {
        return this.f31091i.getInt("bav_monitor_rate", 0);
    }

    /* JADX INFO: renamed from: fo */
    public String m31086fo() {
        return this.f31089a.m39882t();
    }

    /* JADX INFO: renamed from: z */
    public String m31122z() {
        return this.f31089a.m39862dt();
    }

    /* JADX INFO: renamed from: l */
    public String m31094l() {
        return this.f31089a.m39869i();
    }

    /* JADX INFO: renamed from: ju */
    public String m31092ju() {
        return this.f31089a.m39891w();
    }

    /* JADX INFO: renamed from: a */
    public void m31076a(JSONObject jSONObject) {
        this.f31093t.edit().putString("header_custom_info", jSONObject != null ? jSONObject.toString() : "").apply();
    }

    /* JADX INFO: renamed from: h */
    public String m31089h() {
        return this.f31093t.getString("header_custom_info", null);
    }

    /* JADX INFO: renamed from: lg */
    public String m31095lg() {
        return this.f31093t.getString("ab_sdk_version", "");
    }

    /* JADX INFO: renamed from: qa */
    public String m31106qa() {
        return this.f31093t.getString("user_unique_id", null);
    }

    /* JADX INFO: renamed from: cz */
    public boolean m31081cz() {
        if (this.f31089a.m39894y() == 0) {
            String strM45805vf = C9552ju.m45805vf(this.f31094vf);
            if (!TextUtils.isEmpty(strM45805vf)) {
                this.f31089a.m39886vf(strM45805vf.contains(SymbolExpUtil.SYMBOL_COLON) ? 2 : 1);
            } else {
                this.f31089a.m39886vf(0);
            }
        }
        return this.f31089a.m39894y() == 1;
    }

    /* JADX INFO: renamed from: jq */
    public long m31091jq() {
        return this.f31091i.getLong("abtest_fetch_interval", 0L);
    }

    /* JADX INFO: renamed from: t */
    public void m31111t(JSONObject jSONObject) {
        C9549fo.m45787vf("setAbConfig, " + jSONObject.toString(), null);
        this.f31093t.edit().putString("ab_configure", jSONObject.toString()).apply();
        this.f31095w = null;
    }

    /* JADX INFO: renamed from: tn */
    public String m31113tn() {
        if (!TextUtils.isEmpty(this.f31089a.m39885tn())) {
            return this.f31089a.m39885tn();
        }
        return this.f31093t.getString("ab_version", null);
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m31079c() {
        JSONObject jSONObject = this.f31095w;
        if (jSONObject == null) {
            synchronized (this) {
                try {
                    if (m31102ot()) {
                        jSONObject = new JSONObject(this.f31093t.getString("ab_configure", ""));
                    }
                } catch (JSONException unused) {
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                this.f31095w = jSONObject;
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ot */
    public boolean m31102ot() {
        return this.f31091i.getBoolean("bav_ab_config", false);
    }

    /* JADX INFO: renamed from: cp */
    public boolean m31080cp() {
        return this.f31091i.getBoolean("bav_log_collect", false);
    }

    /* JADX INFO: renamed from: p */
    public long m31103p() {
        return this.f31091i.getLong("session_interval", 30000L);
    }

    /* JADX INFO: renamed from: e */
    public long m31083e() {
        return this.f31091i.getLong("batch_event_interval", 30000L);
    }

    /* JADX INFO: renamed from: ww */
    public String m31118ww() {
        return this.f31089a.m39888vf();
    }

    @Nullable
    /* JADX INFO: renamed from: td */
    public String m31112td() {
        return this.f31091i.getString(C3722b.f5206b, null);
    }

    /* JADX INFO: renamed from: yz */
    public String m31121yz() {
        return this.f31089a.m39896z();
    }

    /* JADX INFO: renamed from: mg */
    public int m31097mg() {
        return this.f31089a.m39868h();
    }

    /* JADX INFO: renamed from: gn */
    public int m31088gn() {
        return this.f31089a.m39874lg();
    }

    /* JADX INFO: renamed from: n */
    public int m31100n() {
        return this.f31089a.m39881qa();
    }

    /* JADX INFO: renamed from: r */
    public String m31107r() {
        return this.f31089a.m39873l();
    }

    /* JADX INFO: renamed from: s */
    public String m31108s() {
        return this.f31089a.m39872ju();
    }

    /* JADX INFO: renamed from: xj */
    public String m31119xj() {
        return this.f31089a.m39871jq();
    }

    /* JADX INFO: renamed from: fj */
    public String m31085fj() {
        return this.f31089a.m39859c();
    }

    /* JADX INFO: renamed from: po */
    public String m31104po() {
        return this.f31089a.m39878ot();
    }

    /* JADX INFO: renamed from: ab */
    public String m31077ab() {
        return this.f31089a.m39860cp();
    }

    /* JADX INFO: renamed from: mp */
    public String m31099mp() {
        return this.f31089a.m39875mg() == null ? "" : this.f31089a.m39875mg();
    }

    /* JADX INFO: renamed from: f */
    public String m31084f() {
        return this.f31089a.m39867gn() == null ? "" : this.f31089a.m39867gn();
    }

    /* JADX INFO: renamed from: m */
    public boolean m31096m() {
        return this.f31089a.m39880pw();
    }

    /* JADX INFO: renamed from: k */
    public boolean m31093k() {
        return this.f31089a.m39893ww();
    }

    /* JADX INFO: renamed from: bp */
    public String m31078bp() {
        return this.f31089a.m39895yz();
    }

    /* JADX INFO: renamed from: oi */
    public C8609y m31101oi() {
        return this.f31089a;
    }

    /* JADX INFO: renamed from: sh */
    public CharSequence m31109sh() {
        return this.f31089a.m39879p();
    }
}
