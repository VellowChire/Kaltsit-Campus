package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.p */
/* JADX INFO: loaded from: classes8.dex */
public class C24418p {

    /* JADX INFO: renamed from: a */
    public static volatile C24418p f77794a;

    /* JADX INFO: renamed from: a */
    public Context f77795a;

    /* JADX INFO: renamed from: a */
    public Handler f77796a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public Map<String, Map<String, String>> f77797a = new HashMap();

    public C24418p(Context context) {
        this.f77795a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24418p m85867a(Context context) {
        if (f77794a == null) {
            synchronized (C24418p.class) {
                try {
                    if (f77794a == null) {
                        f77794a = new C24418p(context);
                    }
                } finally {
                }
            }
        }
        return f77794a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m85868a(String str, String str2) {
        if (this.f77797a != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f77797a.get(str);
                    if (map == null) {
                        return "";
                    }
                    return map.get(str2);
                } catch (Throwable unused) {
                    return "";
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m85869a(String str, String str2, String str3) {
        String strM85868a = m85868a(str, str2);
        if (!TextUtils.isEmpty(strM85868a)) {
            return strM85868a;
        }
        return this.f77795a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m85870a(String str, String str2, String str3) {
        m85871b(str, str2, str3);
        this.f77796a.post(new RunnableC24420q(this, str, str2, str3));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m85871b(String str, String str2, String str3) {
        try {
            if (this.f77797a == null) {
                this.f77797a = new HashMap();
            }
            Map<String, String> map = this.f77797a.get(str);
            if (map == null) {
                map = new HashMap<>();
            }
            map.put(str2, str3);
            this.f77797a.put(str, map);
        } catch (Throwable th) {
            throw th;
        }
    }
}
