package com.amap.api.col.p0933l;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.x */
/* JADX INFO: compiled from: FeatureManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4113x {

    /* JADX INFO: renamed from: a */
    public Map<String, Boolean> f7981a;

    /* JADX INFO: renamed from: b */
    public AtomicBoolean f7982b;

    public /* synthetic */ C4113x(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.x$a */
    /* JADX INFO: compiled from: FeatureManager.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static C4113x f7983a = new C4113x(0);
    }

    public C4113x() {
        this.f7981a = new ConcurrentHashMap();
        this.f7982b = new AtomicBoolean(false);
        m5614c();
    }

    /* JADX INFO: renamed from: a */
    public static C4113x m5610a() {
        return a.f7983a;
    }

    /* JADX INFO: renamed from: c */
    public final void m5614c() {
        this.f7981a.put("feature_mvt", Boolean.TRUE);
        Map<String, Boolean> map = this.f7981a;
        Boolean bool = Boolean.FALSE;
        map.put("feature_gltf", bool);
        this.f7981a.put("feature_terrain", bool);
    }

    /* JADX INFO: renamed from: a */
    public final void m5611a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("mvt_able");
        C3946fh.m4319a(strOptString, true);
        this.f7981a.put("feature_mvt", Boolean.valueOf(C3946fh.m4319a(strOptString, true)));
        this.f7981a.put("feature_gltf", Boolean.valueOf(C3946fh.m4319a(jSONObject.optString("gltf_able"), false)));
        this.f7981a.put("feature_terrain", Boolean.valueOf(C3946fh.m4319a(jSONObject.optString("terrain_able"), false)));
        this.f7982b.set(true);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5612a(String str) {
        if (this.f7981a.containsKey(str)) {
            return this.f7981a.get(str).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5613b() {
        return this.f7982b.get();
    }
}
