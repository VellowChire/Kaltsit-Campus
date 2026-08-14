package com.anythink.core.common.p121h;

import com.anythink.core.common.p157m.C4902f;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C4673o extends AbstractC4624aw {

    /* JADX INFO: renamed from: a */
    public int f13476a;

    /* JADX INFO: renamed from: b */
    public AbstractC4651bw f13477b;

    /* JADX INFO: renamed from: c */
    public long f13478c;

    @Override // com.anythink.core.common.p121h.AbstractC4624aw
    /* JADX INFO: renamed from: a */
    public final JSONObject mo9112a() {
        JSONObject jSONObjectMo9518O = this.f13477b.mo9518O(this.f13476a);
        if (jSONObjectMo9518O != null) {
            try {
                jSONObjectMo9518O.put(C4902f.f15221br, this.f13478c);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONObjectMo9518O;
    }
}
