package com.byazt.vog;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p457je.C8509dt;
import com.byazt.p472jy.C8581vf;
import com.byazt.p478ke.C8600a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p538nc.C9114ju;
import com.byazt.p538nc.C9115l;
import com.byazt.p538nc.C9121z;
import com.byazt.p576oz.C9424dt;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.InterfaceC10751t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vog.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 168, 71})
public class C10349dt {

    /* JADX INFO: renamed from: vf */
    public static volatile C10349dt f47003vf;

    /* JADX INFO: renamed from: a */
    public volatile Map<Integer, InterfaceC10751t> f47004a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: t */
    public Map<String, C9709a> f47006t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: dt */
    public int f47005dt = -1;

    private C10349dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10349dt m50545vf() {
        if (f47003vf == null) {
            synchronized (C10349dt.class) {
                try {
                    if (f47003vf == null) {
                        f47003vf = new C10349dt();
                    }
                } finally {
                }
            }
        }
        return f47003vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public InterfaceC10751t m50546vf(int i) {
        InterfaceC10751t interfaceC10751t = this.f47004a.get(Integer.valueOf(i));
        if (interfaceC10751t != null) {
            return interfaceC10751t;
        }
        InterfaceC10751t interfaceC10751tM39683vf = C8581vf.m39683vf(i);
        this.f47004a.put(Integer.valueOf(i), interfaceC10751tM39683vf);
        return interfaceC10751tM39683vf;
    }

    /* JADX INFO: renamed from: a */
    private void m50541a(JSONArray jSONArray, boolean z, boolean z2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        try {
            this.f47006t.clear();
            C8509dt.f37486a.clear();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (!z) {
                    jSONObject.put("save_time", System.currentTimeMillis());
                }
                C9709a c9709aM46569vf = C9709a.m46569vf(jSONObject, false);
                if (c9709aM46569vf != null && !TextUtils.isEmpty(c9709aM46569vf.m46629po())) {
                    this.f47006t.put(c9709aM46569vf.m46629po(), c9709aM46569vf);
                    concurrentHashMap.put(c9709aM46569vf.m46629po(), jSONObject.toString());
                }
            }
            m50550vf(concurrentHashMap, z2);
            C8509dt.m38990vf();
            m50539a(jSONArray.length());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50556vf(JSONArray jSONArray, boolean z, boolean z2) {
        m50541a(jSONArray, z, z2);
        m50551vf(jSONArray);
    }

    /* JADX INFO: renamed from: a */
    private void m50539a(int i) {
        this.f47005dt = i;
        if (C8155a.m36855a().m41511t()) {
            C8653i.m40019dt(new Runnable() { // from class: com.byazt.vog.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    C8581vf.m39682vf().put("prime_rit_count", C10349dt.this.f47005dt);
                }
            });
        } else {
            C8581vf.m39682vf().put("prime_rit_count", this.f47005dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50551vf(final JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.vog.dt.2
            @Override // java.lang.Runnable
            public void run() {
                C8600a.m39797vf().m39798vf(jSONArray);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public C9709a m50554vf(String str, int i, int i2) {
        C9709a c9709aM44993vf;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C9709a c9709aM46566mj = this.f47006t.get(str);
        if (c9709aM46566mj == null && (c9709aM46566mj = C9709a.m46566mj(m50555vf(i, str))) != null) {
            this.f47006t.put(str, c9709aM46566mj);
        }
        return (i2 == 102 || (c9709aM44993vf = C9424dt.m44993vf(c9709aM46566mj, i2)) == null) ? c9709aM46566mj : c9709aM44993vf;
    }

    /* JADX INFO: renamed from: vf */
    public String m50555vf(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            arrayList.add(1);
            arrayList.add(2);
            arrayList.add(3);
            arrayList.add(5);
            arrayList.add(7);
            arrayList.add(8);
            arrayList.add(9);
            arrayList.add(10);
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String string = m50546vf(((Integer) it.next()).intValue()).getString(str, "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m50552a() {
        Map<String, C9709a> map = this.f47006t;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m50553t() {
        if (this.f47005dt == -1) {
            this.f47005dt = C8581vf.m39682vf().getInt("prime_rit_count", -1);
        }
        return this.f47005dt <= 0;
    }

    /* JADX INFO: renamed from: vf */
    private void m50550vf(final Map<String, String> map, final boolean z) {
        if (map == null || map.isEmpty()) {
            return;
        }
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.vog.dt.3
            @Override // java.lang.Runnable
            public void run() {
                if (!z && !C8157vf.m36867l().m36883fo()) {
                    C10349dt.this.m50542dt();
                }
                for (Map.Entry entry : map.entrySet()) {
                    try {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        C9709a c9709a = (C9709a) C10349dt.this.f47006t.get(str);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && c9709a != null) {
                            C10349dt.this.m50546vf(c9709a.m46577ab()).put(str, str2);
                            C10349dt.this.m50548vf(c9709a);
                        }
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
                map.clear();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m50542dt() {
        Iterator it = new ArrayList(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)).iterator();
        while (it.hasNext()) {
            m50546vf(((Integer) it.next()).intValue()).clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50548vf(C9709a c9709a) {
        if (c9709a == null || c9709a.m46629po() == null) {
            return;
        }
        if (c9709a.m46612ju()) {
            if (C9114ju.m42779vf().m42795vf(c9709a.m46614l())) {
                C9114ju.m42779vf().m42784a(c9709a.m46614l());
            }
            if (C9114ju.m42779vf().m42796vf(c9709a.m46666z())) {
                C9114ju.m42779vf().m42785a(c9709a.m46666z());
            }
        } else {
            C9114ju.m42779vf().m42787dt(c9709a.m46629po());
            C9114ju.m42779vf().m42789g(c9709a.m46629po());
        }
        for (C9711fo c9711fo : c9709a.m46663yq()) {
            if (c9711fo.m46683dt()) {
                if (C9115l.m42801vf().m42809vf(c9711fo.m46716t())) {
                    C9115l.m42801vf().m42804a(c9711fo.m46716t());
                }
                if (C9121z.m42840vf().m42848vf(c9711fo.m46674a())) {
                    C9121z.m42840vf().m42844a(c9711fo.m46674a());
                }
            } else {
                C9115l.m42801vf().delete(c9709a.m46629po(), c9711fo.m46698jq());
                C9121z.m42840vf().delete(c9709a.m46629po(), c9711fo.m46698jq());
            }
        }
    }
}
