package com.byazt.vwf;

import com.byazt.p364fe.C7763dt;
import com.byazt.p364fe.C7764t;
import com.byazt.p423hv.C8168a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p765xf.InterfaceC10696dt;
import com.byazt.p765xf.InterfaceC10697fo;
import com.byazt.p765xf.InterfaceC10702vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.vwf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, 16})
public class C10379vf implements InterfaceC10702vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC10696dt f47119a;

    /* JADX INFO: renamed from: t */
    public InterfaceC10697fo f47120t;

    /* JADX INFO: renamed from: vf */
    public final C7763dt f47121vf;

    public C10379vf(C7763dt c7763dt) {
        this.f47121vf = c7763dt;
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseLocation() {
        return this.f47121vf.isCanUseLocation();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public InterfaceC10696dt getTTLocation() {
        if (this.f47119a == null) {
            final C7764t tTLocation = this.f47121vf.getTTLocation();
            if (tTLocation == null) {
                return null;
            }
            this.f47119a = new InterfaceC10696dt() { // from class: com.byazt.vwf.vf.1
                @Override // com.byazt.p765xf.InterfaceC10696dt
                public double getLatitude() {
                    return tTLocation.m34160vf();
                }

                @Override // com.byazt.p765xf.InterfaceC10696dt
                public double getLongitude() {
                    return tTLocation.m34159a();
                }
            };
        }
        return this.f47119a;
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean alist() {
        return this.f47121vf.alist();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUsePhoneState() {
        return this.f47121vf.isCanUsePhoneState();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public String getDevImei() {
        return this.f47121vf.getDevImei();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseWifiState() {
        return this.f47121vf.isCanUseWifiState();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public String getMacAddress() {
        return this.f47121vf.getMacAddress();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseWriteExternal() {
        return this.f47121vf.isCanUseWriteExternal();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public String getDevOaid() {
        return this.f47121vf.getDevOaid();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseAndroidId() {
        return this.f47121vf.isCanUseAndroidId();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public InterfaceC10697fo getMediationPrivacyConfig() {
        if (this.f47120t == null) {
            C8168a mediationPrivacyConfig = this.f47121vf.getMediationPrivacyConfig();
            if (mediationPrivacyConfig == null) {
                return null;
            }
            this.f47120t = new C10377dt(mediationPrivacyConfig);
        }
        return this.f47120t;
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public String getAndroidId() {
        return this.f47121vf.getAndroidId();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUsePermissionRecordAudio() {
        return this.f47121vf.isCanUsePermissionRecordAudio();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public Map<String, Object> userPrivacyConfig() {
        return this.f47121vf.userPrivacyConfig();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseMessage() {
        return this.f47121vf.isCanUseMessage();
    }
}
