package com.byazt.p818zo;

import com.baidu.mobads.sdk.internal.C5781d;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C11167z extends AbstractC11164vf {

    /* JADX INFO: renamed from: a */
    public long f51224a;

    /* JADX INFO: renamed from: dt */
    public int f51225dt;

    /* JADX INFO: renamed from: i */
    public String f51226i;

    /* JADX INFO: renamed from: t */
    public long f51227t;

    /* JADX INFO: renamed from: vf */
    public String f51228vf;

    /* JADX INFO: renamed from: w */
    public String f51229w;

    /* JADX INFO: renamed from: vf */
    public void m54819vf(String str) {
        this.f51228vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m54818vf(long j) {
        this.f51224a = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54814a(long j) {
        this.f51227t = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54817vf(int i) {
        this.f51225dt = i;
    }

    /* JADX INFO: renamed from: a */
    public void m54815a(String str) {
        this.f51226i = str;
    }

    /* JADX INFO: renamed from: t */
    public void m54816t(String str) {
        this.f51229w = str;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f51228vf);
            jSONObject.put("preload_size", this.f51224a);
            jSONObject.put(C5781d.f21545b, this.f51227t);
            jSONObject.put("error_code", this.f51225dt);
            jSONObject.put("error_message", this.f51226i);
            jSONObject.put("error_message_server", this.f51229w);
            m54807vf(jSONObject);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
