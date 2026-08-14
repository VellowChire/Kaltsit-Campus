package com.meizu.cloud.pushsdk.p1195d.p1201e;

import android.content.Context;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16627b;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16628c;
import com.meizu.cloud.pushsdk.p1195d.p1197b.AbstractC16629a;
import com.meizu.cloud.pushsdk.p1195d.p1199c.C16640b;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.EnumC16650b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.e.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16645a {

    /* JADX INFO: renamed from: n */
    public static final String f61968n = "a";

    /* JADX INFO: renamed from: b */
    public AbstractC16629a f61970b;

    /* JADX INFO: renamed from: c */
    public C16648c f61971c;

    /* JADX INFO: renamed from: d */
    public C16647b f61972d;

    /* JADX INFO: renamed from: e */
    public final String f61973e;

    /* JADX INFO: renamed from: f */
    public final String f61974f;

    /* JADX INFO: renamed from: g */
    public final boolean f61975g;

    /* JADX INFO: renamed from: h */
    public final EnumC16650b f61976h;

    /* JADX INFO: renamed from: i */
    public final boolean f61977i;

    /* JADX INFO: renamed from: j */
    public final long f61978j;

    /* JADX INFO: renamed from: k */
    public final int f61979k;

    /* JADX INFO: renamed from: l */
    public final TimeUnit f61980l;

    /* JADX INFO: renamed from: a */
    public final String f61969a = PushManager.TAG;

    /* JADX INFO: renamed from: m */
    public final AtomicBoolean f61981m = new AtomicBoolean(true);

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.e.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC16629a f61982a;

        /* JADX INFO: renamed from: b */
        public final String f61983b;

        /* JADX INFO: renamed from: c */
        public final String f61984c;

        /* JADX INFO: renamed from: d */
        public final Context f61985d;

        /* JADX INFO: renamed from: e */
        public C16648c f61986e = null;

        /* JADX INFO: renamed from: f */
        public boolean f61987f = false;

        /* JADX INFO: renamed from: g */
        public EnumC16650b f61988g = EnumC16650b.OFF;

        /* JADX INFO: renamed from: h */
        public boolean f61989h = false;

        /* JADX INFO: renamed from: i */
        public long f61990i = 600;

        /* JADX INFO: renamed from: j */
        public long f61991j = 300;

        /* JADX INFO: renamed from: k */
        public long f61992k = 15;

        /* JADX INFO: renamed from: l */
        public int f61993l = 10;

        /* JADX INFO: renamed from: m */
        public TimeUnit f61994m = TimeUnit.SECONDS;

        public a(AbstractC16629a abstractC16629a, String str, String str2, Context context, Class<? extends AbstractC16645a> cls) {
            this.f61982a = abstractC16629a;
            this.f61983b = str;
            this.f61984c = str2;
            this.f61985d = context;
        }

        /* JADX INFO: renamed from: a */
        public a m72889a(int i) {
            this.f61993l = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72890a(C16648c c16648c) {
            this.f61986e = c16648c;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72891a(EnumC16650b enumC16650b) {
            this.f61988g = enumC16650b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72892a(Boolean bool) {
            this.f61987f = bool.booleanValue();
            return this;
        }
    }

    public AbstractC16645a(a aVar) {
        this.f61970b = aVar.f61982a;
        this.f61974f = aVar.f61984c;
        this.f61975g = aVar.f61987f;
        this.f61973e = aVar.f61983b;
        this.f61971c = aVar.f61986e;
        this.f61976h = aVar.f61988g;
        boolean z = aVar.f61989h;
        this.f61977i = z;
        this.f61978j = aVar.f61992k;
        int i = aVar.f61993l;
        this.f61979k = i < 2 ? 2 : i;
        this.f61980l = aVar.f61994m;
        if (z) {
            this.f61972d = new C16647b(aVar.f61990i, aVar.f61991j, aVar.f61994m, aVar.f61985d);
        }
        C16651c.m72923a(aVar.f61988g);
        C16651c.m72926c(f61968n, "Tracker created successfully.", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public final C16627b m72883a(List<C16627b> list) {
        if (this.f61977i) {
            list.add(this.f61972d.m72895a());
        }
        C16648c c16648c = this.f61971c;
        if (c16648c != null) {
            if (!c16648c.m72902a().isEmpty()) {
                list.add(new C16627b("geolocation", this.f61971c.m72902a()));
            }
            if (!this.f61971c.m72906b().isEmpty()) {
                list.add(new C16627b("mobileinfo", this.f61971c.m72906b()));
            }
        }
        LinkedList linkedList = new LinkedList();
        Iterator<C16627b> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().mo72790a());
        }
        return new C16627b("push_extra_info", linkedList);
    }

    /* JADX INFO: renamed from: a */
    public void m72884a() {
        if (this.f61981m.get()) {
            m72888b().mo72802a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72885a(C16628c c16628c, List<C16627b> list, boolean z) {
        if (this.f61971c != null) {
            c16628c.m72796a(new HashMap(this.f61971c.m72908c()));
            c16628c.m72795a("et", m72883a(list).mo72790a());
        }
        C16651c.m72926c(f61968n, "Adding new payload to event storage: %s", c16628c);
        this.f61970b.mo72805a(c16628c, z);
    }

    /* JADX INFO: renamed from: a */
    public void mo72886a(C16640b c16640b, boolean z) {
        if (this.f61981m.get()) {
            m72885a(c16640b.m72847e(), c16640b.m72838a(), z);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72887a(C16648c c16648c) {
        this.f61971c = c16648c;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC16629a m72888b() {
        return this.f61970b;
    }
}
