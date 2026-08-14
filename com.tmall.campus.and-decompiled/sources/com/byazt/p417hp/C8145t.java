package com.byazt.p417hp;

import android.content.ContentValues;
import android.database.Cursor;
import android.util.LruCache;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.cxp.C7462i;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7125y;
import com.byazt.p336dv.C7567vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p814zk.C11079i;
import com.byazt.p817zn.C11136po;
import com.byazt.p826zx.C11215dt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hp.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 100, 15})
public class C8145t {

    /* JADX INFO: renamed from: vf */
    public static final LruCache<String, Integer> f35416vf = new LruCache<>(20);

    /* JADX INFO: renamed from: a */
    public static final Map<Integer, a> f35415a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static JSONObject m36774vf(int i, String str) {
        Map<Integer, a> map = f35415a;
        if (map.get(Integer.valueOf(i)) == null) {
            map.put(Integer.valueOf(i), new a());
        }
        a aVar = map.get(Integer.valueOf(i));
        if (aVar != null) {
            return aVar.m36779vf(i, str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX INFO: renamed from: a */
    public static JSONObject m36771a(int i, String str) {
        long jM55052a;
        JSONObject jSONObject = new JSONObject();
        boolean zM55060vf = 3;
        try {
            try {
                if (i == 3 || i == 4) {
                    if ((C7462i.m31753vf().m31779z() & 16) == 16) {
                        C11079i c11079iM54043vf = C11079i.m54043vf(3);
                        zM55060vf = c11079iM54043vf.m54046dt(str);
                        jM55052a = c11079iM54043vf.m54047i(str);
                    } else {
                        C11215dt c11215dt = new C11215dt();
                        zM55060vf = c11215dt.m55060vf(str);
                        jM55052a = c11215dt.m55052a(str);
                    }
                } else {
                    C11079i c11079iM54043vf2 = C11079i.m54043vf(i);
                    zM55060vf = c11079iM54043vf2.m54046dt(str);
                    jM55052a = c11079iM54043vf2.m54047i(str);
                }
            } catch (Throwable unused) {
                zM55060vf = 0;
                jM55052a = 0;
            }
        } catch (Throwable unused2) {
            jM55052a = 0;
        }
        try {
            jSONObject.put("has_cache", zM55060vf);
            zM55060vf = "cache_exp_ts";
            jSONObject.put("cache_exp_ts", Math.max(0L, jM55052a));
        } catch (Throwable unused3) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static JSONObject m36772dt(int i, String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iM29083h = C7125y.m29028vf(i).m29083h();
        if (iM29083h <= 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - (((long) iM29083h) * 60000);
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "meta_req_record_v1", null, "slot_type = ? and create_time >= ? and event_type = 1 and appid = ?", new String[]{String.valueOf(i), String.valueOf(jCurrentTimeMillis), str}, null, null, null);
        int i9 = 2;
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            int i10 = 0;
            int i11 = 0;
            i4 = 0;
            int i12 = 0;
            i5 = 0;
            while (true) {
                int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                if (i13 == 1) {
                    i10 += cursorQuery.getInt(cursorQuery.getColumnIndex("request_count"));
                } else if (i13 == i9) {
                    i11 += cursorQuery.getInt(cursorQuery.getColumnIndex("request_count"));
                    i4 += cursorQuery.getInt(cursorQuery.getColumnIndex("response_count"));
                } else if (i13 == 3) {
                    i12 += cursorQuery.getInt(cursorQuery.getColumnIndex("request_count"));
                    i5 += cursorQuery.getInt(cursorQuery.getColumnIndex("response_count"));
                }
                if (!cursorQuery.moveToNext()) {
                    break;
                }
                i9 = 2;
            }
            i3 = i10 + i11 + i12;
            i2 = i4 + i5;
        }
        Cursor cursorQuery2 = C7567vf.query(C9390c.getContext(), "meta_req_record_v1", null, "slot_type = ? and create_time >= ? and event_type = 2 and appid = ?", new String[]{String.valueOf(i), String.valueOf(jCurrentTimeMillis), str}, null, null, null);
        if (cursorQuery2 == null || !cursorQuery2.moveToFirst()) {
            i6 = 0;
            i7 = 0;
            i8 = 0;
        } else {
            int i14 = 0;
            int i15 = 0;
            do {
                int i16 = Integer.parseInt(cursorQuery2.getString(cursorQuery2.getColumnIndex("status")));
                if (i16 == 1) {
                    i14++;
                } else if (i16 == 2) {
                    i15++;
                }
            } while (cursorQuery2.moveToNext());
            i7 = i14;
            i8 = i14 + i15;
            i6 = i15;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (cursorQuery2 != null) {
            cursorQuery2.close();
        }
        int i17 = i3 <= 0 ? -1 : (int) ((i2 * 100.0f) / i3);
        int i18 = i2 <= 0 ? -1 : (int) ((i4 * 100.0f) / i2);
        int i19 = i2 <= 0 ? -1 : (int) ((i5 * 100.0f) / i2);
        int i20 = (i8 <= 0 || i2 <= 0) ? -1 : (int) ((i8 * 100.0f) / i2);
        int i21 = i8 <= 0 ? -1 : (int) ((i6 * 100.0f) / i8);
        int i22 = i8 > 0 ? (int) ((i7 * 100.0f) / i8) : -1;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("send_request_sum", i3);
            jSONObject.put("send_response_sum", i2);
            jSONObject.put("send_fill_rate", i17);
            jSONObject.put("send_net_rate", i18);
            jSONObject.put("send_cache_rate", i19);
            jSONObject.put("show_sum", i8);
            jSONObject.put("show_rate", i20);
            jSONObject.put("show_cache_rate", i21);
            jSONObject.put("show_net_rate", i22);
            jSONObject.put("interval_minute", iM29083h);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m36777vf(final vf vfVar, final int i) {
        if (vfVar != null && C7125y.m29028vf(vfVar.f35427vf).m29083h() > 0) {
            C8075y.m36204vf(new AbstractRunnableC10183mj("cacheDataCenter-recordSend") { // from class: com.byazt.hp.t.1
                @Override // java.lang.Runnable
                public void run() {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("rit", vfVar.f35423a);
                    contentValues.put("appid", vfVar.f35428w == null ? "" : vfVar.f35428w.m34116s());
                    contentValues.put("slot_type", Integer.valueOf(vfVar.f35427vf));
                    contentValues.put("create_time", Long.valueOf(vfVar.f35426t));
                    contentValues.put("status", Integer.valueOf(i));
                    contentValues.put("request_count", Integer.valueOf(vfVar.f35424dt));
                    contentValues.put("response_count", Integer.valueOf(vfVar.f35425i));
                    contentValues.put(C4576a.a.f11990b, (Integer) 1);
                    C7567vf.insert(C9390c.getContext(), "meta_req_record_v1", contentValues);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m36776vf(final C7088k c7088k) {
        LruCache<String, Integer> lruCache = f35416vf;
        if (lruCache.get(c7088k.m28420uz()) != null) {
            return;
        }
        lruCache.put(c7088k.m28420uz(), 1);
        final int iM54586z = C11136po.m54586z(c7088k);
        if (C7125y.m29028vf(iM54586z).m29083h() <= 0) {
            return;
        }
        C8075y.m36204vf(new AbstractRunnableC10183mj("cacheDataCenter-recordShow") { // from class: com.byazt.hp.t.2
            @Override // java.lang.Runnable
            public void run() {
                String strM54554vf = C11136po.m54554vf(c7088k, "");
                ContentValues contentValues = new ContentValues();
                contentValues.put("rit", strM54554vf);
                contentValues.put("appid", c7088k.m28184el());
                contentValues.put("slot_type", Integer.valueOf(iM54586z));
                contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("status", Integer.valueOf(c7088k.m28542zq() ? 2 : 1));
                contentValues.put(C4576a.a.f11990b, (Integer) 2);
                C7567vf.insert(C9390c.getContext(), "meta_req_record_v1", contentValues);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m36775vf() {
        C8075y.m36204vf(new AbstractRunnableC10183mj("cacheDataCenter-clearOldData") { // from class: com.byazt.hp.t.3
            @Override // java.lang.Runnable
            public void run() {
                C7567vf.delete(C9390c.getContext(), "meta_req_record_v1", "create_time < ?", new String[]{String.valueOf(System.currentTimeMillis() - 86400000)});
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.hp.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 100, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f35423a;

        /* JADX INFO: renamed from: dt */
        public int f35424dt;

        /* JADX INFO: renamed from: i */
        public int f35425i = 0;

        /* JADX INFO: renamed from: t */
        public long f35426t;

        /* JADX INFO: renamed from: vf */
        public int f35427vf;

        /* JADX INFO: renamed from: w */
        public C7762a f35428w;

        public vf(int i, String str, int i2, long j, C7762a c7762a) {
            this.f35427vf = i;
            this.f35423a = str;
            this.f35424dt = i2;
            this.f35426t = j;
            this.f35428w = c7762a;
        }

        /* JADX INFO: renamed from: vf */
        public void m36786vf(int i) {
            this.f35425i = i;
        }
    }

    /* JADX INFO: renamed from: com.byazt.hp.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 100, 228})
    public static class a {

        /* JADX INFO: renamed from: a */
        public JSONObject f35421a;

        /* JADX INFO: renamed from: vf */
        public long f35422vf;

        /* JADX INFO: renamed from: vf */
        public JSONObject m36779vf(int i, String str) {
            if (!m36778vf(i)) {
                this.f35421a = C8145t.m36772dt(i, str);
                this.f35422vf = System.currentTimeMillis();
            }
            return this.f35421a;
        }

        /* JADX INFO: renamed from: vf */
        private boolean m36778vf(int i) {
            return System.currentTimeMillis() - this.f35422vf <= ((long) (Math.max(0, C7125y.m29028vf(i).m29087lg()) * 60000)) && this.f35421a != null;
        }
    }
}
