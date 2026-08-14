package com.byazt.p433if;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.if.tn */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8315tn {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    /* JADX INFO: renamed from: com.byazt.if.tn$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_AVPH_DNS_PARSE})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f36640vf;

        static {
            int[] iArr = new int[EnumC8315tn.values().length];
            f36640vf = iArr;
            try {
                iArr[EnumC8315tn.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36640vf[EnumC8315tn.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36640vf[EnumC8315tn.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38040vf(int i, boolean z, int i2) {
        int i3 = AnonymousClass1.f36640vf[ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 != 2) {
            return (z && i < 28) || i2 > 4 || i <= 25;
        }
        return true;
    }
}
