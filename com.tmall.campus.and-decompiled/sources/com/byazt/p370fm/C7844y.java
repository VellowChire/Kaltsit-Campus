package com.byazt.p370fm;

import com.byazt.p575oy.C9397gn;
import com.byazt.p584ph.C9475mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fm.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7844y {
    /* JADX INFO: renamed from: vf */
    public static void m34651vf(NativeExpressView nativeExpressView) {
        if (nativeExpressView == null) {
            return;
        }
        C9397gn jsObject = nativeExpressView.getJsObject();
        if (jsObject != null) {
            jsObject.mo41240a("notifyAdClicked", (JSONObject) null);
        }
        C9475mj uGenV3Render = nativeExpressView.getUGenV3Render();
        if (uGenV3Render != null) {
            uGenV3Render.m45311vf("notifyAdClicked", (Map<String, String>) null);
        }
    }
}
