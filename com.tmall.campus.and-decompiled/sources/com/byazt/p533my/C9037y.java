package com.byazt.p533my;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p295cb.C7317g;
import com.byazt.p295cb.C7321l;
import com.byazt.p347ei.DownloadController;
import com.byazt.p359ez.AdDownloadController;
import com.byazt.p360f.C7734i;
import com.byazt.p360f.C7735t;
import com.byazt.p360f.C7736vf;
import com.byazt.p390gk.C7985t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8273i;
import com.byazt.p432ie.C8278y;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p455jb.JumpKllkActivity;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8756mj;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p528ms.C8992vf;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p609ql.C9610fo;
import com.byazt.p609ql.C9615vf;
import com.byazt.p609ql.C9616w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p697uf.C10203a;
import com.byazt.p697uf.C10206vf;
import com.byazt.p697uf.InterfaceC10204dt;
import com.byazt.p756ww.DownloadMarketInterceptor;
import com.byazt.p756ww.InterfaceC10577tn;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.my.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9037y {

    /* JADX INFO: renamed from: vf */
    public static final String f40161vf = "y";

    /* JADX INFO: renamed from: vf */
    public static C8756mj m42475vf(Context context, Uri uri) {
        Intent intent;
        if (!C7734i.m33794t() && (context == null || uri == null)) {
            return new C8756mj(6, 12);
        }
        try {
            String strM33783fo = C7734i.m33783fo();
            if (C7734i.m33780cz() && (TextUtils.isEmpty(strM33783fo) || !C9031ju.m42398i(context, strM33783fo))) {
                strM33783fo = PackageConstants.SERVICES_PACKAGE_APPMARKET;
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.scheme("market");
                intent = new Intent("android.intent.action.VIEW", builderBuildUpon.build());
            } else {
                intent = new Intent("android.intent.action.VIEW", uri);
            }
            if (!C9031ju.m42421vf(context, intent)) {
                return new C8756mj(6, 13);
            }
            if (C9031ju.m42398i(context, strM33783fo) && !C7734i.m33791mj()) {
                intent.setPackage(strM33783fo);
            }
            if (C8187vf.m37100t().m37119vf("fix_jump_market")) {
                if (!(context instanceof Activity)) {
                    intent.addFlags(335544320);
                }
            } else if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            if (C8187vf.m37100t().m37110a("test_jump_market_failed") == 1) {
                C7985t.m35686vf().m35691vf(false, "jump market error");
                return new C8756mj(6, 25);
            }
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            context.startActivity(intent);
            return new C8756mj(5);
        } catch (Exception unused) {
            return new C8756mj(6, 14);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8756mj m42476vf(final Context context, Uri uri, C8755i c8755i) {
        C8782a c8782a;
        if (context == null || !C9610fo.m46047vf(uri)) {
            return new C8756mj(6, 12);
        }
        try {
            final Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!C9031ju.m42421vf(context, intent)) {
                return new C8756mj(6, 13);
            }
            String strM33783fo = C7734i.m33783fo();
            if (C9031ju.m42398i(context, strM33783fo)) {
                intent.setPackage(strM33783fo);
            }
            intent.addFlags(335544320);
            if (C8187vf.m37100t().m37110a("test_jump_market_failed") == 1 && "local_test".equals(C7321l.m30800fo().f28304t)) {
                C7985t.m35686vf().m35691vf(false, "jump market error");
                return new C8756mj(6, 25);
            }
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            long jOptLong = C7321l.m30801g().optLong("market_jump_delay", 1000L);
            if (jOptLong > 0 && c8755i != null && (c8782a = c8755i.f38851i) != null && !c8782a.m40829ls()) {
                C8278y.m37832vf().m37835a().post(new Runnable() { // from class: com.byazt.my.y.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C7321l.m30812t().mo39044vf(8, C7321l.getContext(), null, "浏览器跳转失败，正在前往应用商店", null, 0);
                    }
                });
            }
            C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.my.y.2
                @Override // java.lang.Runnable
                public void run() {
                    context.startActivity(intent);
                }
            }, jOptLong);
            return new C8756mj(5);
        } catch (Exception unused) {
            return new C8756mj(6, 14);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8756mj m42478vf(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return new C8756mj(6, 11);
        }
        if (C7734i.m33791mj() && C9031ju.m42398i(context, "com.sec.android.app.samsungapps")) {
            return m42464dt(context, str);
        }
        return m42475vf(context, C8992vf.m42086vf(context, str));
    }

    /* JADX INFO: renamed from: vf */
    public static C8756mj m42477vf(Context context, C8755i c8755i, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return new C8756mj(6, 11);
        }
        if (C7734i.m33791mj() && C9031ju.m42398i(context, "com.sec.android.app.samsungapps")) {
            return m42464dt(context, str);
        }
        if (!c8755i.f38849a.isAd() || !c8755i.f38850dt.enableAM()) {
            return m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str));
        }
        JSONArray jSONArrayOptJSONArray = C7321l.m30801g().optJSONArray("am_plans");
        if (C7734i.m33786i() && C7736vf.m33809vf(jSONArrayOptJSONArray, "am_3")) {
            return m42454a(context, c8755i, str);
        }
        if (C7734i.m33798w() && C7736vf.m33809vf(jSONArrayOptJSONArray, "am_2")) {
            m42467i(context, c8755i, str);
            return new C8756mj(7, "am_m2");
        }
        if (C7734i.m33782dt() && C7736vf.m33809vf(jSONArrayOptJSONArray, "am_5")) {
            m42497y(context, c8755i, str);
            return new C8756mj(7, "am_v1");
        }
        if (C7734i.m33786i() && C7736vf.m33809vf(jSONArrayOptJSONArray, "am_7")) {
            DownloadController downloadController = c8755i.f38850dt;
            if ((downloadController instanceof AdDownloadController) && ((AdDownloadController) downloadController).enableOppoAutoDownload()) {
                return m42463dt(context, c8755i, str);
            }
        }
        if (C7734i.m33782dt() && C7736vf.m33809vf(jSONArrayOptJSONArray, "am_8") && C9031ju.m42404vf(C9031ju.m42400t(context, "com.bbk.appstore"), BaseConstants.VIVO_V2_REQUIRED_MARKET_VERSION) >= 0) {
            m42466g(context, c8755i, str);
            return new C8756mj(7, "am_v2");
        }
        if ((C7734i.m33796vf() || C7734i.m33779a()) && C7736vf.m33809vf(jSONArrayOptJSONArray, "am_9")) {
            m42496w(context, c8755i, str);
            return new C8756mj(7, "am_hr");
        }
        if ((C7734i.m33796vf() || C7734i.m33779a()) && C7736vf.m33809vf(jSONArrayOptJSONArray, "am_10")) {
            m42468mj(context, c8755i, str);
            return new C8756mj(7, "am_hr2");
        }
        DownloadController downloadController2 = c8755i.f38850dt;
        if ((downloadController2 instanceof AdDownloadController) && ((AdDownloadController) downloadController2).enableOppoAutoDownload() && ((AdDownloadController) c8755i.f38850dt).getDownloadMarketInterceptor() != null && c8755i.f38849a.getDownloadSettings().optInt("is_use_obm_convert", 0) == 1) {
            m42470t(context, c8755i, str);
            return new C8756mj(7, "am_kllk4");
        }
        return m42475vf(context, C8992vf.m42086vf(context, str));
    }

    /* JADX INFO: renamed from: dt */
    private static C8756mj m42464dt(@NonNull Context context, @NonNull String str) {
        try {
            Uri uri = Uri.parse("https://www.samsungapps.com/appquery/appDetail.as?appId=" + str);
            Intent intent = new Intent();
            intent.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.Main");
            intent.setData(uri);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            context.startActivity(intent);
            return new C8756mj(5);
        } catch (Exception unused) {
            return new C8756mj(6, 14);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42495vf(Context context, C8755i c8755i, String str, JSONObject jSONObject, boolean z, int i) {
        C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(c8755i.mo40674c()));
        c8755i.f38850dt.getMarketStatusChangeListener();
        C8962vf.m41961vf().m41969a("market_click_open", jSONObject, c8755i);
        C8756mj c8756mjM42475vf = m42475vf(context, Uri.parse(str));
        String strM42414vf = C9031ju.m42414vf(c8756mjM42475vf.m40698a(), "open_market");
        int type = c8756mjM42475vf.getType();
        if (type == 5) {
            C9615vf.m46062vf(strM42414vf, jSONObject, c8755i, true);
        } else {
            if (type == 6) {
                C9031ju.m42418vf(jSONObject, "error_code", Integer.valueOf(c8756mjM42475vf.m40699vf()));
                C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(c8755i.mo40674c()));
                C8962vf.m41961vf().m41969a("market_open_failed", jSONObject, c8755i);
                return false;
            }
            if (type != 7) {
                return false;
            }
        }
        if (z) {
            C8962vf.m41961vf().m41970vf(c8755i.f38853vf, i);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static C8756mj m42454a(Context context, C8755i c8755i, String str) {
        Intent intent = new Intent(context, (Class<?>) JumpKllkActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("p", str);
        intent.putExtra("id", c8755i.f38853vf);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        JSONObject jSONObject = new JSONObject();
        try {
            context.startActivity(intent);
            return new C8756mj(7, "am_kllk2");
        } catch (Throwable unused) {
            m42461a(c8755i, jSONObject, 1, 3, BaseConstants.MARKET_PREFIX + str);
            return m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str));
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m42470t(Context context, C8755i c8755i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            m42488vf(context, str, c8755i.f38853vf);
        } catch (Exception unused) {
            C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
            m42461a(c8755i, jSONObject, 14, 11, BaseConstants.MARKET_PREFIX + str);
        }
    }

    /* JADX INFO: renamed from: dt */
    private static C8756mj m42463dt(Context context, C8755i c8755i, String str) {
        Intent intent = new Intent(context, (Class<?>) JumpKllkActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("dl", true);
        intent.putExtra("p", str);
        intent.putExtra("id", c8755i.f38853vf);
        if (Build.VERSION.SDK_INT >= 29) {
            intent.putExtra("bk", BaseConstants.KLLK_PROMOTION_HEYTAP_PKG_INFO);
        } else if (C9031ju.m42398i(context, BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO)) {
            intent.putExtra("bk", BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO);
        } else if (C9031ju.m42398i(context, BaseConstants.KLLK_PROMOTION_COLOROS_PKG_INFO)) {
            intent.putExtra("bk", BaseConstants.KLLK_PROMOTION_COLOROS_PKG_INFO);
        } else {
            return m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str));
        }
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        JSONObject jSONObject = new JSONObject();
        try {
            context.startActivity(intent);
            return new C8756mj(7, "am_kllk3");
        } catch (Throwable unused) {
            m42461a(c8755i, jSONObject, 1, 3, BaseConstants.MARKET_PREFIX + str);
            return m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42490vf(Context context, String str, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        try {
            JSONObject jSONObjectM30801g = C7321l.m30801g();
            String strOptString = jSONObjectM30801g.optString("s");
            String strM33802vf = C7735t.m33802vf(jSONObjectM30801g.optString("aa"), strOptString);
            String strM33802vf2 = C7735t.m33802vf(jSONObjectM30801g.optString("ac"), strOptString);
            String strM33802vf3 = C7735t.m33802vf(jSONObjectM30801g.optString("af"), strOptString);
            boolean zM33812vf = C7736vf.m33812vf(jSONObjectM30801g, context, strM33802vf2);
            StringBuilder sb = new StringBuilder(String.format(strM33802vf, str, strM33802vf3, strM33802vf2));
            Intent intent = new Intent("android.intent.action.VIEW");
            String strM33783fo = C7734i.m33783fo();
            if (C9031ju.m42398i(context, strM33783fo)) {
                intent.setPackage(strM33783fo);
            }
            if (z) {
                sb.append(C7735t.m33802vf(jSONObjectM30801g.optString("ae"), strOptString));
            } else {
                intent.addFlags(335544320);
            }
            C9031ju.m42418vf(jSONObject, "mf", Boolean.valueOf(zM33812vf));
            C9031ju.m42418vf(jSONObject, "if", Boolean.valueOf(z));
            intent.setData(Uri.parse(sb.toString()));
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            context.startActivity(intent);
            C9615vf.m46062vf("am_kllk2", jSONObject, c8755iM40715i, true);
            if (zM33812vf) {
                m42461a(c8755iM40715i, jSONObject, -1, 3, sb.toString());
            } else {
                m42461a(c8755iM40715i, jSONObject, 3, 3, sb.toString());
            }
        } catch (Exception unused) {
            C9615vf.m46059vf(m42475vf(C7321l.getContext(), Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
            m42461a(c8755iM40715i, jSONObject, 2, 3, BaseConstants.MARKET_PREFIX + str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42489vf(final Context context, String str, long j, String str2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        try {
            JSONObject jSONObjectM30801g = C7321l.m30801g();
            String strOptString = jSONObjectM30801g.optString("s");
            String strM33802vf = C7735t.m33802vf(jSONObjectM30801g.optString(BrightRemindSetting.BRIGHT_REMIND), strOptString);
            String strM33802vf2 = C7735t.m33802vf(jSONObjectM30801g.optString("bs_1"), strOptString);
            String strM33802vf3 = C7735t.m33802vf(jSONObjectM30801g.optString("bs_2"), strOptString);
            String strM33802vf4 = C7735t.m33802vf(jSONObjectM30801g.optString("bs_3"), strOptString);
            String strM33802vf5 = C7735t.m33802vf(jSONObjectM30801g.optString("bt"), strOptString);
            String strM33802vf6 = C7735t.m33802vf(jSONObjectM30801g.optString("bu"), strOptString);
            StringBuilder sb = new StringBuilder(String.format("https://", new Object[0]));
            sb.append(strM33802vf);
            sb.append(strM33802vf2);
            sb.append(strM33802vf3);
            sb.append(strM33802vf4);
            sb.append(strM33802vf5);
            sb.append(strM33802vf6);
            final Intent intent = new Intent("android.intent.action.VIEW");
            intent.setPackage(str2);
            if (z) {
                sb.append("pkg=" + str);
                sb.append("&dl=true");
            } else {
                intent.addFlags(335544320);
            }
            C9031ju.m42418vf(jSONObject, "dl", Boolean.valueOf(z));
            intent.setData(Uri.parse(sb.toString()));
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            long jOptLong = C7321l.m30801g().optLong("oppo_browser_jump_delay", 1000L);
            if (jOptLong > 0) {
                C8278y.m37832vf().m37835a().post(new Runnable() { // from class: com.byazt.my.y.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C7321l.m30812t().mo39044vf(12, C7321l.getContext(), null, "正在前往浏览器下载", null, 0);
                    }
                });
            }
            C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.my.y.4
                @Override // java.lang.Runnable
                public void run() {
                    context.startActivity(intent);
                }
            }, jOptLong);
            C8782a c8782a = c8755iM40715i.f38851i;
            if (c8782a != null) {
                c8782a.m40788cp(true);
            }
            C9615vf.m46062vf("am_kllk3", jSONObject, c8755iM40715i, true);
            m42461a(c8755iM40715i, jSONObject, -1, 7, sb.toString());
        } catch (Exception unused) {
            C8782a c8782a2 = c8755iM40715i.f38851i;
            if (c8782a2 != null) {
                c8782a2.m40788cp(false);
            }
            C9615vf.m46059vf(m42476vf(C7321l.getContext(), Uri.parse(BaseConstants.MARKET_PREFIX + str), c8755iM40715i), c8755iM40715i, true);
            m42461a(c8755iM40715i, jSONObject, 2, 7, BaseConstants.MARKET_PREFIX + str);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m42494vf(@NonNull Activity activity, @NonNull String str, @NonNull HashMap<String, String> map) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(BaseConstants.MARKET_PREFIX + str));
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        intent.putExtra(RemoteMessageConst.MessageBody.PARAM, map);
        String strM33783fo = C7734i.m33783fo();
        if (C9031ju.m42398i(C7321l.getContext(), strM33783fo)) {
            intent.setPackage(strM33783fo);
        }
        if (!C9031ju.m42421vf(C7321l.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            C7985t.m35686vf().mo30835vf(e, "start v1");
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m42467i(final Context context, final C8755i c8755i, final String str) {
        C8273i.m37763vf().m37771vf(new Runnable() { // from class: com.byazt.my.y.5
            @Override // java.lang.Runnable
            public void run() {
                C9615vf.m46059vf(C9037y.m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObjectM30801g = C7321l.m30801g();
                    Thread.sleep(jSONObjectM30801g.optInt("m2_delay_millis", 1000));
                    C10206vf.m49839vf().m49846vf(context, true);
                    C10203a c10203a = new C10203a();
                    c10203a.f46143vf = 1;
                    c10203a.f46139a = 0;
                    String strM33802vf = C7735t.m33802vf(jSONObjectM30801g.optString("v"), jSONObjectM30801g.optString("s"));
                    c10203a.f46142t = String.format(strM33802vf, str);
                    C10206vf.m49839vf().m49844vf(c10203a, (InterfaceC10204dt) null);
                    C10206vf.m49839vf().m49840a();
                    C9037y.m42461a(c8755i, jSONObject, -1, 2, String.format(strM33802vf, str));
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                    C9037y.m42461a(c8755i, jSONObject, 1, 2, BaseConstants.MARKET_PREFIX + str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: w */
    private static void m42496w(final Context context, final C8755i c8755i, final String str) {
        C8273i.m37763vf().m37771vf(new Runnable() { // from class: com.byazt.my.y.6
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectM30801g = C7321l.m30801g();
                final JSONObject jSONObject = new JSONObject();
                try {
                    String strOptString = jSONObjectM30801g.optString("s");
                    String strM33802vf = C7735t.m33802vf(jSONObjectM30801g.optString("bw"), strOptString);
                    String strM33802vf2 = C7735t.m33802vf(jSONObjectM30801g.optString("bx"), strOptString);
                    String strM33802vf3 = C7735t.m33802vf(jSONObjectM30801g.optString("by"), strOptString);
                    Uri.Builder builder = new Uri.Builder();
                    builder.scheme("https").authority(strM33802vf).appendPath(strM33802vf2).appendQueryParameter(strM33802vf3, str);
                    C7321l.m30798dt().mo46897vf("GET", builder.build().toString(), null, new InterfaceC10577tn() { // from class: com.byazt.my.y.6.1
                        @Override // com.byazt.p756ww.InterfaceC10577tn
                        /* JADX INFO: renamed from: vf */
                        public void mo35211vf(String str2) {
                            if (!TextUtils.isEmpty(str2)) {
                                String strM42469t = C9037y.m42469t(str2);
                                if (!TextUtils.isEmpty(strM42469t)) {
                                    String strM42465dt = C9037y.m42465dt(strM42469t);
                                    if (!TextUtils.isEmpty(strM42465dt)) {
                                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                        C9037y.m42459a(context, c8755i, str, strM42465dt);
                                        return;
                                    }
                                }
                            }
                            C9615vf.m46059vf(C9037y.m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
                            C9037y.m42461a(c8755i, jSONObject, 10, 9, BaseConstants.MARKET_PREFIX + str);
                        }

                        @Override // com.byazt.p756ww.InterfaceC10577tn
                        /* JADX INFO: renamed from: vf */
                        public void mo35212vf(Throwable th) {
                            C9615vf.m46059vf(C9037y.m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
                            C9031ju.m42418vf(jSONObject, "ttdownloader_message", th != null ? th.getMessage() : "null");
                            C9037y.m42461a(c8755i, jSONObject, 11, 9, BaseConstants.MARKET_PREFIX + str);
                        }
                    });
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                    C9037y.m42461a(c8755i, jSONObject, 4, 9, BaseConstants.MARKET_PREFIX + str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: mj */
    private static void m42468mj(Context context, C8755i c8755i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.m78438vf(str, c8755i.f38853vf);
        } catch (Exception unused) {
            C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
            m42461a(c8755i, jSONObject, 13, 10, BaseConstants.MARKET_PREFIX + str);
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m42497y(final Context context, final C8755i c8755i, final String str) {
        C8273i.m37763vf().m37771vf(new Runnable() { // from class: com.byazt.my.y.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectM30801g = C7321l.m30801g();
                String strOptString = jSONObjectM30801g.optString("s");
                final JSONObject jSONObject = new JSONObject();
                String strM33802vf = C7735t.m33802vf(jSONObjectM30801g.optString("x"), strOptString);
                JSONObject jSONObject2 = new JSONObject();
                C9031ju.m42418vf(jSONObject2, "t", "v");
                C9031ju.m42418vf(jSONObject2, "p", str);
                byte[] bytes = jSONObject2.toString().getBytes();
                C7321l.m30798dt().mo46898vf(strM33802vf, C7321l.m30804jq().mo46884vf(bytes, bytes.length), "application/octet-stream;tt-data=a", 0, new InterfaceC10577tn() { // from class: com.byazt.my.y.7.1
                    @Override // com.byazt.p756ww.InterfaceC10577tn
                    /* JADX INFO: renamed from: vf */
                    public void mo35211vf(String str2) {
                        AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                        C9037y.m42460a(context, str, str2, c8755i, jSONObject);
                    }

                    @Override // com.byazt.p756ww.InterfaceC10577tn
                    /* JADX INFO: renamed from: vf */
                    public void mo35212vf(Throwable th) {
                        C9615vf.m46059vf(C9037y.m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
                        C9031ju.m42418vf(jSONObject, "ttdownloader_message", th != null ? th.getMessage() : "null");
                        C9037y.m42461a(c8755i, jSONObject, 7, 5, BaseConstants.MARKET_PREFIX + str);
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private static void m42466g(Context context, C8755i c8755i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.m78439vf(str, c8755i.f38853vf, BaseConstants.VIVO_MARKET_NEED_COMMENT);
        } catch (Exception unused) {
            C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
            m42461a(c8755i, jSONObject, 9, 8, BaseConstants.MARKET_PREFIX + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m42460a(Context context, String str, String str2, @NonNull C8755i c8755i, @NonNull JSONObject jSONObject) {
        C9031ju.m42418vf(jSONObject, "ttdownloader_type", (Object) 5);
        try {
            String strM33801vf = C7735t.m33801vf(new JSONObject(str2).optString("a"));
            if (!TextUtils.isEmpty(strM33801vf)) {
                TTDelegateActivity.m78440vf(str, c8755i.f38853vf, strM33801vf, jSONObject);
                return;
            }
            C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
            m42461a(c8755i, jSONObject, 5, 5, BaseConstants.MARKET_PREFIX + str);
        } catch (Exception unused) {
            C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
            m42461a(c8755i, jSONObject, 6, 5, BaseConstants.MARKET_PREFIX + str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42486vf(@NonNull Activity activity, String str, long j, String str2, String str3) {
        JSONObject jSONObject;
        int i;
        try {
            jSONObject = new JSONObject(str3);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        try {
            JSONObject jSONObjectM30801g = C7321l.m30801g();
            boolean zM33812vf = C7736vf.m33812vf(jSONObjectM30801g, activity, C7735t.m33802vf(jSONObjectM30801g.optString("bg"), jSONObjectM30801g.optString("s")));
            HashMap<String, String> mapM42390a = C9031ju.m42390a(new JSONObject(str2));
            if (!zM33812vf || mapM42390a.isEmpty() || !m42494vf(activity, str, mapM42390a)) {
                if (zM33812vf) {
                    i = mapM42390a.isEmpty() ? 1 : 2;
                } else {
                    i = 3;
                }
                m42461a(c8755iM40715i, jSONObject, i, 5, BaseConstants.MARKET_PREFIX + str);
                C9615vf.m46059vf(m42475vf((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
                return;
            }
            m42461a(c8755iM40715i, jSONObject, -1, 5, BaseConstants.MARKET_PREFIX + str);
            C9615vf.m46062vf("am_v1", jSONObject, c8755iM40715i, true);
        } catch (Exception unused2) {
            C9615vf.m46059vf(m42475vf(C7321l.getContext(), Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
            m42461a(c8755iM40715i, jSONObject, 4, 5, BaseConstants.MARKET_PREFIX + str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42485vf(@NonNull Activity activity, String str, long j, String str2) {
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectM30801g = C7321l.m30801g();
        String strM33802vf = C7735t.m33802vf(jSONObjectM30801g.optString("bv"), jSONObjectM30801g.optString("s"));
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("market").authority(BaseConstants.MARKET_URI_AUTHORITY_DETAIL).appendQueryParameter("id", str);
        if (!TextUtils.isEmpty(strM33802vf)) {
            builder.appendQueryParameter(strM33802vf, str2);
        }
        if (m42493vf(activity, builder.build())) {
            m42461a(c8755iM40715i, jSONObject, -1, 8, BaseConstants.MARKET_PREFIX + str);
            C9615vf.m46062vf("am_v2", jSONObject, c8755iM40715i, true);
            return;
        }
        m42461a(c8755iM40715i, jSONObject, 2, 8, BaseConstants.MARKET_PREFIX + str);
        C9615vf.m46059vf(m42475vf((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42493vf(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        String strM33783fo = C7734i.m33783fo();
        if (C9031ju.m42398i(C7321l.getContext(), strM33783fo)) {
            intent.setPackage(strM33783fo);
        }
        if (!C9031ju.m42421vf(C7321l.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            C7985t.m35686vf().mo30835vf(e, "start v2");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42462a(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        String strM33783fo = C7734i.m33783fo();
        if (C9031ju.m42398i(C7321l.getContext(), strM33783fo)) {
            intent.setPackage(strM33783fo);
        }
        if (!C9031ju.m42421vf(C7321l.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            C7985t.m35686vf().mo30835vf(e, "start HM1");
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m42471t(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        String strM33783fo = C7734i.m33783fo();
        if (C9031ju.m42398i(C7321l.getContext(), strM33783fo)) {
            intent.setPackage(strM33783fo);
        }
        if (!C9031ju.m42421vf(C7321l.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            C7985t.m35686vf().mo30835vf(e, "start HM2");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m42461a(C8755i c8755i, JSONObject jSONObject, int i, int i2, String str) {
        C9031ju.m42418vf(jSONObject, "error_code", Integer.valueOf(i));
        C9031ju.m42418vf(jSONObject, "ttdownloader_type", Integer.valueOf(i2));
        C9031ju.m42418vf(jSONObject, "rmu", str);
        C9031ju.m42418vf(jSONObject, C7734i.m33783fo(), Integer.valueOf(C9031ju.m42388a(C7321l.getContext(), C7734i.m33783fo())));
        C8962vf.m41961vf().m41969a("am_result", jSONObject, c8755i);
    }

    /* JADX INFO: renamed from: a */
    public static C8756mj m42455a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return new C8756mj(4, 11);
        }
        if (context == null) {
            context = C7321l.getContext();
        }
        Intent intentM42399mj = C9031ju.m42399mj(context, str);
        if (intentM42399mj == null) {
            return new C8756mj(4, 22);
        }
        intentM42399mj.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        try {
            context.startActivity(intentM42399mj);
            return new C8756mj(3);
        } catch (Exception unused) {
            return new C8756mj(4, 23);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8756mj m42479vf(Context context, String str, InterfaceC8783vf interfaceC8783vf) {
        Intent intentM42473vf = m42473vf(context, interfaceC8783vf, str, 1, (String) null);
        if (intentM42473vf != null) {
            C9032l.m42428vf().m42430vf(f40161vf, "tryOpenByPackage", "成功构造了跳转中转Activity的intent");
            C8756mj c8756mjM42480vf = m42480vf(intentM42473vf, true, context, str, interfaceC8783vf);
            if (c8756mjM42480vf.getType() == 3) {
                return c8756mjM42480vf;
            }
        }
        Intent intentM42399mj = C9031ju.m42399mj(context, str);
        if (intentM42399mj == null) {
            return new C8756mj(4, 22);
        }
        return m42480vf(intentM42399mj, false, context, str, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: vf */
    private static C8756mj m42480vf(Intent intent, boolean z, Context context, String str, InterfaceC8783vf interfaceC8783vf) {
        if (C7321l.m30801g().optInt("open_package_mode") == 1 && C7321l.m30806l() != null && C7321l.m30806l().mo46885vf() && interfaceC8783vf.mo40676cz() && !z) {
            TTDelegateActivity.m78424a(str, interfaceC8783vf);
            return new C8756mj(3);
        }
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        try {
            context.startActivity(intent);
            return new C8756mj(3);
        } catch (Exception e) {
            if (z) {
                C9032l.m42428vf().m42429a(f40161vf, "realTryOpenByPackage", "调起中转Activity出现异常，可能是没接转化SDK，回退普通调起" + e.getMessage());
                return new C8756mj(8, 23);
            }
            C9032l.m42428vf().m42429a(f40161vf, "realTryOpenByPackage", "包名调起失败了，抛出异常" + e.getMessage());
            return new C8756mj(4, 23);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8756mj m42482vf(String str, InterfaceC8783vf interfaceC8783vf) {
        return m42479vf(C7321l.getContext(), str, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: a */
    public static C8756mj m42456a(String str, InterfaceC8783vf interfaceC8783vf) {
        if (TextUtils.isEmpty(str)) {
            return new C8756mj(2, 21);
        }
        Context context = C7321l.getContext();
        String packageName = interfaceC8783vf.mo40688ot().getPackageName();
        if (!TextUtils.isEmpty(packageName)) {
            C9032l.m42428vf().m42430vf(f40161vf, "tryOpenByUrl", "获取到跳转中转Activity的intent");
            Intent intentM42473vf = m42473vf(context, interfaceC8783vf, packageName, 2, str);
            if (intentM42473vf != null) {
                C8756mj c8756mjM42474vf = m42474vf(context, intentM42473vf, interfaceC8783vf, true, str);
                if (c8756mjM42474vf.getType() == 1) {
                    return c8756mjM42474vf;
                }
            }
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        if (C8187vf.m37100t().m37119vf("fix_app_link_flag")) {
            intent.addFlags(TTAdConstant.KEY_CLICK_AREA);
        }
        return m42474vf(context, intent, interfaceC8783vf, false, str);
    }

    /* JADX INFO: renamed from: vf */
    private static C8756mj m42474vf(Context context, Intent intent, InterfaceC8783vf interfaceC8783vf, boolean z, String str) {
        if (context == null) {
            context = C7321l.getContext();
        }
        if (C9031ju.m42392a(context, intent)) {
            if (C7321l.m30801g().optInt("open_url_mode") == 0 && C7321l.m30806l() != null && C7321l.m30806l().mo46885vf() && interfaceC8783vf.mo40676cz() && !z) {
                TTDelegateActivity.m78441vf(str, interfaceC8783vf);
                return new C8756mj(1);
            }
            try {
                context.startActivity(intent);
                return new C8756mj(1);
            } catch (Exception e) {
                if (z) {
                    C9032l.m42428vf().m42429a(f40161vf, "realTryOpenByUrl", "商店直投注入clickId优化url调起场景，抛出异常，没接转化SDK，回退普通调起" + e.getMessage());
                    return new C8756mj(9);
                }
                C9032l.m42428vf().m42429a(f40161vf, "realTryOpenByUrl", "url调起失败了，抛出异常" + e.getMessage());
                return new C8756mj(2);
            }
        }
        return new C8756mj(2, 24);
    }

    /* JADX INFO: renamed from: vf */
    public static C8756mj m42481vf(@NonNull C8782a c8782a, String str, String str2) {
        C8756mj c8756mjM42456a = m42456a(str, c8782a);
        return (C9616w.m46078vf(c8782a) && c8756mjM42456a.getType() == 2) ? m42482vf(str2, c8782a) : c8756mjM42456a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m42459a(Context context, @NonNull C8755i c8755i, @NonNull String str, @NonNull String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.m78423a(str, c8755i.f38853vf, str2);
        } catch (Exception unused) {
            C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755i, true);
            m42461a(c8755i, jSONObject, 12, 9, BaseConstants.MARKET_PREFIX + str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42458a(@NonNull Activity activity, String str, long j, String str2) {
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectM30801g = C7321l.m30801g();
        String strOptString = jSONObjectM30801g.optString("s");
        String strM33802vf = C7735t.m33802vf(jSONObjectM30801g.optString("bz"), strOptString);
        String strM33802vf2 = C7735t.m33802vf(jSONObjectM30801g.optString("ca"), strOptString);
        String strM33802vf3 = C7735t.m33802vf(jSONObjectM30801g.optString("cb"), strOptString);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(BaseConstants.MARKET_SCHEME_HW_HONOR).authority(PackageConstants.SERVICES_PACKAGE_APPMARKET);
        if (!TextUtils.isEmpty(strM33802vf)) {
            builder.appendQueryParameter(strM33802vf, str2);
        }
        if (!TextUtils.isEmpty(strM33802vf2) && !TextUtils.isEmpty(strM33802vf3)) {
            builder.appendQueryParameter(strM33802vf2, strM33802vf3);
        }
        if (m42462a(activity, builder.build())) {
            m42461a(c8755iM40715i, jSONObject, -1, 9, BaseConstants.MARKET_PREFIX + str);
            C9615vf.m46062vf("am_hr", jSONObject, c8755iM40715i, true);
            return;
        }
        m42461a(c8755iM40715i, jSONObject, 2, 9, BaseConstants.MARKET_PREFIX + str);
        C9615vf.m46059vf(m42475vf((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42484vf(@NonNull Activity activity, String str, long j) {
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectM30801g = C7321l.m30801g();
        String strOptString = jSONObjectM30801g.optString("s");
        String strM33802vf = C7735t.m33802vf(jSONObjectM30801g.optString("ca"), strOptString);
        String strM33802vf2 = C7735t.m33802vf(jSONObjectM30801g.optString("cc"), strOptString);
        StringBuilder sb = new StringBuilder(BaseConstants.MARKET_PREFIX);
        if (!TextUtils.isEmpty(strM33802vf) && !TextUtils.isEmpty(strM33802vf2)) {
            sb.append(str);
            sb.append("&");
            sb.append(strM33802vf);
            sb.append("=");
            sb.append(strM33802vf2);
        }
        if (m42471t(activity, Uri.parse(sb.toString()))) {
            m42461a(c8755iM40715i, jSONObject, -1, 10, BaseConstants.MARKET_PREFIX + str);
            C9615vf.m46062vf("am_hr2", jSONObject, c8755iM40715i, true);
            return;
        }
        m42461a(c8755iM40715i, jSONObject, 2, 10, BaseConstants.MARKET_PREFIX + str);
        C9615vf.m46059vf(m42475vf((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42488vf(@NonNull Context context, String str, long j) {
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        JSONObject jSONObject = new JSONObject();
        DownloadController downloadController = c8755iM40715i.f38850dt;
        if (downloadController instanceof AdDownloadController) {
            boolean zEnableOppoAutoDownload = ((AdDownloadController) downloadController).enableOppoAutoDownload();
            HashMap map = new HashMap();
            map.put("is_button", Boolean.valueOf(zEnableOppoAutoDownload));
            C9031ju.m42418vf(jSONObject, "is_button", Boolean.valueOf(zEnableOppoAutoDownload));
            DownloadMarketInterceptor downloadMarketInterceptor = ((AdDownloadController) c8755iM40715i.f38850dt).getDownloadMarketInterceptor();
            if (downloadMarketInterceptor != null) {
                Map<String, Object> mapInterceptObmMarket = downloadMarketInterceptor.interceptObmMarket(map);
                if (mapInterceptObmMarket != null && mapInterceptObmMarket.get("convert_result") != null && Boolean.parseBoolean(mapInterceptObmMarket.get("convert_result").toString())) {
                    m42461a(c8755iM40715i, jSONObject, -1, 11, BaseConstants.MARKET_PREFIX + str);
                    C9615vf.m46062vf("am_kllk4", jSONObject, c8755iM40715i, true);
                    return;
                }
                m42461a(c8755iM40715i, jSONObject, 15, 11, BaseConstants.MARKET_PREFIX + str);
                C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
                return;
            }
            m42461a(c8755iM40715i, jSONObject, 15, 11, BaseConstants.MARKET_PREFIX + str);
            C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
            return;
        }
        m42461a(c8755iM40715i, jSONObject, 15, 11, BaseConstants.MARKET_PREFIX + str);
        C9615vf.m46059vf(m42475vf(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), c8755iM40715i, true);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m42472t(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static String m42469t(String str) {
        String strGroup;
        Matcher matcher = Pattern.compile("<input[\\s\\S]*>\\n").matcher(str);
        if (!matcher.find()) {
            strGroup = "";
        } else {
            strGroup = matcher.group();
        }
        if (!strGroup.equals(null) && strGroup.length() > 0) {
            for (String str2 : strGroup.split("\\n")) {
                if (str2.startsWith("<input")) {
                    for (String str3 : str2.split("\\s")) {
                        if (str3.startsWith("value")) {
                            return str3.substring(7, str3.length() - 1);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static String m42465dt(String str) {
        List<String> pathSegments = Uri.parse(str).getPathSegments();
        if (pathSegments.size() > 0) {
            return pathSegments.get(pathSegments.size() - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static Intent m42473vf(Context context, InterfaceC8783vf interfaceC8783vf, String str, int i, String str2) {
        if (!interfaceC8783vf.mo40692t() || interfaceC8783vf.mo40689p() == null || interfaceC8783vf.mo40689p().getDownloadMode() != 2 || interfaceC8783vf.mo40688ot() == null || C9030i.m42383vf(interfaceC8783vf).m37116vf("app_link_market_open_add_info", 0) != 1) {
            return null;
        }
        String strM30708t = C7317g.m30708t(interfaceC8783vf.mo40688ot());
        String strM30707dt = C7317g.m30707dt(interfaceC8783vf.mo40688ot());
        Intent intent = new Intent();
        intent.setClassName(str, AdBaseConstants.MARKET_OPEN_BRIDGE_ACTIVITY);
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        if (TextUtils.isEmpty(strM30708t) || resolveInfoResolveActivity == null) {
            return null;
        }
        intent.putExtra("click_id", strM30708t);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        if (!TextUtils.isEmpty(strM30707dt)) {
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_EXTRA, strM30707dt);
        }
        if (i == 2 && !TextUtils.isEmpty(str2)) {
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str2);
        }
        return intent;
    }
}
