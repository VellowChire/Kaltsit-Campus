package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10516g extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f47998vf;

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static void m51446vf(C8213cz c8213cz, final C9397gn c9397gn) {
        c8213cz.m37275vf("newClickEvent", new AbstractC8214dt.a() { // from class: com.byazt.ws.g.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C10516g(c9397gn);
            }
        });
    }

    public C10516g(C9397gn c9397gn) {
        this.f47998vf = new WeakReference<>(c9397gn);
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn c9397gn = this.f47998vf.get();
        if (c9397gn == null) {
            m37285t();
        } else {
            c9397gn.m44627y(jSONObject);
        }
    }
}
