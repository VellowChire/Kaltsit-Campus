package com.ubixnow.ooooo;

import android.content.Context;
import androidx.core.content.ContextCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: UbixDataUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public final class oOO00OO {
    private static final String OooO = "---ubix.UbixDataUtils";
    private static final String OooO00o = "02:00:00:00:00:00";
    private static final String OooO0O0 = "ubixdata";
    private static final String OooO0OO = "ubixdata.user.agent";
    private static final String OooO0Oo = "ubixdata.app.version";
    public static final String OooO0o = "getprop hw_sc.build.platform.version";
    private static final String OooO0o0 = "ubixdata.device.id";
    private static final Set<String> OooO0oO = new HashSet();
    private static final Map<String, String> OooO0oo = new HashMap();

    public static boolean OooO00o(Context context, String str) {
        Class<?> cls;
        try {
            if (OooO0oO.contains(str)) {
                return true;
            }
            try {
                cls = Class.forName("android.support.v4.content.ContextCompat");
            } catch (Exception unused) {
                cls = null;
            }
            if (cls == null) {
                try {
                    int i = ContextCompat.$r8$clinit;
                    cls = ContextCompat.class;
                } catch (Exception unused2) {
                }
            }
            if (cls == null) {
                OooO0oO.add(str);
                return true;
            }
            if (((Integer) cls.getMethod("checkSelfPermission", Context.class, String.class).invoke(null, context, str)).intValue() == 0) {
                OooO0oO.add(str);
                return true;
            }
            oOo0000O.OooO0O0(OooO, "You can fix this by adding the following to your AndroidManifest.xml file:\n<uses-permission android:name=\"" + str + "\" />");
            return false;
        } catch (Exception e) {
            oOo0000O.OooO0O0(OooO, e.toString());
            return true;
        }
    }
}
