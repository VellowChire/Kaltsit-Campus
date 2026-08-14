package com.byazt.p817zn;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7118vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10750mj;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 71})
public class C11116dt {
    /* JADX INFO: renamed from: vf */
    private static boolean m54310vf(int i) {
        return i == 3 || i == 7 || i == 8;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54309vf(C7118vf c7118vf, int i, int i2, String str) {
        if (c7118vf == null || c7118vf.m28914a() == null || i2 <= 0) {
            return;
        }
        List<C7088k> listM28914a = c7118vf.m28914a();
        int size = listM28914a.size();
        try {
            InterfaceC10750mj interfaceC10750mjM52707t = C10726dt.m52707t(str, i + "_prefetch_new");
            delete(i, i2, interfaceC10750mjM52707t, size);
            for (C7088k c7088k : listM28914a) {
                String strM28327or = c7088k.m28327or();
                String strM41160a = C8831vf.m41160a(c7088k.m28288ll().toString());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pre_fetch_time", System.currentTimeMillis());
                jSONObject.put("message", strM41160a);
                interfaceC10750mjM52707t.put(strM28327or, jSONObject.toString());
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    private static void delete(int i, int i2, InterfaceC10750mj interfaceC10750mj, int i3) {
        if (interfaceC10750mj == null) {
            return;
        }
        try {
            Map all = interfaceC10750mj.getAll();
            if (all != null && all.size() != 0) {
                int size = all.size();
                if (m54310vf(i)) {
                    if (size > 1) {
                        interfaceC10750mj.clear();
                        return;
                    }
                    return;
                }
                if (i3 >= i2) {
                    interfaceC10750mj.clear();
                    return;
                }
                int i4 = size + i3;
                if (i4 > i2) {
                    PriorityQueue priorityQueue = new PriorityQueue();
                    for (Map.Entry entry : all.entrySet()) {
                        String str = (String) entry.getValue();
                        JSONObject jSONObject = (str == null || !str.contains("pre_fetch_time")) ? null : new JSONObject(str);
                        if (jSONObject != null) {
                            priorityQueue.add(new vf((String) entry.getKey(), jSONObject.optLong("pre_fetch_time")));
                        }
                    }
                    int size2 = priorityQueue.size();
                    int i5 = i4 - i2;
                    if (size2 == 0 || size2 < i5) {
                        interfaceC10750mj.clear();
                        return;
                    }
                    for (int i6 = 0; i6 < i5; i6++) {
                        vf vfVar = (vf) priorityQueue.poll();
                        if (vfVar != null) {
                            interfaceC10750mj.remove(vfVar.f50968a);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7088k m54308vf(String str, int i, String str2) {
        if (C9390c.m44357a().m52375sh() <= 0) {
            return null;
        }
        InterfaceC10750mj interfaceC10750mjM52707t = C10726dt.m52707t(str2, i + "_prefetch_new");
        String strOptString = interfaceC10750mjM52707t.get(str, "");
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                if (strOptString.contains("pre_fetch_time")) {
                    strOptString = new JSONObject(strOptString).optString("message");
                }
                C7088k c7088kM44827vf = C9416vf.m44827vf(new JSONObject(C8831vf.m41161t(strOptString)));
                interfaceC10750mjM52707t.remove(str);
                return c7088kM44827vf;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.zn.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, 111})
    public static class vf implements Comparable<vf> {

        /* JADX INFO: renamed from: a */
        public String f50968a;

        /* JADX INFO: renamed from: vf */
        public long f50969vf;

        public vf(String str, long j) {
            this.f50968a = str;
            this.f50969vf = j;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compareTo(vf vfVar) {
            if (vfVar == null) {
                return 1;
            }
            long j = this.f50969vf;
            long j2 = vfVar.f50969vf;
            if (j > j2) {
                return 1;
            }
            return j == j2 ? 0 : -1;
        }
    }
}
