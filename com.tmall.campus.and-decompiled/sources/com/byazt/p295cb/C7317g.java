package com.byazt.p295cb;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p360f.C7736vf;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p620r.C9692a;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.C9694i;
import com.byazt.p620r.C9696t;
import com.byazt.p620r.C9697vf;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p648sd.C9887a;
import com.byazt.p648sd.C9892vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.IDownloadButtonClickListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7317g {
    /* JADX INFO: renamed from: a */
    public static boolean m30705a(int i) {
        return i == 2 || i == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30713vf(int i) {
        return i == 0 || i == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30714vf(DownloadModel downloadModel) {
        return downloadModel.isAd() && (downloadModel instanceof AdDownloadModel) && downloadModel.getModelType() == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m30706a(DownloadModel downloadModel) {
        return downloadModel != null && downloadModel.getModelType() == 2;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30715vf(DownloadModel downloadModel, IDownloadButtonClickListener iDownloadButtonClickListener) {
        return downloadModel.isAd() && iDownloadButtonClickListener != null;
    }

    /* JADX INFO: renamed from: vf */
    public static int m30709vf(@NonNull C8755i c8755i, boolean z, C9694i c9694i) {
        int iM30710vf;
        if (c9694i == null || TextUtils.isEmpty(c9694i.m46415vf()) || c9694i.getContext() == null) {
            return 0;
        }
        try {
            iM30710vf = m30710vf(c9694i, c9694i.m46415vf());
        } catch (Throwable th) {
            C7321l.m30795c().mo30835vf(th, "redirectSavePathIfPossible");
            iM30710vf = 4;
        }
        c9694i.m46416vf(iM30710vf);
        if (iM30710vf == 0) {
            c9694i.m46409vf(new C9892vf());
        }
        if (!c9694i.m46345dd()) {
            c9694i.m46409vf(new C9887a());
        }
        int iM46312vf = C9693dt.m46296z().m46312vf(c9694i);
        C8782a c8782aM30711vf = m30711vf(c8755i, iM46312vf);
        C8759w.m40707vf().m40726vf(c8782aM30711vf);
        c8782aM30711vf.m40832mj(iM46312vf);
        c8782aM30711vf.m40870y(System.currentTimeMillis());
        c8782aM30711vf.m40807g(0L);
        C8187vf c8187vfM37105vf = C8187vf.m37105vf(c9694i.m46378ls());
        if (!m30716vf(c9694i, c8187vfM37105vf, iM46312vf) && c8755i.f38849a.isShowToast()) {
            String startToast = c8755i.f38849a.getStartToast();
            if (TextUtils.isEmpty(startToast)) {
                startToast = c8187vfM37105vf.m37114t("download_start_toast_text");
            }
            if (TextUtils.isEmpty(startToast)) {
                startToast = z ? "已开始下载，可在\"我的\"里查看管理" : "已开始下载";
            }
            C7321l.m30812t().mo39044vf(2, c9694i.getContext(), c8755i.f38849a, startToast, null, 0);
        }
        return iM46312vf;
    }

    /* JADX INFO: renamed from: vf */
    private static C8782a m30711vf(C8755i c8755i, int i) {
        C8782a c8782a = new C8782a(c8755i.f38849a, c8755i.f38852t, c8755i.f38850dt, i);
        boolean z = true;
        if (C8187vf.m37102vf(i).m37116vf("download_event_opt", 1) > 1) {
            try {
                String packageName = c8755i.f38849a.getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    if (C7321l.getContext().getPackageManager().getPackageInfo(packageName, 0) == null) {
                        z = false;
                    }
                    c8782a.m40872y(z);
                }
            } catch (Throwable unused) {
            }
        }
        return c8782a;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m30716vf(C9694i c9694i, @NonNull C8187vf c8187vf, int i) {
        String strOptString;
        JSONArray jSONArrayM37113i = c8187vf.m37113i("ah_plans");
        if (jSONArrayM37113i != null && jSONArrayM37113i.length() != 0) {
            int length = jSONArrayM37113i.length();
            JSONObject jSONObject = null;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayM37113i.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && ((strOptString = jSONObjectOptJSONObject.optString("type")) == "plan_c" || C7736vf.m33811vf(jSONObjectOptJSONObject))) {
                    strOptString.hashCode();
                    switch (strOptString) {
                        case "plan_a":
                        case "plan_b":
                        case "plan_e":
                        case "plan_f":
                            if (C9692a.m46260vf(jSONObjectOptJSONObject, c8187vf).f43572a != 0) {
                                break;
                            } else if (jSONObject != null && jSONObject.optInt("show_unknown_source_on_startup") == 1) {
                                return C9692a.m46272vf(C9018t.m42238k(), (Intent) null, jSONObject, i, new C9697vf());
                            }
                            break;
                        case "plan_c":
                            jSONObject = jSONObjectOptJSONObject;
                            break;
                        case "plan_d":
                        case "plan_h":
                            if (jSONObject != null) {
                                return C9692a.m46272vf(C9018t.m42238k(), (Intent) null, jSONObject, i, new C9697vf());
                            }
                            break;
                        case "plan_g":
                            if (C9692a.m46247a(jSONObjectOptJSONObject, c8187vf).f43572a != 0) {
                                break;
                            } else if (jSONObject != null) {
                            }
                            break;
                    }
                }
            }
            if (jSONObject != null) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static String m30712vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        try {
            String extra = downloadInfo.getExtra();
            if (!TextUtils.isEmpty(extra)) {
                return new JSONObject(extra).optString("notification_jump_url", null);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static int m30710vf(C9694i c9694i, String str) {
        C8187vf c8187vfM37105vf = C8187vf.m37105vf(c9694i.m46378ls());
        JSONObject jSONObjectM37112dt = c8187vfM37105vf.m37112dt("download_dir");
        if (jSONObjectM37112dt == null || TextUtils.isEmpty(jSONObjectM37112dt.optString("dir_name"))) {
            return -1;
        }
        String strM46337a = c9694i.m46337a();
        String strM46384mp = c9694i.m46384mp();
        if (TextUtils.isEmpty(strM46384mp)) {
            strM46384mp = C9696t.m46477vf(str, strM46337a, c9694i.m46375l(), true);
        }
        if (strM46384mp.length() > 255) {
            strM46384mp = strM46384mp.substring(strM46384mp.length() - 255);
        }
        if (TextUtils.isEmpty(strM46337a)) {
            strM46337a = strM46384mp;
        }
        String strM46400t = c9694i.m46400t();
        if (TextUtils.isEmpty(strM46400t)) {
            strM46400t = C9696t.m46452a();
        }
        String str2 = strM46400t + File.separator + C9696t.m46476vf(strM46337a, c8187vfM37105vf);
        DownloadInfo downloadInfoM46313vf = C9693dt.m46296z().m46313vf(c9694i.getContext(), str);
        if (downloadInfoM46313vf != null && downloadInfoM46313vf.isSavePathRedirected()) {
            c9694i.m46398t(downloadInfoM46313vf.getSavePath());
            try {
                c9694i.m46413vf(new JSONObject(downloadInfoM46313vf.getDownloadSettingString()));
            } catch (Throwable unused) {
            }
            return 0;
        }
        if (downloadInfoM46313vf != null || !AdBaseConstants.MIME_APK.equalsIgnoreCase(C9693dt.m46296z().m46315vf(strM46384mp, c9694i.m46375l()))) {
            return downloadInfoM46313vf != null ? 8 : 9;
        }
        int iM46258vf = C9692a.m46258vf(c8187vfM37105vf);
        if (iM46258vf == 0) {
            c9694i.m46398t(str2);
        }
        return iM46258vf;
    }

    /* JADX INFO: renamed from: t */
    public static String m30708t(DownloadModel downloadModel) {
        try {
            if (TextUtils.isEmpty(downloadModel.getLogExtra())) {
                return null;
            }
            return new JSONObject(downloadModel.getLogExtra()).optString("clickid");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: dt */
    public static String m30707dt(DownloadModel downloadModel) {
        try {
            if (TextUtils.isEmpty(downloadModel.getLogExtra())) {
                return null;
            }
            return new JSONObject(downloadModel.getLogExtra()).optString(AdBaseConstants.MARKET_OPEN_INTENT_EXTRA);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }
}
