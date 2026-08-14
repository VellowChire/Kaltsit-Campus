package com.byazt.p251a;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.byazt.p360f.C7734i;
import com.byazt.p425hx.C8187vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.a.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, 71})
public class C6928dt {
    /* JADX INFO: renamed from: vf */
    public static AbstractC6936vf m26485vf(Context context, String str, JSONObject jSONObject, DownloadInfo downloadInfo) {
        if (downloadInfo == null || context == null || jSONObject == null) {
            return null;
        }
        String savePath = downloadInfo.getSavePath();
        if (TextUtils.isEmpty(savePath) || TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(savePath);
        C8187vf c8187vfM37104vf = C8187vf.m37104vf(downloadInfo);
        if (str.equals(AbstractC3792c.f5671c)) {
            return new C6929fo(context, c8187vfM37104vf, downloadInfo.getTargetFilePath());
        }
        if (str.equals(AbstractC3792c.f5672d)) {
            return new C6939z(context, c8187vfM37104vf, file.getAbsolutePath());
        }
        if (str.equals("v3")) {
            return new C6933l(context, c8187vfM37104vf, file.getAbsolutePath());
        }
        if (str.equals("o1")) {
            return new C6934mj(context, c8187vfM37104vf, file.getAbsolutePath());
        }
        if (str.equals("o2")) {
            return new C6938y(context, c8187vfM37104vf, file.getAbsolutePath());
        }
        if (str.equals("o3")) {
            String dBJsonString = downloadInfo.getDBJsonString("file_content_uri");
            if (TextUtils.isEmpty(dBJsonString)) {
                return null;
            }
            return new C6930g(context, c8187vfM37104vf, file.getAbsolutePath(), dBJsonString, downloadInfo.getName());
        }
        if (str.equals("custom")) {
            return new C6935t(context, c8187vfM37104vf, file.getAbsolutePath(), jSONObject);
        }
        if (!str.equals("vbi")) {
            return null;
        }
        return new C6932ju(context, c8187vfM37104vf, C9696t.m46471vf(downloadInfo.getId(), Downloader.getInstance(context).getDownloadFileUriProvider(downloadInfo.getId()), context, C9693dt.m46296z().m46305i(), new File(downloadInfo.getSavePath() + File.separator + downloadInfo.getName())).toString());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m26486vf(Context context, String str, JSONObject jSONObject, C8187vf c8187vf) {
        AbstractC6936vf c6932ju;
        if (context != null && str != null) {
            String strM46452a = C9696t.m46452a();
            if (!TextUtils.isEmpty(strM46452a) && !TextUtils.isEmpty(str)) {
                if (C7734i.m33782dt() && str.equals(AbstractC3792c.f5671c)) {
                    c6932ju = new C6929fo(context, c8187vf, strM46452a);
                } else if (C7734i.m33782dt() && str.equals(AbstractC3792c.f5672d)) {
                    c6932ju = new C6939z(context, c8187vf, strM46452a);
                } else if (C7734i.m33782dt() && str.equals("v3")) {
                    c6932ju = new C6933l(context, c8187vf, strM46452a);
                } else if (C7734i.m33786i() && str.equals("o1")) {
                    c6932ju = new C6934mj(context, c8187vf, strM46452a);
                } else if (C7734i.m33786i() && str.equals("o2")) {
                    c6932ju = new C6938y(context, c8187vf, strM46452a);
                } else if (C7734i.m33786i() && str.equals("o3")) {
                    c6932ju = new C6930g(context, c8187vf, strM46452a, strM46452a, strM46452a);
                } else if (C7734i.m33782dt() && str.equals("custom")) {
                    c6932ju = new C6935t(context, c8187vf, strM46452a, jSONObject);
                } else {
                    c6932ju = (C7734i.m33782dt() && str.equals("vbi")) ? new C6932ju(context, c8187vf, strM46452a) : null;
                }
                if (c6932ju != null && c6932ju.m26490vf()) {
                    return true;
                }
            }
        }
        return false;
    }
}
