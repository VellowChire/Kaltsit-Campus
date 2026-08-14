package mtopsdk.instanceconfigs;

import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: classes8.dex */
public class MtopExternalInstanceConfigsGetResponse extends BaseOutDo {
    private MtopExternalInstanceConfigsData data;

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public MtopExternalInstanceConfigsData getData() {
        return this.data;
    }

    public void setData(MtopExternalInstanceConfigsData mtopExternalInstanceConfigsData) {
        this.data = mtopExternalInstanceConfigsData;
    }
}
