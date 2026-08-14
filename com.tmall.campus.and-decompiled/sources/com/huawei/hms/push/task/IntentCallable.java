package com.huawei.hms.push.task;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.PushNaming;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public class IntentCallable implements Callable<Void> {

    /* JADX INFO: renamed from: a */
    public Context f53598a;

    /* JADX INFO: renamed from: b */
    public Intent f53599b;

    /* JADX INFO: renamed from: c */
    public String f53600c;

    public IntentCallable(Context context, Intent intent, String str) {
        this.f53598a = context;
        this.f53599b = intent;
        this.f53600c = str;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f53598a.sendBroadcast(this.f53599b);
        PushBiUtil.reportExit(this.f53598a, PushNaming.SET_NOTIFY_FLAG, this.f53600c, ErrorEnum.SUCCESS);
        return null;
    }
}
