package anet.channel.request;

import anet.channel.util.ALog;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySession;

/* JADX INFO: loaded from: classes.dex */
public class TnetCancelable implements Cancelable {
    public static final TnetCancelable NULL = new TnetCancelable(null, 0, null);
    public final String seq;
    public final SpdySession spdySession;
    public final int streamId;

    public TnetCancelable(SpdySession spdySession, int i, String str) {
        this.spdySession = spdySession;
        this.streamId = i;
        this.seq = str;
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        int i;
        try {
            if (this.spdySession == null || (i = this.streamId) == 0) {
                return;
            }
            ALog.m357i("awcn.TnetCancelable", "cancel tnet request", this.seq, "streamId", Integer.valueOf(i));
            this.spdySession.streamReset(this.streamId, 5);
        } catch (SpdyErrorException e) {
            ALog.m355e("awcn.TnetCancelable", "request cancel failed.", this.seq, e, "errorCode", Integer.valueOf(e.SpdyErrorGetCode()));
        }
    }
}
