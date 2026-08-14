package com.byazt.p532mx;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.p532mx.CSJDownloadService;
import com.byazt.p645s.DownloadTask;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.mx.lg */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9014lg<T extends CSJDownloadService> {
    /* JADX INFO: renamed from: a */
    void mo32729a(DownloadTask downloadTask);

    /* JADX INFO: renamed from: a */
    boolean mo42196a();

    /* JADX INFO: renamed from: dt */
    void mo42197dt();

    void startService();

    /* JADX INFO: renamed from: t */
    void mo32951t();

    /* JADX INFO: renamed from: t */
    void mo32730t(DownloadTask downloadTask);

    /* JADX INFO: renamed from: vf */
    IBinder mo32731vf(Intent intent);

    /* JADX INFO: renamed from: vf */
    void mo32732vf(int i);

    /* JADX INFO: renamed from: vf */
    void mo42198vf(int i, Notification notification);

    /* JADX INFO: renamed from: vf */
    void mo32952vf(Intent intent, int i, int i2);

    /* JADX INFO: renamed from: vf */
    void mo32733vf(InterfaceC9009h interfaceC9009h);

    /* JADX INFO: renamed from: vf */
    void mo42199vf(WeakReference<T> weakReference);

    /* JADX INFO: renamed from: vf */
    void mo42200vf(boolean z);

    /* JADX INFO: renamed from: vf */
    boolean mo42201vf();
}
