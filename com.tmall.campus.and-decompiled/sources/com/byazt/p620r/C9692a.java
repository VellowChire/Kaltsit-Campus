package com.byazt.p620r;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.provider.FontsContractCompat;
import com.byazt.p251a.AbstractC6936vf;
import com.byazt.p251a.C6927a;
import com.byazt.p251a.C6928dt;
import com.byazt.p293c.JumpUnknownSourceActivity;
import com.byazt.p360f.C7734i;
import com.byazt.p360f.C7735t;
import com.byazt.p360f.C7736vf;
import com.byazt.p384gb.HandlerC7960y;
import com.byazt.p425hx.C8187vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p545nl.C9151a;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.r.a */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 63})
public class C9692a {

    /* JADX INFO: renamed from: a */
    public static t f43434a = null;

    /* JADX INFO: renamed from: t */
    public static vf f43435t = null;

    /* JADX INFO: renamed from: vf */
    public static final String f43436vf = "a";

    /* JADX INFO: renamed from: com.byazt.r.a$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        boolean mo46279vf(@NonNull Context context);
    }

    /* JADX INFO: renamed from: com.byazt.r.a$t */
    public interface t {
        /* JADX INFO: renamed from: vf */
        void mo37801vf(DownloadInfo downloadInfo, C9697vf c9697vf);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46275vf(Context context, DownloadInfo downloadInfo, Intent intent, boolean z) {
        JSONArray jSONArrayM37113i = C8187vf.m37102vf(downloadInfo.getId()).m37113i("ah_plans");
        if (jSONArrayM37113i == null) {
            return false;
        }
        int length = jSONArrayM37113i.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayM37113i.optJSONObject(i2);
            if (C7736vf.m33811vf(jSONObjectOptJSONObject) && m46274vf(context, downloadInfo, intent, jSONObjectOptJSONObject, z)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f6 A[PHI: r15
  0x00f6: PHI (r15v13 com.byazt.r.vf) = (r15v2 com.byazt.r.vf), (r15v8 com.byazt.r.vf), (r15v14 com.byazt.r.vf) binds: [B:90:0x0168, B:80:0x0140, B:61:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018c  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m46274vf(Context context, DownloadInfo downloadInfo, Intent intent, JSONObject jSONObject, boolean z) {
        C8187vf c8187vfM37104vf;
        C9697vf c9697vfM46260vf;
        boolean zM46276vf = false;
        if (jSONObject != null && downloadInfo != null) {
            C9697vf c9697vf = new C9697vf();
            String strOptString = jSONObject.optString("type");
            if (!TextUtils.isEmpty(strOptString)) {
                c8187vfM37104vf = C8187vf.m37104vf(downloadInfo);
                c9697vf.f43576vf = strOptString;
                strOptString.hashCode();
                switch (strOptString) {
                    case "plan_a":
                    case "plan_e":
                        if (!downloadInfo.isSavePathRedirected()) {
                            c9697vf.f43572a = downloadInfo.getAntiHijackErrorCode(-1);
                        } else {
                            c9697vfM46260vf = m46260vf(jSONObject, c8187vfM37104vf);
                            if (c9697vfM46260vf.f43572a != 0) {
                                c9697vf = c9697vfM46260vf;
                            } else if (strOptString.equals("plan_f") && TextUtils.isEmpty(downloadInfo.getDBJsonString("file_content_uri"))) {
                                c9697vf.f43572a = downloadInfo.getAntiHijackErrorCode(10);
                            } else {
                                zM46276vf = m46276vf(context, downloadInfo, jSONObject, c9697vf);
                            }
                        }
                        if (zM46276vf) {
                            downloadInfo.getTempCacheData().put("ah_attempt", c9697vf.m46492vf());
                        }
                        if (f43434a != null) {
                            downloadInfo.getTempCacheData().put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent);
                            f43434a.mo37801vf(downloadInfo, c9697vf);
                            break;
                        }
                        break;
                    case "plan_b":
                        c9697vfM46260vf = m46260vf(jSONObject, c8187vfM37104vf);
                        if (c9697vfM46260vf.f43572a == 0) {
                            if (!downloadInfo.isSavePathRedirected()) {
                                c9697vf.f43572a = downloadInfo.getAntiHijackErrorCode(-1);
                            } else {
                                zM46276vf = m46252a(context, downloadInfo, jSONObject, c9697vf);
                            }
                        }
                        if (zM46276vf) {
                        }
                        if (f43434a != null) {
                        }
                        break;
                    case "plan_c":
                        if ((jSONObject.optInt("enable_for_all", 0) == 1 || z) && jSONObject.optInt("show_unknown_source_on_startup") != 1) {
                            zM46276vf = m46272vf(context, intent, jSONObject, downloadInfo.getId(), c9697vf);
                        }
                        if (zM46276vf) {
                        }
                        if (f43434a != null) {
                        }
                        break;
                    case "plan_d":
                        c9697vf.f43576vf = "plan_d";
                        if (!C7734i.m33782dt()) {
                            c9697vf.f43572a = 2;
                        } else {
                            try {
                                C9696t.m46467vf(context, intent);
                                c9697vf.f43572a = 0;
                                zM46276vf = true;
                            } catch (Throwable th) {
                                c9697vf.f43572a = 4;
                                c9697vf.f43575t = th.toString();
                            }
                        }
                        if (zM46276vf) {
                        }
                        if (f43434a != null) {
                        }
                        break;
                    case "plan_f":
                        break;
                    case "plan_g":
                        c9697vfM46260vf = m46247a(jSONObject, c8187vfM37104vf);
                        if (c9697vfM46260vf.f43572a == 0) {
                            zM46276vf = m46277vf(context, downloadInfo, jSONObject, c9697vf, c8187vfM37104vf);
                        }
                        if (zM46276vf) {
                        }
                        if (f43434a != null) {
                        }
                        break;
                    case "plan_h":
                        String strM33802vf = C7735t.m33802vf(c8187vfM37104vf.m37114t("bh"), c8187vfM37104vf.m37114t("s"));
                        C9697vf c9697vfM46261vf = m46261vf(jSONObject, strM33802vf, context, c8187vfM37104vf);
                        if (c9697vfM46261vf.f43572a != 0) {
                            c9697vf = c9697vfM46261vf;
                        } else {
                            String packageName = context.getPackageName();
                            if (C7736vf.m33812vf(C8187vf.m37098a(), context, strM33802vf)) {
                                try {
                                    C9696t.m46467vf(context, intent);
                                    c9697vf.f43572a = 0;
                                    zM46276vf = true;
                                } catch (Throwable th2) {
                                    try {
                                        c9697vf.f43572a = 1;
                                        c9697vf.f43575t = th2.toString();
                                    } finally {
                                        C7736vf.m33812vf(C8187vf.m37098a(), context, packageName);
                                    }
                                }
                            } else {
                                c9697vf.f43572a = 11;
                            }
                        }
                        if (zM46276vf) {
                        }
                        if (f43434a != null) {
                        }
                        break;
                    default:
                        if (zM46276vf) {
                        }
                        if (f43434a != null) {
                        }
                        break;
                }
            }
        }
        return zM46276vf;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m46277vf(Context context, @NonNull DownloadInfo downloadInfo, JSONObject jSONObject, @NonNull C9697vf c9697vf, C8187vf c8187vf) {
        String strOptString = jSONObject.optString("type");
        c9697vf.f43576vf = strOptString;
        Intent intentMo26484a = C6928dt.m26485vf(context, "vbi", jSONObject, downloadInfo).mo26484a();
        StringBuilder sb = new StringBuilder();
        try {
        } catch (Throwable th) {
            sb.append(strOptString);
            sb.append(" startActivity failed : ");
            sb.append(m46262vf(th));
            m46267vf(c9697vf, 1);
        }
        if (!m46251a(context, intentMo26484a)) {
            c9697vf.f43575t = sb.toString();
        } else {
            c9697vf.f43572a = 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m46276vf(Context context, DownloadInfo downloadInfo, JSONObject jSONObject, C9697vf c9697vf) {
        String str;
        boolean z;
        if (context != null && jSONObject != null) {
            String strOptString = jSONObject.optString("device_plans");
            c9697vf.f43574i = strOptString;
            if (!TextUtils.isEmpty(strOptString)) {
                String[] strArrSplit = strOptString.split(SymbolExpUtil.SYMBOL_COMMA);
                String savePath = downloadInfo.getSavePath();
                if (TextUtils.isEmpty(savePath)) {
                    return false;
                }
                File file = new File(savePath);
                StringBuilder sb = new StringBuilder();
                int length = strArrSplit.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        str = null;
                        z = false;
                        break;
                    }
                    str = strArrSplit[i2];
                    AbstractC6936vf abstractC6936vfM26485vf = C6928dt.m26485vf(context, str, jSONObject, downloadInfo);
                    if (abstractC6936vfM26485vf != null) {
                        Intent intentMo26484a = abstractC6936vfM26485vf.mo26484a();
                        if (intentMo26484a != null) {
                            if (m46278vf(file, downloadInfo, jSONObject)) {
                                z = true;
                                try {
                                    m46273vf(context, intentMo26484a, false);
                                    break;
                                } catch (Throwable th) {
                                    sb.append(str);
                                    sb.append(" startActivity failed : ");
                                    sb.append(m46262vf(th));
                                    m46267vf(c9697vf, 1);
                                }
                            } else {
                                m46267vf(c9697vf, 6);
                                sb.append(str);
                                sb.append(" createDescFile failed! ");
                            }
                        } else {
                            m46267vf(c9697vf, 3);
                            sb.append(str);
                            sb.append(" resolveActivity failed! ");
                        }
                    }
                    sb.append("  ");
                    i2++;
                }
                if (!z) {
                    c9697vf.f43575t = sb.toString();
                } else {
                    c9697vf.f43573dt = str;
                    c9697vf.f43572a = 0;
                }
                return z;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m46252a(Context context, @NonNull DownloadInfo downloadInfo, JSONObject jSONObject, @NonNull C9697vf c9697vf) {
        if (context != null && jSONObject != null) {
            String savePath = downloadInfo.getSavePath();
            if (TextUtils.isEmpty(savePath)) {
                return false;
            }
            c9697vf.f43573dt = "custom";
            AbstractC6936vf abstractC6936vfM26485vf = C6928dt.m26485vf(context, "custom", jSONObject, downloadInfo);
            if (abstractC6936vfM26485vf == null || !abstractC6936vfM26485vf.m26490vf()) {
                c9697vf.f43572a = 3;
            } else {
                Intent intentMo26484a = abstractC6936vfM26485vf.mo26484a();
                if (intentMo26484a == null) {
                    return false;
                }
                if (m46278vf(new File(savePath), downloadInfo, jSONObject)) {
                    if (m46251a(context, intentMo26484a)) {
                        c9697vf.f43572a = 0;
                        return true;
                    }
                    c9697vf.f43572a = 1;
                } else {
                    c9697vf.f43572a = 6;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static int m46258vf(@NonNull C8187vf c8187vf) {
        if (c8187vf.m37112dt("download_dir") == null || !(!TextUtils.isEmpty(r0.optString("dir_name")))) {
            return 5;
        }
        if (!C8187vf.m37100t().m37119vf("get_download_info_by_list")) {
            return 4;
        }
        JSONArray jSONArrayM37113i = c8187vf.m37113i("ah_plans");
        int i2 = -1;
        if (jSONArrayM37113i != null) {
            int length = jSONArrayM37113i.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayM37113i.optJSONObject(i3);
                if (C7736vf.m33811vf(jSONObjectOptJSONObject)) {
                    String strOptString = jSONObjectOptJSONObject.optString("type");
                    if ("plan_a".equals(strOptString) || "plan_b".equals(strOptString) || "plan_e".equals(strOptString) || "plan_f".equals(strOptString)) {
                        i2 = m46260vf(jSONObjectOptJSONObject, c8187vf).f43572a;
                        if (i2 == 0) {
                            return 0;
                        }
                    } else if ("plan_d".equalsIgnoreCase(strOptString) || "plan_h".equalsIgnoreCase(strOptString) || ("plan_g".equalsIgnoreCase(strOptString) && (i2 = m46247a(jSONObjectOptJSONObject, c8187vf).f43572a) == 0)) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static C9697vf m46260vf(JSONObject jSONObject, C8187vf c8187vf) {
        C9697vf c9697vf = new C9697vf();
        if (jSONObject == null) {
            return c9697vf;
        }
        String strOptString = jSONObject.optString("type");
        c9697vf.f43576vf = strOptString;
        if ("plan_b".equals(strOptString)) {
            c9697vf.f43574i = "custom";
            if (C6928dt.m26486vf(C9018t.m42238k(), "custom", jSONObject, c8187vf)) {
                c9697vf.f43572a = 0;
                return c9697vf;
            }
            m46267vf(c9697vf, 3);
        } else {
            String strOptString2 = jSONObject.optString("device_plans");
            c9697vf.f43574i = strOptString2;
            if (!TextUtils.isEmpty(strOptString2)) {
                for (String str : strOptString2.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    if (C6928dt.m26486vf(C9018t.m42238k(), str, jSONObject, c8187vf)) {
                        c9697vf.f43572a = 0;
                        return c9697vf;
                    }
                    m46267vf(c9697vf, 3);
                }
            }
        }
        return c9697vf;
    }

    /* JADX INFO: renamed from: a */
    public static C9697vf m46247a(JSONObject jSONObject, C8187vf c8187vf) {
        C9697vf c9697vf = new C9697vf();
        if (jSONObject == null) {
            return c9697vf;
        }
        c9697vf.f43576vf = jSONObject.optString("type");
        c9697vf.f43574i = "vbi";
        if (C6928dt.m26486vf(C9018t.m42238k(), "vbi", jSONObject, c8187vf)) {
            c9697vf.f43572a = 0;
        } else {
            m46267vf(c9697vf, 3);
        }
        return c9697vf;
    }

    /* JADX INFO: renamed from: vf */
    public static C9697vf m46261vf(JSONObject jSONObject, String str, Context context, C8187vf c8187vf) {
        C9697vf c9697vf = new C9697vf();
        if (jSONObject != null && C7734i.m33794t()) {
            c9697vf.f43576vf = jSONObject.optString("type");
            if (c8187vf.m37116vf(NotificationStyle.BANNER_IMAGE_URL, 0) == 1) {
                c9697vf.f43572a = 0;
                return c9697vf;
            }
            if (m46269vf(context)) {
                c9697vf.f43572a = 2;
            } else if (C7736vf.m33807vf(str) != null) {
                c9697vf.f43572a = 0;
            } else {
                c9697vf.f43572a = 9;
            }
        }
        return c9697vf;
    }

    /* JADX INFO: renamed from: vf */
    private static void m46267vf(C9697vf c9697vf, int i2) {
        int i3 = c9697vf.f43572a;
        if (i3 != -1) {
            c9697vf.f43572a = (i3 * 10) + i2;
        } else {
            c9697vf.f43572a = i2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m46278vf(File file, DownloadInfo downloadInfo, @NonNull JSONObject jSONObject) {
        if (file == null) {
            return false;
        }
        String path = file.getPath();
        JSONObject jSONObjectM37112dt = C8187vf.m37102vf(downloadInfo.getId()).m37112dt("download_dir");
        File file2 = null;
        String strOptString = jSONObjectM37112dt != null ? jSONObjectM37112dt.optString("ins_desc") : null;
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString)) {
            file2 = new File(path + File.separator + strOptString);
        }
        if (file2 == null) {
            return true;
        }
        try {
            if (!file2.createNewFile()) {
                return true;
            }
            file2.deleteOnExit();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46272vf(Context context, @Nullable Intent intent, JSONObject jSONObject, int i2, @Nullable C9697vf c9697vf) {
        if (context != null && jSONObject != null) {
            long jOptLong = jSONObject.optLong("jump_interval", 0L);
            if (jOptLong <= 0) {
                return false;
            }
            SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(context, "sp_ah_config", 0);
            if ((System.currentTimeMillis() - sharedPreferencesM42942a.getLong("last_jump_unknown_source_time", 0L)) / 60000 >= jOptLong && !m46269vf(context)) {
                sharedPreferencesM42942a.edit().putLong("last_jump_unknown_source_time", System.currentTimeMillis()).apply();
                if (jSONObject.optInt("show_unknown_source_dialog", 0) == 1) {
                    Intent intent2 = new Intent(context, (Class<?>) JumpUnknownSourceActivity.class);
                    intent2.addFlags(268435456);
                    intent2.putExtra(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent);
                    intent2.putExtra(WeexContainerFragment.KEY_CONFIG, jSONObject.toString());
                    intent2.putExtra("id", i2);
                    try {
                        if (m46273vf(context, intent2, false)) {
                            m46253dt(i2, jSONObject);
                        }
                        return true;
                    } catch (Throwable th) {
                        if (c9697vf != null) {
                            c9697vf.f43572a = 1;
                            c9697vf.f43575t = "tryShowUnknownSourceDialog" + m46262vf(th);
                        }
                        return false;
                    }
                }
                if (m46271vf(context, intent, i2, jSONObject)) {
                    m46256t(i2, jSONObject);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46271vf(Context context, @Nullable Intent intent, int i2, JSONObject jSONObject) {
        try {
            C7734i.m33794t();
            if (context.getApplicationInfo().targetSdkVersion >= 26 && !m46255i(context)) {
                C6927a c6927a = new C6927a(context);
                if (c6927a.m26490vf()) {
                    m46265vf(context, intent, i2, jSONObject, new a() { // from class: com.byazt.r.a.2
                        @Override // com.byazt.p620r.C9692a.a
                        /* JADX INFO: renamed from: vf */
                        public boolean mo46279vf(@NonNull Context context2) {
                            return C9692a.m46255i(context2);
                        }
                    });
                    return m46251a(context, c6927a.mo26484a());
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: com.byazt.r.a$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 474, 125})
    public static class AnonymousClass1 implements a {
        @Override // com.byazt.p620r.C9692a.a
        /* JADX INFO: renamed from: vf */
        public boolean mo46279vf(@NonNull Context context) {
            return C9692a.m46254dt(context);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46269vf(Context context) {
        if (context == null) {
            return true;
        }
        try {
            C7734i.m33794t();
            if (context.getApplicationInfo().targetSdkVersion >= 26) {
                return m46255i(context);
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static boolean m46254dt(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps", 1) > 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 26)
    /* JADX INFO: renamed from: i */
    public static boolean m46255i(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return context.getPackageManager().canRequestPackageInstalls();
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46268vf() {
        return i.f43442vf == 1;
    }

    /* JADX INFO: renamed from: dt */
    private static void m46253dt(int i2, JSONObject jSONObject) {
        int i3 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i3 = 2;
        }
        try {
            jSONObject2.put("scene", i3);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C9018t.m42247oi().mo42305a(i2, "guide_auth_dialog_show", jSONObject2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m46263vf(int i2, JSONObject jSONObject) {
        int i3 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i3 = 2;
        }
        try {
            jSONObject2.put("scene", i3);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C9018t.m42247oi().mo42305a(i2, "guide_auth_dialog_confirm", jSONObject2);
    }

    /* JADX INFO: renamed from: a */
    public static void m46248a(int i2, JSONObject jSONObject) {
        int i3 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i3 = 2;
        }
        try {
            jSONObject2.put("scene", i3);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C9018t.m42247oi().mo42305a(i2, "guide_auth_dialog_cancel", jSONObject2);
    }

    /* JADX INFO: renamed from: t */
    public static void m46256t(int i2, JSONObject jSONObject) {
        int i3 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i3 = 2;
        }
        try {
            jSONObject2.put("scene", i3);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C9018t.m42247oi().mo42305a(i2, "guide_auth_open_setting", jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m46249a(int i2, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scene", z ? 1 : 2);
            jSONObject.put(FontsContractCompat.Columns.RESULT_CODE, z2 ? 1 : 2);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C9018t.m42247oi().mo42305a(i2, "guide_auth_result", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    private static void m46265vf(Context context, Intent intent, int i2, JSONObject jSONObject, a aVar) {
        if (f43435t != null) {
            C10300vf.m50370vf().m50374a(f43435t);
            f43435t = null;
        }
        f43435t = new vf(context, intent, i2, jSONObject, aVar);
        C10300vf.m50370vf().m50379vf(f43435t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m46251a(Context context, Intent intent) {
        return m46273vf(context, intent, true);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46273vf(Context context, Intent intent, boolean z) {
        if (context == null || intent == null) {
            return false;
        }
        if (z) {
            try {
                intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        context.startActivity(intent);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static String m46262vf(Throwable th) {
        String string = th.toString();
        return string.length() > 800 ? string.substring(0, 500) : string;
    }

    /* JADX INFO: renamed from: com.byazt.r.a$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 474, 1767})
    public static class dt implements Callable<Boolean> {

        /* JADX INFO: renamed from: a */
        public final a f43437a;

        /* JADX INFO: renamed from: dt */
        public final long f43438dt;

        /* JADX INFO: renamed from: t */
        public final Handler f43439t;

        /* JADX INFO: renamed from: vf */
        public final Context f43440vf;

        public dt(Handler handler, Context context, a aVar, long j) {
            this.f43440vf = context;
            this.f43437a = aVar;
            this.f43439t = handler;
            this.f43438dt = j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            a aVar;
            try {
                aVar = this.f43437a;
            } catch (Throwable unused) {
            }
            if (aVar != null) {
                long j = this.f43438dt;
                if (j > 0 && j <= 10000) {
                    Context context = this.f43440vf;
                    boolean zMo46279vf = context != null ? aVar.mo46279vf(context) : false;
                    Message messageObtain = Message.obtain();
                    if (zMo46279vf) {
                        messageObtain.what = 2;
                        this.f43439t.sendMessage(messageObtain);
                    } else {
                        messageObtain.what = 1;
                        this.f43439t.sendMessageDelayed(messageObtain, this.f43438dt);
                    }
                    return Boolean.FALSE;
                }
            }
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46266vf(t tVar) {
        f43434a = tVar;
    }

    /* JADX INFO: renamed from: com.byazt.r.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 474, 108})
    public static class vf implements C10300vf.vf {

        /* JADX INFO: renamed from: a */
        public final int f43450a;

        /* JADX INFO: renamed from: t */
        public JSONObject f43451t;

        /* JADX INFO: renamed from: vf */
        public final i f43452vf;

        public vf(Context context, Intent intent, int i, JSONObject jSONObject, a aVar) {
            this.f43451t = jSONObject;
            int iOptInt = jSONObject.optInt("query_interval", 1000);
            this.f43450a = iOptInt;
            this.f43452vf = new i(context, intent, i, aVar, iOptInt);
        }

        @Override // com.byazt.p712v.C10300vf.vf
        /* JADX INFO: renamed from: a */
        public void mo32766a() {
            if (!this.f43452vf.f43444g) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                this.f43452vf.f43448w.sendMessage(messageObtain);
            }
            C10300vf.m50370vf().m50374a(this);
            vf unused = C9692a.f43435t = null;
        }

        @Override // com.byazt.p712v.C10300vf.vf
        /* JADX INFO: renamed from: t */
        public void mo32769t() {
            int iOptInt = this.f43451t.optInt("time_out_second", 20);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            this.f43452vf.f43448w.sendMessage(messageObtain);
            if (iOptInt <= 0 || iOptInt >= 60) {
                return;
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 2;
            this.f43452vf.f43448w.sendMessageDelayed(messageObtain2, iOptInt * 1000);
        }
    }

    /* JADX INFO: renamed from: com.byazt.r.a$i */
    @InterfaceC10114vf(m49241vf = {0, 1, 474, 2274})
    public static class i implements HandlerC7960y.vf {

        /* JADX INFO: renamed from: a */
        public static int f43441a;

        /* JADX INFO: renamed from: vf */
        public static int f43442vf;

        /* JADX INFO: renamed from: dt */
        public final Intent f43443dt;

        /* JADX INFO: renamed from: g */
        public boolean f43444g = false;

        /* JADX INFO: renamed from: i */
        public final a f43445i;

        /* JADX INFO: renamed from: mj */
        public final long f43446mj;

        /* JADX INFO: renamed from: t */
        public final Context f43447t;

        /* JADX INFO: renamed from: w */
        public final Handler f43448w;

        /* JADX INFO: renamed from: y */
        public Future<Boolean> f43449y;

        public i(Context context, Intent intent, int i, a aVar, long j) {
            this.f43447t = context;
            this.f43443dt = intent;
            f43441a = i;
            this.f43445i = aVar;
            this.f43448w = new HandlerC7960y(Looper.getMainLooper(), this);
            this.f43446mj = j;
        }

        @Override // com.byazt.p384gb.HandlerC7960y.vf
        /* JADX INFO: renamed from: vf */
        public void mo32724vf(Message message) {
            if (message != null) {
                int i = message.what;
                if (i == 1) {
                    long j = this.f43446mj;
                    if (j <= 0 || j > 10000) {
                        return;
                    }
                    f43442vf = 1;
                    this.f43449y = C9018t.m42239l().submit(new dt(this.f43448w, this.f43447t, this.f43445i, this.f43446mj));
                    return;
                }
                if (i == 2) {
                    f43442vf = 2;
                    this.f43448w.removeMessages(2);
                    this.f43448w.removeMessages(1);
                    Future<Boolean> future = this.f43449y;
                    if (future != null) {
                        future.cancel(true);
                    }
                    if (!this.f43444g && (Build.VERSION.SDK_INT < 29 || C10300vf.m50370vf().m50375a())) {
                        Intent intent = this.f43443dt;
                        if (intent != null) {
                            C9692a.m46251a(this.f43447t, intent);
                        } else {
                            DownloadInfo downloadInfo = Downloader.getInstance(this.f43447t).getDownloadInfo(f43441a);
                            if (downloadInfo != null && downloadInfo.isDownloadOverStatus()) {
                                C9696t.m46450a(this.f43447t, f43441a, false);
                            }
                        }
                        this.f43444g = true;
                    }
                    C9692a.m46249a(f43441a, this.f43443dt == null, C9692a.m46269vf(this.f43447t));
                }
            }
        }
    }
}
