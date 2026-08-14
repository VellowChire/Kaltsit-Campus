package com.byazt.p537nb;

import android.text.TextUtils;
import com.byazt.p357ew.C7716a;
import com.byazt.p369fl.C7789a;
import com.byazt.p369fl.C7795t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nb.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 166, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9092g {

    /* JADX INFO: renamed from: a */
    public JSONObject f40292a;

    /* JADX INFO: renamed from: dt */
    public JSONObject f40293dt;

    /* JADX INFO: renamed from: fo */
    public boolean f40294fo;

    /* JADX INFO: renamed from: g */
    public float f40295g;

    /* JADX INFO: renamed from: i */
    public String f40296i;

    /* JADX INFO: renamed from: mj */
    public boolean f40297mj;

    /* JADX INFO: renamed from: t */
    public String f40298t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f40299vf;

    /* JADX INFO: renamed from: w */
    public JSONObject f40300w;

    /* JADX INFO: renamed from: y */
    public float f40301y;

    public C9092g(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    public C9092g(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject jSONObjectOptJSONObject;
        this.f40294fo = true;
        if (jSONObject != null) {
            if (jSONObject.has(AgooConstants.MESSAGE_BODY)) {
                this.f40299vf = jSONObject.optJSONObject(AgooConstants.MESSAGE_BODY);
            } else {
                this.f40299vf = jSONObject.optJSONObject("main_template");
            }
            this.f40292a = jSONObject.optJSONObject("sub_templates");
            if (jSONObject.has(AtomString.ATOM_meta)) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(AtomString.ATOM_meta);
            } else {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("template_info");
            }
            if (jSONObjectOptJSONObject != null) {
                if (jSONObject.has(AgooConstants.MESSAGE_BODY)) {
                    this.f40297mj = true;
                    String strOptString = jSONObjectOptJSONObject.optString("version");
                    this.f40298t = strOptString;
                    if (TextUtils.isEmpty(strOptString)) {
                        this.f40298t = DXMonitorConstant.DX_MONITOR_VERSION;
                    }
                } else {
                    this.f40298t = jSONObjectOptJSONObject.optString(PluginConstants.KEY_SDK_VERSION);
                }
                if (jSONObjectOptJSONObject.has("adType")) {
                    this.f40296i = jSONObjectOptJSONObject.optString("adType");
                }
                if (jSONObjectOptJSONObject.has("gestureThrough")) {
                    this.f40294fo = C7795t.m34324vf(jSONObjectOptJSONObject.optString("gestureThrough"), true);
                }
            } else if (jSONObject.has(AgooConstants.MESSAGE_BODY)) {
                this.f40298t = DXMonitorConstant.DX_MONITOR_VERSION;
                this.f40297mj = true;
            }
            this.f40293dt = jSONObject2;
            this.f40300w = jSONObject3;
        }
    }

    /* JADX INFO: renamed from: vf */
    public vf m42617vf() {
        return m42609i();
    }

    /* JADX INFO: renamed from: vf */
    public void m42618vf(float f, float f2) {
        this.f40301y = f;
        this.f40295g = f2;
    }

    /* JADX INFO: renamed from: i */
    private vf m42609i() {
        if (!m42614dt()) {
            return m42610vf(this.f40299vf, (vf) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AtomString.ATOM_EXT_flexDirection, AtomString.ATOM_EXT_row);
            jSONObject.put(AtomString.ATOM_EXT_justifyContent, "flex_start");
            jSONObject.put(AtomString.ATOM_EXT_alignItems, "flex_start");
            jSONObject.put("clickable", false);
            jSONObject.put("width", DAttrConstant.MATCH_PARENT);
            jSONObject.put("height", "wrap_content");
            float f = this.f40301y;
            if (f > 0.0f) {
                jSONObject.put("width", f);
            }
            float f2 = this.f40295g;
            if (f2 > 0.0f) {
                jSONObject.put("height", f2);
            }
            JSONObject jSONObject2 = this.f40293dt;
            if (jSONObject2 != null) {
                String strOptString = jSONObject2.optString("xSize");
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject3 = new JSONObject(strOptString);
                    if (jSONObject3.optInt("width") > 0) {
                        jSONObject.put("width", jSONObject3.optInt("width"));
                    }
                    if (jSONObject3.optInt("height") > 0) {
                        jSONObject.put("height", jSONObject3.optInt("height"));
                    }
                }
            }
        } catch (JSONException unused) {
        }
        vf vfVar = new vf();
        vfVar.f40302a = "View";
        vfVar.f40309vf = "virtualNode";
        vfVar.f40308t = jSONObject;
        vfVar.f40310w = null;
        vfVar.f40307mj = this.f40298t;
        vfVar.f40305g = this.f40294fo;
        vfVar.f40311y = this.f40296i;
        vfVar.m42638vf(m42610vf(this.f40299vf, vfVar));
        return vfVar;
    }

    /* JADX INFO: renamed from: a */
    public String m42612a() {
        return this.f40298t;
    }

    /* JADX INFO: renamed from: t */
    public List<vf> m42615t() {
        if (this.f40292a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = this.f40292a.keys();
        while (itKeys.hasNext()) {
            vf vfVarM42610vf = m42610vf(this.f40292a.optJSONObject(itKeys.next()), (vf) null);
            if (vfVarM42610vf != null) {
                arrayList.add(vfVarM42610vf);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private vf m42610vf(JSONObject jSONObject, vf vfVar) {
        String strOptString;
        String strOptString2;
        vf vfVarM42610vf;
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has("type")) {
            strOptString = jSONObject.optString("type");
        } else {
            strOptString = jSONObject.optString("name");
        }
        String strOptString3 = jSONObject.optString("id");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.equals(next, "children")) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        vf vfVar2 = new vf();
        vfVar2.f40309vf = strOptString3;
        if (this.f40297mj && TextUtils.equals("Video", strOptString)) {
            vfVar2.f40302a = strOptString + "V3";
        } else {
            vfVar2.f40302a = strOptString;
        }
        vfVar2.f40308t = jSONObject2;
        vfVar2.f40310w = vfVar;
        vfVar2.f40307mj = this.f40298t;
        vfVar2.f40305g = this.f40294fo;
        vfVar2.f40311y = this.f40296i;
        if (jSONObject2.has("i18n")) {
            vfVar2.f40303dt = jSONObject2.optJSONObject("i18n");
        }
        if (TextUtils.equals(strOptString, "CustomComponent")) {
            m42611vf(jSONObject, vfVar2.f40308t);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int i = 0;
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObject.has("type")) {
                    strOptString2 = jSONObject.optString("type");
                } else {
                    strOptString2 = jSONObject.optString("name");
                }
                String strM33684vf = C7716a.m33684vf(jSONObjectOptJSONObject.optString("id"), this.f40293dt);
                if (TextUtils.equals(strOptString2, DXMonitorConstant.DX_MONITOR_TEMPLATE)) {
                    JSONObject jSONObject3 = this.f40292a;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject(strM33684vf);
                        vfVarM42610vf = m42610vf(jSONObjectOptJSONObject, vfVar2);
                    } else {
                        vfVarM42610vf = null;
                    }
                } else {
                    vfVarM42610vf = m42610vf(jSONObjectOptJSONObject, vfVar2);
                }
                if (vfVarM42610vf != null) {
                    vfVarM42610vf.m42631a(m42613a(vfVarM42610vf));
                    vfVarM42610vf.m42640vf(m42619vf(vfVarM42610vf));
                }
                if (m42616t(vfVarM42610vf)) {
                    i++;
                    vfVar2.m42630a(vfVarM42610vf);
                } else if (vfVarM42610vf != null) {
                    vfVar2.m42637vf(i2 - i, vfVarM42610vf);
                }
            }
        }
        return vfVar2;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42619vf(vf vfVar) {
        JSONObject jSONObjectM42633i;
        if (vfVar == null || (jSONObjectM42633i = vfVar.m42633i()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectM42633i.optString("width"), DAttrConstant.MATCH_PARENT);
    }

    /* JADX INFO: renamed from: a */
    public boolean m42613a(vf vfVar) {
        JSONObject jSONObjectM42633i;
        if (vfVar == null || (jSONObjectM42633i = vfVar.m42633i()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectM42633i.optString("height"), DAttrConstant.MATCH_PARENT);
    }

    /* JADX INFO: renamed from: t */
    public boolean m42616t(vf vfVar) {
        JSONObject jSONObjectM42633i;
        if (vfVar == null || (jSONObjectM42633i = vfVar.m42633i()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectM42633i.optString("position"), AtomString.ATOM_EXT_absolute);
    }

    /* JADX INFO: renamed from: dt */
    public boolean m42614dt() {
        return this.f40297mj;
    }

    /* JADX INFO: renamed from: vf */
    private void m42611vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.f40300w == null || jSONObject2 == null) {
            return;
        }
        try {
            String strOptString = this.f40300w.optString(jSONObject2.optString(DXMsgConstant.DX_MSG_TARGET_ID));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("targetProps");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (TextUtils.equals(next, "events") && jSONObject3.has("events")) {
                        if (objOpt instanceof JSONArray) {
                            C7789a.m34311vf(jSONObject3.optJSONArray("events"), (JSONArray) objOpt);
                        }
                    } else {
                        jSONObject3.put(next, objOpt);
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", jSONArrayOptJSONArray);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m42608dt(vf vfVar) {
        return (vfVar == null || vfVar.f40308t == null) ? false : true;
    }

    /* JADX INFO: renamed from: com.byazt.nb.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 166, 147})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f40302a;

        /* JADX INFO: renamed from: dt */
        public JSONObject f40303dt;

        /* JADX INFO: renamed from: fo */
        public boolean f40304fo;

        /* JADX INFO: renamed from: g */
        public boolean f40305g;

        /* JADX INFO: renamed from: i */
        public LinkedList<vf> f40306i;

        /* JADX INFO: renamed from: mj */
        public String f40307mj;

        /* JADX INFO: renamed from: t */
        public JSONObject f40308t;

        /* JADX INFO: renamed from: vf */
        public String f40309vf;

        /* JADX INFO: renamed from: w */
        public vf f40310w;

        /* JADX INFO: renamed from: y */
        public String f40311y;

        /* JADX INFO: renamed from: z */
        public boolean f40312z;

        /* JADX INFO: renamed from: vf */
        public String m42636vf() {
            return this.f40309vf;
        }

        /* JADX INFO: renamed from: a */
        public String m42629a() {
            return this.f40307mj;
        }

        /* JADX INFO: renamed from: t */
        public boolean m42635t() {
            return this.f40305g;
        }

        /* JADX INFO: renamed from: dt */
        public String m42632dt() {
            return this.f40302a;
        }

        /* JADX INFO: renamed from: vf */
        public void m42639vf(String str) {
            this.f40302a = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m42640vf(boolean z) {
            this.f40304fo = z;
        }

        /* JADX INFO: renamed from: a */
        public void m42631a(boolean z) {
            this.f40312z = z;
        }

        /* JADX INFO: renamed from: i */
        public JSONObject m42633i() {
            return this.f40308t;
        }

        /* JADX INFO: renamed from: w */
        public List<vf> m42641w() {
            return this.f40306i;
        }

        /* JADX INFO: renamed from: vf */
        public void m42638vf(vf vfVar) {
            if (this.f40306i == null) {
                this.f40306i = new LinkedList<>();
            }
            this.f40306i.add(vfVar);
        }

        /* JADX INFO: renamed from: a */
        public void m42630a(vf vfVar) {
            if (this.f40306i == null) {
                this.f40306i = new LinkedList<>();
            }
            this.f40306i.addLast(vfVar);
        }

        /* JADX INFO: renamed from: vf */
        public void m42637vf(int i, vf vfVar) {
            if (this.f40306i == null) {
                this.f40306i = new LinkedList<>();
            }
            this.f40306i.add(i, vfVar);
        }

        /* JADX INFO: renamed from: mj */
        public JSONObject m42634mj() {
            return this.f40303dt;
        }

        public String toString() {
            return "UGNode{id='" + this.f40309vf + DinamicTokenizer.TokenSQ + ", name='" + this.f40302a + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }
}
