package com.anythink.core.common.p202v;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5160f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.anythink.core.common.v.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5190d {

    /* JADX INFO: renamed from: a */
    public static final String f17644a = "anythink_imp_check";

    /* JADX INFO: renamed from: b */
    public static int f17645b = 999;

    /* JADX INFO: renamed from: c */
    public static int f17646c = 888;

    /* JADX INFO: renamed from: d */
    public static int f17647d = 5;

    /* JADX INFO: renamed from: e */
    private static volatile C5190d f17648e;

    /* JADX INFO: renamed from: f */
    private final List<Integer> f17649f = Arrays.asList(50, 15, 8, 22, 28, 59, 6, 37, 3);

    /* JADX INFO: renamed from: g */
    private final Map<String, List<Integer>> f17650g = new HashMap();

    /* JADX INFO: renamed from: h */
    private final Map<String, String> f17651h = new HashMap();

    /* JADX INFO: renamed from: i */
    private final Map<String, List<Integer>> f17652i = new HashMap();

    /* JADX INFO: renamed from: j */
    private final Map<String, String> f17653j = new HashMap();

    /* JADX INFO: renamed from: com.anythink.core.common.v.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo14448a();

        /* JADX INFO: renamed from: b */
        void mo14449b();
    }

    /* JADX INFO: renamed from: a */
    public static C5190d m14431a() {
        if (f17648e == null) {
            synchronized (C5190d.class) {
                try {
                    if (f17648e == null) {
                        f17648e = new C5190d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17648e;
    }

    private C5190d() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14443a(ATBaseAdAdapter aTBaseAdAdapter) {
        JSONArray jSONArrayM9733bu;
        String[] strArrM14438b;
        if (aTBaseAdAdapter != null) {
            try {
                C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
                if (unitGroupInfo == null || !this.f17649f.contains(Integer.valueOf(unitGroupInfo.m9795n())) || unitGroupInfo.m9727bo() != 1 || (jSONArrayM9733bu = unitGroupInfo.m9733bu()) == null || jSONArrayM9733bu.length() <= 0 || (strArrM14438b = m14438b()) == null || strArrM14438b.length <= 0) {
                    return true;
                }
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < strArrM14438b.length; i++) {
                    sb.append(strArrM14438b[i]);
                    if (i != strArrM14438b.length - 1) {
                        sb.append("\n");
                    }
                }
                String strSubstring = "";
                String name = aTBaseAdAdapter.getClass().getName();
                int iLastIndexOf = name.lastIndexOf(".");
                if (iLastIndexOf != -1) {
                    strSubstring = name.substring(0, iLastIndexOf);
                }
                boolean zM14436a = m14436a(strArrM14438b, strSubstring, jSONArrayM9733bu);
                C5160f.m14094a(aTBaseAdAdapter.getTrackingInfo(), sb.toString(), zM14436a);
                return zM14436a;
            } catch (Throwable th) {
                C5160f.m14180b("check imp error", th.getMessage() + ", " + C5202p.m14647a(th.getStackTrace()), C4569s.m8182b().m8338r());
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14445b(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            try {
                C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
                if (unitGroupInfo == null || !this.f17649f.contains(Integer.valueOf(unitGroupInfo.m9795n())) || unitGroupInfo.m9727bo() != 1) {
                    return true;
                }
                List<Integer> listM14433a = m14433a(unitGroupInfo, false);
                if (listM14433a.isEmpty()) {
                    return true;
                }
                return m14435a(aTBaseAdAdapter, listM14433a, false);
            } catch (Throwable th) {
                C5160f.m14180b("check imp error", th.getMessage() + ", " + C5202p.m14647a(th.getStackTrace()), C4569s.m8182b().m8338r());
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m14440a(final ATBaseAdAdapter aTBaseAdAdapter, final a aVar) {
        if (aTBaseAdAdapter != null) {
            try {
                C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
                if (unitGroupInfo != null && unitGroupInfo.m9795n() == 50) {
                    if (!unitGroupInfo.m9827w()) {
                        aVar.mo14448a();
                        return;
                    }
                    if (unitGroupInfo.m9727bo() != 1) {
                        aVar.mo14448a();
                        return;
                    }
                    String strM14439e = m14439e(aTBaseAdAdapter);
                    if (!TextUtils.isEmpty(strM14439e)) {
                        if (strM14439e.equals("0")) {
                            aVar.mo14448a();
                            return;
                        }
                        return;
                    } else {
                        C4569s.m8182b();
                        C4569s.m8187b(new Runnable() { // from class: com.anythink.core.common.v.d.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                a aVar2;
                                String strM14439e2 = C5190d.this.m14439e(aTBaseAdAdapter);
                                if (!TextUtils.isEmpty(strM14439e2)) {
                                    if (!strM14439e2.equals("0") || (aVar2 = aVar) == null) {
                                        return;
                                    }
                                    aVar2.mo14448a();
                                    return;
                                }
                                a aVar3 = aVar;
                                if (aVar3 != null) {
                                    aVar3.mo14448a();
                                }
                            }
                        }, C3774b.f5560a);
                        return;
                    }
                }
            } catch (Throwable th) {
                C5160f.m14180b("check checkWinResult error", th.getMessage() + ", " + C5202p.m14647a(th.getStackTrace()), C4569s.m8182b().m8338r());
            }
        }
        aVar.mo14448a();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14446c(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            try {
                C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
                if (unitGroupInfo == null || !this.f17649f.contains(Integer.valueOf(unitGroupInfo.m9795n())) || unitGroupInfo.m9730br() != 1) {
                    return true;
                }
                List<Integer> listM14433a = m14433a(unitGroupInfo, true);
                if (listM14433a.isEmpty()) {
                    return true;
                }
                return m14435a(aTBaseAdAdapter, listM14433a, true);
            } catch (Throwable th) {
                C5160f.m14180b("check reward error", th.getMessage() + ", " + C5202p.m14647a(th.getStackTrace()), C4569s.m8182b().m8338r());
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static String[] m14438b() {
        try {
            Class<?> cls = Class.forName(C5175af.m14327b("mdyd1odqj1Wkuhdg"));
            Object[] objArr = (Object[]) cls.getMethod(C5175af.m14327b("jhwVwdfnWudfh"), new Class[0]).invoke(cls.getMethod(C5175af.m14327b("fxuuhqwWkuhdg"), new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (objArr == null || objArr.length <= 0) {
                return null;
            }
            String[] strArr = new String[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                strArr[i] = objArr[i].toString();
            }
            return strArr;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<Integer> m14433a(C4652bx c4652bx, boolean z) {
        JSONArray jSONArrayM9729bq;
        JSONArray jSONArrayM9728bp;
        ArrayList arrayList = new ArrayList();
        try {
            int i = 0;
            if (c4652bx.m9827w()) {
                if (z) {
                    jSONArrayM9728bp = c4652bx.m9731bs();
                } else {
                    jSONArrayM9728bp = c4652bx.m9728bp();
                }
                if (jSONArrayM9728bp != null && jSONArrayM9728bp.length() > 0) {
                    while (i < jSONArrayM9728bp.length()) {
                        arrayList.add((Integer) jSONArrayM9728bp.get(i));
                        i++;
                    }
                }
            } else {
                if (z) {
                    jSONArrayM9729bq = c4652bx.m9732bt();
                } else {
                    jSONArrayM9729bq = c4652bx.m9729bq();
                }
                if (jSONArrayM9729bq != null && jSONArrayM9729bq.length() > 0) {
                    while (i < jSONArrayM9729bq.length()) {
                        arrayList.add((Integer) jSONArrayM9729bq.get(i));
                        i++;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14444a(C4672n c4672n, C4652bx c4652bx) {
        if (c4672n == null) {
            return true;
        }
        try {
            String strM10150M = c4672n.m10150M();
            String strM14437b = m14437b(c4672n, c4652bx);
            String strM9534aQ = c4672n.m9534aQ();
            if (TextUtils.isEmpty(strM9534aQ) || (!strM9534aQ.equals("0") && !strM9534aQ.equals("2"))) {
                if (TextUtils.isEmpty(strM14437b) || TextUtils.isEmpty(strM10150M)) {
                    return true;
                }
                String str = strM10150M + "_" + strM14437b;
                List<Integer> list = this.f17652i.get(str);
                if (this.f17650g.get(str) == null) {
                    return false;
                }
                if (list != null) {
                    return !list.contains(Integer.valueOf(f17645b));
                }
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public String m14439e(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter == null) {
            return "";
        }
        try {
            C4672n trackingInfo = aTBaseAdAdapter.getTrackingInfo();
            C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
            if (trackingInfo == null) {
                return "";
            }
            String strM10150M = trackingInfo.m10150M();
            String strM14437b = m14437b(trackingInfo, unitGroupInfo);
            if (TextUtils.isEmpty(strM14437b) || TextUtils.isEmpty(strM10150M)) {
                return "";
            }
            return this.f17653j.get(strM10150M + "_" + strM14437b);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m14435a(ATBaseAdAdapter aTBaseAdAdapter, List<Integer> list, boolean z) {
        if (aTBaseAdAdapter == null) {
            return true;
        }
        try {
            C4672n trackingInfo = aTBaseAdAdapter.getTrackingInfo();
            C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
            if (trackingInfo == null || list == null) {
                return true;
            }
            String strM10150M = trackingInfo.m10150M();
            String strM14437b = m14437b(trackingInfo, unitGroupInfo);
            if (TextUtils.isEmpty(strM14437b) || TextUtils.isEmpty(strM10150M)) {
                return true;
            }
            String str = strM10150M + "_" + strM14437b;
            List<Integer> list2 = this.f17650g.get(str);
            String str2 = this.f17651h.get(str);
            if (list2 == null || new HashSet(list2).containsAll(list)) {
                return true;
            }
            if (z) {
                C5160f.m14183c(trackingInfo, list2.toString(), str2);
                return false;
            }
            C5160f.m14172b(trackingInfo, list2.toString(), str2);
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14436a(String[] strArr, String str, JSONArray jSONArray) {
        int i;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(str) && jSONArray != null) {
            int i2 = -1;
            for (int i3 = 0; i3 < strArr.length; i3++) {
                String str2 = strArr[i3];
                if (str2 != null && str2.startsWith(str)) {
                    i2 = i3;
                }
            }
            if (i2 != -1 && (i = i2 + 1) < strArr.length) {
                String str3 = strArr[i];
                if (!TextUtils.isEmpty(str3) && jSONArray.length() > 0) {
                    for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                        String str4 = (String) jSONArray.get(i4);
                        if (!TextUtils.isEmpty(str4) && str3.startsWith(str4)) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m14442a(C4672n c4672n, C4652bx c4652bx, int i, String str) {
        if (c4672n != null) {
            try {
                String strM10150M = c4672n.m10150M();
                String strM14437b = m14437b(c4672n, c4652bx);
                if (TextUtils.isEmpty(strM14437b) || TextUtils.isEmpty(strM10150M)) {
                    return;
                }
                String str2 = strM10150M + "_" + strM14437b;
                if (i != f17646c && i != f17645b) {
                    List<Integer> arrayList = this.f17650g.get(str2);
                    if (arrayList != null) {
                        if (!arrayList.contains(Integer.valueOf(i))) {
                            arrayList.add(Integer.valueOf(i));
                        }
                    } else {
                        arrayList = new ArrayList<>();
                        arrayList.add(Integer.valueOf(i));
                        this.f17650g.put(str2, arrayList);
                    }
                    if (i == f17647d && !TextUtils.isEmpty(str)) {
                        this.f17651h.put(str2, str);
                    }
                    c4672n.m10192a(arrayList);
                    return;
                }
                try {
                    List<Integer> list = this.f17652i.get(str2);
                    if (list != null) {
                        if (!list.contains(Integer.valueOf(i))) {
                            list.add(Integer.valueOf(i));
                        }
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(i));
                        this.f17652i.put(str2, arrayList2);
                    }
                    if (i != f17646c || TextUtils.isEmpty(str)) {
                        return;
                    }
                    this.f17653j.put(str2, str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14441a(C4672n c4672n, C4652bx c4652bx, int i) {
        try {
            m14442a(c4672n, c4652bx, i, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14434a(int i, String str, String str2) {
        try {
            List<Integer> list = this.f17652i.get(str);
            if (list != null) {
                if (!list.contains(Integer.valueOf(i))) {
                    list.add(Integer.valueOf(i));
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(i));
                this.f17652i.put(str, arrayList);
            }
            if (i != f17646c || TextUtils.isEmpty(str2)) {
                return;
            }
            this.f17653j.put(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m14447d(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            try {
                C4672n trackingInfo = aTBaseAdAdapter.getTrackingInfo();
                if (trackingInfo != null) {
                    String strM10150M = trackingInfo.m10150M();
                    String strM14437b = m14437b(trackingInfo, aTBaseAdAdapter.getUnitGroupInfo());
                    if (TextUtils.isEmpty(strM14437b) || TextUtils.isEmpty(strM10150M)) {
                        return;
                    }
                    String str = strM10150M + "_" + strM14437b;
                    if (this.f17650g.containsKey(str)) {
                        this.f17650g.remove(str);
                    }
                    if (this.f17651h.containsKey(str)) {
                        this.f17651h.remove(str);
                    }
                    if (this.f17652i.containsKey(str)) {
                        this.f17652i.remove(str);
                    }
                    if (this.f17653j.containsKey(str)) {
                        this.f17653j.remove(str);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m14437b(C4672n c4672n, C4652bx c4652bx) {
        C4605ad c4605adM9612Y;
        String strM9533aP = c4672n.m9533aP();
        return (c4652bx == null || !c4652bx.m9827w() || (c4605adM9612Y = c4652bx.m9612Y()) == null || TextUtils.isEmpty(c4605adM9612Y.getOriginRequestId())) ? strM9533aP : c4605adM9612Y.getOriginRequestId();
    }
}
