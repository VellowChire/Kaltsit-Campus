package com.p1274qq.p1275e.ads;

import android.app.Activity;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmCallBack;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.p1276pi.LADI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LiteAbstractAD<T extends LADI> extends AbstractAD<T> implements LADI, DownloadConfirmListener {

    /* JADX INFO: renamed from: h */
    private DownloadConfirmListener f64614h;

    @Override // com.p1274qq.p1275e.comm.compliance.ApkDownloadComplianceInterface
    public String getApkInfoUrl() {
        T t = this.f64599a;
        if (t != null) {
            return t.getApkInfoUrl();
        }
        m76120a("getApkInfoUrl");
        return null;
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.LADI
    public int getECPM() {
        T t = this.f64599a;
        if (t != null) {
            return t.getECPM();
        }
        m76120a("getECPM");
        return -1;
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.LADI
    public String getECPMLevel() {
        T t = this.f64599a;
        if (t != null) {
            return t.getECPMLevel();
        }
        m76120a("getECPMLevel");
        return null;
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.LADI
    public Map<String, Object> getExtraInfo() {
        T t = this.f64599a;
        if (t != null) {
            return t.getExtraInfo();
        }
        m76120a("getExtraInfo");
        return new HashMap();
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.LADI
    public boolean isValid() {
        T t = this.f64599a;
        if (t != null) {
            return t.isValid();
        }
        m76120a("isValid");
        return false;
    }

    @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
    public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
        DownloadConfirmListener downloadConfirmListener = this.f64614h;
        if (downloadConfirmListener != null) {
            downloadConfirmListener.onDownloadConfirm(activity, i, str, downloadConfirmCallBack);
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendLossNotification(int i, int i2, String str) {
        T t = this.f64599a;
        if (t != null) {
            t.sendLossNotification(i, i2, str);
        } else {
            m76120a("sendLossNotification");
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendWinNotification(int i) {
        T t = this.f64599a;
        if (t != null) {
            t.sendWinNotification(i);
        } else {
            m76120a("sendWinNotification");
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void setBidECPM(int i) {
        T t = this.f64599a;
        if (t != null) {
            t.setBidECPM(i);
        } else {
            m76120a("setBidECPM");
        }
    }

    @Override // com.p1274qq.p1275e.comm.compliance.ApkDownloadComplianceInterface
    public void setDownloadConfirmListener(DownloadConfirmListener downloadConfirmListener) {
        this.f64614h = downloadConfirmListener;
        T t = this.f64599a;
        if (t != null) {
            t.setDownloadConfirmListener(this);
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBiddingLoss
    public void sendLossNotification(Map<String, Object> map) {
        T t = this.f64599a;
        if (t != null) {
            t.sendLossNotification(map);
        } else {
            m76120a("sendLossNotification");
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendWinNotification(Map<String, Object> map) {
        T t = this.f64599a;
        if (t != null) {
            t.sendWinNotification(map);
        } else {
            m76120a("sendWinNotification");
        }
    }
}
