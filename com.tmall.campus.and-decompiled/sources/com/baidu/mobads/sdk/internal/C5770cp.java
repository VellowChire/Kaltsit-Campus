package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cp */
/* JADX INFO: loaded from: classes2.dex */
public class C5770cp implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public static String f21489a = "";

    /* JADX INFO: renamed from: b */
    private static final String f21490b = "remote";

    /* JADX INFO: renamed from: c */
    private static final String f21491c = "proxy";

    /* JADX INFO: renamed from: d */
    private static final String f21492d = "third-mtj";

    /* JADX INFO: renamed from: e */
    private static final String f21493e = "third-cpu";

    /* JADX INFO: renamed from: f */
    private static final String f21494f = "third-cpu-cyber";

    /* JADX INFO: renamed from: g */
    private static final String f21495g = "third-novel";

    /* JADX INFO: renamed from: h */
    private static final String f21496h = "third-aigc";

    /* JADX INFO: renamed from: i */
    private static final String f21497i = "third-aigc-virtual";

    /* JADX INFO: renamed from: j */
    private static final String f21498j = "third-aigc-speech";

    /* JADX INFO: renamed from: k */
    private static final String f21499k = "third-aigc-image";

    /* JADX INFO: renamed from: l */
    private static Thread.UncaughtExceptionHandler f21500l = null;

    /* JADX INFO: renamed from: m */
    private static volatile C5770cp f21501m = null;

    /* JADX INFO: renamed from: p */
    private static final String f21502p = "key_crash_source";

    /* JADX INFO: renamed from: q */
    private static final String f21503q = "key_crash_trace";

    /* JADX INFO: renamed from: r */
    private static final String f21504r = "key_crash_ad";

    /* JADX INFO: renamed from: n */
    private Context f21505n;

    /* JADX INFO: renamed from: o */
    private a f21506o;

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cp$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo18383a(String str);
    }

    /* JADX INFO: renamed from: a */
    public static C5770cp m18404a(Context context) {
        if (f21501m == null) {
            synchronized (C5770cp.class) {
                try {
                    if (f21501m == null) {
                        f21501m = new C5770cp(context);
                    }
                } finally {
                }
            }
        }
        return f21501m;
    }

    private C5770cp(Context context) {
        this.f21505n = context.getApplicationContext();
        f21500l = Thread.getDefaultUncaughtExceptionHandler();
    }

    /* JADX INFO: renamed from: a */
    public void m18414a() {
        C5726be.m18169a().m18171a((AbstractRunnableC5799j) new C5771cq(this));
    }

    /* JADX INFO: renamed from: b */
    public void m18417b() {
        if (Thread.getDefaultUncaughtExceptionHandler() instanceof C5770cp) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            String strM18407a = m18407a(th);
            if (strM18407a != null) {
                m18416a(strM18407a, Log.getStackTraceString(th));
                a aVar = this.f21506o;
                if (aVar != null) {
                    aVar.mo18383a(strM18407a);
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = f21500l;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Exception e) {
            C5743bv.m18291a().m18307c(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18415a(a aVar) {
        this.f21506o = aVar;
    }

    /* JADX INFO: renamed from: c */
    public void m18418c() {
        this.f21506o = null;
    }

    /* JADX INFO: renamed from: a */
    private String m18407a(Throwable th) {
        Throwable cause = th.getCause();
        if (cause != null) {
            th = cause;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace == null || stackTrace.length <= 0) {
            return null;
        }
        List<String> listM18410d = m18410d();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            if (className.startsWith("junit.framework")) {
                return null;
            }
            if (!className.startsWith(C5823z.f21877au) && !className.startsWith(C5823z.f21878av) && !className.startsWith(C5823z.f21879aw)) {
                if (className.startsWith(C5823z.f21880ax) || className.startsWith(C5823z.f21881ay) || className.startsWith(C5823z.f21882az)) {
                    return "proxy";
                }
                if (className.startsWith(C5823z.f21840aA)) {
                    return f21492d;
                }
                if (className.startsWith(C5823z.f21841aB)) {
                    return f21493e;
                }
                if (className.startsWith(C5823z.f21842aC) || className.startsWith(C5823z.f21843aD)) {
                    return f21494f;
                }
                if (className.startsWith(C5823z.f21851aL)) {
                    return f21498j;
                }
                if (className.startsWith(C5823z.f21847aH) || className.startsWith(C5823z.f21848aI) || className.startsWith(C5823z.f21849aJ) || className.startsWith(C5823z.f21850aK)) {
                    return f21497i;
                }
                if (className.startsWith(C5823z.f21846aG)) {
                    return f21496h;
                }
                if (className.startsWith(C5823z.f21844aE) || className.startsWith(C5823z.f21845aF)) {
                    if (C5763co.f21458g.booleanValue()) {
                        return f21495g;
                    }
                } else if (!m18408a(className, listM18410d)) {
                    if (className.startsWith(C5823z.f21852aM)) {
                        return f21499k;
                    }
                }
            }
            return "remote";
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private List<String> m18410d() {
        IXAdContainerFactory iXAdContainerFactoryM17904c;
        ArrayList arrayList = new ArrayList();
        try {
            C5694aa c5694aaM17892a = C5694aa.m17892a();
            if (c5694aaM17892a != null && (iXAdContainerFactoryM17904c = c5694aaM17892a.m17904c()) != null) {
                Object remoteParam = iXAdContainerFactoryM17904c.getRemoteParam("appCommonConfig", "getCrashPackage");
                if (remoteParam instanceof List) {
                    arrayList.addAll((List) remoteParam);
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private boolean m18408a(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private SharedPreferences m18411e() throws Exception {
        return this.f21505n.getSharedPreferences("baidu_mobads_crash", 0);
    }

    /* JADX INFO: renamed from: f */
    private SharedPreferences.Editor m18412f() throws Exception {
        return m18411e().edit();
    }

    /* JADX INFO: renamed from: a */
    public void m18416a(String str, String str2) throws Exception {
        SharedPreferences.Editor editorM18412f = m18412f();
        String str3 = "crashtime:" + System.currentTimeMillis() + TextNode.PADDING_TEXT;
        editorM18412f.putString(f21502p, str);
        editorM18412f.putString(f21503q, str3 + str2);
        editorM18412f.putString(f21504r, f21489a);
        editorM18412f.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m18406a(String str) throws Exception {
        return m18411e().getString(str, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m18413g() throws Exception {
        SharedPreferences.Editor editorM18412f = m18412f();
        editorM18412f.clear();
        editorM18412f.apply();
    }
}
