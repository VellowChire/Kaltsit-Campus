package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.C6150dm;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.InitTraceModel;
import com.beizi.fusion.asnp.common.analyse.model.IBaseEventReportModel;
import com.beizi.fusion.asnp.common.analyse.model.IStringEventEnum;

/* JADX INFO: renamed from: com.beizi.fusion.k0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6323k0 {

    /* JADX INFO: renamed from: com.beizi.fusion.k0$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final Context f24817a;

        /* JADX INFO: renamed from: b */
        private C6150dm.f f24818b;

        /* JADX INFO: renamed from: c */
        private C6150dm.b f24819c;

        /* JADX INFO: renamed from: d */
        private C6150dm.i f24820d;

        /* JADX INFO: renamed from: e */
        private C6150dm.d f24821e;

        /* JADX INFO: renamed from: f */
        private C6150dm.g f24822f;

        /* JADX INFO: renamed from: g */
        private C6150dm.a f24823g;

        /* JADX INFO: renamed from: h */
        private C6150dm.h f24824h;

        /* JADX INFO: renamed from: i */
        private C6150dm.c f24825i;

        /* JADX INFO: renamed from: b */
        private b m22483b() {
            this.f24819c = new C6150dm.b(this.f24817a);
            return this;
        }

        /* JADX INFO: renamed from: c */
        private b m22484c() {
            this.f24821e = new C6150dm.d(this.f24817a);
            return this;
        }

        /* JADX INFO: renamed from: d */
        private b m22485d() {
            this.f24818b = new C6150dm.f(((C6422n) C6450o.m23450a().m25701b(this.f24817a)).m23151b());
            return this;
        }

        /* JADX INFO: renamed from: e */
        private b m22486e() {
            ConfigResponseModel configResponseModelM21258a;
            C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(this.f24817a);
            if (c6211g != null && (configResponseModelM21258a = c6211g.m21258a(true)) != null) {
                this.f24822f = new C6150dm.g(configResponseModelM21258a);
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        private b m22487f() {
            C6645v c6645vM21260a;
            C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(this.f24817a);
            if (c6211g != null && (c6645vM21260a = c6211g.m21260a()) != null) {
                this.f24820d = new C6150dm.i(c6645vM21260a);
            }
            return this;
        }

        private b(Context context) {
            this.f24817a = context.getApplicationContext();
            m22476a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public b m22478a(InitTraceModel initTraceModel) {
            this.f24824h = new C6150dm.h(initTraceModel.getStartID(), initTraceModel.getRoundTripTime() + "");
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public b m22477a(AdTraceModel adTraceModel) {
            this.f24823g = new C6150dm.a(adTraceModel);
            C6150dm.g gVar = this.f24822f;
            if (gVar != null) {
                gVar.m20780a(adTraceModel.getStrategyMD5());
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        private b m22476a() {
            m22484c();
            m22486e();
            m22487f();
            m22483b();
            m22485d();
            InitTraceModel initTraceModelM21266b = ((C6211g) C6239h.m21589a().m25701b(this.f24817a)).m21266b();
            if (initTraceModelM21266b != null) {
                m22478a(initTraceModelM21266b);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public b m22482a(String str) {
            this.f24825i = new C6150dm.c(str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public IBaseEventReportModel m22488a(IStringEventEnum iStringEventEnum) {
            C6150dm c6150dm = new C6150dm(iStringEventEnum);
            c6150dm.m20769a(this.f24823g);
            c6150dm.m20770a(this.f24819c);
            c6150dm.m20772a(this.f24821e);
            c6150dm.m20773a((C6150dm.e) null);
            c6150dm.m20774a(this.f24818b);
            c6150dm.m20775a(this.f24822f);
            c6150dm.m20777a(this.f24820d);
            c6150dm.m20776a(this.f24824h);
            c6150dm.m20771a(this.f24825i);
            return c6150dm;
        }
    }

    /* JADX INFO: renamed from: a */
    public static IBaseEventReportModel m22474a(Context context, IStringEventEnum iStringEventEnum, InitTraceModel initTraceModel) {
        return new b(context).m22478a(initTraceModel).m22488a(iStringEventEnum);
    }

    /* JADX INFO: renamed from: a */
    public static IBaseEventReportModel m22473a(Context context, IStringEventEnum iStringEventEnum, AdTraceModel adTraceModel) {
        return new b(context).m22477a(adTraceModel).m22488a(iStringEventEnum);
    }

    /* JADX INFO: renamed from: a */
    public static IBaseEventReportModel m22475a(Context context, IStringEventEnum iStringEventEnum, String str) {
        return new b(context).m22482a(str).m22488a(iStringEventEnum);
    }
}
