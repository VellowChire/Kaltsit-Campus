package com.kwad.components.p890ad.reward.p950l.p952b;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p950l.AbstractC13331a;
import com.kwad.components.p890ad.reward.p950l.AbstractC13333b;
import com.kwad.components.p890ad.reward.p950l.InterfaceC13335c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15566au;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.l.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13334a extends AbstractC13331a {

    /* JADX INFO: renamed from: Cy */
    private c f56799Cy = new c();

    /* JADX INFO: renamed from: Cz */
    private a f56800Cz = new a();

    /* JADX INFO: renamed from: CA */
    private final b f56798CA = new b(C13256b.m60897hN());

    /* JADX INFO: renamed from: a */
    public static void m61241a(C13334a c13334a, Context context, AdTemplate adTemplate) {
        if (C15566au.m71036ax(context, C15132a.m68795aE(C15136e.m69168eO(adTemplate)))) {
            c13334a.m61246lj();
        } else {
            c13334a.m61243lk();
        }
    }

    /* JADX INFO: renamed from: lg */
    public final void m61244lg() {
        C14994c.m68247d("LaunchAppTask", "markWatchVideoCompleted");
        this.f56799Cy.m61237kY();
        m61242li();
    }

    /* JADX INFO: renamed from: lj */
    public final void m61246lj() {
        C14994c.m68247d("LaunchAppTask", "markInstallCompleted");
        this.f56800Cz.m61237kY();
        m61242li();
    }

    /* JADX INFO: renamed from: lk */
    private void m61243lk() {
        C14994c.m68247d("LaunchAppTask", "markInstallUncompleted");
        this.f56800Cz.m61238kZ();
        m61242li();
    }

    /* JADX INFO: renamed from: ll */
    public final void m61247ll() {
        C14994c.m68247d("LaunchAppTask", "markUseAppCompleted");
        this.f56798CA.m61237kY();
        m61242li();
    }

    /* JADX INFO: renamed from: lm */
    public final boolean m61248lm() {
        C14994c.m68247d("LaunchAppTask", "isInstallCompleted");
        return this.f56800Cz.isCompleted();
    }

    /* JADX INFO: renamed from: lh */
    public final boolean m61245lh() {
        return this.f56799Cy.isCompleted();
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
        arrayList.add(this.f56799Cy);
        arrayList.add(this.f56798CA);
        return arrayList;
    }

    /* JADX INFO: renamed from: li */
    private void m61242li() {
        if (this.f56799Cy.isCompleted() && this.f56800Cz.isCompleted() && this.f56798CA.isCompleted()) {
            m61237kY();
        } else {
            m61238kZ();
        }
    }

    @Override // com.kwad.components.p890ad.reward.p950l.AbstractC13333b, com.kwad.components.p890ad.reward.p950l.InterfaceC13335c
    public final boolean isCompleted() {
        return this.f56800Cz.isCompleted() && this.f56798CA.isCompleted();
    }

    @Override // com.kwad.components.p890ad.reward.p950l.AbstractC13333b, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.m70816a(jSONObject, "mWatchVideoTask", this.f56799Cy);
        C15548ac.m70816a(jSONObject, "mInstallAppTask", this.f56800Cz);
        C15548ac.m70816a(jSONObject, "mUseAppTask", this.f56798CA);
        return jSONObject;
    }

    @Override // com.kwad.components.p890ad.reward.p950l.AbstractC13333b, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        try {
            this.f56799Cy.parseJson(jSONObject.optJSONObject("mWatchVideoTask"));
            this.f56798CA.parseJson(jSONObject.optJSONObject("mUseAppTask"));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.l.b.a$c */
    public static class c extends AbstractC13333b {
        public c() {
            this.f56796Cu = "基础奖励：观看视频";
            this.f56797Cv = "基础奖励：需再观看%ss视频";
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.l.b.a$a */
    public static class a extends AbstractC13333b {
        public a() {
            this.f56796Cu = "安装应用";
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.l.b.a$b */
    public static class b extends AbstractC13333b {
        public b(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            this.f56796Cu = String.format("进阶奖励：安装并激活APP %ss", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            this.f56797Cv = String.format("进阶奖励：安装并激活APP %ss", sb2.toString());
        }
    }
}
