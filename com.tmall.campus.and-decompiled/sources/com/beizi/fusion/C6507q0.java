package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p243bl.BlackListModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.StrategyModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.StrategyFilterModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.frequency.StrategyFrequencyModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.q0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6507q0 {

    /* JADX INFO: renamed from: a */
    private final Context f25803a;

    /* JADX INFO: renamed from: b */
    private final C6350l f25804b;

    /* JADX INFO: renamed from: d */
    private Map f25806d;

    /* JADX INFO: renamed from: e */
    private final Map f25807e = new HashMap();

    /* JADX INFO: renamed from: c */
    private final e f25805c = new e();

    /* JADX INFO: renamed from: com.beizi.fusion.q0$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iM23314c = C6507q0.this.f25804b.m23314c(StrategyEventDBModel.class);
            if (iM23314c > 1000) {
                long[] jArrM23309a = C6507q0.this.f25804b.m23309a(StrategyEventDBModel.class, iM23314c / 2);
                if (jArrM23309a == null || jArrM23309a.length <= 0) {
                    return;
                }
                C6507q0.this.f25804b.m23303a(StrategyEventDBModel.class, jArrM23309a);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q0$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final StrategyEventDBModel f25809a;

        @Override // java.lang.Runnable
        public void run() {
            C6507q0.this.f25804b.mo22719a(this.f25809a);
        }

        private c(StrategyEventDBModel strategyEventDBModel) {
            this.f25809a = strategyEventDBModel;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q0$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {
        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List<StrategyEventDBModel> listM23306a = C6507q0.this.f25804b.m23306a(StrategyEventDBModel.class, C6507q0.this.f25804b.m23316d(StrategyEventDBModel.COLUMN_API_KEY), new String[]{C6215g3.m21308c(AbstractC6379m0.m22877a())}, C6507q0.this.f25804b.mo22720a(StrategyEventDBModel.COLUMN_EVENT_TIME), -1);
            if (listM23306a != null) {
                for (StrategyEventDBModel strategyEventDBModel : listM23306a) {
                    C6507q0.this.m23833a(strategyEventDBModel.getSpaceId(), strategyEventDBModel.getEventCode(), strategyEventDBModel);
                }
            }
        }
    }

    public C6507q0(Context context) {
        this.f25803a = context;
        this.f25804b = (C6350l) C6378m.m22874a().m25701b(context);
    }

    /* JADX INFO: renamed from: d */
    public synchronized String m23842d() {
        String strM23555a = AbstractC6479p0.m23555a(this.f25803a, "BL_INFO", "blv", "0");
        return TextUtils.isEmpty(strM23555a) ? "0" : strM23555a;
    }

    /* JADX INFO: renamed from: e */
    public void m23843e() {
        ((C6211g) C6239h.m21589a().m25701b(this.f25803a)).m21264a(this.f25805c);
        m23830a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23836b() {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f25803a)).mo21090a(new b());
    }

    /* JADX INFO: renamed from: c */
    public synchronized List m23841c() {
        JSONArray jSONArrayM23788b;
        String strM23555a = AbstractC6479p0.m23555a(this.f25803a, "BL_INFO", "bl", "");
        if (TextUtils.isEmpty(strM23555a) || (jSONArrayM23788b = AbstractC6495pg.m23788b(C6215g3.m21307b(strM23555a))) == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayM23788b.length(); i++) {
            String strOptString = jSONArrayM23788b.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m23839a(String str, EnumC6681w7 enumC6681w7) {
        if (TextUtils.isEmpty(str) || enumC6681w7 == null || !m23834a(str)) {
            return;
        }
        StrategyEventDBModel strategyEventDBModel = new StrategyEventDBModel();
        strategyEventDBModel.setApiKey(AbstractC6379m0.m22877a());
        strategyEventDBModel.setEventCode(enumC6681w7.getEventCode());
        strategyEventDBModel.setEventTime(System.currentTimeMillis() + "");
        strategyEventDBModel.setSpaceId(str);
        m23833a(str, enumC6681w7.getEventCode(), strategyEventDBModel);
        m23831a(strategyEventDBModel);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q0$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements InterfaceC6463oc {
        private e() {
        }

        @Override // com.beizi.fusion.InterfaceC6463oc
        /* JADX INFO: renamed from: a */
        public void mo19381a(ConfigResponseModel configResponseModel, C6211g.a aVar, boolean z) {
            if (configResponseModel != null) {
                C6507q0.this.f25807e.clear();
                C6507q0.this.f25807e.putAll(m23844a(configResponseModel.getStrategyList()));
            }
            C6507q0.this.m23836b();
        }

        /* JADX INFO: renamed from: a */
        private Map m23844a(List list) {
            HashMap map = new HashMap();
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    StrategyModel strategyModel = (StrategyModel) it.next();
                    if (strategyModel != null) {
                        String spaceID = strategyModel.getSpaceID();
                        StrategyFilterModel filter = strategyModel.getFilter();
                        if (!TextUtils.isEmpty(spaceID) && filter != null) {
                            map.put(strategyModel.getSpaceID(), filter);
                        }
                    }
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized LinkedList m23840b(String str, String str2) {
        Map map = this.f25806d;
        if (map == null) {
            return null;
        }
        return (LinkedList) map.get(m23829a(str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23833a(String str, String str2, StrategyEventDBModel strategyEventDBModel) {
        String strM23829a = m23829a(str, str2);
        if (this.f25806d == null) {
            this.f25806d = new HashMap();
        }
        LinkedList linkedList = (LinkedList) this.f25806d.get(strM23829a);
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        linkedList.addFirst(strategyEventDBModel);
        this.f25806d.put(strM23829a, linkedList);
    }

    /* JADX INFO: renamed from: a */
    private void m23831a(StrategyEventDBModel strategyEventDBModel) {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f25803a)).mo21090a(new c(strategyEventDBModel));
        m23833a(strategyEventDBModel.getSpaceId(), strategyEventDBModel.getEventCode(), strategyEventDBModel);
    }

    /* JADX INFO: renamed from: a */
    private String m23829a(String str, String str2) {
        return String.format("HS_%s_%s", str, str2);
    }

    /* JADX INFO: renamed from: a */
    private void m23830a() {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f25803a)).mo21090a(new d());
    }

    /* JADX INFO: renamed from: a */
    private boolean m23834a(String str) {
        StrategyFilterModel strategyFilterModel;
        List<StrategyFrequencyModel> frequencyModels;
        return (!this.f25807e.containsKey(str) || (strategyFilterModel = (StrategyFilterModel) this.f25807e.get(str)) == null || (frequencyModels = strategyFilterModel.getFrequencyModels()) == null || frequencyModels.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m23838a(BlackListModel blackListModel) {
        JSONArray jSONArrayM23780a;
        if (blackListModel != null) {
            try {
                String version = blackListModel.getVersion();
                String strM23842d = m23842d();
                if (!TextUtils.isEmpty(version) && !strM23842d.equals(version)) {
                    JSONObject jSONObjectAsJsonObject = blackListModel.asJsonObject();
                    if (jSONObjectAsJsonObject != null && (jSONArrayM23780a = AbstractC6495pg.m23780a(jSONObjectAsJsonObject, "list")) != null && jSONArrayM23780a.length() > 0) {
                        AbstractC6479p0.m23562b(this.f25803a, "BL_INFO", "bl", C6215g3.m21308c(jSONArrayM23780a.toString()));
                    }
                    AbstractC6479p0.m23562b(this.f25803a, "BL_INFO", "blv", blackListModel.getVersion());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
