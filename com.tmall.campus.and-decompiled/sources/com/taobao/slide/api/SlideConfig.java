package com.taobao.slide.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.slide.util.Precondition;
import java.io.Serializable;
import java.util.Arrays;
import mtopsdk.mtop.intf.MtopUnitStrategy;

/* JADX INFO: loaded from: classes6.dex */
public class SlideConfig implements Serializable {
    private static final String[] DEFAULT_DC_HOSTS = {"orange-dc.alibaba.com", "orange-dc-pre.alibaba.com", "orange-dc-daily.alibaba.net"};
    private static final String[][] DEFAULT_PROBE_HOSTS = {new String[]{MtopUnitStrategy.CENTER_ONLINE_DOMAIN}, new String[]{MtopUnitStrategy.CENTER_PRE_DOMAIN}, new String[]{MtopUnitStrategy.CENTER_DAILY_DOMAIN}};
    private String appKey;
    private String appSecret;
    private String appVersion;
    private String authCode;
    private String dcHost;
    private boolean enableCheck;
    private ENV env;
    private String[] probeHosts;
    private String ttid;

    public enum ENV {
        ONLINE,
        PREPARE,
        TEST
    }

    private SlideConfig() {
    }

    public ENV getEnv() {
        return this.env;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getAppSecret() {
        return this.appSecret;
    }

    public String getAuthCode() {
        return this.authCode;
    }

    public String getTtid() {
        return this.ttid;
    }

    public boolean isEnableCheck() {
        return this.enableCheck;
    }

    public String getDcHost() {
        return this.dcHost;
    }

    public String[] getProbeHosts() {
        return this.probeHosts;
    }

    public String toString() {
        return "SlideConfig{env=" + this.env + ", appVersion='" + this.appVersion + DinamicTokenizer.TokenSQ + ", appKey='" + this.appKey + DinamicTokenizer.TokenSQ + ", authCode='" + this.authCode + DinamicTokenizer.TokenSQ + ", ttid='" + this.ttid + DinamicTokenizer.TokenSQ + ", dcHost='" + this.dcHost + DinamicTokenizer.TokenSQ + ", probeHosts=" + Arrays.toString(this.probeHosts) + ", enableCheck=" + this.enableCheck + DinamicTokenizer.TokenRBR;
    }

    public static class Build {
        public String appKey;
        public String appSecret;
        public String appVersion;
        public String authCode;
        public String dcHost;
        public String[] probeHosts;
        public String ttid;
        public ENV env = ENV.ONLINE;
        public boolean enableCheck = true;

        public Build setEnv(@NonNull ENV env) {
            this.env = env;
            return this;
        }

        public Build setAppVersion(@NonNull String str) {
            this.appVersion = str;
            return this;
        }

        public Build setAppKey(@NonNull String str) {
            this.appKey = str;
            return this;
        }

        public Build setTtid(@NonNull String str) {
            this.ttid = str;
            return this;
        }

        public Build setEnableCheck(boolean z) {
            this.enableCheck = z;
            return this;
        }

        public SlideConfig build() {
            SlideConfig slideConfig = new SlideConfig();
            Precondition.checkNotNull(this.env);
            slideConfig.env = this.env;
            Precondition.checkNotEmpty(this.appKey);
            slideConfig.appKey = this.appKey;
            Precondition.checkNotEmpty(this.appVersion);
            slideConfig.appVersion = this.appVersion;
            slideConfig.appSecret = this.appSecret;
            slideConfig.authCode = this.authCode;
            slideConfig.ttid = this.ttid;
            if (!TextUtils.isEmpty(this.dcHost)) {
                slideConfig.dcHost = this.dcHost;
            } else {
                slideConfig.dcHost = SlideConfig.DEFAULT_DC_HOSTS[this.env.ordinal()];
            }
            String[] strArr = this.probeHosts;
            if (strArr == null || strArr.length <= 0) {
                slideConfig.probeHosts = SlideConfig.DEFAULT_PROBE_HOSTS[this.env.ordinal()];
            } else {
                slideConfig.probeHosts = strArr;
            }
            slideConfig.enableCheck = this.enableCheck;
            return slideConfig;
        }
    }
}
