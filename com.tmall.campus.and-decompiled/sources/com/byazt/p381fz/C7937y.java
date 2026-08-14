package com.byazt.p381fz;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.DigestException;

/* JADX INFO: renamed from: com.byazt.fz.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7937y implements InterfaceC7938z {

    /* JADX INFO: renamed from: vf */
    public final ByteBuffer f34023vf;

    public C7937y(ByteBuffer byteBuffer) {
        this.f34023vf = byteBuffer.slice();
    }

    @Override // com.byazt.p381fz.InterfaceC7938z
    /* JADX INFO: renamed from: vf */
    public long mo35134vf() {
        return this.f34023vf.capacity();
    }

    @Override // com.byazt.p381fz.InterfaceC7938z
    /* JADX INFO: renamed from: vf */
    public void mo35135vf(InterfaceC7923fo interfaceC7923fo, long j, int i) throws DigestException, IOException {
        ByteBuffer byteBufferSlice;
        synchronized (this.f34023vf) {
            this.f34023vf.position(0);
            int i2 = (int) j;
            this.f34023vf.limit(i + i2);
            this.f34023vf.position(i2);
            byteBufferSlice = this.f34023vf.slice();
        }
        interfaceC7923fo.mo35131vf(byteBufferSlice);
    }
}
