package com.byazt.ryk;

import android.text.TextUtils;
import com.byazt.p409hg.C8124vf;
import com.byazt.p503lk.C8798a;
import com.byazt.p503lk.C8799dt;
import com.byazt.p503lk.C8800i;
import com.byazt.p503lk.C8801t;
import com.byazt.p503lk.C8802vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.whp.C10446a;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ryk.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2103, 16})
public class C9854vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C9854vf f44240vf;

    /* JADX INFO: renamed from: t */
    public final JSONObject f44242t = new JSONObject();

    /* JADX INFO: renamed from: a */
    public final Map<String, Map<String, vf>> f44241a = new ConcurrentHashMap();

    private C9854vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9854vf m47342vf() {
        if (f44240vf == null) {
            synchronized (C9854vf.class) {
                try {
                    if (f44240vf == null) {
                        f44240vf = new C9854vf();
                    }
                } finally {
                }
            }
        }
        return f44240vf;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m47350a() {
        return this.f44242t;
    }

    /* JADX INFO: renamed from: vf */
    public void m47352vf(JSONObject jSONObject) {
        List<C8801t> listM47337a = C9853a.m47333vf().m47337a();
        if (listM47337a == null || listM47337a.isEmpty()) {
            return;
        }
        for (C8801t c8801t : listM47337a) {
            if (c8801t.m40950mj()) {
                try {
                    m47348vf(c8801t, jSONObject);
                } catch (Throwable th) {
                    C8826qa.m41125dt("Tmee_TTFeaCalCenter", "processEvent error:" + th.toString());
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m47348vf(C8801t c8801t, JSONObject jSONObject) {
        if (c8801t.m40959vf(jSONObject)) {
            m47346vf(c8801t, m47340a(c8801t, jSONObject), jSONObject);
            m47344vf(c8801t);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m47346vf(C8801t c8801t, String str, JSONObject jSONObject) {
        List<C8802vf> listM40949i = c8801t.m40949i();
        if (listM40949i != null) {
            Iterator<C8802vf> it = listM40949i.iterator();
            while (it.hasNext()) {
                m47345vf(c8801t, it.next(), str, jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m47340a(C8801t c8801t, JSONObject jSONObject) {
        String strM40951t = c8801t.m40951t();
        if (strM40951t != null && !strM40951t.isEmpty()) {
            try {
                Object objM36532vf = C8124vf.m36529vf(C10446a.m50993vf(strM40951t)).m36532vf(jSONObject);
                if (objM36532vf == null) {
                    return "default";
                }
                return objM36532vf.toString();
            } catch (Exception e) {
                C8826qa.m41125dt("Tmee_TTFeaCalCenter", "calculateGroupKey error:" + e.toString());
            }
        }
        return "default";
    }

    /* JADX INFO: renamed from: vf */
    private void m47345vf(C8801t c8801t, C8802vf c8802vf, String str, JSONObject jSONObject) {
        C8799dt c8799dtM40964t = c8802vf.m40964t();
        if ((c8799dtM40964t == null || m47349vf(c8799dtM40964t, jSONObject)) && c8802vf.m40969vf(jSONObject)) {
            String strM40966vf = c8802vf.m40966vf();
            if (TextUtils.isEmpty(strM40966vf)) {
                return;
            }
            strM40966vf.hashCode();
            if (strM40966vf.equals(MUSMonitor.MODULE_MEASURE_KEY_COUNT)) {
                m47341a(c8801t, c8802vf, str, jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47341a(C8801t c8801t, C8802vf c8802vf, String str, JSONObject jSONObject) {
        if (c8801t == null || c8802vf == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jOptLong = jSONObject.optLong(TimeDisplaySetting.TIME_DISPLAY_SETTING);
        String strM40953vf = c8801t.m40953vf();
        Map<String, vf> concurrentHashMap = this.f44241a.get(strM40953vf);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.f44241a.put(strM40953vf, concurrentHashMap);
        }
        String str2 = c8802vf.m40961a() + "_" + str;
        vf vfVar = concurrentHashMap.get(str2);
        if (vfVar == null) {
            vfVar = new vf();
            vfVar.f44246vf = MUSMonitor.MODULE_MEASURE_KEY_COUNT;
            vfVar.f44243a = str;
            vfVar.f44245t = c8802vf.m40961a();
            concurrentHashMap.put(str2, vfVar);
        }
        vfVar.f44244dt.add(Long.valueOf(jOptLong));
        m47347vf(c8801t, concurrentHashMap);
    }

    /* JADX INFO: renamed from: vf */
    private void m47347vf(C8801t c8801t, Map<String, vf> map) {
        C8800i c8800iM40948dt;
        if (map == null || map.isEmpty() || (c8800iM40948dt = c8801t.m40948dt()) == null || !"time".equals(c8800iM40948dt.getType())) {
            return;
        }
        long jM40942vf = c8800iM40948dt.m40942vf() * 1000;
        for (vf vfVar : map.values()) {
            for (Long l : vfVar.f44244dt) {
                if (l.longValue() < System.currentTimeMillis() - jM40942vf) {
                    vfVar.f44244dt.remove(l);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47351vf(String str) {
        Map<String, vf> map;
        C8801t c8801tM47338vf;
        C8800i c8800iM40948dt;
        if (TextUtils.isEmpty(str) || (map = this.f44241a.get(str)) == null || map.isEmpty() || (c8801tM47338vf = C9853a.m47333vf().m47338vf(str)) == null || (c8800iM40948dt = c8801tM47338vf.m40948dt()) == null) {
            return;
        }
        long jM40942vf = c8800iM40948dt.m40942vf() * 1000;
        for (vf vfVar : map.values()) {
            for (Long l : vfVar.f44244dt) {
                if (l.longValue() < System.currentTimeMillis() - jM40942vf) {
                    vfVar.f44244dt.remove(l);
                }
            }
        }
        m47344vf(c8801tM47338vf);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m47349vf(C8799dt c8799dt, JSONObject jSONObject) {
        String type = c8799dt.getType();
        String strM40937vf = c8799dt.m40937vf();
        if ("event".equals(type)) {
            Object objOpt = jSONObject.opt("type");
            if (strM40937vf != null && objOpt != null && strM40937vf.equals(objOpt.toString())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m47344vf(C8801t c8801t) {
        try {
            Map<String, vf> map = this.f44241a.get(c8801t.m40953vf());
            if (map != null && !map.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                for (vf vfVar : map.values()) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(vfVar.f44243a);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    jSONObjectOptJSONObject.putOpt(vfVar.f44245t, Integer.valueOf(vfVar.f44244dt.size()));
                    jSONObject2.putOpt(vfVar.f44243a, jSONObjectOptJSONObject);
                }
                jSONObject.putOpt("results", jSONObject2);
                List<C8798a> listM40960w = c8801t.m40960w();
                if (listM40960w != null) {
                    for (C8798a c8798a : listM40960w) {
                        Object objM47343vf = m47343vf(c8798a, jSONObject);
                        if (objM47343vf != null) {
                            this.f44242t.put(c8798a.m40932a(), objM47343vf);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C8826qa.m41125dt("Tmee_TTFeaCalCenter", "generateOutputs error:" + th.toString());
        }
    }

    /* JADX INFO: renamed from: vf */
    private Object m47343vf(C8798a c8798a, JSONObject jSONObject) {
        String strM40934vf = c8798a.m40934vf();
        if (strM40934vf != null && !strM40934vf.isEmpty()) {
            try {
                return C8124vf.m36529vf(C10446a.m50993vf(strM40934vf)).m36532vf(jSONObject);
            } catch (Throwable th) {
                C8826qa.m41125dt("Tmee_TTFeaCalCenter", "calculateOutput error:" + th.toString());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.ryk.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 2103, 303})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f44243a;

        /* JADX INFO: renamed from: dt */
        public List<Long> f44244dt;

        /* JADX INFO: renamed from: t */
        public String f44245t;

        /* JADX INFO: renamed from: vf */
        public String f44246vf;

        private vf() {
            this.f44244dt = new CopyOnWriteArrayList();
        }
    }
}
