package com.byazt.p648sd;

import androidx.annotation.NonNull;
import com.byazt.p295cb.C7321l;
import com.byazt.p402h.C8093dt;
import com.byazt.p402h.C8094t;
import com.byazt.p402h.C8095vf;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8273i;
import com.byazt.p453j.C8487a;
import com.byazt.p498ld.C8782a;
import com.byazt.p513m.BaseException;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9036w;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sd.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9894y {

    /* JADX INFO: renamed from: com.byazt.sd.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9894y f44604vf = new C9894y();
    }

    /* JADX INFO: renamed from: vf */
    public static C9894y m47812vf() {
        return vf.f44604vf;
    }

    private C9894y() {
    }

    /* JADX INFO: renamed from: vf */
    public void m47820vf(C8782a c8782a) {
        m47810a(c8782a, 5L);
    }

    /* JADX INFO: renamed from: a */
    public void m47815a(C8782a c8782a) {
        if (c8782a == null) {
            return;
        }
        m47810a(c8782a, C8187vf.m37102vf(c8782a.mo40693tn()).m37116vf("noti_continue_delay_secs", 5));
    }

    /* JADX INFO: renamed from: a */
    private void m47810a(@NonNull final C8782a c8782a, long j) {
        final int iMo40693tn = c8782a.mo40693tn();
        if (C8187vf.m37102vf(iMo40693tn).m37110a("notification_opt_2") != 1) {
            return;
        }
        m47819vf(iMo40693tn);
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.sd.y.1
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(iMo40693tn);
                JSONObject jSONObject = new JSONObject();
                C9031ju.m42418vf(jSONObject, "ttdownloader_type", (Object) 1);
                C9036w.m42448t(downloadInfo, jSONObject);
                if (downloadInfo != null && -2 == downloadInfo.getRealStatus() && !downloadInfo.isPauseReserveOnWifi()) {
                    C9894y.this.m47813vf(iMo40693tn, c8782a, jSONObject);
                } else {
                    C9031ju.m42418vf(jSONObject, "error_code", (Object) 1001);
                }
                C8962vf.m41961vf().m41969a("download_notification_try_show", jSONObject, c8782a);
            }
        }, j * 1000);
    }

    /* JADX INFO: renamed from: t */
    public void m47818t(@NonNull C8782a c8782a) {
        m47811t(c8782a, 5L);
    }

    /* JADX INFO: renamed from: dt */
    public void m47816dt(@NonNull C8782a c8782a) {
        m47811t(c8782a, C8187vf.m37102vf(c8782a.mo40693tn()).m37116vf("noti_install_delay_secs", 5));
    }

    /* JADX INFO: renamed from: t */
    private void m47811t(@NonNull final C8782a c8782a, long j) {
        final int iMo40693tn = c8782a.mo40693tn();
        if (C8187vf.m37102vf(iMo40693tn).m37110a("notification_opt_2") != 1) {
            return;
        }
        m47819vf(iMo40693tn);
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.sd.y.2
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(iMo40693tn);
                JSONObject jSONObject = new JSONObject();
                C9031ju.m42418vf(jSONObject, "ttdownloader_type", (Object) 2);
                C9036w.m42448t(downloadInfo, jSONObject);
                if (!C9031ju.m42393a(c8782a)) {
                    C9894y.this.m47813vf(iMo40693tn, c8782a, jSONObject);
                } else {
                    C9031ju.m42418vf(jSONObject, "error_code", (Object) 1002);
                }
                C8962vf.m41961vf().m41969a("download_notification_try_show", jSONObject, c8782a);
            }
        }, j * 1000);
    }

    /* JADX INFO: renamed from: i */
    public void m47817i(@NonNull C8782a c8782a) {
        m47821vf(c8782a, 5L);
    }

    /* JADX INFO: renamed from: w */
    public void m47822w(@NonNull C8782a c8782a) {
        m47821vf(c8782a, C8187vf.m37102vf(c8782a.mo40693tn()).m37116vf("noti_open_delay_secs", 5));
    }

    /* JADX INFO: renamed from: vf */
    public void m47821vf(@NonNull final C8782a c8782a, long j) {
        final int iMo40693tn = c8782a.mo40693tn();
        if (C8187vf.m37102vf(iMo40693tn).m37110a("notification_opt_2") != 1) {
            return;
        }
        m47819vf(iMo40693tn);
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.sd.y.3
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(iMo40693tn);
                JSONObject jSONObject = new JSONObject();
                C9031ju.m42418vf(jSONObject, "ttdownloader_type", (Object) 3);
                C9036w.m42448t(downloadInfo, jSONObject);
                if (!C9031ju.m42402t(c8782a.mo40682i())) {
                    C9894y.this.m47813vf(iMo40693tn, c8782a, jSONObject);
                } else {
                    C9031ju.m42418vf(jSONObject, "error_code", (Object) 1003);
                }
                C8962vf.m41961vf().m41969a("download_notification_try_show", jSONObject, c8782a);
            }
        }, j * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m47813vf(int i, C8782a c8782a, JSONObject jSONObject) {
        if (!C8093dt.m36342vf()) {
            C9031ju.m42418vf(jSONObject, "error_code", (Object) 1004);
            return;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(i);
        if (downloadInfo == null) {
            C9031ju.m42418vf(jSONObject, "error_code", (Object) 1005);
            return;
        }
        if (C8487a.m38822vf().m38826i(i) != null) {
            C8487a.m38822vf().m38832w(i);
        }
        C8095vf c8095vf = new C8095vf(C7321l.getContext(), i, downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
        c8095vf.m38842vf(downloadInfo.getCurBytes());
        c8095vf.m38834a(downloadInfo.getTotalBytes());
        c8095vf.m38841vf(downloadInfo.getStatus(), null, false, false);
        C8487a.m38822vf().m38830vf(c8095vf);
        c8095vf.mo36352vf((BaseException) null, false);
        C8962vf.m41961vf().m41969a("download_notification_show", jSONObject, c8782a);
    }

    /* JADX INFO: renamed from: vf */
    public void m47819vf(int i) {
        DownloadInfo downloadInfo;
        if (C8094t.m36346vf().m36348vf(i) != null || (downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(i)) == null) {
            return;
        }
        C8094t.m36346vf().m36349vf(i, downloadInfo.getIconUrl());
    }
}
