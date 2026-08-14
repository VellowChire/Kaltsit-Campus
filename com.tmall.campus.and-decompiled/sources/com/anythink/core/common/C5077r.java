package com.anythink.core.common;

import android.content.Context;
import com.anythink.network.myoffer.MyOfferAPI;
import java.lang.reflect.Method;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.r */
/* JADX INFO: loaded from: classes2.dex */
public class C5077r {

    /* JADX INFO: renamed from: a */
    public static final int f16782a = 35;

    /* JADX INFO: renamed from: b */
    public static final String f16783b = "isDefaultOffer";

    /* JADX INFO: renamed from: g */
    private static volatile C5077r f16784g;

    /* JADX INFO: renamed from: c */
    Method f16785c;

    /* JADX INFO: renamed from: d */
    Method f16786d;

    /* JADX INFO: renamed from: e */
    Method f16787e;

    /* JADX INFO: renamed from: f */
    Method f16788f;

    private C5077r() {
        try {
            this.f16785c = MyOfferAPI.class.getDeclaredMethod("preloadTopOnOffer", Context.class, String.class, JSONObject.class);
            this.f16786d = MyOfferAPI.class.getDeclaredMethod("getOutOfCapOfferIds", Context.class);
            this.f16787e = MyOfferAPI.class.getDeclaredMethod("getDefaultOfferId", Context.class, String.class);
            this.f16788f = MyOfferAPI.class.getDeclaredMethod("checkOffersOutOfCap", Context.class, String.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5077r m13367a() {
        if (f16784g == null) {
            synchronized (C5077r.class) {
                try {
                    if (f16784g == null) {
                        f16784g = new C5077r();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16784g;
    }

    /* JADX INFO: renamed from: a */
    public final void m13370a(Context context, String str, JSONObject jSONObject) {
        try {
            Method method = this.f16785c;
            if (method != null) {
                method.invoke(null, context, str, jSONObject);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final JSONArray m13369a(Context context) {
        try {
            Method method = this.f16786d;
            if (method != null) {
                return new JSONArray(method.invoke(null, context).toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new JSONArray();
    }

    /* JADX INFO: renamed from: a */
    public final String m13368a(Context context, String str) {
        try {
            Method method = this.f16787e;
            if (method != null) {
                return method.invoke(null, context, str).toString();
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13371b(Context context, String str) {
        try {
            Method method = this.f16788f;
            if (method != null) {
                return ((Boolean) method.invoke(null, context, str)).booleanValue();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
