package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;

/* JADX INFO: renamed from: com.beizi.fusion.jb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6306jb implements InterfaceC6464od {

    /* JADX INFO: renamed from: a */
    protected final Context f24781a;

    /* JADX INFO: renamed from: b */
    private final b f24782b = new b();

    /* JADX INFO: renamed from: com.beizi.fusion.jb$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6463oc {
        @Override // com.beizi.fusion.InterfaceC6463oc
        /* JADX INFO: renamed from: a */
        public void mo19381a(ConfigResponseModel configResponseModel, C6211g.a aVar, boolean z) {
            if (C6211g.a.EXPIRED != aVar) {
                AbstractC6306jb.this.mo20311a(configResponseModel, aVar);
            }
        }

        private b() {
        }
    }

    public AbstractC6306jb(Context context) {
        this.f24781a = context.getApplicationContext();
    }

    @Override // com.beizi.fusion.InterfaceC6464od
    /* JADX INFO: renamed from: a */
    public final void mo22410a() {
        C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(this.f24781a);
        if (c6211g != null) {
            c6211g.m21264a(this.f24782b);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo20311a(ConfigResponseModel configResponseModel, C6211g.a aVar);
}
