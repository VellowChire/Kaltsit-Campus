package com.vivo.push.p1583c;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C24045e;
import com.vivo.push.p1582b.C23997u;
import com.vivo.push.p1582b.C24000x;
import com.vivo.push.util.C24067e;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24088z;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: com.vivo.push.c.ae */
/* JADX INFO: compiled from: OnUndoMsgReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24009ae extends AbstractC24036y {
    public C24009ae(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C23997u c23997u = (C23997u) abstractC24057o;
        if (C24045e.m83498a().m83534g() && !m83474a(C24088z.m83691d(this.f75759a), c23997u.m83433e(), c23997u.m83435i())) {
            C24077o.m83645d("OnUndoMsgTask", " vertify msg is error ");
            C24000x c24000x = new C24000x(1021L);
            HashMap<String, String> map = new HashMap<>();
            map.put("messageID", String.valueOf(c23997u.m83434f()));
            Context context = this.f75759a;
            String strM83687b = C24088z.m83687b(context, context.getPackageName());
            if (!TextUtils.isEmpty(strM83687b)) {
                map.put("remoteAppId", strM83687b);
            }
            c24000x.m83438a(map);
            C24045e.m83498a().m83515a(c24000x);
            return;
        }
        boolean zRepealNotifyById = NotifyAdapterUtil.repealNotifyById(this.f75759a, c23997u.m83432d());
        C24077o.m83645d("OnUndoMsgTask", "undo message " + c23997u.m83432d() + ", " + zRepealNotifyById);
        if (zRepealNotifyById) {
            C24077o.m83642b(this.f75759a, "回收client通知成功, 上报埋点 1031, messageId = " + c23997u.m83432d());
            C24067e.m83604a(this.f75759a, c23997u.m83432d(), 1031L);
            return;
        }
        C24077o.m83645d("OnUndoMsgTask", "undo message fail，messageId = " + c23997u.m83432d());
        C24077o.m83644c(this.f75759a, "回收client通知失败，messageId = " + c23997u.m83432d());
    }
}
