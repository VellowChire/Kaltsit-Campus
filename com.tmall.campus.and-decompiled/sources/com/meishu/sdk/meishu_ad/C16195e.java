package com.meishu.sdk.meishu_ad;

import android.content.Context;
import android.view.View;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.bquery.InterfaceC15949h;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.core.utils.C16098l1;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.MeishuSplashRootView;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.platform.p1179ms.recycler.C16485b;
import java.io.File;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.e */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16195e implements InterfaceC15949h<File> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f60512a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16265d f60513b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16264c f60514c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MeishuSplashRootView f60515d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ View f60516e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16276v f60517f;

    public C16195e(C16276v c16276v, InterfaceC16262a interfaceC16262a, C16265d c16265d, C16264c c16264c, MeishuSplashRootView meishuSplashRootView, View view) {
        this.f60517f = c16276v;
        this.f60512a = interfaceC16262a;
        this.f60513b = c16265d;
        this.f60514c = c16264c;
        this.f60515d = meishuSplashRootView;
        this.f60516e = view;
    }

    @Override // com.meishu.sdk.core.bquery.InterfaceC15949h
    /* JADX INFO: renamed from: a */
    public void mo71665a(String str, File file, boolean z) {
        File file2 = file;
        if (file2.length() >= C16091j0.m71921a()) {
            this.f60517f.m72164a((InterfaceC16221m0) this.f60512a, "splash video load error", (Integer) (-101));
            String[] strArr = this.f60517f.f60870d;
            StringBuilder sbM71655a = C15897a.m71655a("splash video load error cid：");
            sbM71655a.append(this.f60513b.getCid());
            C16110p1.m71949a(strArr, -101, sbM71655a.toString());
            return;
        }
        C16110p1.m71949a(this.f60517f.f60870d, 200, "splash video load success");
        C16098l1.m71928a(this.f60513b, 1, z);
        SplashSkipView splashSkipViewM72161a = this.f60517f.m72161a(this.f60514c, this.f60515d, this.f60512a, this.f60516e, true);
        NormalMediaView normalMediaView = new NormalMediaView(this.f60517f.f60867a);
        normalMediaView.setConfigWidth(this.f60513b.f60687a);
        normalMediaView.setConfigHeight(this.f60513b.f60688b);
        normalMediaView.setPlayOnce(true);
        normalMediaView.m72095g();
        normalMediaView.setIsEyes(this.f60513b.f60825H);
        normalMediaView.setUseTransform(false);
        normalMediaView.setDisplayMode(2);
        normalMediaView.setFromLogoVisibility(8);
        normalMediaView.setFromLogo(null);
        normalMediaView.setAdListener(new C16190c(this));
        Context context = this.f60517f.f60867a;
        normalMediaView.setNativeAdMediaListener(new C16485b(this.f60513b, new C16192d(this, normalMediaView, splashSkipViewM72161a)));
        normalMediaView.setVideoCover(this.f60513b.getVideo_cover());
        normalMediaView.setVideoEndCover(this.f60513b.f60694h);
        if (file2.getAbsolutePath().endsWith("m3u8") || str.contains("m3u8")) {
            normalMediaView.setVideoPath(str);
        } else {
            normalMediaView.setVideoPath(file2.getAbsolutePath());
        }
        this.f60517f.f60874h = true;
        C16276v.m72144a(this.f60513b);
        C16276v c16276v = this.f60517f;
        if (c16276v.f60872f != 1 || c16276v.f60873g) {
            normalMediaView.start();
            this.f60517f.m72173a(this.f60514c, this.f60512a);
        }
    }

    @Override // com.meishu.sdk.core.bquery.InterfaceC15949h
    public void onFail(int i, String str) {
        this.f60517f.m72164a((InterfaceC16221m0) this.f60512a, str, (Integer) (-101));
        C16110p1.m71949a(this.f60517f.f60870d, -101, str + " cid：" + this.f60513b.getCid());
    }
}
