package com.beizi.fusion;

import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import java.util.Comparator;

/* JADX INFO: renamed from: com.beizi.fusion.xl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6768xl {

    /* JADX INFO: renamed from: com.beizi.fusion.xl$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements Comparator {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(InterfaceC6111cb interfaceC6111cb, InterfaceC6111cb interfaceC6111cb2) {
            int iM24045i = AbstractC6531qo.m24045i(interfaceC6111cb.mo19549b());
            int iM24045i2 = AbstractC6531qo.m24045i(interfaceC6111cb2.mo19549b());
            if (iM24045i < iM24045i2) {
                return -1;
            }
            return iM24045i == iM24045i2 ? 0 : 1;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.xl$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c implements Comparator {
        private c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(RenderModel renderModel, RenderModel renderModel2) {
            if (renderModel.getLayer() < renderModel2.getLayer()) {
                return -1;
            }
            if (renderModel.getLayer() == renderModel2.getLayer()) {
                return AbstractC6531qo.m24045i(renderModel.getId()) < AbstractC6531qo.m24045i(renderModel2.getId()) ? -1 : 0;
            }
            return 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Comparator m25737a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public static Comparator m25738b() {
        return new c();
    }
}
