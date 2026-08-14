package com.anythink.core.common.inner.mixad.p130c.p131a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4716a {

    /* JADX INFO: renamed from: a */
    private ATNativeAdInfo f13960a;

    /* JADX INFO: renamed from: b */
    private C4682x f13961b;

    /* JADX INFO: renamed from: c */
    private AbstractC4681w<?> f13962c;

    /* JADX INFO: renamed from: d */
    private Context f13963d;

    /* JADX INFO: renamed from: e */
    private WeakReference<Context> f13964e;

    /* JADX INFO: renamed from: f */
    private boolean f13965f;

    /* JADX INFO: renamed from: g */
    private String f13966g;

    /* JADX INFO: renamed from: h */
    private int f13967h;

    /* JADX INFO: renamed from: i */
    private boolean f13968i;

    /* JADX INFO: renamed from: j */
    private InterfaceC4838b f13969j;

    /* JADX INFO: renamed from: k */
    private View f13970k;

    /* JADX INFO: renamed from: l */
    private int f13971l;

    /* JADX INFO: renamed from: m */
    private int f13972m;

    public /* synthetic */ C4716a(byte b) {
        this();
    }

    private C4716a() {
    }

    /* JADX INFO: renamed from: a */
    public final ATNativeAdInfo m10959a() {
        return this.f13960a;
    }

    /* JADX INFO: renamed from: b */
    public final C4682x m10961b() {
        return this.f13961b;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC4681w<?> m10962c() {
        return this.f13962c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10963d() {
        return this.f13965f;
    }

    /* JADX INFO: renamed from: e */
    public final String m10964e() {
        return this.f13966g;
    }

    /* JADX INFO: renamed from: f */
    public final int m10965f() {
        return this.f13967h;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10966g() {
        return this.f13968i;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC4838b m10967h() {
        return this.f13969j;
    }

    /* JADX INFO: renamed from: i */
    public final View m10968i() {
        return this.f13970k;
    }

    /* JADX INFO: renamed from: a */
    public final void m10960a(View view) {
        this.f13970k = view;
    }

    /* JADX INFO: renamed from: j */
    public final Context m10969j() {
        Context context = this.f13963d;
        WeakReference<Context> weakReference = this.f13964e;
        if (weakReference != null && weakReference.get() != null) {
            context = this.f13964e.get();
        }
        return context == null ? C4569s.m8182b().m8317g() : context;
    }

    /* JADX INFO: renamed from: k */
    public final int m10970k() {
        return this.f13971l;
    }

    /* JADX INFO: renamed from: l */
    public final int m10971l() {
        return this.f13972m;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.a.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private Context f13973a;

        /* JADX INFO: renamed from: b */
        private ATNativeAdInfo f13974b;

        /* JADX INFO: renamed from: c */
        private C4682x f13975c;

        /* JADX INFO: renamed from: d */
        private AbstractC4681w<?> f13976d;

        /* JADX INFO: renamed from: e */
        private boolean f13977e;

        /* JADX INFO: renamed from: f */
        private String f13978f;

        /* JADX INFO: renamed from: g */
        private int f13979g;

        /* JADX INFO: renamed from: h */
        private boolean f13980h;

        /* JADX INFO: renamed from: i */
        private InterfaceC4838b f13981i;

        /* JADX INFO: renamed from: j */
        private View f13982j;

        /* JADX INFO: renamed from: k */
        private int f13983k;

        /* JADX INFO: renamed from: l */
        private int f13984l;

        /* JADX INFO: renamed from: a */
        public final a m10979a(C4716a c4716a) {
            if (c4716a != null) {
                this.f13973a = c4716a.m10969j();
                this.f13976d = c4716a.m10962c();
                this.f13975c = c4716a.m10961b();
                this.f13981i = c4716a.m10967h();
                this.f13974b = c4716a.m10959a();
                this.f13982j = c4716a.m10968i();
                this.f13980h = c4716a.m10966g();
                this.f13977e = c4716a.m10963d();
                this.f13979g = c4716a.m10965f();
                this.f13978f = c4716a.m10964e();
                this.f13983k = c4716a.m10970k();
                this.f13984l = c4716a.m10971l();
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m10976a(ATNativeAdInfo aTNativeAdInfo) {
            this.f13974b = aTNativeAdInfo;
            return this;
        }

        /* JADX INFO: renamed from: b */
        private InterfaceC4838b m10973b() {
            return this.f13981i;
        }

        /* JADX INFO: renamed from: a */
        public final a m10980a(InterfaceC4838b interfaceC4838b) {
            this.f13981i = interfaceC4838b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m10978a(C4682x c4682x) {
            this.f13975c = c4682x;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m10977a(AbstractC4681w<?> abstractC4681w) {
            this.f13976d = abstractC4681w;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m10982a(boolean z) {
            this.f13977e = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m10981a(String str) {
            this.f13978f = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m10974a(int i) {
            this.f13979g = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m10975a(Context context) {
            this.f13973a = context;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m10985b(boolean z) {
            this.f13980h = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m10972a(View view) {
            this.f13982j = view;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m10984b(int i) {
            this.f13983k = i;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m10986c(int i) {
            this.f13984l = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4716a m10983a() {
            C4716a c4716a = new C4716a((byte) 0);
            Context context = this.f13973a;
            if (context instanceof Activity) {
                c4716a.f13964e = new WeakReference(this.f13973a);
            } else {
                c4716a.f13963d = context;
            }
            c4716a.f13960a = this.f13974b;
            c4716a.f13970k = this.f13982j;
            c4716a.f13968i = this.f13980h;
            c4716a.f13969j = this.f13981i;
            c4716a.f13962c = this.f13976d;
            c4716a.f13961b = this.f13975c;
            c4716a.f13965f = this.f13977e;
            c4716a.f13967h = this.f13979g;
            c4716a.f13966g = this.f13978f;
            c4716a.f13971l = this.f13983k;
            c4716a.f13972m = this.f13984l;
            return c4716a;
        }
    }
}
