package com.kwad.sdk.utils;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.p1157k.p1158a.C15378e;
import com.kwad.sdk.utils.C15585bk;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bl */
/* JADX INFO: loaded from: classes5.dex */
public final class C15586bl implements SensorEventListener {

    /* JADX INFO: renamed from: SW */
    private AtomicBoolean f59716SW;
    private final b bqn;
    private final b bqo;
    private final b bqp;
    private AtomicBoolean bqq;
    private final C15585bk.b bqr;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public /* synthetic */ C15586bl(byte b2) {
        this();
    }

    private C15586bl() {
        byte b2 = 0;
        this.bqn = new b(b2);
        this.bqo = new b(b2);
        this.bqp = new b(b2);
        this.bqq = new AtomicBoolean(false);
        this.f59716SW = new AtomicBoolean(false);
        this.bqr = new C15585bk.b() { // from class: com.kwad.sdk.utils.bl.4
            @Override // com.kwad.sdk.utils.C15585bk.b
            public final void onFailed() {
                C15586bl.this.bqq.compareAndSet(false, true);
            }
        };
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.utils.bl.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToForeground() {
                super.onBackToForeground();
                if (C15632t.m71424UJ()) {
                    C15586bl.this.register();
                }
            }

            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToBackground() {
                super.onBackToBackground();
                C15586bl.this.m71171Wr();
            }
        });
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.bl$a */
    public static class a {
        private static final C15586bl bqt = new C15586bl(0);
    }

    /* JADX INFO: renamed from: Wp */
    public static C15586bl m71170Wp() {
        return a.bqt;
    }

    /* JADX INFO: renamed from: Wq */
    public final synchronized List<C15378e> m71177Wq() {
        try {
            if (!C15632t.m71424UJ()) {
                return null;
            }
            C14962b.m68046LW();
            if (C14962b.isAppOnForeground()) {
                register();
            }
            ArrayList arrayList = new ArrayList();
            this.bqn.m71179aa(arrayList);
            this.bqo.m71179aa(arrayList);
            this.bqp.m71179aa(arrayList);
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void register() {
        if (this.bqq.get() || this.f59716SW.get()) {
            return;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.bl.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    C15585bk c15585bkM71157Wo = C15585bk.m71157Wo();
                    C15586bl c15586bl = C15586bl.this;
                    c15585bkM71157Wo.m71168a(3, 3, c15586bl, c15586bl.bqr);
                    C15585bk c15585bkM71157Wo2 = C15585bk.m71157Wo();
                    C15586bl c15586bl2 = C15586bl.this;
                    c15585bkM71157Wo2.m71168a(2, 3, c15586bl2, c15586bl2.bqr);
                    C15585bk c15585bkM71157Wo3 = C15585bk.m71157Wo();
                    C15586bl c15586bl3 = C15586bl.this;
                    c15585bkM71157Wo3.m71168a(4, 3, c15586bl3, c15586bl3.bqr);
                    C15586bl.this.f59716SW.set(true);
                } catch (Throwable unused) {
                    C15586bl.this.bqq.set(true);
                }
            }
        });
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            this.bqn.m71180b(sensorEvent);
        } else if (type == 4) {
            this.bqo.m71180b(sensorEvent);
        } else {
            if (type != 9) {
                return;
            }
            this.bqp.m71180b(sensorEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Wr */
    public void m71171Wr() {
        if (this.f59716SW.get()) {
            C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.bl.3
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C15585bk.m71157Wo().m71169a(C15586bl.this);
                    C15586bl.this.f59716SW.compareAndSet(true, false);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.bl$b */
    public static class b {
        private SensorEvent bqu;
        private long timestamp;

        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final void m71180b(SensorEvent sensorEvent) {
            this.bqu = sensorEvent;
            this.timestamp = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: aa */
        public final void m71179aa(List<C15378e> list) {
            if (this.bqu == null) {
                return;
            }
            C15378e c15378e = new C15378e();
            c15378e.sensorType = this.bqu.sensor.getType();
            c15378e.timestamp = this.timestamp / 1000;
            for (float f : this.bqu.values) {
                c15378e.bmD.add(Float.valueOf(f));
            }
            list.add(c15378e);
        }
    }
}
