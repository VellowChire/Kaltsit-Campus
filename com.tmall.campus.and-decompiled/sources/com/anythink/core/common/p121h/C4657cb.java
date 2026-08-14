package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.common.p202v.C5197k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.cb */
/* JADX INFO: loaded from: classes2.dex */
public final class C4657cb {

    /* JADX INFO: renamed from: e */
    static final String f13137e = "reqId";

    /* JADX INFO: renamed from: f */
    static final String f13138f = "reqDatetime";

    /* JADX INFO: renamed from: g */
    static final String f13139g = "fillOffers";

    /* JADX INFO: renamed from: h */
    static final String f13140h = "bidResps";

    /* JADX INFO: renamed from: i */
    static final String f13141i = "adSourceId";

    /* JADX INFO: renamed from: j */
    static final String f13142j = "price";

    /* JADX INFO: renamed from: k */
    static final String f13143k = "networkFirmId";

    /* JADX INFO: renamed from: l */
    static final String f13144l = "demandType";

    /* JADX INFO: renamed from: m */
    static final String f13145m = "tp_bid_id";

    /* JADX INFO: renamed from: n */
    static final String f13146n = "deal_type";

    /* JADX INFO: renamed from: o */
    static final String f13147o = "deal_id";

    /* JADX INFO: renamed from: p */
    static final String f13148p = "deal_pri";

    /* JADX INFO: renamed from: a */
    String f13149a;

    /* JADX INFO: renamed from: b */
    long f13150b;

    /* JADX INFO: renamed from: c */
    List<a> f13151c = new ArrayList(3);

    /* JADX INFO: renamed from: d */
    List<a> f13152d = new ArrayList(3);

    /* JADX INFO: renamed from: a */
    public final synchronized JSONObject m9889a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put(f13137e, this.f13149a);
            jSONObject.put(f13138f, this.f13150b);
            jSONObject.put(f13139g, m9887d());
            jSONObject.put(f13140h, m9888e());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static C4657cb m9880a(String str) {
        C4657cb c4657cb = new C4657cb();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c4657cb.m9894b(jSONObject.getString(f13137e));
            c4657cb.m9890a(jSONObject.getLong(f13138f));
            c4657cb.m9881a(c4657cb.m9885c(jSONObject.getString(f13139g)));
            c4657cb.m9883b(c4657cb.m9885c(jSONObject.getString(f13140h)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return c4657cb;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m9894b(String str) {
        this.f13149a = str;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9890a(long j) {
        this.f13150b = j;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m9881a(List<a> list) {
        this.f13151c = list;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m9883b(List<a> list) {
        this.f13152d = list;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized String m9892b() {
        return this.f13149a;
    }

    /* JADX INFO: renamed from: c */
    private synchronized long m9884c() {
        return this.f13150b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9891a(a aVar) {
        m9882a(this.f13151c, aVar);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m9893b(a aVar) {
        m9882a(this.f13152d, aVar);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m9882a(List<a> list, a aVar) {
        if (aVar != null) {
            if (list.size() == 0) {
                list.add(aVar);
                return;
            }
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    i = -1;
                    break;
                } else if (C5197k.m14480a(aVar, list.get(i)) < 0) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                list.add(i, aVar);
                return;
            }
            list.add(aVar);
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized List<a> m9885c(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    a aVar = new a();
                    JSONObject jSONObject = new JSONObject(jSONArray.optString(i));
                    aVar.f13155b = jSONObject.getString(f13141i);
                    aVar.f13157d = jSONObject.getDouble("price");
                    aVar.f13156c = jSONObject.getInt(f13143k);
                    aVar.f13154a = jSONObject.getInt(f13144l);
                    if (jSONObject.has(f13145m)) {
                        aVar.f13158e = jSONObject.getString(f13145m);
                    }
                    aVar.f13160g = jSONObject.optString(f13146n);
                    aVar.f13161h = jSONObject.optString(f13147o);
                    aVar.f13162i = jSONObject.optInt(f13148p);
                    arrayList.add(aVar);
                }
                Collections.sort(arrayList, new Comparator<a>() { // from class: com.anythink.core.common.h.cb.1
                    @Override // java.util.Comparator
                    public final /* synthetic */ int compare(a aVar2, a aVar3) {
                        return C5197k.m14480a(aVar2, aVar3);
                    }

                    /* JADX INFO: renamed from: a */
                    private static int m9895a(a aVar2, a aVar3) {
                        return C5197k.m14480a(aVar2, aVar3);
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private synchronized JSONArray m9887d() {
        return m9886c(this.f13151c);
    }

    /* JADX INFO: renamed from: e */
    private synchronized JSONArray m9888e() {
        return m9886c(this.f13152d);
    }

    /* JADX INFO: renamed from: c */
    private synchronized JSONArray m9886c(List<a> list) {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(it.next().m9896a());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.h.cb$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f13154a;

        /* JADX INFO: renamed from: b */
        public String f13155b;

        /* JADX INFO: renamed from: c */
        public int f13156c;

        /* JADX INFO: renamed from: d */
        public double f13157d;

        /* JADX INFO: renamed from: e */
        public String f13158e;

        /* JADX INFO: renamed from: f */
        public int f13159f;

        /* JADX INFO: renamed from: g */
        public String f13160g;

        /* JADX INFO: renamed from: h */
        public String f13161h;

        /* JADX INFO: renamed from: i */
        public int f13162i;

        /* JADX INFO: renamed from: j */
        public C4605ad f13163j;

        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public a(C4652bx c4652bx, C4605ad c4605ad) {
            String strM8879t;
            this.f13155b = c4652bx.m9576G();
            if (c4605ad != null) {
                this.f13157d = c4605ad.getPrice();
            } else {
                this.f13157d = c4652bx.m9584K();
            }
            this.f13156c = c4652bx.m9795n();
            int iM9830y = c4652bx.m9830y();
            if (iM9830y == 0) {
                this.f13154a = 1;
            } else if (iM9830y == 1) {
                this.f13154a = 2;
            } else if (iM9830y == 2) {
                this.f13154a = 3;
            } else if (iM9830y == 3) {
                this.f13154a = 4;
            } else if (iM9830y != 4 && iM9830y != 7) {
                if (iM9830y == 8) {
                }
            }
            if (35 == c4652bx.m9795n()) {
                this.f13154a = 2;
            }
            this.f13158e = c4605ad != null ? c4605ad.f12457g : "";
            this.f13163j = c4605ad;
            if (c4605ad == null) {
                strM8879t = "";
            } else {
                strM8879t = c4605ad.m8879t();
            }
            this.f13160g = strM8879t;
            this.f13159f = c4605ad != null ? c4605ad.m8878s() : 0;
            this.f13161h = c4605ad != null ? c4605ad.m8880u() : "";
            this.f13162i = c4605ad != null ? c4605ad.m8881v() : 0;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized JSONObject m9896a() {
            JSONObject jSONObject;
            jSONObject = new JSONObject();
            try {
                jSONObject.put(C4657cb.f13141i, this.f13155b);
                jSONObject.put("price", this.f13157d);
                jSONObject.put(C4657cb.f13143k, this.f13156c);
                jSONObject.put(C4657cb.f13144l, this.f13154a);
                jSONObject.put(C4657cb.f13145m, this.f13158e);
                if (!TextUtils.isEmpty(this.f13160g)) {
                    jSONObject.put(C4657cb.f13146n, this.f13160g);
                    jSONObject.put(C4657cb.f13148p, this.f13162i);
                }
                if (!TextUtils.isEmpty(this.f13161h)) {
                    jSONObject.put(C4657cb.f13147o, this.f13161h);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return jSONObject;
        }
    }
}
