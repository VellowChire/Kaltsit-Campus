package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8342l implements InterfaceC8344m<Float> {

    /* JADX INFO: renamed from: vf */
    public static final C8342l f36807vf = new C8342l();

    private C8342l() {
    }

    @Override // com.byazt.p436ii.InterfaceC8344m
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public Float mo38245a(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(C8358tn.m38298a(jsonReader) * f);
    }
}
