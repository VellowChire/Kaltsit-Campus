package com.kwad.components.p890ad.reward.presenter.p956b;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.liveEnd.C13768a;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.offline.api.core.adlive.IAdLiveEndRequest;
import com.kwad.components.p890ad.reward.model.AdLiveEndResultData;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13368p;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13387b extends C13385b {

    /* JADX INFO: renamed from: js */
    private IAdLiveEndRequest f57146js;

    /* JADX INFO: renamed from: ky */
    private long f57147ky;

    /* JADX INFO: renamed from: ta */
    @Nullable
    private ViewOnClickListenerC13368p f57148ta;

    /* JADX INFO: renamed from: yh */
    @Nullable
    private View f57150yh;
    private final AbstractC15096l<C13768a, AdLiveEndResultData> mNetworking = new AbstractC15096l<C13768a, AdLiveEndResultData>() { // from class: com.kwad.components.ad.reward.presenter.b.b.1
        @Override // com.kwad.sdk.core.network.AbstractC15096l
        public final boolean isPostByJson() {
            return false;
        }

        @Override // com.kwad.sdk.core.network.AbstractC15096l
        @NonNull
        public final /* synthetic */ BaseResultData parseData(String str) {
            return m61565X(str);
        }

        @NonNull
        /* JADX INFO: renamed from: X */
        private static AdLiveEndResultData m61565X(String str) {
            AdLiveEndResultData adLiveEndResultData = new AdLiveEndResultData();
            adLiveEndResultData.parseJson(new JSONObject(str));
            return adLiveEndResultData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.sdk.core.network.AbstractC15071a
        @NonNull
        /* JADX INFO: renamed from: cS, reason: merged with bridge method [inline-methods] */
        public C13768a createRequest() {
            return new C13768a(C13387b.this.f57146js);
        }
    };

    /* JADX INFO: renamed from: wP */
    private final C14012m f57149wP = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.b.b.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            C13387b.this.f57147ky = j2;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14007h
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            C13387b.this.m61559jl();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            C13387b.this.m61560jm();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14007h
        public final void onLivePlayResume() {
            super.onLivePlayResume();
            C13387b.this.m61560jm();
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        InterfaceC13780a interfaceC13780a;
        super.mo59127ay();
        if (this.f57143uj.f56633sz.m61287ls()) {
            this.f57143uj.f56633sz.m61281a(this.f57149wP);
            String strM68884bn = C15132a.m68884bn(C15136e.m69168eO(this.f57143uj.mAdTemplate));
            if (TextUtils.isEmpty(strM68884bn) || (interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class)) == null) {
                return;
            }
            this.f57146js = interfaceC13780a.getAdLiveEndRequest(strM68884bn);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.mNetworking.cancel();
        if (this.f57143uj.f56633sz.m61287ls()) {
            this.f57143uj.f56633sz.m61283b(this.f57149wP);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jl */
    public void m61559jl() {
        if (this.f57146js == null) {
            return;
        }
        this.mNetworking.request(new AbstractC15099o<C13768a, AdLiveEndResultData>() { // from class: com.kwad.components.ad.reward.presenter.b.b.3
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onStartRequest(@NonNull C13768a c13768a) {
                super.onStartRequest(c13768a);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13768a c13768a, @NonNull final AdLiveEndResultData adLiveEndResultData) {
                super.onSuccess(c13768a, adLiveEndResultData);
                if (adLiveEndResultData.mQLivePushEndInfo == null) {
                    return;
                }
                C13387b.this.f57143uj.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.b.b.3.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (C13387b.this.f57148ta == null) {
                            C13387b c13387b = C13387b.this;
                            c13387b.f57148ta = new ViewOnClickListenerC13368p(c13387b.f57143uj);
                        }
                        C13387b.this.f57148ta.m61499j(C13387b.this.f57143uj.mRootContainer);
                        C13387b.this.f57148ta.m61413b(C13370r.m61501ah(C13387b.this.f57143uj.mAdTemplate));
                        C13387b.this.f57148ta.m61497a(C13387b.this.f57143uj, adLiveEndResultData.mQLivePushEndInfo, C13387b.this.f57147ky);
                        C13387b.this.f57143uj.f56634ta = C13387b.this.f57148ta;
                        if (C13387b.this.f57143uj.mContext.getResources().getConfiguration().orientation == 2) {
                            C13387b c13387b2 = C13387b.this;
                            c13387b2.f57150yh = c13387b2.findViewById(C14385R.id.ksad_live_end_page_layout_root_landscape);
                        } else {
                            C13387b c13387b3 = C13387b.this;
                            c13387b3.f57150yh = c13387b3.findViewById(C14385R.id.ksad_live_end_page_layout_root);
                        }
                        C13387b.this.f57150yh.setVisibility(0);
                        C13387b.this.m61557iU();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13768a c13768a, int i, String str) {
                super.onError(c13768a, i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jm */
    public void m61560jm() {
        View view = this.f57150yh;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iU */
    public void m61557iU() {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        c14554b.m67238el(24);
        c14554b.m67223b(aVar);
        C13302b.m61172a(true, this.f57143uj.mAdTemplate, null, c14554b);
    }
}
