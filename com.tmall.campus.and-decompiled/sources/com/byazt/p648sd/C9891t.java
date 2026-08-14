package com.byazt.p648sd;

import com.byazt.p295cb.C7321l;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p513m.BaseException;
import com.byazt.p528ms.C8991a;
import com.byazt.p533my.C9031ju;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10567h;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.sd.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 15})
public class C9891t implements InterfaceC9056ju {
    @Override // com.byazt.p535n.InterfaceC9056ju
    /* JADX INFO: renamed from: vf */
    public void mo33457vf(DownloadInfo downloadInfo) throws BaseException {
        InterfaceC10567h interfaceC10567hM30832z = C7321l.m30832z();
        if (downloadInfo == null || interfaceC10567hM30832z == null) {
            return;
        }
        File fileM47801vf = m47801vf(downloadInfo.getPackageName(), downloadInfo.getTargetFilePath());
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        if (c8782aM40720vf != null) {
            C9031ju.m42415vf(c8782aM40720vf.mo40687mj());
        }
        downloadInfo.setMimeType(AdBaseConstants.MIME_APK);
        downloadInfo.setName(fileM47801vf.getName());
        downloadInfo.setMd5(null);
    }

    @Override // com.byazt.p535n.InterfaceC9056ju
    /* JADX INFO: renamed from: a */
    public boolean mo33456a(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            return C8991a.m42084vf(C8187vf.m37102vf(downloadInfo.getId()), downloadInfo.getMimeType());
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private File m47801vf(String str, String str2) {
        File file = new File(str2);
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            str = name.substring(0, iLastIndexOf);
        }
        return new File(file.getParent(), str + ".apk");
    }
}
