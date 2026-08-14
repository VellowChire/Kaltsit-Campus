package com.huawei.hms.api;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.api.a */
/* JADX INFO: compiled from: BindingFailedResolveMgr.java */
/* JADX INFO: loaded from: classes5.dex */
class C12496a {

    /* JADX INFO: renamed from: b */
    static final C12496a f53011b = new C12496a();

    /* JADX INFO: renamed from: a */
    List<Activity> f53012a = new ArrayList(1);

    /* JADX INFO: renamed from: a */
    public void m56273a(Activity activity) {
        for (Activity activity2 : this.f53012a) {
            if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                activity2.finish();
            }
        }
        this.f53012a.add(activity);
    }

    /* JADX INFO: renamed from: b */
    public void m56274b(Activity activity) {
        this.f53012a.remove(activity);
    }
}
