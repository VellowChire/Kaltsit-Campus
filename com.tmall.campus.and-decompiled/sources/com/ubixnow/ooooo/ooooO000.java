package com.ubixnow.ooooo;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: UbixSpUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class ooooO000 {
    private static final String OooO00o = "---Ubix.UbixSpUtils";
    private static OooO00o OooO0O0;

    /* JADX INFO: compiled from: UbixSpUtils.java */
    public interface OooO00o {
        SharedPreferences OooO00o(Context context, String str, int i);
    }

    public static void OooO00o(OooO00o oooO00o) {
        OooO0O0 = oooO00o;
    }

    public static SharedPreferences OooO00o(Context context, String str, int i) {
        SharedPreferences sharedPreferencesOooO00o;
        OooO00o oooO00o = OooO0O0;
        if (oooO00o == null || (sharedPreferencesOooO00o = oooO00o.OooO00o(context, str, i)) == null) {
            return context.getSharedPreferences(str, i);
        }
        oOo0000O.OooO00o(OooO00o, "create SharedPreferences by user default, file name is: " + str);
        return sharedPreferencesOooO00o;
    }
}
