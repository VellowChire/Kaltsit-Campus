package com.byazt.p648sd;

import androidx.annotation.WorkerThread;
import com.byazt.p295cb.C7321l;
import com.byazt.p334dt.C7555a;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8273i;
import com.byazt.p493kx.C8754g;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9031ju;
import com.byazt.p535n.InterfaceC9078z;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10093y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sd.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 71})
public class C9888dt implements InterfaceC10093y, InterfaceC9078z {
    @Override // com.byazt.p669t.InterfaceC10093y
    /* JADX INFO: renamed from: vf */
    public void mo47794vf(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        m47793vf(downloadInfo, downloadInfo.getRealStatus(), z);
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public void m47793vf(DownloadInfo downloadInfo, int i, boolean z) {
        C8759w.m40707vf().m40712a();
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        if (c8782aM40720vf == null) {
            return;
        }
        try {
            if (z) {
                c8782aM40720vf.m40848t(downloadInfo.getFailedResumeCount());
            } else if (c8782aM40720vf.m40810gn() == -1) {
                return;
            } else {
                c8782aM40720vf.m40848t(-1);
            }
            C8754g.m40667vf().m40669vf(c8782aM40720vf);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("download_id", downloadInfo.getId());
            jSONObject.put("name", downloadInfo.getName());
            jSONObject.put("url", downloadInfo.getUrl());
            jSONObject.put(MUSMonitor.KEY_DOWNLOAD_TIME, downloadInfo.getDownloadTime());
            jSONObject.put("download_status", i);
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            int i2 = 1;
            jSONObject.put("only_wifi", downloadInfo.isOnlyWifi() ? 1 : 0);
            jSONObject.put("chunk_count", downloadInfo.getChunkCount());
            if (!z) {
                i2 = 2;
            }
            jSONObject.put("launch_resumed", i2);
            jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
            C8962vf.m41961vf().m41981vf(C7555a.AD_TAG_FEED, "download_uncompleted", jSONObject, c8782aM40720vf);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p535n.InterfaceC9078z
    /* JADX INFO: renamed from: vf */
    public void mo42561vf() {
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.sd.dt.1
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo;
                int spIntVal;
                C8759w.m40707vf().m40712a();
                for (C8782a c8782a : C8759w.m40707vf().m40717t().values()) {
                    int iMo40693tn = c8782a.mo40693tn();
                    if (iMo40693tn != 0) {
                        C8187vf c8187vfM37102vf = C8187vf.m37102vf(iMo40693tn);
                        if (c8187vfM37102vf.m37110a("notification_opt_2") == 1 && (downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(iMo40693tn)) != null) {
                            if (C9031ju.m42393a(c8782a) && !C9031ju.m42402t(c8782a.mo40682i())) {
                                int spIntVal2 = downloadInfo.getSpIntVal("restart_notify_open_app_count");
                                if (spIntVal2 < c8187vfM37102vf.m37116vf("noti_open_restart_times", 1)) {
                                    C9894y.m47812vf().m47817i(c8782a);
                                    downloadInfo.setSpValue("restart_notify_open_app_count", String.valueOf(spIntVal2 + 1));
                                }
                            } else if (downloadInfo.getRealStatus() == -2) {
                                int spIntVal3 = downloadInfo.getSpIntVal("restart_notify_continue_count");
                                if (spIntVal3 < c8187vfM37102vf.m37116vf("noti_continue_restart_times", 1)) {
                                    C9894y.m47812vf().m47820vf(c8782a);
                                    downloadInfo.setSpValue("restart_notify_continue_count", String.valueOf(spIntVal3 + 1));
                                }
                            } else if (downloadInfo.getRealStatus() == -3 && C7703w.m33513t(downloadInfo) && !C9031ju.m42393a(c8782a) && (spIntVal = downloadInfo.getSpIntVal("restart_notify_install_count")) < c8187vfM37102vf.m37116vf("noti_install_restart_times", 1)) {
                                C9894y.m47812vf().m47818t(c8782a);
                                downloadInfo.setSpValue("restart_notify_install_count", String.valueOf(spIntVal + 1));
                            }
                        }
                    }
                }
            }
        }, 5000L);
    }
}
