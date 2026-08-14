package com.byazt.p728vu;

import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.vu.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILE_FORMAT, 71})
public class C10364dt {

    /* JADX INFO: renamed from: vf */
    public static String f47059vf = "com.bytedance.openadsdk";

    /* JADX INFO: renamed from: a */
    public static String f47058a = "content://" + f47059vf + ".TTMultiProvider";

    /* JADX INFO: renamed from: vf */
    public static String m50612vf(InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i.getContext() != null) {
            f47059vf = interfaceC7877i.getContext().getPackageName();
            f47058a = "content://" + f47059vf + ".TTMultiProvider";
        }
        return f47058a;
    }
}
