package com.byazt.p623rd;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7172g;
import com.byazt.p278bf.C7177w;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8834y;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p623rd.C9722g;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10182i;
import com.byazt.p817zn.C11112ab;
import com.byazt.rzt.C9869a;
import com.byazt.rzt.C9871vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rd.ju */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 3})
public class C9725ju implements InterfaceC9720dt {
    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: a */
    public InterfaceC9728mj mo46815a() {
        return null;
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public boolean mo46830vf(DownloadModel downloadModel, DownloadInfo downloadInfo) {
        return true;
    }

    private C9725ju() {
    }

    /* JADX INFO: renamed from: dt */
    public static InterfaceC9720dt m46847dt() {
        return new C9725ju();
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public void mo46827vf(JSONObject jSONObject, String str) {
        C9869a c9869aM47415vf;
        C7088k c7088k;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("open_ad_sdk_download_extra");
        if (jSONObjectOptJSONObject == null || !C11112ab.m54285vf() || (c9869aM47415vf = C9869a.m47415vf(jSONObjectOptJSONObject)) == null || (c7088k = c9869aM47415vf.f44369vf) == null) {
            return;
        }
        C7172g.m29381vf(str, c7088k);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public JSONObject mo46821vf() {
        JSONObject jSONObjectM29375vf = C7172g.m29375vf();
        try {
            if (!C9390c.m44357a().m52309k()) {
                jSONObjectM29375vf.put("enable_app_install_receiver", 0);
            }
            if (jSONObjectM29375vf.optInt("enable_target_34", -1) == -1) {
                jSONObjectM29375vf.put("enable_target_34", C9390c.m44357a().m52438zc());
            }
            if (!jSONObjectM29375vf.has("use_network_callback")) {
                jSONObjectM29375vf.put("use_network_callback", 1);
            }
        } catch (Exception unused) {
        }
        return jSONObjectM29375vf;
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public String mo46820vf(boolean z) {
        return C7172g.m29374vf(z);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public void mo46823vf(Activity activity, String[] strArr, InterfaceC9732w interfaceC9732w) {
        C9726l.m46849vf(activity, strArr, interfaceC9732w);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public boolean mo46828vf(Context context, String str) {
        return C9726l.m46850vf(context, str);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public void mo46822vf(int i, String str, Map<String, Object> map, InterfaceC9724i interfaceC9724i) {
        C9721fo.m46832vf(i, str, map, interfaceC9724i);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public void mo46825vf(String str, byte[] bArr, String str2, InterfaceC9724i interfaceC9724i) {
        C9721fo.m46834vf(str, bArr, str2, 0, interfaceC9724i);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public AlertDialog mo46819vf(Activity activity, boolean z, C9731vf c9731vf) {
        return C9734z.m46957vf(activity, z, c9731vf);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public void mo46826vf(WeakReference<Context> weakReference, boolean z, C9731vf c9731vf) {
        C9734z.m46958vf(weakReference, z, c9731vf);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public boolean mo46831vf(String str) {
        return C9722g.m46838vf(str);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: a */
    public void mo46816a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C8834y.m41185t(new File(str));
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: t */
    public boolean mo46818t() {
        return C9420y.m44864qa().m44954vf();
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public void mo46824vf(C9733y c9733y, boolean z) {
        if (m46848vf(c9733y)) {
            try {
                C10182i.m49728vf(C9722g.vf.m46839vf(c9733y, z), 5);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: a */
    public boolean mo46817a(DownloadModel downloadModel, DownloadInfo downloadInfo) {
        String str;
        JSONObject jSONObjectOptJSONObject;
        if (downloadModel == null || downloadInfo == null) {
            return false;
        }
        String logExtra = downloadModel.getLogExtra();
        String appIcon = downloadModel.getAppIcon();
        String name = downloadModel.getName();
        String packageName = downloadModel.getPackageName();
        String targetFilePath = downloadInfo.getTargetFilePath();
        long id = downloadModel.getId();
        int id2 = downloadInfo.getId();
        C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(id);
        String savePath = downloadInfo.getSavePath();
        String url = downloadInfo.getUrl();
        JSONObject jSONObjectMo40687mj = c8782aM40714dt.mo40687mj();
        String strOptString = null;
        if (jSONObjectMo40687mj == null || (jSONObjectOptJSONObject = jSONObjectMo40687mj.optJSONObject("open_ad_sdk_download_extra")) == null) {
            str = null;
        } else {
            String strOptString2 = jSONObjectOptJSONObject.optString("tag");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("material_meta");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("download_conf");
                iOptInt = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("enable_notification", 0) : 0;
                strOptString = jSONObjectOptJSONObject2.optString(MediationConstant.EXTRA_ADID);
            }
            if (TextUtils.isEmpty(logExtra)) {
                logExtra = jSONObjectOptJSONObject2.optString("ext");
            }
            str = strOptString;
            strOptString = strOptString2;
        }
        C7177w c7177w = new C7177w();
        C9871vf c9871vf = new C9871vf();
        c9871vf.m47458vf(name);
        c9871vf.m47444a(appIcon);
        c9871vf.m47455t(packageName);
        c9871vf.m47457vf(id2);
        c9871vf.m47446dt(logExtra);
        c9871vf.m47451i(targetFilePath);
        c9871vf.m47443a(iOptInt);
        c9871vf.m47460w(strOptString);
        c9871vf.m47453mj(str);
        c9871vf.m47462y(savePath);
        c9871vf.m47449g(url);
        return c7177w.mo29365vf(c9871vf);
    }

    @Override // com.byazt.p623rd.InterfaceC9720dt
    /* JADX INFO: renamed from: vf */
    public boolean mo46829vf(DownloadModel downloadModel) {
        String str;
        JSONObject jSONObjectOptJSONObject;
        if (downloadModel == null) {
            return true;
        }
        String logExtra = downloadModel.getLogExtra();
        String appIcon = downloadModel.getAppIcon();
        String name = downloadModel.getName();
        String packageName = downloadModel.getPackageName();
        JSONObject jSONObjectMo40687mj = C8759w.m40707vf().m40714dt(downloadModel.getId()).mo40687mj();
        String strOptString = null;
        if (jSONObjectMo40687mj == null || (jSONObjectOptJSONObject = jSONObjectMo40687mj.optJSONObject("open_ad_sdk_download_extra")) == null) {
            str = null;
        } else {
            String strOptString2 = jSONObjectOptJSONObject.optString("tag");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("material_meta");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("download_conf");
                iOptInt = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("enable_notification", 0) : 0;
                strOptString = jSONObjectOptJSONObject2.optString(MediationConstant.EXTRA_ADID);
            }
            if (TextUtils.isEmpty(logExtra)) {
                logExtra = jSONObjectOptJSONObject2.optString("ext");
            }
            str = strOptString;
            strOptString = strOptString2;
        }
        C7177w c7177w = new C7177w();
        C9871vf c9871vf = new C9871vf();
        c9871vf.m47458vf(name);
        c9871vf.m47444a(appIcon);
        c9871vf.m47455t(packageName);
        c9871vf.m47446dt(logExtra);
        c9871vf.m47443a(iOptInt);
        c9871vf.m47460w(strOptString);
        c9871vf.m47453mj(str);
        return c7177w.mo29364a(c9871vf);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m46848vf(C9733y c9733y) {
        JSONObject jSONObjectM46950dt;
        if (c9733y == null || (jSONObjectM46950dt = c9733y.m46950dt()) == null) {
            return false;
        }
        String strOptString = jSONObjectM46950dt.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        try {
            return new JSONObject(strOptString).optJSONObject("open_ad_sdk_download_extra") != null;
        } catch (Throwable unused) {
            return false;
        }
    }
}
