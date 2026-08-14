package com.byazt.vwf;

import com.byazt.p423hv.C8169t;
import com.byazt.p423hv.C8170vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p765xf.InterfaceC10700mj;
import com.byazt.p765xf.InterfaceC10703w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vwf.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, 63})
public class C10376a implements InterfaceC10703w {

    /* JADX INFO: renamed from: a */
    public InterfaceC10700mj f47115a;

    /* JADX INFO: renamed from: vf */
    public final C8170vf f47116vf;

    public C10376a(C8170vf c8170vf) {
        this.f47116vf = c8170vf;
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public String getPublisherDid() {
        return this.f47116vf.m37007vf();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean isOpenAdnTest() {
        return this.f47116vf.m37000a();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public InterfaceC10700mj getMediationConfigUserInfoForSegment() {
        if (this.f47115a == null) {
            C8169t c8169tM37006t = this.f47116vf.m37006t();
            if (c8169tM37006t == null) {
                return null;
            }
            this.f47115a = new C10378t(c8169tM37006t);
        }
        return this.f47115a;
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public Map<String, Object> getLocalExtra() {
        return this.f47116vf.m37001dt();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean getHttps() {
        return this.f47116vf.m37004i();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public JSONObject getCustomLocalConfig() {
        return this.f47116vf.m37008w();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public String getOpensdkVer() {
        return this.f47116vf.m37005mj();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean isWxInstalled() {
        return this.f47116vf.m37009y();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean isSupportH265() {
        return this.f47116vf.m37003g();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean isSupportSplashZoomout() {
        return this.f47116vf.m37002fo();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public String wxAppId() {
        return this.f47116vf.m37010z();
    }
}
