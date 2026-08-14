package com.byazt.rfk;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.rfk.y */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 89, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9747y {

    /* JADX INFO: renamed from: a */
    public Map<String, Object> f43827a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public long f43828vf;

    public C9747y(long j) {
        this.f43828vf = j;
    }

    /* JADX INFO: renamed from: vf */
    public long m46980vf() {
        return this.f43828vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m46982vf(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        this.f43827a.put(str, obj);
    }

    /* JADX INFO: renamed from: vf */
    public Object m46981vf(String str) {
        if (str == null) {
            return null;
        }
        return this.f43827a.get(str);
    }
}
