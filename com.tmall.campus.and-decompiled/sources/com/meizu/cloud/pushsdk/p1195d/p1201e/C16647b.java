package com.meizu.cloud.pushsdk.p1195d.p1201e;

import android.content.Context;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16627b;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16649a;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.e.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16647b {

    /* JADX INFO: renamed from: a */
    public static final String f62002a = "b";

    /* JADX INFO: renamed from: b */
    public String f62003b;

    /* JADX INFO: renamed from: c */
    public String f62004c;

    /* JADX INFO: renamed from: d */
    public String f62005d;

    /* JADX INFO: renamed from: e */
    public int f62006e;

    /* JADX INFO: renamed from: f */
    public final String f62007f = "SQLITE";

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f62008g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h */
    public long f62009h;

    /* JADX INFO: renamed from: i */
    public final long f62010i;

    /* JADX INFO: renamed from: j */
    public final long f62011j;

    /* JADX INFO: renamed from: k */
    public final Context f62012k;

    public C16647b(long j, long j2, TimeUnit timeUnit, Context context) {
        this.f62004c = null;
        this.f62006e = 0;
        this.f62010i = timeUnit.toMillis(j);
        this.f62011j = timeUnit.toMillis(j2);
        this.f62012k = context;
        Map mapM72900f = m72900f();
        if (mapM72900f == null) {
            this.f62003b = C16653e.m72935b();
        } else {
            try {
                String string = mapM72900f.get("userId").toString();
                String string2 = mapM72900f.get(ChannelProtocol.SessionId).toString();
                int iIntValue = ((Integer) mapM72900f.get("sessionIndex")).intValue();
                this.f62003b = string;
                this.f62006e = iIntValue;
                this.f62004c = string2;
            } catch (Exception e) {
                C16651c.m72924a(f62002a, "Exception occurred retrieving session info from file: %s", e.getMessage());
                this.f62003b = C16653e.m72935b();
            }
        }
        m72898d();
        m72901g();
        C16651c.m72926c(f62002a, "Tracker Session Object created.", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public C16627b m72895a() {
        C16651c.m72926c(f62002a, "Getting session context...", new Object[0]);
        m72901g();
        return new C16627b("client_session", m72897c());
    }

    /* JADX INFO: renamed from: b */
    public void m72896b() {
        C16651c.m72925b(f62002a, "Checking and updating session information.", new Object[0]);
        if (C16653e.m72933a(this.f62009h, System.currentTimeMillis(), this.f62008g.get() ? this.f62011j : this.f62010i)) {
            return;
        }
        m72898d();
        m72901g();
    }

    /* JADX INFO: renamed from: c */
    public Map m72897c() {
        HashMap map = new HashMap(8);
        map.put("userId", this.f62003b);
        map.put(ChannelProtocol.SessionId, this.f62004c);
        map.put("previousSessionId", this.f62005d);
        map.put("sessionIndex", Integer.valueOf(this.f62006e));
        map.put("storageMechanism", "SQLITE");
        return map;
    }

    /* JADX INFO: renamed from: d */
    public final void m72898d() {
        this.f62005d = this.f62004c;
        this.f62004c = C16653e.m72935b();
        this.f62006e++;
        String str = f62002a;
        C16651c.m72925b(str, "Session information is updated:", new Object[0]);
        C16651c.m72925b(str, " + Session ID: %s", this.f62004c);
        C16651c.m72925b(str, " + Previous Session ID: %s", this.f62005d);
        C16651c.m72925b(str, " + Session Index: %s", Integer.valueOf(this.f62006e));
        m72899e();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m72899e() {
        return C16649a.m72918a("snowplow_session_vars", m72897c(), this.f62012k);
    }

    /* JADX INFO: renamed from: f */
    public final Map m72900f() {
        return C16649a.m72917a("snowplow_session_vars", this.f62012k);
    }

    /* JADX INFO: renamed from: g */
    public final void m72901g() {
        this.f62009h = System.currentTimeMillis();
    }
}
