package com.ubix.ssp.p1504ad.p1509e.p1518q;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p007cj.mobile.utils.videocache.file.FileCache;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23204c {

    /* JADX INFO: renamed from: a */
    public static ExecutorService f72354a;

    /* JADX INFO: renamed from: b */
    public static C23204c f72355b;

    /* JADX INFO: renamed from: c */
    public static c f72356c;

    /* JADX INFO: renamed from: d */
    private static ConcurrentHashMap<Integer, CopyOnWriteArrayList<InterfaceC23203b>> f72357d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    public static ConcurrentMap<Integer, RunnableC23205d> f72358e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.c$a */
    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Ubix.ResourceDownloadThread");
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.c$b */
    public class b implements InterfaceC23203b {

        /* JADX INFO: renamed from: a */
        InterfaceC23203b f72360a;

        public b(InterfaceC23203b interfaceC23203b) {
            this.f72360a = interfaceC23203b;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23203b
        /* JADX INFO: renamed from: a */
        public void mo79403a(String str, AdError adError, String str2) {
            Message message = new Message();
            message.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putSerializable("listener", this.f72360a);
            bundle.putSerializable("error", adError);
            bundle.putSerializable("filePath", str2);
            message.setData(bundle);
            C23204c.f72356c.sendMessage(message);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23203b
        /* JADX INFO: renamed from: a */
        public void mo79404a(String str, String str2) {
            Message message = new Message();
            message.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putSerializable("listener", this.f72360a);
            bundle.putSerializable("filePath", str2);
            message.setData(bundle);
            C23204c.f72356c.sendMessage(message);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.c$c */
    public static class c extends Handler {

        /* JADX INFO: renamed from: a */
        SoftReference<C23204c> f72362a;

        public c(C23204c c23204c) {
            super(Looper.getMainLooper());
            this.f72362a = new SoftReference<>(c23204c);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data;
            super.handleMessage(message);
            try {
                SoftReference<C23204c> softReference = this.f72362a;
                if (softReference == null || softReference.get() == null || (data = message.getData()) == null) {
                    return;
                }
                InterfaceC23203b interfaceC23203b = (InterfaceC23203b) data.getSerializable("listener");
                String string = data.getString("url");
                String string2 = data.getString("filePath");
                int i = message.what;
                if (i == 100) {
                    C23204c.f72358e.remove(Integer.valueOf(string.hashCode()));
                    if (interfaceC23203b != null) {
                        interfaceC23203b.mo79404a(string, string2);
                    }
                    this.f72362a.get().m79410a(string, string2);
                    return;
                }
                if (i != 200) {
                    return;
                }
                AdError adError = (AdError) data.getSerializable("error");
                C23204c.f72358e.remove(Integer.valueOf(string.hashCode()));
                if (interfaceC23203b != null) {
                    interfaceC23203b.mo79403a(string, adError, string2);
                }
                this.f72362a.get().m79408a(string, adError, string2);
            } catch (Exception unused) {
            }
        }
    }

    public C23204c() {
        m79405a();
        f72356c = new c(this);
    }

    /* JADX INFO: renamed from: a */
    private void m79405a() {
        ExecutorService executorService = f72354a;
        if (executorService == null || executorService.isTerminated() || f72354a.isShutdown()) {
            f72354a = new ThreadPoolExecutor(3, 5, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79408a(String str, AdError adError, String str2) {
        int iHashCode = str.hashCode();
        try {
            synchronized (this) {
                try {
                    if (f72357d.get(Integer.valueOf(iHashCode)) != null) {
                        CopyOnWriteArrayList<InterfaceC23203b> copyOnWriteArrayList = f72357d.get(Integer.valueOf(iHashCode));
                        if (copyOnWriteArrayList != null) {
                            for (InterfaceC23203b interfaceC23203b : copyOnWriteArrayList) {
                                if (interfaceC23203b != null) {
                                    interfaceC23203b.mo79403a(str, adError, str2);
                                }
                            }
                        }
                        f72357d.remove(Integer.valueOf(iHashCode));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m79409a(String str, File file, InterfaceC23203b interfaceC23203b) {
        RunnableC23205d runnableC23205d;
        RunnableC23205d runnableC23205d2;
        try {
            int iHashCode = str.hashCode();
            ConcurrentMap<Integer, RunnableC23205d> concurrentMap = f72358e;
            if (concurrentMap == null || (runnableC23205d2 = concurrentMap.get(Integer.valueOf(iHashCode))) == null) {
                runnableC23205d = new RunnableC23205d(str, new File(file.getPath() + FileCache.TEMP_POSTFIX), new b(interfaceC23203b));
                f72358e.put(Integer.valueOf(iHashCode), runnableC23205d);
            } else {
                if (runnableC23205d2.m79413a() == 2) {
                    if (interfaceC23203b != null) {
                        interfaceC23203b.mo79404a(str, file.getPath());
                        return;
                    }
                    return;
                }
                if (runnableC23205d2.m79413a() == 1) {
                    if (f72357d.get(Integer.valueOf(iHashCode)) == null) {
                        CopyOnWriteArrayList<InterfaceC23203b> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                        copyOnWriteArrayList.add(interfaceC23203b);
                        f72357d.put(Integer.valueOf(iHashCode), copyOnWriteArrayList);
                        return;
                    } else {
                        CopyOnWriteArrayList<InterfaceC23203b> copyOnWriteArrayList2 = f72357d.get(Integer.valueOf(iHashCode));
                        if (copyOnWriteArrayList2 != null) {
                            copyOnWriteArrayList2.add(interfaceC23203b);
                            return;
                        }
                        return;
                    }
                }
                runnableC23205d = new RunnableC23205d(str, new File(file.getPath() + FileCache.TEMP_POSTFIX), new b(interfaceC23203b));
                f72358e.put(Integer.valueOf(iHashCode), runnableC23205d);
            }
            f72354a.execute(runnableC23205d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79410a(String str, String str2) {
        int iHashCode = str.hashCode();
        try {
            synchronized (this) {
                try {
                    if (f72357d.get(Integer.valueOf(iHashCode)) != null) {
                        CopyOnWriteArrayList<InterfaceC23203b> copyOnWriteArrayList = f72357d.get(Integer.valueOf(iHashCode));
                        if (copyOnWriteArrayList != null) {
                            for (InterfaceC23203b interfaceC23203b : copyOnWriteArrayList) {
                                if (interfaceC23203b != null) {
                                    interfaceC23203b.mo79404a(str, str2);
                                }
                            }
                        }
                        f72357d.remove(Integer.valueOf(iHashCode));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C23204c m79411b() {
        C23204c c23204c = f72355b;
        if (c23204c != null) {
            return c23204c;
        }
        C23204c c23204c2 = new C23204c();
        f72355b = c23204c2;
        return c23204c2;
    }

    /* JADX INFO: renamed from: a */
    public void m79412a(Context context, String str, int i, InterfaceC23203b interfaceC23203b) {
        File fileM80107e;
        if (TextUtils.isEmpty(str)) {
            if (interfaceC23203b != null) {
                interfaceC23203b.mo79403a(str, C23353a.m80318f(5, "资源链接异常"), null);
                return;
            }
            return;
        }
        if (i == 1) {
            fileM80107e = C23319j.m80107e(context);
        } else {
            if (i != 2) {
                if (interfaceC23203b != null) {
                    interfaceC23203b.mo79403a(str, C23353a.m80318f(5, "资源下载错误"), null);
                    return;
                }
                return;
            }
            fileM80107e = C23319j.m80108f(context);
        }
        m79409a(str, new File(fileM80107e, str.hashCode() + ""), interfaceC23203b);
    }
}
