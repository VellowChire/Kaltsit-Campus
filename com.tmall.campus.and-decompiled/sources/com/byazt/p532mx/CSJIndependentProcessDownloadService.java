package com.byazt.p532mx;

import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 234})
public class CSJIndependentProcessDownloadService extends CSJDownloadService {
    @Override // com.byazt.p532mx.CSJDownloadService, android.app.Service
    public void onCreate() {
        super.onCreate();
        C9018t.m42271vf(this);
        if (C9018t.m42234if() == null) {
            C9018t.m42279vf(new C9004cp());
        }
        InterfaceC9014lg interfaceC9014lgM42260td = C9018t.m42260td();
        this.f40007vf = interfaceC9014lgM42260td;
        interfaceC9014lgM42260td.mo42199vf(new WeakReference(this));
    }
}
