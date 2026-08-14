package com.beizi.fusion;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.u4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6622u4 implements InterfaceC6390mb {

    /* JADX INFO: renamed from: a */
    private final Map f26570a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f26571b = new HashMap();

    /* JADX INFO: renamed from: com.beizi.fusion.u4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC6434nb f26572a;

        /* JADX INFO: renamed from: b */
        private Boolean f26573b;

        private b(InterfaceC6434nb interfaceC6434nb) {
            this.f26573b = null;
            this.f26572a = interfaceC6434nb;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public boolean m24716a(int i) {
            if (i == 9) {
                return m24715a();
            }
            if (i != 8) {
                return false;
            }
            if (this.f26573b == null) {
                this.f26573b = Boolean.valueOf(m24715a());
            }
            return this.f26573b.booleanValue();
        }

        /* JADX INFO: renamed from: a */
        private boolean m24715a() {
            InterfaceC6434nb interfaceC6434nb = this.f26572a;
            if (interfaceC6434nb != null && AbstractC6500pl.m23798a(interfaceC6434nb.getRandomProbability())) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long startTimestamp = this.f26572a.getStartTimestamp();
                long endTimestamp = this.f26572a.getEndTimestamp();
                long durationMillisecond = this.f26572a.getDurationMillisecond();
                if (startTimestamp > 0 && endTimestamp > 0 && jCurrentTimeMillis >= startTimestamp && jCurrentTimeMillis <= endTimestamp) {
                    return true;
                }
                if (jCurrentTimeMillis >= startTimestamp && jCurrentTimeMillis <= startTimestamp + durationMillisecond) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6390mb
    /* JADX INFO: renamed from: a */
    public void mo23002a(String str, List list, List list2) {
        if (list != null && !list.isEmpty()) {
            this.f26571b.put(str, list);
        }
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                InterfaceC6434nb interfaceC6434nb = (InterfaceC6434nb) it.next();
                this.f26570a.put(interfaceC6434nb.getBetaTestPlanID() + "_" + interfaceC6434nb.getSDKBizID(), new b(interfaceC6434nb));
            }
        }
    }

    @Override // com.beizi.fusion.InterfaceC6390mb
    /* JADX INFO: renamed from: a */
    public boolean mo23003a(String str, String str2, int i) {
        b bVar;
        List list = (List) this.f26571b.get(str2);
        if (list != null && !list.isEmpty()) {
            return list.contains(str);
        }
        String str3 = str + "_" + str2;
        if (!this.f26570a.containsKey(str3) || (bVar = (b) this.f26570a.get(str3)) == null) {
            return false;
        }
        return bVar.m24716a(i);
    }
}
