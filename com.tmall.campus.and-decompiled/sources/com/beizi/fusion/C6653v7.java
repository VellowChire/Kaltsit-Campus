package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.C6453o2;
import com.beizi.fusion.RunnableC6536r2;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AMPSExtraLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.ASNPExtraLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseSimpleLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.init.AnalyseCrashModel;
import com.beizi.fusion.asnp.common.analyse2.base.model.init.AnalyseEventModel;
import com.beizi.fusion.asnp.common.analyse2.base.model.init.AnalyseInitConfigModel;
import com.beizi.fusion.asnp.common.analyse2.base.model.init.AnalyseLogStrategyModel;
import com.beizi.fusion.asnp.common.p246v2.crash.ScopeCrashLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.v7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
final class C6653v7 implements InterfaceC6789ye {

    /* JADX INFO: renamed from: a */
    private final C6509q2 f26768a;

    /* JADX INFO: renamed from: e */
    private final Context f26772e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6361la f26773f;

    /* JADX INFO: renamed from: g */
    private b f26774g;

    /* JADX INFO: renamed from: d */
    private final Map f26771d = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f26769b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map f26770c = new HashMap();

    /* JADX INFO: renamed from: com.beizi.fusion.v7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b extends AbstractC6142de {
        public b(Runnable runnable) {
            super(runnable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m24967b(long j, long j2, TimeUnit timeUnit) {
            m21040a(j, j2, timeUnit);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m24968d() {
            m21041c();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.v7$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements C6453o2.c {

        /* JADX INFO: renamed from: com.beizi.fusion.v7$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements RunnableC6536r2.b {
            public a() {
            }

            @Override // com.beizi.fusion.RunnableC6536r2.b
            /* JADX INFO: renamed from: a */
            public void mo24070a() {
                C6653v7.m24959d(C6653v7.this);
            }
        }

        private c() {
        }

        @Override // com.beizi.fusion.C6453o2.c
        /* JADX INFO: renamed from: a */
        public void mo23474a(List list, AnalyseEventModel analyseEventModel, String str, String str2) {
            InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(C6653v7.this.f26772e);
            RunnableC6536r2 runnableC6536r2 = new RunnableC6536r2(C6653v7.this.f26772e, C6653v7.this.f26773f, C6653v7.this.f26768a);
            runnableC6536r2.m24066a(analyseEventModel.m20018e(), str2, analyseEventModel.m20014a(), str);
            runnableC6536r2.m24069d(list);
            runnableC6536r2.m24065a(new a());
            interfaceC6251hb.mo21096d(runnableC6536r2);
        }
    }

    public C6653v7(Context context) {
        this.f26772e = context;
        this.f26773f = new C6425n2(context);
        this.f26768a = new C6509q2(context);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC6761xe m24959d(C6653v7 c6653v7) {
        c6653v7.getClass();
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6789ye
    /* JADX INFO: renamed from: a */
    public void mo24961a(String str) {
        AnalyseLogStrategyModel analyseLogStrategyModelM20029b;
        synchronized (C6653v7.class) {
            try {
                String strM21307b = C6215g3.m21307b(str);
                if (!TextUtils.isEmpty(strM21307b)) {
                    AnalyseInitConfigModel analyseInitConfigModel = new AnalyseInitConfigModel(AbstractC6495pg.m23793c(strM21307b));
                    if (!analyseInitConfigModel.hasParseException() && (analyseLogStrategyModelM20029b = analyseInitConfigModel.m20029b()) != null) {
                        String version = analyseLogStrategyModelM20029b.getVersion();
                        if (!TextUtils.isEmpty(version)) {
                            this.f26770c.put(version, analyseInitConfigModel);
                            List eventModels = analyseLogStrategyModelM20029b.getEventModels();
                            if (eventModels != null && !eventModels.isEmpty() && !this.f26769b.containsKey(version)) {
                                C6481p2 c6481p2 = new C6481p2(version, analyseLogStrategyModelM20029b.m20041a(), analyseInitConfigModel.m20028a(), eventModels, new c());
                                AbstractC6556rm.m24192a("EventLoggerImpl2", "记录上报队列 tag: " + version);
                                this.f26769b.put(version, c6481p2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC6325k2 m24963b(String str) {
        AnalyseInitConfigModel analyseInitConfigModel;
        if (TextUtils.isEmpty(str) || !this.f26770c.containsKey(str) || (analyseInitConfigModel = (AnalyseInitConfigModel) this.f26770c.get(str)) == null) {
            return null;
        }
        return analyseInitConfigModel.m20027a(this.f26772e, this.f26771d);
    }

    @Override // com.beizi.fusion.InterfaceC6789ye
    /* JADX INFO: renamed from: b */
    public void mo24964b(String str, String str2, String str3) {
        AnalyseSimpleLog analyseSimpleLog;
        C6481p2 c6481p2;
        synchronized (C6653v7.class) {
            try {
                JSONObject jSONObjectM23793c = AbstractC6495pg.m23793c(C6215g3.m21307b(str));
                if (jSONObjectM23793c == null) {
                    analyseSimpleLog = null;
                } else if (jSONObjectM23793c.has("amps")) {
                    analyseSimpleLog = new AMPSExtraLog(jSONObjectM23793c);
                } else if (jSONObjectM23793c.has("asnp")) {
                    analyseSimpleLog = new ASNPExtraLog(jSONObjectM23793c);
                } else {
                    analyseSimpleLog = new AnalyseSimpleLog(jSONObjectM23793c);
                }
                if (analyseSimpleLog != null && this.f26769b.containsKey(str2) && (c6481p2 = (C6481p2) this.f26769b.get(str2)) != null) {
                    c6481p2.m23565a(analyseSimpleLog);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.beizi.fusion.InterfaceC6789ye
    /* JADX INFO: renamed from: a */
    public void mo24960a(long j, long j2, TimeUnit timeUnit, String str) {
        AbstractC6556rm.m24192a("EventLoggerImpl2", "上报历史日志...");
        b bVar = this.f26774g;
        if (bVar != null) {
            bVar.m24968d();
        } else {
            this.f26774g = new b(new RunnableC6353l2(this.f26772e, this.f26773f, this.f26768a));
        }
        this.f26774g.m24967b(j, j2, timeUnit);
    }

    @Override // com.beizi.fusion.InterfaceC6789ye
    /* JADX INFO: renamed from: a */
    public void mo24962a(String str, String str2, String str3) {
        AnalyseInitConfigModel analyseInitConfigModel;
        AnalyseLogStrategyModel analyseLogStrategyModelM20029b;
        AnalyseCrashModel analyseCrashModelM20042b;
        synchronized (C6653v7.class) {
            JSONArray jSONArrayM23788b = AbstractC6495pg.m23788b(C6215g3.m21307b(str));
            if (jSONArrayM23788b != null && jSONArrayM23788b.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayM23788b.length(); i++) {
                    try {
                        JSONObject jSONObject = jSONArrayM23788b.getJSONObject(i);
                        arrayList.add(new ScopeCrashLog(AbstractC6495pg.m23794d(jSONObject, "affiliated"), AbstractC6495pg.m23794d(jSONObject, "exception"), AbstractC6495pg.m23794d(jSONObject, "time")));
                    } catch (JSONException e) {
                        AbstractC6556rm.m24193a(e);
                    }
                }
                if (this.f26770c.containsKey(str2) && (analyseInitConfigModel = (AnalyseInitConfigModel) this.f26770c.get(str2)) != null && (analyseLogStrategyModelM20029b = analyseInitConfigModel.m20029b()) != null && (analyseCrashModelM20042b = analyseLogStrategyModelM20029b.m20042b()) != null) {
                    String url = analyseCrashModelM20042b.getUrl();
                    String strM20041a = analyseLogStrategyModelM20029b.m20041a();
                    if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(strM20041a)) {
                        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f26772e);
                        RunnableC6536r2 runnableC6536r2 = new RunnableC6536r2(this.f26772e, this.f26773f, this.f26768a);
                        runnableC6536r2.m24066a(url, strM20041a, null, str2);
                        runnableC6536r2.m24067b(arrayList);
                        interfaceC6251hb.mo21096d(runnableC6536r2);
                    }
                }
            }
        }
    }
}
