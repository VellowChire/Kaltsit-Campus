package com.byazt.p252ab;

import com.byazt.p357ew.InterfaceC7717vf;
import com.byazt.p409hg.C8124vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p789yh.C10907vf;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ab.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1722, 15})
public class C6953t implements InterfaceC7717vf {
    @Override // com.byazt.p357ew.InterfaceC7717vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC7717vf.vf mo26504vf(String str) {
        return vf.m26505vf(str);
    }

    /* JADX INFO: renamed from: com.byazt.ab.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1722, 77})
    public static class vf implements InterfaceC7717vf.vf {

        /* JADX INFO: renamed from: a */
        public String f28122a;

        /* JADX INFO: renamed from: vf */
        public C8124vf f28123vf;

        private vf(String str) {
            this.f28122a = str;
            this.f28123vf = C8124vf.m36529vf(str);
        }

        /* JADX INFO: renamed from: vf */
        public static vf m26505vf(String str) {
            return new vf(str);
        }

        @Override // com.byazt.p357ew.InterfaceC7717vf.vf
        /* JADX INFO: renamed from: vf */
        public Object mo26506vf(JSONObject jSONObject) {
            C8124vf c8124vf = this.f28123vf;
            if (c8124vf == null) {
                return this.f28122a;
            }
            Object objM36532vf = c8124vf.m36532vf(jSONObject);
            if (objM36532vf instanceof String) {
                return objM36532vf;
            }
            if (objM36532vf instanceof C10907vf) {
                return String.valueOf(C6947jq.m26494vf((C10907vf) objM36532vf));
            }
            if (objM36532vf != null && objM36532vf.getClass().isArray()) {
                try {
                    return new JSONArray(objM36532vf).toString();
                } catch (JSONException unused) {
                    return String.valueOf(objM36532vf);
                }
            }
            return String.valueOf(objM36532vf);
        }
    }
}
