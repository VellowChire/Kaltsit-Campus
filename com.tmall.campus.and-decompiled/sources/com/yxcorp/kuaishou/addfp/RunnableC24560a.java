package com.yxcorp.kuaishou.addfp;

import android.content.Context;
import android.os.Build;
import com.yxcorp.kuaishou.addfp.android.p1586a.C24563c;
import com.yxcorp.kuaishou.addfp.android.p1587b.C24570e;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.a */
/* JADX INFO: loaded from: classes8.dex */
class RunnableC24560a implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ KWEGIDDFP f78188a;

    public RunnableC24560a(KWEGIDDFP kwegiddfp) {
        this.f78188a = kwegiddfp;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f78188a.mParamContext == null) {
                this.f78188a.mCallBack.onFailed(-3, "parameter error");
                return;
            }
            Context unused = this.f78188a.mParamContext;
            int i = C24570e.f78208c;
            if (Build.VERSION.SDK_INT >= 28) {
                C24570e.m86408a();
            }
            KWEGIDDFP kwegiddfp = this.f78188a;
            kwegiddfp.mPkgName = kwegiddfp.mParamContext.getPackageName();
            C24563c.m86382c().m86385b(this.f78188a.mPkgName);
            KWEGIDDFP kwegiddfp2 = this.f78188a;
            kwegiddfp2.getEGid(kwegiddfp2.mCallBack);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
