package com.byazt.p763xd;

import com.byazt.ezw.C7730t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9413t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xd.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10666g {

    /* JADX INFO: renamed from: a */
    public static C9413t f48622a;

    /* JADX INFO: renamed from: t */
    public static PluginValueSet f48623t;

    /* JADX INFO: renamed from: vf */
    public static final AtomicInteger f48624vf = new AtomicInteger(C9151a.m42942a(C9390c.getContext(), "sync_switch", 0).getInt("status", 1));

    /* JADX INFO: renamed from: vf */
    public static boolean m52113vf() {
        return f48624vf.get() == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static void m52112vf(int i) {
        C9413t c9413t;
        if (i == 1 || i == 2) {
            C9151a.m42942a(C9390c.getContext(), "sync_switch", 0).edit().putInt("status", i).apply();
            AtomicInteger atomicInteger = f48624vf;
            int i2 = atomicInteger.get();
            atomicInteger.set(i);
            if (i2 != 2 || i != 1 || (c9413t = f48622a) == null || c9413t.isInitSuccess()) {
                return;
            }
            try {
                f48622a.init(C9390c.getContext(), f48623t, new C7730t((Function) f48623t.objectValue(15, Function.class)));
                f48622a = null;
                f48623t = null;
            } catch (Throwable th) {
                C8826qa.m41128t("SdkSwitch", "init sdk error", th);
            }
        }
    }
}
