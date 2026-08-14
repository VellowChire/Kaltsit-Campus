package com.anythink.china.p100d;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.C5200n;
import java.util.Calendar;
import java.util.Random;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: renamed from: com.anythink.china.d.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4434b {

    /* JADX INFO: renamed from: a */
    private static volatile C4434b f10280a = null;

    /* JADX INFO: renamed from: b */
    private static final String f10281b = "b";

    /* JADX INFO: renamed from: c */
    private Context f10282c;

    /* JADX INFO: renamed from: d */
    private String f10283d;

    /* JADX INFO: renamed from: e */
    private long f10284e = 0;

    /* JADX INFO: renamed from: f */
    private boolean f10285f = false;

    /* JADX INFO: renamed from: a */
    public static C4434b m7271a() {
        if (f10280a == null) {
            synchronized (C4434b.class) {
                try {
                    if (f10280a == null) {
                        f10280a = new C4434b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10280a;
    }

    private C4434b() {
    }

    /* JADX INFO: renamed from: b */
    public final String m7276b() {
        return this.f10283d;
    }

    /* JADX INFO: renamed from: a */
    public final void m7275a(Context context) {
        if (context == null) {
            return;
        }
        try {
            this.f10282c = context;
            if (this.f10284e == 0) {
                this.f10284e = C5173ad.m14312b(context, C4570t.b.f11855a, C4570t.a.f11828P, 0L);
            }
            long j = this.f10284e;
            if (j > 0) {
                Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                long timeInMillis = calendar.getTimeInMillis();
                calendar.set(11, 23);
                calendar.set(12, 59);
                calendar.set(13, 59);
                calendar.set(14, 999);
                long timeInMillis2 = calendar.getTimeInMillis();
                if (j >= timeInMillis && j <= timeInMillis2) {
                    return;
                }
            }
            if (TextUtils.isEmpty(this.f10283d)) {
                String strM14317c = C5173ad.m14317c(this.f10282c, C4570t.b.f11855a, C4570t.a.f11827O, "");
                this.f10283d = strM14317c;
                if (TextUtils.isEmpty(strM14317c)) {
                    String strM14597a = C5200n.m14597a(UUID.randomUUID().toString() + new Random().nextInt(100000001));
                    this.f10283d = strM14597a;
                    C5173ad.m14315b(this.f10282c, C4570t.b.f11855a, C4570t.a.f11827O, strM14597a);
                }
            }
            if (this.f10285f) {
                return;
            }
            this.f10285f = true;
            new C4433a(this.f10282c, C4569s.m8182b().m8334p(), C4569s.m8182b().m8337q(), this.f10283d).mo7194a(0, new InterfaceC4915s() { // from class: com.anythink.china.d.b.1
                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadStart(int i) {
                    C4434b.this.f10285f = true;
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadFinish(int i, Object obj) {
                    try {
                        C4434b.this.f10285f = false;
                        C4434b.this.f10284e = System.currentTimeMillis();
                        C5173ad.m14308a(C4434b.this.f10282c, C4570t.b.f11855a, C4570t.a.f11828P, C4434b.this.f10284e);
                    } catch (Exception unused) {
                    }
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadError(int i, String str, AdError adError) {
                    C4434b.this.f10285f = false;
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadCanceled(int i) {
                    C4434b.this.f10285f = false;
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7272a(long j) {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return j >= timeInMillis && j <= calendar.getTimeInMillis();
    }
}
