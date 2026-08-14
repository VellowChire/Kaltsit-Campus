package com.huawei.updatesdk.p874b.p883g;

import android.os.AsyncTask;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p869b.p872c.AsyncTaskC12814b;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.InterfaceC12815a;
import com.huawei.updatesdk.p874b.p878b.C12826c;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.g.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12849b {

    /* JADX INFO: renamed from: a */
    private static List<AsyncTask> f54064a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public static AsyncTaskC12814b m57875a(C12826c c12826c, InterfaceC12815a interfaceC12815a) {
        AsyncTaskC12814b asyncTaskC12814b = new AsyncTaskC12814b(c12826c, interfaceC12815a);
        m57878a(asyncTaskC12814b, c12826c);
        return asyncTaskC12814b;
    }

    /* JADX INFO: renamed from: a */
    public static List<AsyncTask> m57876a() {
        return f54064a;
    }

    /* JADX INFO: renamed from: a */
    public static void m57877a(AsyncTask asyncTask) {
        if (asyncTask == null) {
            return;
        }
        for (AsyncTask asyncTask2 : f54064a) {
            if (asyncTask2 != null && (asyncTask2.getStatus() == AsyncTask.Status.FINISHED || asyncTask2.isCancelled())) {
                f54064a.remove(asyncTask);
            }
        }
        f54064a.add(asyncTask);
    }

    /* JADX INFO: renamed from: a */
    private static void m57878a(AsyncTaskC12814b asyncTaskC12814b, C12826c c12826c) {
        StringBuilder sb = new StringBuilder();
        sb.append("executeTask, ActiveCount:");
        ThreadPoolExecutor threadPoolExecutor = C12850c.f54065a;
        sb.append(threadPoolExecutor.getActiveCount());
        sb.append(", TaskCount:");
        sb.append(threadPoolExecutor.getTaskCount());
        C12796a.m57640a("StoreAgent", sb.toString());
        asyncTaskC12814b.m57744a(threadPoolExecutor);
    }
}
