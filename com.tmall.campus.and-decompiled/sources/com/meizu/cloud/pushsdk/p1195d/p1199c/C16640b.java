package com.meizu.cloud.pushsdk.p1195d.p1199c;

import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16628c;
import com.meizu.cloud.pushsdk.p1195d.p1199c.C16639a;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16640b extends C16639a {

    /* JADX INFO: renamed from: a */
    public final String f61938a;

    /* JADX INFO: renamed from: b */
    public final String f61939b;

    /* JADX INFO: renamed from: c */
    public final String f61940c;

    /* JADX INFO: renamed from: d */
    public final String f61941d;

    /* JADX INFO: renamed from: e */
    public final String f61942e;

    /* JADX INFO: renamed from: f */
    public final String f61943f;

    /* JADX INFO: renamed from: g */
    public final String f61944g;

    /* JADX INFO: renamed from: h */
    public final String f61945h;

    /* JADX INFO: renamed from: i */
    public final int f61946i;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.c.b$a */
    public static abstract class a<T extends a<T>> extends C16639a.a<T> {

        /* JADX INFO: renamed from: a */
        public String f61947a;

        /* JADX INFO: renamed from: b */
        public String f61948b;

        /* JADX INFO: renamed from: c */
        public String f61949c;

        /* JADX INFO: renamed from: d */
        public String f61950d;

        /* JADX INFO: renamed from: e */
        public String f61951e;

        /* JADX INFO: renamed from: f */
        public String f61952f;

        /* JADX INFO: renamed from: g */
        public String f61953g;

        /* JADX INFO: renamed from: h */
        public String f61954h;

        /* JADX INFO: renamed from: i */
        public int f61955i = 0;

        /* JADX INFO: renamed from: a */
        public T m72857a(int i) {
            this.f61955i = i;
            return mo72844a();
        }

        /* JADX INFO: renamed from: a */
        public T m72858a(String str) {
            this.f61947a = str;
            return mo72844a();
        }

        /* JADX INFO: renamed from: b */
        public T m72859b(String str) {
            this.f61948b = str;
            return mo72844a();
        }

        /* JADX INFO: renamed from: b */
        public C16640b m72860b() {
            return new C16640b(this);
        }

        /* JADX INFO: renamed from: c */
        public T m72861c(String str) {
            this.f61949c = str;
            return mo72844a();
        }

        /* JADX INFO: renamed from: d */
        public T m72862d(String str) {
            this.f61950d = str;
            return mo72844a();
        }

        /* JADX INFO: renamed from: e */
        public T m72863e(String str) {
            this.f61951e = str;
            return mo72844a();
        }

        /* JADX INFO: renamed from: f */
        public T m72864f(String str) {
            this.f61952f = str;
            return mo72844a();
        }

        /* JADX INFO: renamed from: g */
        public T m72865g(String str) {
            this.f61953g = str;
            return mo72844a();
        }

        /* JADX INFO: renamed from: h */
        public T m72866h(String str) {
            this.f61954h = str;
            return mo72844a();
        }
    }

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.c.b$b */
    public static class b extends a<b> {
        public b() {
        }

        @Override // com.meizu.cloud.pushsdk.p1195d.p1199c.C16639a.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b mo72844a() {
            return this;
        }
    }

    public C16640b(a<?> aVar) {
        super(aVar);
        this.f61939b = aVar.f61948b;
        this.f61940c = aVar.f61949c;
        this.f61938a = aVar.f61947a;
        this.f61941d = aVar.f61950d;
        this.f61942e = aVar.f61951e;
        this.f61943f = aVar.f61952f;
        this.f61944g = aVar.f61953g;
        this.f61945h = aVar.f61954h;
        this.f61946i = aVar.f61955i;
    }

    /* JADX INFO: renamed from: d */
    public static a<?> m72846d() {
        return new b();
    }

    /* JADX INFO: renamed from: e */
    public C16628c m72847e() {
        C16628c c16628c = new C16628c();
        c16628c.mo72791a("en", this.f61938a);
        c16628c.mo72791a("ti", this.f61939b);
        c16628c.mo72791a(AppIconSetting.DEFAULT_LARGE_ICON, this.f61940c);
        c16628c.mo72791a(XStateConstants.KEY_PV, this.f61941d);
        c16628c.mo72791a("pn", this.f61942e);
        c16628c.mo72791a("si", this.f61943f);
        c16628c.mo72791a("ms", this.f61944g);
        c16628c.mo72791a("ect", this.f61945h);
        c16628c.m72795a(BrightRemindSetting.BRIGHT_REMIND, Integer.valueOf(this.f61946i));
        return m72837a(c16628c);
    }
}
