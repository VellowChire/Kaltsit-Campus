package com.byazt.p817zn;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.zn.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C11148y {
    /* JADX INFO: renamed from: vf */
    public static List<ResolveInfo> m54693vf(Intent intent, int i) {
        return C9390c.getContext().getPackageManager().queryIntentActivities(intent, i);
    }
}
