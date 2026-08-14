package com.huawei.hms.framework.network.grs.p850b;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.model.C12606a;
import com.huawei.hms.framework.network.grs.local.model.C12607b;
import com.huawei.hms.framework.network.grs.local.model.C12608c;
import com.huawei.hms.framework.network.grs.local.model.C12609d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.b.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12572c extends AbstractC12570a {
    public C12572c(Context context, boolean z) {
        this.f53148e = z;
        if (m56506a("grs_sdk_global_route_config.json", context, false) == 0) {
            this.f53147d = true;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.p850b.AbstractC12570a
    /* JADX INFO: renamed from: a */
    public int mo56505a(String str) {
        this.f53144a = new C12606a();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("application");
            String string = jSONObject.getString("name");
            long j = jSONObject.getLong("cacheControl");
            JSONArray jSONArray = jSONObject.getJSONArray("services");
            this.f53144a.m56658b(string);
            this.f53144a.m56655a(j);
            if (jSONArray != null) {
                if (jSONArray.length() != 0) {
                    return 0;
                }
            }
            return -1;
        } catch (JSONException e) {
            Logger.m56462w("LocalManagerV1", "parse appbean failed maybe json style is wrong.", e);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076 A[Catch: JSONException -> 0x0059, LOOP:1: B:32:0x0070->B:34:0x0076, LOOP_END, TryCatch #0 {JSONException -> 0x0059, blocks: (B:7:0x0010, B:8:0x001b, B:10:0x0021, B:12:0x0035, B:14:0x003e, B:20:0x0054, B:26:0x0061, B:28:0x0068, B:32:0x0070, B:34:0x0076, B:35:0x0082, B:36:0x0089, B:17:0x004d, B:25:0x005d), top: B:43:0x0010 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<C12607b> m56527a(JSONArray jSONArray, JSONObject jSONObject) {
        JSONArray jSONArray2;
        String str;
        HashSet hashSet;
        int i;
        if (jSONObject == null || jSONObject.length() == 0) {
            return new ArrayList();
        }
        try {
            ArrayList arrayList = new ArrayList(16);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C12607b c12607b = new C12607b();
                c12607b.m56663b(next);
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                c12607b.m56664c(jSONObject2.getString("name"));
                c12607b.m56660a(jSONObject2.getString("description"));
                if (jSONObject2.has("countriesOrAreas")) {
                    str = "countriesOrAreas";
                } else {
                    if (!jSONObject2.has("countries")) {
                        Logger.m56461w("LocalManagerV1", "current country or area group has not config countries or areas.");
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
                jSONArray2 = jSONObject2.getJSONArray(str);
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
            Logger.m56462w("LocalManagerV1", "parse countryGroups failed maybe json style is wrong.", e);
            return new ArrayList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[Catch: JSONException -> 0x002d, TryCatch #0 {JSONException -> 0x002d, blocks: (B:3:0x0014, B:8:0x0028, B:16:0x0039, B:18:0x0040, B:19:0x0044, B:21:0x004a, B:23:0x005e, B:25:0x0067, B:31:0x007d, B:35:0x0088, B:37:0x008f, B:41:0x0097, B:43:0x009d, B:44:0x00a9, B:28:0x0076, B:34:0x0084, B:6:0x0022, B:13:0x0032), top: B:50:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d A[Catch: JSONException -> 0x002d, LOOP:1: B:41:0x0097->B:43:0x009d, LOOP_END, TryCatch #0 {JSONException -> 0x002d, blocks: (B:3:0x0014, B:8:0x0028, B:16:0x0039, B:18:0x0040, B:19:0x0044, B:21:0x004a, B:23:0x005e, B:25:0x0067, B:31:0x007d, B:35:0x0088, B:37:0x008f, B:41:0x0097, B:43:0x009d, B:44:0x00a9, B:28:0x0076, B:34:0x0084, B:6:0x0022, B:13:0x0032), top: B:50:0x0014 }] */
    @Override // com.huawei.hms.framework.network.grs.p850b.AbstractC12570a
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo56512b(String str) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        String str2;
        HashSet hashSet;
        int i;
        String str3 = "countryGroups";
        this.f53145b = new ArrayList(16);
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (!jSONObject2.has("countryOrAreaGroups")) {
                if (!jSONObject2.has("countryGroups")) {
                    Logger.m56454e("LocalManagerV1", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    return -1;
                }
                if (jSONObject.length() != 0) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        C12607b c12607b = new C12607b();
                        c12607b.m56663b(next);
                        JSONObject jSONObject3 = jSONObject.getJSONObject(next);
                        c12607b.m56664c(jSONObject3.getString("name"));
                        c12607b.m56660a(jSONObject3.getString("description"));
                        if (jSONObject3.has("countriesOrAreas")) {
                            str2 = "countriesOrAreas";
                        } else {
                            if (!jSONObject3.has("countries")) {
                                Logger.m56461w("LocalManagerV1", "current country or area group has not config countries or areas.");
                                jSONArray = null;
                                hashSet = new HashSet(16);
                                if (jSONArray != null && jSONArray.length() != 0) {
                                    for (i = 0; i < jSONArray.length(); i++) {
                                        hashSet.add((String) jSONArray.get(i));
                                    }
                                    c12607b.m56661a(hashSet);
                                    this.f53145b.add(c12607b);
                                }
                                return -1;
                            }
                            str2 = "countries";
                        }
                        jSONArray = jSONObject3.getJSONArray(str2);
                        hashSet = new HashSet(16);
                        if (jSONArray != null) {
                            while (i < jSONArray.length()) {
                            }
                            c12607b.m56661a(hashSet);
                            this.f53145b.add(c12607b);
                        }
                        return -1;
                    }
                }
                return 0;
            }
            str3 = "countryOrAreaGroups";
            jSONObject = jSONObject2.getJSONObject(str3);
            if (jSONObject != null) {
            }
        } catch (JSONException e) {
            Logger.m56462w("LocalManagerV1", "parse countrygroup failed maybe json style is wrong.", e);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1 A[Catch: JSONException -> 0x007b, LOOP:2: B:35:0x009b->B:37:0x00a1, LOOP_END, TryCatch #0 {JSONException -> 0x007b, blocks: (B:3:0x000c, B:5:0x0015, B:6:0x001d, B:8:0x0024, B:10:0x003a, B:12:0x0043, B:14:0x0049, B:16:0x0052, B:17:0x0056, B:19:0x005c, B:25:0x0076, B:32:0x0085, B:34:0x008a, B:35:0x009b, B:37:0x00a1, B:38:0x00b9, B:22:0x006f, B:30:0x0080, B:39:0x00cc, B:41:0x00d7, B:45:0x00e6, B:49:0x00f0, B:51:0x00f7, B:52:0x00fe, B:42:0x00dc, B:44:0x00e2, B:48:0x00ed), top: B:57:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f7 A[Catch: JSONException -> 0x007b, TryCatch #0 {JSONException -> 0x007b, blocks: (B:3:0x000c, B:5:0x0015, B:6:0x001d, B:8:0x0024, B:10:0x003a, B:12:0x0043, B:14:0x0049, B:16:0x0052, B:17:0x0056, B:19:0x005c, B:25:0x0076, B:32:0x0085, B:34:0x008a, B:35:0x009b, B:37:0x00a1, B:38:0x00b9, B:22:0x006f, B:30:0x0080, B:39:0x00cc, B:41:0x00d7, B:45:0x00e6, B:49:0x00f0, B:51:0x00f7, B:52:0x00fe, B:42:0x00dc, B:44:0x00e2, B:48:0x00ed), top: B:57:0x000c }] */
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
    @Override // com.huawei.hms.framework.network.grs.p850b.AbstractC12570a
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo56518e(String str) {
        JSONObject jSONObject;
        String string;
        String str2;
        Iterator<String> itKeys;
        String str3 = "countryGroup";
        String str4 = "countryOrAreaGroup";
        try {
            JSONObject jSONObject2 = new JSONObject(str).getJSONObject("services");
            Iterator<String> itKeys2 = jSONObject2.keys();
            while (true) {
                int i = 0;
                if (!itKeys2.hasNext()) {
                    return 0;
                }
                String next = itKeys2.next();
                C12608c c12608c = new C12608c();
                c12608c.m56670b(next);
                if (!this.f53149f.contains(next)) {
                    this.f53149f.add(next);
                    if (this.f53148e) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
                        c12608c.m56671c(jSONObject3.getString("routeBy"));
                        JSONArray jSONArray = jSONObject3.getJSONArray("servings");
                        while (i < jSONArray.length()) {
                            JSONObject jSONObject4 = (JSONObject) jSONArray.get(i);
                            C12609d c12609d = new C12609d();
                            if (jSONObject4.has(str4)) {
                                str2 = str4;
                            } else if (jSONObject4.has(str3)) {
                                str2 = str3;
                            } else {
                                Logger.m56459v("LocalManagerV1", "maybe this service routeBy is unconditional.");
                                string = "no-country";
                                c12609d.m56673a(string);
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("addresses");
                                String str5 = str3;
                                HashMap map = new HashMap(16);
                                itKeys = jSONObject5.keys();
                                while (itKeys.hasNext()) {
                                    Iterator<String> it = itKeys;
                                    String next2 = itKeys.next();
                                    map.put(next2, jSONObject5.getString(next2));
                                    itKeys = it;
                                    str4 = str4;
                                }
                                c12609d.m56674a(map);
                                c12608c.m56667a(c12609d.m56675b(), c12609d);
                                i++;
                                str3 = str5;
                                str4 = str4;
                            }
                            string = jSONObject4.getString(str2);
                            c12609d.m56673a(string);
                            JSONObject jSONObject52 = jSONObject4.getJSONObject("addresses");
                            String str52 = str3;
                            HashMap map2 = new HashMap(16);
                            itKeys = jSONObject52.keys();
                            while (itKeys.hasNext()) {
                            }
                            c12609d.m56674a(map2);
                            c12608c.m56667a(c12609d.m56675b(), c12609d);
                            i++;
                            str3 = str52;
                            str4 = str4;
                        }
                        String str6 = str3;
                        String str7 = str4;
                        List<C12607b> listM56527a = null;
                        if (jSONObject3.has("countryOrAreaGroups")) {
                            jSONObject = jSONObject3.getJSONObject("countryOrAreaGroups");
                        } else if (jSONObject3.has("countryGroups")) {
                            jSONObject = jSONObject3.getJSONObject("countryGroups");
                        } else {
                            Logger.m56459v("LocalManagerV1", "service use default countryOrAreaGroup");
                            c12608c.m56668a(listM56527a);
                            if (this.f53144a == null) {
                                this.f53144a = new C12606a();
                            }
                            this.f53144a.m56656a(next, c12608c);
                            str3 = str6;
                            str4 = str7;
                        }
                        listM56527a = m56527a((JSONArray) null, jSONObject);
                        c12608c.m56668a(listM56527a);
                        if (this.f53144a == null) {
                        }
                        this.f53144a.m56656a(next, c12608c);
                        str3 = str6;
                        str4 = str7;
                    }
                }
            }
        } catch (JSONException e) {
            Logger.m56462w("LocalManagerV1", "parse 1.0 services failed maybe because of json style.please check!", e);
            return -1;
        }
    }
}
