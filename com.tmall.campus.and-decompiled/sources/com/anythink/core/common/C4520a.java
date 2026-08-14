package com.anythink.core.common;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationBidManager;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.C4469b;
import com.anythink.core.common.p114a.C4521a;
import com.anythink.core.common.p114a.C4523c;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4647bs;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4653by;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4662d;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4674p;
import com.anythink.core.common.p180o.C5063c;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5206t;
import com.anythink.core.p102a.C4439a;
import com.anythink.core.p102a.C4442d;
import com.anythink.core.p109c.C4517f;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4520a {

    /* JADX INFO: renamed from: a */
    private static volatile C4520a f10953a;

    /* JADX INFO: renamed from: b */
    private final String f10954b = getClass().getSimpleName();

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<String, List<C4655c>> f10955c = new ConcurrentHashMap<>(2);

    /* JADX INFO: renamed from: d */
    private ConcurrentHashMap<String, C4653by> f10956d = new ConcurrentHashMap<>(2);

    /* JADX INFO: renamed from: a */
    public static C4520a m7776a() {
        if (f10953a == null) {
            synchronized (C4520a.class) {
                try {
                    if (f10953a == null) {
                        f10953a = new C4520a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10953a;
    }

    private C4520a() {
    }

    /* JADX INFO: renamed from: a */
    private static C4655c m7777a(ATBaseAdAdapter aTBaseAdAdapter, long j) {
        C4655c c4655c = new C4655c();
        c4655c.m9851a(aTBaseAdAdapter);
        c4655c.m9857c(System.currentTimeMillis());
        c4655c.m9855b(j);
        c4655c.m9849a(aTBaseAdAdapter.getUnitGroupInfo().m9590N());
        return c4655c;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7789a(String str, int i, ATBaseAdAdapter aTBaseAdAdapter) {
        List<C4655c> listM7796a;
        int size;
        if (i == -1 || (listM7796a = m7776a().m7796a(str)) == null || listM7796a.isEmpty() || (size = listM7796a.size()) < i) {
            return true;
        }
        if (C5197k.m14479a(aTBaseAdAdapter.getUnitGroupInfo(), listM7796a.get(size - 1).m9869o()) != -1) {
            return false;
        }
        m7776a().m7800a(str, Math.max(i - 2, -1), false, 3);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final List<C4655c> m7797a(String str, ATBaseAdAdapter aTBaseAdAdapter, List<? extends BaseAd> list, long j, int i) {
        if (!m7789a(str, i, aTBaseAdAdapter)) {
            C4655c c4655cM7777a = m7777a(aTBaseAdAdapter, j);
            c4655cM7777a.m9867m();
            C4515c.m7694a(c4655cM7777a, 3);
            C5160f.m14171b(c4655cM7777a.m9863i(), "2");
            return new ArrayList();
        }
        return m7779a(str, aTBaseAdAdapter, list, j);
    }

    /* JADX INFO: renamed from: a */
    private List<C4655c> m7779a(String str, ATBaseAdAdapter aTBaseAdAdapter, List<? extends BaseAd> list, long j) {
        C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
        C4672n trackingInfo = aTBaseAdAdapter.getTrackingInfo();
        String strM9576G = aTBaseAdAdapter.getUnitGroupInfo().m9576G();
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (BaseAd baseAd : list) {
                baseAd.setTrackingInfo(aTBaseAdAdapter.getTrackingInfo().m10210ag());
                C4655c c4655cM7777a = m7777a(aTBaseAdAdapter, j);
                c4655cM7777a.m9850a(baseAd);
                arrayList.add(c4655cM7777a);
            }
        } else {
            arrayList.add(m7777a(aTBaseAdAdapter, j));
        }
        if (arrayList.size() == 0) {
            return arrayList;
        }
        m7785a(str, arrayList, trackingInfo, unitGroupInfo, strM9576G);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m7785a(String str, List<C4655c> list, C4672n c4672n, C4652bx c4652bx, String str2) {
        synchronized (C5125t.m13864a().m13868a(str)) {
            try {
                String strM7778a = m7778a(str, str2);
                C4653by c4653by = this.f10956d.get(strM7778a);
                if (c4653by == null) {
                    c4653by = new C4653by(str, c4652bx.m9576G());
                    this.f10956d.put(strM7778a, c4653by);
                }
                c4653by.m9837a(c4652bx.m9641aG());
                c4653by.m9839a(c4672n.m9533aP(), new C4647bs(c4672n.m9533aP(), list));
                List<C4655c> listSynchronizedList = this.f10955c.get(str);
                if (listSynchronizedList == null) {
                    listSynchronizedList = Collections.synchronizedList(new ArrayList());
                    this.f10955c.put(str, listSynchronizedList);
                }
                if (listSynchronizedList.size() == 0) {
                    listSynchronizedList.addAll(list);
                } else {
                    int i = 0;
                    C4652bx unitGroupInfo = list.get(0).m9859e().getUnitGroupInfo();
                    while (true) {
                        if (i < listSynchronizedList.size()) {
                            C4652bx unitGroupInfo2 = listSynchronizedList.get(i).m9859e().getUnitGroupInfo();
                            int iM14481b = C5197k.m14481b(unitGroupInfo, unitGroupInfo2);
                            if (iM14481b < 0) {
                                listSynchronizedList.addAll(i, list);
                                break;
                            }
                            if (iM14481b == 0 && unitGroupInfo.m9639aE() < unitGroupInfo2.m9639aE()) {
                                listSynchronizedList.addAll(i, list);
                                break;
                            } else {
                                if (i == listSynchronizedList.size() - 1) {
                                    listSynchronizedList.addAll(list);
                                    break;
                                }
                                i++;
                            }
                        } else {
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<C4655c> m7796a(String str) {
        List<C4655c> list = this.f10955c.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        Object objM13868a = C5125t.m13864a().m13868a(str);
        ArrayList arrayList = new ArrayList();
        synchronized (objM13868a) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m7803b(String str) {
        synchronized (C5125t.m13864a().m13868a(str)) {
            try {
                List<C4655c> list = this.f10955c.get(str);
                if (list != null) {
                    Collections.sort(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m7793a(Context context, String str) {
        synchronized (C5125t.m13864a().m13868a(str)) {
            List<C4655c> listM7795a = m7795a(context, str, false, false, false, (C4606ae) null);
            if (listM7795a == null || listM7795a.size() <= 0) {
                return null;
            }
            return listM7795a.get(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m7794a(Context context, String str, boolean z, boolean z2, C4606ae c4606ae) {
        synchronized (C5125t.m13864a().m13868a(str)) {
            List<C4655c> listM7795a = m7795a(context, str, z, z2, false, c4606ae);
            if (listM7795a == null || listM7795a.size() <= 0) {
                return null;
            }
            return listM7795a.get(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:276:0x06cc, code lost:
    
        if (r11 != 0) goto L280;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04e2 A[Catch: all -> 0x0022, TryCatch #2 {all -> 0x0022, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:124:0x0388, B:31:0x00a4, B:35:0x00c3, B:37:0x00cc, B:38:0x00e3, B:42:0x00f4, B:44:0x00ff, B:46:0x0118, B:48:0x011e, B:50:0x012c, B:54:0x0148, B:56:0x014e, B:58:0x015c, B:61:0x0176, B:63:0x0180, B:65:0x018d, B:67:0x0193, B:69:0x0199, B:71:0x01a7, B:72:0x01bd, B:74:0x01d6, B:76:0x01e8, B:78:0x01ec, B:80:0x01f5, B:82:0x0217, B:87:0x0225, B:89:0x0275, B:92:0x02a3, B:94:0x02b9, B:96:0x02c9, B:99:0x02d4, B:101:0x02da, B:103:0x02e4, B:104:0x0302, B:97:0x02cd, B:106:0x0304, B:109:0x031c, B:111:0x0341, B:113:0x034a, B:115:0x0350, B:116:0x0353, B:118:0x0359, B:119:0x0364, B:121:0x036a, B:122:0x037d, B:125:0x0399, B:146:0x03e4, B:153:0x040a, B:155:0x041c, B:149:0x03eb, B:151:0x03f4, B:156:0x041f, B:160:0x0424, B:162:0x0433, B:164:0x0438, B:165:0x045f, B:167:0x0461, B:174:0x0474, B:176:0x0495, B:178:0x049b, B:182:0x04a6, B:185:0x04ae, B:187:0x04be, B:188:0x04c2, B:190:0x04c8, B:192:0x04d4, B:197:0x04e2, B:199:0x04ec, B:207:0x0528, B:209:0x052e, B:287:0x06e5, B:290:0x06ed, B:294:0x0719, B:299:0x073d, B:300:0x074e, B:280:0x06d6, B:201:0x0503, B:203:0x050d, B:170:0x0469, B:141:0x03d0), top: B:314:0x001b, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06c9 A[Catch: all -> 0x06e0, TRY_LEAVE, TryCatch #0 {all -> 0x06e0, blocks: (B:267:0x0693, B:269:0x0697, B:271:0x06a0, B:275:0x06c9, B:272:0x06bf), top: B:310:0x0693 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06d8 A[PHI: r14 r15
  0x06d8: PHI (r14v2 int) = (r14v1 int), (r14v1 int), (r14v1 int), (r14v1 int), (r14v5 int), (r14v6 int) binds: [B:181:0x04a4, B:183:0x04aa, B:184:0x04ac, B:205:0x0524, B:309:0x06d8, B:245:0x05eb] A[DONT_GENERATE, DONT_INLINE]
  0x06d8: PHI (r15v3 int) = (r15v2 int), (r15v2 int), (r15v2 int), (r15v2 int), (r15v5 int), (r15v6 int) binds: [B:181:0x04a4, B:183:0x04aa, B:184:0x04ac, B:205:0x0524, B:309:0x06d8, B:245:0x05eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0738  */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.anythink.core.api.BaseAd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<C4655c> m7795a(Context context, String str, boolean z, boolean z2, boolean z3, C4606ae c4606ae) {
        Object objM13868a;
        long jElapsedRealtime;
        Map<String, Object> mapM8888a;
        C4655c c4655c;
        List<String> list;
        List<String> list2;
        int i;
        C4655c c4655c2;
        ?? r11;
        C5273l c5273l;
        String str2;
        int i2;
        int i3;
        String str3;
        ATAdInfo aTAdInfo;
        C4652bx next;
        C4652bx c4652bx;
        boolean zInternalInitNetworkObjectByPlacementId;
        ATBaseAdAdapter aTBaseAdAdapter;
        ArrayList arrayList;
        ?? InternalIsAdReady;
        ?? r112;
        ?? r0;
        List<? extends BaseAd> list3;
        ATAdInfo aTAdInfo2;
        int i4;
        C4655c c4655c3;
        C4655c c4655c4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i5;
        int i6;
        int i7;
        C4655c c4655c5;
        List<String> list4;
        List<String> list5;
        ArrayList arrayList4;
        int i8;
        C4655c c4655c6;
        int i9;
        ArrayList arrayList5;
        C4655c c4655c7;
        int i10;
        int i11;
        ArrayList arrayList6;
        String str4 = str;
        ArrayList arrayList7 = new ArrayList();
        try {
            objM13868a = C5125t.m13864a().m13868a(str4);
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } catch (Throwable th) {
            m7783a("checkCache failed in method. size: " + arrayList7.size(), th);
        }
        synchronized (objM13868a) {
            if (c4606ae != null) {
                try {
                    mapM8888a = c4606ae.m8888a();
                } finally {
                }
            } else {
                mapM8888a = null;
            }
            C4662d c4662dM8893b = c4606ae != null ? c4606ae.m8893b() : null;
            ATAdInfo aTAdInfoM8894c = c4606ae != null ? c4606ae.m8894c() : null;
            C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(str4);
            if (c5273lM15749a == null) {
                return null;
            }
            List<String> listM8333o = C4569s.m8182b().m8333o(str4);
            List<String> listM8335p = C4569s.m8182b().m8335p(str4);
            C4655c c4655cM7820a = C4523c.m7818a().m7820a(str4);
            List<C4655c> list6 = this.f10955c.get(str4);
            JSONArray jSONArray = new JSONArray();
            if (list6 == null || list6.isEmpty()) {
                c4655c = c4655cM7820a;
                list = listM8335p;
                list2 = listM8333o;
                i = 1;
                c4655c2 = null;
            } else {
                ArrayList arrayList8 = new ArrayList(list6);
                ArrayList arrayList9 = new ArrayList();
                c4655c2 = null;
                int i12 = 0;
                while (i12 < arrayList8.size()) {
                    C4655c c4655c8 = (C4655c) arrayList8.get(i12);
                    if (c4655c8 == null) {
                        arrayList9.add(Integer.valueOf(i12));
                        arrayList2 = arrayList9;
                        arrayList3 = arrayList8;
                    } else {
                        C4652bx unitGroupInfo = c4655c8.m9859e().getUnitGroupInfo();
                        int iM9640aF = unitGroupInfo.m9640aF();
                        C4652bx c4652bxM15626a = c5273lM15749a.m15626a(unitGroupInfo.m9576G());
                        C4442d.m7370a();
                        arrayList2 = arrayList9;
                        int iM7368a = C4442d.m7368a(str4, c4652bxM15626a != null ? c4652bxM15626a : unitGroupInfo);
                        arrayList3 = arrayList8;
                        if (iM7368a != -1) {
                            m7786a(jSONArray, iM9640aF, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), "", false, iM7368a);
                        } else {
                            C4439a c4439aM7307a = C4439a.m7307a(C4569s.m8182b().m8317g());
                            if (c4652bxM15626a == null) {
                                c4652bxM15626a = unitGroupInfo;
                            }
                            int iM7310a = c4439aM7307a.m7310a(str4, c4652bxM15626a, c5273lM15749a.m15668ao());
                            if (iM7310a != -1) {
                                m7786a(jSONArray, iM9640aF, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), "", false, iM7310a);
                            } else {
                                if (listM8333o == null || listM8333o.size() <= 0) {
                                    i5 = 0;
                                } else if (listM8333o.contains(String.valueOf(unitGroupInfo.m9795n()))) {
                                    i5 = 1;
                                } else {
                                    m7786a(jSONArray, iM9640aF, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), "", false, 5);
                                }
                                if (listM8335p == null || listM8335p.size() <= 0) {
                                    i6 = i5;
                                } else if (listM8335p.contains(String.valueOf(unitGroupInfo.m9795n()))) {
                                    m7786a(jSONArray, iM9640aF, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), "", false, 6);
                                } else {
                                    i6 = 2;
                                }
                                Pair<Integer, List<String>> pairM8233K = C4569s.m8182b().m8233K();
                                if (pairM8233K != null) {
                                    i7 = i6;
                                    if (((Integer) pairM8233K.first).intValue() == 1) {
                                        List list7 = (List) pairM8233K.second;
                                        if (list7 != null && !list7.isEmpty()) {
                                            if (list7.contains(String.valueOf(unitGroupInfo.m9795n()))) {
                                                m7786a(jSONArray, iM9640aF, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), "", false, 28);
                                            }
                                        } else {
                                            m7786a(jSONArray, iM9640aF, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), "", false, 27);
                                        }
                                    }
                                    c4655cM7820a = c4655c6;
                                    arrayList9 = arrayList5;
                                    arrayList8 = arrayList4;
                                    listM8335p = list4;
                                    listM8333o = list5;
                                    str4 = str;
                                    i12 = i8 + 1;
                                } else {
                                    i7 = i6;
                                }
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                boolean zM9861g = c4655c8.m9861g();
                                boolean zM9864j = c4655c8.m9864j();
                                C4672n c4672nM9863i = c4655c8.m9863i();
                                if (aTAdInfoM8894c == null || !(aTAdInfoM8894c instanceof C4561k)) {
                                    c4655c5 = c4655c2;
                                } else if (!m7787a((C4561k) aTAdInfoM8894c, c4655c8)) {
                                    m7786a(jSONArray, iM9640aF, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), "", false, 7);
                                } else {
                                    c4672nM9863i.m10231ar();
                                    c4655c5 = c4655c8;
                                }
                                if (zM9861g && zM9864j) {
                                    if (z) {
                                        arrayList4 = arrayList3;
                                        c4655c7 = c4655c8;
                                        i10 = iM9640aF;
                                        arrayList6 = arrayList2;
                                        i11 = i7;
                                        i8 = i12;
                                        c4655c6 = c4655cM7820a;
                                        list4 = listM8335p;
                                        list5 = listM8333o;
                                        C5160f.m14137a(C5063c.f16685b, c4672nM9863i, c4672nM9863i.m9533aP(), str, c4672nM9863i.m10150M(), c4672nM9863i.m10173Y(), c5273lM15749a.m15668ao(), SystemClock.elapsedRealtime() - jElapsedRealtime2);
                                    } else {
                                        c4655c7 = c4655c8;
                                        i10 = iM9640aF;
                                        list4 = listM8335p;
                                        list5 = listM8333o;
                                        i11 = i7;
                                        arrayList6 = arrayList2;
                                        arrayList4 = arrayList3;
                                        i8 = i12;
                                        c4655c6 = c4655cM7820a;
                                    }
                                    m7786a(jSONArray, i10, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), c4655c7.m9859e().getInternalNetworkSDKVersion(), true, -1);
                                    c4672nM9863i.m10348w(jSONArray.toString());
                                    c4672nM9863i.m10354y(i10);
                                    c4672nM9863i.m10170W(i11);
                                    if (!z3) {
                                        if (c4655c6 != null && C5197k.m14479a(c4655c6.m9859e().getUnitGroupInfo(), c4655c7.m9859e().getUnitGroupInfo()) < 0 && m7788a(c4655c6, jSONArray, list5, list4, c4655c5, aTAdInfoM8894c)) {
                                            arrayList7.add(c4655c6);
                                        } else {
                                            arrayList7.add(c4655c7);
                                        }
                                        if (z) {
                                            C5160f.m14165a(c4672nM9863i.m9533aP(), str, true, -1, c5273lM15749a, arrayList7.size() > 0 ? (C4655c) arrayList7.get(0) : null, jSONArray.toString(), "", mapM8888a, c4662dM8893b, SystemClock.elapsedRealtime() - jElapsedRealtime, c4606ae);
                                        }
                                        return arrayList7;
                                    }
                                    arrayList7.add(c4655c7);
                                    arrayList5 = arrayList6;
                                } else {
                                    list4 = listM8335p;
                                    list5 = listM8333o;
                                    arrayList4 = arrayList3;
                                    i8 = i12;
                                    c4655c6 = c4655cM7820a;
                                    if (z) {
                                        i9 = iM9640aF;
                                        C5160f.m14137a(C5063c.f16686c, c4672nM9863i, c4672nM9863i.m9533aP(), str, c4672nM9863i.m10150M(), c4672nM9863i.m10173Y(), c5273lM15749a.m15668ao(), SystemClock.elapsedRealtime() - jElapsedRealtime2);
                                    } else {
                                        i9 = iM9640aF;
                                    }
                                    int iM9856c = c4655c8.m9856c();
                                    c4655c8.m9862h();
                                    if (iM9856c <= 0 && !c4655c8.m9871q()) {
                                        C4515c.m7693a(c4655c8);
                                    }
                                    if (c4655c8.m9859e() != null) {
                                        C5190d.m14431a().m14447d(c4655c8.m9859e());
                                    }
                                    m7799a(c4655c8, 4);
                                    if (iM9856c == 0) {
                                        m7786a(jSONArray, i9, unitGroupInfo.m9576G(), unitGroupInfo.m9795n(), "", false, zM9861g ? 1 : 0);
                                    }
                                    arrayList5 = arrayList2;
                                    arrayList5.add(Integer.valueOf(i8));
                                }
                                c4655c2 = c4655c5;
                                c4655cM7820a = c4655c6;
                                arrayList9 = arrayList5;
                                arrayList8 = arrayList4;
                                listM8335p = list4;
                                listM8333o = list5;
                                str4 = str;
                                i12 = i8 + 1;
                            }
                        }
                    }
                    list4 = listM8335p;
                    list5 = listM8333o;
                    arrayList5 = arrayList2;
                    arrayList4 = arrayList3;
                    i8 = i12;
                    c4655c6 = c4655cM7820a;
                    c4655cM7820a = c4655c6;
                    arrayList9 = arrayList5;
                    arrayList8 = arrayList4;
                    listM8335p = list4;
                    listM8333o = list5;
                    str4 = str;
                    i12 = i8 + 1;
                }
                ArrayList arrayList10 = arrayList9;
                c4655c = c4655cM7820a;
                list = listM8335p;
                list2 = listM8333o;
                if (arrayList10.isEmpty()) {
                    i = 1;
                } else {
                    try {
                        i = 1;
                        for (int size = arrayList10.size() - 1; size >= 0; size--) {
                            try {
                                int iIntValue = ((Integer) arrayList10.get(size)).intValue();
                                if (list6.size() > iIntValue && (c4655c4 = list6.get(iIntValue)) != null) {
                                    list6.remove(c4655c4);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                m7783a("checkCache failed in remove operate", th);
                                if (!z3) {
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 1;
                    }
                }
            }
            if (!z3) {
                if (c4655c != null && (arrayList7.size() == 0 || ((c4655c3 = (C4655c) arrayList7.get(0)) != null && C5197k.m14479a(c4655c.m9859e().getUnitGroupInfo(), c4655c3.m9859e().getUnitGroupInfo()) < 0))) {
                    if (m7788a(c4655c, jSONArray, list2, list, c4655c2, aTAdInfoM8894c)) {
                        arrayList7.add(c4655c);
                    }
                }
                return arrayList7;
            }
            if (c4655c != null && m7788a(c4655c, jSONArray, list2, list, (C4655c) null, aTAdInfoM8894c)) {
                arrayList7.add(c4655c);
                if (z) {
                    C5160f.m14165a(c4655c.m9859e().getTrackingInfo().m9533aP(), str, true, -1, c5273lM15749a, c4655c, jSONArray.toString(), "", mapM8888a, c4662dM8893b, SystemClock.elapsedRealtime() - jElapsedRealtime, c4606ae);
                }
                return arrayList7;
            }
            if (c5273lM15749a.m15662ai() == i) {
                r11 = i;
            } else {
                r11 = c5273lM15749a.m15662ai() == 2 ? z2 : 0;
            }
            List<C4652bx> listM15740x = c5273lM15749a.m15740x();
            C5125t c5125tM13864a = C5125t.m13864a();
            StringBuilder sb = new StringBuilder();
            sb.append(c5273lM15749a.m15668ao());
            int i13 = 0;
            C4575f c4575fM13867a = c5125tM13864a.m13867a(str, sb.toString());
            String strM8458h = (c4575fM13867a == null || c4575fM13867a.m8458h() == null) ? "" : c4575fM13867a.m8458h();
            if (listM15740x == null || listM15740x.size() <= 0 || r11 == 0) {
                c5273l = c5273lM15749a;
                str2 = strM8458h;
                i2 = i13;
                i3 = i;
                str3 = str;
                aTAdInfo = aTAdInfoM8894c;
                if (z) {
                    ?? M8457g = c4575fM13867a != null ? c4575fM13867a.m8457g() : i2;
                    if (c4575fM13867a == null) {
                        C5160f.m14180b("AdManage is null--isReady", "Id:" + str3 + "--format:" + c5273l.m15668ao(), C4569s.m8182b().m8338r());
                    }
                    C5160f.m14165a(str2, str, false, M8457g != 0 ? 5 : i3, c5273l, (C4655c) null, jSONArray.toString(), "", mapM8888a, c4662dM8893b, SystemClock.elapsedRealtime() - jElapsedRealtime, c4606ae);
                }
                if (z2) {
                    C5160f.m14148a(str2, str, c5273l, aTAdInfo != null ? 5 : i3, jSONArray.toString(), mapM8888a, c4606ae);
                }
            } else {
                String strM13368a = C5077r.m13367a().m13368a(context, str);
                if (TextUtils.isEmpty(strM13368a)) {
                    next = null;
                    if (next == null) {
                    }
                } else {
                    Iterator<C4652bx> it = listM15740x.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (next.m9811r() != null && next.m9811r().contains(strM13368a)) {
                            break;
                        }
                    }
                    next = null;
                    if (next == null) {
                        c4652bx = next;
                        if (c4652bx != null) {
                            Map<String, Object> mapM15627a = c5273lM15749a.m15627a(str, strM8458h, c4652bx, c4606ae != null ? c4606ae.m8895d() : null);
                            mapM15627a.put(C5077r.f16783b, Boolean.TRUE);
                            try {
                                C4674p c4674pM14715a = C5206t.m14715a(c4652bx);
                                ATBaseAdAdapter aTBaseAdAdapter2 = c4674pM14715a != null ? c4674pM14715a.f13479a : null;
                                zInternalInitNetworkObjectByPlacementId = aTBaseAdAdapter2.internalInitNetworkObjectByPlacementId(context, mapM15627a, C5125t.m13864a().m13880b(str));
                                if (zInternalInitNetworkObjectByPlacementId) {
                                    Map<String, Object> mapM13880b = C5125t.m13864a().m13880b(str);
                                    int[] iArr = {0};
                                    if (mapM13880b.containsKey(AbstractC4651bw.f12891X)) {
                                        try {
                                            iArr[0] = ((Integer) mapM13880b.get(AbstractC4651bw.f12891X)).intValue();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    ATBaseAdAdapter aTBaseAdAdapter3 = aTBaseAdAdapter2;
                                    try {
                                        C4672n c4672nM14331a = C5177ah.m14331a(strM8458h, str, c5273lM15749a, 0, iArr[0], mapM8888a, null, 0, c4606ae != null ? c4606ae.m8895d() : null);
                                        i13 = 0;
                                        i = 1;
                                        C5177ah.m14337a(c4672nM14331a, c4652bx, 0, true);
                                        aTBaseAdAdapter = aTBaseAdAdapter3;
                                        C5177ah.m14330a(aTBaseAdAdapter, c4672nM14331a, c4652bx);
                                        c4672nM14331a.f13469t = 3;
                                        arrayList = null;
                                        c4672nM14331a.m10306m(C5178ai.m14347a(c4652bx, (ATBaseAdAdapter) null));
                                        aTBaseAdAdapter.setRefresh(false);
                                    } catch (Throwable unused2) {
                                        c5273l = c5273lM15749a;
                                        str2 = strM8458h;
                                        i2 = 0;
                                        i3 = 1;
                                    }
                                } else {
                                    aTBaseAdAdapter = aTBaseAdAdapter2;
                                    arrayList = null;
                                }
                            } catch (Throwable unused3) {
                            }
                            if (TextUtils.equals(String.valueOf(c5273lM15749a.m15668ao()), "0")) {
                                if (zInternalInitNetworkObjectByPlacementId) {
                                    BaseAd baseAdObject = aTBaseAdAdapter.getBaseAdObject(context);
                                    list3 = baseAdObject;
                                    if (baseAdObject != null) {
                                        r112 = i;
                                        r0 = baseAdObject;
                                    }
                                    if (r112 != 0) {
                                        if (r0 != 0) {
                                            ArrayList arrayList11 = new ArrayList();
                                            r0.setTrackingInfo(aTBaseAdAdapter.getTrackingInfo().m10210ag());
                                            arrayList11.add(r0);
                                            arrayList = arrayList11;
                                        }
                                        C4652bx c4652bx2 = c4652bx;
                                        c5273l = c5273lM15749a;
                                        ATBaseAdAdapter aTBaseAdAdapter4 = aTBaseAdAdapter;
                                        ATAdInfo aTAdInfo3 = aTAdInfoM8894c;
                                        ArrayList arrayList12 = arrayList;
                                        String str5 = str;
                                        str2 = strM8458h;
                                        ArrayList arrayList13 = arrayList7;
                                        try {
                                            List<C4655c> listM7779a = m7779a(str, aTBaseAdAdapter4, arrayList12, C5178ai.m14352c(c4652bx));
                                            if (listM7779a.size() > 0) {
                                                for (C4655c c4655c9 : listM7779a) {
                                                    try {
                                                        C4672n c4672nM9863i2 = c4655c9.m9863i();
                                                        c4672nM9863i2.f13303E = i;
                                                        c4672nM9863i2.m10354y(i13);
                                                        c4672nM9863i2.m10348w(jSONArray.toString());
                                                        if (z) {
                                                            String strM9533aP = c4672nM9863i2.m9533aP();
                                                            arrayList7 = arrayList13;
                                                            str3 = str5;
                                                            aTAdInfo2 = aTAdInfo3;
                                                            i2 = i13;
                                                            i3 = i;
                                                            try {
                                                                C5160f.m14166a(strM9533aP, str, true, -1, c5273l, c4655c9, jSONArray.toString(), c4652bx2.m9811r(), mapM8888a, c4662dM8893b, c4606ae);
                                                            } catch (Throwable unused4) {
                                                                aTAdInfo = aTAdInfo2;
                                                            }
                                                        } else {
                                                            arrayList7 = arrayList13;
                                                            str3 = str5;
                                                            aTAdInfo2 = aTAdInfo3;
                                                            i2 = i13;
                                                            i3 = i;
                                                        }
                                                        i13 = i2;
                                                        i = i3;
                                                        str5 = str3;
                                                        arrayList13 = arrayList7;
                                                        aTAdInfo3 = aTAdInfo2;
                                                    } catch (Throwable unused5) {
                                                        arrayList7 = arrayList13;
                                                        str3 = str5;
                                                        i2 = i13;
                                                        i3 = i;
                                                        aTAdInfo = aTAdInfo3;
                                                    }
                                                }
                                                arrayList7 = arrayList13;
                                                str3 = str5;
                                                aTAdInfo2 = aTAdInfo3;
                                                i2 = i13;
                                                i3 = i;
                                                C4655c c4655c10 = listM7779a.get(i2);
                                                aTAdInfo = aTAdInfo2;
                                                if (aTAdInfo != null) {
                                                    try {
                                                        if (!(aTAdInfo instanceof C4561k)) {
                                                            i4 = i3;
                                                            if (i4 != 0) {
                                                                arrayList7.add(c4655c10);
                                                            }
                                                        } else if (!m7787a((C4561k) aTAdInfo, c4655c10)) {
                                                            m7786a(jSONArray, -1, c4655c10.m9863i().m10150M(), c4655c10.m9863i().m10173Y(), "", false, 7);
                                                            i4 = i2;
                                                            if (i4 != 0) {
                                                            }
                                                        } else {
                                                            c4655c10.m9863i().m10231ar();
                                                            i4 = i3;
                                                            if (i4 != 0) {
                                                            }
                                                        }
                                                    } catch (Throwable unused6) {
                                                    }
                                                }
                                            } else {
                                                arrayList7 = arrayList13;
                                            }
                                            return arrayList7;
                                        } catch (Throwable unused7) {
                                            arrayList7 = arrayList13;
                                            str3 = str5;
                                            aTAdInfo = aTAdInfo3;
                                            i2 = i13;
                                            i3 = i;
                                        }
                                    }
                                    c5273l = c5273lM15749a;
                                    str2 = strM8458h;
                                    i2 = i13;
                                    i3 = i;
                                    str3 = str;
                                    aTAdInfo = aTAdInfoM8894c;
                                } else {
                                    list3 = arrayList;
                                }
                                r112 = i13;
                                r0 = list3;
                                if (r112 != 0) {
                                }
                                c5273l = c5273lM15749a;
                                str2 = strM8458h;
                                i2 = i13;
                                i3 = i;
                                str3 = str;
                                aTAdInfo = aTAdInfoM8894c;
                            } else {
                                if (zInternalInitNetworkObjectByPlacementId) {
                                    try {
                                        InternalIsAdReady = aTBaseAdAdapter.internalIsAdReady();
                                    } catch (Throwable th4) {
                                        m7783a("checkCache failed in network is ready", th4);
                                        list3 = arrayList;
                                        r112 = i13;
                                        r0 = list3;
                                    }
                                } else {
                                    InternalIsAdReady = i13;
                                }
                                r112 = InternalIsAdReady;
                                r0 = arrayList;
                                if (r112 != 0) {
                                }
                                c5273l = c5273lM15749a;
                                str2 = strM8458h;
                                i2 = i13;
                                i3 = i;
                                str3 = str;
                                aTAdInfo = aTAdInfoM8894c;
                            }
                            if (z) {
                            }
                            if (z2) {
                            }
                        }
                    } else {
                        if (!C5201o.m14619a(list2, "35")) {
                            m7786a(jSONArray, -1, next.m9576G(), next.m9795n(), "", false, 5);
                        } else {
                            if (C5201o.m14627b(list, "35")) {
                                m7786a(jSONArray, -1, next.m9576G(), next.m9795n(), "", false, 6);
                            }
                            c4652bx = next;
                            if (c4652bx != null) {
                            }
                        }
                        c4652bx = null;
                        if (c4652bx != null) {
                        }
                    }
                }
            }
            return arrayList7;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7790a(JSONArray jSONArray, ATAdInfo aTAdInfo, C4655c c4655c) {
        if (aTAdInfo != null && (aTAdInfo instanceof C4561k)) {
            if (!m7787a((C4561k) aTAdInfo, c4655c)) {
                m7786a(jSONArray, -1, c4655c.m9863i().m10150M(), c4655c.m9863i().m10173Y(), "", false, 7);
                return false;
            }
            c4655c.m9863i().m10231ar();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7788a(C4655c c4655c, JSONArray jSONArray, List<String> list, List<String> list2, C4655c c4655c2, ATAdInfo aTAdInfo) {
        C4672n c4672nM9863i = c4655c.m9863i();
        if (!C5201o.m14619a(list, "66")) {
            m7786a(jSONArray, -1, c4672nM9863i.m10150M(), c4672nM9863i.m10173Y(), "", false, 5);
            return false;
        }
        if (C5201o.m14627b(list2, "66")) {
            m7786a(jSONArray, -1, c4672nM9863i.m10150M(), c4672nM9863i.m10173Y(), "", false, 6);
            return false;
        }
        if (c4655c2 != null) {
            if (TextUtils.equals(c4655c2.m9863i().m9533aP(), c4672nM9863i.m9533aP()) && TextUtils.equals(c4655c2.m9863i().m10150M(), c4672nM9863i.m10150M())) {
                c4672nM9863i.m10231ar();
                return true;
            }
            m7786a(jSONArray, -1, c4672nM9863i.m10150M(), c4672nM9863i.m10173Y(), "", false, 7);
            return false;
        }
        if (c4655c2 != null || aTAdInfo == null || !(aTAdInfo instanceof C4561k)) {
            return true;
        }
        if (m7787a((C4561k) aTAdInfo, c4655c)) {
            c4672nM9863i.m10231ar();
            return true;
        }
        m7786a(jSONArray, -1, c4672nM9863i.m10150M(), c4672nM9863i.m10173Y(), "", false, 7);
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7787a(C4561k c4561k, C4655c c4655c) {
        if (c4561k != null && c4655c != null) {
            String requestId = c4561k.getRequestId();
            String adsourceId = c4561k.getAdsourceId();
            C4672n c4672nM9863i = c4655c.m9863i();
            if (TextUtils.equals(requestId, c4672nM9863i.m9533aP()) && TextUtils.equals(adsourceId, c4672nM9863i.m10150M())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static void m7780a(ATBaseAdAdapter aTBaseAdAdapter, String str, String str2, C5273l c5273l, C4652bx c4652bx, Map<String, Object> map, C4606ae c4606ae) {
        Map<String, Object> mapM13880b = C5125t.m13864a().m13880b(str2);
        int[] iArr = {0};
        if (mapM13880b.containsKey(AbstractC4651bw.f12891X)) {
            try {
                iArr[0] = ((Integer) mapM13880b.get(AbstractC4651bw.f12891X)).intValue();
            } catch (Throwable unused) {
            }
        }
        C4672n c4672nM14331a = C5177ah.m14331a(str, str2, c5273l, 0, iArr[0], map, null, 0, c4606ae != null ? c4606ae.m8895d() : null);
        C5177ah.m14337a(c4672nM14331a, c4652bx, 0, true);
        C5177ah.m14330a(aTBaseAdAdapter, c4672nM14331a, c4652bx);
        c4672nM14331a.f13469t = 3;
        c4672nM14331a.m10306m(C5178ai.m14347a(c4652bx, (ATBaseAdAdapter) null));
        aTBaseAdAdapter.setRefresh(false);
    }

    /* JADX INFO: renamed from: a */
    private static void m7786a(JSONArray jSONArray, int i, String str, int i2, String str2, boolean z, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, i);
            jSONObject.put("unit_id", str);
            jSONObject.put("nw_firm_id", i2);
            jSONObject.put("nw_ver", str2);
            jSONObject.put("result", z ? 1 : 0);
            if (i3 != -1) {
                jSONObject.put("reason", i3);
            }
        } catch (Throwable th) {
            m7783a("checkCache failed in addCheckObjectInfo.", th);
        }
        jSONArray.put(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final void m7799a(C4655c c4655c, int i) {
        if (c4655c == null) {
            return;
        }
        C4672n c4672nM9863i = c4655c.m9863i();
        m7791b(c4672nM9863i.m9532aO(), c4655c.m9859e().getUnitGroupInfo());
        C4653by c4653by = this.f10956d.get(m7778a(c4672nM9863i.m9532aO(), c4672nM9863i.m10150M()));
        if (c4653by == null) {
            return;
        }
        c4653by.m9838a(c4655c);
        C4672n c4672nM9863i2 = c4655c.m9863i();
        if (c4672nM9863i2 == null || i == 5) {
            return;
        }
        C5160f.m14076a(c4672nM9863i2, i);
    }

    /* JADX INFO: renamed from: a */
    private void m7781a(C4655c c4655c) {
        if (c4655c == null) {
            return;
        }
        String strM9532aO = c4655c.m9863i().m9532aO();
        synchronized (C5125t.m13864a().m13868a(strM9532aO)) {
            try {
                List<C4655c> list = this.f10955c.get(strM9532aO);
                if (list != null) {
                    list.remove(c4655c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7801a(String str, C4652bx c4652bx, String str2) {
        synchronized (C5125t.m13864a().m13868a(str)) {
            List<C4655c> list = this.f10955c.get(str);
            if (list != null) {
                for (C4655c c4655c : list) {
                    if (TextUtils.equals(c4655c.m9863i().m10150M(), c4652bx.m9576G()) && TextUtils.equals(c4655c.m9863i().m9533aP(), str2)) {
                        m7799a(c4655c, 1);
                        m7781a(c4655c);
                        c4655c.m9867m();
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7782a(String str, int i) {
        m7800a(str, i, true, 1);
    }

    /* JADX INFO: renamed from: a */
    public final void m7802a(String str, List<ATAdInfo> list, boolean z, int i) {
        if (TextUtils.isEmpty(str) || list == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String sharedPlacementId = null;
        for (ATAdInfo aTAdInfo : list) {
            if (aTAdInfo != null) {
                if (aTAdInfo.getPlacementType() == 2) {
                    if (sharedPlacementId == null) {
                        sharedPlacementId = aTAdInfo.getSharedPlacementId();
                    }
                    if (z) {
                        arrayList.add(aTAdInfo);
                    }
                } else {
                    arrayList2.add(aTAdInfo);
                }
            }
        }
        if (arrayList2.size() > 0) {
            m7784a(str, arrayList2, i);
        }
        if (arrayList.size() > 0) {
            m7784a(sharedPlacementId, arrayList, i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7784a(String str, List<ATAdInfo> list, int i) {
        synchronized (C5125t.m13864a().m13868a(str)) {
            try {
                List<C4655c> list2 = this.f10955c.get(str);
                if (list2 == null) {
                    return;
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    ATAdInfo aTAdInfo = list.get(size);
                    if (aTAdInfo instanceof C4561k) {
                        C4561k c4561k = (C4561k) aTAdInfo;
                        String requestId = c4561k.getRequestId();
                        String adsourceId = c4561k.getAdsourceId();
                        if (!TextUtils.isEmpty(requestId) && !TextUtils.isEmpty(adsourceId)) {
                            int size2 = list2.size() - 1;
                            while (true) {
                                if (size2 >= 0) {
                                    C4655c c4655c = list2.get(size2);
                                    C4672n c4672nM9863i = c4655c.m9863i();
                                    if (TextUtils.equals(adsourceId, c4672nM9863i.m10150M()) && TextUtils.equals(requestId, c4672nM9863i.m9533aP())) {
                                        list2.remove(size2);
                                        C4515c.m7694a(c4655c, i);
                                        m7799a(c4655c, i);
                                        c4655c.m9867m();
                                        break;
                                    }
                                    size2--;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7798a(Context context, C4655c c4655c) {
        ATBaseAdAdapter aTBaseAdAdapterM9859e = c4655c.m9859e();
        C4672n c4672nM9863i = c4655c.m9863i();
        C4652bx unitGroupInfo = aTBaseAdAdapterM9859e != null ? aTBaseAdAdapterM9859e.getUnitGroupInfo() : null;
        if (c4672nM9863i != null) {
            String strM9532aO = c4672nM9863i.m9532aO();
            String strM9533aP = c4672nM9863i.m9533aP();
            C4575f c4575fM13867a = C5125t.m13864a().m13867a(strM9532aO, c4672nM9863i.m9534aQ());
            if (c4575fM13867a != null) {
                c4575fM13867a.m8444a(strM9533aP, unitGroupInfo != null ? C5201o.m14603a(unitGroupInfo) : 0.0d, unitGroupInfo);
            } else {
                C5160f.m14180b("AdManage is null--Show", "Id:" + strM9532aO + "--format:" + c4672nM9863i.m9534aQ() + "--adsource:" + c4672nM9863i.m10150M(), C4569s.m8182b().m8338r());
            }
            C5125t.m13864a().m13874a(strM9532aO, strM9533aP, m7796a(strM9532aO));
            C4439a.m7307a(context);
            C4439a.m7308a(c4672nM9863i, c4672nM9863i.m9534aQ(), c4672nM9863i.m9532aO(), c4672nM9863i.m10150M());
            C4442d.m7370a();
            c4672nM9863i.m9532aO();
            C4442d.m7370a();
            c4672nM9863i.m9532aO();
            c4672nM9863i.m10150M();
            m7799a(c4655c, 5);
            m7781a(c4655c);
            MediationBidManager mediationBidManagerM7765b = C4517f.m7755a().m7765b();
            if (mediationBidManagerM7765b != null) {
                mediationBidManagerM7765b.notifyWinnerDisplay(c4672nM9863i.m9532aO(), aTBaseAdAdapterM9859e.getUnitGroupInfo());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4653by m7792a(String str, C4652bx c4652bx) {
        return this.f10956d.get(m7778a(str, c4652bx.m9576G()));
    }

    /* JADX INFO: renamed from: b */
    private static void m7791b(String str, C4652bx c4652bx) {
        if (c4652bx == null) {
            return;
        }
        int iM9830y = c4652bx.m9830y();
        if (iM9830y != 3) {
            if (iM9830y == 4) {
                C4469b.m7444a();
                Context contextM8317g = C4569s.m8182b().m8317g();
                C4469b.m7444a();
                C4469b.m7447a(contextM8317g, C4469b.m7446a(str, c4652bx.m9576G(), c4652bx.m9795n()));
                return;
            }
            if (iM9830y != 7) {
                return;
            }
        }
        C4605ad c4605adM9612Y = c4652bx.m9612Y();
        C4523c.m7818a().m7821a(str, c4652bx.m9576G());
        if (c4605adM9612Y == null || TextUtils.isEmpty(c4605adM9612Y.token)) {
            return;
        }
        C4521a.m7805a().m7815a(C4569s.m8182b().m8317g(), c4605adM9612Y.token);
    }

    /* JADX INFO: renamed from: a */
    private static String m7778a(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: a */
    private static void m7783a(String str, Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        sb.append(th.getMessage());
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString() + "\n");
            }
        }
        C5160f.m14180b(str, sb.toString(), C4569s.m8182b().m8338r());
    }

    /* JADX INFO: renamed from: c */
    public final void m7804c(String str) {
        m7800a(str, -1, true, 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m7800a(String str, int i, boolean z, int i2) {
        List<ATAdInfo> listM8436a;
        if (TextUtils.isEmpty(str) || C4569s.m8182b().m8317g() == null) {
            return;
        }
        C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(str);
        String strValueOf = c5273lM15749a != null ? String.valueOf(c5273lM15749a.m15668ao()) : null;
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        synchronized (C5125t.m13864a().m13868a(str)) {
            try {
                if (this.f10955c.get(str) == null) {
                    return;
                }
                C4575f c4575fM8382a = C4575f.m8382a(C4569s.m8182b().m8317g(), str, strValueOf);
                if (c4575fM8382a != null) {
                    if (z) {
                        listM8436a = c4575fM8382a.m8435a(C4569s.m8182b().m8317g());
                    } else {
                        listM8436a = c4575fM8382a.m8436a(C4569s.m8182b().m8317g(), (C4606ae) null);
                    }
                    if (listM8436a != null && listM8436a.size() != 0) {
                        if (i >= listM8436a.size() - 1) {
                            return;
                        }
                        List<ATAdInfo> arrayList = new ArrayList<>();
                        if (i >= 0) {
                            while (true) {
                                i++;
                                if (i >= listM8436a.size()) {
                                    break;
                                } else {
                                    arrayList.add(listM8436a.get(i));
                                }
                            }
                        } else {
                            arrayList.addAll(listM8436a);
                        }
                        m7802a(str, arrayList, z, i2);
                    }
                }
            } finally {
            }
        }
    }
}
