package com.byazt.p804za;

import com.byazt.p335du.C7565w;
import com.byazt.p545nl.C9154g;
import com.byazt.p631rm.AbsServerManager;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2002, 2514})
public class DownloaderServerManager extends AbsServerManager {
    @Override // com.byazt.p631rm.AbsServerManager, android.content.ContentProvider
    public boolean onCreate() {
        try {
            C9154g.m42993vf(getContext());
        } catch (Throwable th) {
            C7565w.m32366vf(th);
        }
        return super.onCreate();
    }
}
