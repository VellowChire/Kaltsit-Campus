package anet.channel.session.okhttp;

import anet.channel.request.Cancelable;
import anet.channel.util.ALog;
import com.android.okhttp.Call;

/* JADX INFO: loaded from: classes.dex */
public class OkHttpCancelable implements Cancelable {
    public static final OkHttpCancelable NULL = new OkHttpCancelable(null, null);
    public final Call call;
    public final String seq;

    public OkHttpCancelable(Call call, String str) {
        this.call = call;
        this.seq = str;
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        if (this.call != null) {
            ALog.m357i("awcn.OkHttpCancelable", "cancel request", this.seq, new Object[0]);
            try {
                OkHttpConnector.call_cancel.invoke(this.call, new Object[0]);
            } catch (Exception unused) {
                ALog.m356e("awcn.OkHttpCancelable", "cancel request", this.seq, new Object[0]);
            }
        }
    }
}
