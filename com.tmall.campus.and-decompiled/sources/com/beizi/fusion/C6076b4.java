package com.beizi.fusion;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.b4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6076b4 {

    /* JADX INFO: renamed from: D */
    private static C6076b4 f23160D;

    /* JADX INFO: renamed from: E */
    public static String f23161E;

    /* JADX INFO: renamed from: A */
    private List f23162A;

    /* JADX INFO: renamed from: B */
    private String f23163B;

    /* JADX INFO: renamed from: C */
    private boolean f23164C;

    /* JADX INFO: renamed from: c */
    private String f23167c;

    /* JADX INFO: renamed from: d */
    private String f23168d;

    /* JADX INFO: renamed from: e */
    public List f23169e;

    /* JADX INFO: renamed from: p */
    private boolean f23180p;

    /* JADX INFO: renamed from: q */
    private boolean f23181q;

    /* JADX INFO: renamed from: u */
    public Context f23185u;

    /* JADX INFO: renamed from: v */
    private DisplayMetrics f23186v;

    /* JADX INFO: renamed from: a */
    public boolean f23165a = false;

    /* JADX INFO: renamed from: b */
    public String f23166b = null;

    /* JADX INFO: renamed from: f */
    public boolean f23170f = false;

    /* JADX INFO: renamed from: g */
    public String f23171g = "";

    /* JADX INFO: renamed from: h */
    public HashMap f23172h = new HashMap();

    /* JADX INFO: renamed from: i */
    private HashSet f23173i = new HashSet();

    /* JADX INFO: renamed from: j */
    private HashSet f23174j = new HashSet();

    /* JADX INFO: renamed from: k */
    private HashSet f23175k = new HashSet();

    /* JADX INFO: renamed from: l */
    private HashSet f23176l = new HashSet();

    /* JADX INFO: renamed from: m */
    private HashSet f23177m = new HashSet();

    /* JADX INFO: renamed from: n */
    private HashSet f23178n = new HashSet();

    /* JADX INFO: renamed from: o */
    private int f23179o = -1;

    /* JADX INFO: renamed from: r */
    private Handler f23182r = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: s */
    private Handler f23183s = null;

    /* JADX INFO: renamed from: t */
    private HandlerThread f23184t = null;

    /* JADX INFO: renamed from: w */
    private boolean f23187w = false;

    /* JADX INFO: renamed from: x */
    private boolean f23188x = false;

    /* JADX INFO: renamed from: y */
    private int f23189y = 0;

    /* JADX INFO: renamed from: z */
    private List f23190z = new ArrayList();

    /* JADX INFO: renamed from: com.beizi.fusion.b4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.b4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Application.ActivityLifecycleCallbacks {
        public b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Log.e("openDeeplink", "count:" + C6076b4.this.f23189y + ";onActivityDestroyed" + activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            try {
                if (C6076b4.this.f23190z == null || C6076b4.this.f23190z.size() <= 0) {
                    return;
                }
                Iterator it = C6076b4.this.f23190z.iterator();
                while (it.hasNext()) {
                    InterfaceC6380m1 interfaceC6380m1 = (InterfaceC6380m1) it.next();
                    if (interfaceC6380m1 != null) {
                        interfaceC6380m1.mo18989b();
                    }
                    it.remove();
                }
                C6076b4.this.f23190z.clear();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C6076b4.m20073b(C6076b4.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            try {
                C6076b4.m20074c(C6076b4.this);
                if (C6076b4.this.f23189y < 0) {
                    C6076b4.this.f23189y = 0;
                }
                if (C6076b4.this.f23189y != 0 || C6076b4.this.f23190z == null || C6076b4.this.f23190z.size() <= 0) {
                    return;
                }
                Iterator it = C6076b4.this.f23190z.iterator();
                while (it.hasNext()) {
                    InterfaceC6380m1 interfaceC6380m1 = (InterfaceC6380m1) it.next();
                    if (interfaceC6380m1 != null) {
                        interfaceC6380m1.mo18988a();
                    }
                    it.remove();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.b4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6779y4 f23193a;

        public c(C6779y4 c6779y4) {
            this.f23193a = c6779y4;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                if (TextUtils.isEmpty(AbstractC6271i3.m21994b(this.f23193a.toString()))) {
                    return;
                }
                AbstractC6136d8.m20679a(C6076b4.this.f23185u, "blackList", AbstractC6271i3.m21994b(this.f23193a.toString()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m20073b(C6076b4 c6076b4) {
        int i = c6076b4.f23189y;
        c6076b4.f23189y = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m20074c(C6076b4 c6076b4) {
        int i = c6076b4.f23189y;
        c6076b4.f23189y = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: j */
    public static C6076b4 m20076j() {
        C6076b4 c6076b4;
        synchronized (C6076b4.class) {
            try {
                if (f23160D == null) {
                    f23160D = new C6076b4();
                }
                c6076b4 = f23160D;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6076b4;
    }

    /* JADX INFO: renamed from: k */
    private void m20077k() throws Throwable {
        ArrayList arrayListM20071a;
        try {
            Context context = this.f23185u;
            if (context == null) {
                return;
            }
            String strM20678a = AbstractC6136d8.m20678a(context, "blackList");
            if (TextUtils.isEmpty(strM20678a)) {
                return;
            }
            String strM21993a = AbstractC6271i3.m21993a(strM20678a);
            if (TextUtils.isEmpty(strM21993a)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM21993a);
            if (jSONObject.has("list") && (arrayListM20071a = m20071a(jSONObject.optJSONArray("list"))) != null && arrayListM20071a.size() > 0) {
                this.f23162A = arrayListM20071a;
            }
            if (jSONObject.has("version")) {
                String strOptString = jSONObject.optString("version");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                this.f23163B = strOptString;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m20078o() {
        if (Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("OPPO") || str.equalsIgnoreCase("REALME");
    }

    /* JADX INFO: renamed from: e */
    public List m20091e() {
        return this.f23162A;
    }

    /* JADX INFO: renamed from: f */
    public String m20092f() {
        return TextUtils.isEmpty(this.f23163B) ? "0" : this.f23163B;
    }

    /* JADX INFO: renamed from: g */
    public Context m20093g() {
        return this.f23185u;
    }

    /* JADX INFO: renamed from: h */
    public int m20094h() {
        return this.f23179o;
    }

    /* JADX INFO: renamed from: i */
    public List m20095i() {
        return this.f23169e;
    }

    /* JADX INFO: renamed from: l */
    public String m20096l() {
        if (TextUtils.isEmpty(this.f23167c)) {
            return null;
        }
        return this.f23167c;
    }

    /* JADX INFO: renamed from: m */
    public String m20097m() {
        if (TextUtils.isEmpty(this.f23168d)) {
            return null;
        }
        return this.f23168d;
    }

    /* JADX INFO: renamed from: n */
    public void m20098n() {
        try {
            if (!m20078o()) {
                this.f23164C = false;
                return;
            }
            C6118ci c6118ci = new C6118ci();
            boolean zM20455b = c6118ci.m20455b();
            this.f23164C = zM20455b;
            if (zM20455b) {
                c6118ci.m20453a(this.f23185u, false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m20099p() {
        return this.f23164C;
    }

    /* JADX INFO: renamed from: q */
    public boolean m20100q() {
        if (this.f23181q) {
            return this.f23180p;
        }
        this.f23181q = true;
        boolean zM22625d = AbstractC6349kq.m22625d();
        this.f23180p = zM22625d;
        return zM22625d;
    }

    /* JADX INFO: renamed from: r */
    public void m20101r() {
        try {
            ((Application) this.f23185u.getApplicationContext()).registerActivityLifecycleCallbacks(new b());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m20086b(String str) {
        this.f23166b = str;
    }

    /* JADX INFO: renamed from: c */
    public String m20087c() {
        return f23161E;
    }

    /* JADX INFO: renamed from: d */
    public String m20089d() {
        String strM21993a = AbstractC6271i3.m21993a("aHR0cDovL2FwaS5odHAuYWQtc2NvcGUuY29tLmNuOjQ1NjAw");
        return TextUtils.isEmpty(strM21993a) ? "" : this.f23165a ? strM21993a.replace("http:", "https:") : strM21993a;
    }

    /* JADX INFO: renamed from: a */
    public void m20081a(Context context, String str) {
        synchronized (C6076b4.class) {
            try {
                if (context != null) {
                    Log.i("lance", "SDK_VERSION:5.5.0.3");
                    this.f23185u = context.getApplicationContext();
                    try {
                        f23161E = str;
                        C6649v3.m24935b().m24938a();
                        m20101r();
                        m20077k();
                        m20098n();
                    } catch (Throwable unused) {
                    }
                    this.f23186v = context.getResources().getDisplayMetrics();
                    this.f23188x = true;
                    if (Build.VERSION.SDK_INT >= 28) {
                        m20072a();
                    }
                } else {
                    throw new IllegalArgumentException("Context cannot be null.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m20085b() {
        if (TextUtils.isEmpty(this.f23166b)) {
            return m20089d() + "/mb/sdk0/json";
        }
        return this.f23166b;
    }

    /* JADX INFO: renamed from: c */
    public void m20088c(String str) {
        this.f23167c = str;
    }

    /* JADX INFO: renamed from: d */
    public void m20090d(String str) {
        this.f23168d = str;
    }

    /* JADX INFO: renamed from: a */
    private void m20072a() {
        try {
            Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
            declaredField.setAccessible(true);
            declaredField.setBoolean(objInvoke, true);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20082a(InterfaceC6380m1 interfaceC6380m1) {
        this.f23190z.add(interfaceC6380m1);
    }

    /* JADX INFO: renamed from: a */
    public void m20084a(List list) {
        this.f23169e = list;
    }

    /* JADX INFO: renamed from: a */
    public String m20079a(String str) {
        C6748x1 c6748x1 = new C6748x1();
        c6748x1.m25621d(str);
        c6748x1.m25619c(AbstractC6586so.m24525a());
        c6748x1.m25613a(false);
        c6748x1.m25610a(2);
        return new C6793yi().m26170b(c6748x1);
    }

    /* JADX INFO: renamed from: a */
    public void m20080a(Context context) {
        this.f23185u = context;
    }

    /* JADX INFO: renamed from: a */
    public void m20083a(C6779y4 c6779y4) {
        if (c6779y4 == null) {
            return;
        }
        try {
            String strM26111b = c6779y4.m26111b();
            if (TextUtils.isEmpty(strM26111b) || strM26111b.equals(this.f23163B)) {
                return;
            }
            this.f23162A = c6779y4.m26108a();
            this.f23163B = strM26111b;
            C6750x3.m25674c().m25680g().execute(new c(c6779y4));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private ArrayList m20071a(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null && jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
