package com.anythink.core.common.p202v;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.anythink.core.api.ATAdFilter;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4543c;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p114a.C4529i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4611aj;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4644bp;
import com.anythink.core.common.p121h.C4645bq;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4653by;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4658cc;
import com.anythink.core.common.p121h.C4667i;
import com.anythink.core.common.p121h.C4669k;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4684z;
import com.anythink.core.common.p144k.InterfaceC4819f;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p205w.p206a.C5215a;
import com.anythink.core.common.p205w.p206a.p207a.C5219d;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c;
import com.anythink.core.p102a.C4439a;
import com.anythink.core.p102a.C4441c;
import com.anythink.core.p102a.C4442d;
import com.anythink.core.p109c.C4517f;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p212d.C5245a;
import com.anythink.core.p212d.C5250b;
import com.anythink.core.p212d.p213a.C5249d;
import com.anythink.core.p215e.C5267f;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5282u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.anythink.core.common.v.ac */
/* JADX INFO: loaded from: classes2.dex */
public final class C5172ac {

    /* JADX INFO: renamed from: a */
    static Random f17563a = new Random();

    /* JADX INFO: renamed from: b */
    private static final String f17564b = "PlacementPrepareUtils";

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static final C4645bq m14294a(C5273l c5273l, C4672n c4672n) {
        List<C4652bx> listM14296a;
        List<C4652bx> listM15796a;
        List<C4652bx> listM15804c;
        List<C4652bx> listM15805d;
        List<C4652bx> listM15806e;
        if (c5273l == null) {
            return null;
        }
        ATAdRequest aTAdRequestM10177a = c4672n.m10177a();
        if (aTAdRequestM10177a != null) {
            c5273l.m15629a(aTAdRequestM10177a);
        }
        if (c4672n.m10219ak()) {
            listM14296a = new ArrayList<>();
            listM15796a = C5282u.m15797a(c5273l, c5273l.m15623Y());
            listM15804c = new ArrayList<>();
            listM15805d = new ArrayList<>();
            listM15806e = new ArrayList<>();
        } else {
            listM14296a = m14296a(c4672n, c5273l, C5282u.m15803b(c5273l));
            listM15796a = C5282u.m15796a(c5273l);
            listM15804c = C5282u.m15804c(c5273l);
            C5245a.m14956a().m14963a(c4672n, listM14296a, c5273l);
            C5245a.m14956a().m14963a(c4672n, listM15804c, c5273l);
            listM15805d = C5282u.m15805d(c5273l);
            listM15806e = C5282u.m15806e(c5273l);
        }
        C4645bq c4645bq = new C4645bq(c5273l, c4672n, listM14296a.size() + listM15796a.size() + listM15804c.size() + listM15805d.size() + listM15806e.size());
        c4645bq.m9461a(listM14296a);
        c4645bq.m9463b(listM15796a);
        c4645bq.m9469e(listM15804c);
        c4645bq.m9465c(listM15805d);
        c4645bq.m9467d(listM15806e);
        m14304b(c5273l, c4645bq.m9464c(), listM14296a);
        m14304b(c5273l, c4645bq.m9464c(), listM15796a);
        m14304b(c5273l, c4645bq.m9464c(), listM15804c);
        m14304b(c5273l, c4645bq.m9464c(), listM15805d);
        m14304b(c5273l, c4645bq.m9464c(), listM15806e);
        return c4645bq;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<C4652bx> m14296a(C4672n c4672n, C5273l c5273l, List<C4652bx> list) {
        C5267f c5267fM15726j;
        C5249d c5249dM15011a;
        if (C4569s.m8182b().m8225B()) {
            return list;
        }
        if ((c4672n.m10165U() != 9 || !c5273l.m15698bf() || !c5273l.m15699bg()) && (c5267fM15726j = c5273l.m15726j()) != null && list.size() > c5267fM15726j.m15398f() && (c5249dM15011a = C5250b.m15010a().m15011a(c4672n.m9532aO(), c5273l, c5267fM15726j)) != null) {
            double d = c5249dM15011a.f18076a;
            if (d > 0.0d) {
                double dM15397e = c5267fM15726j.m15397e() * d;
                if (C5201o.m14603a(list.get(0)) <= dM15397e) {
                    return list;
                }
                int size = list.size() - 1;
                int size2 = list.size() - 1;
                HashMap map = new HashMap();
                for (int i = 0; i < list.size(); i++) {
                    double dM14603a = C5201o.m14603a(list.get(i));
                    if (!map.containsKey(String.valueOf(dM14603a))) {
                        map.put(String.valueOf(dM14603a), Integer.valueOf(i));
                    }
                    if (size2 == list.size() - 1) {
                        if (dM14603a == d) {
                            size2 = i - c5267fM15726j.m15398f();
                        } else if (dM14603a < d) {
                            if (i > 0) {
                                size2 = ((Integer) map.get(String.valueOf(C5201o.m14603a(list.get(i - 1))))).intValue() - c5267fM15726j.m15398f();
                            }
                        }
                    }
                    if (size == list.size() - 1) {
                        if (dM14603a == dM15397e) {
                            size = i;
                        } else if (dM14603a < dM15397e) {
                            size = i - 1;
                        }
                    }
                    if (size <= 0 || size2 <= 0 || (size < list.size() - 1 && size2 < list.size() - 1)) {
                        break;
                    }
                }
                int iMin = Math.min(size, size2);
                if (iMin <= 0) {
                    return list;
                }
                C4652bx c4652bx = list.get(iMin);
                double dM14603a2 = C5201o.m14603a(c4652bx);
                String strM9576G = c4652bx.m9576G();
                Integer num = (Integer) map.get(String.valueOf(dM14603a2));
                if (num != null) {
                    iMin = num.intValue();
                    strM9576G = list.get(iMin).m9576G();
                }
                List<C4652bx> listSubList = list.subList(iMin, list.size());
                int[] iArrM15399g = c5267fM15726j.m15399g();
                if (iArrM15399g != null && iArrM15399g.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    List<C4652bx> listSubList2 = list.subList(0, iMin);
                    for (int i2 = 0; i2 < listSubList2.size(); i2++) {
                        C4652bx c4652bx2 = listSubList2.get(i2);
                        if (m14302a(iArrM15399g, c4652bx2.m9795n())) {
                            arrayList.add(c4652bx2);
                        }
                    }
                    if (arrayList.size() > 0) {
                        listSubList.addAll(0, arrayList);
                    }
                }
                C5160f.m14084a(c4672n, c5267fM15726j, c5249dM15011a.f18077b, d, strM9576G, dM14603a2, c5267fM15726j.m15400h());
                return listSubList;
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14302a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static List<C4652bx> m14295a(final C4645bq c4645bq, List<C4652bx> list) {
        return C5201o.m14610a(list, new InterfaceC4819f() { // from class: com.anythink.core.common.v.ac.1
            @Override // com.anythink.core.common.p144k.InterfaceC4819f
            /* JADX INFO: renamed from: a */
            public final void mo11423a(C4652bx c4652bx, int i, int i2) {
                c4652bx.m9587L(i);
                if (i2 >= 0) {
                    c4652bx.m9585K(i2);
                    C4653by c4653byM7792a = C4520a.m7776a().m7792a(c4645bq.m9464c().m9532aO(), c4652bx);
                    if (c4653byM7792a != null) {
                        c4653byM7792a.m9840b(c4652bx.m9639aE());
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m14303b(C4645bq c4645bq, List<C4652bx> list) {
        List<C4652bx> listM9466d = c4645bq.m9466d();
        List<C4652bx> listM9468e = c4645bq.m9468e();
        List<C4652bx> listM9470f = c4645bq.m9470f();
        List<C4652bx> listM9471g = c4645bq.m9471g();
        m14298a(listM9466d, listM9468e, c4645bq.m9464c(), list);
        m14298a(listM9466d, listM9470f, c4645bq.m9464c(), list);
        m14298a(listM9466d, listM9471g, c4645bq.m9464c(), list);
    }

    /* JADX INFO: renamed from: a */
    private static void m14298a(List<C4652bx> list, List<C4652bx> list2, C4672n c4672n, List<C4652bx> list3) {
        String strM9532aO = c4672n.m9532aO();
        if (list == null || list2 == null) {
            return;
        }
        boolean z = false;
        for (int size = list2.size() - 1; size >= 0; size--) {
            C4652bx c4652bx = list2.get(size);
            if (c4652bx.m9691av()) {
                list3.add(c4652bx);
            }
            if (!m14301a(strM9532aO, c4652bx)) {
                C4653by c4653byM7792a = C4520a.m7776a().m7792a(strM9532aO, c4652bx);
                C4652bx c4652bx2 = null;
                C4655c c4655cM10037a = c4653byM7792a != null ? c4653byM7792a.m9836a((C4605ad) null).m10037a() : null;
                if (c4655cM10037a != null) {
                    c4652bx.m9628a(c4655cM10037a.m9859e().getUnitGroupInfo(), 0, 3, 1);
                    c4652bx2 = c4652bx;
                }
                if (c4652bx2 == null) {
                    try {
                        C4605ad c4605adM7762a = C4517f.m7755a().m7762a(strM9532aO, c4652bx);
                        if (c4605adM7762a != null && !c4605adM7762a.m8858a()) {
                            c4652bx.m9626a(c4605adM7762a, 0, 2, 1);
                            c4652bx2 = c4652bx;
                        } else if (c4605adM7762a != null) {
                            C4515c.m7690a(c4605adM7762a, new C4625ax(1, c4652bx, c4672n), true, 25);
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (c4652bx2 != null) {
                    try {
                        if (c4652bx.m9830y() == 7) {
                            z = true;
                        }
                        list2.remove(size);
                        C5201o.m14615a(list, c4652bx);
                        if (c4652bx.m9691av() && c4652bx.m9689at()) {
                            list3.remove(c4652bx);
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (z) {
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                if (list2.get(size2).m9830y() == 7) {
                    list2.remove(size2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b3  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m14304b(C5273l c5273l, C4672n c4672n, List<C4652bx> list) {
        int i;
        String desc;
        C4611aj c4611ajMo14781a;
        int i2;
        String str;
        String str2;
        C4667i c4667iM13882c;
        Boolean boolM7882b;
        Iterator<C4652bx> it = list.iterator();
        while (it.hasNext()) {
            C4652bx next = it.next();
            int iM10165U = c4672n.m10165U();
            C4672n c4672nM10210ag = c4672n.m10210ag();
            String strM9532aO = c4672n.m9532aO();
            C5177ah.m14337a(c4672nM10210ag, next, 0, false);
            C4644bp.a aVarM7311a = C4439a.m7307a(C4569s.m8182b().m8317g()).m7311a(strM9532aO, next.m9576G(), c5273l.m15668ao());
            int i3 = aVarM7311a != null ? aVarM7311a.f12862e : 0;
            int i4 = aVarM7311a != null ? aVarM7311a.f12861d : 0;
            Context contextM8317g = C4569s.m8182b().m8317g();
            Pair<Integer, List<String>> pairM8233K = C4569s.m8182b().m8233K();
            if (pairM8233K != null && ((Integer) pairM8233K.first).intValue() == 1) {
                List list2 = (List) pairM8233K.second;
                if (list2 != null && !list2.isEmpty()) {
                    if (list2.contains(String.valueOf(next.m9795n()))) {
                        next.m9777i("Filter ad source loading for specified channel id on risky devices.");
                        C5170aa.m14276a(strM9532aO, c4672n, "Filter ad source loading for specified channel id on risky devices.", next, i3, i4, list2);
                        C5160f.m14078a(c4672nM10210ag, 28, ErrorCode.getErrorCode(ErrorCode.adSourceLoadRiskError, "", "Filter ad source loading for specified channel id on risky devices."));
                    }
                    next.m9791m();
                    it.remove();
                } else {
                    next.m9777i("Filter ad source loading across all channels on risky devices.");
                    C5170aa.m14275a(strM9532aO, c4672n, "Filter ad source loading across all channels on risky devices.", next, i3, i4);
                    C5160f.m14078a(c4672nM10210ag, 27, ErrorCode.getErrorCode(ErrorCode.adSourceLoadRiskError, "", "Filter ad source loading across all channels on risky devices."));
                    next.m9791m();
                    it.remove();
                }
            } else {
                AdError adErrorM14293a = m14293a(1, c4672nM10210ag, next, (C4684z) null);
                int i5 = 9;
                if (adErrorM14293a != null) {
                    String code = adErrorM14293a.getCode();
                    code.hashCode();
                    switch (code) {
                        case "2032":
                            i5 = 29;
                            break;
                        case "2033":
                            i5 = 30;
                            break;
                        case "2034":
                            i5 = 31;
                            break;
                    }
                    next.m9777i(adErrorM14293a.getPlatformMSG());
                    c4672nM10210ag.m10313o(next.m9707bF());
                    c4672nM10210ag.m10133D(next.m9708bG());
                    C5170aa.m14275a(strM9532aO, c4672n, adErrorM14293a.getPlatformMSG(), next, i3, i4);
                    C5160f.m14078a(c4672nM10210ag, i5, adErrorM14293a);
                } else {
                    List<String> listM8234L = C4569s.m8182b().m8234L();
                    C4569s.m8182b();
                    if (C4569s.m8167a(listM8234L, String.valueOf(next.m9795n()))) {
                        next.m9777i("Forbid network by developer");
                        C5170aa.m14276a(strM9532aO, c4672n, "Forbid network by developer", next, i3, i4, listM8234L);
                        C5160f.m14078a(c4672nM10210ag, 14, ErrorCode.getErrorCode(ErrorCode.forbidNetworkByDeveloper, "", "Forbid network by developer"));
                    } else if (C5178ai.m14351b(next) && C4529i.m7874a(contextM8317g).m7881a(next.m9576G())) {
                        next.m9777i("Adx bid Pacing");
                        C5170aa.m14275a(strM9532aO, c4672n, "Adx bid Pacing", next, i3, i4);
                        C5160f.m14078a(c4672nM10210ag, 12, ErrorCode.getErrorCode(ErrorCode.inAdxBidInterval, "", "Adx bid Pacing"));
                    } else {
                        int iM7310a = C4439a.m7307a(contextM8317g).m7310a(strM9532aO, next, c5273l.m15668ao());
                        if (iM7310a != -1) {
                            next.m9784k(-5);
                            next.m9777i("Out of Cap");
                            C5170aa.m14275a(strM9532aO, c4672n, "Out of Cap", next, i3, i4);
                            switch (iM7310a) {
                                case 8:
                                    i = 19;
                                    break;
                                case 9:
                                    i = 20;
                                    break;
                                case 10:
                                    i = 21;
                                    break;
                                case 11:
                                    i = 22;
                                    break;
                                default:
                                    i = 2;
                                    break;
                            }
                            C5160f.m14078a(c4672nM10210ag, i, ErrorCode.getErrorCode(ErrorCode.outOfCapError, "", "Out of Cap"));
                        } else {
                            C4442d.m7370a();
                            int iM7368a = C4442d.m7368a(strM9532aO, next);
                            if (iM7368a != -1) {
                                next.m9784k(-6);
                                next.m9777i("Out of Pacing");
                                C5170aa.m14275a(strM9532aO, c4672n, "Out of Pacing", next, i3, i4);
                                C5160f.m14078a(c4672nM10210ag, iM7368a != 12 ? iM7368a != 13 ? 3 : 24 : 23, ErrorCode.getErrorCode(ErrorCode.inPacingError, "", "Out of Pacing"));
                            } else if (C4543c.m8013a().m8020a(next)) {
                                next.m9784k(-6);
                                next.m9777i("Request fail in pacing");
                                C5170aa.m14275a(strM9532aO, c4672n, "Request fail in pacing", next, i3, i4);
                                C5160f.m14078a(c4672nM10210ag, 4, ErrorCode.getErrorCode(ErrorCode.inRequestFailPacing, "", "Request fail in pacing"));
                            } else {
                                List<String> listM8328m = C4569s.m8182b().m8328m(strM9532aO);
                                if (listM8328m != null && listM8328m.contains(next.m9576G())) {
                                    next.m9784k(-8);
                                    next.m9777i("Request fail in filter list");
                                    C5170aa.m14276a(strM9532aO, c4672n, "Request fail in filter list", next, i3, i4, listM8328m);
                                    C5160f.m14078a(c4672nM10210ag, 5, ErrorCode.getErrorCode(ErrorCode.filterSourceError, "", "Request fail in filter list"));
                                } else {
                                    List<String> listM8331n = C4569s.m8182b().m8331n(strM9532aO);
                                    if (listM8331n != null && listM8331n.contains(String.valueOf(next.m9795n()))) {
                                        next.m9784k(-8);
                                        next.m9777i("Filter by network firm id.");
                                        C5170aa.m14276a(strM9532aO, c4672n, "Filter by network firm id.", next, i3, i4, listM8331n);
                                        C5160f.m14078a(c4672nM10210ag, 9, ErrorCode.getErrorCode(ErrorCode.networkFirmIdFilterSourceError, "", "Filter by network firm id."));
                                    } else if (next.m9827w()) {
                                        if (C5178ai.m14351b(next) && (boolM7882b = C4529i.m7874a(contextM8317g).m7882b(next.m9576G())) != null) {
                                            if (boolM7882b.booleanValue()) {
                                                next.m9777i("Adx bid fail in pacing");
                                                C5170aa.m14275a(strM9532aO, c4672n, "Bid fail in pacing", next, i3, i4);
                                                C5160f.m14078a(c4672nM10210ag, 13, ErrorCode.getErrorCode(ErrorCode.inAdxBidFailedInterval, "", "Adx Bid fail in pacing"));
                                            }
                                            if (next.m9679aj() == 1) {
                                                if (!C4543c.m8013a().m8019a(iM10165U, c5273l, next)) {
                                                }
                                                next.m9791m();
                                                it.remove();
                                            }
                                        } else {
                                            if (C4543c.m8013a().m8022b(next)) {
                                                next.m9784k(-7);
                                                next.m9777i("Bid fail in pacing");
                                                C5170aa.m14275a(strM9532aO, c4672n, "Bid fail in pacing", next, i3, i4);
                                                C5160f.m14078a(c4672nM10210ag, 4, ErrorCode.getErrorCode(ErrorCode.inRequestFailPacing, "", "Bid fail in pacing"));
                                            }
                                            if (next.m9679aj() == 1 && next.m9830y() == 2 && (c4667iM13882c = C5125t.m13864a().m13882c(strM9532aO)) != null && c4667iM13882c.m10036a(next)) {
                                                next.m9784k(-7);
                                                next.m9777i("Can't Load On Showing");
                                                C5170aa.m14275a(strM9532aO, c4672n, "Can't Load On Showing", next, i3, i4);
                                                C5160f.m14078a(c4672n, 7, ErrorCode.getErrorCode(ErrorCode.loadInShowingFilter, "", "Can't Load On Showing"));
                                            }
                                            next.m9791m();
                                            it.remove();
                                        }
                                    } else {
                                        if (!C4543c.m8013a().m8019a(iM10165U, c5273l, next)) {
                                            next.m9784k(-8);
                                            next.m9777i("Error Code Request fail in pacing");
                                            C5170aa.m14275a(strM9532aO, c4672n, "Error Code Request fail in pacing", next, i3, i4);
                                            C5160f.m14078a(c4672nM10210ag, 10, ErrorCode.getErrorCode(ErrorCode.inNetworkErrorCodeRequestFailPacing, "", "Error Code Request fail in pacing"));
                                        } else if (iM10165U != 0 && next.m9652aR() == 1) {
                                            next.m9777i("System splash not allow preload");
                                            C5170aa.m14275a(strM9532aO, c4672n, "System splash not allow preload", next, i3, i4);
                                            C5160f.m14078a(c4672nM10210ag, 11, ErrorCode.getErrorCode(ErrorCode.filterByRefreshSystemSplash, ErrorCode.filterByRefreshSystemSplash, "System splash not allow preload"));
                                        } else {
                                            int iM7366a = C4441c.m7356a().m7366a(contextM8317g, next, strM9532aO, c5273l.m15668ao());
                                            if (iM7366a != -1) {
                                                next.m9777i("The adSource load too many times within the specified time period.");
                                                C5170aa.m14275a(strM9532aO, c4672n, "The adSource load too many times within the specified time period.", next, i3, i4);
                                                C5160f.m14078a(c4672nM10210ag, iM7366a, ErrorCode.getErrorCode(ErrorCode.adSourceLoadCappingError, "", "The adSource load too many times within the specified time period."));
                                            } else {
                                                C4441c.m7356a();
                                                C4669k c4669kM7357a = C4441c.m7357a(contextM8317g, next);
                                                if (c4669kM7357a != null) {
                                                    AdError adErrorM10044b = c4669kM7357a.m10044b();
                                                    if (adErrorM10044b == null) {
                                                        desc = "";
                                                    } else {
                                                        desc = adErrorM10044b.getDesc();
                                                    }
                                                    next.m9777i(desc);
                                                    C5170aa.m14275a(strM9532aO, c4672n, desc, next, i3, i4);
                                                    C5160f.m14078a(c4672nM10210ag, c4669kM7357a.m10043a(), adErrorM10044b);
                                                } else {
                                                    InterfaceC5223c interfaceC5223c = (InterfaceC5223c) C5219d.m14794a(strM9532aO, InterfaceC5223c.class);
                                                    if (interfaceC5223c != null && (c4611ajMo14781a = interfaceC5223c.mo14781a(next)) != null) {
                                                        if (c4611ajMo14781a.m8993d() != C5215a.a.f17883b) {
                                                            i2 = 17;
                                                            str = ErrorCode.filterByMatchNetworkErrorCode;
                                                            str2 = "AD platform's error code strategy limit2";
                                                        } else {
                                                            i2 = 16;
                                                            str = ErrorCode.filterByMNErrorCodeReqLimit;
                                                            str2 = "AD platform's error code strategy limit1";
                                                        }
                                                        int i6 = i2;
                                                        String str3 = str;
                                                        String str4 = str2;
                                                        next.m9777i(str4);
                                                        C5170aa.m14275a(strM9532aO, c4672n, str4, next, i3, i4);
                                                        C5160f.m14078a(c4672nM10210ag, i6, ErrorCode.getErrorCode(str3, str3, str4));
                                                    }
                                                }
                                            }
                                        }
                                        next.m9791m();
                                        it.remove();
                                    }
                                }
                            }
                        }
                    }
                }
                next.m9791m();
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14297a(C5273l c5273l, C4672n c4672n, List<C4652bx> list) {
        int i;
        Iterator<C4652bx> it = list.iterator();
        while (it.hasNext()) {
            C4652bx next = it.next();
            C4672n c4672nM10210ag = c4672n.m10210ag();
            String strM9532aO = c4672n.m9532aO();
            C5177ah.m14337a(c4672nM10210ag, next, 0, false);
            C4644bp.a aVarM7311a = C4439a.m7307a(C4569s.m8182b().m8317g()).m7311a(strM9532aO, next.m9576G(), c5273l.m15668ao());
            int i2 = aVarM7311a != null ? aVarM7311a.f12862e : 0;
            int i3 = aVarM7311a != null ? aVarM7311a.f12861d : 0;
            AdError adErrorM14293a = m14293a(0, c4672nM10210ag, next, (C4684z) null);
            if (adErrorM14293a != null) {
                String code = adErrorM14293a.getCode();
                code.hashCode();
                switch (code) {
                    case "2032":
                        i = 29;
                        break;
                    case "2033":
                        i = 30;
                        break;
                    case "2034":
                        i = 31;
                        break;
                    default:
                        i = 9;
                        break;
                }
                int i4 = i;
                next.m9777i(adErrorM14293a.getPlatformMSG());
                c4672nM10210ag.m10313o(next.m9707bF());
                c4672nM10210ag.m10133D(next.m9708bG());
                C5170aa.m14275a(strM9532aO, c4672n, adErrorM14293a.getPlatformMSG(), next, i2, i3);
                C5160f.m14078a(c4672nM10210ag, i4, adErrorM14293a);
                next.m9791m();
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14300a(C5273l c5273l, C4672n c4672n, C4652bx c4652bx) {
        int i;
        C4672n c4672nM10210ag = c4672n.m10210ag();
        String strM9532aO = c4672n.m9532aO();
        C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
        C4644bp.a aVarM7311a = C4439a.m7307a(C4569s.m8182b().m8317g()).m7311a(strM9532aO, c4652bx.m9576G(), c5273l.m15668ao());
        int i2 = aVarM7311a != null ? aVarM7311a.f12862e : 0;
        int i3 = aVarM7311a != null ? aVarM7311a.f12861d : 0;
        AdError adErrorM14293a = m14293a(0, c4672nM10210ag, c4652bx, (C4684z) null);
        if (adErrorM14293a == null) {
            return false;
        }
        String code = adErrorM14293a.getCode();
        code.hashCode();
        switch (code) {
            case "2032":
                i = 29;
                break;
            case "2033":
                i = 30;
                break;
            case "2034":
                i = 31;
                break;
            default:
                i = 9;
                break;
        }
        int i4 = i;
        c4652bx.m9777i(adErrorM14293a.getPlatformMSG());
        c4672nM10210ag.m10313o(c4652bx.m9707bF());
        c4672nM10210ag.m10133D(c4652bx.m9708bG());
        C5170aa.m14275a(strM9532aO, c4672n, adErrorM14293a.getPlatformMSG(), c4652bx, i2, i3);
        C5160f.m14078a(c4672nM10210ag, i4, adErrorM14293a);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static AdError m14293a(int i, C4672n c4672n, C4652bx c4652bx, C4684z c4684z) {
        Map<String, ATAdFilter> mapM8279ab;
        ATAdFilter aTAdFilter;
        if (c4672n == null || c4652bx == null || (mapM8279ab = C4569s.m8182b().m8279ab()) == null || mapM8279ab.isEmpty() || (aTAdFilter = mapM8279ab.get(c4672n.m9532aO())) == null) {
            return null;
        }
        int iM14637e = C5201o.m14637e(c4652bx.m9783k());
        String strM14347a = C5178ai.m14347a(c4652bx, (ATBaseAdAdapter) null);
        double dM14603a = C5201o.m14603a(c4652bx);
        if (c4684z != null) {
            dM14603a = c4684z.getSortPrice();
        }
        return aTAdFilter.doFilter(new C4658cc(i, String.valueOf(c4652bx.m9795n()), String.valueOf(iM14637e), dM14603a, strM14347a, c4652bx));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14299a(int i, C5273l c5273l, C4672n c4672n, C4652bx c4652bx) {
        C4611aj c4611ajMo14781a;
        int i2;
        String str;
        String str2;
        String desc;
        C4667i c4667iM13882c;
        Boolean boolM7882b;
        int i3;
        C4672n c4672nM10210ag = c4672n.m10210ag();
        String strM9532aO = c4672n.m9532aO();
        C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
        C4644bp.a aVarM7311a = C4439a.m7307a(C4569s.m8182b().m8317g()).m7311a(strM9532aO, c4652bx.m9576G(), c5273l.m15668ao());
        int i4 = aVarM7311a != null ? aVarM7311a.f12862e : 0;
        int i5 = aVarM7311a != null ? aVarM7311a.f12861d : 0;
        Context contextM8317g = C4569s.m8182b().m8317g();
        Pair<Integer, List<String>> pairM8233K = C4569s.m8182b().m8233K();
        if (pairM8233K != null && ((Integer) pairM8233K.first).intValue() == 1) {
            List list = (List) pairM8233K.second;
            if (list != null && !list.isEmpty()) {
                if (list.contains(String.valueOf(c4652bx.m9795n()))) {
                    c4652bx.m9777i("Filter ad source loading for specified channel id on risky devices.");
                    C5170aa.m14276a(strM9532aO, c4672n, "Filter ad source loading for specified channel id on risky devices.", c4652bx, i4, i5, list);
                    C5160f.m14078a(c4672nM10210ag, 28, ErrorCode.getErrorCode(ErrorCode.adSourceLoadRiskError, "", "Filter ad source loading for specified channel id on risky devices."));
                    return true;
                }
            } else {
                c4652bx.m9777i("Filter ad source loading across all channels on risky devices.");
                C5170aa.m14275a(strM9532aO, c4672n, "Filter ad source loading across all channels on risky devices.", c4652bx, i4, i5);
                C5160f.m14078a(c4672nM10210ag, 27, ErrorCode.getErrorCode(ErrorCode.adSourceLoadRiskError, "", "Filter ad source loading across all channels on risky devices."));
                return true;
            }
        }
        AdError adErrorM14293a = m14293a(1, c4672nM10210ag, c4652bx, (C4684z) null);
        int i6 = 9;
        if (adErrorM14293a != null) {
            String code = adErrorM14293a.getCode();
            code.hashCode();
            switch (code) {
                case "2032":
                    i6 = 29;
                    break;
                case "2033":
                    i6 = 30;
                    break;
                case "2034":
                    i6 = 31;
                    break;
            }
            c4652bx.m9777i(adErrorM14293a.getPlatformMSG());
            c4672nM10210ag.m10313o(c4652bx.m9707bF());
            c4672nM10210ag.m10133D(c4652bx.m9708bG());
            C5170aa.m14275a(strM9532aO, c4672n, adErrorM14293a.getPlatformMSG(), c4652bx, i4, i5);
            C5160f.m14078a(c4672nM10210ag, i6, adErrorM14293a);
            return true;
        }
        List<String> listM8234L = C4569s.m8182b().m8234L();
        C4569s.m8182b();
        if (C4569s.m8167a(listM8234L, String.valueOf(c4652bx.m9795n()))) {
            c4652bx.m9777i("Forbid network by developer");
            C5170aa.m14276a(strM9532aO, c4672n, "Forbid network by developer", c4652bx, i4, i5, listM8234L);
            C5160f.m14078a(c4672nM10210ag, 14, ErrorCode.getErrorCode(ErrorCode.forbidNetworkByDeveloper, "", "Forbid network by developer"));
            return true;
        }
        if (C5178ai.m14351b(c4652bx) && C4529i.m7874a(contextM8317g).m7881a(c4652bx.m9576G())) {
            c4652bx.m9777i("Adx bid Pacing");
            C5170aa.m14275a(strM9532aO, c4672n, "Adx bid Pacing", c4652bx, i4, i5);
            C5160f.m14078a(c4672nM10210ag, 12, ErrorCode.getErrorCode(ErrorCode.inAdxBidInterval, "", "Adx bid Pacing"));
            return true;
        }
        int iM7310a = C4439a.m7307a(contextM8317g).m7310a(strM9532aO, c4652bx, c5273l.m15668ao());
        if (iM7310a != -1) {
            c4652bx.m9784k(-5);
            c4652bx.m9777i("Out of Cap");
            C5170aa.m14275a(strM9532aO, c4672n, "Out of Cap", c4652bx, i4, i5);
            switch (iM7310a) {
                case 8:
                    i3 = 19;
                    break;
                case 9:
                    i3 = 20;
                    break;
                case 10:
                    i3 = 21;
                    break;
                case 11:
                    i3 = 22;
                    break;
                default:
                    i3 = 2;
                    break;
            }
            C5160f.m14078a(c4672nM10210ag, i3, ErrorCode.getErrorCode(ErrorCode.outOfCapError, "", "Out of Cap"));
            return true;
        }
        C4442d.m7370a();
        int iM7368a = C4442d.m7368a(strM9532aO, c4652bx);
        if (iM7368a != -1) {
            c4652bx.m9784k(-6);
            c4652bx.m9777i("Out of Pacing");
            C5170aa.m14275a(strM9532aO, c4672n, "Out of Pacing", c4652bx, i4, i5);
            C5160f.m14078a(c4672nM10210ag, iM7368a != 12 ? iM7368a != 13 ? 3 : 24 : 23, ErrorCode.getErrorCode(ErrorCode.inPacingError, "", "Out of Pacing"));
            return true;
        }
        if (C4543c.m8013a().m8020a(c4652bx)) {
            c4652bx.m9784k(-6);
            c4652bx.m9777i("Request fail in pacing");
            C5170aa.m14275a(strM9532aO, c4672n, "Request fail in pacing", c4652bx, i4, i5);
            C5160f.m14078a(c4672nM10210ag, 4, ErrorCode.getErrorCode(ErrorCode.inRequestFailPacing, "", "Request fail in pacing"));
            return true;
        }
        List<String> listM8328m = C4569s.m8182b().m8328m(strM9532aO);
        if (listM8328m != null && listM8328m.contains(c4652bx.m9576G())) {
            c4652bx.m9784k(-8);
            c4652bx.m9777i("Request fail in filter list");
            C5170aa.m14276a(strM9532aO, c4672n, "Request fail in filter list", c4652bx, i4, i5, listM8328m);
            C5160f.m14078a(c4672nM10210ag, 5, ErrorCode.getErrorCode(ErrorCode.filterSourceError, "", "Request fail in filter list"));
            return true;
        }
        List<String> listM8331n = C4569s.m8182b().m8331n(strM9532aO);
        if (listM8331n != null && listM8331n.contains(String.valueOf(c4652bx.m9795n()))) {
            c4652bx.m9784k(-8);
            c4652bx.m9777i("Filter by network firm id.");
            C5170aa.m14276a(strM9532aO, c4672n, "Filter by network firm id.", c4652bx, i4, i5, listM8331n);
            C5160f.m14078a(c4672nM10210ag, 9, ErrorCode.getErrorCode(ErrorCode.networkFirmIdFilterSourceError, "", "Filter by network firm id."));
            return true;
        }
        if (c4652bx.m9827w()) {
            if (C5178ai.m14351b(c4652bx) && (boolM7882b = C4529i.m7874a(contextM8317g).m7882b(c4652bx.m9576G())) != null) {
                if (boolM7882b.booleanValue()) {
                    c4652bx.m9777i("Adx bid fail in pacing");
                    C5170aa.m14275a(strM9532aO, c4672n, "Bid fail in pacing", c4652bx, i4, i5);
                    C5160f.m14078a(c4672nM10210ag, 13, ErrorCode.getErrorCode(ErrorCode.inAdxBidFailedInterval, "", "Adx Bid fail in pacing"));
                    return true;
                }
            } else if (C4543c.m8013a().m8022b(c4652bx)) {
                c4652bx.m9784k(-7);
                c4652bx.m9777i("Bid fail in pacing");
                C5170aa.m14275a(strM9532aO, c4672n, "Bid fail in pacing", c4652bx, i4, i5);
                C5160f.m14078a(c4672nM10210ag, 4, ErrorCode.getErrorCode(ErrorCode.inRequestFailPacing, "", "Bid fail in pacing"));
                return true;
            }
            if (c4652bx.m9679aj() != 1 && c4652bx.m9830y() == 2 && (c4667iM13882c = C5125t.m13864a().m13882c(strM9532aO)) != null && c4667iM13882c.m10036a(c4652bx)) {
                c4652bx.m9784k(-7);
                c4652bx.m9777i("Can't Load On Showing");
                C5170aa.m14275a(strM9532aO, c4672n, "Can't Load On Showing", c4652bx, i4, i5);
                C5160f.m14078a(c4672n, 7, ErrorCode.getErrorCode(ErrorCode.loadInShowingFilter, "", "Can't Load On Showing"));
                return true;
            }
        }
        if (C4543c.m8013a().m8019a(i, c5273l, c4652bx)) {
            c4652bx.m9784k(-8);
            c4652bx.m9777i("Error Code Request fail in pacing");
            C5170aa.m14275a(strM9532aO, c4672n, "Error Code Request fail in pacing", c4652bx, i4, i5);
            C5160f.m14078a(c4672nM10210ag, 10, ErrorCode.getErrorCode(ErrorCode.inNetworkErrorCodeRequestFailPacing, "", "Error Code Request fail in pacing"));
            return true;
        }
        if (i != 0 && c4652bx.m9652aR() == 1) {
            c4652bx.m9777i("System splash not allow preload");
            C5170aa.m14275a(strM9532aO, c4672n, "System splash not allow preload", c4652bx, i4, i5);
            C5160f.m14078a(c4672nM10210ag, 11, ErrorCode.getErrorCode(ErrorCode.filterByRefreshSystemSplash, ErrorCode.filterByRefreshSystemSplash, "System splash not allow preload"));
            return true;
        }
        int iM7366a = C4441c.m7356a().m7366a(contextM8317g, c4652bx, strM9532aO, c5273l.m15668ao());
        if (iM7366a != -1) {
            c4652bx.m9777i("The adSource load too many times within the specified time period.");
            C5170aa.m14275a(strM9532aO, c4672n, "The adSource load too many times within the specified time period.", c4652bx, i4, i5);
            C5160f.m14078a(c4672nM10210ag, iM7366a, ErrorCode.getErrorCode(ErrorCode.adSourceLoadCappingError, "", "The adSource load too many times within the specified time period."));
            return true;
        }
        C4441c.m7356a();
        C4669k c4669kM7357a = C4441c.m7357a(contextM8317g, c4652bx);
        if (c4669kM7357a != null) {
            AdError adErrorM10044b = c4669kM7357a.m10044b();
            if (adErrorM10044b == null) {
                desc = "";
            } else {
                desc = adErrorM10044b.getDesc();
            }
            c4652bx.m9777i(desc);
            C5170aa.m14275a(strM9532aO, c4672n, desc, c4652bx, i4, i5);
            C5160f.m14078a(c4672nM10210ag, c4669kM7357a.m10043a(), adErrorM10044b);
            return true;
        }
        InterfaceC5223c interfaceC5223c = (InterfaceC5223c) C5219d.m14794a(strM9532aO, InterfaceC5223c.class);
        if (interfaceC5223c == null || (c4611ajMo14781a = interfaceC5223c.mo14781a(c4652bx)) == null) {
            return false;
        }
        if (c4611ajMo14781a.m8993d() != C5215a.a.f17883b) {
            i2 = 17;
            str = ErrorCode.filterByMatchNetworkErrorCode;
            str2 = "AD platform's error code strategy limit2";
        } else {
            i2 = 16;
            str = ErrorCode.filterByMNErrorCodeReqLimit;
            str2 = "AD platform's error code strategy limit1";
        }
        int i7 = i2;
        String str3 = str;
        String str4 = str2;
        c4652bx.m9777i(str4);
        C5170aa.m14275a(strM9532aO, c4672n, str4, c4652bx, i4, i5);
        C5160f.m14078a(c4672nM10210ag, i7, ErrorCode.getErrorCode(str3, str3, str4));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14301a(String str, C4652bx c4652bx) {
        C4655c c4655cM10037a;
        if (C5178ai.m14351b(c4652bx)) {
            C4605ad c4605adM7762a = C4517f.m7755a().m7762a(str, c4652bx);
            if (c4605adM7762a != null && !c4605adM7762a.m8858a() && c4605adM7762a.m8877r()) {
                return false;
            }
            C4653by c4653byM7792a = C4520a.m7776a().m7792a(str, c4652bx);
            if (c4653byM7792a != null && (c4655cM10037a = c4653byM7792a.m9836a((C4605ad) null).m10037a()) != null && c4655cM10037a.m9859e() != null && c4655cM10037a.m9859e().getUnitGroupInfo() != null && TextUtils.equals(c4655cM10037a.m9859e().getUnitGroupInfo().m9576G(), c4652bx.m9576G()) && c4655cM10037a.m9859e().getUnitGroupInfo().m9738bz()) {
                return false;
            }
            Boolean boolM7877a = C4529i.m7874a(C4569s.m8182b().m8317g()).m7877a(c4652bx);
            if (boolM7877a != null) {
                return boolM7877a.booleanValue();
            }
        }
        return c4652bx.m9832z() == 2;
    }
}
