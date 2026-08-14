package com.byazt.p576oz;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p515mb.C8894a;
import com.byazt.p551nt.C9236mg;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9715t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p791yk.C10916dt;
import com.byazt.p822zs.C11184mj;
import com.byazt.vog.C10349dt;
import com.byazt.xlh.InterfaceC10751t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.oz.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 848, 73})
public class C9425i extends AbstractC9427vf {

    /* JADX INFO: renamed from: i */
    public static volatile C9425i f42071i;

    /* JADX INFO: renamed from: dt */
    public final Map<String, double[]> f42072dt;

    /* JADX INFO: renamed from: t */
    public final Map<String, String> f42073t;

    private C9425i() {
        super("gm_label_v_v_s");
        this.f42073t = new ConcurrentHashMap();
        this.f42072dt = new ConcurrentHashMap();
        m45030a();
    }

    /* JADX INFO: renamed from: dt */
    public static C9425i m45003dt() {
        if (f42071i == null) {
            synchronized (C9425i.class) {
                try {
                    if (f42071i == null) {
                        f42071i = new C9425i();
                    }
                } finally {
                }
            }
        }
        return f42071i;
    }

    /* JADX INFO: renamed from: vf */
    public void m45010vf(int i, double d) {
        if (C8155a.m36855a().m41539xp()) {
            m45035vf(2, String.valueOf(i), 1, d);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m45004dt(int i) {
        if (i == 2) {
            this.f42072dt.clear();
            return;
        }
        this.f42073t.clear();
        InterfaceC10751t interfaceC10751t = this.f42074a;
        if (interfaceC10751t != null) {
            interfaceC10751t.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, JSONObject> m45008a(int i) {
        if (!C8155a.m36855a().m41539xp()) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = null;
        for (Map.Entry<String, double[]> entry : (i == 2 ? this.f42072dt : m45001a(this.f42073t)).entrySet()) {
            String key = entry.getKey();
            double[] value = entry.getValue();
            try {
                if (!TextUtils.isEmpty(key)) {
                    Map<String, JSONObject> mapM45007vf = m45007vf(key, value);
                    JSONObject jSONObject3 = mapM45007vf.get("config_req_label_value");
                    JSONObject jSONObject4 = mapM45007vf.get("event_label_value");
                    if (jSONObject4 != null) {
                        jSONObject.putOpt(key, jSONObject4);
                    }
                    if (jSONObject3 != null) {
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        jSONObject2.putOpt(key, jSONObject3);
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        map.put("event_label_value_root", jSONObject);
        if (jSONObject2 != null) {
            map.put("config_req_label_value_root", jSONObject2);
        }
        m45004dt(i);
        return map;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, double[]> m45001a(Map<String, String> map) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (map != null && map.size() != 0) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    String value = it.next().getValue();
                    if (!TextUtils.isEmpty(value)) {
                        String[] strArrSplit = value.split("_");
                        String str = strArrSplit[0];
                        String str2 = strArrSplit[1];
                        String str3 = strArrSplit[2];
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            if (C8155a.m36855a().m41531vf(System.currentTimeMillis() - Long.parseLong(strArrSplit[2]))) {
                                double[] dArr = (double[]) concurrentHashMap.get(str);
                                if (dArr == null) {
                                    dArr = new double[2];
                                }
                                dArr[0] = dArr[0] + 1.0d;
                                dArr[1] = dArr[1] + Double.parseDouble(str2);
                                concurrentHashMap.put(str, dArr);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, JSONObject> m45007vf(String str, double[] dArr) {
        JSONObject jSONObject;
        JSONException e;
        HashMap map = new HashMap();
        String strM45033vf = m45033vf(dArr);
        JSONObject jSONObject2 = null;
        try {
        } catch (JSONException e2) {
            jSONObject = null;
            e = e2;
        }
        if (!strM45033vf.equals(BiddingConst.ADN_ID.OTHER)) {
            jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("input", m45029a(strM45033vf));
                jSONObject.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            } catch (JSONException e3) {
                e = e3;
                C8826qa.m41139vf(e);
            }
            jSONObject2 = jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.putOpt("ecpm", strM45033vf);
            jSONObject4.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject3.putOpt("ecpm_info", jSONObject4);
        } catch (JSONException e4) {
            C8826qa.m41139vf(e4);
        }
        map.put("config_req_label_value", jSONObject2);
        map.put("event_label_value", jSONObject3);
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public void m45013vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (C8155a.m36855a().m41539xp() && jSONObject2 != null) {
            try {
                jSONObject.putOpt("label_inputs", jSONObject2);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45012vf(JSONObject jSONObject) {
        if (C8155a.m36855a().m41539xp()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, C9715t> entry : C8155a.m36855a().m41516u().entrySet()) {
                String key = entry.getKey();
                C9715t value = entry.getValue();
                if (value != null) {
                    try {
                        jSONObject2.putOpt(key, mo44988vf(value));
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
            if (jSONObject != null) {
                jSONObject2.length();
            }
            try {
                jSONObject.putOpt("last_label_outputs", jSONObject2);
            } catch (JSONException e2) {
                C8826qa.m41139vf(e2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45002a(JSONObject jSONObject) {
        Map<String, C9715t> mapM41516u = C8155a.m36855a().m41516u();
        if (mapM41516u.size() > 0 && jSONObject == null) {
            jSONObject = new JSONObject();
        }
        for (Map.Entry<String, C9715t> entry : mapM41516u.entrySet()) {
            String key = entry.getKey();
            C9715t value = entry.getValue();
            if (value != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(String.valueOf(key));
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                        jSONObject.put(String.valueOf(key), jSONObjectOptJSONObject);
                        jSONObjectOptJSONObject.put("ecpm_info", new JSONObject());
                    }
                    jSONObjectOptJSONObject.putOpt("label_info", mo44988vf(value));
                    jSONObjectOptJSONObject.putOpt("ecpm_ttl", Integer.valueOf(C8155a.m36855a().m41513tc()));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: a */
    public boolean mo44985a(String str, JSONObject jSONObject, Map<String, Object> map) {
        C9715t c9715t = C8155a.m36855a().m41516u().get(str);
        if (c9715t == null) {
            return false;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(str, jSONObject2);
            jSONObject2.putOpt("label_info", mo44988vf(c9715t));
            jSONObject2.putOpt("ecpm_ttl", Integer.valueOf(C8155a.m36855a().m41513tc()));
            return true;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45014vf(boolean z, C10916dt c10916dt, JSONObject jSONObject, Map<String, Object> map) {
        c10916dt.m53256vf("reason", Integer.valueOf(!z ? 1 : 0));
        if (map != null) {
            m45002a(jSONObject);
            if (jSONObject != null) {
                map.put("label", jSONObject);
            }
        }
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: vf */
    public JSONObject mo44988vf(C9715t c9715t) {
        if (c9715t == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("label_name", c9715t.m46774vf());
            jSONObject.putOpt("label_id", Integer.valueOf(c9715t.m46773t()));
            jSONObject.putOpt("label_version", c9715t.m46771dt());
            jSONObject.putOpt("upper_bound", Double.valueOf(c9715t.m46772i()));
            jSONObject.putOpt("lower_bound", Double.valueOf(c9715t.m46775w()));
            jSONObject.putOpt("timestamp", c9715t.m46770a());
            return jSONObject;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m45005i() {
        if (!C8155a.m36855a().m41539xp()) {
            return null;
        }
        Set<Map.Entry<String, C9715t>> setEntrySet = C8155a.m36855a().m41516u().entrySet();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, C9715t> entry : setEntrySet) {
            String key = entry.getKey();
            C9715t value = entry.getValue();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.putOpt("label_name", value.m46774vf());
                jSONObject2.putOpt("timestamp", value.m46770a());
                jSONObject2.putOpt("lower_bound", Double.valueOf(value.m46775w()));
                jSONObject2.putOpt("upper_bound", Double.valueOf(value.m46772i()));
                jSONObject.putOpt(AbstractC9427vf.m45024vf(Integer.parseInt(key)), jSONObject2);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: t */
    public static String m45006t(int i) {
        C9715t c9715t;
        if (C8155a.m36855a().m41539xp() && (c9715t = C8155a.m36855a().m41516u().get(String.valueOf(i))) != null) {
            return c9715t.m46774vf();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m45011vf(Map<String, ConcurrentHashMap<String, List<C11184mj>>> map) {
        int adType;
        ConcurrentHashMap<String, List<C11184mj>> value;
        if (!C8155a.m36855a().m41539xp() || map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, ConcurrentHashMap<String, List<C11184mj>>> entry : map.entrySet()) {
            String key = entry.getKey();
            ConcurrentHashMap<String, List<C11184mj>> value2 = entry.getValue();
            if (value2 != null) {
                Iterator<Map.Entry<String, List<C11184mj>>> it = value2.entrySet().iterator();
                while (it.hasNext()) {
                    List<C11184mj> value3 = it.next().getValue();
                    if (value3 != null && !value3.isEmpty() && value3.get(0) != null && value3.get(0).f51292vf != null) {
                        adType = value3.get(0).f51292vf.getAdType();
                        break;
                    }
                }
                adType = 0;
            } else {
                adType = 0;
            }
            C9709a c9709aM50554vf = C10349dt.m50545vf().m50554vf(key, adType, 101);
            if (c9709aM50554vf != null && c9709aM50554vf.m46597g() == 1 && (value = entry.getValue()) != null) {
                Iterator<Map.Entry<String, List<C11184mj>>> it2 = value.entrySet().iterator();
                while (it2.hasNext()) {
                    List<C11184mj> value4 = it2.next().getValue();
                    if (value4 != null && !value4.isEmpty() && value4.get(0) != null && value4.get(0).f51292vf != null) {
                        C9236mg.m43544vf(value4);
                        C11184mj c11184mj = value4.get(0);
                        m45009a(c11184mj.f51292vf.getAdType(), c11184mj.f51292vf.getCpm());
                    }
                }
            }
        }
        C8894a.m41370vf(C8155a.m36855a()).m41394vf(2, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public void m45009a(int i, double d) {
        if (C8155a.m36855a().m41539xp()) {
            String strValueOf = String.valueOf(i);
            double[] dArr = this.f42072dt.get(strValueOf);
            if (dArr == null) {
                dArr = new double[2];
            }
            dArr[0] = dArr[0] + 1.0d;
            dArr[1] = dArr[1] + d;
            this.f42072dt.put(strValueOf, dArr);
        }
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: vf */
    public void mo44991vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str.startsWith("cpm_key_")) {
            return;
        }
        this.f42073t.put(str, str2);
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: vf */
    public Map<String, String> mo44987vf() {
        return this.f42073t;
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: vf */
    public void mo44990vf(String str, int i, String str2) {
        if (i == 2) {
            this.f42073t.put(str, str2);
        }
    }
}
