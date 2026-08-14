package com.byazt.p429ia;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.ia.e */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public final class C8215e {

    /* JADX INFO: renamed from: vf */
    public static boolean f35882vf;

    /* JADX INFO: renamed from: vf */
    public static String m37296vf(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof C8220jq ? ((C8220jq) th).f35901vf : 0);
        sb.append(C3781i.f5608d);
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m37295vf(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        if (!f35882vf) {
            strSubstring = "";
        } else {
            strSubstring = str.substring(1, str.length() - 1);
        }
        String str2 = "{\"code\":1,\"__data\":" + str;
        if (!strSubstring.isEmpty()) {
            return str2 + SymbolExpUtil.SYMBOL_COMMA + strSubstring + C3781i.f5608d;
        }
        return str2 + C3781i.f5608d;
    }

    /* JADX INFO: renamed from: vf */
    public static String m37294vf() {
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static void m37297vf(boolean z) {
        f35882vf = z;
    }
}
