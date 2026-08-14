package com.beizi.fusion;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.l */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6350l extends AbstractC6433na {
    public C6350l(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.AbstractC6433na
    /* JADX INFO: renamed from: a */
    public List mo22626a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AdvertCacheDBModel.class);
        arrayList.add(StrategyEventDBModel.class);
        return arrayList;
    }

    @Override // com.beizi.fusion.AbstractC6433na
    /* JADX INFO: renamed from: a */
    public void mo22627a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // com.beizi.fusion.AbstractC6433na
    /* JADX INFO: renamed from: c */
    public String mo22628c() {
        return AbstractC6379m0.m22877a();
    }

    @Override // com.beizi.fusion.AbstractC6433na
    /* JADX INFO: renamed from: e */
    public int mo22629e() {
        return 5;
    }
}
