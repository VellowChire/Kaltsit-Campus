package com.byazt.p397gs;

import android.text.TextUtils;
import android.util.Pair;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 831, 16})
public class C8057vf {

    /* JADX INFO: renamed from: a */
    public String f34788a;

    /* JADX INFO: renamed from: dt */
    public List<vf> f34789dt;

    /* JADX INFO: renamed from: i */
    public a f34790i;

    /* JADX INFO: renamed from: t */
    public String f34791t;

    /* JADX INFO: renamed from: vf */
    public String f34792vf;

    /* JADX INFO: renamed from: w */
    public Map<String, C8057vf> f34793w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public Map<String, C8057vf> m36086vf() {
        return this.f34793w;
    }

    /* JADX INFO: renamed from: a */
    public String m36079a() {
        return this.f34792vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m36088vf(String str) {
        this.f34792vf = str;
    }

    /* JADX INFO: renamed from: t */
    public String m36084t() {
        return this.f34788a;
    }

    /* JADX INFO: renamed from: a */
    public void m36080a(String str) {
        this.f34788a = str;
    }

    /* JADX INFO: renamed from: dt */
    public String m36081dt() {
        return this.f34791t;
    }

    /* JADX INFO: renamed from: t */
    public void m36085t(String str) {
        this.f34791t = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m36087vf(a aVar) {
        this.f34790i = aVar;
    }

    /* JADX INFO: renamed from: i */
    public a m36082i() {
        return this.f34790i;
    }

    public List<vf> getResources() {
        if (this.f34789dt == null) {
            this.f34789dt = new ArrayList();
        }
        return this.f34789dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m36089vf(List<vf> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f34789dt = list;
    }

    /* JADX INFO: renamed from: w */
    public boolean mo32181w() {
        return (TextUtils.isEmpty(m36081dt()) || TextUtils.isEmpty(m36084t()) || TextUtils.isEmpty(m36079a())) ? false : true;
    }

    /* JADX INFO: renamed from: mj */
    public JSONObject m36083mj() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", m36079a());
            jSONObject.putOpt("version", m36084t());
            jSONObject.putOpt("main", m36081dt());
            JSONArray jSONArray = new JSONArray();
            if (getResources() != null) {
                for (vf vfVar : getResources()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", vfVar.m36100vf());
                    jSONObject2.putOpt("md5", vfVar.m36097a());
                    jSONObject2.putOpt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, Integer.valueOf(vfVar.m36099t()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.f34793w.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z = false;
                for (String str : this.f34793w.keySet()) {
                    C8057vf c8057vf = this.f34793w.get(str);
                    if (c8057vf != null) {
                        jSONObject3.put(str, c8057vf.m36083mj());
                        z = true;
                    }
                }
                if (z) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            a aVarM36082i = m36082i();
            if (aVarM36082i != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", aVarM36082i.f34796vf);
                jSONObject4.put("md5", aVarM36082i.f34794a);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> listM36092a = aVarM36082i.m36092a();
                if (listM36092a != null) {
                    for (Pair<String, String> pair : listM36092a) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put(AtomString.ATOM_EXT_map, jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public String mo32182y() {
        JSONObject jSONObjectM36083mj;
        if (!mo32181w() || (jSONObjectM36083mj = m36083mj()) == null) {
            return null;
        }
        return jSONObjectM36083mj.toString();
    }

    /* JADX INFO: renamed from: com.byazt.gs.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 831, 303})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f34797a;

        /* JADX INFO: renamed from: t */
        public int f34798t;

        /* JADX INFO: renamed from: vf */
        public String f34799vf;

        public boolean equals(Object obj) {
            String str;
            if (obj instanceof vf) {
                String str2 = this.f34799vf;
                if (str2 != null) {
                    vf vfVar = (vf) obj;
                    if (str2.equals(vfVar.m36100vf()) && (str = this.f34797a) != null && str.equals(vfVar.m36097a())) {
                        return true;
                    }
                }
                return false;
            }
            return super.equals(obj);
        }

        /* JADX INFO: renamed from: vf */
        public String m36100vf() {
            return this.f34799vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m36102vf(String str) {
            this.f34799vf = str;
        }

        /* JADX INFO: renamed from: a */
        public String m36097a() {
            return this.f34797a;
        }

        /* JADX INFO: renamed from: a */
        public void m36098a(String str) {
            this.f34797a = str;
        }

        /* JADX INFO: renamed from: t */
        public int m36099t() {
            return this.f34798t;
        }

        /* JADX INFO: renamed from: vf */
        public void m36101vf(int i) {
            this.f34798t = i;
        }
    }

    /* JADX INFO: renamed from: com.byazt.gs.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 831, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f34794a;

        /* JADX INFO: renamed from: t */
        public List<Pair<String, String>> f34795t;

        /* JADX INFO: renamed from: vf */
        public String f34796vf;

        /* JADX INFO: renamed from: vf */
        public String m36094vf() {
            return this.f34796vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m36095vf(String str) {
            this.f34796vf = str;
        }

        /* JADX INFO: renamed from: a */
        public void m36093a(String str) {
            this.f34794a = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m36096vf(List<Pair<String, String>> list) {
            this.f34795t = list;
        }

        /* JADX INFO: renamed from: a */
        public List<Pair<String, String>> m36092a() {
            return this.f34795t;
        }
    }

    /* JADX INFO: renamed from: dt */
    public static C8057vf m36077dt(String str) {
        if (str == null) {
            return null;
        }
        try {
            return m36078vf(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8057vf m36078vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        C8057vf c8057vf = new C8057vf();
        c8057vf.m36088vf(jSONObject.optString("name"));
        c8057vf.m36080a(jSONObject.optString("version"));
        c8057vf.m36085t(jSONObject.optString("main"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                vf vfVar = new vf();
                vfVar.m36102vf(jSONObjectOptJSONObject2.optString("url"));
                vfVar.m36098a(jSONObjectOptJSONObject2.optString("md5"));
                vfVar.m36101vf(jSONObjectOptJSONObject2.optInt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL));
                arrayList.add(vfVar);
            }
        }
        c8057vf.m36089vf(arrayList);
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("engines");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    C8057vf c8057vfM36078vf = m36078vf(jSONObjectOptJSONObject3.optJSONObject(next));
                    if (c8057vfM36078vf != null) {
                        c8057vf.m36086vf().put(next, c8057vfM36078vf);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        if (jSONObject.has("resources_archive") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            a aVar = new a();
            aVar.m36095vf(jSONObjectOptJSONObject.optString("url"));
            aVar.m36093a(jSONObjectOptJSONObject.optString("md5"));
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(AtomString.ATOM_EXT_map);
            if (jSONObjectOptJSONObject4 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    arrayList2.add(new Pair<>(next2, jSONObjectOptJSONObject4.optString(next2)));
                }
                aVar.m36096vf(arrayList2);
            }
            c8057vf.m36087vf(aVar);
        }
        if (c8057vf.mo32181w()) {
            return c8057vf;
        }
        return null;
    }
}
