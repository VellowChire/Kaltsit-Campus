package com.alibaba.ability.impl.mtop;

import com.alibaba.ability.MegaUtils;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.security.util.SignConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MtopParam.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class MtopParam {

    @JvmField
    @Nullable
    public String accountSite;

    @JvmField
    @Nullable
    public Boolean allowSwitchToPOST;

    @JvmField
    @NotNull
    public String api;

    @JvmField
    @Nullable
    public String bizID;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> data;

    @JvmField
    @Nullable
    public String dataType;

    @JvmField
    @Nullable
    public Boolean droidParseAsync;

    @JvmField
    @Nullable
    public Boolean enableUpCompress;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extHeaders;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extParams;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extQuerys;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> loadingConfig;

    @JvmField
    @Nullable
    public String method;

    @JvmField
    @Nullable
    public String mpHost;

    @JvmField
    @Nullable
    public Boolean needLogin;

    @JvmField
    @Nullable
    public String pageUrl;

    @JvmField
    @Nullable
    public Boolean prefetchEnable;

    @JvmField
    public long prefetchTimeout;

    @JvmField
    @Nullable
    public Boolean retryForbidden;

    @JvmField
    @Nullable
    public String sessionOption;

    @JvmField
    public int timeout;

    @JvmField
    @Nullable
    public String topic;

    @JvmField
    @Nullable
    public String ttid;

    @JvmField
    @Nullable
    public String unit;

    @JvmField
    @Nullable
    public Boolean useCache;

    @JvmField
    @Nullable
    public Boolean useHttps;

    @JvmField
    @Nullable
    public Boolean useWua;

    @JvmField
    @Nullable
    public String userAgent;

    @JvmField
    @Nullable
    public String userInfo;

    /* JADX INFO: renamed from: v */
    @JvmField
    @Nullable
    public String f4326v;

    public MtopParam(@NotNull Map<String, ? extends Object> abilityData) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(abilityData, "abilityData");
        String stringValue = MegaUtils.getStringValue(abilityData, "api", "");
        Intrinsics.checkNotNull(stringValue);
        this.api = stringValue;
        this.f4326v = MegaUtils.getStringValue(abilityData, "v", AtomString.ATOM__star_);
        Boolean bool = Boolean.FALSE;
        this.needLogin = MegaUtils.getBooleanValue(abilityData, "needLogin", bool);
        String stringValue2 = MegaUtils.getStringValue(abilityData, "sessionOption", "AUTO_LOGIN_ONLY");
        this.sessionOption = Intrinsics.areEqual(stringValue2, "AutoLoginOnly") ? "AUTO_LOGIN_ONLY" : stringValue2;
        this.data = MegaUtils.getMapValue(abilityData, "data");
        this.method = MegaUtils.getStringValue(abilityData, "method", "GET");
        String stringValue3 = MegaUtils.getStringValue(abilityData, "responseType", "noValue");
        String stringValue4 = "originaljson";
        if (stringValue3 != null) {
            int iHashCode = stringValue3.hashCode();
            if (iHashCode != 2286824) {
                if (iHashCode == 713924246) {
                    stringValue3.equals("ORIGINAL_JSON");
                } else if (iHashCode == 2101412912 && stringValue3.equals("noValue")) {
                    stringValue4 = MegaUtils.getStringValue(abilityData, "dataType", "originaljson");
                }
            } else if (stringValue3.equals("JSON")) {
                stringValue4 = "json";
            }
        }
        this.dataType = stringValue4;
        Boolean booleanValue = MegaUtils.getBooleanValue(abilityData, SignConstants.MIDDLE_PARAM_USE_WUA, null);
        if (booleanValue != null) {
            zBooleanValue = booleanValue.booleanValue();
        } else {
            zBooleanValue = false;
            Integer intValue = MegaUtils.getIntValue(abilityData, "secType", 0);
            Intrinsics.checkNotNull(intValue);
            if (intValue.intValue() > 0) {
                zBooleanValue = true;
            }
        }
        this.useWua = Boolean.valueOf(zBooleanValue);
        Integer intValue2 = MegaUtils.getIntValue(abilityData, "timeout", 30000);
        Intrinsics.checkNotNull(intValue2);
        this.timeout = intValue2.intValue();
        this.extHeaders = MegaUtils.getMapValue(abilityData, "extHeaders");
        this.extQuerys = MegaUtils.getMapValue(abilityData, "extQuerys");
        this.ttid = MegaUtils.getStringValue(abilityData, "ttid", "");
        this.pageUrl = MegaUtils.getStringValue(abilityData, "pageUrl", "");
        String stringValue5 = MegaUtils.getStringValue(abilityData, "userAgent", null);
        this.userAgent = stringValue5 == null ? MegaUtils.getStringValue(abilityData, "xUserAgent", "") : stringValue5;
        this.accountSite = MegaUtils.getStringValue(abilityData, "accountSite", null);
        Intrinsics.checkNotNull(MegaUtils.getIntValue(abilityData, "prefetchTimeout", 5000));
        this.prefetchTimeout = r2.intValue();
        this.bizID = MegaUtils.getStringValue(abilityData, "bizID", "");
        String stringValue6 = MegaUtils.getStringValue(abilityData, "unit", null);
        this.unit = stringValue6 == null ? MegaUtils.getStringValue(abilityData, "unitStrategy", "UNIT_GUIDE") : stringValue6;
        this.topic = MegaUtils.getStringValue(abilityData, "topic", "");
        this.prefetchEnable = MegaUtils.getBooleanValue(abilityData, "prefetchEnable", bool);
        this.loadingConfig = MegaUtils.getMapValue(abilityData, "loadingConfig");
        Boolean bool2 = Boolean.TRUE;
        this.useHttps = MegaUtils.getBooleanValue(abilityData, "useHttps", bool2);
        this.useCache = MegaUtils.getBooleanValue(abilityData, "useCache", bool);
        this.mpHost = MegaUtils.getStringValue(abilityData, "mpHost", "");
        this.userInfo = MegaUtils.getStringValue(abilityData, Constants.KEY_USER_ID, "");
        this.retryForbidden = MegaUtils.getBooleanValue(abilityData, "retryForbidden", bool);
        this.allowSwitchToPOST = MegaUtils.getBooleanValue(abilityData, "allowSwitchToPOST", bool);
        this.droidParseAsync = MegaUtils.getBooleanValue(abilityData, "droidParseAsync", bool2);
        this.enableUpCompress = MegaUtils.getBooleanValue(abilityData, "enableUpCompress", null);
        this.extParams = MegaUtils.getMapValue(abilityData, "extParams");
    }
}
