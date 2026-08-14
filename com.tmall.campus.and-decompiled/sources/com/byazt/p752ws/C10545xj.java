package com.byazt.p752ws;

import android.os.Handler;
import android.os.Looper;
import com.byazt.bfq.InterfaceC7197w;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.xj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 1282})
public class C10545xj extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C7088k f48041a;

    /* JADX INFO: renamed from: dt */
    public long f48042dt;

    /* JADX INFO: renamed from: t */
    public InterfaceC7197w f48043t;

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f48044vf;

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static void m51489vf(C8213cz c8213cz, final C9397gn c9397gn, final C7088k c7088k) {
        c8213cz.m37275vf("requestVideoDelayCallback", new AbstractC8214dt.a() { // from class: com.byazt.ws.xj.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C10545xj(c9397gn, c7088k);
            }
        });
    }

    public C10545xj(C9397gn c9397gn, C7088k c7088k) {
        this.f48044vf = new WeakReference<>(c9397gn);
        this.f48041a = c7088k;
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn c9397gn = this.f48044vf.get();
        if (c9397gn == null || jSONObject == null) {
            m37285t();
            return;
        }
        this.f48043t = new InterfaceC7197w() { // from class: com.byazt.ws.xj.2
            @Override // com.byazt.bfq.InterfaceC7197w
            /* JADX INFO: renamed from: vf */
            public void mo29490vf() {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byazt.ws.xj.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C10545xj.this.m37286vf(new JSONObject());
                        } catch (Exception e) {
                            C8826qa.m41125dt("requestVideoDelay", e.getMessage());
                        }
                    }
                }, C10545xj.this.f48042dt);
            }
        };
        int iOptInt = jSONObject.optInt("delay", -1);
        if (iOptInt < 0) {
            return;
        }
        this.f48042dt = iOptInt;
        if (c9397gn.m44569t() != null && c9397gn.m44569t().mo40367K_()) {
            this.f48043t.mo29490vf();
        } else {
            c9397gn.m44609vf(this.f48043t);
        }
    }
}
