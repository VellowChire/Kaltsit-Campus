package com.kwad.sdk.wrapper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.wrapper.j */
/* JADX INFO: loaded from: classes5.dex */
public class C15665j {
    private static final String CLAZZ_NAME = "com.kwad.sdk.wrapper.j";
    private static final ThreadLocal<a> sAutoUnWrapModelTL = new ThreadLocal<>();
    private static final List<String> sAutoUnWrapStackList = new CopyOnWriteArrayList();
    private static final Map<Context, Context> sResContextCache = new WeakHashMap();
    private static final AtomicBoolean bub = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.kwad.sdk.wrapper.j$a */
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
        public static /* synthetic */ int m71567c(a aVar) {
            int i = aVar.aDX;
            aVar.aDX = i + 1;
            return i;
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ int m71571g(a aVar) {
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

    /* JADX INFO: renamed from: XY */
    public static boolean m71556XY() {
        return bub.get();
    }

    /* JADX INFO: renamed from: cL */
    public static void m71559cL(boolean z) {
        bub.set(z);
    }

    public static Context wrapContextIfNeed(Context context) {
        Context c15660e;
        if (context == null) {
            ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(new RuntimeException("KSWrapper wrapContextIfNeed context is null"));
            return null;
        }
        C14994c.m68256w("Wrapper", "wrapContextIfNeed run context is: " + context);
        if (!C15668m.m71588Ye() || (context instanceof InterfaceC15657b)) {
            return context;
        }
        if (C15666k.m71574be(context)) {
            context = C15666k.unwrapContextIfNeed(context);
            if (C15666k.m71574be(context)) {
                ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(new RuntimeException("KSWrapper unwrapContextIfNeed fail"));
                return context;
            }
        }
        Context context2 = sResContextCache.get(context);
        if (context2 instanceof InterfaceC15657b) {
            return context2;
        }
        if (C15667l.m71581eN(context)) {
            return context;
        }
        if (returnUnWrappedContext(context)) {
            ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(new RuntimeException("KSWrapper returnUnWrappedContext context: " + context.getClass().getName()));
            return context;
        }
        if (context instanceof Application) {
            try {
                ApplicationC15662g applicationC15662g = new ApplicationC15662g((Application) context, new C15663h(context, C15661f.m71548XT()));
                C15668m.m71594d(applicationC15662g);
                c15660e = applicationC15662g;
            } catch (Throwable th) {
                C14994c.m68256w("Wrapper", "wrapContextIfNeed Application error: " + th.getMessage());
                th.printStackTrace();
                ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(new RuntimeException("wrapper Application fail --context:" + context.getClass().getName() + "--initFinish:" + ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70117Fx()));
                return context;
            }
        } else if (context instanceof ContextThemeWrapper) {
            c15660e = new C15658c((ContextThemeWrapper) context);
        } else if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
            c15660e = new C15659d((androidx.appcompat.view.ContextThemeWrapper) context);
        } else if (context instanceof ContextWrapper) {
            c15660e = new C15660e(context);
        } else {
            c15660e = new C15660e(context);
        }
        m71558b(context, c15660e);
        return c15660e;
    }

    /* JADX INFO: renamed from: b */
    private static void m71558b(final Context context, Context context2) {
        sResContextCache.put(context, context2);
        if (context instanceof Activity) {
            C14962b.m68046LW();
            C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.wrapper.j.1
                @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
                /* JADX INFO: renamed from: onActivityDestroyed */
                public final void mo59445b(@NonNull Activity activity) {
                    if (activity == context) {
                        C14962b.m68046LW();
                        C14962b.m68050b((InterfaceC14963c) this);
                        C15665j.onDestroy(context);
                    }
                }
            });
        }
    }

    public static void onDestroy(Context context) {
        sResContextCache.remove(context);
    }

    public static ClassLoader replaceExternalClassLoader(ClassLoader classLoader) {
        ClassLoader classLoader2 = C15661f.m71548XT().getClassLoader();
        return classLoader2 != null ? classLoader2 : classLoader;
    }

    public static Resources.Theme replaceTheme(Resources.Theme theme, Resources.Theme theme2, int i) {
        Resources resources = C15661f.m71548XT().getResources();
        if (resources == null) {
            return theme;
        }
        if (theme2 != null) {
            return theme2;
        }
        Resources.Theme themeNewTheme = resources.newTheme();
        themeNewTheme.applyStyle(i, true);
        return themeNewTheme;
    }

    private static boolean returnUnWrappedContext(Context context) {
        ThreadLocal<a> threadLocal = sAutoUnWrapModelTL;
        a aVar = threadLocal.get();
        byte b = 0;
        if (aVar != null) {
            if (aVar.aDW.get() != context || Math.abs(System.currentTimeMillis() - aVar.aEa) >= 150) {
                aVar.clear();
                aVar.aDW = new WeakReference(context);
                aVar.aEa = System.currentTimeMillis();
            } else {
                a.m71567c(aVar);
                if (aVar.aDX >= (context instanceof Application ? 15 : 5) && m71557a(context, aVar)) {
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
    private static boolean m71557a(Context context, a aVar) {
        Context context2 = sResContextCache.get(context);
        String name = context2 != null ? context2.getClass().getName() : "";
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
                for (String str : getAutoUnWrapStackList()) {
                    if (!TextUtils.isEmpty(str) && className.contains(str)) {
                        Log.d("Wrapper", "needAutoUnWrap true 命中白名单");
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
        a.m71571g(aVar);
        aVar.aDY = stackTrace;
        if (aVar.aDZ < 5) {
            return false;
        }
        Log.d("Wrapper", "needAutoUnWrap true 连续相同堆栈");
        return true;
    }

    private static List<String> getAutoUnWrapStackList() {
        List<String> list = sAutoUnWrapStackList;
        if (list.isEmpty()) {
            list.add("com.sensorsdata.analytics.android.sdk");
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.content.Context] */
    /* JADX INFO: renamed from: eL */
    public static Context m71560eL(Context context) {
        boolean z = context instanceof InterfaceC15657b;
        ?? delegatedContext = context;
        if (z) {
            delegatedContext = ((InterfaceC15657b) context).getDelegatedContext();
        }
        if (C15668m.m71599eS(delegatedContext)) {
            return delegatedContext;
        }
        RuntimeException runtimeException = null;
        int i = 0;
        ?? r5 = delegatedContext;
        while (i < 10) {
            if (runtimeException == null) {
                RuntimeException runtimeException2 = new RuntimeException("expect normalContext --context:" + r5.getClass().getName() + "--initFinish:" + ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70117Fx());
                ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(runtimeException2);
                runtimeException = runtimeException2;
            }
            boolean zM71574be = C15666k.m71574be(r5);
            ?? M71573bd = r5;
            if (zM71574be) {
                M71573bd = C15666k.m71573bd(r5);
            }
            boolean z2 = M71573bd instanceof InterfaceC15657b;
            ?? delegatedContext2 = M71573bd;
            if (z2) {
                delegatedContext2 = ((InterfaceC15657b) M71573bd).getDelegatedContext();
            }
            if (C15668m.m71599eS(delegatedContext2)) {
                return delegatedContext2;
            }
            i++;
            r5 = delegatedContext2;
        }
        return r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX INFO: renamed from: eM */
    public static Context m71561eM(Context context) {
        if (context instanceof Application) {
            return context;
        }
        Context applicationContext = m71560eL(context).getApplicationContext();
        if (applicationContext instanceof Application) {
            return applicationContext;
        }
        int i = 0;
        ?? r2 = applicationContext;
        while (i < 10) {
            ?? applicationContext2 = r2.getApplicationContext();
            if (applicationContext2 instanceof Application) {
                return applicationContext2;
            }
            if (applicationContext2 instanceof InterfaceC15657b) {
                applicationContext2 = ((InterfaceC15657b) applicationContext2).getDelegatedContext();
            }
            i++;
            r2 = applicationContext2;
        }
        return r2;
    }
}
