package com.byazt.p724vo;

import com.byazt.p649se.AbstractC9905t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.vo.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 16})
public class C10347vf extends AbstractC9905t {

    /* JADX INFO: renamed from: vf */
    public AbstractC10288t f46990vf;

    public C10347vf(AbstractC10288t abstractC10288t) {
        this.f46990vf = abstractC10288t;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getAppName() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getAppName();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getAppVersion() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getVersionName();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getDeveloperName() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getAuthorName();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getPrivacyUrl() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getPrivacyAgreement();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public Map<String, String> getPermissionsMap() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getPermissionsMap();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getPermissionUrl() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getPermissionsUrl();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getFunctionDescUrl() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getFunctionDescUrl();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getRegUrl() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getRegUrl();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9905t
    public String getRegNumber() {
        AbstractC10288t abstractC10288t = this.f46990vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getRegNumber();
        }
        return null;
    }
}
