package com.byazt.p600qa;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.qa.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9550g {

    /* JADX INFO: renamed from: vf */
    public static final C9558y f42879vf = new C9558y();

    /* JADX INFO: renamed from: a */
    public static final Map<String, String> f42878a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static String m45789vf(String str) throws IllegalArgumentException {
        Map<String, String> map = f42878a;
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String strM45833vf = f42879vf.m45833vf(str);
        if (strM45833vf != null) {
            map.put(str, strM45833vf);
        }
        return strM45833vf;
    }
}
