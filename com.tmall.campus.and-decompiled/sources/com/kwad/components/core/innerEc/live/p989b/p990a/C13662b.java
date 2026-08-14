package com.kwad.components.core.innerEc.live.p989b.p990a;

import com.kwad.components.core.innerEc.live.base.InterfaceC13674a;
import com.kwad.components.core.innerEc.live.config.C13687b;
import com.kwad.components.core.innerEc.live.config.net.C13694g;
import com.kwad.components.core.innerEc.live.end.InterfaceC13703a;
import com.kwad.components.core.innerEc.live.p988a.C13647e;
import com.kwad.components.core.innerEc.live.p988a.C13658p;
import com.kwad.components.core.innerEc.live.p993c.C13680a;
import com.kwad.components.core.innerEc.live.p994d.C13698b;
import com.kwad.components.core.innerEc.live.video.p1000a.C13725b;
import com.kwad.components.core.innerEc.live.widget.C13743h;
import com.kwad.components.core.p1002k.InterfaceC13766a;
import com.kwad.components.core.widget.p1048a.C14204b;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILiveBindOwner;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ILiveLongConnection;
import com.kwad.sdk.api.core.fragment.KsFragment;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.mvp.AbstractC15470a;
import com.kwad.sdk.p1151g.AbstractC15342b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13662b extends AbstractC15470a {

    /* JADX INFO: renamed from: Ty */
    public String f58885Ty;

    /* JADX INFO: renamed from: UA */
    public InterfaceC13674a f58886UA;

    /* JADX INFO: renamed from: UC */
    public KsFragment f58888UC;

    /* JADX INFO: renamed from: UD */
    public ILiveBindOwner f58889UD;

    /* JADX INFO: renamed from: UE */
    public C14204b f58890UE;

    /* JADX INFO: renamed from: UF */
    public C13687b f58891UF;

    /* JADX INFO: renamed from: UG */
    public InterfaceC13703a f58892UG;

    /* JADX INFO: renamed from: UH */
    public ILiveLongConnection f58893UH;

    /* JADX INFO: renamed from: UI */
    public C13725b f58894UI;

    /* JADX INFO: renamed from: UJ */
    public C13680a f58895UJ;

    /* JADX INFO: renamed from: UK */
    public InterfaceC13703a f58896UK;

    /* JADX INFO: renamed from: UL */
    public C13743h f58897UL;

    /* JADX INFO: renamed from: UN */
    public AbstractC15342b<Object, Object> f58899UN;

    /* JADX INFO: renamed from: UQ */
    public AbstractC15342b<Object, Object> f58901UQ;

    /* JADX INFO: renamed from: UR */
    public C13698b f58902UR;

    /* JADX INFO: renamed from: US */
    public C13658p f58903US;

    /* JADX INFO: renamed from: UT */
    public C13647e f58904UT;
    public AdResultData mAdResultData;

    /* JADX INFO: renamed from: UB */
    public List<InterfaceC13766a> f58887UB = new ArrayList();

    /* JADX INFO: renamed from: UM */
    public C13694g f58898UM = new C13694g();

    /* JADX INFO: renamed from: UO */
    public List<AbstractC15342b<Object, Object>> f58900UO = new ArrayList();

    /* JADX INFO: renamed from: Tx */
    public String f58884Tx = "0";

    /* JADX INFO: renamed from: UU */
    public boolean f58905UU = true;

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        this.f58895UJ.destroy();
        this.f58889UD.release();
    }
}
