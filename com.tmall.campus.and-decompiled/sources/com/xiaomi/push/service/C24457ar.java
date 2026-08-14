package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24168ae;
import com.xiaomi.push.C24201bk;
import com.xiaomi.push.EnumC24356hk;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.service.ar */
/* JADX INFO: loaded from: classes8.dex */
public class C24457ar {

    /* JADX INFO: renamed from: a */
    public static volatile C24457ar f77933a;

    /* JADX INFO: renamed from: a */
    public SharedPreferences f77934a;

    /* JADX INFO: renamed from: a */
    public HashSet<a> f77935a = new HashSet<>();

    /* JADX INFO: renamed from: com.xiaomi.push.service.ar$a */
    public static abstract class a implements Runnable {
        public String mDescription;
        public int mId;

        public a(int i, String str) {
            this.mId = i;
            this.mDescription = str;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.mId == ((a) obj).mId;
        }

        public int hashCode() {
            return this.mId;
        }

        public abstract void onCallback();

        @Override // java.lang.Runnable
        public final void run() {
            onCallback();
        }
    }

    public C24457ar(Context context) {
        this.f77934a = context.getSharedPreferences("mipush_oc", 0);
    }

    /* JADX INFO: renamed from: a */
    public static C24457ar m86099a(Context context) {
        if (f77933a == null) {
            synchronized (C24457ar.class) {
                try {
                    if (f77933a == null) {
                        f77933a = new C24457ar(context);
                    }
                } finally {
                }
            }
        }
        return f77933a;
    }

    /* JADX INFO: renamed from: a */
    public int m86100a(int i, int i2) {
        try {
            String strM86108b = m86108b(i);
            if (this.f77934a.contains(strM86108b)) {
                return this.f77934a.getInt(strM86108b, 0);
            }
            String strM86101a = m86101a(i);
            return this.f77934a.contains(strM86101a) ? this.f77934a.getInt(strM86101a, 0) : i2;
        } catch (Exception e) {
            AbstractC24090b.m83710a(i + " oc int error " + e);
            return i2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m86101a(int i) {
        return "normal_oc_" + i;
    }

    /* JADX INFO: renamed from: a */
    public String m86102a(int i, String str) {
        try {
            String strM86108b = m86108b(i);
            if (this.f77934a.contains(strM86108b)) {
                return this.f77934a.getString(strM86108b, null);
            }
            String strM86101a = m86101a(i);
            return this.f77934a.contains(strM86101a) ? this.f77934a.getString(strM86101a, null) : str;
        } catch (Exception e) {
            AbstractC24090b.m83710a(i + " oc string error " + e);
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86103a() {
        this.f77935a.clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m86104a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        Object obj = pair.second;
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) obj).booleanValue());
            }
        } else {
            String strM84182a = (String) obj;
            if (str.equals(m86101a(EnumC24356hk.AppIsInstalledList.m85185a()))) {
                strM84182a = C24201bk.m84182a(strM84182a);
            }
            editor.putString(str, strM84182a);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86105a(a aVar) {
        if (!this.f77935a.contains(aVar)) {
            this.f77935a.add(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86106a(List<Pair<Integer, Object>> list) {
        if (C24168ae.m84021a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f77934a.edit();
        for (Pair<Integer, Object> pair : list) {
            Object obj = pair.first;
            if (obj != null && pair.second != null) {
                m86104a(editorEdit, pair, m86101a(((Integer) obj).intValue()));
            }
        }
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public boolean m86107a(int i, boolean z) {
        try {
            String strM86108b = m86108b(i);
            if (this.f77934a.contains(strM86108b)) {
                return this.f77934a.getBoolean(strM86108b, false);
            }
            String strM86101a = m86101a(i);
            return this.f77934a.contains(strM86101a) ? this.f77934a.getBoolean(strM86101a, false) : z;
        } catch (Exception e) {
            AbstractC24090b.m83710a(i + " oc boolean error " + e);
            return z;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m86108b(int i) {
        return "custom_oc_" + i;
    }

    /* JADX INFO: renamed from: b */
    public void m86109b() {
        AbstractC24090b.m83717c("OC_Callback : receive new oc data");
        HashSet<a> hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f77935a);
        }
        for (a aVar : hashSet) {
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }

    /* JADX INFO: renamed from: b */
    public void m86110b(List<Pair<Integer, Object>> list) {
        if (C24168ae.m84021a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f77934a.edit();
        for (Pair<Integer, Object> pair : list) {
            Object obj = pair.first;
            if (obj != null) {
                String strM86108b = m86108b(((Integer) obj).intValue());
                if (pair.second == null) {
                    editorEdit.remove(strM86108b);
                } else {
                    m86104a(editorEdit, pair, strM86108b);
                }
            }
        }
        editorEdit.commit();
    }
}
