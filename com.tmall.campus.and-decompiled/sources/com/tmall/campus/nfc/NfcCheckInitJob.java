package com.tmall.campus.nfc;

import com.tmall.campus.apicenter.MTopApiTimeOutConfig;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;

/* JADX INFO: compiled from: NfcCheckInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "nfcCheck", priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/nfc/NfcCheckInitJob;", "Ljava/lang/Runnable;", "()V", "timeOut", "", "run", "", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NfcCheckInitJob implements Runnable {
    public final int timeOut = 5000;

    @Override // java.lang.Runnable
    public void run() {
        NFCLifeCycleCallback.INSTANCE.checkNFCStatus();
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(new NFCLifeCycleCallback());
        MTopApiTimeOutConfig mTopApiTimeOutConfig = MTopApiTimeOutConfig.INSTANCE;
        int i = this.timeOut;
        mTopApiTimeOutConfig.add("mtop.tmall.campus.guide.nfc.card.usr.parse", i, i);
    }
}
