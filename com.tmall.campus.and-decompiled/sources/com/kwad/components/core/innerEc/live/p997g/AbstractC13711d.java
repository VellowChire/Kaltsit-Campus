package com.kwad.components.core.innerEc.live.p997g;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.p996f.C13706a;
import com.kwad.components.core.innerEc.live.p996f.C13707b;
import com.kwad.components.core.innerEc.live.p999i.C13718e;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbKwaishopResourceLivePendantInfo;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCKwaishopResourceLivePendantSignalData;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15592br;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.g.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13711d extends AbstractC13708a<PbSCKwaishopResourceLivePendantSignalData> {

    /* JADX INFO: renamed from: Ub */
    protected final C13662b f59160Ub;

    /* JADX INFO: renamed from: a */
    public abstract void mo63604a(C13706a c13706a);

    @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ PbSCKwaishopResourceLivePendantSignalData mo63746e(byte[] bArr) {
        return m63751h(bArr);
    }

    public AbstractC13711d(C13662b c13662b) {
        this.f59160Ub = c13662b;
    }

    /* JADX INFO: renamed from: aO */
    private boolean m63750aO(String str) {
        return C15592br.isEquals(C13718e.m63762aM(this.f59160Ub.mAdTemplate), str);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public int getPayloadType() {
        try {
            return C13637f.m63462ri().getPbPayloadType().getScKwaishopResourceLivePendantSignalData();
        } catch (Exception unused) {
            return 960;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo63565g(@NonNull PbSCKwaishopResourceLivePendantSignalData pbSCKwaishopResourceLivePendantSignalData) {
        List<PbKwaishopResourceLivePendantInfo> pendantInfo;
        C14994c.m68247d("SCLiveShopStateMessage", "SC_LIVE_SHOP_STATE onMessageReceived");
        if (m63750aO(pbSCKwaishopResourceLivePendantSignalData.getLiveStreamId()) && (pendantInfo = pbSCKwaishopResourceLivePendantSignalData.getPendantInfo()) != null) {
            C13706a c13706a = new C13706a();
            c13706a.liveStreamId = pbSCKwaishopResourceLivePendantSignalData.getLiveStreamId();
            c13706a.f59146Xt = String.valueOf(pbSCKwaishopResourceLivePendantSignalData.getSellerId());
            ArrayList arrayList = new ArrayList();
            for (PbKwaishopResourceLivePendantInfo pbKwaishopResourceLivePendantInfo : pendantInfo) {
                if (pbKwaishopResourceLivePendantInfo != null) {
                    C13707b c13707b = new C13707b();
                    c13707b.f59155Xv = pbKwaishopResourceLivePendantInfo.getAreaCode();
                    c13707b.f59156Xw = pbKwaishopResourceLivePendantInfo.getPendantResourceId();
                    c13707b.f59157Xx = pbKwaishopResourceLivePendantInfo.getPendantCode();
                    c13707b.action = pbKwaishopResourceLivePendantInfo.getAction();
                    c13707b.f59158Xy = pbKwaishopResourceLivePendantInfo.getEventData();
                    c13707b.f59159Xz = pbKwaishopResourceLivePendantInfo.getThroughInfo();
                    c13707b.f59148XA = pbKwaishopResourceLivePendantInfo.isNeedServerProcess();
                    c13707b.f59149XB = pbKwaishopResourceLivePendantInfo.isNeedBusinessHandle();
                    c13707b.f59150XC = pbKwaishopResourceLivePendantInfo.getCallbackApi();
                    c13707b.f59151XD = pbKwaishopResourceLivePendantInfo.isNeedRandomCall();
                    c13707b.f59152XE = pbKwaishopResourceLivePendantInfo.getRandomRangeMillis();
                    c13707b.f59153XF = pbKwaishopResourceLivePendantInfo.isNeedSignalFallback();
                    c13707b.f59154XG = pbKwaishopResourceLivePendantInfo.getCallbackPath();
                    arrayList.add(c13707b);
                }
            }
            c13706a.f59147Xu = arrayList;
            if (arrayList.isEmpty()) {
                return;
            }
            mo63604a(c13706a);
        }
    }

    /* JADX INFO: renamed from: h */
    private static PbSCKwaishopResourceLivePendantSignalData m63751h(byte[] bArr) {
        return (PbSCKwaishopResourceLivePendantSignalData) C13637f.m63462ri().parseFrom(bArr, PbSCKwaishopResourceLivePendantSignalData.class);
    }
}
