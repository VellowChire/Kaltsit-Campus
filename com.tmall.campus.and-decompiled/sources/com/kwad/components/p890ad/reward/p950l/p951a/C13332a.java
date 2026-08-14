package com.kwad.components.p890ad.reward.p950l.p951a;

import androidx.annotation.Nullable;
import com.kwad.components.p890ad.reward.p950l.AbstractC13331a;
import com.kwad.components.p890ad.reward.p950l.AbstractC13333b;
import com.kwad.components.p890ad.reward.p950l.InterfaceC13335c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.l.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13332a extends AbstractC13331a {

    /* JADX INFO: renamed from: Cw */
    private b f56793Cw = new b();

    /* JADX INFO: renamed from: Cx */
    private final a f56794Cx = new a(C14969e.m68130JY());

    /* JADX INFO: renamed from: lg */
    public final void m61233lg() {
        C14994c.m68247d("LandPageOpenTask", "markWatchVideoCompleted");
        this.f56793Cw.m61237kY();
        m61232li();
    }

    public final void markOpenNsCompleted() {
        C14994c.m68247d("LandPageOpenTask", "markOpenNsCompleted");
        this.f56794Cx.m61237kY();
        m61232li();
    }

    /* JADX INFO: renamed from: lh */
    public final boolean m61234lh() {
        return this.f56793Cw.isCompleted();
    }

    @Override // com.kwad.components.p890ad.reward.p950l.AbstractC13331a
    /* JADX INFO: renamed from: kX */
    public final int mo61231kX() {
        Iterator<InterfaceC13335c> it = mo61230kW().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!it.next().isCompleted()) {
                i++;
            }
        }
        return i;
    }

    @Override // com.kwad.components.p890ad.reward.p950l.AbstractC13331a
    /* JADX INFO: renamed from: kW */
    public final List<InterfaceC13335c> mo61230kW() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f56793Cw);
        arrayList.add(this.f56794Cx);
        return arrayList;
    }

    /* JADX INFO: renamed from: li */
    private void m61232li() {
        if (this.f56794Cx.isCompleted()) {
            m61237kY();
        } else {
            m61238kZ();
        }
    }

    @Override // com.kwad.components.p890ad.reward.p950l.AbstractC13333b, com.kwad.components.p890ad.reward.p950l.InterfaceC13335c
    public final boolean isCompleted() {
        return this.f56794Cx.isCompleted();
    }

    @Override // com.kwad.components.p890ad.reward.p950l.AbstractC13333b, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.m70816a(jSONObject, "mWatchVideoTask", this.f56793Cw);
        C15548ac.m70816a(jSONObject, "mOpenNsTask", this.f56794Cx);
        return jSONObject;
    }

    @Override // com.kwad.components.p890ad.reward.p950l.AbstractC13333b, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        try {
            this.f56793Cw.parseJson(jSONObject.optJSONObject("mWatchVideoTask"));
            this.f56794Cx.parseJson(jSONObject.optJSONObject("mOpenNsTask"));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.l.a.a$b */
    public static class b extends AbstractC13333b {
        public b() {
            this.f56796Cu = "基础奖励：观看视频";
            this.f56797Cv = "基础奖励：需再观看%ss视频";
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.l.a.a$a */
    public static class a extends AbstractC13333b {
        public a(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            this.f56796Cu = String.format("进阶奖励：浏览详情页 %ss", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            this.f56797Cv = String.format("进阶奖励：浏览详情页 %ss", sb2.toString());
        }
    }
}
