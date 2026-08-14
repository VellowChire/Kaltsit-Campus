package com.byazt.p481ki;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.ki.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8628z {

    /* JADX INFO: renamed from: vf */
    public static final HashMap<String, C8622l> f38260vf = new HashMap<>();

    /* JADX INFO: renamed from: vf */
    public static void m39984vf(C7088k c7088k) {
        InterfaceC8624t interfaceC8624t = (InterfaceC8624t) C9619dt.getService("pitaya");
        if (interfaceC8624t != null && interfaceC8624t.isPitayaInitSuccess() && interfaceC8624t.isPitayaEnvAvailable() && C8618fo.m39940a() && c7088k != null && c7088k.m28208fy() != null) {
            String strMo28151cp = c7088k.mo28151cp();
            String strMo28335p = c7088k.mo28335p();
            String strMo28810dt = c7088k.m28208fy().mo28810dt();
            if (TextUtils.isEmpty(strMo28810dt)) {
                return;
            }
            C8622l c8622l = new C8622l();
            c8622l.m39964vf(1);
            c8622l.m39965vf(strMo28151cp);
            c8622l.m39963a(strMo28335p);
            f38260vf.put(strMo28810dt, c8622l);
        }
    }
}
