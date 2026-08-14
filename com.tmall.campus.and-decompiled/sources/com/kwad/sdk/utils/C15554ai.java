package com.kwad.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.p1170a.C15542e;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ai */
/* JADX INFO: loaded from: classes5.dex */
public final class C15554ai {
    private static boolean bpt = false;
    private static boolean bpu = false;
    private static String sAppTag = "";

    /* JADX INFO: renamed from: Ve */
    public static boolean m70868Ve() {
        return bpt;
    }

    /* JADX INFO: renamed from: Vf */
    public static boolean m70869Vf() {
        return bpu;
    }

    /* JADX INFO: renamed from: e */
    public static void m70942e(Context context, String str, long j) {
        if (context == null) {
            return;
        }
        m70891a(context, "ksadsdk_pref", str, j);
    }

    /* JADX INFO: renamed from: ab */
    public static long m70897ab(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        return m70921b(context, "ksadsdk_pref", str, 0L);
    }

    /* JADX INFO: renamed from: f */
    public static void m70946f(Context context, String str, long j) {
        if (context == null) {
            return;
        }
        m70891a(context, "ksadsdk_download_package_length", str, j);
    }

    /* JADX INFO: renamed from: ac */
    public static long m70898ac(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        return m70921b(context, "ksadsdk_download_package_length", str, 0L);
    }

    /* JADX INFO: renamed from: g */
    public static void m70948g(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_download_package_md5", str, str2);
    }

    /* JADX INFO: renamed from: ad */
    public static String m70899ad(Context context, String str) {
        return context == null ? "" : m70923b(context, "ksadsdk_download_package_md5", str, "");
    }

    /* JADX INFO: renamed from: dm */
    public static String m70930dm(@NonNull Context context) {
        return context == null ? "" : m70923b(context, "ksadsdk_egid", "KEY_SDK_EGID", "");
    }

    /* JADX INFO: renamed from: dn */
    private static String m70931dn(@NonNull Context context) {
        return context == null ? "" : m70923b(context, "ksadsdk_uaid", "KEY_SDK_UAID", "");
    }

    /* JADX INFO: renamed from: do */
    public static String m70932do(@NonNull Context context) {
        return context == null ? "" : m70923b(context, "ksadsdk_uaid_token", "KEY_SDK_UAID_TOKEN", "");
    }

    /* JADX INFO: renamed from: Vg */
    public static boolean m70870Vg() {
        return m70928c(getContext(), "ksadsdk_uaid_enable", "KEY_SDK_UAID_ENABLE", false);
    }

    /* JADX INFO: renamed from: Vh */
    public static long m70871Vh() {
        return m70921b(getContext(), "ksadsdk_uaid_expire_sec", "KEY_SDK_UAID_EXPIRE_SEC", 0L);
    }

    /* JADX INFO: renamed from: Vi */
    private static long m70872Vi() {
        return m70921b(getContext(), "ksadsdk_uaid_create_time", "KEY_SDK_UAID_CREATE_TIME", 0L);
    }

    /* JADX INFO: renamed from: d */
    public static void m70929d(@NonNull Context context, long j) {
        if (context == null) {
            return;
        }
        m70891a(context, "ksadsdk_gidExpireTimeMs", "KEY_SDK_EGID", j);
    }

    /* JADX INFO: renamed from: dp */
    public static long m70933dp(@NonNull Context context) {
        if (context == null) {
            return 0L;
        }
        return m70921b(context, "ksadsdk_gidExpireTimeMs", "KEY_SDK_EGID", 0L);
    }

    /* JADX INFO: renamed from: ae */
    public static void m70900ae(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_egid", "KEY_SDK_EGID", str);
    }

    /* JADX INFO: renamed from: af */
    public static void m70901af(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_uaid", "KEY_SDK_UAID", str);
    }

    /* JADX INFO: renamed from: ag */
    public static void m70902ag(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_uaid_token", "KEY_SDK_UAID_TOKEN", str);
    }

    /* JADX INFO: renamed from: e */
    public static void m70941e(@NonNull Context context, long j) {
        if (context == null) {
            return;
        }
        m70891a(context, "ksadsdk_uaid_create_time", "KEY_SDK_UAID_CREATE_TIME", j);
    }

    /* JADX INFO: renamed from: e */
    public static void m70943e(@NonNull Context context, boolean z) {
        if (context == null) {
            return;
        }
        m70924b(context, "ksadsdk_uaid_enable", "KEY_SDK_UAID_ENABLE", z);
    }

    /* JADX INFO: renamed from: f */
    public static void m70945f(@NonNull Context context, long j) {
        if (context == null) {
            return;
        }
        m70891a(context, "ksadsdk_uaid_expire_sec", "KEY_SDK_UAID_EXPIRE_SEC", j);
    }

    /* JADX INFO: renamed from: l */
    public static void m70955l(@NonNull Context context, int i) {
        if (context == null) {
            return;
        }
        m70890a(context, "ksadsdk_config_request", "KEY_CONFIG_REQUEST_FAIL", i);
    }

    /* JADX INFO: renamed from: dq */
    public static int m70934dq(@NonNull Context context) {
        if (context == null) {
            return 0;
        }
        return m70919b(context, "ksadsdk_config_request", "KEY_CONFIG_REQUEST_FAIL", 0);
    }

    /* JADX INFO: renamed from: dr */
    public static String m70935dr(@NonNull Context context) {
        if (context == null) {
            return "";
        }
        String strM70923b = m70923b(context, "ksadsdk_model", "KEY_SDK_MODEL", "");
        C15591bq.m71208j(strM70923b, "ksadsdk_model", "KEY_SDK_MODEL");
        return strM70923b;
    }

    /* JADX INFO: renamed from: ah */
    public static void m70903ah(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        m70896a("ksadsdk_model", "KEY_SDK_MODEL", str, true);
    }

    /* JADX INFO: renamed from: Vj */
    public static String m70873Vj() {
        Context context = getContext();
        return context == null ? "" : m70923b(context, "ksadsdk_interstitial_daily_show_count", "KEY_INTERSTITIAL_DAILY_SHOW_COUNT", "");
    }

    /* JADX INFO: renamed from: ai */
    public static void m70904ai(Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_interstitial_daily_show_count", "KEY_INTERSTITIAL_DAILY_SHOW_COUNT", str);
    }

    /* JADX INFO: renamed from: m */
    public static void m70957m(@NonNull Context context, int i) {
        if (context == null) {
            return;
        }
        m70890a(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_AD_SHOW_INTERACT_INTERVAL_SHOW_COUNT", i);
    }

    /* JADX INFO: renamed from: ds */
    public static int m70936ds(@NonNull Context context) {
        if (context == null) {
            return 0;
        }
        return m70919b(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_AD_SHOW_INTERACT_INTERVAL_SHOW_COUNT", 0);
    }

    /* JADX INFO: renamed from: aj */
    public static void m70905aj(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_INTERACT_AD_SHOW_INFO", str);
    }

    /* JADX INFO: renamed from: dt */
    public static String m70937dt(@NonNull Context context) {
        return context == null ? "" : m70923b(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_INTERACT_AD_SHOW_INFO", "");
    }

    /* JADX INFO: renamed from: Vk */
    public static String m70874Vk() {
        Context context = getContext();
        return context == null ? "" : m70923b(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_FULL_AD_JUMP_DIRECT", "");
    }

    /* JADX INFO: renamed from: ak */
    public static void m70906ak(Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_FULL_AD_JUMP_DIRECT", str);
    }

    /* JADX INFO: renamed from: Vl */
    public static String m70875Vl() {
        Context context = getContext();
        if (context == null) {
            return "";
        }
        return C15590bp.m71189WB() ? m70923b(context, "ksadsdk_splash_local_ad_force_active", "KEY_SPLASH_DAILY_SHOW_COUNT", "") : m70923b(context, "ksadsdk_splash_daily_show_count", "KEY_SPLASH_DAILY_SHOW_COUNT", "");
    }

    /* JADX INFO: renamed from: al */
    public static void m70907al(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_splash_local_ad_force_active", "KEY_SPLASH_DAILY_SHOW_COUNT", str);
        C15590bp.m71188WA();
    }

    /* JADX INFO: renamed from: Vm */
    public static String m70876Vm() {
        Context context = getContext();
        if (context == null) {
            return "";
        }
        return C15590bp.m71191WD() ? m70953i("ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_AUTO_CALL_APP_CARD_SHOW_COUNT", "") : m70923b(context, "ksadsdk_reward_auto_call_app_card_show_count", "KEY_REWARD_AUTO_CALL_APP_CARD_SHOW_COUNT", "");
    }

    /* JADX INFO: renamed from: am */
    public static void m70908am(Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_AUTO_CALL_APP_CARD_SHOW_COUNT", str);
        C15590bp.m71190WC();
    }

    /* JADX INFO: renamed from: Vn */
    public static String m70877Vn() {
        return m70953i("ksadsdk_interstitial_daily_show_count", "KEY_INTERSTITIAL_AUTO_CALL_APP_CARD_SHOW_COUNT", "");
    }

    /* JADX INFO: renamed from: an */
    public static void m70909an(Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_interstitial_daily_show_count", "KEY_INTERSTITIAL_AUTO_CALL_APP_CARD_SHOW_COUNT", str);
    }

    /* JADX INFO: renamed from: du */
    public static String m70938du(@NonNull Context context) {
        return context == null ? "" : m70923b(context, "ksadsdk_device_sig", "KEY_SDK_DEVICE_SIG", "");
    }

    /* JADX INFO: renamed from: ao */
    public static void m70910ao(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_device_sig", "KEY_SDK_DEVICE_SIG", str);
    }

    /* JADX INFO: renamed from: ap */
    public static void m70911ap(Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.ai.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15554ai.m70912aq(ServiceProvider.getContext(), str);
            }
        });
    }

    /* JADX INFO: renamed from: aq */
    public static void m70912aq(Context context, String str) {
        if (context == null) {
            return;
        }
        m70892a(context, "ksadsdk_pref", "appTag", str);
    }

    /* JADX INFO: renamed from: Vo */
    public static String m70878Vo() {
        if (!TextUtils.isEmpty(sAppTag)) {
            return sAppTag;
        }
        Context context = getContext();
        return context == null ? "" : m70923b(context, "ksadsdk_pref", "appTag", "");
    }

    /* JADX INFO: renamed from: ar */
    public static void m70913ar(Context context, String str) {
        if (context == null) {
            return;
        }
        m70896a("ksadsdk_pref", "webview_ua", str, true);
    }

    /* JADX INFO: renamed from: dv */
    public static String m70939dv(Context context) {
        if (context == null) {
            return "";
        }
        String strM70953i = m70953i("ksadsdk_pref", "webview_ua", "");
        C15591bq.m71208j(strM70953i, "ksadsdk_pref", "webview_ua");
        return strM70953i;
    }

    public static String getEGid() {
        Context context = getContext();
        if (context == null) {
            return "";
        }
        return m70930dm(context);
    }

    /* JADX INFO: renamed from: Vp */
    public static String m70879Vp() {
        Context context = getContext();
        if (context == null) {
            return "";
        }
        return m70931dn(context);
    }

    /* JADX INFO: renamed from: Vq */
    public static String m70880Vq() {
        Context context = getContext();
        if (context == null) {
            return "";
        }
        return m70932do(context);
    }

    /* JADX INFO: renamed from: Vr */
    public static boolean m70881Vr() {
        return !TextUtils.isEmpty(m70880Vq());
    }

    /* JADX INFO: renamed from: Vs */
    public static boolean m70882Vs() {
        return (TextUtils.isEmpty(m70879Vp()) || m70883Vt()) ? false : true;
    }

    /* JADX INFO: renamed from: Vt */
    private static boolean m70883Vt() {
        long jCurrentTimeMillis = (System.currentTimeMillis() - m70872Vi()) / 1000;
        long jM70871Vh = m70871Vh();
        return jM70871Vh != 0 && jCurrentTimeMillis >= jM70871Vh;
    }

    @WorkerThread
    /* JADX INFO: renamed from: dw */
    public static String m70940dw(Context context) {
        if (C15590bp.m71192Wy()) {
            return C15590bp.m71194aE(context.getApplicationContext(), "ksadsdk_sdk_config_data");
        }
        String strM71206i = C15591bq.m71206i("ksadsdk_sdk_config_data", "config_str", "");
        C15590bp.m71195i(context.getApplicationContext(), "ksadsdk_sdk_config_data", strM71206i);
        return strM71206i;
    }

    @WorkerThread
    /* JADX INFO: renamed from: as */
    public static void m70914as(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C15590bp.m71196j(context.getApplicationContext(), "ksadsdk_sdk_config_data", str);
    }

    /* JADX INFO: renamed from: Vu */
    public static long m70884Vu() {
        return m70922b("ksadsdk_push_ad_common", "key_push_last_show_time", -1L);
    }

    /* JADX INFO: renamed from: be */
    public static void m70925be(long j) {
        m70895a("ksadsdk_push_ad_common", "key_push_last_show_time", j);
    }

    /* JADX INFO: renamed from: Vv */
    public static String m70885Vv() {
        return getContext() == null ? "" : m70953i("ksadsdk_install_tips_show_count", "init_install_tips_show_count", "");
    }

    /* JADX INFO: renamed from: at */
    public static void m70915at(Context context, String str) {
        if (context == null) {
            return;
        }
        m70951h("ksadsdk_install_tips_show_count", "init_install_tips_show_count", str);
    }

    /* JADX INFO: renamed from: Vw */
    public static void m70886Vw() {
        m70894a("ksadsdk_perf", "image_load_total", m70920b("ksadsdk_perf", "image_load_total", 0) + 1);
    }

    /* JADX INFO: renamed from: Vx */
    public static void m70887Vx() {
        m70894a("ksadsdk_perf", "image_load_suc", m70920b("ksadsdk_perf", "image_load_suc", 0) + 1);
    }

    /* JADX INFO: renamed from: Vy */
    public static void m70888Vy() {
        m70894a("ksadsdk_perf", "image_load_failed", m70920b("ksadsdk_perf", "image_load_failed", 0) + 1);
    }

    /* JADX INFO: renamed from: bf */
    public static void m70926bf(long j) {
        m70894a("ksadsdk_perf", "image_load_complete_count", m70920b("ksadsdk_perf", "image_load_complete_count", 0) + 1);
        m70895a("ksadsdk_perf", "image_load_complete_total", m70922b("ksadsdk_perf", "image_load_complete_total", 0L) + j);
    }

    /* JADX INFO: renamed from: Vz */
    public static double m70889Vz() {
        int iM70920b = m70920b("ksadsdk_perf", "image_load_complete_count", 0);
        long jM70922b = m70922b("ksadsdk_perf", "image_load_complete_total", 0L);
        m70894a("ksadsdk_perf", "image_load_complete_count", 0);
        m70895a("ksadsdk_perf", "image_load_complete_total", 0L);
        if (iM70920b == 0) {
            return 0.0d;
        }
        return jM70922b / ((double) iM70920b);
    }

    /* JADX INFO: renamed from: VA */
    public static int m70864VA() {
        Context context = ServiceProvider.getContext();
        if (context == null) {
            return 0;
        }
        return m70919b(context, "ksadsdk_perf", "ksadsdk_soft_height", 0);
    }

    /* JADX INFO: renamed from: fW */
    public static void m70947fW(int i) {
        Context context = ServiceProvider.getContext();
        if (context == null) {
            return;
        }
        m70890a(context, "ksadsdk_perf", "ksadsdk_soft_height", i);
    }

    /* JADX INFO: renamed from: VB */
    public static int m70865VB() {
        int iM70920b = m70920b("ksadsdk_perf", "image_load_total", 0);
        C14994c.m68247d("Ks_UnionUtils", "imageLoadTotal:" + iM70920b);
        m70894a("ksadsdk_perf", "image_load_total", 0);
        return iM70920b;
    }

    /* JADX INFO: renamed from: VC */
    public static int m70866VC() {
        int iM70920b = m70920b("ksadsdk_perf", "image_load_suc", 0);
        C14994c.m68247d("Ks_UnionUtils", "imageLoadSuccess:" + iM70920b);
        m70894a("ksadsdk_perf", "image_load_suc", 0);
        return iM70920b;
    }

    /* JADX INFO: renamed from: VD */
    public static int m70867VD() {
        int iM70920b = m70920b("ksadsdk_perf", "image_load_failed", 0);
        C14994c.m68247d("Ks_UnionUtils", "imageLoadFailed:" + iM70920b);
        m70894a("ksadsdk_perf", "image_load_failed", 0);
        return iM70920b;
    }

    /* JADX INFO: renamed from: c */
    public static void m70927c(Context context, String str, boolean z) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        bpt = z;
        bpu = false;
        m70896a("ksadsdk_inner_ec_user_login_bind_info", "inner_ec_login_bind_info", str, true);
    }

    /* JADX INFO: renamed from: f */
    public static String m70944f(Context context, boolean z) {
        if (context == null || bpu) {
            return "";
        }
        if (z) {
            bpt = false;
        }
        return m70953i("ksadsdk_inner_ec_user_login_bind_info", "inner_ec_login_bind_info", "");
    }

    /* JADX INFO: renamed from: g */
    public static void m70949g(Context context, boolean z) {
        if (context == null) {
            return;
        }
        bpu = true;
        m70918az("ksadsdk_inner_ec_user_login_bind_info", "inner_ec_login_bind_info");
    }

    /* JADX INFO: renamed from: ay */
    public static void m70917ay(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        m70896a("ksadsdk_reward_task_cache", str, str2, true);
    }

    /* JADX INFO: renamed from: h */
    public static void m70951h(String str, String str2, String str3) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        m70892a(context, str, str2, str3);
    }

    /* JADX INFO: renamed from: i */
    public static String m70953i(String str, String str2, String str3) {
        Context context = getContext();
        return context == null ? str3 : m70923b(context, str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static void m70896a(String str, String str2, String str3, boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        m70893a(context, str, str2, str3, true);
    }

    /* JADX INFO: renamed from: a */
    public static void m70895a(String str, String str2, long j) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        m70891a(context, str, str2, j);
    }

    /* JADX INFO: renamed from: b */
    public static long m70922b(String str, String str2, long j) {
        Context context = getContext();
        return context == null ? j : m70921b(context, str, str2, j);
    }

    /* JADX INFO: renamed from: a */
    public static void m70894a(String str, String str2, int i) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        m70890a(context, str, str2, i);
    }

    /* JADX INFO: renamed from: b */
    public static int m70920b(String str, String str2, int i) {
        Context context = getContext();
        return context == null ? i : m70919b(context, str, str2, i);
    }

    /* JADX INFO: renamed from: l */
    public static void m70956l(String str, String str2, boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        m70924b(context, str, str2, z);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m70958m(String str, String str2, boolean z) {
        Context context = getContext();
        return context == null ? z : m70928c(context, str, str2, z);
    }

    /* JADX INFO: renamed from: az */
    public static void m70918az(String str, String str2) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        m70950h(context, str, str2);
    }

    @Nullable
    public static Context getContext() {
        return ServiceProvider.m70651Ud();
    }

    /* JADX INFO: renamed from: a */
    public static void m70892a(Context context, @NonNull String str, @NonNull String str2, String str3) {
        if (context == null) {
            return;
        }
        if (C15553ah.m70863hN(str)) {
            C15591bq.m71205h(str, str2, str3);
            if (C14250a.f59543pe.booleanValue()) {
                C14994c.m68247d("Ks_UnionUtils", "putString Sp key:" + str2 + " value:" + str3);
                return;
            }
            return;
        }
        C15542e.m70774aF(context, str).putString(str2, str3);
        if (C14250a.f59543pe.booleanValue()) {
            C14994c.m68247d("Ks_UnionUtils", "putString key:" + str2 + " value:" + str3);
        }
        C15553ah.m70855aw(str2, str3);
    }

    /* JADX INFO: renamed from: a */
    private static void m70893a(Context context, @NonNull String str, @NonNull String str2, String str3, boolean z) {
        if (context == null) {
            return;
        }
        if (C15553ah.m70863hN(str)) {
            C15591bq.m71200a(str, str2, str3, z);
            if (C14250a.f59543pe.booleanValue()) {
                C14994c.m68247d("Ks_UnionUtils", "putString Sp key:" + str2 + " value:" + str3);
                return;
            }
            return;
        }
        C15542e.m70774aF(context, str).putString(str2, str3);
        if (C14250a.f59543pe.booleanValue()) {
            C14994c.m68247d("Ks_UnionUtils", "putString key:" + str2 + " value:" + str3);
        }
        C15553ah.m70855aw(str2, str3);
    }

    /* JADX INFO: renamed from: b */
    public static String m70923b(Context context, String str, String str2, String str3) {
        String string;
        if (context == null) {
            return str3;
        }
        if (C15553ah.m70863hN(str)) {
            string = C15591bq.m71206i(str, str2, str3);
            if (C14250a.f59543pe.booleanValue()) {
                C14994c.m68247d("Ks_UnionUtils", "getString From Sp key:" + str2 + " value:" + string);
            }
        } else {
            string = C15542e.m70774aF(context, str).getString(str2, str3);
            C15553ah.m70856ax(str2, string);
            if (C14250a.f59543pe.booleanValue()) {
                C14994c.m68247d("Ks_UnionUtils", "getString key:" + str2 + " value:" + string);
            }
        }
        return C14537c.isEncodeKsSdk(string) ? C14537c.decodeKsSdk(string) : string;
    }

    @Nullable
    /* JADX INFO: renamed from: hO */
    public static Map<String, ?> m70952hO(String str) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return m70916au(context, str);
    }

    /* JADX INFO: renamed from: au */
    private static Map<String, ?> m70916au(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (C15553ah.m70863hN(str)) {
            SharedPreferences sharedPreferencesM71207if = C15591bq.m71207if(str);
            if (sharedPreferencesM71207if != null) {
                return sharedPreferencesM71207if.getAll();
            }
            return null;
        }
        return C15542e.m70774aF(context, str).getAll();
    }

    /* JADX INFO: renamed from: a */
    private static void m70891a(Context context, String str, String str2, long j) {
        if (context == null) {
            return;
        }
        if (C15553ah.m70863hN(str)) {
            C15591bq.m71199a(str, str2, j);
        } else {
            C15542e.m70774aF(context, str).putLong(str2, j);
        }
    }

    /* JADX INFO: renamed from: b */
    private static long m70921b(Context context, String str, String str2, long j) {
        if (context == null) {
            return j;
        }
        if (C15553ah.m70863hN(str)) {
            return C15591bq.m71204b(str, str2, j);
        }
        return C15542e.m70774aF(context, str).getLong(str2, j);
    }

    /* JADX INFO: renamed from: a */
    private static void m70890a(Context context, String str, String str2, int i) {
        if (context == null) {
            return;
        }
        if (C15553ah.m70863hN(str)) {
            C15591bq.m71198a(str, str2, i);
        } else {
            C15542e.m70774aF(context, str).putInt(str2, i);
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m70919b(Context context, String str, String str2, int i) {
        if (context == null) {
            return i;
        }
        if (C15553ah.m70863hN(str)) {
            return C15591bq.m71203b(str, str2, i);
        }
        return C15542e.m70774aF(context, str).getInt(str2, i);
    }

    /* JADX INFO: renamed from: b */
    private static void m70924b(Context context, String str, String str2, boolean z) {
        if (context == null) {
            return;
        }
        if (C15553ah.m70863hN(str)) {
            C15591bq.m71209l(str, str2, z);
        } else {
            C15542e.m70774aF(context, str).putBoolean(str2, z);
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m70928c(Context context, String str, String str2, boolean z) {
        if (context == null) {
            return z;
        }
        if (C15553ah.m70863hN(str)) {
            return C15591bq.m71210m(str, str2, z);
        }
        return C15542e.m70774aF(context, str).getBoolean(str2, z);
    }

    /* JADX INFO: renamed from: h */
    public static void m70950h(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        if (C15553ah.m70863hN(str)) {
            C15591bq.m71202az(str, str2);
        } else {
            C15542e.m70774aF(context, str).remove(str2);
            C15553ah.m70855aw(str2, "");
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m70954j(String str, String str2, String str3) {
        if (C15553ah.m70863hN(str2)) {
            C15591bq.m71208j(str, str2, str3);
        }
    }
}
