package com.beizi.fusion;

import android.content.Context;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.beizi.fusion.kl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6344kl extends AbstractRunnableC6139db {
    public C6344kl(Context context, String str) {
        super(context, str);
    }

    @Override // com.beizi.fusion.AbstractRunnableC6139db
    /* JADX INFO: renamed from: a */
    public void mo20709a(String str) {
        JSONArray jSONArrayM23788b = AbstractC6495pg.m23788b(str);
        if (jSONArrayM23788b != null) {
            for (int i = 0; i < jSONArrayM23788b.length(); i++) {
                C6522qf.m23982b().m24978a(this.f23546b, jSONArrayM23788b.optString(i), EnumC6579sh.TEMPORARY);
            }
        }
    }
}
