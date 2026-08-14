package com.byazt.p708uw;

import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10082fo;
import com.byazt.p669t.InterfaceC10094z;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.uw.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 53, 15})
public class C10274t implements InterfaceC10094z {

    /* JADX INFO: renamed from: vf */
    public static volatile C10274t f46575vf;

    /* JADX INFO: renamed from: a */
    public List<InterfaceC10094z> f46576a;

    /* JADX INFO: renamed from: vf */
    public static C10274t m50272vf() {
        if (f46575vf == null) {
            synchronized (C10274t.class) {
                try {
                    if (f46575vf == null) {
                        f46575vf = new C10274t();
                    }
                } finally {
                }
            }
        }
        return f46575vf;
    }

    private C10274t() {
        ArrayList arrayList = new ArrayList();
        this.f46576a = arrayList;
        arrayList.add(new C10273a());
        this.f46576a.add(new C10275vf());
    }

    @Override // com.byazt.p669t.InterfaceC10094z
    /* JADX INFO: renamed from: vf */
    public void mo49101vf(DownloadInfo downloadInfo, InterfaceC10082fo interfaceC10082fo) {
        if (downloadInfo != null && this.f46576a.size() != 0) {
            m50273vf(downloadInfo, 0, interfaceC10082fo);
        } else if (interfaceC10082fo != null) {
            interfaceC10082fo.mo46489vf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50273vf(final DownloadInfo downloadInfo, final int i, final InterfaceC10082fo interfaceC10082fo) {
        if (i == this.f46576a.size() || i < 0) {
            interfaceC10082fo.mo46489vf();
        } else {
            this.f46576a.get(i).mo49101vf(downloadInfo, new InterfaceC10082fo() { // from class: com.byazt.uw.t.1
                @Override // com.byazt.p669t.InterfaceC10082fo
                /* JADX INFO: renamed from: vf */
                public void mo46489vf() {
                    C10274t.this.m50273vf(downloadInfo, i + 1, interfaceC10082fo);
                }
            });
        }
    }
}
