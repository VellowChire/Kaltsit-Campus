package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C11166y implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public long f51220a;

    /* JADX INFO: renamed from: dt */
    public Map<String, Object> f51221dt;

    /* JADX INFO: renamed from: t */
    public int f51222t;

    /* JADX INFO: renamed from: vf */
    public long f51223vf;

    /* JADX INFO: renamed from: vf */
    public void m54811vf(int i) {
        this.f51222t = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m54812vf(long j) {
        this.f51223vf = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54810a(long j) {
        this.f51220a = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54813vf(Map<String, Object> map) {
        this.f51221dt = map;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Map<String, Object> map = this.f51221dt;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }
        try {
            jSONObject.put("buffers_time", this.f51223vf);
            jSONObject.put("total_duration", this.f51220a);
            jSONObject.put("vbtt_skip_type", this.f51222t);
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }
}
