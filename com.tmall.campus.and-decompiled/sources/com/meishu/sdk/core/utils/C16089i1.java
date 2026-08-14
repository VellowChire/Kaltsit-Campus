package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.safe.C16038n;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.IOException;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.i1 */
/* JADX INFO: compiled from: SplashLoadImageUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16089i1 extends C16038n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16095k1 f60208a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.i1$a */
    /* JADX INFO: compiled from: SplashLoadImageUtil.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            C16095k1.m71924a(C16089i1.this.f60208a, new IOException("timer timeout"));
        }
    }

    public C16089i1(C16095k1 c16095k1) {
        this.f60208a = c16095k1;
    }

    @Override // com.meishu.sdk.core.safe.C16038n
    /* JADX INFO: renamed from: a */
    public void mo71784a() {
        cancel();
        SdkHandler.getInstance().runOnUiThread(new a());
    }
}
