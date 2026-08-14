package com.meishu.sdk.core.utils;

import android.app.NotificationManager;
import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.download.C15962a;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.n */
/* JADX INFO: compiled from: DownloadUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16102n extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f60234a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f60235b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DownloadUtils f60236c;

    public C16102n(DownloadUtils downloadUtils, String str, Context context) {
        this.f60236c = downloadUtils;
        this.f60234a = str;
        this.f60235b = context;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        String[] strArr;
        try {
            C16097l0 c16097l0 = DownloadUtils.f60038h.get(Integer.valueOf(DownloadUtils.m71793a(this.f60234a)));
            if (c16097l0 != null && (strArr = c16097l0.f60224e) != null) {
                LogUtil.m71801d("DownloadUtils", "Report send dn_succ");
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f60235b, str, new C16087i());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int iM71793a = DownloadUtils.m71793a(this.f60234a);
        C15962a.a.f59833a.m71694a(this.f60234a);
        NotificationManager notificationManager = this.f60236c.f60043a;
        if (notificationManager != null) {
            notificationManager.cancel(iM71793a);
        }
        DownloadUtils.m71796a(this.f60235b, this.f60234a);
        DownloadUtils.f60038h.remove(Integer.valueOf(DownloadUtils.m71793a(this.f60234a)));
    }
}
