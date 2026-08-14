package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2.Analyse2ConfigModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.InitTraceModel;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.q */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6506q implements InterfaceC6571s9 {

    /* JADX INFO: renamed from: a */
    private final Context f25799a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6789ye f25800b;

    /* JADX INFO: renamed from: c */
    private String f25801c;

    /* JADX INFO: renamed from: com.beizi.fusion.q$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6463oc {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6463oc
        /* JADX INFO: renamed from: a */
        public void mo19381a(ConfigResponseModel configResponseModel, C6211g.a aVar, boolean z) {
            if (configResponseModel == null || C6211g.a.EXPIRED == aVar) {
                return;
            }
            C6506q.this.m23814a(configResponseModel);
            C6506q.this.m23823c();
            C6506q c6506q = C6506q.this;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c6506q.m23825a(30L, 300L, timeUnit);
            if (C6506q.this.f25800b != null) {
                C6506q.this.f25800b.mo24960a(30L, 300L, timeUnit, C6506q.this.f25801c);
            }
        }
    }

    public C6506q(Context context) {
        this.f25799a = context.getApplicationContext();
        this.f25800b = (InterfaceC6789ye) C6095bn.m20268a().m25701b(context);
    }

    /* JADX INFO: renamed from: b */
    private void m23819b(ConfigResponseModel configResponseModel) {
        Analyse2ConfigModel analyse2ConfigModel = configResponseModel.getAnalyse2ConfigModel();
        if (analyse2ConfigModel != null) {
            this.f25801c = analyse2ConfigModel.getVersionMd5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m23823c() {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f25799a)).mo21096d(new Runnable() { // from class: com.beizi.fusion.q$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.m23818b();
            }
        });
    }

    @Override // com.beizi.fusion.InterfaceC6571s9
    /* JADX INFO: renamed from: a */
    public void mo23824a() {
        ((C6211g) C6239h.m21589a().m25701b(this.f25799a)).m21264a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23814a(ConfigResponseModel configResponseModel) {
        C6211g c6211g;
        m23819b(configResponseModel);
        if (this.f25800b == null || (c6211g = (C6211g) C6239h.m21589a().m25701b(this.f25799a)) == null) {
            return;
        }
        C6645v c6645vM21260a = c6211g.m21260a();
        InitTraceModel initTraceModelM21266b = c6211g.m21266b();
        try {
            Objects.requireNonNull(initTraceModelM21266b);
            String startID = initTraceModelM21266b.getStartID();
            String strM24822e = c6645vM21260a.m24822e();
            Objects.requireNonNull(strM24822e);
            if (TextUtils.isEmpty(startID) || TextUtils.isEmpty(strM24822e)) {
                return;
            }
            JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
            AbstractC6495pg.m23785a(jSONObjectM23789b, "start_id", startID);
            AbstractC6495pg.m23785a(jSONObjectM23789b, "app_id", strM24822e);
            AbstractC6495pg.m23785a(jSONObjectM23789b, "custom_id", AbstractC6379m0.m22882e());
            JSONObject jSONObjectM23789b2 = AbstractC6495pg.m23789b();
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "user_id", c6645vM21260a.m24839w());
            AbstractC6495pg.m23785a(jSONObjectM23789b2, ATAdConst.KEY.USER_CUSTOM_DATA, c6645vM21260a.m24837t());
            C6422n c6422n = (C6422n) C6450o.m23450a().m25701b(this.f25799a);
            InterfaceC5999ac interfaceC5999acM23151b = c6422n != null ? c6422n.m23151b() : null;
            if (interfaceC5999acM23151b != null) {
                AbstractC6495pg.m23785a(jSONObjectM23789b2, "oaid", interfaceC5999acM23151b.getOAID());
            }
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "said", AbstractC6379m0.m22878a(this.f25799a));
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "lmt", (c6645vM21260a.m24821d() ? 1 : 0) + "");
            JSONObject jSONObjectM23789b3 = AbstractC6495pg.m23789b();
            AbstractC6495pg.m23785a(jSONObjectM23789b3, "version", AbstractC6379m0.m22880c());
            AbstractC6495pg.m23785a(jSONObjectM23789b, "user", jSONObjectM23789b2);
            AbstractC6495pg.m23785a(jSONObjectM23789b, "sdk", jSONObjectM23789b3);
            Analyse2ConfigModel analyse2ConfigModel = configResponseModel.getAnalyse2ConfigModel();
            AbstractC6495pg.m23785a(jSONObjectM23789b, "logStrategy", analyse2ConfigModel != null ? analyse2ConfigModel.asJsonObject() : AbstractC6495pg.m23789b());
            this.f25800b.mo24961a(C6215g3.m21308c(jSONObjectM23789b.toString()));
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m23818b() throws Throwable {
        List<C6301j6> listM22179b = C6294j.m22179b(this.f25799a);
        StringBuilder sb = new StringBuilder();
        sb.append("上报历史崩溃日志...");
        sb.append(listM22179b != null ? Integer.valueOf(listM22179b.size()) : " null ");
        AbstractC6556rm.m24192a("ASNPEventReporter", sb.toString());
        if (listM22179b == null || listM22179b.isEmpty()) {
            return;
        }
        JSONArray jSONArrayM23776a = AbstractC6495pg.m23776a();
        for (C6301j6 c6301j6 : listM22179b) {
            JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
            AbstractC6495pg.m23785a(jSONObjectM23789b, "affiliated", c6301j6.m22389a());
            AbstractC6495pg.m23785a(jSONObjectM23789b, "exception", c6301j6.m22390b());
            AbstractC6495pg.m23785a(jSONObjectM23789b, "time", c6301j6.m22391c());
            jSONArrayM23776a.put(jSONObjectM23789b);
        }
        InterfaceC6789ye interfaceC6789ye = this.f25800b;
        if (interfaceC6789ye != null) {
            interfaceC6789ye.mo24962a(C6215g3.m21308c(jSONArrayM23776a.toString()), this.f25801c, AbstractC6379m0.m22882e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m23821b(EnumC6681w7 enumC6681w7, InitTraceModel initTraceModel) {
        Map<String, String> macrosReplaceMap = AbstractC6323k0.m22474a(this.f25799a, enumC6681w7, initTraceModel).getMacrosReplaceMap();
        if (macrosReplaceMap != null) {
            JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
            AbstractC6495pg.m23785a(jSONObjectM23789b, UTDataCollectorNodeColumn.EVENT_ID, macrosReplaceMap.get("__EVENT_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "event_code", macrosReplaceMap.get("__EVENT_CODE__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "event_time", macrosReplaceMap.get("__EVENT_TIME__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, HiAnalyticsConstant.BI_KEY_COST_TIME, macrosReplaceMap.get("__COST_TIME__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "error_code", macrosReplaceMap.get("__AD_ERROR_CODE__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "error_info", macrosReplaceMap.get("__AD_ERROR_INFO__"));
            this.f25800b.mo24964b(C6215g3.m21308c(jSONObjectM23789b.toString()), this.f25801c, AbstractC6379m0.m22882e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m23820b(EnumC6681w7 enumC6681w7, AdTraceModel adTraceModel) {
        Map<String, String> macrosReplaceMap = AbstractC6323k0.m22473a(this.f25799a, enumC6681w7, adTraceModel).getMacrosReplaceMap();
        if (macrosReplaceMap != null) {
            JSONArray jSONArrayM21126a = C6183f.m21125a(this.f25799a).m21126a();
            JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
            AbstractC6495pg.m23785a(jSONObjectM23789b, UTDataCollectorNodeColumn.EVENT_ID, macrosReplaceMap.get("__EVENT_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "event_code", macrosReplaceMap.get("__EVENT_CODE__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "event_time", macrosReplaceMap.get("__EVENT_TIME__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, HiAnalyticsConstant.BI_KEY_COST_TIME, macrosReplaceMap.get("__COST_TIME__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "error_code", macrosReplaceMap.get("__AD_ERROR_CODE__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "error_info", macrosReplaceMap.get("__AD_ERROR_INFO__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "beta_hits", jSONArrayM21126a);
            AbstractC6495pg.m23785a(jSONObjectM23789b, "dsp_id", macrosReplaceMap.get("__DSP_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "order_id", macrosReplaceMap.get("__ORDER_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "creative_id", macrosReplaceMap.get("__CREATIVE_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "material_id", macrosReplaceMap.get("__MATERIAL_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "scheme_id", macrosReplaceMap.get("__ADN_RENDER_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "click_type", macrosReplaceMap.get("__CLICK_TYPE__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "ecpm", macrosReplaceMap.get("__PRICE__"));
            JSONObject jSONObjectM23789b2 = AbstractC6495pg.m23789b();
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "space_id", macrosReplaceMap.get("__SPACE_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "session_id", macrosReplaceMap.get("__SESSION_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "cache_session_id", macrosReplaceMap.get("__CACHE_SESSION_ID__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "ad_type", macrosReplaceMap.get("__AD_TYPE__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "currency", macrosReplaceMap.get("__CURRENCY__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "custom_data", macrosReplaceMap.get("__USER_CUSTOM_DATA__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "time_out", macrosReplaceMap.get("__MAX_WAIT_TIME__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b2, "quantity", macrosReplaceMap.get("__QUANTITY__"));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "asnp", jSONObjectM23789b2);
            this.f25800b.mo24964b(C6215g3.m21308c(jSONObjectM23789b.toString()), this.f25801c, AbstractC6379m0.m22882e());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23825a(long j, long j2, TimeUnit timeUnit) {
        InterfaceC6789ye interfaceC6789ye = this.f25800b;
        if (interfaceC6789ye != null) {
            interfaceC6789ye.mo24960a(j, j2, timeUnit, AbstractC6379m0.m22882e());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6571s9
    /* JADX INFO: renamed from: a */
    public void mo23827a(final EnumC6681w7 enumC6681w7, final InitTraceModel initTraceModel) {
        if (this.f25800b != null) {
            ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f25799a)).mo21096d(new Runnable() { // from class: com.beizi.fusion.q$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m23821b(enumC6681w7, initTraceModel);
                }
            });
        }
    }

    @Override // com.beizi.fusion.InterfaceC6571s9
    /* JADX INFO: renamed from: a */
    public void mo23826a(final EnumC6681w7 enumC6681w7, final AdTraceModel adTraceModel) {
        if (this.f25800b != null) {
            ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f25799a)).mo21096d(new Runnable() { // from class: com.beizi.fusion.q$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m23820b(enumC6681w7, adTraceModel);
                }
            });
        }
    }
}
