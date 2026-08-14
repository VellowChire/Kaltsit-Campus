package com.byazt.p446is;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p265ar.C7040fo;
import com.byazt.p265ar.C7043mj;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p762xc.C10653ju;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.byazt.is.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8408g {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC8415mj m38497vf(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj, C7040fo c7040fo, C10653ju c10653ju) {
        String strM27158m;
        String strM52017ww;
        String str = null;
        if (context == null || dynamicBaseWidget == null || c7043mj == null) {
            return null;
        }
        strM27158m = c7043mj.m27158m();
        strM52017ww = c10653ju.m52017ww();
        strM27158m.hashCode();
        switch (strM27158m) {
            case "0":
                return new C8410i(context, dynamicBaseWidget, c7043mj);
            case "1":
                return new C8417t(context, dynamicBaseWidget, c7043mj);
            case "2":
                return new C8404a(context, dynamicBaseWidget, c7043mj);
            case "5":
                if (c7043mj.m27128bp() == 1) {
                    return new C8405cz(context, dynamicBaseWidget, c7043mj, c7043mj.m27189xp());
                }
                return new C8416qa(context, dynamicBaseWidget, c7043mj);
            case "6":
            case "11":
                return new C8412ju(context, dynamicBaseWidget, c7043mj);
            case "7":
            case "14":
                return new C8422z(context, dynamicBaseWidget, c7043mj);
            case "8":
                return new C8413l(context, dynamicBaseWidget, c7043mj);
            case "9":
            case "16":
                return new C8409h(context, dynamicBaseWidget, c7043mj, strM27158m, c7040fo, c10653ju.m51998g(), c10653ju.m52019yz());
            case "10":
                return new C8406dt(context, dynamicBaseWidget, c7043mj);
            case "12":
                return new C8416qa(context, dynamicBaseWidget, c7043mj);
            case "13":
                return new C8405cz(context, dynamicBaseWidget, c7043mj);
            case "17":
            case "18":
                return new C8418tn(context, dynamicBaseWidget, c7043mj, strM27158m, c7040fo, c10653ju.m51998g(), c10653ju.m52019yz());
            case "20":
                if (C8046dt.m36050vf()) {
                    return new C8407fo(context, dynamicBaseWidget, c7043mj, strM52017ww + "static/lotties/glass-swipe/glass-swipe.json", "20");
                }
                if (!TextUtils.isEmpty(strM52017ww)) {
                    str = strM52017ww + "brush_mask.json";
                }
                return new C8407fo(context, dynamicBaseWidget, c7043mj, str, "20");
            case "22":
                if (C8046dt.m36050vf()) {
                    return new C8407fo(context, dynamicBaseWidget, c7043mj, strM52017ww + "static/lotties/202327swiper-up-star/index.json", AgooConstants.REPORT_ENCRYPT_FAIL);
                }
                return new C8411jq(context, dynamicBaseWidget, c7043mj);
            case "23":
                if (!C8046dt.m36050vf()) {
                    return null;
                }
                return new C8407fo(context, dynamicBaseWidget, c7043mj, strM52017ww + "static/lotties/202327swiper-up-star/click.json", AgooConstants.REPORT_DUPLICATE_FAIL);
            case "24":
                if (C8046dt.m36050vf()) {
                    return new C8419vf(context, dynamicBaseWidget, c7043mj);
                }
                if (!TextUtils.isEmpty(strM52017ww)) {
                    str = strM52017ww + "swiper_up_star.json";
                }
                return new C8407fo(context, dynamicBaseWidget, c7043mj, str, AgooConstants.REPORT_NOT_ENCRYPT);
            case "25":
                if (!C8046dt.m36050vf()) {
                    return null;
                }
                return new C8407fo(context, dynamicBaseWidget, c7043mj, strM52017ww + "static/lotties/gesture-slide.json", "25");
            case "29":
                return new C8420w(context, dynamicBaseWidget, c7043mj, c7040fo, c10653ju.m51998g(), c10653ju.m52019yz());
            default:
                return null;
        }
    }
}
