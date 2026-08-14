package com.meishu.sdk.core.p1175ad.paster;

import android.os.Handler;
import android.os.SystemClock;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.ResultBean;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.paster.a */
/* JADX INFO: compiled from: MeishuPasterAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15924a extends AbstractC15902a implements PasterAd {

    /* JADX INFO: renamed from: a */
    public C16233f f59785a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.ad.paster.a$a */
    /* JADX INFO: compiled from: MeishuPasterAd.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            ((NormalMediaView) C15924a.this.getAdView()).replay();
        }
    }

    public C15924a(C16233f c16233f) {
        super(null, "MS");
        this.f59785a = c16233f;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void destroy() {
        if (getAdView() instanceof NormalMediaView) {
            ((NormalMediaView) getAdView()).m72092d();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public long getCurrentPosition() {
        try {
            if (getAdView() instanceof NormalMediaView) {
                return ((NormalMediaView) getAdView()).getCurrentPosition();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public ResultBean getData() {
        ResultBean resultBean = new ResultBean();
        try {
            resultBean.setCid(this.f59785a.getCid());
            resultBean.setCat(this.f59785a.getCat());
            resultBean.setAderId(this.f59785a.getAder_id());
            resultBean.setFromId(this.f59785a.getFromId());
            resultBean.setDrawing(this.f59785a.getDrawing());
            resultBean.setPid(this.f59785a.getPosId());
            resultBean.setReqId(this.f59785a.getReq_id());
            resultBean.setPrice(this.f59785a.getEcpm());
            resultBean.setEcpm(String.valueOf(this.f59785a.getEcpm()));
            resultBean.setS_ext(this.f59785a.getS_ext());
            resultBean.setS_code(this.f59785a.getS_code());
            resultBean.setSdkName("MS");
            resultBean.setAdInfo(C16062a.m71810a((BaseAdSlot) this.f59785a));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultBean;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public long getDuration() {
        try {
            if (getAdView() instanceof NormalMediaView) {
                return ((NormalMediaView) getAdView()).getDuration();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public boolean isAdValid() {
        try {
            int expire_timestamp = this.f59785a.getExpire_timestamp();
            return SystemClock.uptimeMillis() - this.f59785a.getLoadedTime() < (expire_timestamp <= 0 ? 1740000L : (long) (expire_timestamp * 1000));
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void mute() {
        if (getAdView() instanceof NormalMediaView) {
            ((NormalMediaView) getAdView()).m72095g();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void onPause() {
        if (getAdView() instanceof NormalMediaView) {
            ((NormalMediaView) getAdView()).pause();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void onResume() {
        if (getAdView() instanceof NormalMediaView) {
            ((NormalMediaView) getAdView()).resume();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void pause() {
        if (getAdView() instanceof NormalMediaView) {
            ((NormalMediaView) getAdView()).pause();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void replay() {
        if (getAdView() instanceof NormalMediaView) {
            new Handler().postDelayed(new a(), 300L);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void resume() {
        if (getAdView() instanceof NormalMediaView) {
            ((NormalMediaView) getAdView()).resume();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void setOnPreparedListener(NormalMediaView.InterfaceC16227d interfaceC16227d) {
        try {
            if (getAdView() instanceof NormalMediaView) {
                ((NormalMediaView) getAdView()).setOnPreparedListener(interfaceC16227d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void start() {
        try {
            C16110p1.m71953b(this.f59785a.getEventUrl());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (getAdView() instanceof NormalMediaView) {
            ((NormalMediaView) getAdView()).start();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void unmute() {
        if (getAdView() instanceof NormalMediaView) {
            ((NormalMediaView) getAdView()).m72098j();
        }
    }
}
