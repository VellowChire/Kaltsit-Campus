package com.byazt.p644rz;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p573ou.C9368dt;
import com.byazt.p573ou.C9370t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rz.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 150, 71})
public class C9856dt {

    /* JADX INFO: renamed from: dt */
    public static final Object f44247dt = new Object();

    /* JADX INFO: renamed from: a */
    public C9859t f44248a = new C9859t();

    /* JADX INFO: renamed from: i */
    public int f44249i;

    /* JADX INFO: renamed from: t */
    public boolean f44250t;

    /* JADX INFO: renamed from: vf */
    public Context f44251vf;

    public C9856dt(Context context, boolean z, int i) {
        this.f44251vf = context;
        this.f44250t = z;
        this.f44249i = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m47357vf(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (!this.f44250t) {
            C9370t.m44279a("TNCConfigHandler", "handleConfigChanged: no mainProc");
            return;
        }
        C9858mj.m47384vf().m47385vf(this.f44249i).m47372i();
        try {
            boolean z = jSONObject.optInt("ttnet_url_dispatcher_enabled", 0) > 0;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ttnet_dispatch_actions");
            if (C9858mj.m47384vf().m47385vf(this.f44249i).m47374t() && z && jSONArrayOptJSONArray != null) {
                ArrayList<JSONObject> arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject3 = ((JSONObject) jSONArrayOptJSONArray.get(i)).getJSONObject(RemoteMessageConst.MessageBody.PARAM);
                    if ("idc_selection".equals(jSONObject3.optString("service_name", ""))) {
                        arrayList.add(jSONObject3.getJSONObject("strategy_info"));
                    }
                }
                if (!arrayList.isEmpty()) {
                    jSONObject2 = new JSONObject();
                    for (JSONObject jSONObject4 : arrayList) {
                        Iterator<String> itKeys = jSONObject4.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObject4.getString(next));
                        }
                    }
                }
            } else {
                jSONObject2 = null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tnc_config");
            if (jSONObjectOptJSONObject == null && jSONObject2 == null) {
                C9370t.m44281vf("TNCConfigHandler", " tnc host_replace_map config is null");
            } else if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObjectOptJSONObject.put("host_replace_map", jSONObject2);
            } else if (jSONObject2 != null) {
                jSONObjectOptJSONObject.put("host_replace_map", jSONObject2);
            }
            C9859t c9859tM47353a = m47353a(jSONObjectOptJSONObject);
            StringBuilder sb = new StringBuilder("handleConfigChanged, newConfig: ");
            sb.append(c9859tM47353a == null ? "null" : c9859tM47353a.toString());
            C9370t.m44279a("TNCConfigHandler", sb.toString());
            if (c9859tM47353a == null) {
                synchronized (f44247dt) {
                    C9151a.m42942a(this.f44251vf, C9858mj.m47384vf().m47385vf(this.f44249i).m47375vf(), 0).edit().putString("tnc_config_str", "").apply();
                    C9368dt.m44276vf(this.f44251vf, 1, "", this.f44249i);
                }
            } else {
                this.f44248a = c9859tM47353a;
                String string = jSONObjectOptJSONObject.toString();
                synchronized (f44247dt) {
                    C9151a.m42942a(this.f44251vf, C9858mj.m47384vf().m47385vf(this.f44249i).m47375vf(), 0).edit().putString("tnc_config_str", string).apply();
                    C9368dt.m44276vf(this.f44251vf, 1, string, this.f44249i);
                }
            }
        } catch (Throwable th) {
            try {
                C8826qa.m41139vf(th);
                this.f44248a = new C9859t();
                synchronized (f44247dt) {
                    C9151a.m42942a(this.f44251vf, C9858mj.m47384vf().m47385vf(this.f44249i).m47375vf(), 0).edit().putString("tnc_config_str", "").apply();
                    C9368dt.m44276vf(this.f44251vf, 1, "", this.f44249i);
                }
            } catch (Throwable th2) {
                synchronized (f44247dt) {
                    C9151a.m42942a(this.f44251vf, C9858mj.m47384vf().m47385vf(this.f44249i).m47375vf(), 0).edit().putString("tnc_config_str", "").apply();
                    C9368dt.m44276vf(this.f44251vf, 1, "", this.f44249i);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47356vf() {
        if (this.f44250t) {
            String string = C9151a.m42942a(this.f44251vf, C9858mj.m47384vf().m47385vf(this.f44249i).m47375vf(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                C9370t.m44279a("TNCConfigHandler", "loadLocalConfig: no existed");
                return;
            }
            try {
                C9859t c9859tM47353a = m47353a(new JSONObject(string));
                if (c9859tM47353a != null) {
                    this.f44248a = c9859tM47353a;
                }
                StringBuilder sb = new StringBuilder("loadLocalConfig: ");
                sb.append(c9859tM47353a == null ? "null" : c9859tM47353a.toString());
                C9370t.m44279a("TNCConfigHandler", sb.toString());
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                C9370t.m44279a("TNCConfigHandler", "loadLocalConfig: except: " + th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47354a() {
        try {
            String strM44275vf = C9368dt.m44275vf(this.f44251vf, 1, this.f44249i);
            if (TextUtils.isEmpty(strM44275vf)) {
                C9370t.m44279a("TNCConfigHandler", "loadLocalConfigForOtherProcess, data empty");
                return;
            }
            C9859t c9859tM47353a = m47353a(new JSONObject(strM44275vf));
            StringBuilder sb = new StringBuilder("loadLocalConfigForOtherProcess, config: ");
            sb.append(c9859tM47353a == null ? "null" : c9859tM47353a.toString());
            C9370t.m44279a("TNCConfigHandler", sb.toString());
            if (c9859tM47353a != null) {
                this.f44248a = c9859tM47353a;
            }
        } catch (Throwable th) {
            C9370t.m44279a("TNCConfigHandler", "loadLocalConfigForOtherProcess, except: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: t */
    public C9859t m47355t() {
        return this.f44248a;
    }

    /* JADX INFO: renamed from: a */
    private C9859t m47353a(JSONObject jSONObject) {
        try {
            C9859t c9859t = new C9859t();
            if (jSONObject.has("local_enable")) {
                c9859t.f44286vf = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                c9859t.f44275a = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap map = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(string, 0);
                        }
                    }
                }
                c9859t.f44285t = map;
            } else {
                c9859t.f44285t = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap map2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string2 = jSONObject2.getString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            map2.put(next, string2);
                        }
                    }
                }
                c9859t.f44276dt = map2;
            } else {
                c9859t.f44276dt = null;
            }
            c9859t.f44280i = jSONObject.optInt("req_to_cnt", c9859t.f44280i);
            c9859t.f44287w = jSONObject.optInt("req_to_api_cnt", c9859t.f44287w);
            c9859t.f44284mj = jSONObject.optInt("req_to_ip_cnt", c9859t.f44284mj);
            c9859t.f44288y = jSONObject.optInt("req_err_cnt", c9859t.f44288y);
            c9859t.f44278g = jSONObject.optInt("req_err_api_cnt", c9859t.f44278g);
            c9859t.f44277fo = jSONObject.optInt("req_err_ip_cnt", c9859t.f44277fo);
            c9859t.f44289z = jSONObject.optInt("update_interval", c9859t.f44289z);
            c9859t.f44282l = jSONObject.optInt("update_random_range", c9859t.f44282l);
            c9859t.f44281ju = jSONObject.optString("http_code_black", c9859t.f44281ju);
            return c9859t;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }
}
