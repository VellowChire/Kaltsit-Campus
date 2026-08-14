package com.byazt.p382g;

import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8759w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.g.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 120})
public class C7944mj {
    /* JADX INFO: renamed from: vf */
    public static void m35281vf(String str, long j) {
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        if (c8755iM40715i.m40678e()) {
            return;
        }
        c8755iM40715i.f38852t.setRefer(str);
        C8962vf.m41961vf().m41968a("lp_app_dialog_click", c8755iM40715i);
    }

    /* JADX INFO: renamed from: a */
    public static void m35278a(String str, long j) {
        m35283vf(str, null, j);
    }

    /* JADX INFO: renamed from: vf */
    public static void m35283vf(String str, JSONObject jSONObject, long j) {
        C8962vf.m41961vf().m41969a(str, jSONObject, C8759w.m40707vf().m40715i(j));
    }

    /* JADX INFO: renamed from: vf */
    public static void m35282vf(String str, C8755i c8755i) {
        C8962vf.m41961vf().m41968a(str, c8755i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m35280vf(int i, C8755i c8755i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("error_code", Integer.valueOf(i));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41969a("lp_compliance_error", jSONObject, c8755i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m35279vf(int i, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("error_code", Integer.valueOf(i));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41969a("lp_compliance_error", jSONObject, C8759w.m40707vf().m40715i(j));
    }
}
