package com.byazt.p648sd;

import android.content.Context;
import com.byazt.p295cb.C7314a;
import com.byazt.p295cb.C7321l;
import com.byazt.p295cb.C7325vf;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8276vf;
import com.byazt.p432ie.C8278y;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p513m.BaseException;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10085i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sd.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 80})
public class C9893w implements InterfaceC10085i {

    /* JADX INFO: renamed from: vf */
    public Context f44594vf;

    public C9893w(Context context) {
        this.f44594vf = context.getApplicationContext();
    }

    @Override // com.byazt.p669t.InterfaceC10085i
    /* JADX INFO: renamed from: vf */
    public void mo47806vf(Context context, String str) {
        C8276vf.m37786vf().m37803vf(str);
    }

    @Override // com.byazt.p669t.InterfaceC10085i
    /* JADX INFO: renamed from: vf */
    public void mo47804vf(int i, int i2, String str, int i3, long j) {
        DownloadInfo downloadInfo;
        C8782a c8782aM40720vf;
        Context context = this.f44594vf;
        if (context == null || (downloadInfo = Downloader.getInstance(context).getDownloadInfo(i)) == null || downloadInfo.getStatus() == 0 || (c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo)) == null) {
            return;
        }
        if (i2 == 1) {
            C8276vf.m37792vf(downloadInfo, c8782aM40720vf);
            if (AdBaseConstants.MIME_APK.equals(downloadInfo.getMimeType())) {
                C7325vf.m30852vf().m30854vf(downloadInfo, c8782aM40720vf.mo40673a(), c8782aM40720vf.mo40685l(), c8782aM40720vf.mo40682i(), downloadInfo.getTitle(), c8782aM40720vf.mo40677dt(), downloadInfo.getTargetFilePath());
                return;
            }
            return;
        }
        if (i2 == 3) {
            C8962vf.m41961vf().m41981vf("download_notification", "download_notification_install", C8276vf.m37782a(new JSONObject(), downloadInfo), c8782aM40720vf);
            return;
        }
        if (i2 == 5) {
            C8962vf.m41961vf().m41980vf("download_notification", "download_notification_pause", c8782aM40720vf);
        } else if (i2 == 6) {
            C8962vf.m41961vf().m41980vf("download_notification", "download_notification_continue", c8782aM40720vf);
        } else {
            if (i2 != 7) {
                return;
            }
            C8962vf.m41961vf().m41980vf("download_notification", "download_notification_click", c8782aM40720vf);
        }
    }

    @Override // com.byazt.p669t.InterfaceC10085i
    /* JADX INFO: renamed from: vf */
    public boolean mo47809vf(int i, boolean z) {
        if (C7321l.m30807lg() != null) {
            return C7321l.m30807lg().m51620vf(z);
        }
        return false;
    }

    @Override // com.byazt.p669t.InterfaceC10085i
    /* JADX INFO: renamed from: vf */
    public void mo47807vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        C8278y.m37832vf().m37841vf(downloadInfo);
        if (C8187vf.m37102vf(downloadInfo.getId()).m37116vf("report_download_cancel", 1) == 1) {
            C8962vf.m41961vf().m41975vf(downloadInfo, new BaseException(1012, ""));
        } else {
            C8962vf.m41961vf().m41966a(downloadInfo, new BaseException(1012, ""));
        }
    }

    @Override // com.byazt.p669t.InterfaceC10085i
    /* JADX INFO: renamed from: vf */
    public void mo47805vf(int i, int i2, String str, String str2, String str3) {
        DownloadInfo downloadInfo;
        Context context = this.f44594vf;
        if (context == null || (downloadInfo = Downloader.getInstance(context).getDownloadInfo(i)) == null || downloadInfo.getStatus() != -3) {
            return;
        }
        downloadInfo.setPackageName(str2);
        C7314a.m30676vf().m30678vf(this.f44594vf, downloadInfo);
    }

    @Override // com.byazt.p669t.InterfaceC10085i
    /* JADX INFO: renamed from: vf */
    public boolean mo47808vf() {
        return C7314a.m30676vf().m30677a();
    }
}
