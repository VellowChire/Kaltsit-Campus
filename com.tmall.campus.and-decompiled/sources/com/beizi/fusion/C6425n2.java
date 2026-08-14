package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.common.analyse2.p245db.AnalyseEventDBModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.n2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6425n2 extends AbstractC6433na {
    public C6425n2(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.AbstractC6433na
    /* JADX INFO: renamed from: a */
    public List mo22626a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AnalyseEventDBModel.class);
        return arrayList;
    }

    @Override // com.beizi.fusion.AbstractC6433na
    /* JADX INFO: renamed from: c */
    public String mo22628c() {
        return "Analyse";
    }
}
