package com.byazt.p295cb;

import android.content.Context;
import android.os.Environment;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.anythink.core.common.p119f.C4589n;
import com.byazt.p259aj.DownloadShortInfo;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p347ei.InterfaceC7636vf;
import com.byazt.p356et.C7703w;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p360f.C7734i;
import com.byazt.p390gk.C7985t;
import com.byazt.p424hw.C8177vf;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8278y;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p453j.C8487a;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p526mq.C8961t;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9026dt;
import com.byazt.p533my.C9027fo;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.HandlerC9029h;
import com.byazt.p535n.AbstractC9072vf;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p609ql.C9615vf;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.C9694i;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10574ot;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.io.File;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7327y implements HandlerC9029h.vf {

    /* JADX INFO: renamed from: a */
    public long f30921a;

    /* JADX INFO: renamed from: dt */
    public C7319i f30922dt;

    /* JADX INFO: renamed from: i */
    public a f30923i;

    /* JADX INFO: renamed from: t */
    public boolean f30924t = false;

    /* JADX INFO: renamed from: vf */
    public C8755i f30925vf;

    /* JADX INFO: renamed from: com.byazt.cb.y$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo30892vf(DownloadInfo downloadInfo);
    }

    @Override // com.byazt.p533my.HandlerC9029h.vf
    /* JADX INFO: renamed from: vf */
    public void mo30772vf(Message message) {
    }

    public C7327y(C7319i c7319i) {
        this.f30922dt = c7319i;
    }

    /* JADX INFO: renamed from: vf */
    public void m30880vf(long j) {
        this.f30921a = j;
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        this.f30925vf = c8755iM40715i;
        if (c8755iM40715i.m40678e()) {
            C7985t.m35686vf().m35690vf("setAdId ModelBox notValid");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m30882vf(DownloadInfo downloadInfo) {
        this.f30924t = false;
        m30875a(downloadInfo);
    }

    /* JADX INFO: renamed from: a */
    public void m30875a(@Nullable DownloadInfo downloadInfo) {
        a aVar = this.f30923i;
        if (aVar != null) {
            aVar.mo30892vf(downloadInfo);
            this.f30923i = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m30888vf(Context context, int i, boolean z) {
        if (C9031ju.m42423vf(this.f30925vf.f38849a)) {
            C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(this.f30925vf.f38853vf);
            if (c8782aM40714dt != null) {
                C8487a.m38822vf().m38832w(c8782aM40714dt.mo40693tn());
            }
            return C9615vf.m46065vf(this.f30925vf);
        }
        if (m30886vf(i) && !TextUtils.isEmpty(this.f30925vf.f38849a.getPackageName()) && C7321l.m30801g().optInt("disable_market") != 1) {
            if (C9615vf.m46066vf(this.f30925vf, i)) {
                return true;
            }
            return this.f30922dt.m30757g() && this.f30922dt.m30756dt(true);
        }
        if (!z || this.f30925vf.f38850dt.getDownloadMode() != 4 || this.f30922dt.m30758i()) {
            return false;
        }
        this.f30922dt.m30760t(true);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m30886vf(int i) {
        if (this.f30925vf.f38850dt.getDownloadMode() == 2 && i == 2) {
            return true;
        }
        return this.f30925vf.f38850dt.getDownloadMode() == 2 && i == 1 && C7321l.m30801g().optInt("disable_lp_if_market", 0) == 1;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m30887vf(int i, DownloadModel downloadModel) {
        return C7734i.m33794t() && m30886vf(i) && !C9031ju.m42423vf(downloadModel);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m30889vf(boolean z) {
        return !z && this.f30925vf.f38850dt.getDownloadMode() == 1;
    }

    /* JADX INFO: renamed from: t */
    private boolean m30867t() {
        return m30864dt() && m30865i();
    }

    /* JADX INFO: renamed from: dt */
    private boolean m30864dt() {
        DownloadModel downloadModel = this.f30925vf.f38849a;
        return (downloadModel == null || TextUtils.isEmpty(downloadModel.getPackageName()) || TextUtils.isEmpty(this.f30925vf.f38849a.getDownloadUrl())) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m30865i() {
        return this.f30925vf.f38850dt.isAddToDownloadManage();
    }

    /* JADX INFO: renamed from: vf */
    public void m30885vf(@NonNull final InterfaceC10574ot interfaceC10574ot) {
        if (!TextUtils.isEmpty(this.f30925vf.f38849a.getFilePath())) {
            String filePath = this.f30925vf.f38849a.getFilePath();
            if (filePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                interfaceC10574ot.mo30782vf();
                return;
            }
            try {
                String parent = C7321l.getContext().getExternalCacheDir().getParent();
                if (parent.endsWith("/cache")) {
                    parent = parent.substring(0, parent.indexOf("/cache"));
                }
                if (filePath.startsWith(parent)) {
                    interfaceC10574ot.mo30782vf();
                    return;
                }
            } catch (Exception unused) {
            }
        }
        m30863a(new InterfaceC10574ot() { // from class: com.byazt.cb.y.1
            @Override // com.byazt.p756ww.InterfaceC10574ot
            /* JADX INFO: renamed from: vf */
            public void mo30782vf() {
                interfaceC10574ot.mo30782vf();
            }

            @Override // com.byazt.p756ww.InterfaceC10574ot
            /* JADX INFO: renamed from: vf */
            public void mo30783vf(String str) {
                C7321l.m30812t().mo39044vf(1, C7321l.getContext(), C7327y.this.f30925vf.f38849a, "您已禁止使用存储权限，请授权后再下载", null, 1);
                C8962vf.m41961vf().m41965a(C7327y.this.f30921a, 1);
                interfaceC10574ot.mo30783vf(str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m30863a(final InterfaceC10574ot interfaceC10574ot) {
        String str;
        if (C9027fo.m42346a("android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (interfaceC10574ot != null) {
                interfaceC10574ot.mo30782vf();
                return;
            }
            return;
        }
        if (C9031ju.m42419vf()) {
            str = PermissionConfig.READ_MEDIA_IMAGES;
            if (C9027fo.m42346a(PermissionConfig.READ_MEDIA_IMAGES) || C9027fo.m42346a(PermissionConfig.READ_MEDIA_AUDIO) || C9027fo.m42346a(PermissionConfig.READ_MEDIA_VIDEO)) {
                if (interfaceC10574ot != null) {
                    interfaceC10574ot.mo30782vf();
                    return;
                }
                return;
            }
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        C9027fo.m42351vf(new String[]{str}, new C9027fo.vf() { // from class: com.byazt.cb.y.2
            @Override // com.byazt.p533my.C9027fo.vf
            /* JADX INFO: renamed from: vf */
            public void mo30890vf() {
                InterfaceC10574ot interfaceC10574ot2 = interfaceC10574ot;
                if (interfaceC10574ot2 != null) {
                    interfaceC10574ot2.mo30782vf();
                }
            }

            @Override // com.byazt.p533my.C9027fo.vf
            /* JADX INFO: renamed from: vf */
            public void mo30891vf(String str2) {
                InterfaceC10574ot interfaceC10574ot2 = interfaceC10574ot;
                if (interfaceC10574ot2 != null) {
                    interfaceC10574ot2.mo30783vf(str2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m30881vf(Message message, DownloadShortInfo downloadShortInfo, Map<Integer, Object> map) {
        a aVar;
        if (message == null || message.what != 3) {
            return;
        }
        DownloadInfo downloadInfo = (DownloadInfo) message.obj;
        int i = message.arg1;
        if (i != 1 && i != 6 && i == 2) {
            if (downloadInfo.getIsFirstDownload()) {
                C8278y c8278yM37832vf = C8278y.m37832vf();
                C8755i c8755i = this.f30925vf;
                c8278yM37832vf.m37840vf(c8755i.f38849a, c8755i.f38850dt, c8755i.f38852t);
                downloadInfo.setFirstDownload(false);
            }
            C8962vf.m41961vf().m41974vf(downloadInfo);
        }
        downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
        C7316fo.m30703vf(downloadShortInfo);
        int iM46463vf = C9696t.m46463vf(downloadInfo.getStatus());
        long totalBytes = downloadInfo.getTotalBytes();
        int curBytes = totalBytes > 0 ? (int) ((downloadInfo.getCurBytes() * 100) / totalBytes) : 0;
        if ((totalBytes > 0 || C8187vf.m37100t().m37119vf("fix_click_start")) && (aVar = this.f30923i) != null) {
            aVar.mo30892vf(downloadInfo);
            this.f30923i = null;
        }
        for (DownloadStatusChangeListener downloadStatusChangeListener : m30871vf(map)) {
            if (iM46463vf != 1) {
                if (iM46463vf == 2) {
                    downloadStatusChangeListener.onDownloadPaused(downloadShortInfo, C7316fo.m30701vf(downloadInfo.getId(), curBytes));
                } else if (iM46463vf == 3) {
                    if (downloadInfo.getStatus() == -4) {
                        downloadStatusChangeListener.onIdle();
                    } else if (downloadInfo.getStatus() == -1) {
                        downloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                    } else if (downloadInfo.getStatus() == -3) {
                        if (C9031ju.m42423vf(this.f30925vf.f38849a)) {
                            downloadStatusChangeListener.onInstalled(downloadShortInfo);
                        } else {
                            downloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                        }
                    }
                }
            } else if (downloadInfo.getStatus() != 11) {
                downloadStatusChangeListener.onDownloadActive(downloadShortInfo, C7316fo.m30701vf(downloadInfo.getId(), curBytes));
            } else {
                Iterator<InterfaceC7636vf> it = m30862a(map).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m30877t(DownloadInfo downloadInfo) {
        if (!C7317g.m30714vf(this.f30925vf.f38849a) || this.f30924t) {
            return;
        }
        C8962vf.m41961vf().m41976vf("file_status", (downloadInfo == null || !C9031ju.m42394a(downloadInfo.getTargetFilePath())) ? 2 : 1, this.f30925vf);
        this.f30924t = true;
    }

    /* JADX INFO: renamed from: vf */
    public void m30879vf() {
        if (this.f30923i == null) {
            this.f30923i = new a() { // from class: com.byazt.cb.y.3
                @Override // com.byazt.p295cb.C7327y.a
                /* JADX INFO: renamed from: vf */
                public void mo30892vf(DownloadInfo downloadInfo) {
                    C8962vf.m41961vf().m41971vf(C7327y.this.f30921a, 2, downloadInfo);
                }
            };
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m30876dt(DownloadInfo downloadInfo) {
        return m30872w() || m30866i(downloadInfo);
    }

    /* JADX INFO: renamed from: i */
    private boolean m30866i(DownloadInfo downloadInfo) {
        return !C9031ju.m42423vf(this.f30925vf.f38849a) && m30873w(downloadInfo);
    }

    /* JADX INFO: renamed from: w */
    private boolean m30872w() {
        return C9031ju.m42423vf(this.f30925vf.f38849a) && C7317g.m30713vf(this.f30925vf.f38850dt.getLinkMode());
    }

    /* JADX INFO: renamed from: w */
    private boolean m30873w(DownloadInfo downloadInfo) {
        return downloadInfo != null && downloadInfo.getStatus() == -3 && C7703w.m33486dt(downloadInfo.getSavePath(), downloadInfo.getName());
    }

    /* JADX INFO: renamed from: vf */
    public int m30878vf(Context context, IDownloadListener iDownloadListener) {
        C8177vf c8177vf;
        C9879t c9879tM30869vf;
        if (context == null) {
            return 0;
        }
        Map<String, String> headers = this.f30925vf.f38849a.getHeaders();
        ArrayList arrayList = new ArrayList();
        if (C7321l.m30801g().optInt("enable_send_click_id_in_apk", 1) == 1 && !TextUtils.isEmpty(this.f30925vf.f38849a.getLogExtra()) && (c9879tM30869vf = m30869vf(this.f30925vf.f38849a.getLogExtra())) != null) {
            arrayList.add(c9879tM30869vf);
        }
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                if (entry != null) {
                    arrayList.add(new C9879t(entry.getKey(), entry.getValue()));
                }
            }
        }
        String strM42345vf = C9026dt.m42345vf(String.valueOf(this.f30925vf.f38849a.getId()), this.f30925vf.f38849a.getNotificationJumpUrl(), this.f30925vf.f38849a.isShowToast(), String.valueOf(this.f30925vf.f38849a.getModelType()));
        C8187vf c8187vfM42363a = C9030i.m42363a(this.f30925vf.f38849a);
        JSONObject jSONObjectM42385vf = C9030i.m42385vf(this.f30925vf.f38849a);
        if (!this.f30925vf.f38850dt.enableAH()) {
            jSONObjectM42385vf = C9031ju.m42415vf(jSONObjectM42385vf);
            C9031ju.m42418vf(jSONObjectM42385vf, "ah_plans", new JSONArray());
        }
        int executorGroup = this.f30925vf.f38849a.getExecutorGroup();
        if (this.f30925vf.f38849a.isAd() || C7317g.m30706a(this.f30925vf.f38849a)) {
            executorGroup = 4;
        }
        String strM30870vf = m30870vf(c8187vfM42363a);
        DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(C9018t.m42263vf(this.f30925vf.f38849a.getDownloadUrl(), strM30870vf));
        if (downloadInfo != null && 3 == this.f30925vf.f38849a.getModelType()) {
            downloadInfo.setFirstDownload(true);
        }
        C9694i c9694iM46377lg = new C9694i(context, this.f30925vf.f38849a.getDownloadUrl()).m46335a(this.f30925vf.f38849a.getBackupUrls()).m46411vf(this.f30925vf.f38849a.getName()).m46365i(strM42345vf).m46412vf(arrayList).m46414vf(this.f30925vf.f38849a.isShowNotification()).m46399t(this.f30925vf.f38849a.isNeedWifi()).m46334a(this.f30925vf.f38849a.getFileName()).m46398t(strM30870vf).m46429z(this.f30925vf.f38849a.getAppIcon()).m46424y(this.f30925vf.f38849a.getMd5()).m46356fo(this.f30925vf.f38849a.getSdkMonitorScene()).m46405vf(this.f30925vf.f38849a.getExpectFileLength()).m46407vf(iDownloadListener).m46374l(this.f30925vf.f38849a.needIndependentProcess() || c8187vfM42363a.m37116vf("need_independent_process", 0) == 1).m46406vf(this.f30925vf.f38849a.getDownloadFileUriProvider()).m46336a(this.f30925vf.f38849a.autoInstallWithoutNotification()).m46381mj(this.f30925vf.f38849a.getPackageName()).m46347dt(1000).m46364i(100).m46413vf(jSONObjectM42385vf).m46360g(true).m46357fo(true).m46333a(c8187vfM42363a.m37116vf(C4589n.b.f12144h, 5)).m46397t(c8187vfM42363a.m37116vf("backup_url_retry_count", 0)).m46357fo(true).m46371ju(c8187vfM42363a.m37116vf("need_head_connection", 0) == 1).m46349dt(c8187vfM42363a.m37116vf("need_https_to_http_retry", 0) == 1).m46425y(c8187vfM42363a.m37116vf("need_chunk_downgrade_retry", 1) == 1).m46382mj(c8187vfM42363a.m37116vf("need_retry_delay", 0) == 1).m46359g(c8187vfM42363a.m37114t("retry_delay_time_array")).m46430z(c8187vfM42363a.m37116vf("need_reuse_runnable", 0) == 1).m46417w(executorGroup).m46393qa(this.f30925vf.f38849a.isAutoInstall()).m46377lg(this.f30925vf.f38849a.distinctDir());
        if (!TextUtils.isEmpty(this.f30925vf.f38849a.getMimeType())) {
            c9694iM46377lg.m46418w(this.f30925vf.f38849a.getMimeType());
        } else {
            c9694iM46377lg.m46418w(AdBaseConstants.MIME_APK);
        }
        if (c8187vfM42363a.m37116vf("notification_opt_2", 0) == 1) {
            c9694iM46377lg.m46414vf(false);
            c9694iM46377lg.m46336a(true);
        }
        if (c8187vfM42363a.m37116vf("clear_space_use_disk_handler", 0) == 1) {
            c8177vf = new C8177vf();
            c9694iM46377lg.m46408vf(c8177vf);
        } else {
            c8177vf = null;
        }
        DownloadModel downloadModel = this.f30925vf.f38849a;
        if ((downloadModel instanceof AdDownloadModel) && !TextUtils.isEmpty(((AdDownloadModel) downloadModel).getTaskKey())) {
            c9694iM46377lg.m46348dt(((AdDownloadModel) this.f30925vf.f38849a).getTaskKey());
        }
        int iM30709vf = C7317g.m30709vf(this.f30925vf, m30867t(), c9694iM46377lg);
        if (c8177vf != null) {
            c8177vf.m37045vf(iM30709vf);
        }
        return iM30709vf;
    }

    /* JADX INFO: renamed from: vf */
    private String m30870vf(C8187vf c8187vf) {
        boolean zM42346a;
        String strM46452a;
        if (!TextUtils.isEmpty(this.f30925vf.f38849a.getFilePath())) {
            return this.f30925vf.f38849a.getFilePath();
        }
        DownloadInfo downloadInfoM46313vf = C9693dt.m46296z().m46313vf(C7321l.getContext(), this.f30925vf.f38849a.getDownloadUrl());
        if (!C9031ju.m42419vf()) {
            zM42346a = C9027fo.m42346a("android.permission.WRITE_EXTERNAL_STORAGE");
        } else {
            zM42346a = C9027fo.m42346a(PermissionConfig.READ_MEDIA_IMAGES) || C9027fo.m42346a(PermissionConfig.READ_MEDIA_AUDIO) || C9027fo.m42346a(PermissionConfig.READ_MEDIA_VIDEO);
        }
        String strM30874a = m30874a();
        if (downloadInfoM46313vf != null && !TextUtils.isEmpty(downloadInfoM46313vf.getSavePath())) {
            String savePath = downloadInfoM46313vf.getSavePath();
            if (zM42346a || savePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                return savePath;
            }
            try {
                if (!TextUtils.isEmpty(strM30874a)) {
                    if (savePath.startsWith(strM30874a)) {
                        return savePath;
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            Downloader.getInstance(C9018t.m42238k()).cancel(downloadInfoM46313vf.getId());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ttdownloader_code", Integer.valueOf(zM42346a ? 1 : 2));
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
        C8962vf.m41961vf().m41983vf("label_external_permission", jSONObject, this.f30925vf);
        try {
            strM46452a = C9696t.m46452a();
        } catch (Exception unused) {
            strM46452a = null;
        }
        int iM42381vf = C9030i.m42381vf(c8187vf);
        if (iM42381vf != 0) {
            if (iM42381vf == 4 || (!zM42346a && iM42381vf == 2)) {
                File filesDir = C7321l.getContext().getFilesDir();
                if (!filesDir.exists()) {
                    filesDir.mkdirs();
                }
                if (filesDir.exists()) {
                    return filesDir.getAbsolutePath();
                }
            } else if ((iM42381vf == 3 || (!zM42346a && iM42381vf == 1)) && !TextUtils.isEmpty(strM30874a)) {
                return strM30874a;
            }
        }
        return strM46452a;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m30874a() {
        File externalFilesDir = C7321l.getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            return null;
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        if (externalFilesDir.exists()) {
            return externalFilesDir.getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m30884vf(DownloadInfo downloadInfo, boolean z) {
        if (this.f30925vf.f38849a == null || downloadInfo == null || downloadInfo.getId() == 0) {
            return;
        }
        int status = downloadInfo.getStatus();
        if (status == -1 || status == -4 || C7317g.m30714vf(this.f30925vf.f38849a) || (z && C8961t.m41956vf().m41959t() && (status == -2 || status == -3))) {
            C8962vf.m41961vf().m41970vf(this.f30921a, 2);
        }
        switch (status) {
            case -4:
            case -1:
                m30879vf();
                C8759w c8759wM40707vf = C8759w.m40707vf();
                C8755i c8755i = this.f30925vf;
                c8759wM40707vf.m40726vf(new C8782a(c8755i.f38849a, c8755i.f38852t, c8755i.f38850dt, downloadInfo.getId()));
                break;
            case -3:
                if (C9031ju.m42423vf(this.f30925vf.f38849a)) {
                    C7985t.m35686vf().m35688a("SUCCESSED isInstalledApp");
                    break;
                } else {
                    C8962vf.m41961vf().m41971vf(this.f30921a, 5, downloadInfo);
                    if (z && C8961t.m41956vf().m41957a() && !C8961t.m41956vf().m41958a(this.f30921a, this.f30925vf.f38849a.getLogExtra())) {
                        C8962vf.m41961vf().m41970vf(this.f30921a, 2);
                        break;
                    }
                }
                break;
            case -2:
                C8962vf.m41961vf().m41971vf(this.f30921a, 4, downloadInfo);
                if (z && C8961t.m41956vf().m41957a() && !C8961t.m41956vf().m41958a(this.f30921a, this.f30925vf.f38849a.getLogExtra())) {
                    C8962vf.m41961vf().m41970vf(this.f30921a, 2);
                    break;
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                C8962vf.m41961vf().m41971vf(this.f30921a, 3, downloadInfo);
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m30883vf(DownloadInfo downloadInfo, DownloadShortInfo downloadShortInfo, List<DownloadStatusChangeListener> list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        if (downloadInfo == null || downloadShortInfo == null) {
            Iterator<DownloadStatusChangeListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onIdle();
            }
            return;
        }
        try {
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        int curBytes = downloadInfo.getTotalBytes() > 0 ? (int) ((downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes()) : 0;
        int i = curBytes >= 0 ? curBytes : 0;
        downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
        C7316fo.m30703vf(downloadShortInfo);
        for (DownloadStatusChangeListener downloadStatusChangeListener : list) {
            switch (downloadInfo.getStatus()) {
                case -4:
                case 0:
                    if (C9031ju.m42423vf(this.f30925vf.f38849a)) {
                        downloadShortInfo.status = -3;
                        downloadStatusChangeListener.onInstalled(downloadShortInfo);
                    } else {
                        downloadStatusChangeListener.onIdle();
                    }
                    break;
                case -3:
                    if (z) {
                        downloadStatusChangeListener.onInstalled(downloadShortInfo);
                    } else {
                        downloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                    }
                    break;
                case -2:
                    downloadStatusChangeListener.onDownloadPaused(downloadShortInfo, C7316fo.m30701vf(downloadInfo.getId(), i));
                    break;
                case -1:
                    downloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    downloadStatusChangeListener.onDownloadActive(downloadShortInfo, C7316fo.m30701vf(downloadInfo.getId(), i));
                    break;
                case 11:
                    if (!(downloadStatusChangeListener instanceof InterfaceC7636vf)) {
                        downloadStatusChangeListener.onDownloadActive(downloadShortInfo, C7316fo.m30701vf(downloadInfo.getId(), i));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.cb.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 2, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static class vf extends AbstractC9072vf {

        /* JADX INFO: renamed from: vf */
        public HandlerC9029h f30931vf;

        public vf(HandlerC9029h handlerC9029h) {
            this.f30931vf = handlerC9029h;
        }

        @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
        public void onPrepare(DownloadInfo downloadInfo) {
            m30893vf(downloadInfo, 1);
        }

        @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
        public void onStart(DownloadInfo downloadInfo) {
            m30893vf(downloadInfo, 2);
        }

        @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
        public void onProgress(DownloadInfo downloadInfo) {
            m30893vf(downloadInfo, 4);
        }

        @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
        public void onPause(DownloadInfo downloadInfo) {
            m30893vf(downloadInfo, -2);
        }

        @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
        public void onSuccessed(DownloadInfo downloadInfo) {
            m30893vf(downloadInfo, -3);
        }

        @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
        public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            m30893vf(downloadInfo, -1);
        }

        @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
        public void onCanceled(DownloadInfo downloadInfo) {
            m30893vf(downloadInfo, -4);
        }

        @Override // com.byazt.p535n.AbstractC9072vf, com.byazt.p535n.InterfaceC9071tn
        /* JADX INFO: renamed from: vf */
        public void mo30894vf(DownloadInfo downloadInfo) {
            m30893vf(downloadInfo, 11);
        }

        /* JADX INFO: renamed from: vf */
        private void m30893vf(DownloadInfo downloadInfo, int i) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            messageObtain.obj = downloadInfo;
            messageObtain.arg1 = i;
            this.f30931vf.sendMessage(messageObtain);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static List<DownloadStatusChangeListener> m30871vf(Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (obj instanceof DownloadStatusChangeListener) {
                    arrayList.add((DownloadStatusChangeListener) obj);
                } else {
                    if (obj instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof DownloadStatusChangeListener) {
                            arrayList.add((DownloadStatusChangeListener) softReference.get());
                        }
                    }
                    if (obj instanceof WeakReference) {
                        WeakReference weakReference = (WeakReference) obj;
                        if (weakReference.get() instanceof DownloadStatusChangeListener) {
                            arrayList.add((DownloadStatusChangeListener) weakReference.get());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC7636vf> m30862a(Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (obj instanceof InterfaceC7636vf) {
                    arrayList.add((InterfaceC7636vf) obj);
                } else {
                    if (obj instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof InterfaceC7636vf) {
                            arrayList.add((InterfaceC7636vf) softReference.get());
                        }
                    }
                    if (obj instanceof WeakReference) {
                        WeakReference weakReference = (WeakReference) obj;
                        if (weakReference.get() instanceof InterfaceC7636vf) {
                            arrayList.add((InterfaceC7636vf) weakReference.get());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private C9879t m30869vf(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return new C9879t("clickid", new JSONObject(str).optString("clickid"));
        } catch (JSONException e) {
            C7321l.m30795c().mo30835vf(e, "parseLogExtra Error");
            return null;
        }
    }
}
