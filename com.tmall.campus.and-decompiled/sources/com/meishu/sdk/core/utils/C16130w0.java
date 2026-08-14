package com.meishu.sdk.core.utils;

import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.lang.ref.SoftReference;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.w0 */
/* JADX INFO: compiled from: RequestUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16130w0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SoftReference f60339a;

    public C16130w0(SoftReference softReference) {
        this.f60339a = softReference;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            Context context = (Context) this.f60339a.get();
            if (C16135y0.f60358f == null) {
                try {
                    C16135y0.f60358f = context.getResources().getDisplayMetrics();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            String str = C16135y0.f60353a;
            C16135y0.f60346E = C16135y0.m72014e((Context) this.f60339a.get());
            C16135y0.f60347F = C16135y0.m72024j((Context) this.f60339a.get());
            try {
                if (TextUtils.isEmpty(C16135y0.f60372t) && !C16135y0.m72035o()) {
                    DecimalFormat decimalFormat = new DecimalFormat("0.00");
                    if (AdSdk.getContext().getExternalFilesDir(null) != null) {
                        C16135y0.f60372t = decimalFormat.format(r1.getUsableSpace() / 1048576);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            C16135y0.m72015e();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
