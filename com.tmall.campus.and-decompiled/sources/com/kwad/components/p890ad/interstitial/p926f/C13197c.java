package com.kwad.components.p890ad.interstitial.p926f;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.C13846a;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.interstitial.AlertDialogC13186d;
import com.kwad.components.p890ad.interstitial.p922b.C13182b;
import com.kwad.components.p890ad.interstitial.p924d.C13188b;
import com.kwad.components.p890ad.interstitial.p928g.C13203b;
import com.kwad.components.p890ad.interstitial.p929h.C13207d;
import com.kwad.components.p890ad.interstitial.report.C13209a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.mvp.AbstractC15470a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.widget.KSFrameLayout;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13197c extends AbstractC15470a {

    /* JADX INFO: renamed from: cB */
    public TextureViewSurfaceTextureListenerC15175a f55999cB;

    /* JADX INFO: renamed from: ce */
    @NonNull
    public KsAdVideoPlayConfig f56000ce;

    /* JADX INFO: renamed from: gp */
    @NonNull
    public KSFrameLayout f56001gp;

    /* JADX INFO: renamed from: lq */
    public C13203b f56003lq;

    /* JADX INFO: renamed from: ls */
    public KsInterstitialAd.AdInteractionListener f56004ls;

    /* JADX INFO: renamed from: lx */
    public AlertDialogC13186d f56005lx;
    public AdResultData mAdResultData;
    public C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: mO */
    public C13207d f56006mO;

    /* JADX INFO: renamed from: mP */
    public boolean f56007mP;

    /* JADX INFO: renamed from: mQ */
    public boolean f56008mQ;

    /* JADX INFO: renamed from: mR */
    public boolean f56009mR;

    /* JADX INFO: renamed from: mS */
    public a f56010mS;

    /* JADX INFO: renamed from: mU */
    public AbstractC14174g f56012mU;

    /* JADX INFO: renamed from: mV */
    public e f56013mV;

    /* JADX INFO: renamed from: mZ */
    public boolean f56017mZ;

    /* JADX INFO: renamed from: na */
    public boolean f56018na;

    /* JADX INFO: renamed from: mT */
    public List<b> f56011mT = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: jk */
    private Handler f56002jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: mY */
    public volatile boolean f56016mY = false;

    /* JADX INFO: renamed from: nb */
    public int f56019nb = -1;

    /* JADX INFO: renamed from: mX */
    public List<ViewOnClickListenerC13995a.c> f56015mX = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: mW */
    public List<d> f56014mW = new ArrayList();

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo60179a(long j, long j2, boolean z);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.c$b */
    public interface b {
        /* JADX INFO: renamed from: c */
        void mo60319c(long j, long j2);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.c$d */
    public interface d {
        /* JADX INFO: renamed from: ei */
        void mo60321ei();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.c$e */
    public interface e {
        /* JADX INFO: renamed from: ej */
        void mo60364ej();
    }

    /* JADX INFO: renamed from: a */
    public final void m60338a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    /* JADX INFO: renamed from: a */
    public final void m60337a(ViewOnClickListenerC13995a.c cVar) {
        if (this.f56015mX.contains(cVar)) {
            return;
        }
        this.f56015mX.add(cVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m60344b(ViewOnClickListenerC13995a.c cVar) {
        this.f56015mX.remove(cVar);
    }

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        this.f56002jk.removeCallbacksAndMessages(null);
        this.f56015mX.clear();
        this.f56014mW.clear();
        C13203b c13203b = this.f56003lq;
        if (c13203b != null) {
            c13203b.m65463Ab();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m60340a(final c cVar) {
        C13209a.m60492eV().m60495a(this.mAdTemplate, 1L, cVar.f56036nm);
        boolean z = cVar.m60356ed() == 1;
        boolean z2 = C13182b.m60211dR() || z || cVar.m60358ef() || cVar.f56040nq;
        if (z2) {
            C13606a.m63178a(new C13606a.a(cVar.getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63221as(z).m63208aL(1).m63209aM(cVar.f56036nm).m63198D(this.f55999cB.getCurrentPosition()).m63210aN(cVar.m60356ed()).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.interstitial.f.c.1
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    C13197c.this.m60343b(cVar);
                    C13197c c13197c = C13197c.this;
                    if (c13197c.f56005lx == null || !C13188b.m60236x(c13197c.mAdTemplate)) {
                        return;
                    }
                    C13197c c13197c2 = C13197c.this;
                    c13197c2.m60339a(false, -1, c13197c2.f55999cB);
                    C13197c.this.f56002jk.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.c.1.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13197c.this.f56005lx.dismiss();
                            C13197c.this.m60341ac();
                        }
                    }, 500L);
                }
            }));
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m60343b(c cVar) {
        C14554b c14554b = new C14554b();
        c14554b.m67245f(cVar.getTouchCoords());
        if (!cVar.m60357ee() && !cVar.f56037nn) {
            cVar.m60353X(153);
        }
        C14552c.m67132a(this.mAdTemplate, new C14554b().m67225ec(cVar.m60359eg()).m67245f(cVar.getTouchCoords()).m67243eq(C15564as.m71004VM() ? 2 : 1).m67246j(cVar.m60360eh()), (JSONObject) null);
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f55999cB;
        if (textureViewSurfaceTextureListenerC15175a != null) {
            long jM60327a = m60327a(textureViewSurfaceTextureListenerC15175a);
            int iM60331b = m60331b(this.f55999cB);
            c14554b.m67222aC(jM60327a);
            c14554b.m67237ek(iM60331b);
        }
        this.f56007mP = true;
        m60345c(1L, cVar.f56036nm);
    }

    /* JADX INFO: renamed from: a */
    public final void m60334a(final Context context, final int i, int i2, int i3) {
        C13209a.m60492eV().m60495a(this.mAdTemplate, 6L, i);
        final int i4 = 9;
        C13606a.m63178a(new C13606a.a(context).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63221as(false).m63210aN(2).m63208aL(6).m63209aM(i).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.interstitial.f.c.2
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C13197c c13197c = C13197c.this;
                int i5 = i4;
                int i6 = i;
                c13197c.m60328a(i5, i6, context, 6L, i6);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m60328a(int i, int i2, Context context, long j, long j2) {
        C14552c.m67130a(this.mAdTemplate, new C14554b().m67236ej(i).m67225ec(i2).m67243eq(C15564as.m71004VM() ? 2 : 1).m67221Jh(), (JSONObject) null);
        this.f56007mP = true;
        m60345c(j, j2);
    }

    /* JADX INFO: renamed from: ac */
    public final void m60341ac() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f56004ls;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClosed();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m60336a(b bVar) {
        if (bVar == null) {
            return;
        }
        this.f56011mT.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m60342b(b bVar) {
        if (bVar == null) {
            return;
        }
        this.f56011mT.remove(bVar);
    }

    /* JADX INFO: renamed from: c */
    public final void m60345c(long j, long j2) {
        Iterator<b> it = this.f56011mT.iterator();
        while (it.hasNext()) {
            it.next().mo60319c(j, j2);
        }
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f56004ls;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        a aVar = this.f56010mS;
        if (aVar != null) {
            aVar.mo60179a(j, j2, true);
        }
    }

    /* JADX INFO: renamed from: ea */
    public final void m60347ea() {
        e eVar = this.f56013mV;
        if (eVar != null) {
            eVar.mo60364ej();
        }
    }

    /* JADX INFO: renamed from: eb */
    public final void m60348eb() {
        Iterator<d> it = this.f56014mW.iterator();
        while (it.hasNext()) {
            it.next().mo60321ei();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m60330a(Context context, AdInfo adInfo) {
        return C15132a.m68873bc(adInfo) && !C15564as.m71004VM();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m60333M(Context context) {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null || context == null) {
            C14994c.m68256w("InterstitialCallerContext", "isPlayable illegal params: " + this.mAdTemplate + ", context: " + context);
            return false;
        }
        return C15132a.m68861bQ(C15136e.m69168eO(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public final void m60335a(Context context, AdInfo adInfo, AdTemplate adTemplate, @Nullable View view) {
        if (view == null) {
            return;
        }
        String url = C15132a.m68845bA(adInfo).getUrl();
        if (C15592br.isNullString(url)) {
            return;
        }
        KSImageLoader.loadImage(url, adTemplate, KSImageLoader.IMGOPTION_NORMAL, new AnonymousClass3(context, view));
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.c$3, reason: invalid class name */
    public class AnonymousClass3 implements ImageLoadingListener {

        /* JADX INFO: renamed from: dK */
        final /* synthetic */ Context f56027dK;

        /* JADX INFO: renamed from: eL */
        final /* synthetic */ View f56028eL;

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
            return false;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingCancelled(String str, View view) {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingFailed(String str, View view, FailReason failReason) {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingStarted(String str, View view) {
        }

        public AnonymousClass3(Context context, View view) {
            this.f56027dK = context;
            this.f56028eL = view;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingComplete(String str, View view, final DecodedResult decodedResult) {
            C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.c.3.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    Bitmap bitmap = decodedResult.mBitmap;
                    C14994c.m68247d("InterstitialCallerContext", "onLoadingComplete before blur");
                    Bitmap bitmapStackBlur = BlurUtils.stackBlur(bitmap, 50, false);
                    C14994c.m68247d("InterstitialCallerContext", "onLoadingComplete after blur");
                    float dimension = AnonymousClass3.this.f56027dK.getResources().getDimension(C14385R.dimen.ksad_interstitial_icon_radius);
                    final RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(AnonymousClass3.this.f56027dK.getResources(), bitmapStackBlur);
                    roundedBitmapDrawableCreate.setCornerRadius(dimension);
                    AnonymousClass3.this.f56028eL.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.c.3.1.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            AnonymousClass3.this.f56028eL.setBackground(roundedBitmapDrawableCreate);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: renamed from: ec */
    public final boolean m60349ec() {
        C13207d c13207d = this.f56006mO;
        boolean z = c13207d == null || c13207d.getParent() == null;
        C14994c.m68247d("InterstitialCallerContext", "isH5Interstitial :" + z);
        return z;
    }

    /* JADX INFO: renamed from: c */
    public final void m60346c(Context context, AdTemplate adTemplate) {
        if (this.f56016mY) {
            return;
        }
        C13846a.launch(context, adTemplate);
        this.f56016mY = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m60339a(boolean z, int i, @Nullable TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a) {
        long jM60327a;
        int iM60326a;
        C13209a.m60492eV().m60494a(this.mAdTemplate, C15609cb.m71321k(this.f56001gp, true));
        if (textureViewSurfaceTextureListenerC15175a != null) {
            jM60327a = m60327a(textureViewSurfaceTextureListenerC15175a);
            iM60326a = m60331b(textureViewSurfaceTextureListenerC15175a);
        } else {
            jM60327a = i;
            iM60326a = m60326a(jM60327a, this.mAdTemplate);
        }
        C14552c.m67120a(this.mAdTemplate, z ? 14 : 1, jM60327a, iM60326a, this.f56005lx.getTimerHelper().getTime(), null);
    }

    /* JADX INFO: renamed from: a */
    private static long m60327a(@Nullable TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a) {
        if (textureViewSurfaceTextureListenerC15175a == null) {
            return -1L;
        }
        return textureViewSurfaceTextureListenerC15175a.getCurrentPosition();
    }

    /* JADX INFO: renamed from: b */
    private static int m60331b(@Nullable TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a) {
        if (textureViewSurfaceTextureListenerC15175a == null) {
            return -1;
        }
        long duration = textureViewSurfaceTextureListenerC15175a.getDuration();
        long currentPosition = textureViewSurfaceTextureListenerC15175a.getCurrentPosition();
        if (duration != 0) {
            return Math.round((currentPosition / duration) * 100.0f);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private static int m60326a(long j, @NonNull AdTemplate adTemplate) {
        if (j == -1) {
            return -1;
        }
        float fM68778O = C15132a.m68778O(C15136e.m69168eO(adTemplate)) / 1000.0f;
        if (fM68778O != 0.0f) {
            return Math.round((j / fM68778O) * 100.0f);
        }
        return -1;
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.c$c */
    public static class c {
        private final Context context;

        /* JADX INFO: renamed from: nk */
        private int f56034nk;

        /* JADX INFO: renamed from: nl */
        private boolean f56035nl;

        /* JADX INFO: renamed from: nm */
        private int f56036nm;

        /* JADX INFO: renamed from: nn */
        private boolean f56037nn;

        /* JADX INFO: renamed from: no */
        private C15557al.a f56038no;

        /* JADX INFO: renamed from: np */
        public double f56039np;

        /* JADX INFO: renamed from: nq */
        public boolean f56040nq;

        public c(Context context) {
            this.context = context;
        }

        public final Context getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: ed */
        public final int m60356ed() {
            return this.f56034nk;
        }

        /* JADX INFO: renamed from: W */
        public final c m60352W(int i) {
            this.f56034nk = i;
            return this;
        }

        /* JADX INFO: renamed from: ee */
        public final boolean m60357ee() {
            return this.f56035nl;
        }

        /* JADX INFO: renamed from: l */
        public final c m60361l(boolean z) {
            this.f56035nl = z;
            return this;
        }

        /* JADX INFO: renamed from: ef */
        public final boolean m60358ef() {
            return this.f56037nn;
        }

        /* JADX INFO: renamed from: m */
        public final c m60362m(boolean z) {
            this.f56037nn = true;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public final c m60363n(boolean z) {
            this.f56040nq = true;
            return this;
        }

        /* JADX INFO: renamed from: eg */
        public final int m60359eg() {
            return this.f56036nm;
        }

        /* JADX INFO: renamed from: X */
        public final c m60353X(int i) {
            this.f56036nm = i;
            return this;
        }

        public final C15557al.a getTouchCoords() {
            return this.f56038no;
        }

        /* JADX INFO: renamed from: a */
        public final c m60354a(C15557al.a aVar) {
            this.f56038no = aVar;
            return this;
        }

        /* JADX INFO: renamed from: eh */
        public final double m60360eh() {
            return this.f56039np;
        }

        /* JADX INFO: renamed from: c */
        public final c m60355c(double d) {
            this.f56039np = d;
            return this;
        }
    }
}
