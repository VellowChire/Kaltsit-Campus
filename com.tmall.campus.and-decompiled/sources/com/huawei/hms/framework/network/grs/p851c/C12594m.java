package com.huawei.hms.framework.network.grs.p851c;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.network.grs.InterfaceC12569b;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12581b;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12582c;
import com.huawei.hms.framework.network.grs.p854d.C12602d;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.m */
/* JADX INFO: loaded from: classes5.dex */
public class C12594m {

    /* JADX INFO: renamed from: a */
    private ExecutorService f53233a = ExecutorsUtils.newCachedThreadPool("GRS_RequestController-Task");

    /* JADX INFO: renamed from: b */
    private Map<String, C12581b> f53234b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: c */
    private final Object f53235c = new Object();

    /* JADX INFO: renamed from: d */
    private C12566a f53236d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m56602a(C12587f c12587f, InterfaceC12569b interfaceC12569b) {
        if (interfaceC12569b != null) {
            if (c12587f == null) {
                Logger.m56459v("RequestController", "GrsResponse is null");
                interfaceC12569b.mo56479a();
            } else {
                Logger.m56459v("RequestController", "GrsResponse is not null");
                interfaceC12569b.mo56480a(c12587f);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C12587f m56605a(C12582c c12582c, String str, C12568c c12568c) {
        Future<C12587f> futureSubmit;
        String str2;
        String str3;
        Logger.m56452d("RequestController", "request to server with service name is: " + str);
        String grsParasTag = c12582c.m56547b().getGrsParasTag(false, true, c12582c.m56545a());
        Logger.m56459v("RequestController", "request spUrlKey: " + grsParasTag);
        synchronized (this.f53235c) {
            try {
                if (!NetworkUtil.isNetworkAvailable(c12582c.m56545a())) {
                    return null;
                }
                C12602d.a aVarM56647a = C12602d.m56647a(grsParasTag);
                C12581b c12581b = this.f53234b.get(grsParasTag);
                if (c12581b == null || !c12581b.m56542b()) {
                    if (aVarM56647a != null && aVarM56647a.m56649a()) {
                        return null;
                    }
                    Logger.m56452d("RequestController", "hitGrsRequestBean == null or request block is released.");
                    futureSubmit = this.f53233a.submit(new CallableC12592k(this, c12582c, str, c12568c));
                    this.f53234b.put(grsParasTag, new C12581b(futureSubmit));
                } else {
                    futureSubmit = c12581b.m56541a();
                }
                try {
                    return futureSubmit.get();
                } catch (InterruptedException e) {
                    e = e;
                    str2 = "RequestController";
                    str3 = "when check result, find InterruptedException, check others";
                    Logger.m56462w(str2, str3, e);
                    return null;
                } catch (CancellationException e2) {
                    e = e2;
                    str2 = "RequestController";
                    str3 = "when check result, find CancellationException, check others";
                    Logger.m56462w(str2, str3, e);
                    return null;
                } catch (ExecutionException e3) {
                    e = e3;
                    str2 = "RequestController";
                    str3 = "when check result, find ExecutionException, check others";
                    Logger.m56462w(str2, str3, e);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56606a(C12566a c12566a) {
        this.f53236d = c12566a;
    }

    /* JADX INFO: renamed from: a */
    public void m56607a(C12582c c12582c, InterfaceC12569b interfaceC12569b, String str, C12568c c12568c) {
        this.f53233a.execute(new RunnableC12593l(this, c12582c, str, c12568c, interfaceC12569b));
    }

    /* JADX INFO: renamed from: a */
    public void m56608a(String str) {
        synchronized (this.f53235c) {
            this.f53234b.remove(str);
        }
    }
}
