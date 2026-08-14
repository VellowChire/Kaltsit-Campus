package com.anythink.core.common.inner.p124b;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.anythink.core.common.inner.p125c.C4696c;
import com.anythink.core.common.inner.p125c.C4698e;
import com.anythink.core.common.inner.p125c.C4699f;
import com.anythink.core.common.inner.p125c.InterfaceC4694a;
import com.anythink.core.common.inner.p125c.InterfaceC4697d;
import com.anythink.core.common.p121h.AbstractC4683y;

/* JADX INFO: renamed from: com.anythink.core.common.inner.b.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4692c implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    final String f13872a = "ShakeEventListenerImpl";

    /* JADX INFO: renamed from: b */
    InterfaceC4697d f13873b;

    /* JADX INFO: renamed from: a */
    public abstract boolean mo10865a();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX INFO: renamed from: a */
    private void m10864a(AbstractC4683y abstractC4683y) {
        C4698e c4698e = new C4698e(abstractC4683y);
        if (c4698e.m10880a() == 1 && c4698e.m10882c() != null && c4698e.m10882c().size() > 0) {
            this.f13873b = new C4696c();
        } else {
            this.f13873b = new C4699f();
        }
        this.f13873b.mo10877a(new C4698e(abstractC4683y));
        this.f13873b.mo10876a(new InterfaceC4694a() { // from class: com.anythink.core.common.inner.b.c.1
            @Override // com.anythink.core.common.inner.p125c.InterfaceC4694a
            /* JADX INFO: renamed from: a */
            public final boolean mo10866a() {
                return AbstractC4692c.this.mo10865a();
            }
        });
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        InterfaceC4697d interfaceC4697d = this.f13873b;
        if (interfaceC4697d != null) {
            interfaceC4697d.mo10878b(sensorEvent);
        }
    }
}
