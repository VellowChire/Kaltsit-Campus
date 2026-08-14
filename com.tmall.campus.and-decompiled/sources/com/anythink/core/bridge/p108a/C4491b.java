package com.anythink.core.bridge.p108a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4563m;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.bridge.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4491b {

    /* JADX INFO: renamed from: b */
    private static volatile C4491b f10553b;

    /* JADX INFO: renamed from: a */
    private final String f10554a = C4491b.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private String f10555c = "";

    /* JADX INFO: renamed from: d */
    private final int f10556d = 1;

    /* JADX INFO: renamed from: e */
    private final int f10557e = 60000;

    /* JADX INFO: renamed from: f */
    private final AtomicLong f10558f = new AtomicLong(0);

    /* JADX INFO: renamed from: g */
    private final AtomicLong f10559g = new AtomicLong(0);

    /* JADX INFO: renamed from: h */
    private final AtomicBoolean f10560h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f10561i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j */
    private final AtomicBoolean f10562j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static C4491b m7534a() {
        if (f10553b == null) {
            synchronized (C4491b.class) {
                try {
                    if (f10553b == null) {
                        f10553b = new C4491b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10553b;
    }

    private C4491b() {
    }

    /* JADX INFO: renamed from: a */
    public final void m7541a(Context context) {
        if (context == null) {
            return;
        }
        AtomicBoolean atomicBoolean = this.f10560h;
        C4569s.m8182b();
        atomicBoolean.set(true);
        C5263b c5263bM15374b = C5265d.m15352a(context).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b == null || c5263bM15374b.m15183J()) {
            return;
        }
        this.f10562j.set(c5263bM15374b.m15209aC() != 2);
        this.f10561i.set(true);
        C5185d.m14395a().m14405a((Runnable) new AnonymousClass1(context), 2);
    }

    /* JADX INFO: renamed from: com.anythink.core.bridge.a.b$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f10563a;

        public AnonymousClass1(Context context) {
            this.f10563a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (C4491b.this.f10560h.get() && C4491b.this.f10562j.get() && C4491b.this.f10561i.get()) {
                    Intent intentM7533a = C4491b.m7533a(C4491b.this, this.f10563a);
                    intentM7533a.putExtra("a", 1);
                    C4563m.m8141a(this.f10563a).m8144a(intentM7533a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7538b(Context context) {
        C5185d.m14395a().m14405a((Runnable) new AnonymousClass1(context), 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m7542a(final Context context, JSONObject jSONObject) {
        if (context != null && this.f10560h.get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f10558f.get();
            if (jCurrentTimeMillis - j <= 60000 || !this.f10558f.compareAndSet(j, jCurrentTimeMillis)) {
                return;
            }
            final String string = jSONObject.toString();
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.bridge.a.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Intent intentM7533a = C4491b.m7533a(C4491b.this, context);
                        intentM7533a.putExtra("a", 2);
                        intentM7533a.putExtra("d", string);
                        C4563m.m8141a(context).m8144a(intentM7533a);
                    } catch (Throwable unused) {
                    }
                }
            }, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7543b(final Context context, JSONObject jSONObject) {
        if (context != null && this.f10560h.get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f10559g.get();
            if (jCurrentTimeMillis - j <= 60000 || !this.f10559g.compareAndSet(j, jCurrentTimeMillis)) {
                return;
            }
            final String string = jSONObject.toString();
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.bridge.a.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Intent intentM7533a = C4491b.m7533a(C4491b.this, context);
                        intentM7533a.putExtra("a", 3);
                        intentM7533a.putExtra("d", string);
                        C4563m.m8141a(context).m8144a(intentM7533a);
                    } catch (Throwable unused) {
                    }
                }
            }, 2);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.bridge.a.b$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f10571a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f10572b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Bundle f10573c;

        public AnonymousClass4(int i, Context context, Bundle bundle) {
            this.f10571a = i;
            this.f10572b = context;
            this.f10573c = bundle;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (C4491b.this.f10560h.get() && C4491b.this.f10562j.get()) {
                    int i = this.f10571a;
                    if (i == 5 || i == 6 || i == 7) {
                        Intent intentM7533a = C4491b.m7533a(C4491b.this, this.f10572b);
                        intentM7533a.putExtra("a", this.f10571a);
                        intentM7533a.putExtra("b", this.f10573c);
                        C4563m.m8141a(this.f10572b).m8144a(intentM7533a);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7536a(Context context, int i, Bundle bundle) {
        C5185d.m14395a().m14405a((Runnable) new AnonymousClass4(i, context, bundle), 2);
    }

    /* JADX INFO: renamed from: c */
    private Intent m7539c(Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(this.f10555c)) {
            String str = "";
            for (int i = 0; i < 2; i++) {
                str = str + packageName;
            }
            this.f10555c = C5200n.m14601c(C5196j.m14473c(str));
        }
        Intent intent = new Intent(this.f10555c);
        intent.setPackage(packageName);
        intent.putExtra("s", 1);
        return intent;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Intent m7533a(C4491b c4491b, Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(c4491b.f10555c)) {
            String str = "";
            for (int i = 0; i < 2; i++) {
                str = str + packageName;
            }
            c4491b.f10555c = C5200n.m14601c(C5196j.m14473c(str));
        }
        Intent intent = new Intent(c4491b.f10555c);
        intent.setPackage(packageName);
        intent.putExtra("s", 1);
        return intent;
    }
}
