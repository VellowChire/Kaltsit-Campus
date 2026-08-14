package com.ubix.ssp.p1504ad.p1509e.p1525s;

import com.kwad.sdk.api.core.RequestParamsUtils;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23244d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23245e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23314e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23316g;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23322m;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.g */
/* JADX INFO: loaded from: classes7.dex */
public class C23240g {

    /* JADX INFO: renamed from: a */
    public static ExecutorService f72548a;

    /* JADX INFO: renamed from: b */
    public static ExecutorService f72549b;

    /* JADX INFO: renamed from: c */
    private static C23240g f72550c;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.g$a */
    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Ubix.RequestExecuteThread");
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.g$b */
    public class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Ubix.ReportExecuteThread");
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.g$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f72553a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f72554b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f72555c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC23234a f72556d;

        public c(String str, Map map, Map map2, AbstractC23234a abstractC23234a) {
            this.f72553a = str;
            this.f72554b = map;
            this.f72555c = map2;
            this.f72556d = abstractC23234a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C23237d c23237dM79632a = new C23236c().m79632a(C23240g.this.m79639a(this.f72553a, (Map<String, String>) this.f72554b), this.f72555c);
            if (c23237dM79632a.f72542c == 200) {
                this.f72556d.m79616d(c23237dM79632a);
            } else {
                this.f72556d.m79613a(c23237dM79632a);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.g$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f72558a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ HashMap f72559b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC23234a f72560c;

        public d(String str, HashMap map, AbstractC23234a abstractC23234a) {
            this.f72558a = str;
            this.f72559b = map;
            this.f72560c = abstractC23234a;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23237d c23237dM79632a = new C23236c().m79632a(this.f72558a, this.f72559b);
                if (c23237dM79632a.f72542c == 200) {
                    this.f72560c.m79616d(c23237dM79632a);
                } else {
                    this.f72560c.m79613a(c23237dM79632a);
                }
            } catch (Throwable unused) {
                this.f72560c.m79613a((C23237d) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.g$e */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23244d f72562a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f72563b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f72564c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC23234a f72565d;

        public e(C23244d c23244d, String str, Map map, AbstractC23234a abstractC23234a) {
            this.f72562a = c23244d;
            this.f72563b = str;
            this.f72564c = map;
            this.f72565d = abstractC23234a;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23329t.m80214a()) {
                C23329t.m80224f("req： " + C23314e.m80062a(this.f72562a));
                C23329t.m80224f("reqBase： " + C23322m.m80128b().m80138b(AbstractC23259f.toByteArray(this.f72562a)));
                C23329t.m80224f("reqUrl： " + this.f72563b);
            }
            C23237d c23237dM79633a = new C23236c().m79633a(this.f72563b, AbstractC23259f.toByteArray(this.f72562a), this.f72564c);
            if (c23237dM79633a.f72542c == 200) {
                try {
                    C23245e from = C23245e.parseFrom(c23237dM79633a.f72545f);
                    if (C23329t.m80214a()) {
                        C23329t.m80224f(C23314e.m80062a(from));
                    }
                    this.f72565d.m79614a(from);
                    return;
                } catch (Throwable unused) {
                }
            }
            this.f72565d.m79613a(c23237dM79633a);
        }
    }

    public C23240g() {
        m79641a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m79639a(String str, Map<String, String> map) {
        if (map == null) {
            return str;
        }
        String str2 = str + "?";
        for (String str3 : map.keySet()) {
            str2 = str2 + str3 + "=" + map.get(str3) + "&";
        }
        return str2.substring(0, str2.length() - 1);
    }

    /* JADX INFO: renamed from: a */
    private HashMap<String, String> m79640a(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-Type", "application/octet-stream");
        map.put("X-U-Authorization", C23316g.m80084a(str2 + "+" + C23158b.f71792k + "+" + str, "75eba40d7fa850ee"));
        map.put(RequestParamsUtils.USER_AGENT_KEY, C23158b.f71791j);
        return map;
    }

    /* JADX INFO: renamed from: a */
    private void m79641a() {
        ExecutorService executorService = f72548a;
        if (executorService == null || executorService.isTerminated() || f72548a.isShutdown()) {
            f72548a = new ThreadPoolExecutor(3, 5, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a());
        }
        ExecutorService executorService2 = f72549b;
        if (executorService2 == null || executorService2.isTerminated() || f72549b.isShutdown()) {
            f72549b = new ThreadPoolExecutor(3, 5, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m79642a(String str, C23244d c23244d, Map<String, String> map, AbstractC23234a abstractC23234a) {
        f72548a.execute(new e(c23244d, str, map, abstractC23234a));
    }

    /* JADX INFO: renamed from: a */
    private void m79643a(String str, HashMap<String, String> map, AbstractC23234a<C23237d> abstractC23234a) {
        f72549b.execute(new d(str, map, abstractC23234a));
    }

    /* JADX INFO: renamed from: b */
    public static C23240g m79644b() {
        C23240g c23240g = f72550c;
        if (c23240g != null) {
            return c23240g;
        }
        C23240g c23240g2 = new C23240g();
        f72550c = c23240g2;
        return c23240g2;
    }

    /* JADX INFO: renamed from: b */
    private void m79645b(String str, Map<String, String> map, Map<String, String> map2, AbstractC23234a abstractC23234a) {
        f72548a.execute(new c(str, map, map2, abstractC23234a));
    }

    /* JADX INFO: renamed from: a */
    public void m79646a(String str, AbstractC23234a.d dVar) {
        HashMap<String, String> map = new HashMap<>();
        map.put(RequestParamsUtils.USER_AGENT_KEY, C23158b.f71791j);
        m79643a(str, map, (AbstractC23234a<C23237d>) dVar);
    }

    /* JADX INFO: renamed from: a */
    public void m79647a(String str, AbstractC23234a abstractC23234a) {
        m79643a(str, (HashMap<String, String>) null, (AbstractC23234a<C23237d>) abstractC23234a);
    }

    /* JADX INFO: renamed from: a */
    public void m79648a(String str, String str2, C23244d c23244d, AbstractC23234a abstractC23234a) {
        m79642a(str, c23244d, m79640a(str2, c23244d.ubixRequestId), abstractC23234a);
    }

    /* JADX INFO: renamed from: a */
    public void m79649a(String str, Map<String, String> map, AbstractC23234a abstractC23234a) {
        HashMap map2 = new HashMap();
        map2.put(RequestParamsUtils.USER_AGENT_KEY, C23158b.f71791j);
        m79650a(str, map, map2, abstractC23234a);
    }

    /* JADX INFO: renamed from: a */
    public void m79650a(String str, Map<String, String> map, Map<String, String> map2, AbstractC23234a abstractC23234a) {
        m79645b(str, map, map2, abstractC23234a);
    }
}
