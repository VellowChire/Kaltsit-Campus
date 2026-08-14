package com.byazt.p607qj;

import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT, 16})
public final class C9606vf {
    /* JADX INFO: renamed from: vf */
    public static void m46044vf(C9397gn c9397gn, boolean z, boolean z2, boolean z3) {
        if (c9397gn == null) {
            return;
        }
        String.format("sendMessage: isVisible = %s, isResume = %s, isForemost = %s", Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z);
            jSONObject.put("adResume", z2);
            jSONObject.put("adForemost", z3);
            c9397gn.mo41240a("notifyPageVisibilityState", jSONObject);
        } catch (Exception unused) {
        }
    }
}
