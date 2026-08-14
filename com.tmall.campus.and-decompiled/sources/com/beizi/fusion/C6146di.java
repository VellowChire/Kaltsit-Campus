package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.AbstractC6318jn;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.InterfaceC6366lf;
import com.beizi.fusion.InterfaceC6817ze;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.TSensorModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.di */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6146di extends AbstractC6684wa {

    /* JADX INFO: renamed from: A */
    private String f23552A;

    /* JADX INFO: renamed from: B */
    private String f23553B;

    /* JADX INFO: renamed from: C */
    private String f23554C;

    /* JADX INFO: renamed from: D */
    private String f23555D;

    /* JADX INFO: renamed from: E */
    private String f23556E;

    /* JADX INFO: renamed from: F */
    private String f23557F;

    /* JADX INFO: renamed from: G */
    private String f23558G;

    /* JADX INFO: renamed from: H */
    private String f23559H;

    /* JADX INFO: renamed from: I */
    private String f23560I;

    /* JADX INFO: renamed from: J */
    private String f23561J;

    /* JADX INFO: renamed from: K */
    private String f23562K;

    /* JADX INFO: renamed from: L */
    private String f23563L;

    /* JADX INFO: renamed from: M */
    private String f23564M;

    /* JADX INFO: renamed from: N */
    private String f23565N;

    /* JADX INFO: renamed from: O */
    private String f23566O;

    /* JADX INFO: renamed from: P */
    private String f23567P;

    /* JADX INFO: renamed from: Q */
    private float f23568Q;

    /* JADX INFO: renamed from: R */
    private float f23569R;

    /* JADX INFO: renamed from: S */
    private float f23570S;

    /* JADX INFO: renamed from: T */
    private float f23571T;

    /* JADX INFO: renamed from: U */
    private float f23572U;

    /* JADX INFO: renamed from: V */
    private float f23573V;

    /* JADX INFO: renamed from: W */
    private String f23574W;

    /* JADX INFO: renamed from: X */
    private String f23575X;

    /* JADX INFO: renamed from: Y */
    private String f23576Y;

    /* JADX INFO: renamed from: Z */
    private int f23577Z;

    /* JADX INFO: renamed from: a */
    private final String f23578a = "-999";

    /* JADX INFO: renamed from: a0 */
    private long f23579a0;

    /* JADX INFO: renamed from: b */
    private final Context f23580b;

    /* JADX INFO: renamed from: c */
    private int f23581c;

    /* JADX INFO: renamed from: d */
    private final String f23582d;

    /* JADX INFO: renamed from: e */
    private final String f23583e;

    /* JADX INFO: renamed from: f */
    private final String f23584f;

    /* JADX INFO: renamed from: g */
    private final String f23585g;

    /* JADX INFO: renamed from: h */
    private String f23586h;

    /* JADX INFO: renamed from: i */
    private String f23587i;

    /* JADX INFO: renamed from: j */
    private String f23588j;

    /* JADX INFO: renamed from: k */
    private String f23589k;

    /* JADX INFO: renamed from: l */
    private String f23590l;

    /* JADX INFO: renamed from: m */
    private String f23591m;

    /* JADX INFO: renamed from: n */
    private String f23592n;

    /* JADX INFO: renamed from: o */
    private String f23593o;

    /* JADX INFO: renamed from: p */
    private String f23594p;

    /* JADX INFO: renamed from: q */
    private String f23595q;

    /* JADX INFO: renamed from: r */
    private String f23596r;

    /* JADX INFO: renamed from: s */
    private String f23597s;

    /* JADX INFO: renamed from: t */
    private String f23598t;

    /* JADX INFO: renamed from: u */
    private String f23599u;

    /* JADX INFO: renamed from: v */
    private String f23600v;

    /* JADX INFO: renamed from: w */
    private String f23601w;

    /* JADX INFO: renamed from: x */
    private String f23602x;

    /* JADX INFO: renamed from: y */
    private String f23603y;

    /* JADX INFO: renamed from: z */
    private String f23604z;

    public C6146di(Context context, InterfaceC6813za interfaceC6813za, AdTraceModel adTraceModel) {
        this.f23580b = context.getApplicationContext();
        StringBuilder sb = new StringBuilder();
        sb.append(interfaceC6813za.getEventCode());
        String str = "";
        sb.append("");
        this.f23585g = sb.toString();
        this.f23582d = adTraceModel.getRequestTracSessionID();
        this.f23584f = System.currentTimeMillis() + "";
        this.f23581c = adTraceModel.getInteractiveType();
        this.f23583e = adTraceModel.getCacheRequestTraceSessionID();
        if (this.f23581c != -1) {
            str = this.f23581c + "";
        }
        this.f23586h = str;
        this.f23575X = adTraceModel.getVideoExtUserID();
        this.f23576Y = adTraceModel.getVideoExtCustomData();
        this.f23577Z = adTraceModel.getByCacheAd();
        this.f23579a0 = adTraceModel.getVideoDuration();
        InterfaceC6366lf.b viewRecorder = adTraceModel.getViewRecorder();
        if (viewRecorder != null) {
            m20729g(viewRecorder);
            m20730h(viewRecorder);
            m20728f(viewRecorder);
            m20727e(viewRecorder);
            m20722a(viewRecorder);
            m20724b(viewRecorder);
            m20725c(viewRecorder);
            m20726d(viewRecorder);
        }
        InterfaceC6817ze.c sensorRecord = adTraceModel.getSensorRecord();
        if (sensorRecord != null) {
            m20723a(sensorRecord, adTraceModel.getTSensorModel());
            m20721a(this.f23581c, adTraceModel.getTSensorModel());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20721a(int i, TSensorModel tSensorModel) {
        if (tSensorModel == null || tSensorModel.getSld() == null) {
            return;
        }
        if (i == InterfaceC6197fd.a.CLICK_INTERACTIVE_TRIGGER.getEventCode() || i == InterfaceC6197fd.a.OPTIMIZE_INTERACTIVE_TRIGGER.getEventCode() || i == InterfaceC6197fd.a.INVOKE_INTERACTIVE_TRIGGER.getEventCode() || i == InterfaceC6197fd.a.LANDING_PAGE_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23574W = tSensorModel.getSld().getClk();
            return;
        }
        if (i == InterfaceC6197fd.a.GESTURE_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23574W = tSensorModel.getSld().getScroll();
            return;
        }
        if (i == InterfaceC6197fd.a.SHAKE_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23574W = tSensorModel.getSld().getShake();
        } else if (i == InterfaceC6197fd.a.EULER_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23574W = tSensorModel.getSld().getTurn();
        } else {
            this.f23574W = tSensorModel.getSld().getOther();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m20724b(InterfaceC6366lf.b bVar) {
        float fM22743e = bVar.m22743e();
        float fM22737b = bVar.m22737b();
        if (this.f23581c != InterfaceC6197fd.a.CLICK_INTERACTIVE_TRIGGER.getEventCode() && this.f23581c != InterfaceC6197fd.a.GESTURE_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23598t = "-999";
            this.f23561J = "-999";
            this.f23602x = "-999";
            this.f23565N = "-999";
            this.f23594p = "-999";
            this.f23557F = "-999";
            return;
        }
        this.f23598t = fM22743e + "";
        this.f23561J = m20720a(fM22743e);
        this.f23602x = fM22743e + "";
        this.f23565N = m20720a(fM22743e);
        this.f23594p = fM22737b + "";
        this.f23557F = m20720a(fM22737b);
    }

    /* JADX INFO: renamed from: c */
    private void m20725c(InterfaceC6366lf.b bVar) {
        float fM22747i = bVar.m22747i();
        float fM22744f = bVar.m22744f();
        if (this.f23581c != InterfaceC6197fd.a.CLICK_INTERACTIVE_TRIGGER.getEventCode() && this.f23581c != InterfaceC6197fd.a.GESTURE_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23599u = "-999";
            this.f23562K = "-999";
            this.f23603y = "-999";
            this.f23566O = "-999";
            this.f23595q = "-999";
            this.f23558G = "-999";
            return;
        }
        this.f23592n = bVar.m22746h() + "";
        this.f23599u = fM22747i + "";
        this.f23562K = m20720a(fM22747i);
        this.f23603y = fM22747i + "";
        this.f23566O = m20720a(fM22747i);
        this.f23595q = fM22744f + "";
        this.f23558G = m20720a(fM22744f);
    }

    /* JADX INFO: renamed from: d */
    private void m20726d(InterfaceC6366lf.b bVar) {
        float fM22748j = bVar.m22748j();
        float fM22745g = bVar.m22745g();
        if (this.f23581c != InterfaceC6197fd.a.CLICK_INTERACTIVE_TRIGGER.getEventCode() && this.f23581c != InterfaceC6197fd.a.GESTURE_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23600v = "-999";
            this.f23563L = "-999";
            this.f23604z = "-999";
            this.f23567P = "-999";
            this.f23596r = "-999";
            this.f23559H = "-999";
            return;
        }
        this.f23600v = fM22748j + "";
        this.f23563L = m20720a(fM22748j);
        this.f23604z = fM22748j + "";
        this.f23567P = m20720a(fM22748j);
        this.f23596r = fM22745g + "";
        this.f23559H = m20720a(fM22745g);
    }

    /* JADX INFO: renamed from: e */
    private void m20727e(InterfaceC6366lf.b bVar) {
        float fM22749k = bVar.m22749k();
        this.f23590l = fM22749k + "";
        this.f23555D = m20720a(fM22749k);
    }

    /* JADX INFO: renamed from: f */
    private void m20728f(InterfaceC6366lf.b bVar) {
        float fM22750l = bVar.m22750l();
        this.f23589k = fM22750l + "";
        this.f23554C = m20720a(fM22750l);
    }

    /* JADX INFO: renamed from: g */
    private void m20729g(InterfaceC6366lf.b bVar) {
        float fM22751m = bVar.m22751m();
        this.f23587i = fM22751m + "";
        this.f23552A = m20720a(fM22751m);
    }

    /* JADX INFO: renamed from: h */
    private void m20730h(InterfaceC6366lf.b bVar) {
        float fM22752n = bVar.m22752n();
        this.f23588j = fM22752n + "";
        this.f23553B = m20720a(fM22752n);
    }

    /* JADX INFO: renamed from: a */
    private void m20723a(InterfaceC6817ze.c cVar, TSensorModel tSensorModel) {
        if (tSensorModel != null) {
            if (tSensorModel.getType() == 1) {
                this.f23568Q = tSensorModel.getAglx();
                this.f23569R = tSensorModel.getAgly();
                this.f23570S = tSensorModel.getAglz();
                this.f23571T = tSensorModel.getAccx();
                this.f23572U = tSensorModel.getAccy();
                this.f23573V = tSensorModel.getAccz();
            }
            if (tSensorModel.getType() != 2 || cVar == null) {
                return;
            }
            InterfaceC6817ze.b bVarM26308a = cVar.m26308a(1);
            if (bVarM26308a != null) {
                this.f23571T = bVarM26308a.f28001a > ((float) tSensorModel.getAccx()) ? bVarM26308a.f28001a : AbstractC6528ql.m24018a(tSensorModel.getAccx());
                this.f23572U = bVarM26308a.f28002b > ((float) tSensorModel.getAccy()) ? bVarM26308a.f28002b : AbstractC6528ql.m24018a(tSensorModel.getAccy());
                this.f23573V = bVarM26308a.f28003c > ((float) tSensorModel.getAccz()) ? bVarM26308a.f28003c : AbstractC6528ql.m24018a(tSensorModel.getAccz());
            }
            InterfaceC6817ze.b bVarM26308a2 = cVar.m26308a(4);
            if (bVarM26308a2 != null) {
                this.f23568Q = bVarM26308a2.f28001a > ((float) tSensorModel.getAglx()) ? bVarM26308a2.f28001a : AbstractC6528ql.m24018a(tSensorModel.getAglx());
                this.f23569R = bVarM26308a2.f28002b > ((float) tSensorModel.getAgly()) ? bVarM26308a2.f28002b : AbstractC6528ql.m24018a(tSensorModel.getAgly());
                this.f23570S = bVarM26308a2.f28003c > ((float) tSensorModel.getAglz()) ? bVarM26308a2.f28003c : AbstractC6528ql.m24018a(tSensorModel.getAglz());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20722a(InterfaceC6366lf.b bVar) {
        float fM22741d = bVar.m22741d();
        float fM22734a = bVar.m22734a();
        if (this.f23581c != InterfaceC6197fd.a.CLICK_INTERACTIVE_TRIGGER.getEventCode() && this.f23581c != InterfaceC6197fd.a.GESTURE_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23597s = "-999";
            this.f23560I = "-999";
            this.f23601w = "-999";
            this.f23564M = "-999";
            this.f23593o = "-999";
            this.f23556E = "-999";
            return;
        }
        this.f23591m = bVar.m22739c() + "";
        this.f23597s = fM22741d + "";
        this.f23560I = m20720a(fM22741d);
        this.f23601w = fM22741d + "";
        this.f23564M = m20720a(fM22741d);
        this.f23593o = fM22734a + "";
        this.f23556E = m20720a(fM22734a);
    }

    /* JADX INFO: renamed from: a */
    private String m20720a(float f) {
        return AbstractC6318jn.a.m22451b(this.f23580b, f) + "";
    }
}
