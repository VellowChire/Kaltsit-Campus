package com.p1274qq.p1275e.ads.banner2;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.compliance.ApkDownloadComplianceInterface;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.listeners.ADRewardListener;
import com.p1274qq.p1275e.comm.listeners.NegativeFeedbackListener;
import com.p1274qq.p1275e.comm.p1276pi.IBidding;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.p1274qq.p1275e.comm.p1276pi.NFBI;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public class UnifiedBannerView extends FrameLayout implements ApkDownloadComplianceInterface, IBidding, NFBI, IReward {

    /* JADX INFO: renamed from: a */
    final UnifiedBannerAD f64625a;

    public UnifiedBannerView(Activity activity, String str, UnifiedBannerADListener unifiedBannerADListener) {
        this(activity, str, unifiedBannerADListener, null);
    }

    /* JADX INFO: renamed from: a */
    private void m76128a() {
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
    }

    public void destroy() {
        this.f64625a.destroy();
    }

    public String getAdNetWorkName() {
        return this.f64625a.getAdNetWorkName();
    }

    @Override // com.p1274qq.p1275e.comm.compliance.ApkDownloadComplianceInterface
    public String getApkInfoUrl() {
        return this.f64625a.getApkInfoUrl();
    }

    public int getECPM() {
        return this.f64625a.getECPM();
    }

    public String getECPMLevel() {
        return this.f64625a.getECPMLevel();
    }

    public Map<String, Object> getExtraInfo() {
        return this.f64625a.getExtraInfo();
    }

    public boolean isValid() {
        return this.f64625a.isValid();
    }

    public void loadAD() {
        this.f64625a.loadAD();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.f64625a.onWindowFocusChanged(z);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendLossNotification(int i, int i2, String str) {
        this.f64625a.sendLossNotification(i, i2, str);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendWinNotification(int i) {
        this.f64625a.sendWinNotification(i);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void setBidECPM(int i) {
        this.f64625a.setBidECPM(i);
    }

    @Override // com.p1274qq.p1275e.comm.compliance.ApkDownloadComplianceInterface
    public void setDownloadConfirmListener(DownloadConfirmListener downloadConfirmListener) {
        this.f64625a.setDownloadConfirmListener(downloadConfirmListener);
    }

    public void setLoadAdParams(LoadAdParams loadAdParams) {
        this.f64625a.setLoadAdParams(loadAdParams);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.NFBI
    public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
        this.f64625a.setNegativeFeedbackListener(negativeFeedbackListener);
    }

    public void setRefresh(int i) {
        this.f64625a.m76127c(i);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setRewardListener(ADRewardListener aDRewardListener) {
        this.f64625a.setRewardListener(aDRewardListener);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions) {
        this.f64625a.setServerSideVerificationOptions(serverSideVerificationOptions);
    }

    public UnifiedBannerView(Activity activity, String str, UnifiedBannerADListener unifiedBannerADListener, Map map) {
        super(activity);
        this.f64625a = new UnifiedBannerAD(activity, this, str, unifiedBannerADListener);
        m76128a();
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBiddingLoss
    public void sendLossNotification(Map<String, Object> map) {
        this.f64625a.sendLossNotification(map);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendWinNotification(Map<String, Object> map) {
        this.f64625a.sendWinNotification(map);
    }

    public UnifiedBannerView(Activity activity, String str, UnifiedBannerADListener unifiedBannerADListener, Map map, String str2) {
        super(activity);
        if (TextUtils.isEmpty(str2)) {
            GDTLogger.m76282e(getClass().getSimpleName() + "构造函数中 token 参数不可为空");
        }
        this.f64625a = new UnifiedBannerAD(activity, this, str, str2, unifiedBannerADListener);
        m76128a();
    }
}
