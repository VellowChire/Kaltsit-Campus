package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.AAIDResult;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.j */
/* JADX INFO: compiled from: AAIDCallable.java */
/* JADX INFO: loaded from: classes5.dex */
public class CallableC12686j implements Callable<AAIDResult> {

    /* JADX INFO: renamed from: a */
    public Context f53466a;

    public CallableC12686j(Context context) {
        this.f53466a = context;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public AAIDResult call() throws Exception {
        Context context = this.f53466a;
        if (context == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        String strM57136c = C12691o.m57136c(context);
        AAIDResult aAIDResult = new AAIDResult();
        aAIDResult.setId(strM57136c);
        return aAIDResult;
    }
}
