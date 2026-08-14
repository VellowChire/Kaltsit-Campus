package com.amap.api.col.p0933l;

import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.gb */
/* JADX INFO: compiled from: AMapLogEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3967gb {

    /* JADX INFO: renamed from: a */
    public static int f6984a = 1;

    /* JADX INFO: renamed from: b */
    public static int f6985b = 2;

    /* JADX INFO: renamed from: c */
    public String f6986c;

    /* JADX INFO: renamed from: d */
    public int f6987d;

    /* JADX INFO: renamed from: e */
    public long f6988e = System.currentTimeMillis();

    /* JADX INFO: renamed from: f */
    public String f6989f;

    public C3967gb(int i, String str, String str2) {
        this.f6986c = str2;
        this.f6987d = i;
        this.f6989f = str;
    }

    /* JADX INFO: renamed from: a */
    public static C3967gb m4640a(String str, String str2) {
        return new C3967gb(f6984a, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static C3967gb m4644b(String str, String str2) {
        return new C3967gb(f6985b, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final int m4646a() {
        return this.f6987d;
    }

    /* JADX INFO: renamed from: b */
    public final String m4647b() {
        new JSONObject();
        return this.f6986c;
    }

    /* JADX INFO: renamed from: d */
    public final String m4649d() {
        return this.f6989f;
    }

    /* JADX INFO: renamed from: c */
    public final String m4648c() {
        return m4641a(this.f6987d);
    }

    /* JADX INFO: renamed from: a */
    public static String m4641a(int i) {
        if (i == f6985b) {
            return "error";
        }
        return ApiConstants.ApiField.INFO;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4643a(C3967gb c3967gb) {
        return (c3967gb == null || TextUtils.isEmpty(c3967gb.m4647b())) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static String m4645b(C3967gb c3967gb) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ApiConstants.ApiField.INFO, c3967gb.m4647b());
            jSONObject.put("session", c3967gb.m4649d());
            jSONObject.put("timestamp", c3967gb.f6988e);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4642a(List<C3967gb> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<C3967gb> it = list.iterator();
                    while (it.hasNext()) {
                        String strM4645b = m4645b(it.next());
                        if (!TextUtils.isEmpty(strM4645b)) {
                            jSONArray.put(strM4645b);
                        }
                    }
                    return jSONArray.toString();
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }
}
