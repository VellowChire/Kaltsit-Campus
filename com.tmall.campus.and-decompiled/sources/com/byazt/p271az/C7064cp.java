package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 193})
public class C7064cp {

    /* JADX INFO: renamed from: vf */
    public Map<String, vf> f28846vf = new HashMap();

    public C7064cp(JSONObject jSONObject, boolean z) {
        if (z) {
            try {
                jSONObject = jSONObject.optJSONObject("sub_convert_link");
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                vf vfVar = new vf(jSONObject.optJSONObject(next));
                if (vfVar.m27661a()) {
                    this.f28846vf.put(next, vfVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m27660vf(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, vf> entry : this.f28846vf.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue().m27662vf());
            }
            jSONObject.put("sub_convert_link", jSONObject2);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static C7064cp m27657vf(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.mo28264ju();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m27659vf(C7064cp c7064cp, String str) {
        return (c7064cp == null || !c7064cp.f28846vf.containsKey(str) || TextUtils.isEmpty(m27656t(c7064cp, str))) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static int m27653a(C7064cp c7064cp, String str) {
        vf vfVar;
        if (c7064cp == null || (vfVar = c7064cp.f28846vf.get(str)) == null) {
            return 0;
        }
        return vfVar.f28850vf;
    }

    /* JADX INFO: renamed from: t */
    public static String m27656t(C7064cp c7064cp, String str) {
        vf vfVar;
        if (c7064cp == null || (vfVar = c7064cp.f28846vf.get(str)) == null) {
            return "";
        }
        return vfVar.f28847a;
    }

    /* JADX INFO: renamed from: dt */
    public static JSONObject m27654dt(C7064cp c7064cp, String str) {
        vf vfVar;
        if (c7064cp == null || (vfVar = c7064cp.f28846vf.get(str)) == null) {
            return null;
        }
        return vfVar.m27662vf();
    }

    /* JADX INFO: renamed from: vf */
    public static String m27658vf(C7088k c7088k, String str) {
        vf vfVar;
        C7064cp c7064cpM27657vf = m27657vf(c7088k);
        if (c7064cpM27657vf == null || (vfVar = c7064cpM27657vf.f28846vf.get(str)) == null) {
            return "";
        }
        return vfVar.f28849t;
    }

    /* JADX INFO: renamed from: i */
    public static String m27655i(C7064cp c7064cp, String str) {
        vf vfVar;
        if (c7064cp == null || (vfVar = c7064cp.f28846vf.get(str)) == null) {
            return "";
        }
        return vfVar.f28848dt;
    }

    /* JADX INFO: renamed from: com.byazt.az.cp$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 1048})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f28847a;

        /* JADX INFO: renamed from: dt */
        public String f28848dt;

        /* JADX INFO: renamed from: t */
        public String f28849t;

        /* JADX INFO: renamed from: vf */
        public int f28850vf;

        public vf(JSONObject jSONObject) {
            try {
                this.f28850vf = jSONObject.optInt("type");
                this.f28847a = jSONObject.optString("url");
                this.f28849t = jSONObject.optString("pid");
                this.f28848dt = jSONObject.optString("ecom_live_params");
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }

        /* JADX INFO: renamed from: vf */
        public JSONObject m27662vf() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", this.f28850vf);
                jSONObject.put("url", this.f28847a);
                jSONObject.put("pid", this.f28849t);
                jSONObject.put("ecom_live_params", this.f28848dt);
                return jSONObject;
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m27661a() {
            return 3 == this.f28850vf ? !TextUtils.isEmpty(this.f28848dt) : !TextUtils.isEmpty(this.f28847a);
        }
    }
}
