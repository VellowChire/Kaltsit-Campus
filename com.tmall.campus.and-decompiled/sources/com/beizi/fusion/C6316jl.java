package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.requrl.RequestUrlModel;

/* JADX INFO: renamed from: com.beizi.fusion.jl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6316jl {

    /* JADX INFO: renamed from: a */
    private boolean f24801a;

    /* JADX INFO: renamed from: com.beizi.fusion.jl$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6316jl f24802a = new C6316jl();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m22438a(Context context, RequestUrlModel requestUrlModel) {
        try {
            if (!this.f24801a) {
                this.f24801a = true;
                if (requestUrlModel != null) {
                    String preloadAdURL = requestUrlModel.getPreloadAdURL();
                    String preloadImageUrl = requestUrlModel.getPreloadImageUrl();
                    InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(context.getApplicationContext());
                    if (!TextUtils.isEmpty(preloadAdURL)) {
                        interfaceC6251hb.mo21093b(new C6288il(context, preloadAdURL));
                    }
                    if (!TextUtils.isEmpty(preloadImageUrl)) {
                        interfaceC6251hb.mo21093b(new C6344kl(context, preloadImageUrl));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private C6316jl() {
        this.f24801a = false;
        if (b.f24802a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6316jl m22437a() {
        return b.f24802a;
    }
}
