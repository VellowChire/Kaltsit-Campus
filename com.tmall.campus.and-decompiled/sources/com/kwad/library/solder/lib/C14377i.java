package com.kwad.library.solder.lib;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.library.solder.lib.ext.C14369a;
import com.kwad.library.solder.lib.ext.C14371c;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1075a.AbstractC14355e;
import com.kwad.library.solder.lib.p1075a.InterfaceC14356f;
import com.kwad.sdk.utils.C15599by;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C14377i {

    @Nullable
    private static a aEA;
    private static volatile C14377i aEx;
    private static Map<String, Integer> aEz = new ConcurrentHashMap(8);
    private C14368e aEy;
    private volatile boolean mHasInit = false;

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.i$a */
    public interface a {
        /* JADX INFO: renamed from: DT */
        boolean mo66284DT();

        /* JADX INFO: renamed from: b */
        void mo66285b(String str, File file);

        /* JADX INFO: renamed from: f */
        void mo66286f(String str, Throwable th);

        int getCorePoolSize();

        int getMaxRetryCount();
    }

    private C14377i() {
    }

    /* JADX INFO: renamed from: DQ */
    public static C14377i m66273DQ() {
        if (aEx == null) {
            synchronized (C14377i.class) {
                try {
                    if (aEx == null) {
                        aEx = new C14377i();
                    }
                } finally {
                }
            }
        }
        return aEx;
    }

    /* JADX INFO: renamed from: df */
    private static ExecutorService m66279df(int i) {
        return new ThreadPoolExecutor(i, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.kwad.library.solder.lib.i.1
            private final AtomicInteger poolNumber = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                try {
                    String name = thread.getName();
                    thread.setName(name + "-");
                    C14377i.aEz.put(name, 1);
                } catch (Throwable th) {
                    C14350a.m66137e("Sodler", Log.getStackTraceString(th));
                }
                return thread;
            }
        });
    }

    /* JADX INFO: renamed from: cA */
    public static boolean m66278cA(String str) {
        try {
            Map<String, Integer> map = aEz;
            if (map != null) {
                return map.containsKey(str);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66277a(a aVar) {
        aEA = aVar;
    }

    private synchronized void init(Context context) {
        try {
            if (this.mHasInit) {
                return;
            }
            C14371c.a aVarM66246cI = new C14371c.a().m66246cI("sodler");
            a aVar = aEA;
            C14371c.a aVarM66245bz = aVarM66246cI.m66247di(aVar != null ? aVar.getMaxRetryCount() : 1).m66245bz(false);
            a aVar2 = aEA;
            C14371c.a aVarM66244bA = aVarM66245bz.m66244bA(aVar2 != null && aVar2.mo66284DT());
            a aVar3 = aEA;
            C14371c.a aVarM66243a = aVarM66244bA.m66243a(m66279df(aVar3 != null ? aVar3.getCorePoolSize() : 0));
            a aVar4 = aEA;
            C14371c c14371cM66242Ew = aVarM66243a.m66248dj(aVar4 != null ? aVar4.getCorePoolSize() : 0).m66242Ew();
            C14364d c14364d = new C14364d(context);
            C14361c c14361c = new C14361c(context, c14371cM66242Ew);
            C14374f c14374f = new C14374f(context);
            c14374f.mo66189a(new InterfaceC14356f.a() { // from class: com.kwad.library.solder.lib.i.2
                @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14356f.a
                /* JADX INFO: renamed from: a */
                public final void mo66191a(AbstractC14355e abstractC14355e, File file) throws PluginError.UpdateError {
                    if (C14377i.aEA != null) {
                        try {
                            abstractC14355e.getDownloadUrl();
                            file.getAbsolutePath();
                            C14377i.aEA.mo66285b(abstractC14355e.getDownloadUrl(), file);
                        } catch (Throwable th) {
                            th.printStackTrace();
                            C14377i.aEA.mo66286f(abstractC14355e.getDownloadUrl(), th);
                            throw new PluginError.UpdateError(th.getMessage(), 2010);
                        }
                    }
                }
            });
            this.aEy = new C14368e(c14364d, c14374f, c14361c, c14371cM66242Ew, new C14369a());
            this.mHasInit = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final <P extends AbstractC14351a, R extends AbstractC14355e<P>> void m66281a(Context context, @NonNull R r, InterfaceC14370b<P, R> interfaceC14370b) {
        init(context);
        r.m66187dh(this.aEy.mo66158DK().getRetryCount());
        r.m66179a(new C14357b<P, R>(interfaceC14370b, new InterfaceC14370b.b()) { // from class: com.kwad.library.solder.lib.i.3
            /* JADX WARN: Incorrect types in method signature: (TR;Lcom/kwad/library/solder/lib/ext/PluginError;)V */
            @Override // com.kwad.library.solder.lib.C14357b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a */
            public final void mo64005a(final AbstractC14355e abstractC14355e, PluginError pluginError) {
                super.mo64005a(abstractC14355e, pluginError);
                C14350a.m66137e("Sodler", "load failed:" + pluginError.getCode() + SymbolExpUtil.SYMBOL_COLON + pluginError.getMessage());
                C14377i.this.aEy.m66218i(abstractC14355e);
                C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.library.solder.lib.i.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (abstractC14355e.m66167Ea()) {
                            C14377i.this.aEy.m66217a(abstractC14355e, 16);
                        }
                    }
                }, abstractC14355e.m66166DZ() instanceof PluginError.UpdateError ? 1000L : 0L);
            }
        });
        this.aEy.m66217a(r, 16);
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public final AbstractC14351a m66283p(Context context, String str) {
        if (!this.mHasInit && context != null) {
            init(context);
        }
        C14368e c14368e = this.aEy;
        if (c14368e != null) {
            return c14368e.mo66159DL().mo66156cy(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: DK */
    public final C14371c m66280DK() {
        if (!this.mHasInit) {
            throw new RuntimeException("Sodler has not yet been init.");
        }
        return this.aEy.mo66158DK();
    }

    /* JADX INFO: renamed from: o */
    public final void m66282o(Context context, final String str) {
        if (!this.mHasInit && context != null) {
            init(context);
        }
        if (m66280DK() == null || m66280DK().m66240Eu() == null) {
            return;
        }
        m66280DK().m66240Eu().execute(new Runnable() { // from class: com.kwad.library.solder.lib.i.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C14377i.this.aEy.mo66161DN().mo66153cw(str);
                } catch (Throwable th) {
                    Log.getStackTraceString(th);
                }
            }
        });
    }
}
