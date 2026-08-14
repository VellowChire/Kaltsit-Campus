package com.byazt.p648sd;

import android.content.pm.PackageInfo;
import com.byazt.p295cb.C7321l;
import com.byazt.p513m.BaseException;
import com.byazt.p533my.C9030i;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sd.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 63})
public class C9887a implements InterfaceC9056ju {
    @Override // com.byazt.p535n.InterfaceC9056ju
    /* JADX INFO: renamed from: vf */
    public void mo33457vf(DownloadInfo downloadInfo) throws BaseException {
        PackageInfo packageInfoM46469vf = C9696t.m46469vf(C7321l.getContext(), downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
        if (packageInfoM46469vf != null) {
            downloadInfo.setAppVersionCode(packageInfoM46469vf.versionCode);
        }
    }

    @Override // com.byazt.p535n.InterfaceC9056ju
    /* JADX INFO: renamed from: a */
    public boolean mo33456a(DownloadInfo downloadInfo) {
        return downloadInfo != null && C9030i.m42364a() && downloadInfo.getPackageInfo() == null;
    }
}
