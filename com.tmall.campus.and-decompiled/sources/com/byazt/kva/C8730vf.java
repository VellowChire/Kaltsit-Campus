package com.byazt.kva;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p425hx.C8187vf;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9002a;
import com.byazt.p532mx.C9018t;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p575oy.C9390c;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.EnqueueType;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kva.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1143, 16})
public class C8730vf implements IDownloadListener {

    /* JADX INFO: renamed from: a */
    public String f38756a;

    /* JADX INFO: renamed from: dt */
    public vf f38757dt;

    /* JADX INFO: renamed from: i */
    public String f38758i;

    /* JADX INFO: renamed from: t */
    public String f38760t;

    /* JADX INFO: renamed from: vf */
    public String f38761vf;

    /* JADX INFO: renamed from: w */
    public boolean f38762w;

    /* JADX INFO: renamed from: mj */
    public int f38759mj = 0;

    /* JADX INFO: renamed from: y */
    public boolean f38763y = true;

    /* JADX INFO: renamed from: com.byazt.kva.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo40484a(DownloadInfo downloadInfo);

        /* JADX INFO: renamed from: a */
        void mo40485a(DownloadInfo downloadInfo, int i);

        /* JADX INFO: renamed from: vf */
        void mo40486vf(DownloadInfo downloadInfo);

        /* JADX INFO: renamed from: vf */
        void mo40487vf(DownloadInfo downloadInfo, int i);

        /* JADX INFO: renamed from: vf */
        void mo40488vf(DownloadInfo downloadInfo, BaseException baseException);

        /* JADX INFO: renamed from: vf */
        void mo40489vf(DownloadInfo downloadInfo, BaseException baseException, int i);
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
    }

    public C8730vf(String str, String str2, String str3, String str4, boolean z, vf vfVar) {
        this.f38761vf = str2;
        this.f38756a = str3;
        this.f38760t = str4;
        this.f38757dt = vfVar;
        this.f38758i = str;
        this.f38762w = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m40506vf(Context context) {
        DownloadTask downloadTaskMonitorScene = C9002a.with(context).url(this.f38761vf).name(this.f38760t).onlyWifi(this.f38762w).savePath(new File(this.f38756a).getAbsolutePath()).downloadSetting(m40505vf()).enqueueType(EnqueueType.ENQUEUE_TAIL).needIndependentProcess(false).subThreadListener(this).monitorScene("plugin_downloader");
        C8187vf.m37107vf(C9018t.m42263vf(this.f38761vf, new File(this.f38756a).getAbsolutePath()), m40505vf());
        downloadTaskMonitorScene.asyncDownload(null);
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m40505vf() {
        JSONObject jSONObjectM52235cw = C9390c.m44357a().m52235cw();
        if (jSONObjectM52235cw == null) {
            return null;
        }
        String strOptString = jSONObjectM52235cw.optString(WeexContainerFragment.KEY_CONFIG);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(this.f38758i);
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("default");
            if (jSONObjectOptJSONObject2 != null) {
                return jSONObjectOptJSONObject2;
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        int i = this.f38759mj + 1;
        this.f38759mj = i;
        vf vfVar = this.f38757dt;
        if (vfVar != null) {
            if (this.f38763y) {
                vfVar.mo40486vf(downloadInfo);
            } else {
                vfVar.mo40485a(downloadInfo, i);
            }
        }
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        if (this.f38763y) {
            this.f38763y = false;
            vf vfVar = this.f38757dt;
            if (vfVar != null) {
                vfVar.mo40484a(downloadInfo);
                return;
            }
            return;
        }
        vf vfVar2 = this.f38757dt;
        if (vfVar2 != null) {
            vfVar2.mo40487vf(downloadInfo, this.f38759mj);
        }
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        if (this.f38763y) {
            this.f38763y = false;
            vf vfVar = this.f38757dt;
            if (vfVar != null) {
                vfVar.mo40488vf(downloadInfo, baseException);
                return;
            }
            return;
        }
        vf vfVar2 = this.f38757dt;
        if (vfVar2 != null) {
            vfVar2.mo40489vf(downloadInfo, baseException, this.f38759mj);
        }
    }
}
