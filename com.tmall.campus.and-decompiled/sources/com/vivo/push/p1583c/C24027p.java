package com.vivo.push.p1583c;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C24045e;
import com.vivo.push.C24053m;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.UnvarnishedMessage;
import com.vivo.push.p1582b.C23984h;
import com.vivo.push.p1582b.C23991o;
import com.vivo.push.p1582b.C24000x;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24088z;
import java.util.HashMap;

/* JADX INFO: renamed from: com.vivo.push.c.p */
/* JADX INFO: compiled from: OnMessageReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24027p extends AbstractC24036y {
    public C24027p(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C23991o c23991o = (C23991o) abstractC24057o;
        C24045e.m83498a().m83515a(new C23984h(String.valueOf(c23991o.m83434f())));
        if (!ClientConfigManagerImpl.getInstance(this.f75759a).isEnablePush()) {
            C24077o.m83645d("OnMessageTask", "command  " + abstractC24057o + " is ignore by disable push ");
            C24000x c24000x = new C24000x(1020L);
            HashMap<String, String> map = new HashMap<>();
            map.put("messageID", String.valueOf(c23991o.m83434f()));
            Context context = this.f75759a;
            String strM83687b = C24088z.m83687b(context, context.getPackageName());
            if (!TextUtils.isEmpty(strM83687b)) {
                map.put("remoteAppId", strM83687b);
            }
            c24000x.m83438a(map);
            C24045e.m83498a().m83515a(c24000x);
            return;
        }
        if (C24045e.m83498a().m83534g() && !m83474a(C24088z.m83691d(this.f75759a), c23991o.m83421d(), c23991o.m83435i())) {
            C24000x c24000x2 = new C24000x(1021L);
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("messageID", String.valueOf(c23991o.m83434f()));
            Context context2 = this.f75759a;
            String strM83687b2 = C24088z.m83687b(context2, context2.getPackageName());
            if (!TextUtils.isEmpty(strM83687b2)) {
                map2.put("remoteAppId", strM83687b2);
            }
            c24000x2.m83438a(map2);
            C24045e.m83498a().m83515a(c24000x2);
            return;
        }
        UnvarnishedMessage unvarnishedMessageM83422e = c23991o.m83422e();
        if (unvarnishedMessageM83422e != null) {
            C24077o.m83645d("OnMessageTask", "tragetType is " + unvarnishedMessageM83422e.getTargetType() + " ; target is " + unvarnishedMessageM83422e.getTragetContent());
            C24053m.m83548b(new RunnableC24028q(this, unvarnishedMessageM83422e));
            return;
        }
        C24077o.m83632a("OnMessageTask", " message is null");
    }
}
