package com.tmall.campus.route;

import android.net.Uri;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocalUrls.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b+\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b+\u0010,J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0004R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0004R\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u0004R\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u0004R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u0004R\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u0004R\u0017\u0010)\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u0004¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/route/LocalUrls;", "", "", "getStudentAuthUrl", "()Ljava/lang/String;", "getResourceQueryUrl", "getAIFortuneTellingUrl", "getAIAssistantUrl", MUSConstants.DATE, "getBillDetailUrl", "(Ljava/lang/String;)Ljava/lang/String;", "getBillStatsUrl", "CERTIFICATION_HOST_NAME", "Ljava/lang/String;", "BIZ_HOSTNAME", "SHARE_HOST_NAME", "RESOURCE_HOST_NAME", "CAMPUS_CONTENT_HOST", "getCAMPUS_CONTENT_HOST", "STUDENT_AUTHENTICATE_URL", "getSTUDENT_AUTHENTICATE_URL", "STUDENT_EDIT_INFO_URL", "getSTUDENT_EDIT_INFO_URL", "ACCOUNT_AND_SECURITY_URL", "getACCOUNT_AND_SECURITY_URL", "DRIVING_URL", "getDRIVING_URL", "LAUNDRY_URL", "getLAUNDRY_URL", "FLOWER_URL", "getFLOWER_URL", "ABOUT_APP_URL", "getABOUT_APP_URL", "SIGN_IN_URL", "getSIGN_IN_URL", "REPORT_USER_URL", "getREPORT_USER_URL", "SEND_FLOWER_RECORD_URL", "getSEND_FLOWER_RECORD_URL", "COLLECTION_CARD_URL", "getCOLLECTION_CARD_URL", "PAY_SUCCESS_URL", "getPAY_SUCCESS_URL", "<init>", "()V", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class LocalUrls {

    @NotNull
    public static final String ABOUT_APP_URL;

    @NotNull
    public static final String ACCOUNT_AND_SECURITY_URL;

    @NotNull
    public static final String BIZ_HOSTNAME;

    @NotNull
    public static final String CAMPUS_CONTENT_HOST;

    @NotNull
    public static final String CERTIFICATION_HOST_NAME;

    @NotNull
    public static final String COLLECTION_CARD_URL;

    @NotNull
    public static final String DRIVING_URL;

    @NotNull
    public static final String FLOWER_URL;

    @NotNull
    public static final LocalUrls INSTANCE = new LocalUrls();

    @NotNull
    public static final String LAUNDRY_URL;

    @NotNull
    public static final String PAY_SUCCESS_URL;

    @NotNull
    public static final String REPORT_USER_URL;

    @NotNull
    public static final String RESOURCE_HOST_NAME;

    @NotNull
    public static final String SEND_FLOWER_RECORD_URL;

    @NotNull
    public static final String SHARE_HOST_NAME;

    @NotNull
    public static final String SIGN_IN_URL;

    @NotNull
    public static final String STUDENT_AUTHENTICATE_URL;

    @NotNull
    public static final String STUDENT_EDIT_INFO_URL;

    static {
        AppInfo appInfo = AppInfo.INSTANCE;
        String str = appInfo.getEnv() == 0 ? "https://certification.confong.cn" : "https://pre-certification.confong.cn";
        CERTIFICATION_HOST_NAME = str;
        String str2 = appInfo.getEnv() == 0 ? "https://biz.confong.cn" : "https://pre-biz.confong.cn";
        BIZ_HOSTNAME = str2;
        String str3 = appInfo.getEnv() == 0 ? "https://share.confong.cn" : "https://pre-share.confong.cn";
        SHARE_HOST_NAME = str3;
        RESOURCE_HOST_NAME = appInfo.getEnv() == 0 ? "https://campusbops.alibaba-inc.com" : "https://pre-campusbops.alibaba-inc.com";
        CAMPUS_CONTENT_HOST = appInfo.getEnv() == 0 ? "https://campus-content.confong.cn" : "https://pre-campus-content.confong.cn";
        STUDENT_AUTHENTICATE_URL = str + "/app/tmall-xiaoyuan/campus-student-certification/certificationflow?loginRequired=true&taobaoIdRequired=true";
        STUDENT_EDIT_INFO_URL = str2 + "/app/tmall-xiaoyuan/page-m-webview/infoEdit";
        ACCOUNT_AND_SECURITY_URL = str2 + "/app/tmall-xiaoyuan/page-m-webview/account/security";
        DRIVING_URL = str2 + "/app/tmall-xiaoyuan/page-m-miniapp/index.html?loginRequired=true&taobaoIdRequired=true#/pages/commonLoading/index";
        LAUNDRY_URL = str3 + "/app/tmall-xiaoyuan/tmxy-m-share/laundry/deviceDetail?loginRequired=true&taobaoIdRequired=true";
        FLOWER_URL = str2 + "/app/tmall-xiaoyuan/page-m-webview/flower?loadType=flower&autoClose=true";
        ABOUT_APP_URL = str2 + "/app/tmall-xiaoyuan/page-m-webview/application/about";
        SIGN_IN_URL = str2 + "/app/tmall-xiaoyuan/page-m-webview/guide/calendar?hideNavigator=true&loginRequired=true";
        REPORT_USER_URL = str2 + "/app/tmall-xiaoyuan/page-m-webview/feedback/report?loginRequired=true";
        SEND_FLOWER_RECORD_URL = str2 + "/app/tmall-xiaoyuan/page-m-webview/flower/receiveDetail?hideNavigator=true";
        COLLECTION_CARD_URL = str2 + "/app/tmall-xiaoyuan/page-m-webview/guide/card-collection?hideNavigator=true&loadType=backToSchool";
        PAY_SUCCESS_URL = str2 + "/app/tmall-xiaoyuan/campus-weex-app/payment-success?wh_weex=true&weex_mode=dom&hideNavigator=true&statusBarMode=dark&loginRequired=true";
    }

    @NotNull
    public final String getCAMPUS_CONTENT_HOST() {
        return CAMPUS_CONTENT_HOST;
    }

    @NotNull
    public final String getSTUDENT_AUTHENTICATE_URL() {
        return STUDENT_AUTHENTICATE_URL;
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
    public final String getFLOWER_URL() {
        return FLOWER_URL;
    }

    @NotNull
    public final String getABOUT_APP_URL() {
        return ABOUT_APP_URL;
    }

    @NotNull
    public final String getSIGN_IN_URL() {
        return SIGN_IN_URL;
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

    @NotNull
    public final String getStudentAuthUrl() {
        String student_authenticate_url;
        try {
            student_authenticate_url = Uri.parse(LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL()).buildUpon().appendQueryParameter("authLink", "appAuthTask").build().toString();
        } catch (Exception unused) {
            student_authenticate_url = LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL();
        }
        Intrinsics.checkNotNull(student_authenticate_url);
        return student_authenticate_url;
    }

    @NotNull
    public final String getResourceQueryUrl() {
        return RESOURCE_HOST_NAME + "/delivery/resource/backdoor/query/detail";
    }

    @NotNull
    public final String getAIFortuneTellingUrl() {
        return BIZ_HOSTNAME + "/app/tmall-xiaoyuan/page-m-webview/fortuneTelling/main?hideNavigator=true&useStream=true&tab=3";
    }

    @NotNull
    public final String getAIAssistantUrl() {
        return AppInfo.INSTANCE.getEnv() == 0 ? "https://ai.tmallcampus.com/?useStream=true&loginRequired=true" : "https://pre-ai.tmallcampus.com/?useStream=true&loginRequired=true";
    }

    @NotNull
    public final String getBillDetailUrl(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return BIZ_HOSTNAME + "/app/tmall-xiaoyuan/ai-bookkeeping-m/bills?hideNavigator=true&date='" + date + DinamicTokenizer.TokenSQ;
    }

    @NotNull
    public final String getBillStatsUrl(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return BIZ_HOSTNAME + "/app/tmall-xiaoyuan/ai-bookkeeping-m/stats?hideNavigator=true&date='" + date + DinamicTokenizer.TokenSQ;
    }
}
