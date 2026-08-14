package com.byazt.p818zo;

import com.byazt.p427hz.C8196w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C11159l extends AbstractC11164vf {

    /* JADX INFO: renamed from: a */
    public long f51192a;

    /* JADX INFO: renamed from: vf */
    public String f51193vf;

    public C11159l(String str, long j) {
        this.f51193vf = str;
        this.f51192a = j;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f51193vf);
            jSONObject.put("preload_size", this.f51192a);
            C8196w c8196wM54805vf = m54805vf();
            if (c8196wM54805vf != null) {
                jSONObject.put("run_task_mills", c8196wM54805vf.getPassThroughJson().optLong("run_task_mills"));
            }
            m54807vf(jSONObject);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
