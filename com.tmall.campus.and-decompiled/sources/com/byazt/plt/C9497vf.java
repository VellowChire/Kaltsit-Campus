package com.byazt.plt;

import android.text.TextUtils;
import com.byazt.p505ln.C8806c;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.plt.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES, 16})
public final class C9497vf {
    /* JADX INFO: renamed from: vf */
    public static String m45425vf(InterfaceC9827vf interfaceC9827vf, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "ads_layer_default";
        }
        if (m45422a()) {
            str = m45423dt(interfaceC9827vf, str);
        }
        return m45426vf(str, interfaceC9827vf != null && interfaceC9827vf.isSupportMultiProcess(), interfaceC9827vf.getAppId());
    }

    /* JADX INFO: renamed from: a */
    public static String m45421a(InterfaceC9827vf interfaceC9827vf, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "ads_global_default";
        }
        if (m45422a()) {
            str = m45423dt(interfaceC9827vf, str) + "_global";
        }
        return m45426vf(str, interfaceC9827vf != null && interfaceC9827vf.isSupportMultiProcess(), interfaceC9827vf.getAppId());
    }

    /* JADX INFO: renamed from: t */
    public static String m45424t(InterfaceC9827vf interfaceC9827vf, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "ads_version_default";
        }
        if (m45422a()) {
            str = m45423dt(interfaceC9827vf, str);
        }
        return m45426vf(str, interfaceC9827vf != null && interfaceC9827vf.isSupportMultiProcess(), interfaceC9827vf.getAppId());
    }

    /* JADX INFO: renamed from: vf */
    private static String m45426vf(String str, boolean z, String str2) {
        if (z || C8806c.m40980vf(C9390c.getContext()) || !C10726dt.m52706a()) {
            return str;
        }
        return str + C8806c.m40977a(C9390c.getContext());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45422a() {
        if (m45427vf()) {
            return false;
        }
        return C10726dt.m52710vf();
    }

    /* JADX INFO: renamed from: dt */
    private static String m45423dt(InterfaceC9827vf interfaceC9827vf, String str) {
        if (interfaceC9827vf == null || TextUtils.isEmpty(interfaceC9827vf.getAppId())) {
            return str;
        }
        return interfaceC9827vf.getAppId() + "_" + str;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45427vf() {
        return C9414td.f41929dt < 7500;
    }
}
