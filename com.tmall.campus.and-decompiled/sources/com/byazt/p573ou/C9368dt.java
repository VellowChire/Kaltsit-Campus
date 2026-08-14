package com.byazt.p573ou;

import android.content.Context;
import com.byazt.p644rz.C9858mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.byazt.ou.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_STREAM_SESSION_ID, 71})
public class C9368dt {
    /* JADX INFO: renamed from: vf */
    public static void m44276vf(Context context, int i, String str, int i2) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i == 1) {
                linkedHashMap.put(m44274vf(i2), str);
            }
            C9370t.m44279a("MultiProcessFileUtils", "saveData = ".concat(String.valueOf(str)));
            if (C9858mj.m47384vf().m47385vf(i2).m47371dt() != null) {
                C9858mj.m47384vf().m47385vf(i2).m47371dt().mo42511vf(context, linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m44275vf(Context context, int i, int i2) {
        String strMo42510vf;
        if (i != 1) {
            strMo42510vf = "";
        } else {
            try {
                if (C9858mj.m47384vf().m47385vf(i2).m47371dt() != null) {
                    strMo42510vf = C9858mj.m47384vf().m47385vf(i2).m47371dt().mo42510vf(context, m44274vf(i2), "");
                }
            } catch (Exception unused) {
            }
        }
        if (!(strMo42510vf instanceof String)) {
            return "";
        }
        return String.valueOf(strMo42510vf);
    }

    /* JADX INFO: renamed from: vf */
    private static String m44274vf(int i) {
        return "tnc_config".concat(String.valueOf(i));
    }
}
