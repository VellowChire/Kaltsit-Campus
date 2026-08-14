package com.byazt.p708uw;

import androidx.annotation.NonNull;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p609ql.C9611g;
import com.byazt.p609ql.C9614t;
import com.byazt.p609ql.C9616w;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10082fo;
import com.byazt.p669t.InterfaceC10094z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p707uv.InterfaceC10272vf;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;

/* JADX INFO: renamed from: com.byazt.uw.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 53, 16})
public class C10275vf implements InterfaceC10094z {
    @Override // com.byazt.p669t.InterfaceC10094z
    /* JADX INFO: renamed from: vf */
    public void mo49101vf(DownloadInfo downloadInfo, final InterfaceC10082fo interfaceC10082fo) {
        m50277vf(downloadInfo, new InterfaceC10272vf() { // from class: com.byazt.uw.vf.1
            @Override // com.byazt.p707uv.InterfaceC10272vf
            /* JADX INFO: renamed from: vf */
            public void mo50271vf() {
                interfaceC10082fo.mo46489vf();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m50277vf(final DownloadInfo downloadInfo, @NonNull final InterfaceC10272vf interfaceC10272vf) {
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        if (c8782aM40720vf != null && C9611g.m46048vf(c8782aM40720vf)) {
            TTDelegateActivity.m78433vf(c8782aM40720vf, new InterfaceC10272vf() { // from class: com.byazt.uw.vf.2
                @Override // com.byazt.p707uv.InterfaceC10272vf
                /* JADX INFO: renamed from: vf */
                public void mo50271vf() {
                    C10275vf.this.m50275a(downloadInfo, interfaceC10272vf);
                }
            });
        } else {
            m50275a(downloadInfo, interfaceC10272vf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m50275a(DownloadInfo downloadInfo, @NonNull final InterfaceC10272vf interfaceC10272vf) {
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        boolean zM46078vf = C9616w.m46078vf(c8782aM40720vf);
        boolean zM46069a = C9616w.m46069a(c8782aM40720vf);
        if (!zM46078vf || !zM46069a) {
            interfaceC10272vf.mo50271vf();
        } else {
            C9614t.m46055vf(c8782aM40720vf, new InterfaceC10272vf() { // from class: com.byazt.uw.vf.3
                @Override // com.byazt.p707uv.InterfaceC10272vf
                /* JADX INFO: renamed from: vf */
                public void mo50271vf() {
                    interfaceC10272vf.mo50271vf();
                }
            });
        }
    }
}
