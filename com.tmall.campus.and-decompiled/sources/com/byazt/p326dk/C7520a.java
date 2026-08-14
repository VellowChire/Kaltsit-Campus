package com.byazt.p326dk;

import android.text.TextUtils;
import com.byazt.p397gs.C8057vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dk.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1839, 63})
public class C7520a extends C8057vf {
    public C7520a() {
    }

    public C7520a(C8057vf c8057vf) {
        if (c8057vf != null) {
            m36088vf(c8057vf.m36079a());
            m36080a(c8057vf.m36084t());
            m36089vf(c8057vf.getResources());
        }
    }

    @Override // com.byazt.p397gs.C8057vf
    /* JADX INFO: renamed from: w */
    public boolean mo32181w() {
        return (TextUtils.isEmpty(m36084t()) || TextUtils.isEmpty(m36079a())) ? false : true;
    }

    @Override // com.byazt.p397gs.C8057vf
    /* JADX INFO: renamed from: y */
    public String mo32182y() {
        if (!mo32181w()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", m36079a());
            jSONObject.putOpt("version", m36084t());
            JSONArray jSONArray = new JSONArray();
            if (getResources() != null) {
                for (C8057vf.vf vfVar : getResources()) {
                    if (vfVar != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("url", vfVar.m36100vf());
                        jSONObject2.putOpt("md5", vfVar.m36097a());
                        jSONObject2.putOpt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, Integer.valueOf(vfVar.m36099t()));
                        jSONArray.put(jSONObject2);
                    }
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static C7520a m32180i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m32179a(new JSONObject(str));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7520a m32179a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7520a c7520a = new C7520a();
        c7520a.m36088vf(jSONObject.optString("name"));
        c7520a.m36080a(jSONObject.optString("version"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    C8057vf.vf vfVar = new C8057vf.vf();
                    vfVar.m36102vf(jSONObjectOptJSONObject.optString("url"));
                    vfVar.m36098a(jSONObjectOptJSONObject.optString("md5"));
                    vfVar.m36101vf(jSONObjectOptJSONObject.optInt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL));
                    arrayList.add(vfVar);
                }
            }
        }
        c7520a.m36089vf(arrayList);
        if (c7520a.mo32181w()) {
            return c7520a;
        }
        return null;
    }
}
