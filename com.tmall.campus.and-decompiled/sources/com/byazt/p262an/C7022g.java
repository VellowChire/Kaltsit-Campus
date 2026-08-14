package com.byazt.p262an;

import com.byazt.p430ib.C8260tn;
import com.byazt.p430ib.C8263ww;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.net.Proxy;

/* JADX INFO: renamed from: com.byazt.an.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public final class C7022g {
    /* JADX INFO: renamed from: vf */
    public static String m26993vf(C8263ww c8263ww, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(c8263ww.m37656a());
        sb.append(' ');
        if (m26991a(c8263ww, type)) {
            sb.append(c8263ww.m37661vf());
        } else {
            sb.append(m26992vf(c8263ww.m37661vf()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m26991a(C8263ww c8263ww, Proxy.Type type) {
        return !c8263ww.m37664y() && type == Proxy.Type.HTTP;
    }

    /* JADX INFO: renamed from: vf */
    public static String m26992vf(C8260tn c8260tn) {
        String strM37610g = c8260tn.m37610g();
        try {
            String strM37621z = c8260tn.m37621z();
            if (strM37621z != null) {
                return strM37610g + '?' + strM37621z;
            }
        } catch (OutOfMemoryError unused) {
        }
        return strM37610g;
    }
}
