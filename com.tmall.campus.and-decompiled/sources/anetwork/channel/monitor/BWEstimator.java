package anetwork.channel.monitor;

import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.ALog;
import com.anythink.core.p215e.C5263b;

/* JADX INFO: loaded from: classes.dex */
public class BWEstimator {
    public long sum_ = 0;
    public long initial_window_ms_ = 2000;
    public long noninitial_window_ms_ = 1000;
    public long prev_time_ms_ = -1;
    public double uncertainty_scale_ = 10.0d;
    public double uncertainty_symmetry_cap_ = 0.0d;
    public double estimate_floor_ = 20.0d;
    public long current_window_ms_ = 0;
    public double bitrate_actual_kpbs_ = -1.0d;
    public double bitrate_estimate_kbps_ = -1.0d;
    public double bitrate_estimate_var_ = 50.0d;
    public int quality_level_ = 2;
    public int updateCount = 0;
    public final int ONE_WINDOW_MIN_BYTES = 20480;
    public final int ONE_WINDOW_MIN_COUNT = 4;

    public void update(String str, long j, long j2) {
        long j3 = this.noninitial_window_ms_;
        if (this.bitrate_estimate_kbps_ < 0.0d) {
            j3 = this.initial_window_ms_;
        }
        double dUpdateWindow = updateWindow(j, j2, j3);
        if (dUpdateWindow < 0.0d) {
            return;
        }
        this.bitrate_actual_kpbs_ = dUpdateWindow;
        double d = this.bitrate_estimate_kbps_;
        if (d < 0.0d) {
            this.bitrate_estimate_kbps_ = dUpdateWindow;
            return;
        }
        double dAbs = (this.uncertainty_scale_ * Math.abs(d - dUpdateWindow)) / (this.bitrate_estimate_kbps_ + Math.min(dUpdateWindow, this.uncertainty_symmetry_cap_));
        double d2 = dAbs * dAbs;
        double d3 = this.bitrate_estimate_var_ + 5.0d;
        double d4 = (this.bitrate_estimate_kbps_ * d2) + (dUpdateWindow * d3);
        double d5 = d2 + d3;
        double d6 = d4 / d5;
        this.bitrate_estimate_kbps_ = d6;
        this.bitrate_estimate_kbps_ = Math.max(d6, this.estimate_floor_);
        this.bitrate_estimate_var_ = (d2 * d3) / d5;
        updateQualityLevel(str);
    }

    public double actual() {
        return this.bitrate_actual_kpbs_;
    }

    public double prediction() {
        return this.bitrate_estimate_kbps_;
    }

    public int getQualityLevel() {
        return this.quality_level_;
    }

    public final synchronized double updateWindow(long j, long j2, long j3) {
        double d;
        try {
            long j4 = this.prev_time_ms_;
            if (j >= j4 && j4 >= 0) {
                long j5 = (j - j4) + this.current_window_ms_;
                if (j5 < j3) {
                    this.sum_ += j2;
                    this.prev_time_ms_ = j;
                    this.current_window_ms_ = j5;
                    this.updateCount++;
                    d = -1.0d;
                } else {
                    d = (this.updateCount >= 4 || this.sum_ >= 20480) ? this.sum_ / j3 : -1.0d;
                    this.sum_ = j2;
                    this.prev_time_ms_ = j;
                    this.updateCount = 1;
                    this.current_window_ms_ = j5 < 2 * j3 ? j5 - j3 : 0L;
                }
                return d;
            }
            this.prev_time_ms_ = j;
            this.sum_ = j2;
            this.current_window_ms_ = 0L;
            this.updateCount = 1;
            return -1.0d;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void updateQualityLevel(String str) {
        int iMax = Math.max(calculateQualityLevel(this.bitrate_actual_kpbs_, str), calculateQualityLevel(this.bitrate_estimate_kbps_, str));
        this.quality_level_ = iMax;
        GlobalAppRuntimeInfo.setGlobalNetworkQuality(iMax);
    }

    public final int calculateQualityLevel(double d, String str) {
        if ("global".equalsIgnoreCase(str) && C5263b.a.f18272H.equalsIgnoreCase(str)) {
            if (d >= AwcnConfig.getRobustSpeedThreshold()) {
                return 3;
            }
            return d < AwcnConfig.getPoorSpeedThreshold() ? 1 : 2;
        }
        ALog.m356e("anetwork.BWEstimator", "[calculateQualityLevel] speed=" + d, null, "updateType", str);
        return d >= AwcnConfig.getSceneSpeedThreshold(str) ? 2 : 1;
    }
}
