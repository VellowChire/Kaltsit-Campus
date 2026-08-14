package com.byazt.rop;

import android.os.Handler;
import android.text.TextUtils;
import com.byazt.aze.C7132fo;
import com.byazt.p581pe.C9454y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.rop.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FIND_STREAM_INFO_PROBE_SIZE, 63})
public class C9794a extends AbstractRunnableC9796vf {
    public C9794a(Handler handler, long j, long j2) {
        super(handler, j, j2);
    }

    @Override // java.lang.Runnable
    public void run() {
        String strM33117i = C9454y.m45125vf().m33117i();
        if (TextUtils.isEmpty(strM33117i) || "0".equals(strM33117i)) {
            m47235vf(m47233t());
            C7132fo.m29144vf("[DeviceIdTask] did is null, continue check.");
        } else {
            C9454y.m45124t().m33122vf(strM33117i);
            C7132fo.m29144vf("[DeviceIdTask] did is ".concat(String.valueOf(strM33117i)));
        }
    }
}
