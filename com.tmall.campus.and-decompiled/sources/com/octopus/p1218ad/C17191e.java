package com.octopus.p1218ad;

import android.app.Activity;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.octopus.p1218ad.AdActivity;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1264e.C17288b;
import com.octopus.p1218ad.internal.p1264e.C17292f;
import com.octopus.p1218ad.internal.p1264e.InterfaceC17289c;
import com.octopus.p1218ad.internal.p1264e.InterfaceC17291e;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;

/* JADX INFO: renamed from: com.octopus.ad.e */
/* JADX INFO: compiled from: InterstitialAdActivity.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17191e implements AdActivity.InterfaceC17073a {

    /* JADX INFO: renamed from: a */
    private final Activity f63151a;

    /* JADX INFO: renamed from: b */
    private C17288b f63152b;

    /* JADX INFO: renamed from: c */
    private InterfaceC17289c f63153c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f63154d;

    /* JADX INFO: renamed from: e */
    private FrameLayout.LayoutParams f63155e;

    /* JADX INFO: renamed from: f */
    private long f63156f;

    /* JADX INFO: renamed from: g */
    private C17292f f63157g;

    @Override // com.octopus.p1218ad.AdActivity.InterfaceC17073a
    /* JADX INFO: renamed from: e */
    public void mo73421e() {
    }

    public C17191e(Activity activity) {
        this.f63151a = activity;
    }

    @Override // com.octopus.p1218ad.AdActivity.InterfaceC17073a
    /* JADX INFO: renamed from: a */
    public void mo73417a() {
        C17292f c17292f = C17292f.f64105t;
        if (c17292f == null || c17292f.getAdQueue() == null) {
            this.f63151a.finish();
            return;
        }
        InterfaceC17291e interfaceC17291ePeek = C17292f.f64105t.getAdQueue().peek();
        if (interfaceC17291ePeek == null || interfaceC17291ePeek.mo75499c() == null) {
            this.f63151a.finish();
            return;
        }
        try {
            WindowManager.LayoutParams attributes = this.f63151a.getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            this.f63151a.getWindow().setAttributes(attributes);
            C17288b c17288bMo75499c = interfaceC17291ePeek.mo75499c();
            if (c17288bMo75499c.m75492n()) {
                this.f63151a.setTheme(C17080R.style.OctopusDialogStyle);
            } else {
                this.f63151a.setTheme(C17080R.style.OctopusDialogStyleTran);
            }
            if (c17288bMo75499c.m75491m()) {
                this.f63151a.setTheme(C17080R.style.OctopusTheme_Black);
                ViewUtil.hideSystemTitleBarUI(this.f63151a);
            }
            this.f63154d = new FrameLayout(this.f63151a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
            this.f63155e = layoutParams;
            this.f63154d.setLayoutParams(layoutParams);
            this.f63151a.setContentView(this.f63154d);
            this.f63156f = this.f63151a.getIntent().getLongExtra(SecureSignatureDefine.SG_KEY_SIGN_TIME, System.currentTimeMillis());
            m74611a(C17292f.f64105t);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            this.f63151a.finish();
        }
    }

    @Override // com.octopus.p1218ad.AdActivity.InterfaceC17073a
    /* JADX INFO: renamed from: b */
    public void mo73418b() {
        C17288b c17288b = this.f63152b;
        if (c17288b != null) {
            TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = c17288b.f64075d;
            if (textureViewSurfaceTextureListenerC17138d != null) {
                textureViewSurfaceTextureListenerC17138d.m74312n();
            }
            C17292f c17292f = this.f63157g;
            if (c17292f != null) {
                c17292f.onResumeLifeCycle();
            }
        }
    }

    @Override // com.octopus.p1218ad.AdActivity.InterfaceC17073a
    /* JADX INFO: renamed from: c */
    public void mo73419c() {
        C17288b c17288b = this.f63152b;
        if (c17288b != null) {
            TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = c17288b.f64075d;
            if (textureViewSurfaceTextureListenerC17138d != null) {
                textureViewSurfaceTextureListenerC17138d.m74311m();
            }
            C17292f c17292f = this.f63157g;
            if (c17292f != null) {
                c17292f.onPauseLifeCycle();
            }
        }
    }

    @Override // com.octopus.p1218ad.AdActivity.InterfaceC17073a
    /* JADX INFO: renamed from: d */
    public void mo73420d() {
        C17288b c17288b = this.f63152b;
        if (c17288b != null) {
            ViewUtil.removeChildFromParent(c17288b.f64074c);
            this.f63152b.mo74309k();
            TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = this.f63152b.f64075d;
            if (textureViewSurfaceTextureListenerC17138d != null) {
                textureViewSurfaceTextureListenerC17138d.mo74309k();
            }
        }
        C17292f c17292f = this.f63157g;
        if (c17292f != null) {
            c17292f.setAdImplementation(null);
            this.f63157g.onDestroyLifeCycle();
            this.f63157g.destroy();
            this.f63157g = null;
        }
        this.f63151a.finish();
    }

    /* JADX INFO: renamed from: a */
    private void m74611a(C17292f c17292f) {
        int creativeWidth;
        float creativeHeight;
        float f;
        this.f63157g = c17292f;
        if (c17292f == null) {
            return;
        }
        c17292f.setAdImplementation(this);
        this.f63154d.setBackgroundColor(this.f63157g.getBackgroundColor());
        this.f63154d.removeAllViews();
        if (this.f63157g.getParent() != null) {
            ((ViewGroup) this.f63157g.getParent()).removeAllViews();
        }
        InterfaceC17291e interfaceC17291ePoll = this.f63157g.getAdQueue().poll();
        while (interfaceC17291ePoll != null && (this.f63156f - interfaceC17291ePoll.mo75497a() > C17306q.f64216y || this.f63156f - interfaceC17291ePoll.mo75497a() < 0)) {
            C17238f.m75101d(C17238f.f63732a, C17238f.m75089a(C17080R.string.too_old));
            interfaceC17291ePoll = this.f63157g.getAdQueue().poll();
        }
        if (interfaceC17291ePoll == null || interfaceC17291ePoll.mo75499c() == null) {
            return;
        }
        C17288b c17288bMo75499c = interfaceC17291ePoll.mo75499c();
        this.f63152b = c17288bMo75499c;
        if (c17288bMo75499c.m75474a() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) this.f63152b.m75474a()).setBaseContext(this.f63151a);
            TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = this.f63152b.f64075d;
            if (textureViewSurfaceTextureListenerC17138d != null) {
                ((MutableContextWrapper) textureViewSurfaceTextureListenerC17138d.getContext()).setBaseContext(this.f63151a);
            }
        }
        if ((this.f63152b.getCreativeWidth() != 1 || this.f63152b.getCreativeHeight() != 1) && this.f63151a.getResources().getConfiguration().orientation != 2) {
            try {
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
            if (this.f63157g.getAdParameters().m75170b().getApplicationInfo().targetSdkVersion > 26 && Build.VERSION.SDK_INT == 26) {
                C17177f.m74449a("OctopusAd", "Only fullscreen activities can request orientation");
            } else {
                AdActivity.m73415a(this.f63151a, this.f63152b.m75494q());
            }
        }
        this.f63153c = this.f63152b.m75480c();
        View view = this.f63152b.m75480c().getView();
        boolean z = view instanceof TextureViewSurfaceTextureListenerC17138d;
        View view2 = view;
        if (z) {
            FrameLayout frameLayout = new FrameLayout(this.f63151a);
            frameLayout.setBackgroundColor(-16777216);
            frameLayout.addView(view, this.f63155e);
            view2 = frameLayout;
        }
        if (this.f63152b.m75491m()) {
            this.f63154d.addView(view2, this.f63155e);
        } else {
            if (this.f63151a.getRequestedOrientation() == 0) {
                creativeWidth = (int) (this.f63152b.getCreativeHeight() * C17306q.m75560a().f64263u);
                creativeHeight = this.f63152b.getCreativeWidth();
                f = C17306q.m75560a().f64264v;
            } else {
                creativeWidth = (int) (this.f63152b.getCreativeWidth() * C17306q.m75560a().f64263u);
                creativeHeight = this.f63152b.getCreativeHeight();
                f = C17306q.m75560a().f64264v;
            }
            int i = (int) (creativeHeight * f);
            int screenWidth = ViewUtil.getScreenWidth(this.f63152b.m75474a());
            if (creativeWidth > screenWidth || creativeWidth <= 0) {
                creativeWidth = screenWidth;
            }
            int screenHeight = ViewUtil.getScreenHeight(this.f63152b.m75474a());
            if (i > screenHeight || i <= 0) {
                i = screenHeight;
            }
            this.f63154d.addView(view2, new FrameLayout.LayoutParams(creativeWidth, i, 17));
            this.f63154d.setLayoutParams(new FrameLayout.LayoutParams(screenWidth, screenHeight, 17));
        }
        this.f63153c.mo74310l();
    }

    /* JADX INFO: renamed from: f */
    public void m74612f() {
        InterfaceC17289c interfaceC17289cM75480c;
        InterfaceC17289c interfaceC17289c;
        C17288b c17288b = this.f63152b;
        if (c17288b == null || (interfaceC17289cM75480c = c17288b.m75480c()) == (interfaceC17289c = this.f63153c)) {
            return;
        }
        this.f63154d.removeView(interfaceC17289c.getView());
        if (interfaceC17289cM75480c instanceof TextureViewSurfaceTextureListenerC17138d) {
            this.f63154d.addView(interfaceC17289cM75480c.getView(), new ViewGroup.LayoutParams(-1, -1));
        } else {
            this.f63154d.addView(interfaceC17289cM75480c.getView(), new ViewGroup.LayoutParams(-1, -1));
        }
        this.f63153c = interfaceC17289cM75480c;
        interfaceC17289cM75480c.mo74310l();
    }
}
