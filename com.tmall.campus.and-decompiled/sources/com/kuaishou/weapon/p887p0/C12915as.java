package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.as */
/* JADX INFO: loaded from: classes5.dex */
public class C12915as extends C12982de {

    /* JADX INFO: renamed from: a */
    private JSONObject f54226a;

    public C12915as(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                Engine engine = Engine.getInstance(context);
                int iIntValue = Integer.valueOf(C12959ci.f54366d).intValue();
                String strM58148a = m58148a(context);
                if (TextUtils.isEmpty(strM58148a)) {
                    return;
                }
                String strEopq = engine.eopq(iIntValue, 0, i, strM58148a);
                if (TextUtils.isEmpty(strEopq)) {
                    return;
                }
                this.f54226a = new JSONObject(strEopq);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58150a() {
        return this.f54226a;
    }

    /* JADX INFO: renamed from: a */
    public String m58149a(String str) {
        JSONObject jSONObject = this.f54226a;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m58151b(String str) {
        JSONObject jSONObject = this.f54226a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            return !TextUtils.isEmpty(string) ? string.replace("\n", "").replace("\t", TextNode.PADDING_TEXT) : string;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONArray m58152c(String str) {
        JSONObject jSONObject = this.f54226a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string) || string.length() <= 3) {
                return null;
            }
            String strReplaceAll = string.replaceAll("\\n", "");
            if (!TextUtils.isEmpty(strReplaceAll)) {
                string = strReplaceAll;
            }
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() > 1) {
                return jSONArray;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m58153d(String str) {
        JSONObject jSONObject = this.f54226a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string) || string.length() <= 2) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(string);
            if (jSONObject2.length() > 1) {
                return jSONObject2;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public String m58154e(String str) {
        JSONObject jSONObject = this.f54226a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            if (string.length() > 2) {
                return string;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m58148a(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            C12996h c12996hM58591a = C12996h.m58591a(context, "re_po_rt");
            sb.append(c12996hM58591a.m58601b(C12981dd.f54539aa, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54509X, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54507V, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54511Z, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54540ab, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54548aj, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54510Y, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54506U, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54551am, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54549ak, 1));
            sb.append(c12996hM58591a.m58601b(C12981dd.f54550al, 1));
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
