package com.smartdigimkt.p1405s4;

import android.os.FileObserver;

/* JADX INFO: renamed from: com.smartdigimkt.s4.y */
/* JADX INFO: loaded from: classes6.dex */
public final class FileObserverC18897y extends FileObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18898z f68954a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileObserverC18897y(C18898z c18898z, String str) {
        super(str, 2);
        this.f68954a = c18898z;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (this.f68954a.f68970O.hasMessages(1)) {
            return;
        }
        this.f68954a.f68970O.sendEmptyMessageDelayed(1, 30L);
    }
}
