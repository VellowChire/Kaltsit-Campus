package com.tmall.campus.weex2;

import com.taobao.phenix.compat.SimpleDiskCacheSupplier;
import com.taobao.phenix.compat.TBNetwork4Phenix;
import com.taobao.phenix.intf.Phenix;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.weex2.push.WeexPushProcessor;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;

/* JADX INFO: compiled from: WeexInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "weex", priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/weex2/WeexInitJob;", "Ljava/lang/Runnable;", "()V", "run", "", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WeexInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Logger.d$default(Logger.INSTANCE, "WeexInitJob", "start", null, 4, null);
        Phenix.instance().with(AppInfo.getAppContext());
        Phenix.instance().diskCacheBuilder().with(new SimpleDiskCacheSupplier());
        TBNetwork4Phenix.setupHttpLoader(AppInfo.getAppContext());
        TBNetwork4Phenix.setUseNewThread(true);
        Phenix.instance().build();
        WeexPushProcessor.INSTANCE.init();
    }
}
