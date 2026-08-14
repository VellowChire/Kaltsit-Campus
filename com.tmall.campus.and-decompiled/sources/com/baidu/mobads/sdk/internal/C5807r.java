package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.NativeResponse;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.r */
/* JADX INFO: loaded from: classes2.dex */
public class C5807r implements NativeResponse.CustomizeMediaPlayer {

    /* JADX INFO: renamed from: a */
    private static final String f21680a = "vstart";

    /* JADX INFO: renamed from: b */
    private static final String f21681b = "vrepeatedplay";

    /* JADX INFO: renamed from: c */
    private static final String f21682c = "vclose";

    /* JADX INFO: renamed from: d */
    private static final String f21683d = "vreadyplay";

    /* JADX INFO: renamed from: e */
    private static final String f21684e = "vplayfail";

    /* JADX INFO: renamed from: f */
    private static final String f21685f = "vmute";

    /* JADX INFO: renamed from: g */
    private static final String f21686g = "vfrozen";

    /* JADX INFO: renamed from: h */
    private static final String f21687h = "vshow";

    /* JADX INFO: renamed from: i */
    private static final String f21688i = "curTimeSec";

    /* JADX INFO: renamed from: j */
    private static final String f21689j = "startTimeSec";

    /* JADX INFO: renamed from: k */
    private static final String f21690k = "autoPlay";

    /* JADX INFO: renamed from: l */
    private static final String f21691l = "reasonValue";

    /* JADX INFO: renamed from: m */
    private final C5788dg f21692m;

    /* JADX INFO: renamed from: n */
    private final C5688a f21693n;

    /* JADX INFO: renamed from: o */
    private boolean f21694o = false;

    /* JADX INFO: renamed from: p */
    private int f21695p = 0;

    public C5807r(C5788dg c5788dg, C5688a c5688a) {
        this.f21692m = c5788dg;
        this.f21693n = c5688a;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public String getVideoUrl() {
        C5688a c5688a = this.f21693n;
        if (c5688a != null) {
            return c5688a.m17858n();
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportPlayerReady() {
        m18601a(f21683d, m18600a(0, 0, false, 0));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportVideoShow() {
        m18601a(f21687h, m18600a(0, 0, false, 7));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportVideoStart(boolean z) {
        this.f21695p = 0;
        this.f21694o = z;
        m18601a(f21680a, m18600a(0, 0, z, 0));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportVideoPause(int i, NativeResponse.VideoReason videoReason) {
        m18601a(f21682c, m18600a(this.f21695p, i, this.f21694o, videoReason.getCode()));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportVideoResume(int i) {
        this.f21695p = i;
        m18601a(f21680a, m18600a(i, i, this.f21694o, 0));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportVideoStop(int i, NativeResponse.VideoReason videoReason) {
        m18601a(f21682c, m18600a(this.f21695p, i, this.f21694o, videoReason.getCode()));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportVideoReplay() {
        this.f21695p = 0;
        m18601a(f21681b, m18600a(0, 0, this.f21694o, 0));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportPlayFrozen(int i) {
        m18601a(f21686g, m18600a(this.f21695p, i, this.f21694o, 0));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportPlayError(int i) {
        m18601a(f21684e, m18600a(this.f21695p, i, this.f21694o, 0));
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.CustomizeMediaPlayer
    public void reportVideoMuteChange(int i, boolean z) {
        m18601a(f21685f, m18600a(this.f21695p, i, this.f21694o, z ? 2 : 1));
    }

    /* JADX INFO: renamed from: a */
    private void m18601a(String str, JSONObject jSONObject) {
        C5688a c5688a;
        JSONObject jSONObjectM17839Y;
        if (this.f21692m == null || (c5688a = this.f21693n) == null || (jSONObjectM17839Y = c5688a.m17839Y()) == null) {
            return;
        }
        try {
            jSONObjectM17839Y.put("msg", "sendVideoThirdLog");
            jSONObjectM17839Y.put("trackType", str);
            jSONObjectM17839Y.put("trackInfo", jSONObject);
            this.f21692m.m18191a(jSONObjectM17839Y);
        } catch (Throwable th) {
            C5743bv.m18291a().m18309d(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m18600a(int i, int i2, boolean z, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f21689j, i / 1000);
            jSONObject.put(f21688i, i2 / 1000);
            jSONObject.put(f21690k, z);
            jSONObject.put(f21691l, i3);
        } catch (Throwable th) {
            C5743bv.m18291a().m18309d(th.getMessage());
        }
        return jSONObject;
    }
}
