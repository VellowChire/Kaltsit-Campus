package com.meishu.sdk.meishu_ad;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.google.gson.Gson;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.core.utils.C16098l1;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.InterfaceC16132x;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.MeishuSplashRootView;
import java.io.IOException;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.u */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16275u implements InterfaceC16132x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f60852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MeishuSplashRootView f60853b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC16262a f60854c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ View f60855d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ImageView f60856e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f60857f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C16265d f60858g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f60859h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f60860i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C16276v f60861j;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.u$a */
    /* JADX INFO: compiled from: AdNative.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ byte[] f60862a;

        public a(byte[] bArr) {
            this.f60862a = bArr;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            C16275u.this.f60861j.f60884r.setBytes(this.f60862a);
            C16275u c16275u = C16275u.this;
            c16275u.f60852a.setWidth(Integer.valueOf(c16275u.f60861j.f60884r.getGifWidth()));
            C16275u c16275u2 = C16275u.this;
            c16275u2.f60852a.setHeight(Integer.valueOf(c16275u2.f60861j.f60884r.getGifHeight()));
            C16275u.this.f60861j.f60884r.startAnimation();
        }
    }

    public C16275u(C16276v c16276v, C16264c c16264c, MeishuSplashRootView meishuSplashRootView, InterfaceC16262a interfaceC16262a, View view, ImageView imageView, int i, C16265d c16265d, int i2, int i3) {
        this.f60861j = c16276v;
        this.f60852a = c16264c;
        this.f60853b = meishuSplashRootView;
        this.f60854c = interfaceC16262a;
        this.f60855d = view;
        this.f60856e = imageView;
        this.f60857f = i;
        this.f60858g = c16265d;
        this.f60859h = i2;
        this.f60860i = i3;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16132x
    /* JADX INFO: renamed from: a */
    public void mo71922a(HttpResponse<byte[]> httpResponse, Bitmap bitmap, Bitmap bitmap2) throws IOException {
        this.f60861j.f60882p = System.currentTimeMillis();
        this.f60861j.m72161a(this.f60852a, this.f60853b, this.f60854c, this.f60855d, true);
        try {
            if (!httpResponse.isSuccessful()) {
                C16276v c16276v = this.f60861j;
                C16264c c16264c = this.f60852a;
                GifImageView gifImageView = c16276v.f60884r;
                ImageView imageView = this.f60856e;
                int i = this.f60857f;
                C16265d c16265d = this.f60858g;
                InterfaceC16262a interfaceC16262a = this.f60854c;
                ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                c16276v.m72171a(c16264c, gifImageView, imageView, i, c16265d, interfaceC16262a, this.f60859h, this.f60860i);
                return;
            }
            try {
                byte[] responseBody = httpResponse.getResponseBody();
                if (responseBody == null || responseBody.length <= 0) {
                    C16276v c16276v2 = this.f60861j;
                    C16264c c16264c2 = this.f60852a;
                    GifImageView gifImageView2 = c16276v2.f60884r;
                    ImageView imageView2 = this.f60856e;
                    int i2 = this.f60857f;
                    C16265d c16265d2 = this.f60858g;
                    InterfaceC16262a interfaceC16262a2 = this.f60854c;
                    ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                    c16276v2.m72171a(c16264c2, gifImageView2, imageView2, i2, c16265d2, interfaceC16262a2, this.f60859h, this.f60860i);
                    return;
                }
                if (responseBody.length >= C16091j0.m71921a()) {
                    C16276v c16276v3 = this.f60861j;
                    C16264c c16264c3 = this.f60852a;
                    GifImageView gifImageView3 = c16276v3.f60884r;
                    ImageView imageView3 = this.f60856e;
                    int i3 = this.f60857f;
                    C16265d c16265d3 = this.f60858g;
                    InterfaceC16262a interfaceC16262a3 = this.f60854c;
                    ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                    c16276v3.m72171a(c16264c3, gifImageView3, imageView3, i3, c16265d3, interfaceC16262a3, this.f60859h, this.f60860i);
                    return;
                }
                this.f60861j.getClass();
                if (C16079f0.m71884a(responseBody)) {
                    C16276v c16276v4 = this.f60861j;
                    GifImageView gifImageView4 = c16276v4.f60884r;
                    if (gifImageView4 == null) {
                        C16264c c16264c4 = this.f60852a;
                        ImageView imageView4 = this.f60856e;
                        int i4 = this.f60857f;
                        C16265d c16265d4 = this.f60858g;
                        InterfaceC16262a interfaceC16262a4 = this.f60854c;
                        ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                        c16276v4.m72171a(c16264c4, gifImageView4, imageView4, i4, c16265d4, interfaceC16262a4, this.f60859h, this.f60860i);
                        return;
                    }
                    gifImageView4.post(new a(responseBody));
                    try {
                        Gson gson = new Gson();
                        HashMap map = new HashMap();
                        map.put("stepNum", 3);
                        map.put("msg", "image succ, gif not null");
                        map.put("creativeType", Integer.valueOf(this.f60858g.getAdPatternType()));
                        C16110p1.m71950a(this.f60852a.f60813b.getErrorUrl(), gson.toJson(map));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    this.f60861j.f60882p = System.currentTimeMillis();
                    C16098l1.m71928a(this.f60858g, 1, false);
                    C16276v.m72152a(this.f60861j.f60865A != 1, this.f60854c, this.f60852a);
                    C16276v c16276v5 = this.f60861j;
                    C16264c c16264c5 = this.f60852a;
                    InterfaceC16262a interfaceC16262a5 = this.f60854c;
                    c16276v5.f60874h = true;
                    if (c16276v5.f60872f != 1 || c16276v5.f60873g) {
                        c16276v5.m72173a(c16264c5, interfaceC16262a5);
                    }
                    try {
                        C16110p1.m71955c(this.f60852a.f60813b.getEventUrl(), 200, "加载成功");
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
                if (bitmap == null) {
                    C16276v c16276v6 = this.f60861j;
                    C16264c c16264c6 = this.f60852a;
                    GifImageView gifImageView5 = c16276v6.f60884r;
                    ImageView imageView5 = this.f60856e;
                    int i5 = this.f60857f;
                    C16265d c16265d5 = this.f60858g;
                    InterfaceC16262a interfaceC16262a6 = this.f60854c;
                    ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                    c16276v6.m72171a(c16264c6, gifImageView5, imageView5, i5, c16265d5, interfaceC16262a6, this.f60859h, this.f60860i);
                    return;
                }
                try {
                    Gson gson2 = new Gson();
                    HashMap map2 = new HashMap();
                    map2.put("stepNum", 3);
                    map2.put("msg", "image succ,bitmap not null");
                    map2.put("creativeType", Integer.valueOf(this.f60858g.getAdPatternType()));
                    C16110p1.m71950a(this.f60852a.f60813b.getErrorUrl(), gson2.toJson(map2));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                C16098l1.m71928a(this.f60858g, 1, false);
                C16276v c16276v7 = this.f60861j;
                c16276v7.m72163a(this.f60857f, bitmap, c16276v7.f60884r, this.f60856e, bitmap2);
                this.f60852a.setWidth(Integer.valueOf(bitmap.getWidth()));
                this.f60852a.setHeight(Integer.valueOf(bitmap.getHeight()));
                this.f60861j.f60882p = System.currentTimeMillis();
                this.f60861j.f60874h = true;
                try {
                    C16110p1.m71955c(this.f60852a.f60813b.getEventUrl(), 200, "加载成功");
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                C16276v.m72144a(this.f60858g);
                C16276v.m72152a(this.f60861j.f60865A != 1, this.f60854c, this.f60852a);
                C16276v c16276v8 = this.f60861j;
                if (c16276v8.f60872f != 1 || c16276v8.f60873g) {
                    C16265d c16265d6 = this.f60858g;
                    c16265d6.setMonitorUrl(C16088i0.m71916b(c16265d6.getMonitorUrl(), this.f60861j.m72162a()));
                    this.f60861j.m72173a(this.f60852a, this.f60854c);
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
                C16276v c16276v9 = this.f60861j;
                C16264c c16264c7 = this.f60852a;
                GifImageView gifImageView6 = c16276v9.f60884r;
                ImageView imageView6 = this.f60856e;
                int i6 = this.f60857f;
                C16265d c16265d7 = this.f60858g;
                InterfaceC16262a interfaceC16262a7 = this.f60854c;
                ErrorCodeUtil.RES_LOAD_ERROR.intValue();
                c16276v9.m72171a(c16264c7, gifImageView6, imageView6, i6, c16265d7, interfaceC16262a7, this.f60859h, this.f60860i);
            }
        } catch (Throwable th4) {
            C16276v c16276v10 = this.f60861j;
            C16264c c16264c8 = this.f60852a;
            GifImageView gifImageView7 = c16276v10.f60884r;
            ImageView imageView7 = this.f60856e;
            int i7 = this.f60857f;
            C16265d c16265d8 = this.f60858g;
            InterfaceC16262a interfaceC16262a8 = this.f60854c;
            ErrorCodeUtil.RES_LOAD_ERROR.intValue();
            c16276v10.m72171a(c16264c8, gifImageView7, imageView7, i7, c16265d8, interfaceC16262a8, this.f60859h, this.f60860i);
            th4.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16132x
    public void onFailure(@NotNull IOException iOException) {
        this.f60861j.f60882p = System.currentTimeMillis();
        this.f60861j.m72161a(this.f60852a, this.f60853b, this.f60854c, this.f60855d, true);
        C16276v c16276v = this.f60861j;
        C16264c c16264c = this.f60852a;
        GifImageView gifImageView = c16276v.f60884r;
        ImageView imageView = this.f60856e;
        int i = this.f60857f;
        C16265d c16265d = this.f60858g;
        InterfaceC16262a interfaceC16262a = this.f60854c;
        ErrorCodeUtil.RES_LOAD_ERROR.intValue();
        c16276v.m72171a(c16264c, gifImageView, imageView, i, c16265d, interfaceC16262a, this.f60859h, this.f60860i);
    }
}
