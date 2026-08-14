package com.kwad.library.p1070b.p1073c;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.library.p1070b.C14336a;
import com.kwad.library.p1070b.p1071a.C14338b;
import com.kwad.library.solder.p1074a.C14349a;
import com.kwad.sdk.utils.C15547ab;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.kwad.library.b.c.c */
/* JADX INFO: loaded from: classes5.dex */
public class C14344c {
    private static final String CLAZZ_NAME = "com.kwad.library.b.c.c";
    private static final ThreadLocal<a> sAutoUnWrapModelTL = new ThreadLocal<>();
    private static final List<String> sAutoUnWrapStackList = new ArrayList();
    private static final Map<String, WeakReference<Context>> sResContextCache = new HashMap();

    /* JADX INFO: renamed from: com.kwad.library.b.c.c$a */
    public static class a {
        private WeakReference<Context> aDW;
        private int aDX;
        private StackTraceElement[] aDY;
        private int aDZ;
        private long aEa;

        private a() {
            this.aDW = new WeakReference<>(null);
            this.aDX = 0;
            this.aDY = null;
            this.aDZ = 0;
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ int m66125c(a aVar) {
            int i = aVar.aDX;
            aVar.aDX = i + 1;
            return i;
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ int m66129g(a aVar) {
            int i = aVar.aDZ;
            aVar.aDZ = i + 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clear() {
            this.aDW = new WeakReference<>(null);
            this.aDX = 0;
            this.aDY = null;
            this.aDZ = 0;
            this.aEa = 0L;
        }
    }

    /* JADX INFO: renamed from: cv */
    private static C14336a m66118cv(String str) {
        return C14349a.m66133n(null, str);
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public static Context m66119m(Context context, String str) {
        Context c14348g;
        if (context == null) {
            return null;
        }
        C14336a c14336aM66118cv = m66118cv(str);
        if (c14336aM66118cv == null || !c14336aM66118cv.isLoaded() || (context instanceof InterfaceC14345d) || m66113b(str, context)) {
            return context;
        }
        Context contextM66104a = m66104a(str, context);
        if (contextM66104a != null) {
            return contextM66104a;
        }
        if (context instanceof ContextThemeWrapper) {
            c14348g = new C14346e((ContextThemeWrapper) context, str);
        } else if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
            c14348g = new C14347f((androidx.appcompat.view.ContextThemeWrapper) context, str);
        } else if (context instanceof ContextWrapper) {
            c14348g = new C14348g(context, str);
        } else {
            c14348g = new C14348g(context, str);
        }
        m66111a(str, context, c14348g);
        return c14348g;
    }

    /* JADX INFO: renamed from: c */
    public static Application m66117c(Application application, String str) {
        Objects.toString(application);
        if (application == null) {
            return null;
        }
        C14336a c14336aM66118cv = m66118cv(str);
        Objects.toString(c14336aM66118cv);
        if (c14336aM66118cv == null || !c14336aM66118cv.isLoaded() || (application instanceof InterfaceC14345d) || m66113b(str, application)) {
            return application;
        }
        try {
            return new ApplicationC14342a(application, str);
        } catch (Throwable th) {
            th.getMessage();
            th.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Context m66104a(String str, Context context) {
        WeakReference<Context> weakReference = sResContextCache.get(str + System.identityHashCode(context));
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static void m66111a(String str, Context context, Context context2) {
        sResContextCache.put(str + System.identityHashCode(context), new WeakReference<>(context2));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m66113b(String str, Context context) {
        ThreadLocal<a> threadLocal = sAutoUnWrapModelTL;
        a aVar = threadLocal.get();
        byte b = 0;
        if (aVar != null) {
            if (aVar.aDW.get() != context || Math.abs(System.currentTimeMillis() - aVar.aEa) >= 150) {
                aVar.clear();
                aVar.aDW = new WeakReference(context);
                aVar.aEa = System.currentTimeMillis();
            } else {
                a.m66125c(aVar);
                if (aVar.aDX >= (context instanceof Application ? 15 : 5) && m66112a(str, context, aVar)) {
                    aVar.clear();
                    return true;
                }
            }
        } else {
            threadLocal.set(new a(b));
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m66112a(String str, Context context, a aVar) {
        Context contextM66104a = m66104a(str, context);
        String name = contextM66104a != null ? contextM66104a.getClass().getName() : "";
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (!Arrays.equals(stackTrace, aVar.aDY)) {
            if (aVar.aDY != null) {
                aVar.clear();
                return false;
            }
            aVar.aDY = stackTrace;
            int i = 0;
            int i2 = 0;
            while (i < stackTrace.length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                String className = stackTraceElement.getClassName();
                Iterator<String> it = getAutoUnWrapStackList().iterator();
                while (it.hasNext()) {
                    if (className.contains(it.next())) {
                        Log.d("PluginWrapper", "needAutoUnWrap true 命中白名单");
                        return true;
                    }
                }
                String methodName = stackTraceElement.getMethodName();
                i++;
                if (i < stackTrace.length && CLAZZ_NAME.equals(className) && "wrapContextIfNeed".equals(methodName)) {
                    StackTraceElement stackTraceElement2 = stackTrace[i];
                    if (TextUtils.equals(name, stackTraceElement2.getClassName()) && "getBaseContext".equals(stackTraceElement2.getMethodName()) && (i2 = i2 + 1) >= 5) {
                        return true;
                    }
                }
            }
            return false;
        }
        a.m66129g(aVar);
        aVar.aDY = stackTrace;
        if (aVar.aDZ < 5) {
            return false;
        }
        Log.d("PluginWrapper", "needAutoUnWrap true 连续相同堆栈");
        return true;
    }

    private static List<String> getAutoUnWrapStackList() {
        List<String> list = sAutoUnWrapStackList;
        if (list.isEmpty()) {
            list.add("com.sensorsdata.analytics.android.sdk");
        }
        return list;
    }

    /* JADX INFO: renamed from: a */
    public static LayoutInflater m66108a(LayoutInflater layoutInflater, String str) {
        C14336a c14336aM66118cv = m66118cv(str);
        if (c14336aM66118cv == null || !c14336aM66118cv.isLoaded()) {
            return layoutInflater;
        }
        Context context = layoutInflater.getContext();
        if (context instanceof InterfaceC14345d) {
            return layoutInflater;
        }
        Context contextM66119m = m66119m(context, str);
        return contextM66119m instanceof InterfaceC14345d ? layoutInflater.cloneInContext(contextM66119m) : layoutInflater;
    }

    /* JADX INFO: renamed from: a */
    public static LayoutInflater m66107a(Context context, Context context2) {
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(m66114bc(context)).cloneInContext(context2);
        m66110a(layoutInflaterCloneInContext);
        return layoutInflaterCloneInContext;
    }

    /* JADX INFO: renamed from: bc */
    private static Context m66114bc(Context context) {
        return context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : context;
    }

    /* JADX INFO: renamed from: a */
    private static void m66110a(LayoutInflater layoutInflater) {
        C15547ab.m70798a(layoutInflater, "mFactory", (Object) null);
        C15547ab.m70798a(layoutInflater, "mFactory2", (Object) null);
    }

    public static Context unwrapContextIfNeed(Context context) {
        if (m66116be(context)) {
            context = m66115bd(context);
        }
        if (!m66116be(context)) {
            return context;
        }
        for (int i = 0; i < 10; i++) {
            context = m66115bd(context);
            if (!m66116be(context)) {
                return context;
            }
        }
        return context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: bd */
    private static Context m66115bd(Context context) {
        return ((InterfaceC14345d) context).getDelegatedContext();
    }

    /* JADX INFO: renamed from: be */
    private static boolean m66116be(Context context) {
        return context instanceof InterfaceC14345d;
    }

    /* JADX INFO: renamed from: a */
    public static Resources m66106a(Resources resources, String str) {
        C14336a c14336aM66118cv = m66118cv(str);
        if (c14336aM66118cv == null || !c14336aM66118cv.isLoaded()) {
            Objects.toString(c14336aM66118cv);
            return resources;
        }
        Resources resources2 = c14336aM66118cv.getResources();
        Objects.toString(resources2);
        return resources2 != null ? resources2 : resources;
    }

    /* JADX INFO: renamed from: a */
    public static Resources.Theme m66105a(Resources.Theme theme, Resources.Theme theme2, int i, String str) {
        Resources resources;
        C14336a c14336aM66118cv = m66118cv(str);
        if (c14336aM66118cv == null || !c14336aM66118cv.isLoaded() || (resources = c14336aM66118cv.getResources()) == null) {
            return theme;
        }
        if (theme2 != null) {
            return theme2;
        }
        Resources.Theme themeNewTheme = resources.newTheme();
        themeNewTheme.applyStyle(i, true);
        return themeNewTheme;
    }

    /* JADX INFO: renamed from: a */
    public static ClassLoader m66109a(ClassLoader classLoader, String str) {
        C14338b c14338bM66074DG;
        C14336a c14336aM66118cv = m66118cv(str);
        return (c14336aM66118cv == null || !c14336aM66118cv.isLoaded() || (c14338bM66074DG = c14336aM66118cv.m66074DG()) == null) ? classLoader : c14338bM66074DG;
    }

    public static Object wrapSystemService(Object obj, String str, Context context) {
        if (!"layout_inflater".equals(str) || !(obj instanceof LayoutInflater)) {
            return obj;
        }
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        return layoutInflater.getContext() instanceof InterfaceC14345d ? layoutInflater : layoutInflater.cloneInContext(context);
    }

    public static int getThemeResId(Context context) {
        if (context instanceof ContextThemeWrapper) {
            Object objM70793a = C15547ab.m70793a((Object) context, "android.view.ContextThemeWrapper", "getThemeResId");
            if (objM70793a != null) {
                return ((Integer) objM70793a).intValue();
            }
            return 0;
        }
        if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
            return ((androidx.appcompat.view.ContextThemeWrapper) context).getThemeResId();
        }
        return 0;
    }
}
