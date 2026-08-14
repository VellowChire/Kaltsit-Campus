package com.byazt.ogx;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ogx.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, 15})
public class C9286t {
    /* JADX INFO: renamed from: vf */
    public static String m43880vf(Uri uri, String str) {
        if (uri != null && uri.isHierarchical() && str != null) {
            return uri.getQueryParameter(str);
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static Uri m43879vf(Uri uri, Map<String, String> map) {
        if (uri != null && map != null && map.size() > 0) {
            try {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        builderBuildUpon.appendQueryParameter(str, map.get(str));
                    }
                }
                return builderBuildUpon.build();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return uri;
    }
}
