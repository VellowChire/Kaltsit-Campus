package anet.channel.request;

import anet.channel.util.ALog;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class FutureCancelable implements Cancelable {
    public static final FutureCancelable NULL = new FutureCancelable(null, null);
    public final Future<?> future;
    public final String seq;

    public FutureCancelable(Future<?> future, String str) {
        this.future = future;
        this.seq = str;
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        if (this.future != null) {
            ALog.m357i("awcn.FutureCancelable", "cancel request", this.seq, new Object[0]);
            this.future.cancel(true);
        }
    }
}
