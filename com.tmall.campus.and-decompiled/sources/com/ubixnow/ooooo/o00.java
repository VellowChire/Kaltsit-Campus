package com.ubixnow.ooooo;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: NetworkAdapterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00 {
    public static o0O0ooO OooO00o(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return OooO00o((Class<? extends o0O0ooO>) Class.forName(str).asSubclass(o0O0ooO.class));
            } catch (Exception e) {
                oO00o00O.OooO0O0("------createAdapter ", "Exception " + e.getMessage());
                e.printStackTrace();
            }
        }
        return null;
    }

    public static o000O0O0 OooO0O0(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return OooO0O0((Class<? extends o000O0O0>) Class.forName(str).asSubclass(o000O0O0.class));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static o000O0O0 OooO0O0(Class<? extends o000O0O0> cls) throws Exception {
        if (cls == null) {
            Log.w(oO00o00O.OooO0O0, "can not find adapter");
        }
        Constructor<? extends o000O0O0> declaredConstructor = cls.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        return declaredConstructor.newInstance(new Object[0]);
    }

    public static o0O0ooO OooO00o(Class<? extends o0O0ooO> cls) {
        if (cls == null) {
            try {
                Log.w(oO00o00O.OooO0O0, "can not find adapter");
            } catch (Exception e) {
                oO00o00O.OooO0O0("------createAdapter ", "Exception " + e.getMessage());
                return null;
            }
        }
        Constructor<? extends o0O0ooO> declaredConstructor = cls.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        return declaredConstructor.newInstance(new Object[0]);
    }
}
