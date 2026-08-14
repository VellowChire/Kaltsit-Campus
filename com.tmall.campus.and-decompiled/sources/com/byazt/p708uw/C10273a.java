package com.byazt.p708uw;

import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10082fo;
import com.byazt.p669t.InterfaceC10094z;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.uw.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 53, 63})
public class C10273a implements InterfaceC10094z {
    @Override // com.byazt.p669t.InterfaceC10094z
    /* JADX INFO: renamed from: vf */
    public void mo49101vf(DownloadInfo downloadInfo, InterfaceC10082fo interfaceC10082fo) {
        C8782a c8782aM40720vf;
        if (downloadInfo != null && (c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo)) != null) {
            downloadInfo.setLinkMode(c8782aM40720vf.m40822k());
        }
        if (interfaceC10082fo != null) {
            interfaceC10082fo.mo46489vf();
        }
    }
}
