package com.kwad.sdk.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bq */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class C15591bq {
    static final String TAG = "bq";

    @Nullable
    /* JADX INFO: renamed from: if */
    public static SharedPreferences m71207if(String str) {
        try {
            return ServiceProvider.m70651Ud().getSharedPreferences(str, 0);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71198a(String str, String str2, int i) {
        SharedPreferences sharedPreferencesM71207if = m71207if(str);
        if (sharedPreferencesM71207if == null) {
            return;
        }
        sharedPreferencesM71207if.edit().putInt(str2, i).apply();
    }

    /* JADX INFO: renamed from: b */
    public static int m71203b(String str, String str2, int i) {
        SharedPreferences sharedPreferencesM71207if = m71207if(str);
        return sharedPreferencesM71207if == null ? i : sharedPreferencesM71207if.getInt(str2, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m71199a(String str, String str2, long j) {
        SharedPreferences sharedPreferencesM71207if = m71207if(str);
        if (sharedPreferencesM71207if == null) {
            return;
        }
        sharedPreferencesM71207if.edit().putLong(str2, j).apply();
    }

    /* JADX INFO: renamed from: b */
    public static long m71204b(String str, String str2, long j) {
        SharedPreferences sharedPreferencesM71207if = m71207if(str);
        return sharedPreferencesM71207if == null ? j : sharedPreferencesM71207if.getLong(str2, j);
    }

    /* JADX INFO: renamed from: l */
    public static void m71209l(String str, String str2, boolean z) {
        SharedPreferences sharedPreferencesM71207if = m71207if(str);
        if (sharedPreferencesM71207if == null) {
            return;
        }
        sharedPreferencesM71207if.edit().putBoolean(str2, z).apply();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m71210m(String str, String str2, boolean z) {
        SharedPreferences sharedPreferencesM71207if = m71207if(str);
        return sharedPreferencesM71207if == null ? z : sharedPreferencesM71207if.getBoolean(str2, z);
    }

    /* JADX INFO: renamed from: az */
    public static void m71202az(String str, String str2) {
        SharedPreferences sharedPreferencesM71207if = m71207if(str);
        if (sharedPreferencesM71207if == null) {
            return;
        }
        sharedPreferencesM71207if.edit().remove(str2).apply();
    }

    /* JADX INFO: renamed from: h */
    public static void m71205h(String str, String str2, String str3) {
        m71200a(str, str2, str3, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m71200a(String str, String str2, String str3, boolean z) {
        try {
            SharedPreferences sharedPreferencesM71207if = m71207if(str);
            if (sharedPreferencesM71207if == null) {
                return;
            }
            if (z && !C14537c.isEncodeKsSdk(str3)) {
                sharedPreferencesM71207if.edit().putString(str2, C14537c.encodeKsSdk(str3)).apply();
            } else {
                sharedPreferencesM71207if.edit().putString(str2, str3).apply();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m71206i(String str, String str2, String str3) {
        String string;
        try {
            SharedPreferences sharedPreferencesM71207if = m71207if(str);
            if (sharedPreferencesM71207if != null && (string = sharedPreferencesM71207if.getString(str2, str3)) != null && !TextUtils.isEmpty(string)) {
                return (TextUtils.equals(string, str3) || !C14537c.isEncodeKsSdk(string)) ? string : C14537c.decodeKsSdk(string);
            }
            return str3;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m71208j(String str, String str2, String str3) {
        if (C14537c.isEncodeKsSdk(str)) {
            return;
        }
        m71205h(str2, str3, C14537c.encodeKsSdk(str));
    }

    /* JADX INFO: renamed from: a */
    public static <T> void m71201a(String str, Map<String, T> map) {
        SharedPreferences sharedPreferencesM71207if = m71207if(str);
        if (sharedPreferencesM71207if == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesM71207if.edit();
        for (Map.Entry<String, T> entry : map.entrySet()) {
            try {
                m71197a(editorEdit, entry.getKey(), entry.getValue());
            } catch (Throwable th) {
                C14994c.m68249e(TAG, Log.getStackTraceString(th));
            }
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    private static void m71197a(SharedPreferences.Editor editor, String str, Object obj) {
        if (str != null) {
            if (obj instanceof Integer) {
                editor.putInt(str, ((Integer) obj).intValue());
                return;
            }
            if (obj instanceof Long) {
                editor.putLong(str, ((Long) obj).longValue());
                return;
            }
            if (obj instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof Float) {
                editor.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Set) {
                editor.putStringSet(str, (Set) obj);
            } else if (obj instanceof String) {
                editor.putString(str, String.valueOf(obj));
            }
        }
    }
}
