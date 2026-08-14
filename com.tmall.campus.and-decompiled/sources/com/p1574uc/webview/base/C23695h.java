package com.p1574uc.webview.base;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.webview.base.h */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23695h {

    /* JADX INFO: renamed from: a */
    private static final String f74082a = "h";

    /* JADX INFO: renamed from: b */
    private static volatile SharedPreferences f74083b;

    /* JADX INFO: renamed from: com.uc.webview.base.h$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        a mo81587a(String str, int i);

        /* JADX INFO: renamed from: a */
        a mo81588a(String str, long j);

        /* JADX INFO: renamed from: a */
        a mo81589a(String str, String str2);

        /* JADX INFO: renamed from: a */
        a mo81590a(String str, boolean z);

        /* JADX INFO: renamed from: a */
        void mo81591a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static SharedPreferences m81584d() {
        Context context;
        if (f74083b == null) {
            synchronized (C23695h.class) {
                try {
                    if (f74083b == null && (context = EnvInfo.getContext()) != null) {
                        f74083b = context.getSharedPreferences("u4sdk_sp", 4);
                    }
                } finally {
                }
            }
        }
        return f74083b;
    }

    /* JADX INFO: renamed from: a */
    public static a m81572a() {
        if (m81584d() == null) {
            return null;
        }
        return new a() { // from class: com.uc.webview.base.h.1

            /* JADX INFO: renamed from: a */
            private final Map<String, Object> f74084a = new HashMap();

            @Override // com.p1574uc.webview.base.C23695h.a
            /* JADX INFO: renamed from: a */
            public final a mo81590a(String str, boolean z) {
                if (!TextUtils.isEmpty(str)) {
                    this.f74084a.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.p1574uc.webview.base.C23695h.a
            /* JADX INFO: renamed from: a */
            public final a mo81587a(String str, int i) {
                if (!TextUtils.isEmpty(str)) {
                    this.f74084a.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.p1574uc.webview.base.C23695h.a
            /* JADX INFO: renamed from: a */
            public final a mo81588a(String str, long j) {
                if (!TextUtils.isEmpty(str)) {
                    this.f74084a.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.p1574uc.webview.base.C23695h.a
            /* JADX INFO: renamed from: a */
            public final a mo81589a(String str, String str2) {
                if (!TextUtils.isEmpty(str) && str2 != null) {
                    this.f74084a.put(str, str2);
                }
                return this;
            }

            @Override // com.p1574uc.webview.base.C23695h.a
            /* JADX INFO: renamed from: a */
            public final void mo81591a() {
                try {
                    SharedPreferences.Editor editorEdit = C23695h.m81584d().edit();
                    for (Map.Entry<String, Object> entry : this.f74084a.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                        } else if (value instanceof Integer) {
                            editorEdit.putInt(key, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            editorEdit.putLong(key, ((Long) value).longValue());
                        } else {
                            editorEdit.putString(key, (String) value);
                        }
                    }
                    editorEdit.commit();
                    this.f74084a.clear();
                } catch (Throwable th) {
                    Log.m81522w(C23695h.f74082a, "commitSp failed", th);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81576a(String str) {
        return m81586f(str);
    }

    /* JADX INFO: renamed from: b */
    public static long m81577b(String str) {
        return m81585e(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m81573a(String str, String str2) {
        SharedPreferences sharedPreferencesM81584d = m81584d();
        return sharedPreferencesM81584d != null ? sharedPreferencesM81584d.getString(str, str2) : str2;
    }

    /* JADX INFO: renamed from: c */
    public static String m81581c(String str) {
        return m81573a(str, "");
    }

    /* JADX INFO: renamed from: f */
    private static boolean m81586f(String str) {
        try {
            SharedPreferences sharedPreferencesM81584d = m81584d();
            if (sharedPreferencesM81584d != null) {
                return sharedPreferencesM81584d.getBoolean(str, false);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static int m81583d(String str) {
        try {
            SharedPreferences sharedPreferencesM81584d = m81584d();
            if (sharedPreferencesM81584d != null) {
                return sharedPreferencesM81584d.getInt(str, 0);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static long m81585e(String str) {
        try {
            SharedPreferences sharedPreferencesM81584d = m81584d();
            if (sharedPreferencesM81584d != null) {
                return sharedPreferencesM81584d.getLong(str, -1L);
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m81579b(String str, String str2) {
        try {
            SharedPreferences sharedPreferencesM81584d = m81584d();
            if (sharedPreferencesM81584d != null) {
                return sharedPreferencesM81584d.getString(str, str2);
            }
        } catch (Throwable unused) {
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static void m81574a(String str, int i) {
        a aVarM81572a = m81572a();
        if (aVarM81572a != null) {
            try {
                aVarM81572a.mo81587a(str, i).mo81591a();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81575a(String str, long j) {
        a aVarM81572a = m81572a();
        if (aVarM81572a != null) {
            try {
                aVarM81572a.mo81588a(str, j).mo81591a();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m81582c(String str, String str2) {
        a aVarM81572a = m81572a();
        if (aVarM81572a != null) {
            try {
                aVarM81572a.mo81589a(str, str2).mo81591a();
            } catch (Throwable unused) {
            }
        }
    }
}
