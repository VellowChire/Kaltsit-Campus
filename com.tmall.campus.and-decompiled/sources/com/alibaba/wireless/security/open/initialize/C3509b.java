package com.alibaba.wireless.security.open.initialize;

import android.content.Context;
import com.alibaba.wireless.security.framework.ApmMonitorAdapter;
import com.alibaba.wireless.security.framework.C3501d;
import com.alibaba.wireless.security.framework.ISGPluginManager;
import com.alibaba.wireless.security.framework.SGApmMonitorManager;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.IInitializeComponent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.alibaba.wireless.security.open.initialize.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3509b {

    /* JADX INFO: renamed from: a */
    private Set<IInitializeComponent.IInitFinishListener> f4571a;

    /* JADX INFO: renamed from: b */
    private Object f4572b;

    /* JADX INFO: renamed from: c */
    private String f4573c;

    /* JADX INFO: renamed from: d */
    private ISGPluginManager f4574d;

    /* JADX INFO: renamed from: e */
    boolean f4575e;

    /* JADX INFO: renamed from: com.alibaba.wireless.security.open.initialize.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f4576a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f4577b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f4578c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f4579d;

        public a(Context context, String str, boolean z, boolean z2) {
            this.f4576a = context;
            this.f4577b = str;
            this.f4578c = z;
            this.f4579d = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3509b.this.m2105b(this.f4576a, this.f4577b, this.f4578c, this.f4579d);
            } catch (SecException e) {
                e.printStackTrace();
                C3509b.this.m2099b();
            }
        }
    }

    public C3509b() {
        this.f4571a = new HashSet();
        this.f4572b = new Object();
        this.f4573c = null;
        this.f4574d = null;
        this.f4575e = false;
    }

    public C3509b(String str) {
        this.f4571a = new HashSet();
        this.f4572b = new Object();
        this.f4574d = null;
        this.f4575e = false;
        this.f4573c = str;
    }

    /* JADX INFO: renamed from: a */
    private void m2098a(boolean z) {
        for (IInitializeComponent.IInitFinishListener iInitFinishListener : this.f4571a) {
            if (z) {
                iInitFinishListener.onSuccess();
            } else {
                iInitFinishListener.onError();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m2099b() {
        synchronized (this.f4572b) {
            try {
                Iterator<IInitializeComponent.IInitFinishListener> it = this.f4571a.iterator();
                while (it.hasNext()) {
                    it.next().onError();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m2100c() {
        for (IInitializeComponent.IInitFinishListener iInitFinishListener : this.f4571a) {
            if (iInitFinishListener instanceof IInitializeComponent.IInitFinishListenerV2) {
                ((IInitializeComponent.IInitFinishListenerV2) iInitFinishListener).onStart();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public ISGPluginManager m2101a() {
        return this.f4574d;
    }

    /* JADX INFO: renamed from: a */
    public void m2102a(Context context, String str, boolean z, boolean z2) throws SecException {
        if (context == null) {
            throw new SecException(101);
        }
        new Thread(new a(context, str, z, z2), "SGloadLibraryAsync").start();
    }

    /* JADX INFO: renamed from: a */
    public void m2103a(IInitializeComponent.IInitFinishListener iInitFinishListener) throws SecException {
        if (iInitFinishListener != null) {
            synchronized (this.f4572b) {
                this.f4571a.add(iInitFinishListener);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m2104a(Context context) throws SecException {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m2105b(Context context, String str, boolean z, boolean z2) throws SecException {
        synchronized (this.f4572b) {
            try {
                if (!this.f4575e) {
                    m2100c();
                    if (context == null) {
                        throw new SecException(101);
                    }
                    SGApmMonitorManager.getInstance().init(context);
                    SGApmMonitorManager.getInstance().monitorStart("plugin");
                    SGApmMonitorManager.getInstance().monitorStart("getInstance");
                    SGApmMonitorManager.getInstance().monitorStartWithTimeout("firstBizRequest", 10000);
                    long j = FLOG.get_currentTime();
                    ApmMonitorAdapter.jstageStart("main", "1");
                    C3501d c3501d = new C3501d();
                    c3501d.m2056a(context, this.f4573c, str, z, new Object[0]);
                    SGApmMonitorManager.getInstance().setSGPluginManager(c3501d);
                    ApmMonitorAdapter.jstageEnd("main", "1");
                    FLOG.printTimeCost("main", "pluginMgr.init", "", j);
                    c3501d.getPluginInfo(c3501d.getMainPluginName());
                    FLOG.printTimeCost("main", "getInstance", "", j);
                    SGApmMonitorManager.getInstance().monitorEnd("getInstance");
                    this.f4574d = c3501d;
                    this.f4575e = true;
                    m2098a(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return !this.f4575e ? 1 : 0;
    }
}
