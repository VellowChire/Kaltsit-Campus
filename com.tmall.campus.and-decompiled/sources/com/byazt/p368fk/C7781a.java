package com.byazt.p368fk;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: com.byazt.fk.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THREAD_PRIORITY, 63})
public class C7781a implements InterfaceC7787w {
    @Override // com.byazt.p368fk.InterfaceC7787w
    /* JADX INFO: renamed from: vf */
    public InterfaceC7782dt mo34288vf(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C7786vf(httpURLConnection);
    }
}
