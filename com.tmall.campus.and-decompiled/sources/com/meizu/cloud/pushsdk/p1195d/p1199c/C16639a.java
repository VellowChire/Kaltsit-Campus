package com.meizu.cloud.pushsdk.p1195d.p1199c;

import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16627b;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16628c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16652d;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.c.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16639a {

    /* JADX INFO: renamed from: a */
    public final List<C16627b> f61932a;

    /* JADX INFO: renamed from: b */
    public final long f61933b;

    /* JADX INFO: renamed from: c */
    public final String f61934c;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.c.a$a */
    public static abstract class a<T extends a<T>> {

        /* JADX INFO: renamed from: a */
        public List<C16627b> f61935a = new LinkedList();

        /* JADX INFO: renamed from: b */
        public long f61936b = System.currentTimeMillis();

        /* JADX INFO: renamed from: c */
        public String f61937c = C16653e.m72935b();

        /* JADX INFO: renamed from: a */
        public abstract T mo72844a();

        /* JADX INFO: renamed from: a */
        public T m72845a(long j) {
            this.f61936b = j;
            return (T) mo72844a();
        }
    }

    public C16639a(a<?> aVar) {
        C16652d.m72927a(aVar.f61935a);
        C16652d.m72927a(aVar.f61937c);
        C16652d.m72929a(!aVar.f61937c.isEmpty(), "eventId cannot be empty");
        this.f61932a = aVar.f61935a;
        this.f61933b = aVar.f61936b;
        this.f61934c = aVar.f61937c;
    }

    /* JADX INFO: renamed from: a */
    public C16628c m72837a(C16628c c16628c) {
        c16628c.mo72791a(NotificationStyle.EXPANDABLE_IMAGE_URL, m72840c());
        c16628c.mo72791a(TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.toString(m72839b()));
        return c16628c;
    }

    /* JADX INFO: renamed from: a */
    public List<C16627b> m72838a() {
        return new ArrayList(this.f61932a);
    }

    /* JADX INFO: renamed from: b */
    public long m72839b() {
        return this.f61933b;
    }

    /* JADX INFO: renamed from: c */
    public String m72840c() {
        return this.f61934c;
    }
}
