package com.byazt.p535n;

import com.byazt.p495l.C8763vf;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 48, 16})
public abstract class AbstractC9072vf extends AbsDownloadListener implements InterfaceC9071tn {

    /* JADX INFO: renamed from: vf */
    public static final String f40220vf = "vf";

    /* JADX INFO: renamed from: vf */
    public void mo30894vf(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(f40220vf, " onWaitingDownloadCompleteHandler -- " + downloadInfo.getName());
    }
}
