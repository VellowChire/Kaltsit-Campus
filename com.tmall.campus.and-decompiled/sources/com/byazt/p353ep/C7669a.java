package com.byazt.p353ep;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xjb.C10735vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ep.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_TIMEOUT, 63})
public class C7669a {

    /* JADX INFO: renamed from: a */
    public static boolean f32710a;

    /* JADX INFO: renamed from: vf */
    public static boolean f32711vf;

    /* JADX INFO: renamed from: vf */
    public static void m33292vf(String str) {
        if (!f32710a) {
            C10726dt.m52709vf(str, "sp_multi_info").put("is_support_multi_process", true);
        }
        f32711vf = true;
        f32710a = true;
    }

    /* JADX INFO: renamed from: a */
    public static void m33291a(String str) {
        if (f32710a) {
            C10726dt.m52709vf(str, "sp_multi_info").put("is_support_multi_process", false);
        }
        f32711vf = false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33293vf() {
        if (!f32710a) {
            f32711vf = C10726dt.m52709vf(C10735vf.m52726dt(), "sp_multi_info").get("is_support_multi_process", false);
            f32710a = true;
        }
        return f32711vf;
    }
}
