package com.byazt.p817zn;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 63})
public class C11111a {

    /* JADX INFO: renamed from: vf */
    public static volatile C11111a f50920vf;

    /* JADX INFO: renamed from: fo */
    public InterfaceSharedPreferencesC9951i f50923fo;

    /* JADX INFO: renamed from: g */
    public InterfaceSharedPreferencesC9951i f50924g;

    /* JADX INFO: renamed from: mj */
    public InterfaceSharedPreferencesC9951i f50928mj;

    /* JADX INFO: renamed from: y */
    public InterfaceSharedPreferencesC9951i f50931y;

    /* JADX INFO: renamed from: z */
    public volatile int f50932z = 0;

    /* JADX INFO: renamed from: l */
    public int f50927l = 0;

    /* JADX INFO: renamed from: ju */
    public int f50926ju = 0;

    /* JADX INFO: renamed from: a */
    public final Map<String, Integer> f50921a = new HashMap();

    /* JADX INFO: renamed from: t */
    public final ConcurrentHashMap<String, Integer> f50929t = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: dt */
    public final Map<String, Long> f50922dt = new HashMap();

    /* JADX INFO: renamed from: i */
    public final ConcurrentHashMap<String, Long> f50925i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: w */
    public final long f50930w = SystemClock.elapsedRealtime();

    private C11111a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C11111a m54214vf() {
        if (f50920vf == null) {
            synchronized (C11111a.class) {
                try {
                    if (f50920vf == null) {
                        f50920vf = new C11111a();
                    }
                } finally {
                }
            }
        }
        return f50920vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m54223vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.f50921a.get(str);
        this.f50921a.put(str, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
        this.f50925i.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        if (this.f50925i.size() > 1) {
            this.f50927l++;
        }
        m54220a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m54220a(final String str) {
        C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.zn.a.1
            @Override // java.lang.Runnable
            public void run() {
                C11111a.this.m54204dt().put(str, C11111a.this.m54204dt().get(str, 0) + 1);
                if (C11111a.this.f50932z == 0) {
                    C11111a c11111a = C11111a.this;
                    c11111a.f50932z = c11111a.m54209mj().get("histRunningCount", 0) + 1;
                    C11111a.this.m54209mj().put("histRunningCount", C11111a.this.f50932z);
                }
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m54222t(String str) {
        Long lRemove;
        if (TextUtils.isEmpty(str) || (lRemove = this.f50925i.remove(str)) == null) {
            return;
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - lRemove.longValue()) / 1000;
        if (jElapsedRealtime >= 0) {
            Long l = this.f50922dt.get(str);
            if (l == null || l.longValue() < 0) {
                l = 0L;
            }
            this.f50922dt.put(str, Long.valueOf(l.longValue() + jElapsedRealtime));
            m54224vf(str, jElapsedRealtime);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54224vf(final String str, final long j) {
        C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.zn.a.2
            @Override // java.lang.Runnable
            public void run() {
                long j2 = C11111a.this.m54217w().get(str, 0L);
                C11111a.this.m54217w().put(str, (j2 >= 0 ? j2 : 0L) + j);
                C11111a.this.m54211t();
                C11111a.this.m54215vf(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m54215vf(long j) {
        int i = this.f50926ju;
        if (i == 0) {
            try {
                Map all = m54217w().getAll();
                if (all != null) {
                    Iterator it = all.values().iterator();
                    while (it.hasNext()) {
                        this.f50926ju = (int) (((long) this.f50926ju) + ((Long) it.next()).longValue());
                    }
                }
            } catch (Throwable unused) {
                this.f50926ju = -1;
            }
        } else {
            this.f50926ju = (int) (((long) i) + j);
        }
        C11117e.m54328vf(this.f50926ju, this.f50932z);
    }

    /* JADX INFO: renamed from: a */
    public void m54219a() {
        if (this.f50925i.size() == 1) {
            for (String str : this.f50925i.keySet()) {
                Integer num = this.f50929t.get(str);
                this.f50929t.put(str, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                m54221dt(str);
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m54221dt(final String str) {
        C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.zn.a.3
            @Override // java.lang.Runnable
            public void run() {
                C11111a.this.m54206i().put(str, C11111a.this.m54206i().get(str, 0) + 1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m54211t() {
        try {
            Map all = m54204dt().getAll();
            if (all == null) {
                return;
            }
            Iterator it = all.values().iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                iIntValue += ((Integer) it.next()).intValue();
            }
            if (iIntValue != 0 && iIntValue % 75 == 0) {
                final JSONArray jSONArray = new JSONArray();
                for (String str : this.f50921a.keySet()) {
                    Integer num = this.f50921a.get(str);
                    Long l = this.f50922dt.get(str);
                    Integer num2 = this.f50929t.get(str);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", str);
                        jSONObject.put("rc", num != null ? num.intValue() : 0);
                        jSONObject.put("ft", l != null ? l.longValue() : 0L);
                        jSONObject.put("asc", num2 != null ? num2.intValue() : 0);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
                final JSONArray jSONArray2 = new JSONArray();
                Map all2 = m54217w().getAll();
                Map all3 = m54206i().getAll();
                if (all2 != null && all3 != null) {
                    for (String str2 : all.keySet()) {
                        Integer num3 = (Integer) all.get(str2);
                        Long l2 = (Long) all2.get(str2);
                        Integer num4 = (Integer) all3.get(str2);
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", str2);
                            jSONObject2.put("rc", num3 != null ? num3.intValue() : 0);
                            jSONObject2.put("ft", l2 != null ? l2.longValue() : 0L);
                            jSONObject2.put("asc", num4 != null ? num4.intValue() : 0);
                            jSONArray2.put(jSONObject2);
                        } catch (JSONException e2) {
                            C8826qa.m41139vf(e2);
                        }
                    }
                }
                final long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.f50930w) / 1000;
                C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.zn.a.4
                    @Override // com.byazt.p331dq.InterfaceC7545vf
                    /* JADX INFO: renamed from: vf */
                    public InterfaceC10936vf mo27576vf() throws Exception {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("ara", jSONArray);
                        jSONObject3.put("hara", jSONArray2);
                        jSONObject3.put("rt", jElapsedRealtime);
                        jSONObject3.put("hrc", C11111a.this.f50932z);
                        jSONObject3.put("drc", C11111a.this.f50927l);
                        return C10935a.m53374a().m53397vf("ad_activity_record").m53378a(jSONObject3.toString());
                    }
                }, "ad_activity_record");
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public InterfaceSharedPreferencesC9951i m54204dt() {
        if (this.f50928mj == null) {
            this.f50928mj = C11133n.m54445vf("activity_resume_count");
        }
        return this.f50928mj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public InterfaceSharedPreferencesC9951i m54206i() {
        if (this.f50931y == null) {
            this.f50931y = C11133n.m54445vf("activity_adshow_count");
        }
        return this.f50931y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public InterfaceSharedPreferencesC9951i m54217w() {
        if (this.f50924g == null) {
            this.f50924g = C11133n.m54445vf("activity_foreground_time");
        }
        return this.f50924g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public InterfaceSharedPreferencesC9951i m54209mj() {
        if (this.f50923fo == null) {
            this.f50923fo = C11133n.m54445vf("activity_recorder");
        }
        return this.f50923fo;
    }
}
