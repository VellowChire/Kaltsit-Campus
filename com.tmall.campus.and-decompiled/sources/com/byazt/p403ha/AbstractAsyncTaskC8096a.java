package com.byazt.p403ha;

import android.os.AsyncTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.ThreadFactoryC10187y;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ha.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 977, 63})
public abstract class AbstractAsyncTaskC8096a<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {

    /* JADX INFO: renamed from: vf */
    public static final Executor f34986vf = new C8097dt(0, 20, 3, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC10187y("PAsyncTask"));

    /* JADX INFO: renamed from: vf */
    public AsyncTask<Params, Progress, Result> m36354vf(Params... paramsArr) {
        return executeOnExecutor(f34986vf, paramsArr);
    }
}
