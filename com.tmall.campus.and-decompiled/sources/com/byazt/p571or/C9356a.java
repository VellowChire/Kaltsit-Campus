package com.byazt.p571or;

import com.byazt.p323dg.C7504t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10789jq;
import com.byazt.p772xn.InterfaceC10791l;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.byazt.or.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_PROBESIZE, 63})
public class C9356a {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC10789jq m44231vf() {
        return new InterfaceC10789jq() { // from class: com.byazt.or.a.1

            /* JADX INFO: renamed from: vf */
            public WeakHashMap<String, String> f41506vf = new WeakHashMap<>();

            @Override // com.byazt.p772xn.InterfaceC10789jq
            /* JADX INFO: renamed from: vf */
            public String mo44234vf(InterfaceC10791l interfaceC10791l) {
                return m44232vf(interfaceC10791l.getUrl() + "#width=" + interfaceC10791l.getWidth() + "#height=" + interfaceC10791l.getHeight() + "#scaletype=" + interfaceC10791l.getScaleType() + "#bitmapConfig=" + interfaceC10791l.getBitmapConfig());
            }

            @Override // com.byazt.p772xn.InterfaceC10789jq
            /* JADX INFO: renamed from: a */
            public String mo44233a(InterfaceC10791l interfaceC10791l) {
                return m44232vf(interfaceC10791l.getUrl());
            }

            /* JADX INFO: renamed from: vf */
            private String m44232vf(String str) {
                String str2 = this.f41506vf.get(str);
                if (str2 != null) {
                    return str2;
                }
                String strM32100vf = C7504t.m32100vf(str);
                this.f41506vf.put(str, strM32100vf);
                return strM32100vf;
            }
        };
    }
}
