package com.byazt.p794yq;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p254ad.C6963vf;
import com.byazt.p353ep.C7669a;
import com.byazt.p376ft.C7880vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8573vf;
import com.byazt.p481ki.InterfaceC8624t;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p508lr.C8851t;
import com.byazt.p530mv.C8998vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p589pn.C9501vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p616qu.C9669vf;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.tpk.InterfaceC10146vf;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.yq.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, 63})
public class C10940a {

    /* JADX INFO: renamed from: mj */
    public static final Set<String> f49816mj;

    /* JADX INFO: renamed from: y */
    public static List<C9669vf> f49820y;

    /* JADX INFO: renamed from: vf */
    public static final String f49818vf = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: a */
    public static AtomicInteger f49813a = new AtomicInteger(0);

    /* JADX INFO: renamed from: i */
    public static String f49815i = "_create";

    /* JADX INFO: renamed from: t */
    public static final AtomicBoolean f49817t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public static final AtomicBoolean f49814dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w */
    public static final AtomicBoolean f49819w = new AtomicBoolean(false);

    static {
        HashSet hashSet = new HashSet();
        f49816mj = hashSet;
        hashSet.add("click_start");
        hashSet.add("download_start");
        hashSet.add("download_finish");
        hashSet.add("install_finish");
        hashSet.add("click");
        hashSet.add("show");
        f49820y = new CopyOnWriteArrayList();
    }

    /* JADX INFO: renamed from: vf */
    public static void m53412vf(Context context, boolean z) {
        if (f49817t.compareAndSet(false, true)) {
            m53407a(context, z);
            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.yq.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C8998vf.m42106t(Common.csjStr);
                    C10940a.f49814dt.set(true);
                }
            }, C9420y.m44864qa().m44961w() ? 20000L : 30000L);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m53407a(Context context, boolean z) {
        if (context == null) {
            return;
        }
        int iM52223b = C9390c.m44357a().m52223b();
        if (iM52223b <= 0 || iM52223b == Integer.MAX_VALUE) {
            iM52223b = 100;
        }
        int iM52257f = C9390c.m44357a().m52257f();
        if (iM52257f > iM52223b) {
            iM52257f = 5;
            iM52223b = 10;
        }
        C8998vf.m42107vf(new C7880vf.vf().m34827t(C9501vf.m45436vf(iM52257f, iM52223b)).m34833vf(C9501vf.m45436vf(1, iM52223b)).m34825a(C9501vf.m45436vf(1, iM52223b)).m34826a(z).m34834vf(Common.csjStr).m34828vf(C9390c.m44357a().m52323m()).m34829vf(context).m34830vf(new C10943g()).m34831vf(C10952y.f50045vf).m34835vf(C9390c.m44357a().m52339oi()).m34824a(C10096vf.m49112i()).m34836vf());
    }

    /* JADX INFO: renamed from: vf */
    public static void m53411vf() {
        C8998vf.m42115vf(false, Common.csjStr);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53415vf(C9669vf c9669vf, String str, int i) {
        if (C9390c.m44357a().m52308jw()) {
            return;
        }
        if (C8998vf.m42116vf(Common.csjStr)) {
            f49820y.add(c9669vf);
            C8851t.reportEvent(c9669vf);
            m53412vf(C9390c.getContext(), C7669a.m33293vf());
        } else {
            m53413vf(c9669vf);
            C8851t.reportEvent(c9669vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m53413vf(InterfaceC7873a interfaceC7873a) {
        if (f49819w.compareAndSet(false, true) && !f49820y.isEmpty()) {
            int size = f49820y.size();
            for (int i = 0; i < size; i++) {
                C8998vf.m42109vf(f49820y.get(i), Common.csjStr);
            }
            f49820y.clear();
        }
        C8998vf.m42109vf(interfaceC7873a, Common.csjStr);
    }

    /* JADX INFO: renamed from: a */
    public static void m53406a() {
        C8998vf.m42111vf(C10952y.f50045vf, Common.csjStr);
    }

    /* JADX INFO: renamed from: vf */
    private static void m53417vf(String str, C9669vf c9669vf) {
        if (C9390c.m44357a().m52364r()) {
            try {
                c9669vf.m46215t(C6963vf.m26537a(str));
            } catch (Exception e) {
                C8826qa.m41126t(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53414vf(C8573vf c8573vf, final String str) {
        if (!C9390c.m44357a().m52308jw() || f49816mj.contains(str)) {
            final C9669vf c9669vf = new C9669vf(c8573vf.m39604dt(), c8573vf);
            c9669vf.mo34741a(c8573vf.m39609w() ? (byte) 1 : (byte) 2);
            c9669vf.mo34753vf((byte) 0);
            m53417vf(c8573vf.m39606t(), c9669vf);
            if (C8998vf.m42116vf(Common.csjStr)) {
                f49820y.add(c9669vf);
                C8851t.reportEvent(c9669vf);
                m53412vf(C9390c.getContext(), C7669a.m33293vf());
            } else {
                m53413vf(c9669vf);
                C8851t.reportEvent(c9669vf);
            }
            final InterfaceC8624t interfaceC8624t = (InterfaceC8624t) C9619dt.getService("pitaya");
            if (interfaceC8624t != null) {
                C8075y.m36204vf(new AbstractRunnableC10183mj("csj-pitaya-applog") { // from class: com.byazt.yq.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            interfaceC8624t.onAppLogEvent(str, c9669vf.mo34749mj());
                        } catch (Throwable th) {
                            C8826qa.m41125dt("AdLogSwitchUtils", "pitaya onAppLogEvent error:" + th.getMessage());
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC10146vf m53409t() {
        return C10946ju.f50029vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53418vf(String str, List<String> list, boolean z, Map<String, String> map, JSONObject jSONObject) {
        if (list == null || list.size() == 0) {
            return;
        }
        list.size();
        if (C8998vf.m42116vf(Common.csjStr)) {
            m53412vf(C9390c.getContext(), C7669a.m33293vf());
        }
        C8998vf.m42113vf(Common.csjStr, str, m53410vf(list, ((InterfaceC9824t) C9619dt.getService("embed_applog")).getOAID(false)), z, map, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static List<String> m53410vf(List<String> list, String str) {
        if (list != null && list.size() != 0 && !TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList(list);
            list = new ArrayList<>();
            for (int i = 0; i < arrayList.size(); i++) {
                String strReplace = (String) arrayList.get(i);
                if (!TextUtils.isEmpty(strReplace)) {
                    if (strReplace.contains("{OAID}") || strReplace.contains("__OAID__")) {
                        strReplace = strReplace.replace("{OAID}", str).replace("__OAID__", str);
                    }
                    list.add(strReplace);
                }
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53416vf(String str) {
        if (C8998vf.m42116vf(Common.csjStr)) {
            m53412vf(C9390c.getContext(), C7669a.m33293vf());
        }
        C8998vf.m42112vf(Common.csjStr, str);
    }

    /* JADX INFO: renamed from: dt */
    public static void m53408dt() {
        try {
            C8998vf.m42114vf(Common.csjStr, false);
        } catch (Exception e) {
            C8826qa.m41125dt(f49815i, e.getMessage());
        }
    }
}
