package com.byazt.p752ws;

import com.byazt.bfq.InterfaceC7192dt;
import com.byazt.p271az.C7088k;
import com.byazt.p411hi.C8129a;
import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10546y extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C7088k f48049a;

    /* JADX INFO: renamed from: t */
    public InterfaceC7192dt f48050t;

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f48051vf;

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static void m51493vf(C8213cz c8213cz, final C9397gn c9397gn, final C7088k c7088k) {
        c8213cz.m37275vf("getNetworkData", new AbstractC8214dt.a() { // from class: com.byazt.ws.y.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C10546y(c9397gn, c7088k);
            }
        });
    }

    public C10546y(C9397gn c9397gn, C7088k c7088k) {
        this.f48051vf = new WeakReference<>(c9397gn);
        this.f48049a = c7088k;
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn c9397gn = this.f48051vf.get();
        if (c9397gn == null) {
            m37285t();
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.f48050t = new InterfaceC7192dt() { // from class: com.byazt.ws.y.2
            @Override // com.byazt.bfq.InterfaceC7192dt
            /* JADX INFO: renamed from: vf */
            public void mo29481vf(boolean z, List<C7088k> list, boolean z2) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (!z) {
                        C10546y.this.m37286vf(jSONObject2);
                    } else {
                        jSONObject2.put("creatives", C9397gn.m44507vf(list));
                        jSONObject2.put("is_cache", z2);
                        if (z2) {
                            jSONObject2.put("prefetch_opt_time", jCurrentTimeMillis - C8129a.m36552vf().m36559t(C10546y.this.f48049a));
                        }
                        C10546y.this.m37286vf(jSONObject2);
                    }
                    C9420y.m44864qa().m44877bp();
                } catch (Throwable th) {
                    C8826qa.m41128t("DoGetAdsFromNetwork", "onAdLoaded error", th);
                }
            }
        };
        if (jSONObject != null && jSONObject.optBoolean("is_first_request", false) && C8129a.m36552vf().m36561vf(this.f48049a, this.f48050t)) {
            return;
        }
        c9397gn.m44616vf(jSONObject, this.f48050t);
    }
}
