package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C11155g implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public long f51176a;

    /* JADX INFO: renamed from: dt */
    public int f51177dt;

    /* JADX INFO: renamed from: t */
    public int f51178t;

    /* JADX INFO: renamed from: vf */
    public long f51179vf;

    /* JADX INFO: renamed from: vf */
    public void m54769vf(long j) {
        this.f51179vf = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54768vf(int i) {
        this.f51177dt = i;
    }

    /* JADX INFO: renamed from: a */
    public void m54767a(long j) {
        this.f51176a = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54766a(int i) {
        this.f51178t = i;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.f51179vf);
            jSONObject.put("video_cache_size", this.f51176a);
            jSONObject.put("is_auto_play", this.f51178t);
            jSONObject.put("is_supplement_replay", this.f51177dt);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
