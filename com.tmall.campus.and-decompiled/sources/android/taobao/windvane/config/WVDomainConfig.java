package android.taobao.windvane.config;

import android.taobao.windvane.util.ConfigStorage;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVDomainConfig implements IConfig {
    public static volatile WVDomainConfig instance;
    public String forbiddenDomainRedirectURL = "";
    public AtomicBoolean inited = new AtomicBoolean(false);

    public static WVDomainConfig getInstance() {
        if (instance == null) {
            synchronized (WVDomainConfig.class) {
                try {
                    if (instance == null) {
                        instance = new WVDomainConfig();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public String getForbiddenDomainRedirectURL() {
        return this.forbiddenDomainRedirectURL;
    }

    public void init() {
        if (this.inited.compareAndSet(false, true)) {
            parseConfig(ConfigStorage.getStringVal("wv_main_config", "domainwv-data"));
        }
    }

    public boolean hasInited() {
        return this.inited.get();
    }

    public final boolean parseConfig(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return false;
        }
        if (!jSONObject.has("v") && !TextUtils.equals(GlobalConfig.getInstance().getAppVersion(), jSONObject.optString("appVersion"))) {
            return false;
        }
        TaoLog.m22i("WVConfig", "当前更新orange配置，是否有v=[" + jSONObject.has("v") + "]");
        String strOptString = jSONObject.optString("aliDomain", "");
        String strOptString2 = jSONObject.optString("thirdPartyDomain", "");
        String strOptString3 = jSONObject.optString("supportDownloadDomain", "");
        String strOptString4 = jSONObject.optString("forbiddenDomain", "");
        String strOptString5 = jSONObject.optString("allowAccessDomain", "");
        String strOptString6 = jSONObject.optString("embedDomain", "");
        this.forbiddenDomainRedirectURL = jSONObject.optString("forbiddenDomainRedirectURL", "");
        if (!TextUtils.isEmpty(strOptString)) {
            WVServerConfig.DOMAIN_PATTERN = strOptString;
            try {
                WVServerConfig.domainPat = Pattern.compile(strOptString, 2);
                TaoLog.m17d("WVDomainConfig", "compile pattern domainPat rule, " + strOptString);
            } catch (PatternSyntaxException e) {
                TaoLog.m19e("WVDomainConfig", " PatternSyntaxException pattern:" + e.getMessage());
            }
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            WVServerConfig.THIRD_PARTY_DOMAIN_PATTERN = strOptString2;
            try {
                WVServerConfig.thirdPartyDomain = Pattern.compile(strOptString2, 2);
                TaoLog.m17d("WVDomainConfig", "compile pattern thirdPartyDomain rule, " + strOptString2);
            } catch (PatternSyntaxException e2) {
                TaoLog.m19e("WVDomainConfig", " PatternSyntaxException pattern:" + e2.getMessage());
            }
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            WVServerConfig.SUPPORT_DOWNLOAD_DOMAIN_PATTERN = strOptString3;
            try {
                WVServerConfig.supportDownloadDomain = Pattern.compile(strOptString3, 2);
                TaoLog.m17d("WVDomainConfig", "compile pattern supportDownloadDomain rule, " + strOptString3);
            } catch (PatternSyntaxException e3) {
                TaoLog.m19e("WVDomainConfig", " PatternSyntaxException pattern:" + e3.getMessage());
            }
        }
        if (!TextUtils.isEmpty(strOptString5)) {
            WVServerConfig.ALLOW_ACCESS_DOMAIN_PATTERN = strOptString5;
            try {
                WVServerConfig.allowAccessDomain = Pattern.compile(strOptString5, 2);
                TaoLog.m17d("WVDomainConfig", "compile pattern allowAccessDomain rule, " + strOptString5);
            } catch (PatternSyntaxException e4) {
                TaoLog.m19e("WVDomainConfig", " PatternSyntaxException pattern:" + e4.getMessage());
            }
        }
        if (!TextUtils.isEmpty(strOptString6)) {
            WVServerConfig.EMBED_DOMAIN_PATTERN = strOptString6;
            try {
                WVServerConfig.allowAccessDomain = Pattern.compile(strOptString6, 2);
                TaoLog.m17d("WVDomainConfig", "compile pattern allowAccessDomain rule, " + strOptString5);
            } catch (PatternSyntaxException e5) {
                TaoLog.m19e("WVDomainConfig", " PatternSyntaxException pattern:" + e5.getMessage());
            }
        }
        if (TextUtils.isEmpty(strOptString4)) {
            return true;
        }
        WVServerConfig.FORBIDDEN_DOMAIN_PATTERN = strOptString4;
        try {
            WVServerConfig.forbiddenDomain = Pattern.compile(strOptString4, 2);
            TaoLog.m17d("WVDomainConfig", "compile pattern blackDomain rule, " + strOptString4);
        } catch (PatternSyntaxException e6) {
            TaoLog.m19e("WVDomainConfig", " PatternSyntaxException pattern:" + e6.getMessage());
        }
        if (TextUtils.isEmpty(this.forbiddenDomainRedirectURL) || !WVServerConfig.isBlackUrl(this.forbiddenDomainRedirectURL)) {
            return true;
        }
        this.forbiddenDomainRedirectURL = "";
        return true;
    }

    @Override // android.taobao.windvane.config.IConfig
    public void setConfig(String str) {
        parseConfig(str);
        ConfigStorage.putStringVal("wv_main_config", "domainwv-data", str);
    }
}
