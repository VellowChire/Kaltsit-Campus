package com.kuaishou.weapon.p887p0.jni;

import android.content.Context;
import com.kuaishou.weapon.p887p0.C12991dn;
import com.kuaishou.weapon.p887p0.C13012w;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.jni.A */
/* JADX INFO: loaded from: classes5.dex */
public class C12999A {
    private static int flag;
    private static JSONArray jsonObject;

    public C12999A(Context context, int i) {
        flag = i;
        if (Engine.loadSuccess) {
            Engine.getInstance(context).qrs();
        } else {
            setA(context);
        }
    }

    public static void setA(Context context) {
        if (context != null) {
            jsonObject = new C13012w(context).m58750b(flag);
        }
    }

    public static JSONArray getJsonObject() {
        return jsonObject;
    }

    public static void setJsonObject(JSONArray jSONArray) {
        jsonObject = jSONArray;
    }

    public static void setE(String str, String str2) {
        try {
            C12991dn c12991dnM58559a = C12991dn.m58559a();
            if (c12991dnM58559a != null) {
                c12991dnM58559a.m58567b(str, str2);
            }
        } catch (Exception unused) {
        }
    }

    public static String getE(String str) {
        try {
            C12991dn c12991dnM58559a = C12991dn.m58559a();
            if (c12991dnM58559a != null) {
                return c12991dnM58559a.m58563a(str, "");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
