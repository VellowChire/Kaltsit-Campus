package com.byazt.p356et;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.et.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 581, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7704y<K, T> extends LinkedHashMap<K, T> {

    /* JADX INFO: renamed from: vf */
    public int f32852vf;

    public C7704y() {
        this(4, 4);
    }

    public C7704y(int i, int i2) {
        this(i, i2, true);
    }

    public C7704y(int i, int i2, boolean z) {
        super(i, 0.75f, z);
        m33571vf(i2);
    }

    /* JADX INFO: renamed from: vf */
    public void m33571vf(int i) {
        this.f32852vf = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, T> entry) {
        return size() > this.f32852vf;
    }
}
