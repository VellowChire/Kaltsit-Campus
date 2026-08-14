package com.byazt.p479kg;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p303cj.C7367g;
import com.byazt.p303cj.C7381y;
import com.byazt.p536na.C9080dt;
import com.byazt.p600qa.C9547a;
import com.byazt.p600qa.C9549fo;
import com.byazt.p659sp.C9973mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p742wi.C10449dt;
import com.byazt.p742wi.C10452i;
import com.byazt.p825zv.C11213vf;
import com.byazt.p825zv.Collector;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 562, 16})
public final class C8607vf {

    /* JADX INFO: renamed from: a */
    public static boolean f38159a = true;

    /* JADX INFO: renamed from: dt */
    public static InterfaceC8602a f38160dt = null;

    /* JADX INFO: renamed from: i */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C7381y f38161i = null;

    /* JADX INFO: renamed from: mj */
    public static boolean f38162mj = false;

    /* JADX INFO: renamed from: t */
    public static ConcurrentHashMap<String, String> f38163t = new ConcurrentHashMap<>(4);

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static C7367g f38164vf = null;

    /* JADX INFO: renamed from: w */
    public static boolean f38165w = true;

    /* JADX INFO: renamed from: y */
    public static volatile InterfaceC8603dt f38166y;

    /* JADX INFO: renamed from: y */
    public static boolean m39853y() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39844vf(@NonNull Context context, @NonNull C8609y c8609y) {
        if (f38161i != null) {
            C9549fo.m45783a(new RuntimeException("Init Twice!"));
            return;
        }
        if (c8609y.m39877n() == null) {
            C9549fo.m45783a(new RuntimeException("need to involve setSensitiveInfoProvider!"));
            return;
        }
        Application application = (Application) context.getApplicationContext();
        C9080dt c9080dtM42570i = C9080dt.m42570i();
        C7381y c7381y = new C7381y(application, c8609y);
        f38161i = c7381y;
        C7367g c7367g = new C7367g(application, c7381y);
        c9080dtM42570i.m42585vf(application, c7381y, c7367g, new C11213vf(c8609y.m39866g()));
        f38164vf = c7367g;
        if (f38161i.m31081cz()) {
            application.registerReceiver(new Collector(), new IntentFilter());
        }
        C9549fo.m45784dt("Inited", null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39851vf(boolean z) {
        f38159a = z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39843vf() {
        C7367g c7367g;
        if (!f38159a || (c7367g = f38164vf) == null) {
            return;
        }
        c7367g.m31054dt();
    }

    /* JADX INFO: renamed from: a */
    public static void m39830a() {
        C9080dt.m42572vf();
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC8603dt m39841t() {
        return f38166y;
    }

    /* JADX INFO: renamed from: dt */
    public static InterfaceC8602a m39832dt() {
        return f38160dt;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39850vf(HashMap<String, Object> map) {
        C7367g c7367g = f38164vf;
        if (c7367g != null) {
            c7367g.m31065vf(map);
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m39836i() {
        C7367g c7367g = f38164vf;
        if (c7367g != null) {
            return c7367g.m31057h();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: w */
    public static JSONObject m39852w() {
        if (f38161i != null) {
            return f38161i.m31079c();
        }
        return null;
    }

    /* JADX INFO: renamed from: mj */
    public static String m39840mj() {
        C7367g c7367g = f38164vf;
        if (c7367g != null) {
            return c7367g.m31069y();
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static <T> T m39842vf(String str, T t) {
        C7367g c7367g = f38164vf;
        if (c7367g != null) {
            return (T) c7367g.m31063vf(str, t);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39848vf(@NonNull String str, @Nullable JSONObject jSONObject) {
        C9080dt.m42573vf(new C10452i(str, false, jSONObject != null ? jSONObject.toString() : null));
    }

    /* JADX INFO: renamed from: vf */
    public static void m39849vf(@NonNull String str, @Nullable JSONObject jSONObject, int i) {
        C9080dt.m42573vf(new C10452i(str, false, jSONObject != null ? jSONObject.toString() : null, i));
    }

    /* JADX INFO: renamed from: vf */
    public static void m39846vf(@NonNull String str, @Nullable Bundle bundle) {
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject2.put(str2, bundle.get(str2));
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        C9549fo.m45783a(th);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        m39848vf(str, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39847vf(@NonNull String str, @Nullable Bundle bundle, int i) {
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject2.put(str2, bundle.get(str2));
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        C9549fo.m45783a(th);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        m39849vf(str, jSONObject, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m39831a(@NonNull String str, @NonNull JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
            C9549fo.m45782a("call onEventData with invalid params, return", null);
            return;
        }
        try {
            C9080dt.m42573vf(new C10449dt(str, jSONObject));
        } catch (Exception e) {
            C9549fo.m45785t("call onEventData get exception: ", e);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m39834g() {
        C7367g c7367g = f38164vf;
        if (c7367g != null) {
            return c7367g.m31061mj();
        }
        return "";
    }

    /* JADX INFO: renamed from: fo */
    public static String m39833fo() {
        C7367g c7367g = f38164vf;
        if (c7367g != null) {
            return c7367g.m31055fo();
        }
        return "";
    }

    /* JADX INFO: renamed from: z */
    public static String m39854z() {
        C7367g c7367g = f38164vf;
        if (c7367g != null) {
            return c7367g.m31070z();
        }
        return "";
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public static InterfaceC8606t m39838l() {
        return C9547a.m45779vf();
    }

    @AnyThread
    /* JADX INFO: renamed from: vf */
    public static void m39845vf(@Nullable InterfaceC8604i interfaceC8604i) {
        C9973mj.m48130vf(interfaceC8604i);
    }

    /* JADX INFO: renamed from: ju */
    public static C8609y m39837ju() {
        if (f38161i != null) {
            return f38161i.m31101oi();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static void m39835h() {
        C9080dt.m42570i().m42581g();
    }

    /* JADX INFO: renamed from: lg */
    public static void m39839lg() {
        C9080dt.m42570i().m42580fo();
    }
}
