package com.byazt.p354eq;

import com.byazt.p649se.AbstractC9900i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;

/* JADX INFO: renamed from: com.byazt.eq.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 27, 71})
public class C7676dt extends AbstractC9900i {

    /* JADX INFO: renamed from: vf */
    public AbstractC10288t f32721vf;

    public C7676dt(AbstractC10288t abstractC10288t) {
        this.f32721vf = abstractC10288t;
    }

    @Override // com.byazt.p649se.AbstractC9900i
    public void changeDownloadStatus() {
        AbstractC10288t abstractC10288t = this.f32721vf;
        if (abstractC10288t != null) {
            if (abstractC10288t.getDownloadStatus() == 3) {
                this.f32721vf.resumeAppDownload();
            } else if (this.f32721vf.getDownloadStatus() == 2) {
                this.f32721vf.pauseAppDownload();
            }
        }
    }

    @Override // com.byazt.p649se.AbstractC9900i
    public void cancelDownload() {
        AbstractC10288t abstractC10288t = this.f32721vf;
        if (abstractC10288t != null) {
            abstractC10288t.cancelDownload();
        }
    }
}
