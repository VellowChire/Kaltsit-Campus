package com.beizi.fusion;

import com.beizi.fusion.C6563s1;
import com.beizi.fusion.C6563s1.a;
import com.beizi.fusion.C6563s1.b;
import com.beizi.fusion.C6563s1.c;
import com.beizi.fusion.C6563s1.d;
import com.beizi.fusion.C6563s1.e;
import com.beizi.fusion.C6563s1.f;
import com.beizi.fusion.C6563s1.g;
import com.beizi.fusion.C6563s1.h;
import com.beizi.fusion.C6563s1.i;
import com.beizi.fusion.C6563s1.j;
import com.beizi.fusion.C6563s1.k;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: renamed from: com.beizi.fusion.lk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6371lk implements Observer {

    /* JADX INFO: renamed from: a */
    private final C6563s1 f25002a;

    /* JADX INFO: renamed from: b */
    public C6563s1.i f25003b;

    /* JADX INFO: renamed from: c */
    public C6563s1.h f25004c;

    /* JADX INFO: renamed from: d */
    public C6563s1.k f25005d;

    /* JADX INFO: renamed from: e */
    public C6563s1.g f25006e;

    /* JADX INFO: renamed from: f */
    public C6563s1.d f25007f;

    /* JADX INFO: renamed from: g */
    public C6563s1.e f25008g;

    /* JADX INFO: renamed from: h */
    public C6563s1.f f25009h;

    /* JADX INFO: renamed from: i */
    public C6563s1.c f25010i;

    /* JADX INFO: renamed from: j */
    public C6563s1.b f25011j;

    /* JADX INFO: renamed from: k */
    public C6563s1.j f25012k;

    /* JADX INFO: renamed from: l */
    public C6563s1.a f25013l;

    /* JADX INFO: renamed from: m */
    private EventBean f25014m;

    /* JADX INFO: renamed from: n */
    private boolean f25015n = false;

    public C6371lk(EventBean eventBean) {
        this.f25014m = eventBean;
        C6563s1 c6563s1 = new C6563s1();
        this.f25002a = c6563s1;
        this.f25003b = c6563s1.new i();
        this.f25004c = c6563s1.new h();
        this.f25005d = c6563s1.new k();
        this.f25006e = c6563s1.new g();
        this.f25007f = c6563s1.new d();
        this.f25008g = c6563s1.new e();
        this.f25009h = c6563s1.new f();
        this.f25010i = c6563s1.new c();
        this.f25011j = c6563s1.new b();
        this.f25012k = c6563s1.new j();
        this.f25013l = c6563s1.new a();
    }

    /* JADX INFO: renamed from: a */
    public C6563s1 m22773a() {
        return this.f25002a;
    }

    /* JADX INFO: renamed from: b */
    public EventBean m22775b() {
        return this.f25014m;
    }

    /* JADX INFO: renamed from: c */
    public boolean m22776c() {
        return this.f25015n;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if ((observable instanceof C6563s1.l) && (obj instanceof EventBean)) {
            EventBean eventBean = (EventBean) obj;
            AbstractC6396mh.m23008a("BeiZis", "channel == " + eventBean.getBuyerId() + ",eventCode = " + eventBean.getEventCode() + ";buyerSpaceId:" + eventBean.getBuyerSpaceUuId() + ",srcType = " + eventBean.getBeiZiSrcType() + ",price = " + eventBean.getBeiZiPrice() + ",bidPrice = " + eventBean.getBidPrice() + ",eventId = " + eventBean.getReqId() + ",buyerSpaceId = " + eventBean.getBuyerSpaceId());
            EventCar.getInstance(C6508q1.m23854i().m23874n()).goRoad(eventBean);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22774a(boolean z) {
        this.f25015n = z;
    }
}
