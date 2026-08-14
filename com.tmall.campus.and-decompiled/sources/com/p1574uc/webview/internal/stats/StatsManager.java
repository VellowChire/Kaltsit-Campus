package com.p1574uc.webview.internal.stats;

import android.os.Handler;
import android.os.Message;
import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.base.task.C23707b;
import com.p1574uc.webview.internal.stats.AbstractC23823c;
import com.p1574uc.webview.stat.C23832a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class StatsManager {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f74811a = false;

    /* JADX INFO: renamed from: b */
    private static volatile boolean f74812b = false;

    /* JADX INFO: renamed from: c */
    private static long f74813c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d */
    private static final ArrayList<C23828h> f74814d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private static final ArrayList<C23819a> f74815e = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m82299b() {
        f74811a = false;
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m82301d() {
        f74812b = false;
        return false;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.StatsManager$a */
    /* JADX INFO: compiled from: U4Source */
    public static class C23819a {

        /* JADX INFO: renamed from: a */
        public final String f74816a;

        /* JADX INFO: renamed from: b */
        public final Map<String, String> f74817b = new HashMap();

        public C23819a(String str, Map<String, String> map) {
            this.f74816a = str;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Map<String, String> map2 = this.f74817b;
                if (!key.startsWith("_")) {
                    key = "_".concat(key);
                }
                map2.put(key, value);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m82303a() {
            C23825e.m82341a(true, false, this.f74816a, this.f74817b);
        }
    }

    @Interface
    public static void timeToCommit() {
        if (f74811a) {
            return;
        }
        C23707b.a.f74128a.m81664a(new RunnableC23820b(Message.obtain((Handler) null, 2)));
        f74811a = true;
    }

    @Interface
    public static void commitOnAppropriateTime() {
        if (f74812b) {
            return;
        }
        C23707b.a.f74128a.m81664a(new RunnableC23820b(Message.obtain((Handler) null, 3)));
        f74812b = true;
    }

    @Interface
    public static void commit(String str, Map<String, String> map) {
        AbstractC23823c.a aVarM82690b = C23832a.m82690b(str);
        if (aVarM82690b != null) {
            m82297a(aVarM82690b.mo82339a(map));
        } else {
            C23707b.a.f74128a.m81664a(new RunnableC23820b(Message.obtain(null, 4, new C23819a(str, map))));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m82297a(AbstractC23823c abstractC23823c) {
        C23707b.a.f74128a.m81664a(new RunnableC23820b(Message.obtain(null, 1, abstractC23823c)));
    }

    /* JADX INFO: renamed from: a */
    public static void m82298a(C23828h c23828h) {
        synchronized (StatsManager.class) {
            f74814d.add(c23828h);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.StatsManager$b */
    /* JADX INFO: compiled from: U4Source */
    public static class RunnableC23820b implements Runnable {

        /* JADX INFO: renamed from: a */
        private Message f74818a;

        public RunnableC23820b(Message message) {
            this.f74818a = message;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message message = this.f74818a;
            int i = message.what;
            if (i == 1) {
                Object obj = message.obj;
                if (obj instanceof AbstractC23823c) {
                    AbstractC23823c abstractC23823c = (AbstractC23823c) obj;
                    if (C23826f.f74845d.contains(abstractC23823c.m82333g())) {
                        C23825e.m82340a(abstractC23823c.m82333g(), abstractC23823c.mo82331e());
                    } else {
                        abstractC23823c.m82335i();
                    }
                }
            } else if (i == 2) {
                StatsManager.m82299b();
                StatsManager.m82300c();
            } else if (i == 3) {
                StatsManager.m82301d();
                if (StatsManager.m82302e()) {
                    StatsManager.m82300c();
                }
            } else if (i == 4) {
                Object obj2 = message.obj;
                if (obj2 instanceof C23819a) {
                    C23819a c23819a = (C23819a) obj2;
                    if (!C23826f.f74845d.contains(c23819a.f74816a)) {
                        StatsManager.f74815e.add(c23819a);
                    } else {
                        c23819a.m82303a();
                    }
                }
            }
            message.recycle();
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m82300c() {
        f74813c = System.currentTimeMillis();
        synchronized (StatsManager.class) {
            try {
                ArrayList<C23828h> arrayList = f74814d;
                if (arrayList.isEmpty()) {
                    return;
                }
                Iterator it = ((ArrayList) arrayList.clone()).iterator();
                while (it.hasNext()) {
                    ((C23828h) it.next()).m82346a();
                }
                ArrayList<C23819a> arrayList2 = f74815e;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Iterator<C23819a> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    it2.next().m82303a();
                }
                f74815e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m82302e() {
        return System.currentTimeMillis() - f74813c > 300000;
    }
}
