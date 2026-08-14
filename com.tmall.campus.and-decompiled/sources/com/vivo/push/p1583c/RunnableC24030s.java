package com.vivo.push.p1583c;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.p1582b.C23993q;
import com.vivo.push.util.AsyncTaskC24073k;
import com.vivo.push.util.C24067e;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24078p;
import com.vivo.push.util.C24079q;
import com.vivo.push.util.C24088z;
import java.util.HashMap;

/* JADX INFO: renamed from: com.vivo.push.c.s */
/* JADX INFO: compiled from: OnNotificationArrivedReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24030s implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InsideNotificationItem f75701a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C23993q f75702b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C24029r f75703c;

    public RunnableC24030s(C24029r c24029r, InsideNotificationItem insideNotificationItem, C23993q c23993q) {
        this.f75703c = c24029r;
        this.f75701a = insideNotificationItem;
        this.f75702b = c23993q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int type;
        C24029r c24029r = this.f75703c;
        if (!((AbstractC24036y) c24029r).f75710b.onNotificationMessageArrived(((AbstractRunnableC24052l) c24029r).f75759a, C24078p.m83648a(this.f75701a))) {
            Context context = ((AbstractRunnableC24052l) this.f75703c).f75759a;
            InsideNotificationItem insideNotificationItem = this.f75701a;
            long jM83434f = this.f75702b.m83434f();
            C24029r c24029r2 = this.f75703c;
            AsyncTaskC24073k asyncTaskC24073k = new AsyncTaskC24073k(context, insideNotificationItem, jM83434f, ((AbstractC24036y) c24029r2).f75710b.isAllowNet(((AbstractRunnableC24052l) c24029r2).f75759a), new C24031t(this));
            boolean zIsShowBigPicOnMobileNet = this.f75701a.isShowBigPicOnMobileNet();
            String purePicUrl = this.f75701a.getPurePicUrl();
            if (TextUtils.isEmpty(purePicUrl)) {
                purePicUrl = this.f75701a.getCoverUrl();
            }
            if (!TextUtils.isEmpty(purePicUrl)) {
                C24077o.m83643c("OnNotificationArrivedTask", "showCode=".concat(String.valueOf(zIsShowBigPicOnMobileNet)));
                if (!zIsShowBigPicOnMobileNet) {
                    C24077o.m83636a(((AbstractRunnableC24052l) this.f75703c).f75759a, "mobile net unshow");
                    NetworkInfo networkInfoM83650a = C24079q.m83650a(((AbstractRunnableC24052l) this.f75703c).f75759a);
                    if (networkInfoM83650a != null && networkInfoM83650a.getState() == NetworkInfo.State.CONNECTED && (type = networkInfoM83650a.getType()) != 1 && type == 0) {
                        this.f75701a.clearCoverUrl();
                        this.f75701a.clearPurePicUrl();
                        purePicUrl = null;
                    }
                } else {
                    C24077o.m83636a(((AbstractRunnableC24052l) this.f75703c).f75759a, "mobile net show");
                }
            }
            asyncTaskC24073k.execute(this.f75701a.getIconUrl(), purePicUrl);
            return;
        }
        C24077o.m83639b("OnNotificationArrivedTask", "pkg name : " + ((AbstractRunnableC24052l) this.f75703c).f75759a.getPackageName() + " 应用主动拦截通知");
        C24077o.m83642b(((AbstractRunnableC24052l) this.f75703c).f75759a, "应用主动拦截通知，导致通知无法展示，如需打开请在onNotificationMessageArrived中返回false");
        HashMap map = new HashMap();
        map.put("messageID", String.valueOf(this.f75702b.m83434f()));
        String strM83687b = C24088z.m83687b(((AbstractRunnableC24052l) this.f75703c).f75759a, ((AbstractRunnableC24052l) this.f75703c).f75759a.getPackageName());
        if (!TextUtils.isEmpty(strM83687b)) {
            map.put("remoteAppId", strM83687b);
        }
        C24067e.m83603a(2120L, map);
    }
}
