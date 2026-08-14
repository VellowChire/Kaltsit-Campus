package com.byazt.p609ql;

import android.os.Build;
import androidx.annotation.NonNull;
import com.byazt.p295cb.C7321l;
import com.byazt.p360f.C7734i;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p533my.C9030i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ql.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 791, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9611g {
    /* JADX INFO: renamed from: vf */
    public static boolean m46048vf(@NonNull InterfaceC8783vf interfaceC8783vf) {
        return C7734i.m33786i() && Build.VERSION.SDK_INT < 29 && C7321l.m30806l() != null && C7321l.m30806l().mo46885vf() && C9030i.m42383vf(interfaceC8783vf).m37110a("invoke_app_form_background_switch") == 1 && interfaceC8783vf.mo40676cz();
    }
}
