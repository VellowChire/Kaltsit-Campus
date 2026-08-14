package com.bytedance.sdk.openadsdk;

import android.os.SystemClock;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.CSJConfig;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 2494})
public final class TTAdConfig extends CSJConfig {
    private TTAdConfig(CSJConfig.C11433vf c11433vf) {
        super(c11433vf);
    }

    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 2235})
    public static class Builder {

        /* JADX INFO: renamed from: vf */
        private CSJConfig.C11433vf f52020vf = new CSJConfig.C11433vf();

        /* JADX INFO: renamed from: a */
        private final long f52019a = SystemClock.elapsedRealtime();

        public Builder appId(String str) {
            this.f52020vf.m55438vf(str);
            return this;
        }

        public Builder appName(String str) {
            this.f52020vf.m55426a(str);
            return this;
        }

        public Builder paid(boolean z) {
            this.f52020vf.m55440vf(z);
            return this;
        }

        public Builder keywords(String str) {
            this.f52020vf.m55433t(str);
            return this;
        }

        public Builder data(String str) {
            this.f52020vf.m55429dt(str);
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.f52020vf.m55435vf(i);
            return this;
        }

        public Builder allowShowNotify(boolean z) {
            this.f52020vf.m55427a(z);
            return this;
        }

        public Builder debug(boolean z) {
            this.f52020vf.m55434t(z);
            return this;
        }

        public Builder directDownloadNetworkType(int... iArr) {
            this.f52020vf.m55441vf(iArr);
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.f52020vf.m55430dt(z);
            return this;
        }

        public Builder customController(TTCustomController tTCustomController) {
            this.f52020vf.m55436vf(tTCustomController);
            return this;
        }

        public Builder themeStatus(int i) {
            this.f52020vf.m55425a(i);
            return this;
        }

        public Builder setPluginUpdateConfig(int i) {
            this.f52020vf.m55432t(i);
            return this;
        }

        public Builder setAgeGroup(int i) {
            this.f52020vf.m55428dt(i);
            return this;
        }

        public Builder addExtra(String str, Object obj) {
            this.f52020vf.m55439vf(str, obj);
            return this;
        }

        public Builder useMediation(boolean z) {
            this.f52020vf.m55431i(z);
            return this;
        }

        public Builder setMediationConfig(IMediationConfig iMediationConfig) {
            this.f52020vf.m55437vf(iMediationConfig);
            return this;
        }

        public TTAdConfig build() {
            this.f52020vf.m55439vf("csj_b_st_ts", Long.valueOf(this.f52019a));
            return new TTAdConfig(this.f52020vf);
        }
    }
}
