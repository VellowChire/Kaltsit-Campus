package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.kw.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public abstract class AbstractC8750y implements InterfaceC8747tn {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8747tn f38821vf;

    public AbstractC8750y(InterfaceC8747tn interfaceC8747tn) {
        if (interfaceC8747tn == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f38821vf = interfaceC8747tn;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8747tn m40652a() {
        return this.f38821vf;
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public long mo35050vf(C8746t c8746t, long j) throws IOException {
        return this.f38821vf.mo35050vf(c8746t, j);
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public C8732c mo35051vf() {
        return this.f38821vf.mo35051vf();
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f38821vf.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f38821vf.toString() + ")";
    }
}
