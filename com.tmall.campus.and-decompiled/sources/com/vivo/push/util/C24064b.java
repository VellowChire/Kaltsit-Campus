package com.vivo.push.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.vivo.push.util.b */
/* JADX INFO: compiled from: BaseSharePreference.java */
/* JADX INFO: loaded from: classes8.dex */
public class C24064b {

    /* JADX INFO: renamed from: a */
    protected Context f75797a;

    /* JADX INFO: renamed from: b */
    private String f75798b;

    /* JADX INFO: renamed from: c */
    private volatile SharedPreferences f75799c;

    /* JADX INFO: renamed from: d */
    private HashMap<String, String> f75800d = new HashMap<>();

    /* JADX INFO: renamed from: e */
    private HashMap<String, Long> f75801e = new HashMap<>();

    /* JADX INFO: renamed from: f */
    private HashMap<String, Integer> f75802f = new HashMap<>();

    /* JADX INFO: renamed from: g */
    private HashMap<String, Boolean> f75803g = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public final void m83592a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("sharedFileName can't be null");
        }
        this.f75798b = str;
        this.f75799c = context.getSharedPreferences(str, 0);
        this.f75797a = context;
        HashMap map = new HashMap();
        map.put("com.vivo.push.secure_sub_iv", "34,32,33,37,33,34,32,33,33,33,34,41,35,35,32,32");
        map.put("com.vivo.push.secure_sub_key", "33,34,35,36,37,38,39,40,41,32,38,37,33,35,34,33");
        map.put("com.vivo.push.secure_cache_iv", "34,32,33,37,33,34,32,33,33,33,34,41,35,32,32,32");
        map.put("com.vivo.push.secure_cache_key", "33,34,35,36,37,38,39,40,41,32,38,37,36,35,34,33");
        m83588a(map);
    }

    /* JADX INFO: renamed from: a */
    public final void m83595a(String str, String str2) {
        this.f75800d.put(str, str2);
        m83589b();
        if (this.f75799c != null) {
            SharedPreferences.Editor editorEdit = this.f75799c.edit();
            editorEdit.putString(str, str2);
            m83587a(editorEdit);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m83588a(Map<String, String> map) {
        if (map.size() > 0) {
            m83589b();
            if (this.f75799c != null) {
                SharedPreferences.Editor editorEdit = this.f75799c.edit();
                for (String str : map.keySet()) {
                    String str2 = map.get(str);
                    this.f75800d.put(str, str2);
                    editorEdit.putString(str, str2);
                }
                m83587a(editorEdit);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83593a(String str, int i) {
        this.f75802f.put(str, Integer.valueOf(i));
        m83589b();
        if (this.f75799c != null) {
            SharedPreferences.Editor editorEdit = this.f75799c.edit();
            editorEdit.putInt(str, i);
            m83587a(editorEdit);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83594a(String str, long j) {
        this.f75801e.put(str, Long.valueOf(j));
        m83589b();
        if (this.f75799c != null) {
            SharedPreferences.Editor editorEdit = this.f75799c.edit();
            editorEdit.putLong(str, j);
            m83587a(editorEdit);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m83597b(String str, String str2) {
        String string = this.f75800d.get(str);
        if (string != null) {
            return string;
        }
        m83589b();
        if (this.f75799c != null) {
            string = this.f75799c.getString(str, str2);
            if (!TextUtils.isEmpty(string) && !string.equals(str2)) {
                this.f75800d.put(str, string);
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    public final int m83590a(String str) {
        Integer numValueOf = this.f75802f.get(str);
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        m83589b();
        if (this.f75799c != null) {
            numValueOf = Integer.valueOf(this.f75799c.getInt(str, 0));
            if (!numValueOf.equals(0)) {
                this.f75802f.put(str, numValueOf);
            }
        }
        return numValueOf.intValue();
    }

    /* JADX INFO: renamed from: b */
    public final long m83596b(String str, long j) {
        Long lValueOf = this.f75801e.get(str);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        m83589b();
        if (this.f75799c != null) {
            lValueOf = Long.valueOf(this.f75799c.getLong(str, j));
            if (!lValueOf.equals(Long.valueOf(j))) {
                this.f75801e.put(str, lValueOf);
            }
        }
        return lValueOf.longValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m83598b(String str) {
        this.f75801e.remove(str);
        this.f75802f.remove(str);
        this.f75803g.remove(str);
        this.f75800d.remove(str);
        m83589b();
        if (this.f75799c != null) {
            SharedPreferences.Editor editorEdit = this.f75799c.edit();
            if (this.f75799c.contains(str)) {
                editorEdit.remove(str);
                m83587a(editorEdit);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83587a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            editor.apply();
        } else {
            editor.commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83591a() {
        this.f75801e.clear();
        this.f75802f.clear();
        this.f75803g.clear();
        this.f75800d.clear();
        m83589b();
        if (this.f75799c != null) {
            SharedPreferences.Editor editorEdit = this.f75799c.edit();
            editorEdit.clear();
            m83587a(editorEdit);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m83589b() {
        if (this.f75799c == null) {
            Context context = this.f75797a;
            if (context == null) {
                throw new RuntimeException("SharedPreferences is not init", new Throwable());
            }
            this.f75799c = context.getSharedPreferences(this.f75798b, 0);
        }
    }
}
