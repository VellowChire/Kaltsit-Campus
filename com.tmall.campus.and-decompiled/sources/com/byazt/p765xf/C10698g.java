package com.byazt.p765xf;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xf.g */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1773, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10698g implements InterfaceC10703w, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10703w f48996a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f48997vf;

    public C10698g(InterfaceC10703w interfaceC10703w) {
        this.f48996a = interfaceC10703w;
    }

    public C10698g(Function function) {
        this.f48997vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (((Integer) ((SparseArray) obj).get(0)).intValue()) {
            case 1:
                return this.f48996a.getPublisherDid();
            case 2:
                return Boolean.valueOf(this.f48996a.isOpenAdnTest());
            case 3:
                InterfaceC10700mj mediationConfigUserInfoForSegment = this.f48996a.getMediationConfigUserInfoForSegment();
                return mediationConfigUserInfoForSegment != null ? new C10704y(mediationConfigUserInfoForSegment) : mediationConfigUserInfoForSegment;
            case 4:
                return this.f48996a.getLocalExtra();
            case 5:
                return Boolean.valueOf(this.f48996a.getHttps());
            case 6:
                return this.f48996a.getCustomLocalConfig();
            case 7:
                return this.f48996a.getOpensdkVer();
            case 8:
                return Boolean.valueOf(this.f48996a.isWxInstalled());
            case 9:
                return Boolean.valueOf(this.f48996a.isSupportH265());
            case 10:
                return Boolean.valueOf(this.f48996a.isSupportSplashZoomout());
            case 11:
                return this.f48996a.wxAppId();
            default:
                return null;
        }
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public JSONObject getCustomLocalConfig() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return (JSONObject) this.f48997vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean getHttps() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return ((Boolean) this.f48997vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public Map getLocalExtra() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (Map) this.f48997vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // com.byazt.p765xf.InterfaceC10703w
    public InterfaceC10700mj getMediationConfigUserInfoForSegment() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        ?? Apply = this.f48997vf.apply(sparseArray);
        ?? c10704y = Apply;
        if (Apply != 0) {
            c10704y = new C10704y((Function) Apply);
        }
        return (InterfaceC10700mj) c10704y;
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public String getOpensdkVer() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.f48997vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public String getPublisherDid() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.f48997vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean isOpenAdnTest() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Boolean) this.f48997vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean isSupportH265() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Boolean) this.f48997vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean isSupportSplashZoomout() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return ((Boolean) this.f48997vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public boolean isWxInstalled() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Boolean) this.f48997vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10703w
    public String wxAppId() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        return (String) this.f48997vf.apply(sparseArray);
    }
}
