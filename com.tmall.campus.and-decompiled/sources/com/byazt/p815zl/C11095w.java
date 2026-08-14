package com.byazt.p815zl;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p357ew.C7716a;
import com.byazt.p369fl.C7795t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zl.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, 80})
public class C11095w {

    /* JADX INFO: renamed from: a */
    public List<vf> f50867a;

    /* JADX INFO: renamed from: vf */
    public vf f50870vf;

    /* JADX INFO: renamed from: t */
    public boolean f50869t = false;

    /* JADX INFO: renamed from: dt */
    public int f50868dt = 0;

    /* JADX INFO: renamed from: vf */
    public vf m54129vf() {
        return this.f50870vf;
    }

    /* JADX INFO: renamed from: a */
    public List<vf> m54126a() {
        return this.f50867a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m54128t() {
        return this.f50869t;
    }

    /* JADX INFO: renamed from: dt */
    public int m54127dt() {
        return this.f50868dt;
    }

    /* JADX INFO: renamed from: com.byazt.zl.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, 480})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f50871a;

        /* JADX INFO: renamed from: dt */
        public String f50872dt;

        /* JADX INFO: renamed from: i */
        public Map<String, Object> f50873i;

        /* JADX INFO: renamed from: t */
        public String f50874t = "global";

        /* JADX INFO: renamed from: vf */
        public String f50875vf;

        /* JADX INFO: renamed from: w */
        public Map<String, Object> f50876w;

        /* JADX INFO: renamed from: vf */
        public String m54137vf() {
            return this.f50874t;
        }

        /* JADX INFO: renamed from: vf */
        public void m54138vf(String str) {
            this.f50874t = str;
        }

        /* JADX INFO: renamed from: a */
        public String m54130a() {
            return this.f50872dt;
        }

        /* JADX INFO: renamed from: a */
        public void m54131a(String str) {
            this.f50872dt = str;
        }

        /* JADX INFO: renamed from: t */
        public Map<String, Object> m54135t() {
            return this.f50873i;
        }

        /* JADX INFO: renamed from: vf */
        public void m54139vf(Map<String, Object> map) {
            this.f50873i = map;
        }

        /* JADX INFO: renamed from: t */
        public void m54136t(String str) {
            this.f50875vf = str;
        }

        /* JADX INFO: renamed from: dt */
        public String m54132dt() {
            return this.f50875vf;
        }

        /* JADX INFO: renamed from: dt */
        public void m54133dt(String str) {
            this.f50871a = str;
        }

        /* JADX INFO: renamed from: i */
        public String m54134i() {
            return this.f50871a;
        }

        public String toString() {
            return "Action{scheme='" + this.f50874t + DinamicTokenizer.TokenSQ + ", name='" + this.f50872dt + DinamicTokenizer.TokenSQ + ", params=" + this.f50873i + ", host='" + this.f50871a + DinamicTokenizer.TokenSQ + ", origin='" + this.f50875vf + DinamicTokenizer.TokenSQ + ", extra=" + this.f50876w + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C11095w m54125vf(JSONObject jSONObject, JSONObject jSONObject2) {
        vf vfVarM54123vf;
        vf vfVarM54123vf2;
        if (jSONObject == null) {
            return null;
        }
        C11095w c11095w = new C11095w();
        Object objOpt = jSONObject.opt(DAttrConstant.VIEW_EVENT_FLAG);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("handlers");
        if (objOpt instanceof String) {
            vfVarM54123vf = C11091l.m54122vf((String) objOpt, jSONObject2);
        } else {
            vfVarM54123vf = objOpt instanceof JSONObject ? C11091l.m54123vf((JSONObject) objOpt, jSONObject2) : null;
        }
        if (vfVarM54123vf != null) {
            c11095w.f50870vf = vfVarM54123vf;
        }
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            Object objOpt2 = jSONArrayOptJSONArray.opt(i);
            if (objOpt2 instanceof String) {
                vf vfVarM54122vf = C11091l.m54122vf((String) objOpt2, jSONObject2);
                if (vfVarM54122vf != null) {
                    arrayList.add(vfVarM54122vf);
                }
            } else if ((objOpt2 instanceof JSONObject) && (vfVarM54123vf2 = C11091l.m54123vf((JSONObject) objOpt2, jSONObject2)) != null) {
                arrayList.add(vfVarM54123vf2);
            }
        }
        c11095w.f50867a = arrayList;
        if (jSONObject.has("delay")) {
            c11095w.f50868dt = C7795t.m34322vf(C7716a.m33684vf(jSONObject.optString("delay"), jSONObject2), 0);
        }
        if (jSONObject.has("disable")) {
            c11095w.f50869t = C7795t.m34324vf(C7716a.m33684vf(jSONObject.optString("disable"), jSONObject2), false);
        }
        return c11095w;
    }
}
