package com.tmall.campus.route;

import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.route.bean.SignInInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.Base64Utils;
import com.tmall.campus.utils.JsonUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LocalUrlConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b0\u00101J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\u0005J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\u0005J#\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0010R\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u0010R\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0012\u001a\u0004\b$\u0010\u0010R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0010R\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0012\u001a\u0004\b(\u0010\u0010R\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0012R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/route/LocalUrlConfig;", "", "", "scanResult", "handleScanResult", "(Ljava/lang/String;)Ljava/lang/String;", "tab", "getMainTabPath", "source", "getFeedbackUrl", "campusId", "getSignInUrl", "target", "combineScanResultUrl", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getKeyForValue", "()Ljava/lang/String;", "STUDENT_AUTHENTICATE_URL", "Ljava/lang/String;", "getSTUDENT_AUTHENTICATE_URL", "SENIOR_CERTIFICATION_URL", "getSENIOR_CERTIFICATION_URL", "STUDENT_EDIT_INFO_URL", "getSTUDENT_EDIT_INFO_URL", "ACCOUNT_AND_SECURITY_URL", "getACCOUNT_AND_SECURITY_URL", "FEEDBACK_URL", "ABOUT_APP_URL", "getABOUT_APP_URL", "FLOWER_URL", "getFLOWER_URL", "SIGN_IN_URL", "getSIGN_IN_URL", "REPORT_USER_URL", "getREPORT_USER_URL", "SEND_FLOWER_RECORD_URL", "getSEND_FLOWER_RECORD_URL", "COLLECTION_CARD_URL", "getCOLLECTION_CARD_URL", "PAY_SUCCESS_URL", "getPAY_SUCCESS_URL", "SCAN_REGEX_RULES", "", "scanRulesMap", "Ljava/util/Map;", "", "PASS_WHITELIST_CHECK", "Z", "<init>", "()V", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLocalUrlConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalUrlConfig.kt\ncom/tmall/campus/route/LocalUrlConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1855#2,2:144\n1855#2,2:146\n29#3:148\n29#3:150\n29#3:151\n29#3:152\n1#4:149\n*S KotlinDebug\n*F\n+ 1 LocalUrlConfig.kt\ncom/tmall/campus/route/LocalUrlConfig\n*L\n46#1:144,2\n51#1:146,2\n69#1:148\n85#1:150\n101#1:151\n111#1:152\n*E\n"})
public final class LocalUrlConfig {

    @NotNull
    public static final String ABOUT_APP_URL;

    @NotNull
    public static final String ACCOUNT_AND_SECURITY_URL;

    @NotNull
    public static final String COLLECTION_CARD_URL;

    @NotNull
    public static final String FEEDBACK_URL;

    @NotNull
    public static final String FLOWER_URL;

    @NotNull
    public static final LocalUrlConfig INSTANCE = new LocalUrlConfig();
    public static final boolean PASS_WHITELIST_CHECK;

    @NotNull
    public static final String PAY_SUCCESS_URL;

    @NotNull
    public static final String REPORT_USER_URL;

    @NotNull
    public static final String SCAN_REGEX_RULES;

    @NotNull
    public static final String SEND_FLOWER_RECORD_URL;

    @NotNull
    public static final String SENIOR_CERTIFICATION_URL;

    @NotNull
    public static final String SIGN_IN_URL;

    @NotNull
    public static final String STUDENT_AUTHENTICATE_URL;

    @NotNull
    public static final String STUDENT_EDIT_INFO_URL;

    @NotNull
    public static final Map<String, String> scanRulesMap;

    static {
        LocalUrls localUrls = LocalUrls.INSTANCE;
        STUDENT_AUTHENTICATE_URL = ConfigUtils.readStringConfig("student_certification_url", localUrls.getSTUDENT_AUTHENTICATE_URL());
        SENIOR_CERTIFICATION_URL = ConfigUtils.readStringConfig("senior_certification_url", localUrls.getSTUDENT_AUTHENTICATE_URL());
        STUDENT_EDIT_INFO_URL = ConfigUtils.readStringConfig("info_edit_url", localUrls.getSTUDENT_EDIT_INFO_URL());
        ACCOUNT_AND_SECURITY_URL = ConfigUtils.readStringConfig("account_and_security_url", localUrls.getACCOUNT_AND_SECURITY_URL());
        FEEDBACK_URL = ConfigUtils.readStringConfig("feedback_url", "");
        ABOUT_APP_URL = ConfigUtils.readStringConfig("about_app_url", localUrls.getABOUT_APP_URL());
        FLOWER_URL = ConfigUtils.readStringConfig("red_flower_url", localUrls.getFLOWER_URL());
        SIGN_IN_URL = ConfigUtils.readStringConfig("sign_in_url", "");
        REPORT_USER_URL = ConfigUtils.readStringConfig("report_user_url", localUrls.getREPORT_USER_URL());
        SEND_FLOWER_RECORD_URL = ConfigUtils.readStringConfig("send_flower_record_url", localUrls.getSEND_FLOWER_RECORD_URL());
        COLLECTION_CARD_URL = ConfigUtils.readStringConfig("receive_card_url", localUrls.getCOLLECTION_CARD_URL());
        PAY_SUCCESS_URL = ConfigUtils.readStringConfig("pay_success_url", localUrls.getPAY_SUCCESS_URL());
        SCAN_REGEX_RULES = ConfigUtils.readStringConfig("scan_rule_list", "");
        scanRulesMap = new LinkedHashMap();
        PASS_WHITELIST_CHECK = ConfigUtils.readBoolConfig("pass_whitelist_check", true);
    }

    @NotNull
    public final String getSTUDENT_AUTHENTICATE_URL() {
        return STUDENT_AUTHENTICATE_URL;
    }

    @NotNull
    public final String getSENIOR_CERTIFICATION_URL() {
        return SENIOR_CERTIFICATION_URL;
    }

    @NotNull
    public final String getSTUDENT_EDIT_INFO_URL() {
        return STUDENT_EDIT_INFO_URL;
    }

    @NotNull
    public final String getACCOUNT_AND_SECURITY_URL() {
        return ACCOUNT_AND_SECURITY_URL;
    }

    @NotNull
    public final String getABOUT_APP_URL() {
        return ABOUT_APP_URL;
    }

    @NotNull
    public final String getFLOWER_URL() {
        return FLOWER_URL;
    }

    @NotNull
    public final String getREPORT_USER_URL() {
        return REPORT_USER_URL;
    }

    @NotNull
    public final String getSEND_FLOWER_RECORD_URL() {
        return SEND_FLOWER_RECORD_URL;
    }

    @NotNull
    public final String getCOLLECTION_CARD_URL() {
        return COLLECTION_CARD_URL;
    }

    @NotNull
    public final String getPAY_SUCCESS_URL() {
        return PAY_SUCCESS_URL;
    }

    @JvmStatic
    @Nullable
    public static final String handleScanResult(@NotNull String scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        scanRulesMap.clear();
        try {
            JSONArray array = JSON.parseArray(Base64Utils.INSTANCE.decodeToString(SCAN_REGEX_RULES));
            Intrinsics.checkNotNull(array);
            for (Object obj : array) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                Map<String, String> map = scanRulesMap;
                String string = jSONObject.getString("rule");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject.getString("target");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                map.put(string, string2);
            }
            for (String str : scanRulesMap.keySet()) {
                if (new Regex(str, RegexOption.DOT_MATCHES_ALL).matches(scanResult)) {
                    String str2 = scanRulesMap.get(str);
                    if (str2 != null && str2.length() != 0) {
                        return INSTANCE.combineScanResultUrl(str2, scanResult);
                    }
                    return null;
                }
            }
            if (AppInfo.INSTANCE.getEnv() == 0) {
                return null;
            }
            return scanResult;
        } catch (Exception e) {
            e.printStackTrace();
            if (AppInfo.INSTANCE.getEnv() == 0) {
                return null;
            }
            return scanResult;
        }
    }

    public final String combineScanResultUrl(String target, String scanResult) {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        Uri uriBuild;
        try {
            if (!Intrinsics.areEqual(target, "direct")) {
                if (target == null) {
                    return null;
                }
                Uri uri = Uri.parse(target);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                if (uri == null || (builderBuildUpon = uri.buildUpon()) == null || (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("result", scanResult)) == null || (uriBuild = builderAppendQueryParameter.build()) == null) {
                    return null;
                }
                return uriBuild.toString();
            }
            Uri uri2 = Uri.parse(scanResult);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
            if (!PASS_WHITELIST_CHECK || Intrinsics.areEqual(uri2.getScheme(), "tmallcampus")) {
                return scanResult;
            }
            String host = uri2.getHost();
            if (host == null) {
                return null;
            }
            String keyForValue = INSTANCE.getKeyForValue();
            Regex regex = keyForValue != null ? new Regex(keyForValue) : null;
            if (regex == null || !regex.matches(host)) {
                return null;
            }
            return scanResult;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getKeyForValue() {
        Object next;
        Iterator<T> it = scanRulesMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Map.Entry) next).getValue(), "direct")) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    @NotNull
    public final String getMainTabPath(@NotNull String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Uri uri = Uri.parse("/main/page");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        String string = uri.buildUpon().appendQueryParameter("tab", tab).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String getFeedbackUrl$default(LocalUrlConfig localUrlConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return localUrlConfig.getFeedbackUrl(str);
    }

    @NotNull
    public final String getFeedbackUrl(@Nullable String source) {
        String string;
        if (source != null) {
            try {
                if (source.length() != 0) {
                    Uri uri = Uri.parse(FEEDBACK_URL);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    string = uri.buildUpon().appendQueryParameter("source", source).build().toString();
                    Intrinsics.checkNotNull(string);
                } else {
                    string = FEEDBACK_URL;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return FEEDBACK_URL;
            }
        } else {
            string = FEEDBACK_URL;
        }
        return string;
    }

    @Nullable
    public final String getSignInUrl(@Nullable String campusId) {
        try {
            String strDecodeToString = Base64Utils.INSTANCE.decodeToString(SIGN_IN_URL);
            if (!JsonUtil.INSTANCE.isJson(strDecodeToString)) {
                return LocalUrls.INSTANCE.getSIGN_IN_URL();
            }
            SignInInfo signInInfo = (SignInInfo) JSON.parseObject(strDecodeToString, SignInInfo.class);
            List<String> schoolIds = signInInfo.getSchoolIds();
            if (schoolIds != null && CollectionsKt___CollectionsKt.contains(schoolIds, campusId)) {
                return signInInfo.getSchoolTestURL();
            }
            String dynamicURL = signInInfo.getDynamicURL();
            if (dynamicURL != null && !StringsKt__StringsJVMKt.isBlank(dynamicURL)) {
                return signInInfo.getDynamicURL();
            }
            return LocalUrls.INSTANCE.getSIGN_IN_URL();
        } catch (Exception e) {
            e.printStackTrace();
            return LocalUrls.INSTANCE.getSIGN_IN_URL();
        }
    }
}
