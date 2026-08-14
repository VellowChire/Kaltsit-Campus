package com.byazt.ski;

import android.text.TextUtils;
import com.byazt.cxp.C7464vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11118f;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import java.io.IOException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ski.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 312, 16})
public class C9945vf implements C11144vf.a {

    /* JADX INFO: renamed from: dt */
    public static final String f44783dt = "com.byazt.ski.vf";

    /* JADX INFO: renamed from: i */
    public static HashMap<String, Long> f44784i;

    /* JADX INFO: renamed from: vf */
    public static volatile C9945vf f44785vf;

    /* JADX INFO: renamed from: w */
    public static final HashSet f44786w;

    /* JADX INFO: renamed from: a */
    public CopyOnWriteArrayList<JSONObject> f44787a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: t */
    public C11144vf f44788t;

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppExit() {
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppForeground() {
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppStart() {
    }

    static {
        String name = C9945vf.class.getName();
        f44784i = new HashMap<>();
        f44786w = new HashSet(Arrays.asList("dalvik.system.VMStack.getThreadStackTrace", "java.lang.Thread.getStackTrace", name));
    }

    /* JADX INFO: renamed from: vf */
    public static C9945vf m48007vf() {
        if (f44785vf == null) {
            synchronized (C9945vf.class) {
                try {
                    if (f44785vf == null) {
                        f44785vf = new C9945vf();
                    }
                } finally {
                }
            }
        }
        return f44785vf;
    }

    private C9945vf() {
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        this.f44788t = c11144vfM44932t;
        if (c11144vfM44932t != null) {
            c11144vfM44932t.m54664t(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48015vf(int i, C7762a c7762a) {
        if (c7762a == null) {
            return;
        }
        m48016vf(i, c7762a.mo28810dt());
    }

    /* JADX INFO: renamed from: vf */
    private boolean m48012vf(Long l) {
        return !m48014vf(new Date(), new Date(l.longValue()));
    }

    /* JADX INFO: renamed from: vf */
    private boolean m48014vf(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m48013vf(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Long l = f44784i.get(str);
            if (l != null && l.longValue() != 0) {
                if (!m48012vf(l)) {
                    return false;
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis > 0) {
                    f44784i.put(str, Long.valueOf(jCurrentTimeMillis));
                }
            }
            return true;
        } catch (Throwable th) {
            C8826qa.m41126t("callstack error:" + th.getMessage());
            return true;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48016vf(final int i, final String str) {
        if (C9944a.m48003vf() && m48013vf(str)) {
            final StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            C10182i.m49728vf(new AbstractRunnableC10183mj("callChainStatistic") { // from class: com.byazt.ski.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    C9945vf.this.f44787a.add(C9945vf.this.m48010vf(i, str, stackTrace));
                    if (C9945vf.this.f44787a.size() < 3) {
                        return;
                    }
                    try {
                        C9945vf.this.m48005a();
                    } catch (OutOfMemoryError e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48005a() {
        CopyOnWriteArrayList<JSONObject> copyOnWriteArrayList = this.f44787a;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<JSONObject> it = this.f44787a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stats_list", jSONArray);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        this.f44787a.clear();
        String strM54516l = C11136po.m54516l("/api/ad/union/sdk/callstack/batch/");
        C11118f c11118f = new C11118f(C9530i.m45672vf().m45673a().m53998w());
        c11118f.m50510vf(strM54516l);
        c11118f.m54338t(jSONObject, "callstack");
        c11118f.m50520vf(new AbstractC10149vf() { // from class: com.byazt.ski.vf.2
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (c11065a != null) {
                    C8826qa.m41138vf("CallChainStatistic", Boolean.valueOf(c11065a.m53977g()), c11065a.m53978i());
                } else {
                    C8826qa.m41136vf("CallChainStatistic", "NetResponse is null");
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                C8826qa.m41136vf("CallChainStatistic", iOException.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public JSONObject m48010vf(int i, String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rit", str);
            jSONObject.put("appid", C9420y.m44864qa().m44925ot());
            jSONObject.put("app_version", C11136po.m54494fo());
            jSONObject.put("ad_sdk_version", C9414td.f41932i);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            jSONObject.put("adtype", i);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("callstack", m48009vf(obj));
            jSONObject.put("type", "callstack");
            jSONObject.put("device_info", C7464vf.m31829vf(C9390c.getContext(), i));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private JSONArray m48009vf(Object obj) {
        JSONArray jSONArray = new JSONArray();
        if (obj == null) {
            return jSONArray;
        }
        for (StackTraceElement stackTraceElement : (StackTraceElement[]) obj) {
            if (stackTraceElement != null) {
                if (!f44786w.contains(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName())) {
                    String className = stackTraceElement.getClassName();
                    if (className != null && className.startsWith("android.app")) {
                        break;
                    }
                    jSONArray.put(stackTraceElement.toString());
                } else {
                    continue;
                }
            }
        }
        return jSONArray;
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppBackground() {
        if (C9420y.m44864qa().m44899gn()) {
            return;
        }
        m48005a();
    }
}
