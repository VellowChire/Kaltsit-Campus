package com.kwad.components.core.p975d;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kuaishou.aegon.Aegon;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.C15518q;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.C15122t;
import com.kwad.sdk.crash.C15262b;
import com.kwad.sdk.crash.C15265c;
import com.kwad.sdk.crash.C15266d;
import com.kwad.sdk.crash.InterfaceC15268f;
import com.kwad.sdk.crash.InterfaceC15270h;
import com.kwad.sdk.crash.model.C15286b;
import com.kwad.sdk.crash.model.message.C15288a;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.report.C15309h;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15626n;
import com.kwai.CpuMemoryProfiler;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13589a {

    /* JADX INFO: renamed from: PQ */
    private static boolean f58590PQ;

    /* JADX INFO: renamed from: PR */
    private static boolean f58591PR;

    /* JADX INFO: renamed from: PT */
    private static List<Throwable> f58593PT;

    /* JADX INFO: renamed from: PU */
    private static Map<String, String> f58594PU;
    private static final AtomicBoolean mHasInit = new AtomicBoolean(false);

    /* JADX INFO: renamed from: PS */
    private static final AtomicBoolean f58592PS = new AtomicBoolean(false);

    /* JADX INFO: renamed from: PV */
    private static final List<b> f58595PV = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: PW */
    private static final List<c> f58596PW = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.kwad.components.core.d.a$b */
    public interface b {
        String getKey();

        JSONObject getValue();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.d.a$c */
    public interface c {
        void onCrashOccur(int i, String str);
    }

    public static synchronized void initAsync(Context context) {
        if (context != null) {
            if (!mHasInit.get() && !f58590PQ) {
                f58590PQ = true;
                C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.d.a.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (C14969e.m68213b(C14967c.aNb)) {
                            C14994c.m68247d("KsAdExceptionCollectorHelper", "init");
                            C15262b.m69607a(C13589a.m63075pi());
                            C13589a.mHasInit.set(true);
                            C13589a.m63073pg();
                            C13589a.m63074ph();
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: am */
    public static synchronized void m63067am(Context context) {
        if (context != null) {
            if (!f58592PS.get() && !f58591PR) {
                f58591PR = true;
                C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.d.a.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (C14969e.m68213b(C14967c.aNb)) {
                            C14994c.m68247d("KsAdExceptionCollectorHelper", "init Native");
                            C15262b.m69608b(C13589a.m63075pi());
                            C13589a.f58592PS.set(true);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63063a(b bVar) {
        f58595PV.add(bVar);
    }

    /* JADX INFO: renamed from: a */
    public static void m63064a(c cVar) {
        f58596PW.add(cVar);
    }

    public static void reportSdkCaughtException(Throwable th) {
        C14994c.printStackTrace(th);
        if (!mHasInit.get()) {
            m63068b(th);
        } else if (m63072pf()) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: pf */
    private static boolean m63072pf() {
        return C14969e.m68213b(C14967c.aNc);
    }

    /* JADX INFO: renamed from: j */
    public static void m63070j(String str, String str2) {
        if (!mHasInit.get()) {
            m63071k(str, str2);
        } else {
            C15309h.m69798ak(str, str2);
        }
    }

    /* JADX INFO: renamed from: k */
    private static void m63071k(String str, String str2) {
        if (f58594PU == null) {
            f58594PU = new ConcurrentHashMap();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f58594PU.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    private static void m63068b(Throwable th) {
        if (f58593PT == null) {
            f58593PT = new CopyOnWriteArrayList();
        }
        f58593PT.add(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: pg */
    public static void m63073pg() {
        if (f58593PT == null || !m63072pf()) {
            return;
        }
        Iterator<Throwable> it = f58593PT.iterator();
        while (it.hasNext()) {
            C15262b.m69613u(it.next());
        }
        f58593PT.clear();
        f58593PT = null;
        ServiceProvider.m70654h(new InterfaceC15341a<Throwable>() { // from class: com.kwad.components.core.d.a.3
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(Throwable th) {
                m63084c(th);
            }

            /* JADX INFO: renamed from: c */
            private static void m63084c(Throwable th) {
                C15262b.m69613u(th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ph */
    public static void m63074ph() {
        Map<String, String> map = f58594PU;
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                C15309h.m69798ak(entry.getKey(), entry.getValue());
            }
        }
        f58594PU.clear();
    }

    /* JADX INFO: renamed from: ak */
    private static C15286b m63065ak(String str) {
        if (TextUtils.isEmpty(str)) {
            return new C15286b();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C15286b c15286b = new C15286b();
            c15286b.parseJson(jSONObject);
            return c15286b;
        } catch (Exception e) {
            C14994c.m68257w("KsAdExceptionCollectorHelper", e);
            return new C15286b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* JADX INFO: renamed from: pi */
    public static C15265c m63075pi() {
        String strM68207a = C14969e.m68207a(C14967c.aOA);
        C14994c.m68247d("KsAdExceptionCollectorHelper", "configStr:" + strM68207a);
        C15286b c15286bM63065ak = m63065ak(strM68207a);
        String str = c15286bM63065ak.beI;
        String str2 = c15286bM63065ak.beJ;
        boolean zM69849a = C15325g.m69849a(c15286bM63065ak);
        boolean zM69857b = C15325g.m69857b(c15286bM63065ak);
        final Context context = ServiceProvider.getContext();
        String strM63087an = a.m63087an(context);
        C15265c.a aVarM69677fW = new C15265c.a().m69671cw(context).m69668bW(zM69849a).m69669bX(zM69857b).m69670bY(C15472o.m70427Gs().m70445Fu()).m69678fX(str).m69677fW(str2);
        C15472o.m70427Gs();
        C15265c.a aVarM69685ge = aVarM69677fW.m69685ge(ExceptionMessage.getSdkCrashVersionName(C15472o.getSDKVersion(), 1));
        C15472o.m70427Gs();
        return aVarM69685ge.m69674eV(BuildConfig.VERSION_CODE).m69686gf(ExceptionMessage.getSdkCrashVersionName(C15472o.m70427Gs().getApiVersion(), 1)).m69675eW(C15472o.m70427Gs().getApiVersionCode()).m69676eX(1).m69684gd("com.kwad.sdk").m69687gg(context.getPackageName()).m69688gh(ServiceProvider.getSDKConfig().appId).m69689gi(ServiceProvider.getSDKConfig().appName).m69690gj(C15626n.m71399cZ(context)).m69691gk(c15286bM63065ak.beE).m69692gl(c15286bM63065ak.beF).m69681ga(C15580bf.getDeviceId()).m69682gb(ServiceProvider.getSDKConfig().appId).m69680fZ(c15286bM63065ak.version).m69693gm(c15286bM63065ak.beH).m69694gn(c15286bM63065ak.beG).m69679fY(MUSConfig.ANDROID).m69683gc(strM63087an).m69667a(new InterfaceC15270h() { // from class: com.kwad.components.core.d.a.5
            @Override // com.kwad.sdk.crash.InterfaceC15270h
            /* JADX INFO: renamed from: pr */
            public final C15288a mo63086pr() {
                C15288a c15288a = new C15288a();
                c15288a.m69721gs(C15122t.m68741Nj());
                c15288a.putString("mKsadAppId", ServiceProvider.getSDKConfig().appId);
                c15288a.putString("mKsadAppName", ServiceProvider.getSDKConfig().appName);
                c15288a.putString("mKsadAppPackageName", context.getPackageName());
                c15288a.putString("mKsadAppVersion", C15626n.m71399cZ(context));
                c15288a.putString("mKsadSdkName", "com.kwad.sdk");
                C15472o.m70427Gs();
                c15288a.putString("mKsadSdkVersion", ExceptionMessage.getSdkCrashVersionName(C15472o.getSDKVersion(), 1));
                C15472o.m70427Gs();
                c15288a.putInt("mKsadSdKVersionCode", BuildConfig.VERSION_CODE);
                c15288a.putString("mKsadSdkApiVersion", ExceptionMessage.getSdkCrashVersionName(C15472o.m70427Gs().getApiVersion(), 1));
                c15288a.putInt("mKsadSdKApiVersionCode", C15472o.m70427Gs().getApiVersionCode());
                c15288a.putInt("mKsadSdkType", 1);
                c15288a.putInt("mBuildNumber", 5560136);
                for (b bVar : C13589a.f58595PV) {
                    String key = bVar.getKey();
                    JSONObject value = bVar.getValue();
                    if (key != null && value != null) {
                        c15288a.m69720b(bVar.getKey(), bVar.getValue());
                    }
                }
                return c15288a;
            }
        }).m69666a(new InterfaceC15268f() { // from class: com.kwad.components.core.d.a.4
            @Override // com.kwad.sdk.crash.InterfaceC15268f
            /* JADX INFO: renamed from: a */
            public final void mo63085a(int i, ExceptionMessage exceptionMessage) {
                C15518q.m70607bh(context);
                if (i == 1 || i == 3 || i == 4) {
                    C14994c.m68247d("KsAdExceptionCollectorHelper", "onOccurred crashType=" + i);
                }
                Iterator it = C13589a.f58596PW.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).onCrashOccur(i, exceptionMessage.mCrashDetail);
                }
            }
        }).m69672d(m63076pj()).m69673e(m63077pk()).m69664N(C14969e.m68142Jt()).m69695k(C14969e.m68204a(C14967c.aPJ)).m69665Qc();
    }

    /* JADX INFO: renamed from: pj */
    private static String[] m63076pj() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(m63066al(KsAdSDKImpl.class.getName()));
            arrayList.add(m63066al(DownloadTask.class.getName()));
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        try {
            arrayList.add(m63066al(CpuMemoryProfiler.class.getName()));
            arrayList.add(m63066al(Aegon.class.getName()));
        } catch (Throwable unused) {
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: pk */
    private static String[] m63077pk() {
        String[] strArr = new String[1];
        try {
            String name = C15266d.class.getName();
            strArr[0] = name.substring(0, name.lastIndexOf("."));
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.d.a$a */
    public static class a {
        /* JADX INFO: renamed from: an */
        public static String m63087an(Context context) {
            File file = new File(getDataDir(context), "kwad_ex");
            if (!file.exists()) {
                file.mkdir();
            }
            return file.getAbsolutePath();
        }

        private static File getDataDir(Context context) {
            File externalFilesDir;
            if (Build.VERSION.SDK_INT >= 29 && (externalFilesDir = context.getExternalFilesDir(null)) != null) {
                return new File(externalFilesDir.getAbsolutePath());
            }
            File dataDir = context.getDataDir();
            if (dataDir != null) {
                return dataDir;
            }
            File file = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
            if (file.exists()) {
                return file;
            }
            return new File("/data/data/" + context.getPackageName());
        }
    }

    /* JADX INFO: renamed from: al */
    private static String m63066al(String str) {
        try {
            int iIndexOf = str.indexOf(46, str.indexOf(46) + 1);
            if (iIndexOf > 0) {
                return str.substring(0, iIndexOf);
            }
            return null;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }
}
