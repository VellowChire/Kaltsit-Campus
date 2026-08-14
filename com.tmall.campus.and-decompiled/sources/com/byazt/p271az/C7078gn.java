package com.byazt.p271az;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11129m;
import com.byazt.xlh.InterfaceC10749i;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.gn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1750})
public class C7078gn {

    /* JADX INFO: renamed from: a */
    public static final Set<t> f29071a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: vf */
    public static boolean f29073vf = false;

    /* JADX INFO: renamed from: t */
    public static final Object f29072t = new Object();

    /* JADX INFO: renamed from: com.byazt.az.gn$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo27982a(t tVar);

        /* JADX INFO: renamed from: vf */
        void mo27983vf(t tVar);
    }

    /* JADX INFO: renamed from: vf */
    public static void m27967vf(JSONObject jSONObject, vf vfVar) {
        if (jSONObject == null) {
            return;
        }
        C11129m.m54413vf().m54421vf(vfVar);
        f29073vf = jSONObject.optBoolean("h5_cache_resources_enable", false);
        m27962a(jSONObject, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public static Set<t> m27964vf() {
        return f29071a;
    }

    /* JADX INFO: renamed from: a */
    private static void m27962a(JSONObject jSONObject, final vf vfVar) {
        if (f29073vf) {
            final HashSet hashSet = new HashSet();
            String str = "h5_cache_resources";
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("h5_cache_resources");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        hashSet.add(new t(jSONObjectOptJSONObject));
                    }
                }
            }
            C8075y.m36204vf(new AbstractRunnableC10183mj(str) { // from class: com.byazt.az.gn.1
                @Override // java.lang.Runnable
                public void run() {
                    C11129m.m54413vf().m54422vf(hashSet, vfVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m27965vf(InterfaceC10749i interfaceC10749i) {
        synchronized (f29072t) {
            try {
                f29073vf = interfaceC10749i.get("h5_cache_resources_enable", false);
                JSONArray jSONArray = new JSONArray(interfaceC10749i.get("h5_cache_resources", ""));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        f29071a.add(new t(jSONObjectOptJSONObject));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m27960a(InterfaceC10749i interfaceC10749i) {
        interfaceC10749i.put("h5_cache_resources_enable", f29073vf);
    }

    /* JADX INFO: renamed from: vf */
    public static void m27966vf(InterfaceC10749i interfaceC10749i, t tVar) {
        synchronized (f29072t) {
            f29071a.add(tVar);
            m27963t(interfaceC10749i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m27961a(InterfaceC10749i interfaceC10749i, t tVar) {
        synchronized (f29072t) {
            f29071a.remove(tVar);
            m27963t(interfaceC10749i);
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m27963t(InterfaceC10749i interfaceC10749i) {
        JSONArray jSONArray = new JSONArray();
        final JSONObject jSONObject = new JSONObject();
        try {
            Set<t> set = f29071a;
            jSONObject.put("res_length", set.size());
            JSONArray jSONArray2 = new JSONArray();
            for (t tVar : set) {
                jSONArray.put(tVar.m27979i());
                StringBuilder sb = new StringBuilder();
                sb.append(tVar.f29088vf);
                sb.append("$");
                sb.append(tVar.f29086a);
                sb.append("$");
                sb.append(tVar.m27980t() == null ? "" : tVar.m27980t().m27974vf());
                jSONArray2.put(sb.toString());
            }
            jSONObject.put("res_infos", jSONArray2);
            C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.az.gn.2
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() {
                    C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("h5_resource_report");
                    c10935aM53397vf.m53378a(jSONObject.toString());
                    return c10935aM53397vf;
                }
            }, "h5_resource_report");
            interfaceC10749i.put("h5_cache_resources", jSONArray.toString());
        } catch (OutOfMemoryError e) {
            C10944h.m53426vf().m53489vf("h5_resource_oom", jSONObject, e);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.gn$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 2215})
    public static class t {

        /* JADX INFO: renamed from: a */
        public final String f29086a;

        /* JADX INFO: renamed from: t */
        public final List<dt> f29087t = new ArrayList();

        /* JADX INFO: renamed from: vf */
        public final String f29088vf;

        public t(JSONObject jSONObject) {
            this.f29088vf = jSONObject.optString("channel");
            this.f29086a = jSONObject.optString(AppManifest.MatchRule.PREFIX_TYPE);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resource");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        this.f29087t.add(new dt(jSONObjectOptJSONObject));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public String m27981vf() {
            return this.f29088vf;
        }

        /* JADX INFO: renamed from: a */
        public String m27977a() {
            return this.f29086a;
        }

        /* JADX INFO: renamed from: t */
        public dt m27980t() {
            if (this.f29087t.isEmpty()) {
                return null;
            }
            return this.f29087t.get(0);
        }

        /* JADX INFO: renamed from: dt */
        public String m27978dt() {
            String str = this.f29088vf;
            if (m27980t() == null) {
                return str;
            }
            return str + "$" + C8832w.m41168a(m27980t().m27971a());
        }

        public List<dt> getResources() {
            return this.f29087t;
        }

        /* JADX INFO: renamed from: i */
        public JSONObject m27979i() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("channel", this.f29088vf);
                jSONObject.put(AppManifest.MatchRule.PREFIX_TYPE, this.f29086a);
                JSONArray jSONArray = new JSONArray();
                Iterator<dt> it = this.f29087t.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m27972dt());
                }
                jSONObject.put("resource", jSONArray);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            return jSONObject;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                t tVar = (t) obj;
                if (!Objects.equals(this.f29088vf, tVar.f29088vf) || !Objects.equals(this.f29086a, tVar.f29086a)) {
                    return false;
                }
                dt dtVarM27980t = m27980t();
                dt dtVarM27980t2 = tVar.m27980t();
                if (dtVarM27980t != null && dtVarM27980t2 != null) {
                    return Objects.equals(dtVarM27980t.m27974vf(), dtVarM27980t2.m27974vf()) && Objects.equals(dtVarM27980t.m27971a(), dtVarM27980t2.m27971a());
                }
                if (dtVarM27980t == dtVarM27980t2) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            String str = this.f29088vf;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f29086a;
            int iHashCode2 = iHashCode + (str2 != null ? str2.hashCode() : 0);
            dt dtVarM27980t = m27980t();
            if (dtVarM27980t == null) {
                return iHashCode2;
            }
            String strM27974vf = dtVarM27980t.m27974vf();
            String strM27971a = dtVarM27980t.m27971a();
            return (((iHashCode2 * 31) + (strM27974vf != null ? strM27974vf.hashCode() : 0)) * 31) + (strM27971a != null ? strM27971a.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.gn$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 1835})
    public static class dt {

        /* JADX INFO: renamed from: a */
        public final String f29083a;

        /* JADX INFO: renamed from: t */
        public final List<a> f29084t = new ArrayList();

        /* JADX INFO: renamed from: vf */
        public final String f29085vf;

        public dt(JSONObject jSONObject) {
            this.f29085vf = jSONObject.optString("resource_url");
            this.f29083a = jSONObject.optString("content_hash");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channel_resource_list");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        this.f29084t.add(new a(jSONObjectOptJSONObject));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public String m27974vf() {
            return this.f29085vf;
        }

        /* JADX INFO: renamed from: a */
        public String m27971a() {
            return this.f29083a;
        }

        /* JADX INFO: renamed from: t */
        public List<a> m27973t() {
            return this.f29084t;
        }

        /* JADX INFO: renamed from: dt */
        public JSONObject m27972dt() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("resource_url", this.f29085vf);
                jSONObject.put("content_hash", this.f29083a);
                JSONArray jSONArray = new JSONArray();
                Iterator<a> it = this.f29084t.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m27969t());
                }
                jSONObject.put("channel_resource_list", jSONArray);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.gn$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_LOCATION_OBJECT})
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f29077a;

        /* JADX INFO: renamed from: dt */
        public final String f29078dt;

        /* JADX INFO: renamed from: i */
        public final String f29079i;

        /* JADX INFO: renamed from: t */
        public final String f29080t;

        /* JADX INFO: renamed from: vf */
        public final long f29081vf;

        /* JADX INFO: renamed from: w */
        public final String f29082w;

        public a(JSONObject jSONObject) {
            this.f29081vf = jSONObject.optLong("size", 0L);
            this.f29077a = jSONObject.optString("md5");
            this.f29080t = jSONObject.optString("content_hash");
            this.f29078dt = jSONObject.optString("url");
            this.f29079i = jSONObject.optString("mime_type");
            this.f29082w = jSONObject.optString("file_name");
        }

        /* JADX INFO: renamed from: vf */
        public String m27970vf() {
            return this.f29079i;
        }

        /* JADX INFO: renamed from: a */
        public String m27968a() {
            return this.f29082w;
        }

        /* JADX INFO: renamed from: t */
        public JSONObject m27969t() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("size", this.f29081vf);
                jSONObject.put("md5", this.f29077a);
                jSONObject.put("content_hash", this.f29080t);
                jSONObject.put("mime_type", this.f29079i);
                jSONObject.put("file_name", this.f29082w);
                jSONObject.put("url", this.f29078dt);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            return jSONObject;
        }
    }
}
