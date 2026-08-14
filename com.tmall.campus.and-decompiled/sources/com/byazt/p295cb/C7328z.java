package com.byazt.p295cb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p390gk.C7985t;
import com.byazt.p432ie.C8273i;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9031ju;
import com.byazt.p610qo.C9628w;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Calendar;

/* JADX INFO: renamed from: com.byazt.cb.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7328z {

    /* JADX INFO: renamed from: a */
    public volatile DownloadInfo f30932a;

    /* JADX INFO: renamed from: dt */
    public volatile DownloadInfo f30933dt;

    /* JADX INFO: renamed from: i */
    public volatile boolean f30934i;

    /* JADX INFO: renamed from: mj */
    public volatile boolean f30935mj;

    /* JADX INFO: renamed from: t */
    public volatile DownloadInfo f30936t;

    /* JADX INFO: renamed from: vf */
    public volatile DownloadInfo f30937vf;

    /* JADX INFO: renamed from: w */
    public volatile boolean f30938w;

    /* JADX INFO: renamed from: com.byazt.cb.z$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 2, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7328z f30940vf = new C7328z();
    }

    /* JADX INFO: renamed from: vf */
    public static C7328z m30896vf() {
        return vf.f30940vf;
    }

    private C7328z() {
        this.f30937vf = null;
        this.f30932a = null;
        this.f30936t = null;
        this.f30933dt = null;
        this.f30934i = false;
        this.f30938w = false;
        this.f30935mj = false;
        C8273i.m37763vf().m37765a(new Runnable() { // from class: com.byazt.cb.z.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C7328z.this.m30895t();
                } catch (Exception e) {
                    C7985t.m35686vf().m35692vf(false, e, "读取sp出错");
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m30902vf(DownloadModel downloadModel, DownloadInfo downloadInfo) {
        if (m30898vf(downloadInfo) && C7321l.m30796cp() != null && C7321l.m30796cp().mo46901vf(downloadModel, downloadInfo)) {
            C8962vf.m41961vf().m41977vf("download_unfinished_push_retain", downloadModel.getId());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m30901a(DownloadModel downloadModel, DownloadInfo downloadInfo) {
        if (m30899vf(downloadInfo, downloadModel) && C7321l.m30796cp() != null && C7321l.m30796cp().mo46899a(downloadModel, downloadInfo)) {
            C8962vf.m41961vf().m41977vf("download_uninstalled_push_retain", downloadModel.getId());
        }
    }

    /* JADX INFO: renamed from: a */
    public long m30900a() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m30895t() {
        if (this.f30934i) {
            return;
        }
        String strValueOf = String.valueOf(m30900a());
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        SharedPreferences kVStore = C9628w.getKVStore(C7321l.getContext(), "sp_download_retain", 0);
        if (strValueOf.equals(kVStore.getString("unfinished_pushed_update_time", "0"))) {
            String string = kVStore.getString("unfinished_pushed_id", "0");
            if (string == null) {
                string = "0";
            }
            this.f30937vf = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(Integer.parseInt(string));
        }
        if (strValueOf.equals(kVStore.getString("uninstalled_pushed_update_time", "0"))) {
            String string2 = kVStore.getString("uninstalled_pushed_id", "0");
            if (string2 == null) {
                string2 = "0";
            }
            this.f30932a = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(Integer.parseInt(string2));
        }
        if (strValueOf.equals(kVStore.getString("unfinished_pop_up_update_time", "0"))) {
            String string3 = kVStore.getString("unfinished_pop_up_id", "0");
            if (string3 == null) {
                string3 = "0";
            }
            this.f30936t = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(Integer.parseInt(string3));
        }
        if (strValueOf.equals(kVStore.getString("uninstalled_pop_up_update_time", "0"))) {
            String string4 = kVStore.getString("uninstalled_pop_up_id", "0");
            this.f30933dt = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(Integer.parseInt(string4 != null ? string4 : "0"));
        }
        this.f30934i = true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m30898vf(DownloadInfo downloadInfo) {
        return downloadInfo != null && downloadInfo.getStatus() == -2;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m30899vf(DownloadInfo downloadInfo, DownloadModel downloadModel) {
        return (downloadInfo == null || downloadModel == null || C9031ju.m42423vf(downloadModel)) ? false : true;
    }
}
