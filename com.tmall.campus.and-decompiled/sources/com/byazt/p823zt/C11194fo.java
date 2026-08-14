package com.byazt.p823zt;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;

/* JADX INFO: renamed from: com.byazt.zt.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 88})
public class C11194fo {
    /* JADX INFO: renamed from: vf */
    public static vf m54931vf(String str) {
        vf vfVar = vf.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        vfVar = vf.CSS;
                    } else if (path.endsWith(".js")) {
                        vfVar = vf.JS;
                    } else if (!path.endsWith(PictureMimeType.JPG) && !path.endsWith(".gif") && !path.endsWith(PictureMimeType.PNG) && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(PictureMimeType.BMP) && !path.endsWith(".ico") && path.endsWith(".html")) {
                        vfVar = vf.HTML;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return vfVar;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54930a(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }

    /* JADX INFO: renamed from: com.byazt.zt.fo$vf */
    public enum vf {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE(SelectMimeType.SYSTEM_IMAGE);


        /* JADX INFO: renamed from: i */
        public String f51310i;

        vf(String str) {
            this.f51310i = str;
        }

        public String getType() {
            return this.f51310i;
        }
    }
}
