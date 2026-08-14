package com.byazt.mad;

import android.text.TextUtils;
import com.byazt.ogx.C9285a;
import com.byazt.p364fe.C7763dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zjh.C11073vf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mad.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 478, 15})
public class C8892t {

    /* JADX INFO: renamed from: a */
    public String f39304a;

    /* JADX INFO: renamed from: dt */
    public volatile String f39305dt;

    /* JADX INFO: renamed from: t */
    public String f39306t;

    /* JADX INFO: renamed from: vf */
    public String f39307vf;

    private C8892t() {
    }

    /* JADX INFO: renamed from: com.byazt.mad.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 478, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C8892t f39308vf = new C8892t();
    }

    /* JADX INFO: renamed from: vf */
    public static C8892t m41322vf() {
        return vf.f39308vf;
    }

    /* JADX INFO: renamed from: a */
    public String m41326a() {
        Map<String, Object> mapM41319fo;
        try {
            mapM41319fo = m41319fo();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        if (mapM41319fo == null) {
            m41321t(null);
            return null;
        }
        Object obj = mapM41319fo.get("motion_info");
        if (obj instanceof String) {
            if (TextUtils.equals("0", (String) obj)) {
                m41321t("0");
                return "0";
            }
            m41321t("1");
            return "1";
        }
        m41321t(null);
        return null;
    }

    /* JADX INFO: renamed from: z */
    private String m41325z() {
        Map<String, Object> mapM41319fo = m41319fo();
        if (mapM41319fo == null) {
            return null;
        }
        Object obj = mapM41319fo.get("od");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public boolean m41331t() {
        if (!TextUtils.isEmpty(this.f39305dt)) {
            return !TextUtils.equals("0", this.f39305dt);
        }
        Map<String, Object> mapM41319fo = m41319fo();
        if (mapM41319fo != null) {
            Object obj = mapM41319fo.get("uip");
            if (obj instanceof String) {
                String str = (String) obj;
                this.f39305dt = str;
                return !TextUtils.equals("0", str);
            }
        }
        this.f39305dt = "1";
        return true;
    }

    /* JADX INFO: renamed from: dt */
    public String m41327dt() {
        Map<String, Object> mapM41319fo = m41319fo();
        if (mapM41319fo == null) {
            return null;
        }
        Object obj = mapM41319fo.get("blt");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public void m41329i() {
        if (m41320l()) {
            String strM41325z = m41325z();
            if (TextUtils.equals(strM41325z, this.f39304a)) {
                return;
            }
            C9285a.m43852vf().m43871vf("setOaidEnabled", m41324vf(strM41325z));
            this.f39304a = strM41325z;
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m41332w() {
        return !TextUtils.equals(m41326a(), "0");
    }

    /* JADX INFO: renamed from: mj */
    public boolean m41330mj() {
        if (m41320l()) {
            return m41324vf(m41325z());
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    public boolean m41333y() {
        if (C9390c.m44357a().m52328mp()) {
            return false;
        }
        Map<String, Object> mapM41319fo = m41319fo();
        if (mapM41319fo != null) {
            Object obj = mapM41319fo.get("mcod");
            if (obj instanceof String) {
                String str = (String) obj;
                this.f39306t = str;
                return !TextUtils.equals(str, "0");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public boolean m41328g() {
        return m41318a(m41327dt());
    }

    /* JADX INFO: renamed from: fo */
    public static Map<String, Object> m41319fo() {
        C7763dt c7763dtM44880cz;
        JSONObject jSONObjectM54021t;
        if (C9414td.f41929dt < 6408 || (c7763dtM44880cz = C9420y.m44864qa().m44880cz()) == null) {
            return null;
        }
        Map<String, Object> mapUserPrivacyConfig = c7763dtM44880cz.userPrivacyConfig();
        return ((mapUserPrivacyConfig == null || mapUserPrivacyConfig.isEmpty()) && C9420y.m44864qa().m44877bp() && C8826qa.m41130t() && (jSONObjectM54021t = C11073vf.m54021t("compliance.json")) != null) ? m41323vf(jSONObjectM54021t) : mapUserPrivacyConfig;
    }

    /* JADX INFO: renamed from: vf */
    public static HashMap<String, Object> m41323vf(JSONObject jSONObject) {
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObject == null) {
            return null;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            }
        } catch (Exception unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41324vf(String str) {
        return !TextUtils.equals(str, "0");
    }

    /* JADX INFO: renamed from: a */
    private boolean m41318a(String str) {
        return !TextUtils.equals(str, "0");
    }

    /* JADX INFO: renamed from: t */
    private void m41321t(String str) {
        if (!TextUtils.equals(this.f39307vf, str)) {
            C9285a.m43852vf().m43871vf("setSensorEnable", !TextUtils.equals(str, "0"));
        }
        this.f39307vf = str;
    }

    /* JADX INFO: renamed from: l */
    private boolean m41320l() {
        String strM44925ot = C9420y.m44864qa().m44925ot();
        if (TextUtils.isEmpty(strM44925ot)) {
            return false;
        }
        strM44925ot.hashCode();
        switch (strM44925ot) {
        }
        return false;
    }
}
