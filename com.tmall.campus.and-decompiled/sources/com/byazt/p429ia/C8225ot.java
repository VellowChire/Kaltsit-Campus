package com.byazt.p429ia;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.p429ia.InterfaceC8234z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ia.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 5})
public class C8225ot {

    /* JADX INFO: renamed from: a */
    public final LruCache<String, t> f35920a;

    /* JADX INFO: renamed from: dt */
    public final String f35921dt;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8234z.vf f35923t;

    /* JADX INFO: renamed from: vf */
    public final Map<String, List<a>> f35924vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public volatile boolean f35922i = false;

    /* JADX INFO: renamed from: com.byazt.ia.ot$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 888, 1424})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public EnumC8226p f35927a;

        /* JADX INFO: renamed from: dt */
        public List<String> f35928dt;

        /* JADX INFO: renamed from: t */
        public List<String> f35929t;

        /* JADX INFO: renamed from: vf */
        public Pattern f35930vf;

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.byazt.ia.ot$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 888, 1427})
    public static final class t {

        /* JADX INFO: renamed from: vf */
        public EnumC8226p f35933vf = EnumC8226p.PUBLIC;

        /* JADX INFO: renamed from: a */
        public Set<String> f35931a = new HashSet();

        /* JADX INFO: renamed from: t */
        public Set<String> f35932t = new HashSet();
    }

    @WorkerThread
    public C8225ot(String str, int i, InterfaceC8234z.vf vfVar, final Executor executor, JSONObject jSONObject) {
        this.f35921dt = str;
        if (i <= 0) {
            this.f35920a = new LruCache<>(16);
        } else {
            this.f35920a = new LruCache<>(i);
        }
        this.f35923t = vfVar;
        if (jSONObject == null) {
            m37334dt(str);
            new Object() { // from class: com.byazt.ia.ot.1
            };
        } else {
            update(jSONObject);
        }
    }

    public void update(JSONObject jSONObject) {
        m37337vf(jSONObject);
        m37334dt(this.f35921dt);
    }

    /* JADX INFO: renamed from: vf */
    public t m37338vf(String str, Set<String> set) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        String string = new Uri.Builder().scheme(scheme).authority(authority).path(uri.getPath()).toString();
        t tVar = new t();
        if (authority == null || authority.isEmpty()) {
            tVar.f35933vf = EnumC8226p.PUBLIC;
            return tVar;
        }
        for (String str2 : set) {
            if (authority.equals(str2) || authority.endsWith(".".concat(String.valueOf(str2)))) {
                tVar.f35933vf = EnumC8226p.PRIVATE;
                return tVar;
            }
        }
        t tVar2 = this.f35920a.get(string);
        return tVar2 != null ? tVar2 : m37336vf(string);
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    private void m37337vf(JSONObject jSONObject) {
        this.f35924vf.clear();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                LinkedList linkedList = new LinkedList();
                this.f35924vf.put(next, linkedList);
                for (int i = 0; i < jSONArray.length(); i++) {
                    linkedList.add(m37332a(jSONArray.getJSONObject(i)));
                }
            }
        } catch (JSONException e) {
            C8217g.m37308a("Parse configurations failed, response: " + jSONObject.toString(), e);
        }
        this.f35922i = true;
    }

    /* JADX INFO: renamed from: vf */
    private t m37336vf(String str) throws vf {
        t tVar = new t();
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        String strM37333a = m37333a(authority);
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(authority) || strM37333a == null) {
            tVar.f35933vf = EnumC8226p.PUBLIC;
            return tVar;
        }
        List<a> listM37335t = m37335t(strM37333a);
        if (listM37335t == null) {
            return tVar;
        }
        for (a aVar : listM37335t) {
            if (aVar.f35930vf.matcher(str).find()) {
                if (aVar.f35927a.compareTo(tVar.f35933vf) >= 0) {
                    tVar.f35933vf = aVar.f35927a;
                }
                tVar.f35931a.addAll(aVar.f35929t);
                tVar.f35932t.addAll(aVar.f35928dt);
            }
        }
        this.f35920a.put(str, tVar);
        return tVar;
    }

    /* JADX INFO: renamed from: com.byazt.ia.ot$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 888, 1102})
    public static class vf extends IllegalStateException {
        public vf(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m37333a(String str) {
        String[] strArrSplit;
        int length;
        if (str == null || (length = (strArrSplit = str.split("[.]")).length) < 2) {
            return null;
        }
        if (length == 2) {
            return str;
        }
        return strArrSplit[length - 2] + "." + strArrSplit[length - 1];
    }

    /* JADX INFO: renamed from: t */
    private List<a> m37335t(String str) throws vf {
        if (!this.f35922i) {
            throw new vf("Permission config is outdated!");
        }
        return this.f35924vf.get(str);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    private static a m37332a(JSONObject jSONObject) throws JSONException {
        a aVar = new a();
        aVar.f35930vf = Pattern.compile(jSONObject.getString("pattern"));
        aVar.f35927a = EnumC8226p.m37339vf(jSONObject.getString("group"));
        aVar.f35929t = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("included_methods");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                aVar.f35929t.add(jSONArrayOptJSONArray.getString(i));
            }
        }
        aVar.f35928dt = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("excluded_methods");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                aVar.f35928dt.add(jSONArrayOptJSONArray2.getString(i2));
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: dt */
    private static String m37334dt(String str) {
        return "com.bytedance.ies.web.jsbridge2.PermissionConfig.".concat(String.valueOf(str));
    }
}
