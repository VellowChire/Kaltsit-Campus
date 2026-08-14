package com.vivo.push.p1583c;

import android.text.TextUtils;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.C24045e;
import com.vivo.push.p1583c.C24029r;
import com.vivo.push.util.C24067e;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24088z;
import java.util.HashMap;

/* JADX INFO: renamed from: com.vivo.push.c.t */
/* JADX INFO: compiled from: OnNotificationArrivedReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24031t implements C24029r.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ RunnableC24030s f75704a;

    public C24031t(RunnableC24030s runnableC24030s) {
        this.f75704a = runnableC24030s;
    }

    @Override // com.vivo.push.p1583c.C24029r.a
    /* JADX INFO: renamed from: a */
    public final void mo83468a() {
        long jM83539l = C24045e.m83498a().m83539l();
        if (jM83539l < 1400 && jM83539l != 1340) {
            C24077o.m83639b("OnNotificationArrivedTask", "引擎版本太低，不支持正向展示功能，pushEngineSDKVersion：".concat(String.valueOf(jM83539l)));
            return;
        }
        HashMap map = new HashMap();
        map.put("srt", "1");
        map.put("message_id", String.valueOf(this.f75704a.f75702b.m83434f()));
        String strM83687b = C24088z.m83687b(((AbstractRunnableC24052l) this.f75704a.f75703c).f75759a, ((AbstractRunnableC24052l) this.f75704a.f75703c).f75759a.getPackageName());
        if (!TextUtils.isEmpty(strM83687b)) {
            map.put("app_id", strM83687b);
        }
        map.put("type", "1");
        map.put("dtp", "1");
        C24067e.m83603a(6L, map);
    }

    @Override // com.vivo.push.p1583c.C24029r.a
    /* JADX INFO: renamed from: b */
    public final void mo83469b() {
        HashMap map = new HashMap();
        map.put("messageID", String.valueOf(this.f75704a.f75702b.m83434f()));
        String strM83687b = C24088z.m83687b(((AbstractRunnableC24052l) this.f75704a.f75703c).f75759a, ((AbstractRunnableC24052l) this.f75704a.f75703c).f75759a.getPackageName());
        if (!TextUtils.isEmpty(strM83687b)) {
            map.put("remoteAppId", strM83687b);
        }
        C24067e.m83603a(2122L, map);
    }
}
