package com.byazt.p750wq;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p399gv.C8069ju;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p622rc.C9716vf;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p783ya.C10875vf;
import com.byazt.p794yq.C10944h;
import com.byazt.vog.C10350t;
import com.byazt.wbk.C10407i;
import com.byazt.wbk.InterfaceC10408t;
import com.byazt.wbk.InterfaceC10409vf;
import com.taobao.android.dinamicx.DXError;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wq.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 989, 73})
public class C10501i {
    /* JADX INFO: renamed from: vf */
    public static Object m51417vf(String str, String str2) {
        Map<String, Map<String, Object>> adnStatusMap;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InterfaceC10409vf interfaceC10409vf = (InterfaceC10409vf) C9619dt.getService("adapter_dex");
            if (interfaceC10409vf != null && (adnStatusMap = interfaceC10409vf.getAdnStatusMap()) != null && adnStatusMap.get(str) != null) {
                return adnStatusMap.get(str).get(str2);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51423vf(Map<String, Object> map) {
        InterfaceC10409vf interfaceC10409vf;
        Set<String> adnKeySet;
        if (map == null || (adnKeySet = (interfaceC10409vf = (InterfaceC10409vf) C9619dt.getService("adapter_dex")).getAdnKeySet()) == null) {
            return;
        }
        Iterator<String> it = adnKeySet.iterator();
        while (it.hasNext()) {
            InterfaceC10408t dexPluginStrategy = interfaceC10409vf.getDexPluginStrategy(it.next());
            if (dexPluginStrategy != null && !TextUtils.isEmpty(dexPluginStrategy.getUnSupportVersion())) {
                map.put("unsupported_" + dexPluginStrategy.getAdnName() + "_version", dexPluginStrategy.getUnSupportVersion());
                dexPluginStrategy.saveUnSupportVersion(null);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m51424vf(String str) {
        return (str == null || m51425w(str) == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static Function<SparseArray<Object>, Object> m51411a(String str) {
        Function<SparseArray<Object>, Object> functionM51425w = m51425w(str);
        if (functionM51425w == null) {
            return null;
        }
        try {
            return (Function) functionM51425w.apply(C9289dt.m43885vf().m43888vf(10000).m43890vf(Function.class).m43887a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Function<SparseArray<Object>, Object> m51418vf(String str, int i) {
        Function<SparseArray<Object>, Object> functionM51425w = m51425w(str);
        if (functionM51425w == null) {
            return null;
        }
        try {
            return (Function) functionM51425w.apply(C9289dt.m43885vf().m43888vf(i).m43890vf(Function.class).m43887a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    private static Function<SparseArray<Object>, Object> m51425w(String str) {
        InterfaceC10408t dexPluginStrategy = ((InterfaceC10409vf) C9619dt.getService("adapter_dex")).getDexPluginStrategy(str);
        if (dexPluginStrategy != null && C10407i.m50868vf(str)) {
            return dexPluginStrategy.getManager();
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static Function<SparseArray<Object>, Object> m51415t(String str) {
        InterfaceC10408t dexPluginStrategy = ((InterfaceC10409vf) C9619dt.getService("adapter_dex")).getDexPluginStrategy(str);
        if (dexPluginStrategy != null) {
            return dexPluginStrategy.getInitBridge();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static Function<SparseArray<Object>, Object> m51419vf(String str, int i, int i2) {
        try {
            switch (i) {
                case 1:
                    return m51418vf(str, 20001);
                case 2:
                    return m51418vf(str, 20004);
                case 3:
                    return m51418vf(str, DXError.DXERROR_ROUTER_FETCH_TEMPLATE_EXCEPTION);
                case 4:
                case 6:
                default:
                    return null;
                case 5:
                    if (i2 == 4) {
                        return m51418vf(str, DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION);
                    }
                    if (i2 == 3) {
                        return m51418vf(str, 20001);
                    }
                    if (i2 == 5) {
                        return m51418vf(str, 20002);
                    }
                    return m51418vf(str, DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION);
                case 7:
                    return m51418vf(str, DXError.DXERROR_ROUTER_RENDER_VIEW_EXCEPTION);
                case 8:
                    return m51418vf(str, 20003);
                case 9:
                    return m51418vf(str, 20002);
                case 10:
                    if (i2 == 1) {
                        return m51418vf(str, 20004);
                    }
                    if (i2 == 2) {
                        return m51418vf(str, 20003);
                    }
                    return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51420vf() {
        if (C9420y.m44864qa().m44930s() && C10407i.m50861i() == 1) {
            ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(new Runnable() { // from class: com.byazt.wq.i.1
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC10409vf interfaceC10409vf;
                    String strM46781vf;
                    InterfaceC10408t dexPluginStrategy;
                    boolean z;
                    try {
                        if (!C10501i.m51416t() || (interfaceC10409vf = (InterfaceC10409vf) C9619dt.getService("adapter_dex")) == null) {
                            return;
                        }
                        Iterator<Map.Entry<String, C9716vf>> it = C10350t.m50560vf().m50568t().entrySet().iterator();
                        while (it.hasNext()) {
                            C9716vf value = it.next().getValue();
                            if (value != null && !value.m46779i() && ((dexPluginStrategy = interfaceC10409vf.getDexPluginStrategy((strM46781vf = value.m46781vf()))) == null || !TextUtils.isEmpty(dexPluginStrategy.getAdnVersion()))) {
                                if (!interfaceC10409vf.getAndUpdateInitStatus(strM46781vf) && C10407i.m50868vf(strM46781vf)) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    C10501i.m51413dt(strM46781vf);
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    if (dexPluginStrategy == null || dexPluginStrategy.getInitBridge() == null) {
                                        z = false;
                                    } else {
                                        C10875vf c10875vf = new C10875vf(value);
                                        c10875vf.f49451t = true;
                                        c10875vf.m53052dt();
                                        z = true;
                                    }
                                    C10944h.m53426vf().m53465vf(0L, jCurrentTimeMillis2, z ? 1 : -1, 2);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51422vf(final Runnable runnable) {
        if (C10407i.m50861i() == 2) {
            C8075y.m36202i(new Runnable() { // from class: com.byazt.wq.i.2
                @Override // java.lang.Runnable
                public void run() {
                    C10501i.m51416t();
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            });
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static boolean m51416t() {
        boolean zM36173w;
        try {
        } catch (Throwable th) {
            th = th;
            zM36173w = false;
        }
        try {
            if (!C10407i.m50858a()) {
                C10407i.m50866vf("dex_status", 3);
                return false;
            }
            if (!C9420y.m44864qa().m44930s()) {
                C10407i.m50866vf("dex_status", 3);
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C8069ju.m36170vf();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (!C8069ju.m36174y("com.byted.mixed")) {
                C10407i.m50866vf("dex_status", 3);
                return false;
            }
            zM36173w = C8069ju.m36173w("com.byted.mixed");
            try {
                C10944h.m53426vf().m53465vf(jCurrentTimeMillis2, System.currentTimeMillis() - jCurrentTimeMillis3, 1, 1);
                return zM36173w;
            } catch (Throwable th2) {
                th = th2;
            }
            C10944h.m53426vf().m53465vf(0L, 0L, -1, 1);
            C8826qa.m41139vf(th);
            C10407i.m50866vf("dex_status", zM36173w ? 2 : 3);
            return false;
        } finally {
            C10407i.m50866vf("dex_status", zM36173w ? 2 : 3);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m51413dt(String str) {
        if (m51414i(str)) {
            m51421vf(((InterfaceC10409vf) C9619dt.getService("adapter_dex")).getDexPluginStrategy(str));
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m51421vf(InterfaceC10408t interfaceC10408t) {
        JSONObject jSONObjectOptJSONObject;
        Class<?> cls;
        try {
            if (C10407i.m50864t() && interfaceC10408t != null && interfaceC10408t.getInitBridge() == null) {
                String adnName = interfaceC10408t.getAdnName();
                if (TextUtils.isEmpty(adnName)) {
                    return;
                }
                String className = interfaceC10408t.getClassName();
                if (TextUtils.isEmpty(className)) {
                    return;
                }
                String adnVersionListKey = interfaceC10408t.getAdnVersionListKey();
                if (TextUtils.isEmpty(adnVersionListKey)) {
                    return;
                }
                String adnVersion = interfaceC10408t.getAdnVersion();
                if (TextUtils.isEmpty(adnVersion)) {
                    C10407i.m50867vf(adnName, "dex_status", 100);
                    return;
                }
                JSONObject jSONObjectM36167mj = C8069ju.m36167mj("com.byted.mixed");
                if (jSONObjectM36167mj != null) {
                    if (jSONObjectM36167mj.has("adn_version") && (jSONObjectOptJSONObject = jSONObjectM36167mj.optJSONObject("adn_version")) != null && jSONObjectOptJSONObject.has(adnVersionListKey)) {
                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray(adnVersionListKey);
                        if (jSONArray.length() > 0) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                if (TextUtils.equals(jSONArray.getString(i), adnVersion)) {
                                    if (jSONObjectM36167mj.has(className)) {
                                        String strOptString = jSONObjectM36167mj.optString(className);
                                        if (TextUtils.isEmpty(strOptString)) {
                                            return;
                                        }
                                        try {
                                            if (C10407i.m50864t()) {
                                                cls = C8069ju.m36165g("com.byted.mixed").loadClass(strOptString);
                                            } else {
                                                cls = Class.forName(strOptString);
                                            }
                                            Object objNewInstance = cls.newInstance();
                                            if (objNewInstance instanceof Function) {
                                                interfaceC10408t.saveManager((Function) objNewInstance);
                                                C10407i.m50867vf(adnName, "dex_status", 500);
                                                return;
                                            }
                                            return;
                                        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                                            C10407i.m50867vf(adnName, "dex_status", 400);
                                            return;
                                        }
                                    }
                                    return;
                                }
                            }
                            C10407i.m50867vf(adnName, "dex_status", 300);
                            interfaceC10408t.saveUnSupportVersion(adnVersion);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C10407i.m50867vf(adnName, "dex_status", 200);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m51414i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }
}
