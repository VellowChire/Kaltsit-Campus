package com.byazt.p596px;

import android.content.SharedPreferences;
import com.byazt.p403ha.C8097dt;
import com.byazt.p610qo.C9619dt;
import com.byazt.p613qr.InterfaceC9651a;
import com.byazt.p613qr.InterfaceC9654vf;
import com.byazt.p634rp.InterfaceC9813lg;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.ThreadFactoryC10187y;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.px.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 706, 15})
public class C9536t implements InterfaceSharedPreferencesC9951i {

    /* JADX INFO: renamed from: a */
    public static int f42822a = 3;

    /* JADX INFO: renamed from: vf */
    public static ThreadPoolExecutor f42823vf;

    /* JADX INFO: renamed from: dt */
    public final File f42824dt;

    /* JADX INFO: renamed from: g */
    public long f42826g;

    /* JADX INFO: renamed from: h */
    public final boolean f42827h;

    /* JADX INFO: renamed from: l */
    public final InterfaceC9651a f42830l;

    /* JADX INFO: renamed from: t */
    public final File f42832t;

    /* JADX INFO: renamed from: y */
    public volatile boolean f42834y;

    /* JADX INFO: renamed from: z */
    public long f42835z;

    /* JADX INFO: renamed from: i */
    public final Object f42828i = new Object();

    /* JADX INFO: renamed from: w */
    public final Map<String, Object> f42833w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: mj */
    public Map<String, Object> f42831mj = new HashMap();

    /* JADX INFO: renamed from: fo */
    public final List<Runnable> f42825fo = new ArrayList();

    /* JADX INFO: renamed from: ju */
    public AtomicBoolean f42829ju = new AtomicBoolean(false);

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ long m45696t(C9536t c9536t) {
        long j = c9536t.f42826g;
        c9536t.f42826g = 1 + j;
        return j;
    }

    public C9536t(File file, InterfaceC9654vf interfaceC9654vf, InterfaceC9651a interfaceC9651a, boolean z) {
        this.f42834y = false;
        this.f42827h = z;
        File file2 = new File(file.getParent(), file.getName() + ".prop");
        if (file2.exists() && file2.length() > 0) {
            interfaceC9654vf = new C9537vf(null);
            file = file2;
        }
        this.f42832t = file;
        this.f42824dt = new File(file.getPath() + ".bak");
        this.f42834y = false;
        interfaceC9654vf = interfaceC9654vf == null ? new C9537vf(null) : interfaceC9654vf;
        if (interfaceC9651a == null) {
            this.f42830l = new C9537vf(null);
        } else {
            this.f42830l = interfaceC9651a;
        }
        m45707vf(interfaceC9654vf);
    }

    /* JADX INFO: renamed from: vf */
    private void m45707vf(final InterfaceC9654vf interfaceC9654vf) {
        synchronized (this.f42828i) {
            this.f42834y = false;
        }
        m45697t().execute(new Runnable() { // from class: com.byazt.px.t.1
            @Override // java.lang.Runnable
            public void run() {
                C9536t.this.m45690a(interfaceC9654vf);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45690a(InterfaceC9654vf interfaceC9654vf) {
        Map<String, Object> mapMo45685vf;
        synchronized (this.f42828i) {
            try {
                if (this.f42834y) {
                    return;
                }
                if (this.f42824dt.exists()) {
                    this.f42832t.delete();
                    this.f42824dt.renameTo(this.f42832t);
                }
                try {
                    mapMo45685vf = interfaceC9654vf.mo45685vf(this.f42832t);
                } catch (Throwable th) {
                    m45710vf("loadFromDisk error", th);
                    mapMo45685vf = null;
                }
                synchronized (this.f42828i) {
                    try {
                        this.f42834y = true;
                        if (mapMo45685vf != null) {
                            for (Map.Entry<String, Object> entry : mapMo45685vf.entrySet()) {
                                Object value = entry.getValue();
                                if (value != null) {
                                    String key = entry.getKey();
                                    if (key == null) {
                                        key = "";
                                    }
                                    this.f42833w.put(key, value);
                                }
                            }
                        }
                        this.f42828i.notifyAll();
                    } catch (Throwable th2) {
                        this.f42828i.notifyAll();
                        throw th2;
                    } finally {
                    }
                }
                synchronized (this.f42825fo) {
                    try {
                        Iterator<Runnable> it = this.f42825fo.iterator();
                        while (it.hasNext()) {
                            it.next().run();
                        }
                        this.f42825fo.clear();
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45689a() {
        while (!this.f42834y) {
            try {
                this.f42828i.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static ThreadPoolExecutor m45697t() {
        ThreadPoolExecutor threadPoolExecutor = f42823vf;
        if (threadPoolExecutor != null) {
            return threadPoolExecutor;
        }
        synchronized (C9536t.class) {
            try {
                ThreadPoolExecutor threadPoolExecutor2 = f42823vf;
                if (threadPoolExecutor2 != null) {
                    return threadPoolExecutor2;
                }
                int i = f42822a;
                C8097dt c8097dt = new C8097dt(i, i, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC10187y("SharedPreferencesImpl"));
                f42823vf = c8097dt;
                return c8097dt;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        Map<String, ?> mapM45691dt;
        if (this.f42827h) {
            synchronized (this.f42828i) {
                m45689a();
                mapM45691dt = m45691dt();
            }
            return mapM45691dt;
        }
        return m45691dt();
    }

    /* JADX INFO: renamed from: dt */
    private Map<String, ?> m45691dt() {
        HashMap map = new HashMap(this.f42833w);
        map.putAll(this.f42831mj);
        return map;
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public String getString(String str, String str2) {
        String strM45701vf;
        if (str == null) {
            str = "";
        }
        if (this.f42827h) {
            synchronized (this.f42828i) {
                m45689a();
                strM45701vf = m45701vf(str, str2);
            }
            return strM45701vf;
        }
        return m45701vf(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    private String m45701vf(String str, String str2) {
        try {
            Object obj = this.f42831mj.get(str);
            if (obj == null) {
                obj = this.f42833w.get(str);
            }
            return obj != null ? String.valueOf(obj) : str2;
        } catch (Exception e) {
            m45710vf("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return str2;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> setM45703vf;
        if (str == null) {
            str = "";
        }
        if (this.f42827h) {
            synchronized (this.f42828i) {
                m45689a();
                setM45703vf = m45703vf(str, set);
            }
            return setM45703vf;
        }
        return m45703vf(str, set);
    }

    /* JADX INFO: renamed from: vf */
    private Set<String> m45703vf(String str, Set<String> set) {
        try {
            Set<String> set2 = (Set) this.f42831mj.get(str);
            if (set2 == null) {
                set2 = (Set) this.f42833w.get(str);
            }
            return set2 != null ? set2 : set;
        } catch (Exception e) {
            m45710vf("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return set;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public int getInt(String str, int i) {
        int iM45699vf;
        if (str == null) {
            str = "";
        }
        if (this.f42827h) {
            synchronized (this.f42828i) {
                m45689a();
                iM45699vf = m45699vf(str, i);
            }
            return iM45699vf;
        }
        return m45699vf(str, i);
    }

    /* JADX INFO: renamed from: vf */
    private int m45699vf(String str, int i) {
        try {
            Object obj = this.f42831mj.get(str);
            if (obj == null) {
                obj = this.f42833w.get(str);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            if (obj instanceof Float) {
                return ((Float) obj).intValue();
            }
            return obj != null ? ((Integer) obj).intValue() : i;
        } catch (Exception e) {
            m45710vf("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return i;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public long getLong(String str, long j) {
        long jM45700vf;
        if (str == null) {
            str = "";
        }
        if (this.f42827h) {
            synchronized (this.f42828i) {
                m45689a();
                jM45700vf = m45700vf(str, j);
            }
            return jM45700vf;
        }
        return m45700vf(str, j);
    }

    /* JADX INFO: renamed from: vf */
    private long m45700vf(String str, long j) {
        try {
            Long l = (Long) this.f42831mj.get(str);
            if (l == null) {
                l = (Long) this.f42833w.get(str);
            }
            return l != null ? l.longValue() : j;
        } catch (Exception e) {
            m45710vf("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return j;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        float fM45698vf;
        if (str == null) {
            str = "";
        }
        if (this.f42827h) {
            synchronized (this.f42828i) {
                m45689a();
                fM45698vf = m45698vf(str, f);
            }
            return fM45698vf;
        }
        return m45698vf(str, f);
    }

    /* JADX INFO: renamed from: vf */
    private float m45698vf(String str, float f) {
        try {
            Object obj = this.f42831mj.get(str);
            if (obj == null) {
                obj = this.f42833w.get(str);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).floatValue();
            }
            if (obj instanceof Float) {
                return ((Float) obj).floatValue();
            }
            return obj != null ? ((Float) obj).floatValue() : f;
        } catch (Exception e) {
            m45710vf("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return f;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        boolean zM45711vf;
        if (str == null) {
            str = "";
        }
        if (this.f42827h) {
            synchronized (this.f42828i) {
                m45689a();
                zM45711vf = m45711vf(str, z);
            }
            return zM45711vf;
        }
        return m45711vf(str, z);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45711vf(String str, boolean z) {
        try {
            Boolean bool = (Boolean) this.f42831mj.get(str);
            if (bool == null) {
                bool = (Boolean) this.f42833w.get(str);
            }
            return bool != null ? bool.booleanValue() : z;
        } catch (Exception e) {
            m45710vf("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return z;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean contains(String str) {
        boolean zContainsKey;
        if (str == null) {
            str = "";
        }
        synchronized (this.f42828i) {
            m45689a();
            zContainsKey = this.f42833w.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public vf edit() {
        synchronized (this.f42828i) {
            m45689a();
        }
        return new vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m45708vf(Runnable runnable) {
        synchronized (this.f42825fo) {
            try {
                if (this.f42834y) {
                    runnable.run();
                } else {
                    this.f42825fo.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public int get(String str, int i) {
        return getInt(str, i);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public long get(String str, long j) {
        return getLong(str, j);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public float get(String str, float f) {
        return getFloat(str, f);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public boolean get(String str, boolean z) {
        return getBoolean(str, z);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public String get(String str, String str2) {
        return getString(str, str2);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public Set<String> get(String str, Set<String> set) {
        return getStringSet(str, set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public <T> void m45709vf(String str, T t) {
        if (str == null) {
            str = "";
        }
        synchronized ("SharedPreferencesImpl") {
            this.f42831mj.put(str, t);
            this.f42826g++;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, int i) {
        m45709vf(str, Integer.valueOf(i));
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, long j) {
        m45709vf(str, Long.valueOf(j));
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, float f) {
        m45709vf(str, Float.valueOf(f));
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, boolean z) {
        m45709vf(str, Boolean.valueOf(z));
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, String str2) {
        m45709vf(str, str2);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, Set<String> set) {
        m45709vf(str, set);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void remove(String str) {
        synchronized ("SharedPreferencesImpl") {
            this.f42831mj.put(str, null);
            this.f42826g++;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void clear() {
        if (this.f42834y) {
            this.f42833w.clear();
            synchronized ("SharedPreferencesImpl") {
                this.f42831mj.clear();
                this.f42826g++;
            }
            return;
        }
        m45708vf(new Runnable() { // from class: com.byazt.px.t.2
            @Override // java.lang.Runnable
            public void run() {
                C9536t.this.f42833w.clear();
                synchronized ("SharedPreferencesImpl") {
                    C9536t.this.f42831mj.clear();
                    C9536t.m45696t(C9536t.this);
                }
            }
        });
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void apply() {
        if (!this.f42834y) {
            if (this.f42829ju.compareAndSet(false, true)) {
                m45708vf(new Runnable() { // from class: com.byazt.px.t.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C9536t.this.f42829ju.set(false);
                        C9536t.this.apply();
                    }
                });
            }
        } else if (this.f42835z != this.f42826g && this.f42829ju.compareAndSet(false, true)) {
            m45697t().execute(new Runnable() { // from class: com.byazt.px.t.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Map<String, Object> mapM45693i = C9536t.this.m45693i();
                        if (mapM45693i != null) {
                            C9536t.this.f42830l.mo45686vf(mapM45693i, C9536t.this.f42832t);
                        }
                        C9536t.this.f42829ju.set(false);
                    } catch (Exception e) {
                        C9536t.this.m45710vf("apply write error", (Throwable) e);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public Map<String, Object> m45693i() {
        HashMap map;
        synchronized ("SharedPreferencesImpl") {
            map = new HashMap(this.f42831mj);
            this.f42831mj = new HashMap();
        }
        HashMap map2 = new HashMap(this.f42833w);
        if (map.isEmpty() && map2.isEmpty()) {
            return map2;
        }
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map2.get(str);
            if (value == null) {
                if (obj != null) {
                    map2.remove(str);
                    i++;
                }
            } else if (!value.equals(obj)) {
                map2.put(str, value);
                i++;
            }
        }
        if (i > 0) {
            return map2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45710vf(String str, Throwable th) {
        InterfaceC9813lg interfaceC9813lg = (InterfaceC9813lg) C9619dt.getService("event");
        if (interfaceC9813lg != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(FileSchemeHandler.SCHEME, this.f42832t.getAbsolutePath());
                jSONObject.put("msg", str);
                jSONObject.put(AtomString.ATOM_class, "SharedPreferencesImpl");
            } catch (JSONException unused) {
            }
            interfaceC9813lg.onExceptionEvent("kv", jSONObject, th);
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void applySync() {
        if (!this.f42834y) {
            if (this.f42829ju.compareAndSet(false, true)) {
                m45708vf(new Runnable() { // from class: com.byazt.px.t.5
                    @Override // java.lang.Runnable
                    public void run() {
                        C9536t.this.f42829ju.set(false);
                        C9536t.this.applySync();
                    }
                });
            }
        } else if (this.f42829ju.compareAndSet(false, true)) {
            try {
                Map<String, Object> mapM45693i = m45693i();
                if (mapM45693i != null) {
                    this.f42830l.mo45686vf(mapM45693i, this.f42832t);
                }
                this.f42829ju.set(false);
            } catch (Exception e) {
                m45710vf("applySync write error", (Throwable) e);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.px.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 706, 77})
    public final class vf implements SharedPreferences.Editor {
        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return true;
        }

        public vf() {
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            C9536t.this.m45709vf(str, str2);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            C9536t.this.m45709vf(str, set);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            C9536t.this.m45709vf(str, Integer.valueOf(i));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            C9536t.this.m45709vf(str, Long.valueOf(j));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            C9536t.this.m45709vf(str, Float.valueOf(f));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            C9536t.this.m45709vf(str, Boolean.valueOf(z));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            C9536t.this.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            try {
                C9536t.m45696t(C9536t.this);
                C9536t.this.f42831mj.clear();
            } catch (Exception unused) {
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            C9536t.this.apply();
        }
    }
}
