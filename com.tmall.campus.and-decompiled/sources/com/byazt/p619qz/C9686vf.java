package com.byazt.p619qz;

import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1365, 16})
public class C9686vf extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f43415vf;

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static void m46235vf(C8213cz c8213cz, final C9397gn c9397gn) {
        c8213cz.m37275vf("interstitial_webview_close", new AbstractC8214dt.a() { // from class: com.byazt.qz.vf.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C9686vf(c9397gn);
            }
        });
    }

    public C9686vf(C9397gn c9397gn) {
        this.f43415vf = new WeakReference<>(c9397gn);
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9420y.m44864qa().m44877bp();
        C8826qa.m41125dt("DoInterstitialWebViewCloseMethod", "DoInterstitialWebViewCloseMethod invoke ");
        C9397gn c9397gn = this.f43415vf.get();
        if (c9397gn == null) {
            C8826qa.m41125dt("DoInterstitialWebViewCloseMethod", "invoke error");
            m37285t();
        } else {
            c9397gn.m44527cz();
        }
    }
}
