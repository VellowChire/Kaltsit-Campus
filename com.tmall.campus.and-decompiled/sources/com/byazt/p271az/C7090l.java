package com.byazt.p271az;

import com.byazt.p649se.AbstractC9905t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.az.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7090l extends AbstractC9905t {

    /* JADX INFO: renamed from: vf */
    public C7119w f29370vf;

    public C7090l(C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        this.f29370vf = c7088k.mo28259jq();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getAppName() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return "";
        }
        return c7119w.m28933h();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getAppVersion() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return "";
        }
        return c7119w.m28934i();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getDeveloperName() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return "";
        }
        return c7119w.m28938mj();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getPrivacyUrl() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return "";
        }
        return c7119w.m28949y();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public Map<String, String> getPermissionsMap() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return null;
        }
        return c7119w.m28942vf();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getPermissionUrl() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return null;
        }
        return c7119w.m28924a();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getFunctionDescUrl() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return null;
        }
        return c7119w.m28931g();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getRegNumber() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return null;
        }
        return c7119w.m28929fo();
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getRegUrl() {
        C7119w c7119w = this.f29370vf;
        if (c7119w == null) {
            return null;
        }
        return c7119w.m28951z();
    }
}
