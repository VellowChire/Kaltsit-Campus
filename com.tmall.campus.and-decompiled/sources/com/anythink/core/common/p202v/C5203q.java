package com.anythink.core.common.p202v;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATCustomContentInfo;
import com.anythink.core.api.ATCustomContentResult;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4663e;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.p212d.p214b.C5255e;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.q */
/* JADX INFO: loaded from: classes2.dex */
public class C5203q {

    /* JADX INFO: renamed from: a */
    private static final String f17804a = "q";

    /* JADX INFO: renamed from: a */
    public static ATCustomContentInfo m14686a(List<ATCustomContentInfo> list) {
        try {
            ATCustomContentResult aTCustomContentResultM14689c = m14689c(list);
            if (aTCustomContentResultM14689c != null) {
                return aTCustomContentResultM14689c.getCustomContentInfoList().get(0);
            }
        } catch (Throwable unused) {
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: b */
    public static ATCustomContentResult m14688b(List<ATCustomContentInfo> list) {
        try {
            return m14689c(list);
        } catch (Throwable unused) {
            return new ATCustomContentResult(list);
        }
    }

    /* JADX INFO: renamed from: c */
    private static ATCustomContentResult m14689c(List<ATCustomContentInfo> list) {
        String strValueOf;
        int i;
        C5273l c5273lM15749a;
        C4655c c4655cM8447b;
        C4655c c4655c;
        int i2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (list == null || list.size() == 0) {
            Log.e(f17804a, "List<ATCustomContentInfo> can not be empty");
            return null;
        }
        ArrayList<ATCustomContentInfo> arrayList = new ArrayList(list);
        if (!C4569s.m8182b().m8246X()) {
            return m14690d(arrayList);
        }
        LinkedList linkedList = new LinkedList();
        for (ATCustomContentInfo aTCustomContentInfo : arrayList) {
            if (aTCustomContentInfo != null) {
                try {
                    String customContentString = aTCustomContentInfo.getCustomContentString();
                    double customContentDouble = aTCustomContentInfo.getCustomContentDouble();
                    double dM9584K = 0.0d;
                    if (customContentDouble > 0.0d) {
                        dM9584K = customContentDouble;
                        i2 = 2;
                        c4655c = null;
                    } else if (TextUtils.isEmpty(customContentString)) {
                        c4655cM8447b = null;
                        c4655c = c4655cM8447b;
                        i2 = 0;
                    } else {
                        try {
                            c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(customContentString);
                        } catch (Throwable unused) {
                            c4655cM8447b = null;
                        }
                        if (c5273lM15749a == null) {
                            throw new RuntimeException("placementId: " + customContentString + ", place strategy is null");
                        }
                        C4575f c4575fM13867a = C5125t.m13864a().m13867a(customContentString, String.valueOf(c5273lM15749a.m15668ao()));
                        if (c4575fM13867a == null) {
                            throw new RuntimeException("The \" + placementId + \" object has not been created yet!");
                        }
                        c4655cM8447b = c4575fM13867a.m8447b(C4569s.m8182b().m8317g(), false, false, new C4606ae());
                        if (c4655cM8447b == null) {
                            throw new RuntimeException("no cache, placementId: ".concat(String.valueOf(customContentString)));
                        }
                        try {
                            c4655c = c4655cM8447b;
                            dM9584K = c4655cM8447b.m9859e().getUnitGroupInfo().m9584K();
                            i2 = 1;
                        } catch (Throwable unused2) {
                            c4655c = c4655cM8447b;
                            i2 = 0;
                        }
                        c4655c = c4655cM8447b;
                        i2 = 0;
                    }
                    linkedList.add(new a(i2, aTCustomContentInfo, dM9584K, c4655c));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        if (linkedList.size() == 0) {
            return new ATCustomContentResult(arrayList);
        }
        Collections.sort(linkedList);
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = linkedList.iterator();
        String str = "";
        String customContentString2 = "";
        double d = -1.0d;
        ATCustomContentInfo aTCustomContentInfo2 = null;
        int i3 = 0;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                ATCustomContentInfo aTCustomContentInfo3 = aVar.f17806b;
                Iterator it2 = it;
                double d2 = aVar.f17807c;
                C4655c c4655c2 = aVar.f17808d;
                if (aTCustomContentInfo2 == null) {
                    i3 = aVar.f17805a;
                    aTCustomContentInfo2 = aTCustomContentInfo3;
                    customContentString2 = aTCustomContentInfo3.getCustomContentString();
                    d = d2;
                }
                if (c4655c2 != null) {
                    aTCustomContentInfo3.setATAdInfo(c4655c2.m9870p());
                }
                arrayList2.add(aTCustomContentInfo3);
                JSONObject jSONObject = new JSONObject();
                String str2 = str;
                try {
                    if (aTCustomContentInfo3.getCustomContentObject() instanceof String) {
                        i = i3;
                        try {
                            jSONObject.put("custom_string", aTCustomContentInfo3.getCustomContentObject());
                        } catch (Throwable unused3) {
                        }
                    } else {
                        i = i3;
                    }
                    jSONObject.put(C5255e.a.f18114h, String.valueOf(d2));
                    if (aVar.f17805a != 2) {
                        jSONObject.put(C4902f.f15217bn, aTCustomContentInfo3.getCustomContentString());
                        C4672n c4672nM9863i = c4655c2 != null ? c4655c2.m9863i() : null;
                        jSONObject.put("req_id", c4672nM9863i != null ? c4672nM9863i.m9533aP() : str2);
                        jSONObject.put("network_firm_id", c4672nM9863i != null ? c4672nM9863i.m10173Y() : 0);
                        jSONObject.put("adsource_id", c4672nM9863i != null ? c4672nM9863i.m10150M() : str2);
                        jSONObject.put("adsource_isheaderbidding", (c4672nM9863i == null || !c4672nM9863i.m10147K()) ? 0 : 1);
                        jSONObject.put("network_placement_id", c4672nM9863i != null ? c4672nM9863i.m10353y() : str2);
                    }
                    jSONArray.put(jSONObject);
                } catch (Throwable unused4) {
                    i = i3;
                }
                it = it2;
                str = str2;
                i3 = i;
            }
        }
        if (i3 == 2) {
            strValueOf = String.valueOf(d);
        } else {
            strValueOf = i3 == 1 ? customContentString2 : null;
        }
        C4663e c4663e = new C4663e(jSONArray, i3, strValueOf, SystemClock.elapsedRealtime() - jElapsedRealtime);
        C4672n c4672n = new C4672n();
        c4672n.m10190a(c4663e);
        C5159e.m14054a(C4569s.m8182b().m8317g());
        C5159e.m14055a(26, c4672n);
        return new ATCustomContentResult(arrayList2);
    }

    /* JADX INFO: renamed from: d */
    private static ATCustomContentResult m14690d(List<ATCustomContentInfo> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ATCustomContentInfo aTCustomContentInfo : list) {
            if (aTCustomContentInfo != null) {
                if (TextUtils.isEmpty(aTCustomContentInfo.getCustomContentString())) {
                    arrayList.add(aTCustomContentInfo);
                } else {
                    arrayList2.add(aTCustomContentInfo);
                }
            }
        }
        if (arrayList.size() != 0) {
            Collections.sort(arrayList, new Comparator<ATCustomContentInfo>() { // from class: com.anythink.core.common.v.q.1
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(ATCustomContentInfo aTCustomContentInfo2, ATCustomContentInfo aTCustomContentInfo3) {
                    ATCustomContentInfo aTCustomContentInfo4 = aTCustomContentInfo2;
                    ATCustomContentInfo aTCustomContentInfo5 = aTCustomContentInfo3;
                    if (aTCustomContentInfo4.getCustomContentDouble() > aTCustomContentInfo5.getCustomContentDouble()) {
                        return -1;
                    }
                    return aTCustomContentInfo4.getCustomContentDouble() < aTCustomContentInfo5.getCustomContentDouble() ? 1 : 0;
                }

                /* JADX INFO: renamed from: a */
                private static int m14691a(ATCustomContentInfo aTCustomContentInfo2, ATCustomContentInfo aTCustomContentInfo3) {
                    if (aTCustomContentInfo2.getCustomContentDouble() > aTCustomContentInfo3.getCustomContentDouble()) {
                        return -1;
                    }
                    return aTCustomContentInfo2.getCustomContentDouble() < aTCustomContentInfo3.getCustomContentDouble() ? 1 : 0;
                }
            });
        }
        arrayList.addAll(arrayList2);
        return new ATCustomContentResult(arrayList);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.q$a */
    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a */
        int f17805a;

        /* JADX INFO: renamed from: b */
        ATCustomContentInfo f17806b;

        /* JADX INFO: renamed from: c */
        double f17807c;

        /* JADX INFO: renamed from: d */
        C4655c f17808d;

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
            double d = this.f17807c;
            double d2 = aVar.f17807c;
            if (d > d2) {
                return -1;
            }
            return d < d2 ? 1 : 0;
        }

        public a(int i, ATCustomContentInfo aTCustomContentInfo, double d, C4655c c4655c) {
            this.f17805a = i;
            this.f17806b = aTCustomContentInfo;
            this.f17807c = d;
            this.f17808d = c4655c;
        }

        /* JADX INFO: renamed from: a */
        private int m14692a(a aVar) {
            double d = this.f17807c;
            double d2 = aVar.f17807c;
            if (d > d2) {
                return -1;
            }
            return d < d2 ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14687a(ATCustomContentResult aTCustomContentResult, C4672n c4672n) {
        List<ATCustomContentInfo> customContentInfoList;
        ATAdInfo adInfo;
        if (aTCustomContentResult == null || c4672n == null || (customContentInfoList = aTCustomContentResult.getCustomContentInfoList()) == null || customContentInfoList.size() == 0) {
            return;
        }
        c4672n.m10183a(aTCustomContentResult);
        String strM9533aP = c4672n.m9533aP();
        String strM10150M = c4672n.m10150M();
        for (ATCustomContentInfo aTCustomContentInfo : customContentInfoList) {
            if (aTCustomContentInfo != null && (adInfo = aTCustomContentInfo.getAdInfo()) != null) {
                String requestId = adInfo.getRequestId();
                String adsourceId = adInfo.getAdsourceId();
                if (TextUtils.equals(strM9533aP, requestId) && TextUtils.equals(strM10150M, adsourceId)) {
                    double dM10317p = c4672n.m10317p();
                    double dM10321q = c4672n.m10321q();
                    if (adInfo instanceof C4561k) {
                        C4561k c4561k = (C4561k) adInfo;
                        c4561k.m8139a(dM10317p);
                        c4561k.m8140b(dM10321q);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
