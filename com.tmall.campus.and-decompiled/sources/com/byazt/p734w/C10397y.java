package com.byazt.p734w;

import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.w.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10397y implements InterfaceC10388i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10388i f47225a;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC10388i f47226vf;

    public C10397y(InterfaceC10388i interfaceC10388i, InterfaceC10388i interfaceC10388i2) {
        this.f47226vf = interfaceC10388i;
        this.f47225a = interfaceC10388i2;
    }

    @Override // com.byazt.p734w.InterfaceC10388i
    /* JADX INFO: renamed from: a */
    public void mo50635a(@NonNull C10395vf c10395vf) throws IOException {
        c10395vf.f47221a = this.f47225a;
        this.f47226vf.mo50635a(c10395vf);
    }
}
