package com.byazt.p600qa;

import android.os.SystemProperties;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.qa.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9558y {

    /* JADX INFO: renamed from: vf */
    public static volatile Object f42887vf;

    /* JADX INFO: renamed from: vf */
    private Object m45832vf() {
        if (f42887vf == null) {
            synchronized (C9558y.class) {
                try {
                    if (f42887vf == null) {
                        f42887vf = Class.forName("android.os.SystemProperties").newInstance();
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                } finally {
                }
            }
        }
        return f42887vf;
    }

    /* JADX INFO: renamed from: vf */
    public String m45833vf(String str) throws IllegalArgumentException {
        try {
            return SystemProperties.get(str);
        } catch (Throwable th) {
            C9549fo.m45788vf(th);
            try {
                Object objM45832vf = m45832vf();
                return (String) objM45832vf.getClass().getMethod("get", String.class).invoke(objM45832vf, str);
            } catch (Throwable th2) {
                C9549fo.m45788vf(th2);
                return "";
            }
        }
    }
}
