package com.anythink.core.common.p121h;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.ai */
/* JADX INFO: loaded from: classes2.dex */
public final class C4610ai extends AbstractC4609ah {

    /* JADX INFO: renamed from: a */
    private int f12518a;

    /* JADX INFO: renamed from: b */
    private long f12519b;

    /* JADX INFO: renamed from: c */
    private int f12520c;

    /* JADX INFO: renamed from: d */
    private String f12521d;

    /* JADX INFO: renamed from: e */
    private Map<Integer, C4612ak> f12522e;

    /* JADX INFO: renamed from: f */
    private List<C4611aj> f12523f;

    /* JADX INFO: renamed from: g */
    private List<C4611aj> f12524g;

    private C4610ai() {
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00eb  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4610ai m8977a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONArray jSONArrayOptJSONArray;
        C4610ai c4610ai = new C4610ai();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("e_cwf");
            if (jSONObjectOptJSONObject != null) {
                c4610ai.f12521d = jSONObjectOptJSONObject.optString("oe_ids");
                c4610ai.f12518a = jSONObjectOptJSONObject.optInt("ss_sw");
                c4610ai.f12520c = jSONObjectOptJSONObject.optInt("sd_sw");
                c4610ai.f12519b = jSONObjectOptJSONObject.optLong("dt");
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("oe");
                if (jSONObjectOptJSONObject2 != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        C4612ak c4612ak = new C4612ak();
                        String next = itKeys.next();
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                        if (jSONObjectOptJSONObject3 != null) {
                            c4612ak.m8997a(jSONObjectOptJSONObject3.optLong("t"));
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("c");
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("c_m");
                            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                                HashMap map = new HashMap();
                                int i = 0;
                                while (i < jSONArrayOptJSONArray2.length()) {
                                    String strOptString = jSONArrayOptJSONArray2.optString(i);
                                    copyOnWriteArrayList.add(strOptString);
                                    if (TextUtils.isEmpty(strOptString) || jSONObjectOptJSONObject4 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray(strOptString)) == null || jSONArrayOptJSONArray.length() <= 0) {
                                        jSONObject3 = jSONObjectOptJSONObject2;
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        int i2 = 0;
                                        while (i2 < jSONArrayOptJSONArray.length()) {
                                            Object obj = jSONArrayOptJSONArray.get(i2);
                                            JSONObject jSONObject4 = jSONObjectOptJSONObject2;
                                            if ((obj instanceof String) && !TextUtils.isEmpty((CharSequence) obj)) {
                                                arrayList.add((String) obj);
                                            }
                                            i2++;
                                            jSONObjectOptJSONObject2 = jSONObject4;
                                        }
                                        jSONObject3 = jSONObjectOptJSONObject2;
                                        if (!arrayList.isEmpty()) {
                                            map.put(strOptString, arrayList);
                                        }
                                    }
                                    i++;
                                    jSONObjectOptJSONObject2 = jSONObject3;
                                }
                                jSONObject2 = jSONObjectOptJSONObject2;
                                c4612ak.m8998a(copyOnWriteArrayList);
                                if (!map.isEmpty()) {
                                    c4612ak.m8999a(map);
                                }
                            }
                        }
                        int i3 = Integer.parseInt(next);
                        c4612ak.m8996a(i3);
                        concurrentHashMap.put(Integer.valueOf(i3), c4612ak);
                        jSONObjectOptJSONObject2 = jSONObject2;
                    }
                }
                c4610ai.f12522e = concurrentHashMap;
            }
        } catch (Throwable unused) {
        }
        return c4610ai;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8979a() {
        return TextUtils.isEmpty(this.f12521d);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8982b() {
        return this.f12518a == 1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8980a(long j) {
        return j > 0 && System.currentTimeMillis() - j < this.f12519b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8983c() {
        return this.f12520c == 1;
    }

    /* JADX INFO: renamed from: d */
    public final List<C4611aj> m8984d() {
        return this.f12523f;
    }

    /* JADX INFO: renamed from: e */
    public final Map<Integer, C4612ak> m8985e() {
        return this.f12522e;
    }

    /* JADX INFO: renamed from: a */
    public final void m8978a(List<C4611aj> list) {
        this.f12523f = list;
    }

    /* JADX INFO: renamed from: b */
    public final void m8981b(List<C4611aj> list) {
        this.f12524g = list;
    }

    /* JADX INFO: renamed from: f */
    public final List<C4611aj> m8986f() {
        return this.f12524g;
    }

    /* JADX INFO: renamed from: g */
    public final String m8987g() {
        return this.f12521d;
    }
}
