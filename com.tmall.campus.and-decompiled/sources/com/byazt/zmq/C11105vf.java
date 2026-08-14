package com.byazt.zmq;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zmq.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1289, 16})
public class C11105vf {

    /* JADX INFO: renamed from: l */
    public final int f50889l;

    /* JADX INFO: renamed from: mj */
    public String f50890mj;

    /* JADX INFO: renamed from: y */
    public InterfaceC11106w f50894y;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f50887i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w */
    public final AtomicBoolean f50893w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public List<C7088k> f50892vf = new ArrayList();

    /* JADX INFO: renamed from: a */
    public List<C7088k> f50883a = new ArrayList();

    /* JADX INFO: renamed from: t */
    public List<C7088k> f50891t = new ArrayList();

    /* JADX INFO: renamed from: dt */
    public List<String> f50884dt = new ArrayList();

    /* JADX INFO: renamed from: g */
    public long f50886g = -1;

    /* JADX INFO: renamed from: fo */
    public long f50885fo = -1;

    /* JADX INFO: renamed from: z */
    public long f50895z = -1;

    /* JADX INFO: renamed from: ju */
    public final Runnable f50888ju = new Runnable() { // from class: com.byazt.zmq.vf.1
        @Override // java.lang.Runnable
        public void run() {
            if (C11105vf.this.f50893w.get()) {
                return;
            }
            C11105vf.this.f50887i.set(true);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(C11105vf.this.f50883a);
            for (C7088k c7088k : C11105vf.this.f50891t) {
                int iM54156vf = C11105vf.this.m54156vf(c7088k);
                if (iM54156vf == 2) {
                    c7088k.m28211g(100009L);
                    arrayList.add(c7088k);
                } else if (iM54156vf == 1) {
                    c7088k.m28211g(100008L);
                } else {
                    c7088k.m28211g(100003L);
                    arrayList2.add(c7088k);
                }
            }
            if (!arrayList.isEmpty() && C11105vf.this.f50894y != null) {
                C11105vf.this.f50894y.mo40322t(arrayList);
            }
            C11105vf.this.m54150a(arrayList2);
        }
    };

    public C11105vf(int i) {
        this.f50889l = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m54167vf() {
        this.f50894y = null;
        C8811fo.m40999t().removeCallbacks(this.f50888ju);
    }

    /* JADX INFO: renamed from: vf */
    public void m54168vf(long j) {
        this.f50886g = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54166a(long j) {
        this.f50885fo = j;
    }

    /* JADX INFO: renamed from: t */
    private void m54153t(long j) {
        this.f50895z = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54169vf(List<C7088k> list, InterfaceC11106w interfaceC11106w) {
        this.f50894y = interfaceC11106w;
        m54165vf(list);
    }

    /* JADX INFO: renamed from: vf */
    private void m54165vf(List<C7088k> list) {
        boolean z;
        this.f50892vf = list;
        this.f50883a.clear();
        this.f50891t.clear();
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        for (C7088k c7088k : list) {
            this.f50884dt.add(c7088k.m28420uz());
            JSONObject jSONObjectM28164df = c7088k.m28164df();
            if (jSONObjectM28164df == null) {
                c7088k.m28515y(-1L);
                this.f50883a.add(c7088k);
            } else {
                int iOptInt = jSONObjectM28164df.optInt("cache_correct_type", i);
                int iOptInt2 = jSONObjectM28164df.optInt("is_need_cache_correct", i);
                int iOptInt3 = jSONObjectM28164df.optInt("is_need_cache_check", i);
                int i2 = iOptInt == 1 ? 1 : i;
                int i3 = iOptInt2 == 1 ? 1 : i;
                int i4 = iOptInt3 == 1 ? 1 : i;
                if (i2 == 0) {
                    this.f50883a.add(c7088k);
                    c7088k.m28515y(0L);
                } else if (i3 == 0 && i4 == 0) {
                    this.f50883a.add(c7088k);
                    c7088k.m28515y(2L);
                    c7088k.m28211g(100002L);
                } else if (i3 == 0) {
                    this.f50891t.add(c7088k);
                    c7088k.m28515y(3L);
                    z2 = true;
                } else {
                    long jOptLong = jSONObjectM28164df.optLong("creative_check_duration", 0L);
                    if (jOptLong > 0) {
                        z = z2;
                        if (Math.abs((System.currentTimeMillis() / 1000) - C11136po.m54517lg(c7088k)) <= jOptLong) {
                            if (i4 == 0) {
                                this.f50883a.add(c7088k);
                                c7088k.m28515y(4L);
                                c7088k.m28211g(100002L);
                                z2 = z;
                                i = 0;
                            } else {
                                this.f50891t.add(c7088k);
                                c7088k.m28515y(6L);
                                z2 = true;
                                i = 0;
                            }
                        }
                    } else {
                        z = z2;
                    }
                    if (i4 == 0) {
                        this.f50891t.add(c7088k);
                        c7088k.m28515y(5L);
                        z3 = true;
                        z2 = z;
                        i = 0;
                    } else {
                        this.f50891t.add(c7088k);
                        c7088k.m28515y(7L);
                        z2 = true;
                        z3 = true;
                        i = 0;
                    }
                }
            }
            z = z2;
            z2 = z;
            i = 0;
        }
        boolean z4 = z2;
        if (this.f50891t.isEmpty() || (!z4 && !z3)) {
            m54155t(this.f50883a);
        } else {
            m54160vf((z4 && z3) ? 3 : z4 ? 1 : z3 ? 2 : 0, this.f50891t);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m54160vf(final int i, final List<C7088k> list) {
        Iterator<C7088k> it = list.iterator();
        long jMin = 2147483647L;
        while (it.hasNext()) {
            JSONObject jSONObjectM28164df = it.next().m28164df();
            long jOptLong = jSONObjectM28164df == null ? 0L : jSONObjectM28164df.optLong("correct_interface_timeout", 0L);
            if (jOptLong > 0) {
                jMin = Math.min(jMin, jOptLong);
            }
        }
        if (jMin == 2147483647L) {
            jMin = 0;
        }
        if (jMin > 0) {
            C8811fo.m40999t().postDelayed(this.f50888ju, jMin);
        }
        C9390c.m44358vf().mo44467vf(m54148a(i, list), new InterfaceC11101a<C11103i>() { // from class: com.byazt.zmq.vf.2
            @Override // com.byazt.zmq.InterfaceC11101a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo54140vf(C11103i c11103i, long j, long j2) {
                try {
                    C11105vf.this.m54161vf(i, list, c11103i, j);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                    e.getMessage();
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m54148a(int i, List<C7088k> list) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<C7088k> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(m54149a(it.next()));
            }
            jSONObject.put("ads", jSONArray);
            jSONObject.put("check_type", i);
        } catch (JSONException e) {
            e.getMessage();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m54161vf(int i, List<C7088k> list, C11103i c11103i, long j) throws JSONException {
        InterfaceC11106w interfaceC11106w;
        if (this.f50887i.get()) {
            return;
        }
        this.f50893w.set(true);
        if (c11103i == null || c11103i.m54144vf()) {
            m54151dt(Collections.emptyList());
            return;
        }
        if (j != 20000) {
            Iterator<C7088k> it = list.iterator();
            while (it.hasNext()) {
                it.next().m28211g(100001L);
            }
            m54150a(this.f50892vf);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map<String, JSONObject> map = c11103i.f50881a;
        for (C7088k c7088k : list) {
            String strM54143vf = C11103i.m54143vf(c7088k.mo28171dt(), c7088k.mo28151cp());
            JSONObject jSONObject = TextUtils.isEmpty(strM54143vf) ? null : map.get(strM54143vf);
            if (jSONObject == null) {
                c7088k.m28211g(100004L);
                arrayList.add(c7088k);
            } else {
                c7088k.m28202fo(jSONObject.optLong("cali_timestamp", 0L));
                if (jSONObject.has("is_valid")) {
                    if (jSONObject.optBoolean("is_valid")) {
                        if (i == 2 || i == 3) {
                            String strOptString = jSONObject.optString("ext");
                            String strOptString2 = jSONObject.optString("media_ext");
                            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                                c7088k.m28211g(100006L);
                                arrayList.add(c7088k);
                            } else {
                                c7088k.m28180e(strOptString);
                                c7088k.m28476vf(m54158vf(new JSONObject(strOptString2), c7088k.m28372rm()));
                            }
                        }
                        c7088k.m28211g(100000L);
                        arrayList.add(c7088k);
                    } else {
                        arrayList2.add(c7088k);
                        this.f50890mj = jSONObject.optString("reason");
                        c7088k.m28211g(100007L);
                    }
                } else {
                    c7088k.m28211g(100005L);
                    arrayList.add(c7088k);
                }
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            m54154t((C7088k) it2.next());
        }
        if (!arrayList2.isEmpty() && (interfaceC11106w = this.f50894y) != null) {
            interfaceC11106w.mo40322t(arrayList2);
        }
        arrayList.addAll(this.f50883a);
        m54150a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m54150a(List<C7088k> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f50884dt) {
            for (C7088k c7088k : list) {
                if (str.equals(c7088k.m28420uz())) {
                    arrayList.add(c7088k);
                }
            }
        }
        m54151dt(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public int m54156vf(C7088k c7088k) {
        JSONObject jSONObjectM28164df = c7088k == null ? null : c7088k.m28164df();
        int iOptInt = jSONObjectM28164df == null ? 0 : jSONObjectM28164df.optInt("cache_correct_fallback_type", 0);
        if (iOptInt == 0 || iOptInt == 1 || iOptInt == 2) {
            return iOptInt;
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, Object> m54158vf(JSONObject jSONObject, Map<String, Object> map) {
        if (jSONObject == null) {
            return map;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m54149a(C7088k c7088k) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strMo28171dt = c7088k.mo28171dt();
            String strMo28488w_ = c7088k.mo28488w_();
            Map<String, Object> mapM28372rm = c7088k.m28372rm();
            String string = "";
            if (mapM28372rm != null) {
                JSONObject jSONObject2 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = mapM28372rm.entrySet();
                if (!setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (jSONObject2.length() > 0) {
                    string = jSONObject2.toString();
                }
            }
            m54164vf(strMo28171dt, strMo28488w_, string, c7088k.mo28151cp(), jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private void m54164vf(String str, String str2, String str3, String str4, JSONObject jSONObject) throws JSONException {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        String upperCase = C8832w.m41168a("id=" + str + "&timestamp=" + iCurrentTimeMillis + "&ext=" + str2 + "&media_ext=" + str3 + "&req_id=" + str4).toUpperCase();
        jSONObject.put("id", str);
        jSONObject.put("timestamp", iCurrentTimeMillis);
        jSONObject.put("ext", str2);
        jSONObject.put("media_ext", str3);
        jSONObject.put("req_id", str4);
        jSONObject.put("sign", upperCase);
    }

    /* JADX INFO: renamed from: t */
    private void m54155t(List<C7088k> list) {
        list.size();
        Iterator<C7088k> it = list.iterator();
        while (it.hasNext()) {
            m54154t(it.next());
        }
        InterfaceC11106w interfaceC11106w = this.f50894y;
        if (interfaceC11106w != null) {
            interfaceC11106w.mo40323vf(list);
        }
        m54167vf();
    }

    /* JADX INFO: renamed from: dt */
    private void m54151dt(List<C7088k> list) {
        list.size();
        Iterator<C7088k> it = list.iterator();
        while (it.hasNext()) {
            m54154t(it.next());
        }
        InterfaceC11106w interfaceC11106w = this.f50894y;
        if (interfaceC11106w != null) {
            interfaceC11106w.mo40321a(list);
        }
        m54167vf();
    }

    /* JADX INFO: renamed from: t */
    private void m54154t(C7088k c7088k) {
        m54153t(System.currentTimeMillis());
        if (c7088k.m28367rc() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String strM54471a = C11136po.m54471a(this.f50889l);
            long j = this.f50885fo;
            long j2 = this.f50886g;
            jSONObject.put("cache_get_duration", j - j2 < 0 ? -1L : j - j2);
            long j3 = this.f50895z;
            long j4 = this.f50885fo;
            jSONObject.put("network_check_duration", j3 - j4 < 0 ? -1L : j3 - j4);
            long j5 = this.f50895z;
            long j6 = this.f50886g;
            jSONObject.put("cache_total_duration", j5 - j6 < 0 ? -1L : j5 - j6);
            jSONObject.put("cache_loss_reason", this.f50890mj);
            jSONObject.put("creative_check_duration", c7088k.m28164df() != null ? c7088k.m28164df().optLong("creative_check_duration", 0L) : -1L);
            C11104t.m54146vf(c7088k, jSONObject, false);
            C8567dt.m39472t(c7088k, strM54471a, jSONObject);
        } catch (Exception unused) {
        }
    }
}
