package anet.channel;

import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.security.ISecurity;
import anet.channel.security.SecurityManager;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes.dex */
public final class Config {
    public String appSecret;
    public String appkey;
    public String authCode;
    public ENV env = ENV.ONLINE;
    public ISecurity iSecurity;
    public String tag;
    public static Map<String, Config> configMap = new HashMap();
    public static final Config DEFAULT_CONFIG = new Builder().setTag("[default]").setAppkey("[default]").setEnv(ENV.ONLINE).build();

    public static Config getConfigByTag(String str) {
        Config config;
        synchronized (configMap) {
            config = configMap.get(str);
        }
        return config;
    }

    public static Config getConfig(String str, ENV env) {
        synchronized (configMap) {
            try {
                for (Config config : configMap.values()) {
                    if (config.env == env && config.appkey.equals(str)) {
                        return config;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getTag() {
        return this.tag;
    }

    public String getAppkey() {
        return this.appkey;
    }

    public ENV getEnv() {
        return this.env;
    }

    public ISecurity getSecurity() {
        if (this.iSecurity == null) {
            ALog.m356e("awcn.Config", "lazy load security open! getSecurity!", null, new Object[0]);
            if (!TextUtils.isEmpty(this.appSecret)) {
                this.iSecurity = SecurityManager.getSecurityFactory().createNonSecurity(this.appSecret);
            } else {
                this.iSecurity = SecurityManager.getSecurityFactory().createSecurity(this.authCode);
            }
        }
        return this.iSecurity;
    }

    public String toString() {
        return this.tag;
    }

    public static class Builder {
        public String appSecret;
        public String appkey;
        public String authCode;
        public ENV env = ENV.ONLINE;
        public String tag;

        public Builder setTag(String str) {
            this.tag = str;
            return this;
        }

        public Builder setAppkey(String str) {
            this.appkey = str;
            return this;
        }

        public Builder setEnv(ENV env) {
            this.env = env;
            return this;
        }

        public Builder setAuthCode(String str) {
            this.authCode = str;
            return this;
        }

        public Builder setAppSecret(String str) {
            this.appSecret = str;
            return this;
        }

        public Config build() {
            if (!TextUtils.isEmpty(this.appkey)) {
                synchronized (Config.configMap) {
                    try {
                        for (Config config : Config.configMap.values()) {
                            if (config.env == this.env && config.appkey.equals(this.appkey)) {
                                ALog.m359w("awcn.Config", "duplicated config exist!", null, "appkey", this.appkey, SignConstants.MIDDLE_PARAM_ENV, this.env);
                                if (!TextUtils.isEmpty(this.tag)) {
                                    Config.configMap.put(this.tag, config);
                                }
                                return config;
                            }
                        }
                        Config config2 = new Config();
                        config2.appkey = this.appkey;
                        config2.env = this.env;
                        if (TextUtils.isEmpty(this.tag)) {
                            config2.tag = StringUtils.concatString(this.appkey, "$", this.env.toString());
                        } else {
                            config2.tag = this.tag;
                        }
                        config2.appSecret = this.appSecret;
                        config2.authCode = this.authCode;
                        config2.iSecurity = null;
                        synchronized (Config.configMap) {
                            Config.configMap.put(config2.tag, config2);
                        }
                        return config2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            throw new RuntimeException("appkey can not be null or empty!");
        }
    }
}
