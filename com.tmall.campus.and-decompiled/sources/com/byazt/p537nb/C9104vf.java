package com.byazt.p537nb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.p357ew.C7716a;
import com.byazt.p369fl.C7789a;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 166, 16})
public class C9104vf {

    /* JADX INFO: renamed from: a */
    public float f40359a;

    /* JADX INFO: renamed from: dt */
    public long f40360dt;

    /* JADX INFO: renamed from: i */
    public long f40361i;

    /* JADX INFO: renamed from: t */
    public List<vf> f40362t;

    /* JADX INFO: renamed from: vf */
    public String f40363vf;

    /* JADX INFO: renamed from: w */
    public String f40364w;

    /* JADX INFO: renamed from: vf */
    public String m42704vf() {
        return this.f40363vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42707vf(String str) {
        this.f40363vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m42705vf(float f) {
        this.f40359a = f;
    }

    /* JADX INFO: renamed from: a */
    public float m42698a() {
        return this.f40359a;
    }

    /* JADX INFO: renamed from: t */
    public List<vf> m42703t() {
        return this.f40362t;
    }

    /* JADX INFO: renamed from: vf */
    public void m42708vf(List<vf> list) {
        this.f40362t = list;
    }

    /* JADX INFO: renamed from: dt */
    public long m42701dt() {
        return this.f40360dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m42706vf(long j) {
        this.f40360dt = j;
    }

    /* JADX INFO: renamed from: i */
    public long m42702i() {
        return this.f40361i;
    }

    /* JADX INFO: renamed from: a */
    public void m42699a(long j) {
        this.f40361i = j;
    }

    /* JADX INFO: renamed from: w */
    public String m42709w() {
        return this.f40364w;
    }

    /* JADX INFO: renamed from: a */
    public void m42700a(String str) {
        this.f40364w = str;
    }

    /* JADX INFO: renamed from: vf */
    public static C9104vf m42695vf(String str, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m42696vf(new JSONObject(str), abstractViewOnTouchListenerC8137t);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9104vf m42696vf(JSONObject jSONObject, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        return m42697vf(jSONObject, null, abstractViewOnTouchListenerC8137t);
    }

    /* JADX INFO: renamed from: vf */
    public static C9104vf m42697vf(JSONObject jSONObject, JSONObject jSONObject2, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (jSONObject == null) {
            return null;
        }
        C9104vf c9104vf = new C9104vf();
        c9104vf.m42707vf(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            c9104vf.m42705vf(-1.0f);
        } else {
            try {
                c9104vf.m42705vf(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                c9104vf.m42705vf(0.0f);
            }
        }
        c9104vf.m42706vf(jSONObject.optLong("duration", 0L));
        c9104vf.m42699a(C7795t.m34323vf(C7716a.m33684vf(jSONObject.optString("startDelay"), abstractViewOnTouchListenerC8137t.m36676fo()), 0L));
        c9104vf.m42700a(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    C7789a.m34312vf(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(vf.m42710vf(jSONObjectOptJSONObject, abstractViewOnTouchListenerC8137t));
            }
            c9104vf.m42708vf(arrayList);
        }
        return c9104vf;
    }

    /* JADX INFO: renamed from: com.byazt.nb.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 166, 303})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public float f40365a;

        /* JADX INFO: renamed from: dt */
        public long f40366dt;

        /* JADX INFO: renamed from: fo */
        public String f40367fo;

        /* JADX INFO: renamed from: g */
        public String f40368g;

        /* JADX INFO: renamed from: i */
        public String f40369i;

        /* JADX INFO: renamed from: mj */
        public float f40370mj;

        /* JADX INFO: renamed from: t */
        public String f40371t;

        /* JADX INFO: renamed from: vf */
        public long f40372vf;

        /* JADX INFO: renamed from: w */
        public float f40373w;

        /* JADX INFO: renamed from: y */
        public float[] f40374y;

        /* JADX INFO: renamed from: vf */
        public long m42723vf() {
            return this.f40372vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m42725vf(long j) {
            this.f40372vf = j;
        }

        /* JADX INFO: renamed from: a */
        public float m42711a() {
            return this.f40365a;
        }

        /* JADX INFO: renamed from: vf */
        public void m42724vf(float f) {
            this.f40365a = f;
        }

        /* JADX INFO: renamed from: t */
        public String m42720t() {
            return this.f40371t;
        }

        /* JADX INFO: renamed from: vf */
        public void m42726vf(String str) {
            this.f40371t = str;
        }

        /* JADX INFO: renamed from: dt */
        public long m42715dt() {
            return this.f40366dt;
        }

        /* JADX INFO: renamed from: a */
        public void m42713a(long j) {
            this.f40366dt = j;
        }

        public String getType() {
            return this.f40369i;
        }

        /* JADX INFO: renamed from: a */
        public void m42714a(String str) {
            this.f40369i = str;
        }

        /* JADX INFO: renamed from: i */
        public float m42718i() {
            return this.f40373w;
        }

        /* JADX INFO: renamed from: a */
        public void m42712a(float f) {
            this.f40373w = f;
        }

        /* JADX INFO: renamed from: w */
        public float m42728w() {
            return this.f40370mj;
        }

        /* JADX INFO: renamed from: t */
        public void m42721t(float f) {
            this.f40370mj = f;
        }

        /* JADX INFO: renamed from: mj */
        public float[] m42719mj() {
            return this.f40374y;
        }

        /* JADX INFO: renamed from: vf */
        public void m42727vf(float[] fArr) {
            this.f40374y = fArr;
        }

        /* JADX INFO: renamed from: y */
        public String m42729y() {
            return this.f40368g;
        }

        /* JADX INFO: renamed from: g */
        public String m42717g() {
            return this.f40367fo;
        }

        /* JADX INFO: renamed from: t */
        public void m42722t(String str) {
            this.f40367fo = str;
        }

        /* JADX INFO: renamed from: dt */
        public void m42716dt(String str) {
            this.f40368g = str;
        }

        /* JADX INFO: renamed from: vf */
        public static vf m42710vf(JSONObject jSONObject, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
            if (jSONObject == null) {
                return null;
            }
            vf vfVar = new vf();
            vfVar.m42725vf(jSONObject.optLong("duration"));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                vfVar.m42724vf(-1.0f);
            } else {
                try {
                    vfVar.m42724vf(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    vfVar.m42724vf(0.0f);
                }
            }
            vfVar.m42726vf(jSONObject.optString("loopMode"));
            vfVar.m42714a(jSONObject.optString("type"));
            if (TextUtils.equals(vfVar.getType(), "ripple")) {
                vfVar.m42722t(jSONObject.optString("rippleColor"));
            }
            View viewM36677g = abstractViewOnTouchListenerC8137t.m36677g();
            Context context = viewM36677g != null ? viewM36677g.getContext() : null;
            if (TextUtils.equals(vfVar.getType(), "backgroundColor")) {
                String strM33684vf = C7716a.m33684vf(jSONObject.optString("valueTo"), abstractViewOnTouchListenerC8137t.m36676fo());
                int iM34329vf = C7796vf.m34329vf(jSONObject.optString("valueFrom"));
                int iM34329vf2 = C7796vf.m34329vf(strM33684vf);
                vfVar.m42712a(iM34329vf);
                vfVar.m42721t(iM34329vf2);
            } else if ((TextUtils.equals(vfVar.getType(), MUSConstants.TRANSLATE_X) || TextUtils.equals(vfVar.getType(), MUSConstants.TRANSLATE_Y)) && context != null) {
                try {
                    float fM34335vf = C7798y.m34335vf(context, (float) jSONObject.optDouble("valueFrom"));
                    float fM34335vf2 = C7798y.m34335vf(context, (float) jSONObject.optDouble("valueTo"));
                    vfVar.m42712a(fM34335vf);
                    vfVar.m42721t(fM34335vf2);
                } catch (Exception unused2) {
                    C8826qa.m41125dt("animation", "animation ");
                }
            } else {
                vfVar.m42712a((float) jSONObject.optDouble("valueFrom"));
                vfVar.m42721t((float) jSONObject.optDouble("valueTo"));
            }
            vfVar.m42716dt(jSONObject.optString("interpolator"));
            vfVar.m42713a(C7795t.m34323vf(C7716a.m33684vf(jSONObject.optString("startDelay"), abstractViewOnTouchListenerC8137t.m36676fo()), 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AtomString.ATOM_values);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(vfVar.getType(), MUSConstants.TRANSLATE_X) || TextUtils.equals(vfVar.getType(), MUSConstants.TRANSLATE_Y)) && context != null) {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = C7798y.m34335vf(context, (float) C9104vf.m42694vf(jSONArrayOptJSONArray.optString(i), abstractViewOnTouchListenerC8137t.m36676fo()));
                        i++;
                    }
                } else {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = (float) C9104vf.m42694vf(jSONArrayOptJSONArray.optString(i), abstractViewOnTouchListenerC8137t.m36676fo());
                        i++;
                    }
                }
                vfVar.m42727vf(fArr);
            }
            return vfVar;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static double m42694vf(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return C7795t.m34320vf(C7716a.m33684vf((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
