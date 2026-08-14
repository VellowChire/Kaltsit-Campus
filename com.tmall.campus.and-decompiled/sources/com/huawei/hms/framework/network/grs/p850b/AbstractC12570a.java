package com.huawei.hms.framework.network.grs.p850b;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.C12606a;
import com.huawei.hms.framework.network.grs.local.model.C12607b;
import com.huawei.hms.framework.network.grs.local.model.C12608c;
import com.huawei.hms.framework.network.grs.local.model.C12609d;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import com.huawei.hms.framework.network.grs.p854d.C12601c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.b.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12570a {

    /* JADX INFO: renamed from: a */
    protected C12606a f53144a;

    /* JADX INFO: renamed from: b */
    protected List<C12607b> f53145b;

    /* JADX INFO: renamed from: c */
    protected Map<String, String> f53146c = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: d */
    protected boolean f53147d = false;

    /* JADX INFO: renamed from: e */
    protected boolean f53148e = false;

    /* JADX INFO: renamed from: f */
    protected Set<String> f53149f = new HashSet(16);

    /* JADX INFO: renamed from: a */
    private int m56500a(Context context) {
        int i = -1;
        try {
            String[] list = context.getAssets().list("");
            if (list != null && list.length > 0) {
                for (String str : list) {
                    if (Pattern.matches("^grs_sdk_global_route_config_[a-zA-Z]+\\.json$", str) && m56504g(C12601c.m56646a(str, context)) == 0) {
                        Logger.m56457i("AbstractLocalManager", "load SDK_CONFIG_FILE sucess.");
                        i = 0;
                    }
                }
            }
        } catch (IOException unused) {
            Logger.m56461w("AbstractLocalManager", "list assets files fail,please check if according to our standard config json files.");
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    private int m56501a(String str, Context context) {
        if (m56503f(C12601c.m56646a(str, context)) != 0) {
            return -1;
        }
        Logger.m56457i("AbstractLocalManager", "load APP_CONFIG_FILE success.");
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, String> m56502a(List<C12607b> list, GrsBaseInfo grsBaseInfo, String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        concurrentHashMap.put("no_route_country", "no-country");
        for (C12607b c12607b : list) {
            if (c12607b.m56659a().contains(grsBaseInfo.getIssueCountry())) {
                concurrentHashMap.put(grsBaseInfo.getIssueCountry(), c12607b.m56662b());
            }
            if (c12607b.m56659a().contains(grsBaseInfo.getRegCountry())) {
                concurrentHashMap.put(grsBaseInfo.getRegCountry(), c12607b.m56662b());
            }
            if (c12607b.m56659a().contains(grsBaseInfo.getSerCountry())) {
                concurrentHashMap.put(grsBaseInfo.getSerCountry(), c12607b.m56662b());
            }
            if (c12607b.m56659a().contains(str)) {
                Logger.m56459v("AbstractLocalManager", "get countryGroupID from geoIp");
                concurrentHashMap.put(str, c12607b.m56662b());
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: f */
    private int m56503f(String str) {
        int iMo56512b;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (this.f53148e && (iMo56512b = mo56512b(str)) != 0) {
            return iMo56512b;
        }
        int iMo56505a = mo56505a(str);
        return iMo56505a != 0 ? iMo56505a : mo56518e(str);
    }

    /* JADX INFO: renamed from: g */
    private int m56504g(String str) {
        List<C12607b> list;
        int iM56515c;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return (!this.f53148e || !((list = this.f53145b) == null || list.isEmpty()) || (iM56515c = m56515c(str)) == 0) ? m56517d(str) : iM56515c;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo56505a(String str);

    /* JADX INFO: renamed from: a */
    public int m56506a(String str, Context context, boolean z) {
        if (m56501a(str, context) != 0 && z) {
            return -1;
        }
        m56500a(context);
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public C12606a m56507a() {
        return this.f53144a;
    }

    /* JADX INFO: renamed from: a */
    public String m56508a(Context context, C12566a c12566a, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z) {
        Map<String, String> mapM56510a = m56510a(context, c12566a, grsBaseInfo, str, z);
        if (mapM56510a != null) {
            return mapM56510a.get(str2);
        }
        Logger.m56463w("AbstractLocalManager", "addresses not found by routeby in local config{%s}", str);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0074 A[Catch: JSONException -> 0x0057, LOOP:1: B:34:0x006e->B:36:0x0074, LOOP_END, TryCatch #0 {JSONException -> 0x0057, blocks: (B:7:0x0010, B:8:0x0019, B:10:0x001f, B:12:0x002a, B:14:0x0033, B:16:0x003c, B:22:0x0052, B:28:0x005f, B:30:0x0066, B:34:0x006e, B:36:0x0074, B:37:0x0080, B:38:0x0089, B:19:0x004b, B:27:0x005b), top: B:45:0x0010 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<C12607b> m56509a(JSONArray jSONArray) {
        JSONArray jSONArray2;
        String str;
        HashSet hashSet;
        int i;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        try {
            ArrayList arrayList = new ArrayList(16);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                C12607b c12607b = new C12607b();
                c12607b.m56663b(jSONObject.getString("id"));
                c12607b.m56664c(jSONObject.getString("name"));
                c12607b.m56660a(jSONObject.getString("description"));
                if (jSONObject.has("countriesOrAreas")) {
                    str = "countriesOrAreas";
                } else {
                    if (!jSONObject.has("countries")) {
                        Logger.m56461w("AbstractLocalManager", "current country or area group has not config countries or areas.");
                        jSONArray2 = null;
                        hashSet = new HashSet(16);
                        if (jSONArray2 != null && jSONArray2.length() != 0) {
                            for (i = 0; i < jSONArray2.length(); i++) {
                                hashSet.add((String) jSONArray2.get(i));
                            }
                            c12607b.m56661a(hashSet);
                            arrayList.add(c12607b);
                        }
                        return new ArrayList();
                    }
                    str = "countries";
                }
                jSONArray2 = jSONObject.getJSONArray(str);
                hashSet = new HashSet(16);
                if (jSONArray2 != null) {
                    while (i < jSONArray2.length()) {
                    }
                    c12607b.m56661a(hashSet);
                    arrayList.add(c12607b);
                }
                return new ArrayList();
            }
            return arrayList;
        } catch (JSONException e) {
            Logger.m56462w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong.", e);
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m56510a(Context context, C12566a c12566a, GrsBaseInfo grsBaseInfo, String str, boolean z) {
        if (!this.f53147d) {
            return null;
        }
        C12606a c12606a = this.f53144a;
        if (c12606a == null) {
            Logger.m56461w("AbstractLocalManager", "application data is null.");
            return null;
        }
        C12608c c12608cM56653a = c12606a.m56653a(str);
        if (c12608cM56653a == null) {
            Logger.m56463w("AbstractLocalManager", "service not found in local config{%s}", str);
            return null;
        }
        String strM56528a = C12575f.m56528a(context, c12566a, c12608cM56653a.m56669b(), grsBaseInfo, z);
        if (strM56528a == null) {
            Logger.m56463w("AbstractLocalManager", "country not found by routeby in local config{%s}", c12608cM56653a.m56669b());
            return null;
        }
        List<C12607b> listM56666a = c12608cM56653a.m56666a();
        C12609d c12609dM56665a = c12608cM56653a.m56665a(((listM56666a == null || listM56666a.size() == 0) ? this.f53146c : m56502a(listM56666a, grsBaseInfo, strM56528a)).get(strM56528a));
        if (c12609dM56665a == null) {
            return null;
        }
        return c12609dM56665a.m56672a();
    }

    /* JADX INFO: renamed from: a */
    public void m56511a(GrsBaseInfo grsBaseInfo) {
        this.f53146c.put("no_route_country", "no-country");
        List<C12607b> list = this.f53145b;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C12607b c12607b : this.f53145b) {
            if (c12607b.m56659a().contains(grsBaseInfo.getIssueCountry())) {
                this.f53146c.put(grsBaseInfo.getIssueCountry(), c12607b.m56662b());
            }
            if (c12607b.m56659a().contains(grsBaseInfo.getRegCountry())) {
                this.f53146c.put(grsBaseInfo.getRegCountry(), c12607b.m56662b());
            }
            if (c12607b.m56659a().contains(grsBaseInfo.getSerCountry())) {
                this.f53146c.put(grsBaseInfo.getSerCountry(), c12607b.m56662b());
            }
        }
        this.f53145b = null;
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo56512b(String str);

    /* JADX INFO: renamed from: b */
    public Set<String> m56513b() {
        return this.f53149f;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060 A[PHI: r10
  0x0060: PHI (r10v5 java.lang.String) = (r10v0 java.lang.String), (r10v1 java.lang.String) binds: [B:17:0x005e, B:20:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2 A[PHI: r5
  0x00b2: PHI (r5v10 java.lang.String) = (r5v8 java.lang.String), (r5v9 java.lang.String) binds: [B:29:0x00b0, B:32:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m56514b(JSONArray jSONArray) {
        List<C12607b> listM56509a;
        String string;
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            C12608c c12608c = new C12608c();
            String string2 = jSONObject.getString("name");
            c12608c.m56670b(string2);
            if (!this.f53149f.contains(string2)) {
                this.f53149f.add(string2);
                if (this.f53148e) {
                    c12608c.m56671c(jSONObject.getString("routeBy"));
                    JSONArray jSONArray2 = jSONObject.getJSONArray("servings");
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray2.get(i2);
                        C12609d c12609d = new C12609d();
                        String str = "countryOrAreaGroup";
                        if (jSONObject2.has("countryOrAreaGroup")) {
                            string = jSONObject2.getString(str);
                        } else {
                            str = "countryGroup";
                            if (!jSONObject2.has("countryGroup")) {
                                Logger.m56459v("AbstractLocalManager", "maybe this service routeBy is unconditional.");
                                string = "no-country";
                            }
                        }
                        c12609d.m56673a(string);
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("addresses");
                        HashMap map = new HashMap(16);
                        Iterator<String> itKeys = jSONObject3.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObject3.getString(next));
                        }
                        c12609d.m56674a(map);
                        c12608c.m56667a(c12609d.m56675b(), c12609d);
                    }
                    String str2 = "countryOrAreaGroups";
                    if (jSONObject.has("countryOrAreaGroups")) {
                        listM56509a = m56509a(jSONObject.getJSONArray(str2));
                        c12608c.m56668a(listM56509a);
                        if (this.f53144a == null) {
                            this.f53144a = new C12606a();
                        }
                        this.f53144a.m56656a(string2, c12608c);
                    } else {
                        str2 = "countryGroups";
                        if (!jSONObject.has("countryGroups")) {
                            Logger.m56457i("AbstractLocalManager", "service use default countryOrAreaGroup");
                            listM56509a = null;
                        }
                        c12608c.m56668a(listM56509a);
                        if (this.f53144a == null) {
                        }
                        this.f53144a.m56656a(string2, c12608c);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: JSONException -> 0x0028, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0028, blocks: (B:3:0x0010, B:8:0x0023, B:16:0x0033, B:6:0x001d, B:13:0x002c), top: B:21:0x0010 }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m56515c(String str) {
        JSONArray jSONArray;
        String str2 = "countryGroups";
        this.f53145b = new ArrayList(16);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("countryOrAreaGroups")) {
                if (!jSONObject.has("countryGroups")) {
                    Logger.m56454e("AbstractLocalManager", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    return -1;
                }
                this.f53145b.addAll(m56509a(jSONArray));
                return 0;
            }
            str2 = "countryOrAreaGroups";
            jSONArray = jSONObject.getJSONArray(str2);
            if (jSONArray != null) {
            }
        } catch (JSONException e) {
            Logger.m56462w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong.", e);
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m56516c() {
        return this.f53147d;
    }

    /* JADX INFO: renamed from: d */
    public int m56517d(String str) {
        try {
            m56514b(new JSONObject(str).getJSONArray("services"));
            return 0;
        } catch (JSONException e) {
            Logger.m56462w("AbstractLocalManager", "parse 2.0 services failed maybe because of json style.please check!", e);
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo56518e(String str);
}
