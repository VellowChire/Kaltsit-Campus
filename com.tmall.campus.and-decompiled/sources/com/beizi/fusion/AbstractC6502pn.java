package com.beizi.fusion;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.View;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.InterfaceC6817ze;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.beizi.fusion.pn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6502pn extends AbstractC6537r3 implements InterfaceC6000ad {

    /* JADX INFO: renamed from: i */
    protected SensorManager f25785i;

    /* JADX INFO: renamed from: j */
    private final a f25786j;

    /* JADX INFO: renamed from: k */
    protected final InterfaceC6817ze f25787k;

    /* JADX INFO: renamed from: com.beizi.fusion.pn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements SensorEventListener {

        /* JADX INFO: renamed from: a */
        private b f25788a;

        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float[] fArr;
            b bVar = this.f25788a;
            if (bVar == null || (fArr = sensorEvent.values) == null || fArr.length <= 2) {
                return;
            }
            bVar.mo20215a(sensorEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m23804a() {
            this.f25788a = AbstractC6502pn.this.mo20168i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m23806b() {
            this.f25788a = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m23808c() {
            b bVarMo20168i = AbstractC6502pn.this.mo20168i();
            this.f25788a = bVarMo20168i;
            bVarMo20168i.mo20214a();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.pn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo20214a();

        /* JADX INFO: renamed from: a */
        void mo20215a(SensorEvent sensorEvent);
    }

    public AbstractC6502pn(Context context) {
        super(context);
        this.f25787k = InterfaceC6817ze.a.m26305a();
        this.f25786j = new a();
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo21062a(InterfaceC6196fc interfaceC6196fc) {
        super.mo21062a(interfaceC6196fc);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: b */
    public void mo21063b() {
        super.mo21063b();
        m23802a(false);
    }

    @Override // com.beizi.fusion.InterfaceC6000ad
    /* JADX INFO: renamed from: c */
    public InterfaceC6817ze mo19514c() {
        return this.f25787k;
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6785ya
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC6757xa mo20438d() {
        return super.mo20438d();
    }

    /* JADX INFO: renamed from: f */
    public abstract InterfaceC6197fd.a mo20165f();

    /* JADX INFO: renamed from: g */
    public abstract Sensor[] mo20166g();

    /* JADX INFO: renamed from: h */
    public abstract Sensor mo20167h();

    /* JADX INFO: renamed from: i */
    public abstract b mo20168i();

    /* JADX INFO: renamed from: j */
    public void mo20169j() {
        if (this.f25999f.isClickRemoveSensor()) {
            m23802a(false);
            this.f26001h = true;
        }
        m24074a(mo20165f());
        this.f25786j.m23808c();
    }

    /* JADX INFO: renamed from: k */
    public void m23803k() {
        if (this.f25785i == null || mo20167h() == null || !this.f25998e || this.f26001h) {
            return;
        }
        this.f25786j.m23804a();
        this.f25785i.registerListener(this.f25786j, mo20167h(), 1);
        Sensor[] sensorArrMo20166g = mo20166g();
        try {
            Thread.sleep(300L);
            if (sensorArrMo20166g != null) {
                for (Sensor sensor : sensorArrMo20166g) {
                    this.f25785i.registerListener(this.f25786j, sensor, 1);
                }
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo24075a(InteractionModel interactionModel) {
        super.mo24075a(interactionModel);
    }

    /* JADX INFO: renamed from: a */
    public Boolean m23801a(SensorEvent sensorEvent, int i) {
        Sensor sensor;
        return Boolean.valueOf((sensorEvent == null || (sensor = sensorEvent.sensor) == null || sensor.getType() != i || sensorEvent.values == null) ? false : true);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21101a(View view, EnumC6127d enumC6127d) {
        super.mo21101a(view, enumC6127d);
        Context context = view.getContext();
        if (context != null) {
            this.f25785i = (SensorManager) context.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23802a(boolean z) {
        if (this.f25785i != null) {
            this.f25786j.m23806b();
            this.f25785i.unregisterListener(this.f25786j);
            if (z && this.f25999f.isHideRemoveSensor()) {
                this.f26001h = true;
            }
        }
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21058a() {
        super.mo21058a();
        m23803k();
    }
}
