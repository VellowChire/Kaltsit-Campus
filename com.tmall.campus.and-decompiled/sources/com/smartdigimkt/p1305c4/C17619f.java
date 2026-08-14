package com.smartdigimkt.p1305c4;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c4.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17619f {

    /* JADX INFO: renamed from: h */
    public static volatile C17619f f65312h;

    /* JADX INFO: renamed from: a */
    public final String f65313a = C17619f.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public String f65314b = "";

    /* JADX INFO: renamed from: c */
    public final AtomicLong f65315c = new AtomicLong(0);

    /* JADX INFO: renamed from: d */
    public final AtomicLong f65316d = new AtomicLong(0);

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f65317e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f65318f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f65319g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static Intent m76583a(C17619f c17619f, Context context) {
        c17619f.getClass();
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(c17619f.f65314b)) {
            String strM77238a = "";
            for (int i = 0; i < 2; i++) {
                strM77238a = AbstractC18152a.m77238a(strM77238a, packageName);
            }
            c17619f.f65314b = AbstractC19245i.m78313a(AbstractC19240d.m78252e(strM77238a));
        }
        Intent intent = new Intent(c17619f.f65314b);
        intent.setPackage(packageName);
        intent.putExtra("s", 2);
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public final void m76587b(Context context, JSONObject jSONObject) {
        String string;
        if (context != null && this.f65317e.get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f65315c.get();
            if (jCurrentTimeMillis - j <= 60000 || !this.f65315c.compareAndSet(j, jCurrentTimeMillis)) {
                return;
            }
            try {
                string = jSONObject.toString();
            } catch (Throwable unused) {
                string = "";
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C19202e.m78157a().m78165c(new RunnableC17616c(this, context, string));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17619f m76584a() {
        if (f65312h == null) {
            synchronized (C17619f.class) {
                try {
                    if (f65312h == null) {
                        f65312h = new C17619f();
                    }
                } finally {
                }
            }
        }
        return f65312h;
    }

    /* JADX INFO: renamed from: a */
    public final void m76585a(Context context) {
        C19181a c19181aM78058a;
        if (context == null || (c19181aM78058a = C19111d.m78055c().m78058a()) == null || c19181aM78058a.f70662f) {
            return;
        }
        this.f65319g.set(c19181aM78058a.f70653X != 2);
        this.f65318f.set(true);
        C19202e.m78157a().m78165c(new RunnableC17615b(this, context));
    }

    /* JADX INFO: renamed from: a */
    public final void m76586a(Context context, JSONObject jSONObject) {
        String string;
        if (context != null && this.f65317e.get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f65316d.get();
            if (jCurrentTimeMillis - j <= 60000 || !this.f65316d.compareAndSet(j, jCurrentTimeMillis)) {
                return;
            }
            try {
                string = jSONObject.toString();
            } catch (Throwable unused) {
                string = "";
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C19202e.m78157a().m78165c(new RunnableC17617d(this, context, string));
        }
    }
}
