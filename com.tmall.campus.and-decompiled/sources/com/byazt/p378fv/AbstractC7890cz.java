package com.byazt.p378fv;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.fv.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public abstract class AbstractC7890cz implements Closeable {
    /* JADX INFO: renamed from: a */
    public abstract String mo34895a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    /* JADX INFO: renamed from: dt */
    public abstract byte[] mo34896dt();

    /* JADX INFO: renamed from: i */
    public abstract C7892fo mo34897i();

    /* JADX INFO: renamed from: t */
    public abstract InputStream mo34898t();

    /* JADX INFO: renamed from: vf */
    public abstract long mo34899vf();
}
