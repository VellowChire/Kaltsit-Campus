package com.meishu.sdk.platform.p1179ms.recycler;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.cache.C15953a;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.domain.LayoutBean;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.recycler.DownloadStatusListener;
import com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener;
import com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16066b;
import com.meishu.sdk.core.utils.C16069c;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16111q;
import com.meishu.sdk.core.utils.C16114r;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.ResultBean;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.view.DownloadView;
import com.meishu.sdk.core.view.FeedAdOverlayManager;
import com.meishu.sdk.core.view.PositionView;
import com.meishu.sdk.core.view.RoundImageView;
import com.meishu.sdk.core.view.ShakeImageView;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPoint;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.meishu_ad.nativ.C16231d;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.gdt.util.PxUtils;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.recycler.C16503t;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i */
/* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16492i implements RecyclerAdData {

    /* JADX INFO: renamed from: C */
    public static int f61246C = 250;

    /* JADX INFO: renamed from: a */
    public InterfaceC16229b f61249a;

    /* JADX INFO: renamed from: b */
    public C16486c f61250b;

    /* JADX INFO: renamed from: c */
    public RelativeLayout f61251c;

    /* JADX INFO: renamed from: d */
    public RecylcerAdInteractionListener f61252d;

    /* JADX INFO: renamed from: e */
    public int f61253e;

    /* JADX INFO: renamed from: h */
    public ExpressMediaListener f61256h;

    /* JADX INFO: renamed from: i */
    public int f61257i;

    /* JADX INFO: renamed from: j */
    public boolean f61258j;

    /* JADX INFO: renamed from: k */
    public boolean f61259k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f61260l;

    /* JADX INFO: renamed from: m */
    public int f61261m;

    /* JADX INFO: renamed from: n */
    public FrameLayout f61262n;

    /* JADX INFO: renamed from: o */
    public TouchAdContainer f61263o;

    /* JADX INFO: renamed from: p */
    public boolean f61264p;

    /* JADX INFO: renamed from: q */
    public FrameLayout f61265q;

    /* JADX INFO: renamed from: r */
    public int f61266r;

    /* JADX INFO: renamed from: s */
    public int f61267s;

    /* JADX INFO: renamed from: t */
    public boolean f61268t;

    /* JADX INFO: renamed from: v */
    public WeakReference<Activity> f61270v;

    /* JADX INFO: renamed from: w */
    public WeakReference<ViewGroup> f61271w;

    /* JADX INFO: renamed from: x */
    public int f61272x;

    /* JADX INFO: renamed from: f */
    public int f61254f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f61255g = false;

    /* JADX INFO: renamed from: u */
    public boolean f61269u = false;

    /* JADX INFO: renamed from: y */
    public ViewTreeObserver.OnScrollChangedListener f61273y = new j();

    /* JADX INFO: renamed from: z */
    public int f61274z = 0;

    /* JADX INFO: renamed from: A */
    public boolean f61247A = true;

    /* JADX INFO: renamed from: B */
    public ViewTreeObserver.OnScrollChangedListener f61248B = new m();

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$a */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class a implements RecyclerAdMediaListener {
        public a() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onProgressUpdate(long j, long j2) {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoCompleted() {
            ExpressMediaListener expressMediaListener = C16492i.this.f61256h;
            if (expressMediaListener != null) {
                expressMediaListener.onVideoCompleted();
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoError() {
            ExpressMediaListener expressMediaListener = C16492i.this.f61256h;
            if (expressMediaListener != null) {
                expressMediaListener.onVideoError(-1, "视频加载出错");
            }
            C16492i.this.m72240a(-1, "视频加载出错");
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoLoaded() {
            ExpressMediaListener expressMediaListener = C16492i.this.f61256h;
            if (expressMediaListener != null) {
                expressMediaListener.onVideoLoaded();
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoPause() {
            ExpressMediaListener expressMediaListener = C16492i.this.f61256h;
            if (expressMediaListener != null) {
                expressMediaListener.onVideoPause();
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoResume() {
            ExpressMediaListener expressMediaListener = C16492i.this.f61256h;
            if (expressMediaListener != null) {
                expressMediaListener.onVideoResume();
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoStart() {
            ExpressMediaListener expressMediaListener = C16492i.this.f61256h;
            if (expressMediaListener != null) {
                expressMediaListener.onVideoStart();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$b */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class b implements InterfaceC16134y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RoundImageView f61276a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f61277b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f61278c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ImageView f61279d;

        public b(RoundImageView roundImageView, Context context, float f, ImageView imageView) {
            this.f61276a = roundImageView;
            this.f61277b = context;
            this.f61278c = f;
            this.f61279d = imageView;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onFailure(@NotNull IOException iOException) {
            C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载失败");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
            int iDpToPx;
            int i;
            try {
                if (!httpResponse.isSuccessful()) {
                    C16492i.this.m72240a(httpResponse.getErrorCode(), httpResponse.getErrorDescription());
                    return;
                }
                byte[] responseBody = httpResponse.getResponseBody();
                if (responseBody == null || responseBody.length <= 0) {
                    C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载错误");
                    return;
                }
                if (responseBody.length >= C16091j0.m71921a()) {
                    C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载失败");
                    return;
                }
                if (C16492i.m72233a(C16492i.this, responseBody)) {
                    RoundImageView roundImageView = this.f61276a;
                    if (roundImageView != null) {
                        roundImageView.setBytes(responseBody);
                        int gifWidth = this.f61276a.getGifWidth();
                        int gifHeight = this.f61276a.getGifHeight();
                        iDpToPx = C16492i.this.f61250b.getAdLoader() instanceof RecyclerMixAdLoader ? PxUtils.dpToPx(this.f61277b, ((RecyclerMixAdLoader) C16492i.this.f61250b.getAdLoader()).getFixedHeight()) : 0;
                        LogUtil.m71804i("i", "fixedHeight=" + iDpToPx);
                        int i2 = (int) (this.f61278c * 75.0f);
                        if (iDpToPx > 0) {
                            i = (gifWidth * iDpToPx) / gifHeight;
                        } else {
                            i = (gifWidth * i2) / gifHeight;
                            iDpToPx = i2;
                        }
                        ViewGroup.LayoutParams layoutParams = this.f61276a.getLayoutParams();
                        layoutParams.width = i;
                        layoutParams.height = iDpToPx;
                        this.f61276a.setLayoutParams(layoutParams);
                        this.f61276a.startAnimation();
                        C16492i.this.f61249a.mo72070a().f60686D = System.currentTimeMillis();
                    }
                } else {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                    if (bitmapDecodeByteArray == null) {
                        C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载失败");
                        return;
                    }
                    C16492i.this.f61249a.mo72070a().f60686D = System.currentTimeMillis();
                    iDpToPx = C16492i.this.f61250b.getAdLoader() instanceof RecyclerMixAdLoader ? PxUtils.dpToPx(this.f61277b, ((RecyclerMixAdLoader) C16492i.this.f61250b.getAdLoader()).getFixedHeight()) : 0;
                    LogUtil.m71804i("i", "fixedHeight=" + iDpToPx);
                    int i3 = (int) (this.f61278c * 75.0f);
                    if (iDpToPx <= 0) {
                        int width = (bitmapDecodeByteArray.getWidth() * i3) / bitmapDecodeByteArray.getHeight();
                        iDpToPx = i3;
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.f61276a.getLayoutParams();
                    layoutParams2.height = iDpToPx;
                    this.f61276a.setLayoutParams(layoutParams2);
                    this.f61276a.setImageBitmap(bitmapDecodeByteArray);
                    Bitmap bitmapM71880a = C16079f0.m71880a(bitmapDecodeByteArray, 25);
                    if (bitmapM71880a != null) {
                        this.f61279d.setLayoutParams(layoutParams2);
                        this.f61279d.setImageBitmap(bitmapM71880a);
                    }
                }
                C16492i c16492i = C16492i.this;
                if (c16492i.f61255g) {
                    return;
                }
                c16492i.f61255g = true;
                C16492i.m72236c(C16492i.this);
            } catch (Throwable th) {
                th.printStackTrace();
                C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载错误");
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$c */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class c implements InterfaceC16134y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RoundImageView f61281a;

        public c(RoundImageView roundImageView) {
            this.f61281a = roundImageView;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onFailure(@NotNull IOException iOException) {
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
            try {
                if (!httpResponse.isSuccessful()) {
                    C16492i.this.m72240a(httpResponse.getErrorCode(), httpResponse.getErrorDescription());
                    return;
                }
                try {
                    byte[] responseBody = httpResponse.getResponseBody();
                    if (responseBody == null || responseBody.length <= 0) {
                        C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载错误");
                        return;
                    }
                    if (responseBody.length >= C16091j0.m71921a()) {
                        C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载失败");
                        return;
                    }
                    if (C16492i.m72233a(C16492i.this, responseBody)) {
                        RoundImageView roundImageView = this.f61281a;
                        if (roundImageView != null) {
                            roundImageView.setBytes(responseBody);
                            this.f61281a.startAnimation();
                            this.f61281a.getGifHeight();
                        }
                    } else {
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                        if (bitmapDecodeByteArray == null) {
                            C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载错误");
                            return;
                        } else {
                            bitmapDecodeByteArray.getHeight();
                            this.f61281a.setImageBitmap(bitmapDecodeByteArray);
                        }
                    }
                    C16492i c16492i = C16492i.this;
                    if (c16492i.f61255g) {
                        return;
                    }
                    c16492i.f61255g = true;
                    C16492i.m72236c(C16492i.this);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                th.printStackTrace();
                C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载错误");
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$d */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class d implements InterfaceC16134y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RoundImageView f61283a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f61284b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f61285c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ImageView f61286d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RelativeLayout f61287e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ShakeImageView f61288f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ImageView f61289g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ TextView f61290h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f61291i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ViewGroup f61292j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f61293k;

        public d(RoundImageView roundImageView, int i, Context context, ImageView imageView, RelativeLayout relativeLayout, ShakeImageView shakeImageView, ImageView imageView2, TextView textView, TextView textView2, ViewGroup viewGroup, boolean z) {
            this.f61283a = roundImageView;
            this.f61284b = i;
            this.f61285c = context;
            this.f61286d = imageView;
            this.f61287e = relativeLayout;
            this.f61288f = shakeImageView;
            this.f61289g = imageView2;
            this.f61290h = textView;
            this.f61291i = textView2;
            this.f61292j = viewGroup;
            this.f61293k = z;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onFailure(@NotNull IOException iOException) {
            C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载失败");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
            String str;
            try {
                if (!httpResponse.isSuccessful()) {
                    C16492i.this.m72240a(httpResponse.getErrorCode(), httpResponse.getErrorDescription());
                    return;
                }
                byte[] responseBody = httpResponse.getResponseBody();
                if (responseBody == null || responseBody.length <= 0) {
                    C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载错误");
                    return;
                }
                if (responseBody.length >= C16091j0.m71921a()) {
                    C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载失败");
                    return;
                }
                LogUtil.m71801d("i", "showUpDownStyle");
                if (C16492i.m72233a(C16492i.this, responseBody)) {
                    RoundImageView roundImageView = this.f61283a;
                    if (roundImageView != null) {
                        roundImageView.setBytes(responseBody);
                        int gifHeight = (this.f61284b * this.f61283a.getGifHeight()) / this.f61283a.getGifWidth();
                        Integer accept_ad_height = ((RecyclerMixAdLoader) C16492i.this.f61250b.getAdLoader()).getAccept_ad_height();
                        if (accept_ad_height != null && accept_ad_height.intValue() > 0) {
                            gifHeight = accept_ad_height.intValue();
                        }
                        try {
                            if ((this.f61284b * 1.0f) / gifHeight < 1.77d && accept_ad_height != null && accept_ad_height.intValue() == -1) {
                                gifHeight = (int) Math.round(((double) this.f61284b) / 1.77d);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        ViewGroup.LayoutParams layoutParams = this.f61283a.getLayoutParams();
                        layoutParams.width = -1;
                        layoutParams.height = gifHeight;
                        this.f61283a.setLayoutParams(layoutParams);
                        this.f61283a.startAnimation();
                    }
                } else {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                    if (bitmapDecodeByteArray == null) {
                        C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载失败");
                        return;
                    }
                    int height = (this.f61284b * bitmapDecodeByteArray.getHeight()) / bitmapDecodeByteArray.getWidth();
                    Integer accept_ad_height2 = ((RecyclerMixAdLoader) C16492i.this.f61250b.getAdLoader()).getAccept_ad_height();
                    if (accept_ad_height2 != null && accept_ad_height2.intValue() > 0) {
                        height = accept_ad_height2.intValue();
                    }
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f61283a.getLayoutParams();
                    try {
                        if ((this.f61284b * 1.0f) / height < 1.77d && accept_ad_height2 != null && accept_ad_height2.intValue() == -1) {
                            height = (int) Math.round(((double) this.f61284b) / 1.77d);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    layoutParams2.width = -1;
                    layoutParams2.height = height;
                    layoutParams2.addRule(14);
                    this.f61283a.setLayoutParams(layoutParams2);
                    this.f61283a.setImageBitmap(bitmapDecodeByteArray);
                    Bitmap bitmapM71880a = C16079f0.m71880a(bitmapDecodeByteArray, 25);
                    if (bitmapM71880a != null) {
                        this.f61286d.setLayoutParams(layoutParams2);
                        this.f61286d.setImageBitmap(bitmapM71880a);
                    }
                }
                C16492i.this.f61249a.mo72070a().f60686D = System.currentTimeMillis();
                if ((C16492i.this.f61249a.mo72070a().getAct_type() & 4) == 4 || (C16492i.this.f61249a.mo72070a().getAct_type() & 64) == 64) {
                    C16492i.this.m72242a(this.f61285c, this.f61287e, this.f61288f);
                    this.f61289g.setVisibility(0);
                    this.f61290h.setVisibility(0);
                    str = "摇动或点击";
                    TextView textView = this.f61291i;
                    if (textView != null) {
                        textView.setText("摇一摇");
                    }
                } else if (C16084h.m71899e(C16492i.this.f61249a.mo72070a().getAct_type())) {
                    C16492i.this.m72242a(this.f61285c, this.f61287e, this.f61288f);
                    this.f61289g.setVisibility(0);
                    this.f61290h.setVisibility(0);
                    str = "扭动或点击";
                    TextView textView2 = this.f61291i;
                    if (textView2 != null) {
                        textView2.setText("扭一扭");
                    }
                } else {
                    str = "点击";
                    ViewGroup viewGroup = this.f61292j;
                    if (viewGroup != null && !this.f61293k) {
                        viewGroup.setVisibility(0);
                        this.f61289g.setImageResource(C15841R.drawable.ms_ic_right);
                        this.f61289g.setVisibility(0);
                        this.f61290h.setVisibility(0);
                    }
                }
                this.f61290h.setText(str + (C16492i.this.f61249a.mo72070a().getInteractionType() == 1 ? "立即下载" : "查看详情"));
                C16492i c16492i = C16492i.this;
                if (c16492i.f61255g) {
                    return;
                }
                c16492i.f61255g = true;
                C16492i.m72236c(C16492i.this);
            } catch (Throwable th) {
                th.printStackTrace();
                C16492i.this.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载错误");
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$e */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class e extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f61295a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RelativeLayout f61296b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ShakeImageView f61297c;

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$e$a */
        /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
        public class a extends RunnableC16036l {
            public a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                e.this.f61297c.stopAnimation();
                e.this.f61296b.setVisibility(8);
            }
        }

        public e(Context context, RelativeLayout relativeLayout, ShakeImageView shakeImageView) {
            this.f61295a = context;
            this.f61296b = relativeLayout;
            this.f61297c = shakeImageView;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                DisplayMetrics displayMetrics = this.f61295a.getResources().getDisplayMetrics();
                int measuredHeight = C16492i.this.f61251c.getMeasuredHeight();
                if (measuredHeight < displayMetrics.density * 120.0f) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f61296b.getLayoutParams();
                    layoutParams.height = Math.max(measuredHeight - 70, (int) (displayMetrics.density * 70.0f));
                    layoutParams.width = -2;
                    layoutParams.addRule(13);
                    this.f61296b.setLayoutParams(layoutParams);
                }
                this.f61296b.setVisibility(0);
                this.f61297c.startAnimation();
                this.f61296b.postDelayed(new a(), 2000L);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$f */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class f extends ViewOnClickListenerC16039o {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f61300a;

        public f(View view) {
            this.f61300a = view;
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            if (C16492i.this.f61250b.getLoaderListener() != 0) {
                ((InterfaceC15928a) C16492i.this.f61250b.getLoaderListener()).onAdClosed();
            }
            RecylcerAdInteractionListener recylcerAdInteractionListener = C16492i.this.f61252d;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdClosed();
            }
            View view2 = this.f61300a;
            if (view2 != null && view2.getParent() != null && (this.f61300a.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.f61300a.getParent()).removeView(this.f61300a);
            }
            ShakeUtil.getInstance().m72282a(C16492i.this.f61257i);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$g */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class g implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f61302a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Rect f61303b;

        public g(ViewGroup viewGroup, Rect rect) {
            this.f61302a = viewGroup;
            this.f61303b = rect;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!this.f61302a.getGlobalVisibleRect(this.f61303b)) {
                return true;
            }
            if (((long) this.f61303b.height()) * ((long) this.f61303b.width()) >= ((long) this.f61302a.getHeight()) * ((long) this.f61302a.getWidth()) * 0.3d) {
                C16492i.this.f61264p = true;
                C16492i.this.f61249a.mo72070a().setMonitorUrl(C16088i0.m71911a(C16492i.this.f61249a.mo72070a().getMonitorUrl(), this.f61302a, (View) null));
                C16492i c16492i = C16492i.this;
                if (c16492i.f61258j && c16492i.f61249a.getAdPatternType() == 2) {
                    C16492i.m72230a(C16492i.this);
                    C16492i.m72234b(C16492i.this);
                } else {
                    C16492i.m72236c(C16492i.this);
                }
                this.f61302a.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$h */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class h implements FeedAdOverlayManager.OnOverlayTriggerAction {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f61305a;

        public h(ViewGroup viewGroup) {
            this.f61305a = viewGroup;
        }

        @Override // com.meishu.sdk.core.view.FeedAdOverlayManager.OnOverlayTriggerAction
        public void onOverlayAttached() {
            try {
                C16110p1.m71948a(C16492i.this.f61249a.mo72070a().getEventUrl(), 29, 0, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.core.view.FeedAdOverlayManager.OnOverlayTriggerAction
        public void onTrigger(boolean z, boolean z2, float f, float f2, long j, float f3, float f4, int i) {
            RecylcerAdInteractionListener recylcerAdInteractionListener;
            if (C16492i.this.f61249a.mo72070a().f60684B) {
                if (!z2) {
                    try {
                        C16110p1.m71948a(C16492i.this.f61249a.mo72070a().getEventUrl(), 30, 0, null);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                C16088i0.m71908a(C16492i.this.f61249a, this.f61305a);
                if (z) {
                    C16492i c16492i = C16492i.this;
                    c16492i.m72248a(c16492i.f61263o, f, f2, j, f3, f4, i);
                    return;
                }
                try {
                    if (C16492i.this.f61249a.mo72070a().getCbc() == 0 && (recylcerAdInteractionListener = C16492i.this.f61252d) != null) {
                        recylcerAdInteractionListener.onAdClicked();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                C16502s.m72271a(C16492i.this.f61249a, f, f2, j, f3, f4);
                C16492i.this.f61249a.mo72070a().setClkActType(1);
                C16078f.m71862a((InterfaceC16465c) C16492i.this.f61249a, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$i */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class i implements TouchAdContainer.OnWindownEventListener {
        public i() {
        }

        @Override // com.meishu.sdk.core.view.TouchAdContainer.OnWindownEventListener
        public void onAttachedToWindow() {
            ShakeUtil.getInstance().m72284a(C16492i.this.f61257i, true);
        }

        @Override // com.meishu.sdk.core.view.TouchAdContainer.OnWindownEventListener
        public void onDetachedFromWindow() {
            ShakeUtil.getInstance().m72284a(C16492i.this.f61257i, false);
            try {
                C16492i.this.f61265q.getViewTreeObserver().removeOnScrollChangedListener(C16492i.this.f61273y);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.core.view.TouchAdContainer.OnWindownEventListener
        public void onWindowFocusChanged(boolean z) {
            if (z) {
                ShakeUtil.getInstance().m72284a(C16492i.this.f61257i, true);
            } else {
                ShakeUtil.getInstance().m72284a(C16492i.this.f61257i, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$j */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class j implements ViewTreeObserver.OnScrollChangedListener {
        public j() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0040 A[Catch: Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x0025, B:8:0x002b, B:10:0x002e, B:12:0x0032, B:15:0x0040), top: B:20:0x0000 }] */
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onScrollChanged() {
            try {
                FrameLayout frameLayout = C16492i.this.f61265q;
                if (frameLayout != null) {
                    int[] iArr = new int[2];
                    frameLayout.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int i2 = iArr[1];
                    int width = C16492i.this.f61265q.getWidth();
                    int height = C16492i.this.f61265q.getHeight();
                    if (width + i > 0) {
                        C16492i c16492i = C16492i.this;
                        if (i >= c16492i.f61266r || height + i2 <= 0 || i2 >= c16492i.f61267s) {
                            ShakeUtil.getInstance().m72284a(C16492i.this.f61257i, false);
                        } else {
                            ShakeUtil.getInstance().m72284a(C16492i.this.f61257i, true);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$k */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class k implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16503t.a f61309a;

        public k(C16503t.a aVar) {
            this.f61309a = aVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                C16503t.m72275a(C16492i.this.m72255e(), motionEvent, this.f61309a);
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$l */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class l extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TouchAdContainer f61311a;

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$l$a */
        /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
        public class a implements InterfaceC16500q {
            public a() {
            }

            @Override // com.meishu.sdk.platform.p1179ms.recycler.InterfaceC16500q
            /* JADX INFO: renamed from: a */
            public void mo72257a(ViewGroup viewGroup, float f, float f2, long j, float f3, float f4, int i) {
                l lVar = l.this;
                C16492i.this.m72248a(lVar.f61311a, f, f2, j, f3, f4, i);
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$l$b */
        /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
        public class b extends ViewOnTouchListenerC16501r {
            public b(View view, int i) {
                super(view, i);
            }

            @Override // com.meishu.sdk.platform.p1179ms.recycler.ViewOnTouchListenerC16501r
            /* JADX INFO: renamed from: a */
            public void mo72258a(float f, float f2, long j, float f3, float f4, int i) {
                l lVar = l.this;
                C16492i.this.m72248a(lVar.f61311a, f, f2, j, f3, f4, i);
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$l$c */
        /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
        public class c implements View.OnTouchListener {
            public c() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                try {
                    if (motionEvent.getAction() == 0) {
                        C16492i.this.m72253d();
                    } else if (motionEvent.getAction() == 1) {
                        C16492i.this.getClass();
                        float f = C16492i.this.f61262n.getContext().getResources().getDisplayMetrics().density;
                        float f2 = C16503t.f61393d;
                        float fMax = (f2 <= 0.0f || C16503t.f61394e <= 0.0f) ? 0.0f : Math.max(Math.abs(f2 - motionEvent.getRawX()), Math.abs(C16503t.f61394e - motionEvent.getRawY()));
                        if (fMax > C16492i.this.f61261m) {
                            LogUtil.dev("i", "use rawXY");
                        }
                        C16492i.this.f61261m = (int) Math.max(r3.f61261m, fMax);
                        TouchPoint touchPointM72272a = C16503t.m72272a(C16492i.this.m72255e(), motionEvent, f, C16492i.this.f61261m);
                        if (touchPointM72272a == null) {
                            return false;
                        }
                        l lVar = l.this;
                        C16492i c16492i = C16492i.this;
                        int i = c16492i.f61261m;
                        if (i / f > C16492i.f61246C) {
                            float f3 = touchPointM72272a.downX;
                            if (f3 > 0.0f) {
                                float f4 = touchPointM72272a.downY;
                                if (f4 > 0.0f) {
                                    c16492i.m72248a(lVar.f61311a, f3, f4, touchPointM72272a.downTime, touchPointM72272a.upX, touchPointM72272a.upY, i);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return false;
            }
        }

        public l(TouchAdContainer touchAdContainer) {
            this.f61311a = touchAdContainer;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            View view;
            try {
                TouchAdContainer touchAdContainer = this.f61311a;
                if (touchAdContainer != null) {
                    try {
                        view = (View) touchAdContainer.getParent();
                        for (int i = 0; view != null && i < 10; i++) {
                            if ((view instanceof RecyclerView) || (view instanceof ListView) || (view instanceof ScrollView) || (view instanceof NestedScrollView)) {
                                break;
                            }
                            if (!(view.getParent() instanceof View)) {
                                break;
                            }
                            view = (View) view.getParent();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    view = null;
                } else {
                    view = null;
                }
                C16504u c16504u = new C16504u(view);
                if (c16504u.f61398a && !C16115r0.m71976c()) {
                    new C16499p(C16492i.this.f61262n, c16504u.m72276a() ? view : null).m72268a(this.f61311a, C16492i.f61246C, new a());
                    return;
                }
                if (view != null) {
                    view.setOnTouchListener(new c());
                    return;
                }
                try {
                    C16492i.this.f61262n.setOnTouchListener(new b(this.f61311a.getChildAt(0), C16492i.f61246C));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$m */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class m implements ViewTreeObserver.OnScrollChangedListener {
        public m() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C16110p1.m71952a(((RecyclerMixAdLoader) C16492i.this.f61250b.getAdLoader()).getPosId(), C16492i.this.f61249a.mo72070a().getAdp(), C16492i.this.f61249a.mo72070a().getAdg())) {
                    int[] iArr = new int[2];
                    C16492i.this.f61262n.getLocationOnScreen(iArr);
                    if (iArr[1] > 0 && C16503t.f61395f == 0 && C16503t.f61391b > 0.0f && C16503t.f61392c > 0.0f) {
                        try {
                            C16503t.m72274a(C16492i.this.m72255e(), iArr[1]);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        C16492i.this.f61274z = iArr[1];
                    }
                    C16492i c16492i = C16492i.this;
                    if (c16492i.f61247A) {
                        c16492i.f61274z = iArr[1];
                        c16492i.f61247A = false;
                        return;
                    }
                    int i = iArr[1];
                    int iAbs = Math.abs(i - c16492i.f61274z);
                    if (iAbs > 5) {
                        C16492i c16492i2 = C16492i.this;
                        c16492i2.f61261m += iAbs;
                        c16492i2.f61274z = i;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.i$n */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class n implements RecylcerAdInteractionListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f61317a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f61318b;

        public n(Context context, List list) {
            this.f61317a = context;
            this.f61318b = list;
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClicked() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener, com.meishu.sdk.core.loader.InteractionListener
        public void onAdClosed() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener, com.meishu.sdk.core.loader.InteractionListener
        public void onAdExposure() {
            C16492i.this.f61258j = true;
            C16492i c16492i = C16492i.this;
            if (c16492i.f61264p) {
                C16492i.m72230a(c16492i);
                C16492i.m72234b(C16492i.this);
            }
            C16492i c16492i2 = C16492i.this;
            Context context = this.f61317a;
            List<View> list = this.f61318b;
            c16492i2.getClass();
            try {
                InterfaceC16229b interfaceC16229b = c16492i2.f61249a;
                interfaceC16229b.mo72101a(context, c16492i2.f61251c, list, new C16487d(interfaceC16229b, new C16488e(c16492i2)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener
        public void onAdRenderFailed() {
        }
    }

    public C16492i(C16486c c16486c, InterfaceC16229b interfaceC16229b, int i2) {
        this.f61250b = c16486c;
        this.f61249a = interfaceC16229b;
        this.f61272x = i2;
        if (this.f61257i == 0) {
            this.f61257i = ShakeUtil.getInstance().m72289b();
        }
        try {
            AdType adType = AdType.FEED_MIX;
            adType.value();
            C16084h.m71895a();
            this.f61249a.mo72070a().setAct_type(C16084h.m71894a(this.f61249a.mo72070a().getAct_type(), adType.value()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (interfaceC16229b.mo72070a().getPower_index() > 0) {
            f61246C = interfaceC16229b.mo72070a().getPower_index() * 5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void bindAdToView(Context context, ViewGroup viewGroup, List<View> list, RecylcerAdInteractionListener recylcerAdInteractionListener) {
        int i2;
        try {
            C16110p1.m71953b(this.f61249a.mo72070a().getEventUrl());
            this.f61252d = recylcerAdInteractionListener;
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getAccept_ad_width() != null && ((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getAccept_ad_width().intValue() > 0) {
                this.f61253e = (int) (((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getAccept_ad_width().intValue() / displayMetrics.density);
            }
            if (((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getAccept_ad_height() != null && ((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getAccept_ad_height().intValue() > 0) {
                this.f61254f = (int) (((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getAccept_ad_height().intValue() / displayMetrics.density);
            }
            if ((this.f61253e > 0 && r0 * displayMetrics.density < ((double) displayMetrics.widthPixels) * 0.3d) || ((i2 = this.f61254f) > 0 && i2 * displayMetrics.density < ((double) displayMetrics.widthPixels) * 0.3d)) {
                LogUtil.m71802e("i", "container size is too small");
                m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "container size is too small");
                return;
            }
            Rect rect = new Rect();
            Activity activity = context instanceof Activity ? (Activity) context : viewGroup.getContext() instanceof Activity ? (Activity) viewGroup.getContext() : null;
            if (activity != null && !this.f61259k && Build.VERSION.SDK_INT >= 29) {
                this.f61259k = true;
                activity.registerActivityLifecycleCallbacks(new C16494k(this));
            }
            this.f61270v = new WeakReference<>(activity);
            this.f61271w = new WeakReference<>(viewGroup);
            FeedAdOverlayManager.getInstance().updateAdContainer(m72255e(), viewGroup);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(new g(viewGroup, rect));
            viewGroup.removeAllViews();
            View adView = getAdView();
            if (adView == null) {
                return;
            }
            if (adView.getParent() != null && (adView.getParent() instanceof ViewGroup)) {
                ((ViewGroup) adView.getParent()).removeView(adView);
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            TouchAdContainer touchAdContainer = new TouchAdContainer(viewGroup.getContext());
            touchAdContainer.setTouchPositionListener(new TouchPositionListener(this.f61249a));
            touchAdContainer.addView(adView, layoutParams);
            PositionView positionView = new PositionView(viewGroup.getContext());
            positionView.setTag(Integer.valueOf(this.f61257i));
            positionView.setOnWindownEventListener(new i());
            for (int i3 = 0; i3 < touchAdContainer.getChildCount(); i3++) {
                try {
                    View childAt = touchAdContainer.getChildAt(i3);
                    if (childAt instanceof PositionView) {
                        touchAdContainer.removeView(childAt);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            touchAdContainer.addView(positionView, 1, 1);
            viewGroup.addView(touchAdContainer);
            m72241a(activity, touchAdContainer);
            try {
                this.f61249a.mo72070a().getAppendInfo().getHasClicked().m71831a(new C16066b.a() { // from class: com.meishu.sdk.platform.ms.recycler.i$$ExternalSyntheticLambda0
                    @Override // com.meishu.sdk.core.utils.C16066b.a
                    /* JADX INFO: renamed from: a */
                    public final void mo71832a(Object obj, Object obj2) {
                        this.f$0.m72231a((Boolean) obj, (Boolean) obj2);
                    }
                });
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            m72249b(activity, touchAdContainer);
            C16110p1.m71946a(viewGroup, this.f61249a.mo72070a().getPosId(), this.f61249a.mo72070a().getLoadedTime());
            this.f61249a.setInteractionListener(this.f61252d);
        } catch (Throwable th) {
            RecylcerAdInteractionListener recylcerAdInteractionListener2 = this.f61252d;
            if (recylcerAdInteractionListener2 != null) {
                recylcerAdInteractionListener2.onAdRenderFailed();
            }
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void bindMediaView(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, int i2, int i3, RecyclerAdMediaListener recyclerAdMediaListener) {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void bindMediaView(ViewGroup viewGroup, RecyclerAdMediaListener recyclerAdMediaListener) {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void destroy() {
        ShakeUtil.getInstance().m72282a(this.f61257i);
        InterfaceC16229b interfaceC16229b = this.f61249a;
        if (interfaceC16229b != null && interfaceC16229b.getMediaView() != null) {
            ((NormalMediaView) this.f61249a.getMediaView()).m72092d();
        }
        try {
            FrameLayout frameLayout = this.f61265q;
            if (frameLayout != null) {
                frameLayout.getViewTreeObserver().removeOnScrollChangedListener(this.f61273y);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            FeedAdOverlayManager.getInstance().removeOverlay(m72255e());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m72255e() {
        try {
            return this.f61249a.mo72070a().getReq_id() + "_" + this.f61272x;
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getActionText() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public int getAdPatternType() {
        return this.f61249a.getAdPatternType();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x010d A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:2:0x0000, B:4:0x0004, B:8:0x0021, B:10:0x0029, B:16:0x0040, B:19:0x0047, B:21:0x004d, B:23:0x0059, B:31:0x006d, B:33:0x0073, B:34:0x007b, B:36:0x008d, B:38:0x0091, B:40:0x00af, B:42:0x00d9, B:69:0x0165, B:71:0x0169, B:54:0x00f5, B:55:0x0101, B:56:0x010d, B:58:0x0115, B:59:0x0121, B:60:0x012c, B:63:0x0136, B:65:0x013a, B:66:0x0145, B:67:0x0150, B:68:0x015b, B:28:0x0066), top: B:76:0x0000, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015b A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:2:0x0000, B:4:0x0004, B:8:0x0021, B:10:0x0029, B:16:0x0040, B:19:0x0047, B:21:0x004d, B:23:0x0059, B:31:0x006d, B:33:0x0073, B:34:0x007b, B:36:0x008d, B:38:0x0091, B:40:0x00af, B:42:0x00d9, B:69:0x0165, B:71:0x0169, B:54:0x00f5, B:55:0x0101, B:56:0x010d, B:58:0x0115, B:59:0x0121, B:60:0x012c, B:63:0x0136, B:65:0x013a, B:66:0x0145, B:67:0x0150, B:68:0x015b, B:28:0x0066), top: B:76:0x0000, inners: #1 }] */
    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getAdView() {
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            if (this.f61251c == null) {
                Context context = this.f61250b.getContext();
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                int i6 = this.f61249a.mo72070a().f60710x;
                if (i6 < 1 || i6 > 6) {
                    i6 = 1;
                }
                LayoutBean layoutBeanM71837a = C16069c.a.f60135a.m71837a(context);
                if (layoutBeanM71837a == null) {
                    layoutBeanM71837a = (LayoutBean) new Gson().fromJson("{\n    \"dpi\": 160,\n    \"style\": [\n        {\n            \"id\": 1,\n            \"type\": 101,\n            \"container\": {\n                \"padding\": [\n                    0,\n                    10,\n                    0,\n                    10\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"title\": {\n                \"margin\": [\n                    10,\n                    0,\n                    10,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 14,\n                    \"color\": \"000000\",\n                    \"lines\": 1\n                }\n            },\n            \"content\": {\n                \"margin\": [\n                    0,\n                    0,\n                    10,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 12,\n                    \"color\": \"808080\",\n                    \"lines\": 1\n                }\n            },\n            \"creative\": {\n                \"margin\": [\n                    0,\n                    0,\n                    10,\n                    0\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"logo\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    2\n                ]\n            },\n            \"source\": {\n                \"hide\": false,\n                \"margin\": [\n                    1,\n                    0,\n                    0,\n                    4\n                ],\n                \"padding\": [\n                    2,\n                    2,\n                    2,\n                    2\n                ],\n                \"text\": {\n                    \"size\": 12,\n                    \"color\": \"808080\"\n                }\n            },\n            \"icon\": {\n                \"width\": 18,\n                \"margin\": [\n                    4,\n                    0,\n                    0,\n                    0\n                ],\n                \"border\": {\"radius\": [\n                    13,\n                    13,\n                    13,\n                    13\n                ]}\n            },\n            \"button\": {\n                \"margin\": [\n                    0,\n                    0,\n                    10,\n                    0\n                ],\n                \"padding\": [\n                    4,\n                    4,\n                    4,\n                    4\n                ],\n                \"border\": {\n                    \"size\": 1,\n                    \"color\": \"1A73E8\",\n                    \"radius\": [\n                        2,\n                        2,\n                        2,\n                        2\n                    ]\n                },\n                \"background\": {\"color\": null},\n                \"text\": {\n                    \"size\": 12,\n                    \"weight\": 400,\n                    \"color\": \"1A73E8\"\n                }\n            }\n        },\n        {\n            \"id\": 2,\n            \"type\": 201,\n            \"container\": {\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"title\": {\n                \"margin\": [\n                    5,\n                    0,\n                    0,\n                    10\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 14,\n                    \"color\": \"000000\",\n                    \"lines\": 1\n                }\n            },\n            \"content\": {\n                \"margin\": [\n                    3,\n                    0,\n                    0,\n                    10\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 12,\n                    \"color\": \"808080\",\n                    \"lines\": 1\n                }\n            },\n            \"creative\": {\n                \"margin\": [\n                    10,\n                    10,\n                    0,\n                    10\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"logo\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ]\n            },\n            \"source\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    4\n                ],\n                \"padding\": [\n                    2,\n                    2,\n                    2,\n                    2\n                ],\n                \"text\": {\n                    \"size\": 12,\n                    \"color\": \"808080\"\n                }\n            },\n            \"icon\": {\n                \"width\": 18,\n                \"margin\": [\n                    12,\n                    0,\n                    0,\n                    0\n                ],\n                \"border\": {\"radius\": [\n                    8,\n                    8,\n                    8,\n                    8\n                ]}\n            },\n            \"dislike\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    10,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    1,\n                    3,\n                    1,\n                    3\n                ],\n                \"border\": {\n                    \"size\": 0,\n                    \"color\": \"808080\"\n                },\n                \"background\": {\"color\": null},\n                \"text\": {\"size\": 11}\n            },\n            \"button\": {\n                \"margin\": [\n                    0,\n                    0,\n                    10,\n                    0\n                ],\n                \"padding\": [\n                    4,\n                    4,\n                    4,\n                    4\n                ],\n                \"border\": {\n                    \"size\": 1,\n                    \"color\": \"1A73E8\",\n                    \"radius\": [\n                        2,\n                        2,\n                        2,\n                        2\n                    ]\n                },\n                \"background\": {\"color\": null},\n                \"text\": {\n                    \"size\": 12,\n                    \"weight\": 400,\n                    \"color\": \"1A73E8\"\n                }\n            }\n        },\n        {\n            \"id\": 3,\n            \"type\": 301,\n            \"container\": {\n                \"padding\": [\n                    16,\n                    16,\n                    16,\n                    16\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"title\": {\n                \"margin\": [\n                    0,\n                    0,\n                    10,\n                    15\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 15,\n                    \"color\": \"000000\",\n                    \"lines\": 1\n                }\n            },\n            \"content\": {\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    15\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 12,\n                    \"color\": \"808080\",\n                    \"lines\": 1\n                }\n            },\n            \"creative\": {\n                \"width\": 138,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"logo\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ]\n            },\n            \"source\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    2,\n                    2,\n                    2,\n                    2\n                ],\n                \"text\": {\n                    \"size\": 13,\n                    \"color\": \"808080\"\n                }\n            },\n            \"dislike\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"background\": {\"color\": null},\n                \"text\": {\"size\": 10}\n            }\n            ,\n            \"button\": {\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    4,\n                    4,\n                    4,\n                    4\n                ],\n                \"background\": {\"color\": null},\n                \"text\": {\n                    \"size\": 12,\n                    \"weight\": 400,\n                    \"color\": \"1A73E8\"\n                }\n            }\n        },\n        {\n            \"id\": 4,\n            \"type\": 401,\n            \"container\": {\n                \"padding\": [\n                    16,\n                    16,\n                    16,\n                    16\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"title\": {\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 15,\n                    \"color\": \"000000\",\n                    \"lines\": 1\n                }\n            },\n            \"creative\": {\n                \"width\": 138,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"logo\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ]\n            }, \"content\": {\n                \"margin\": [\n                    0,\n                    0,\n                    10,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 12,\n                    \"color\": \"808080\",\n                    \"lines\": 1\n                }\n            },\n            \"source\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"size\": 13,\n                    \"color\": \"808080\"\n                }\n            },\n            \"dislike\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    20,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"background\": {\"color\": null},\n                \"text\": {\"size\": 10}\n            },\n            \"button\": {\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    4,\n                    4,\n                    4,\n                    4\n                ],\n                \"border\": {\n                    \"size\": 1,\n                    \"color\": \"1A73E8\",\n                    \"radius\": [\n                        2,\n                        2,\n                        2,\n                        2\n                    ]\n                },\n                \"background\": {\"color\": null},\n                \"text\": {\n                    \"size\": 12,\n                    \"weight\": 400,\n                    \"color\": \"000000\"\n                }\n            }\n        },\n        {\n            \"id\": 5,\n            \"type\": 501,\n            \"container\": {\n                \"padding\": [\n                    0,\n                    16,\n                    0,\n                    16\n                ],\n                \"border\": {\n                    \"radius\": [\n                        0,\n                        0,\n                        0,\n                        0\n                    ],\n                    \"clip\": false\n                }\n            },\n            \"title\": {\n                \"margin\": [\n                    9,\n                    0,\n                    12,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 15,\n                    \"color\": \"000000\",\n                    \"lines\": 1\n                }\n            },\n            \"content\": {\n                \"margin\": [\n                    0,\n                    0,\n                    10,\n                    0\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"family\": \"monospace\",\n                    \"size\": 12,\n                    \"color\": \"808080\",\n                    \"lines\": 1\n                }\n            },\n            \"source\": {\n                \"hide\": false,\n                \"margin\": [\n                    15,\n                    0,\n                    0,\n                    6\n                ],\n                \"padding\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"text\": {\n                    \"size\": 13,\n                    \"color\": \"808080\"\n                }\n            },\n            \"dislike\": {\n                \"hide\": false,\n                \"margin\": [\n                    14,\n                    0,\n                    0,\n                    0\n                ],\n                \"padding\": [\n                    2,\n                    4,\n                    2,\n                    4\n                ],\n                \"border\": {\n                    \"size\": 0,\n                    \"color\": \"808080\"\n                },\n                \"background\": {\"color\": null},\n                \"text\": {\"size\": 10}\n            },\n            \"creatives\": {\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"childs\": {\n                    \"left\": {\n                        \"margin\": [\n                            0,\n                            2,\n                            0,\n                            0\n                        ],\n                        \"border\": {\n                            \"radius\": [\n                                0,\n                                0,\n                                0,\n                                0\n                            ],\n                            \"clip\": false\n                        }\n                    },\n                    \"center\": {\n                        \"margin\": [\n                            0,\n                            0,\n                            0,\n                            0\n                        ],\n                        \"border\": {\n                            \"radius\": [\n                                0,\n                                0,\n                                0,\n                                0\n                            ],\n                            \"clip\": false\n                        }\n                    },\n                    \"right\": {\n                        \"margin\": [\n                            0,\n                            0,\n                            0,\n                            2\n                        ],\n                        \"border\": {\n                            \"radius\": [\n                                0,\n                                0,\n                                0,\n                                0\n                            ],\n                            \"clip\": false\n                        }\n                    }\n                }\n            },\n            \"logo\": {\n                \"hide\": false,\n                \"margin\": [\n                    0,\n                    0,\n                    0,\n                    10\n                ]\n            },\n            \"icon\": {\n                \"width\": 18,\n                \"margin\": [\n                    12,\n                    0,\n                    0,\n                    0\n                ],\n                \"border\": {\"radius\": [\n                    15,\n                    15,\n                    15,\n                    15\n                ]}\n            },\n            \"button\": {\n                \"margin\": [\n                    8,\n                    0,\n                    8,\n                    0\n                ],\n                \"padding\": [\n                    4,\n                    9,\n                    4,\n                    9\n                ],\n                \"border\": {\n                    \"size\": 1,\n                    \"color\": \"1A73E8\",\n                    \"radius\": [\n                        2,\n                        2,\n                        2,\n                        2\n                    ]\n                },\n                \"background\": {\"color\": null},\n                \"text\": {\n                    \"size\": 13,\n                    \"weight\": 400,\n                    \"color\": \"1A73E8\"\n                }\n            }\n        }\n    ]\n}", LayoutBean.class);
                }
                LayoutBean.StyleBean styleBean = null;
                if (layoutBeanM71837a != null) {
                    try {
                        List<LayoutBean.StyleBean> style = layoutBeanM71837a.getStyle();
                        if (style != null) {
                            for (int i7 = 0; i7 < style.size(); i7++) {
                                if (i6 == style.get(i7).getId()) {
                                    styleBean = style.get(i7);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (i6 == 6 && !C16115r0.m71977d()) {
                    styleBean = new LayoutBean.StyleBean();
                    styleBean.setType(601);
                }
                LayoutBean.StyleBean styleBean2 = styleBean;
                float f2 = displayMetrics.density;
                int[] iArrUserPreRenderPaddings = AdSdk.adConfig().userPreRenderPaddings();
                int i8 = (int) (16.0f * f2);
                if (iArrUserPreRenderPaddings == null || iArrUserPreRenderPaddings.length != 4) {
                    i2 = i8;
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                } else {
                    i5 = (int) (iArrUserPreRenderPaddings[3] * f2);
                    i4 = (int) (iArrUserPreRenderPaddings[2] * f2);
                    i3 = (int) (iArrUserPreRenderPaddings[1] * f2);
                    i2 = (int) (iArrUserPreRenderPaddings[0] * f2);
                }
                LogUtil.m71801d("i", "AdPatternType = " + this.f61249a.getAdPatternType());
                this.f61249a.mo72070a().f60685C = System.currentTimeMillis();
                if (styleBean2 != null) {
                    int type = styleBean2.getType();
                    if (type == 101 || type == 201) {
                        if (this.f61249a.getAdPatternType() == 2) {
                            m72254d(context, styleBean2, i2, i3, i4, i5);
                        } else {
                            m72252c(context, styleBean2, i2, i3, i4, i5);
                        }
                    } else if (type == 301 || type == 401) {
                        m72243a(context, styleBean2, i2, i3, i4, i5);
                    } else if (type == 501) {
                        m72250b(context, styleBean2, i2, i3, i4, i5);
                    } else if (type != 601) {
                    }
                } else {
                    int adPatternType = this.f61249a.getAdPatternType();
                    if (adPatternType == 1) {
                        m72252c(context, styleBean2, i2, i3, i4, i5);
                    } else if (adPatternType != 2) {
                        switch (adPatternType) {
                            case 11:
                                m72243a(context, styleBean2, i2, i3, i4, i5);
                                break;
                            case 13:
                                m72250b(context, styleBean2, i2, i3, i4, i5);
                                break;
                        }
                    } else {
                        m72254d(context, styleBean2, i2, i3, i4, i5);
                    }
                }
                if (this.f61251c != null) {
                    new DownloadView().handleFeedDownloadView(this.f61251c, this.f61249a.mo72070a(), styleBean2);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f61251c);
                    m72244a(context, arrayList);
                }
            }
        } catch (Throwable th) {
            m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "渲染失败");
            th.printStackTrace();
        }
        return this.f61251c;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppIntro() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppIntroUrl() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppName() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public List<MeishuAdInfo.PermissionBean> getAppPermissionList() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppPremissionUrl() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppSize() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppVersion() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getContent() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public MsCustomVideo getCustomVideo() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public ResultBean getData() {
        ResultBean resultBean = new ResultBean();
        try {
            resultBean.setCid(((C16233f) this.f61250b.f61198a).getCid());
            resultBean.setCat(((C16233f) this.f61250b.f61198a).getCat());
            resultBean.setAderId(((C16233f) this.f61250b.f61198a).getAder_id());
            resultBean.setFromId(((C16233f) this.f61250b.f61198a).getFromId());
            resultBean.setDrawing(((C16233f) this.f61250b.f61198a).getDrawing());
            resultBean.setPid(((C16233f) this.f61250b.f61198a).getPosId());
            resultBean.setReqId(((C16233f) this.f61250b.f61198a).getReq_id());
            resultBean.setPrice(((C16233f) this.f61250b.f61198a).getEcpm());
            resultBean.setEcpm(((C16233f) this.f61250b.f61198a).getEcpm() + "");
            resultBean.setS_ext(((C16233f) this.f61250b.f61198a).getS_ext());
            resultBean.setS_code(((C16233f) this.f61250b.f61198a).getS_code());
            resultBean.setAdInfo(C16062a.m71810a((BaseAdSlot) this.f61250b.f61198a));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        resultBean.setSdkName("MS");
        return resultBean;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getDesc() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getDeveloper() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public long getDuration() {
        return this.f61249a.mo72070a().f60711y * 1000;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getFrom() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getFromId() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getFromLogo() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public int getHeight() {
        return this.f61249a.mo72070a().f60688b;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getIconTitle() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getIconUrl() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String[] getImgUrls() {
        return C16062a.m71812a(this.f61249a.mo72070a().getAder_id()) ? this.f61249a.mo72070a().getImageUrls() : new String[0];
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public int getInteractionType() {
        return this.f61249a.getInteractionType();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public View getMediaView() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getPackageName() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getPlatFormEcpm() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getPlatform() {
        return "MS";
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getPrivacyAgreement() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getTitle() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getVideoCover() {
        return "";
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getVideoUrl() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public int getWidth() {
        return this.f61249a.mo72070a().f60687a;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public boolean isAdValid() {
        try {
            int expire_timestamp = ((C16233f) this.f61250b.f61198a).getExpire_timestamp();
            return SystemClock.uptimeMillis() - ((C16233f) this.f61250b.f61198a).getLoadedTime() < (expire_timestamp <= 0 ? 1740000L : (long) (expire_timestamp * 1000));
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void mute() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void pauseVideo() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void replay() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void resumeVideo() {
    }

    @Override // com.meishu.sdk.core.s2s.ISBidding
    public void sendLossNotification(Map map) {
        C16063a0.m71816a(this.f61250b.getContext(), ((C16233f) this.f61250b.f61198a).getLossUrl(), (Map<String, Object>) map);
    }

    @Override // com.meishu.sdk.core.s2s.ISBidding
    public void sendWinNotification(Map map) {
        C16063a0.m71826b(this.f61250b.getContext(), ((C16233f) this.f61250b.f61198a).getWinUrl(), map);
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void setDownloadStatusListener(DownloadStatusListener downloadStatusListener) {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void setExpressMediaListener(ExpressMediaListener expressMediaListener) {
        this.f61256h = expressMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void startVideo() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void stopVideo() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void unmute() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72233a(C16492i c16492i, byte[] bArr) {
        c16492i.getClass();
        try {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 0, bArr2, 0, 4);
            return new BigInteger(1, bArr2).toString(16).startsWith("47494638");
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m72236c(C16492i c16492i) {
        if (!c16492i.f61258j && c16492i.f61255g && c16492i.f61264p) {
            c16492i.f61258j = true;
            if (c16492i.f61250b.f61229c != null && c16492i.f61249a.getAdPatternType() != 2) {
                C16233f c16233fMo72070a = c16492i.f61249a.mo72070a();
                String[] monitorUrl = c16492i.f61249a.mo72070a().getMonitorUrl();
                StringBuilder sb = new StringBuilder();
                sb.append(c16492i.f61249a.mo72070a().f60685C);
                sb.append(".");
                c16492i.f61249a.mo72070a().getClass();
                sb.append(0L);
                sb.append(".");
                sb.append(c16492i.f61249a.mo72070a().f60686D);
                c16233fMo72070a.setMonitorUrl(C16088i0.m71916b(monitorUrl, sb.toString()));
                c16492i.f61250b.f61229c.onADExposure();
                RecylcerAdInteractionListener recylcerAdInteractionListener = c16492i.f61252d;
                if (recylcerAdInteractionListener != null) {
                    recylcerAdInteractionListener.onAdExposure();
                }
                c16492i.f61249a.mo72070a().f60684B = true;
                c16492i.m72251c();
            }
            if (!C16084h.m71897c(c16492i.f61249a.mo72070a().getAct_type()) || c16492i.f61249a.getAdPatternType() == 2) {
                return;
            }
            int iM71896b = C16084h.m71896b(c16492i.f61249a.mo72070a().getAct_type());
            long jCurrentTimeMillis = System.currentTimeMillis();
            ShakeUtil.getInstance().m72286a(c16492i.f61249a.mo72070a().getPosId(), c16492i.f61249a.mo72070a().getLoadedTime(), c16492i.f61249a.mo72070a().getDclk());
            ShakeUtil.getInstance().m72283a(c16492i.f61249a.mo72070a().getPower_index2(), c16492i.f61249a.mo72070a().getPower_index(), iM71896b, c16492i.f61249a.mo72070a().getPower_delay(), c16492i.f61249a.mo72070a().getPower_count(), c16492i.f61257i, c16492i.f61249a.mo72070a().getEcpm(), new C16493j(c16492i, jCurrentTimeMillis));
            ShakeUtil.getInstance().m72287a(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72249b(Activity activity, TouchAdContainer touchAdContainer) {
        if (activity != null) {
            try {
                DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                this.f61266r = displayMetrics.widthPixels;
                this.f61267s = displayMetrics.heightPixels;
                try {
                    if (!C16084h.m71897c(this.f61249a.mo72070a().getAct_type())) {
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (this.f61265q == null) {
                    this.f61265q = new FrameLayout(activity);
                    int height = -1;
                    int width = touchAdContainer.getWidth() <= 0 ? -1 : touchAdContainer.getWidth();
                    if (touchAdContainer.getHeight() > 0) {
                        height = touchAdContainer.getHeight();
                    }
                    this.f61265q.setLayoutParams(new FrameLayout.LayoutParams(width, height));
                    touchAdContainer.addView(this.f61265q);
                }
                this.f61265q.getViewTreeObserver().addOnScrollChangedListener(this.f61273y);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m72253d() {
        C16503t.m72273a();
        this.f61261m = 0;
        this.f61247A = true;
        this.f61274z = 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m72254d(Context context, LayoutBean.StyleBean styleBean, int i2, int i3, int i4, int i5) {
        int i6;
        String str;
        boolean zM71977d = C16115r0.m71977d();
        if (zM71977d) {
            i6 = C15841R.layout.ms_item_pre_render_large_image;
        } else {
            i6 = C15841R.layout.ms_item_pre_render_large_image_v2;
        }
        if (styleBean != null) {
            int type = styleBean.getType();
            if (type != 201) {
                if (type == 601 && !zM71977d) {
                    i6 = C15841R.layout.ms_item_pre_render_large_image_top_v2_601;
                }
            } else if (zM71977d) {
                i6 = C15841R.layout.ms_item_pre_render_large_image_top;
            } else {
                i6 = C15841R.layout.ms_item_pre_render_large_image_top_v2;
            }
        }
        View viewInflate = View.inflate(context, i6, null);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_rootview);
        this.f61251c = relativeLayout;
        relativeLayout.setPadding(i2, i3, i4, i5);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_videocontainer);
        ImageView imageView = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_imagebg);
        TextView textView = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_title);
        TextView textView2 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_content);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_imageview);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_logo);
        TextView textView3 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_fromtext);
        TextView textView4 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_close);
        if (TextUtils.isEmpty(this.f61249a.mo72070a().title)) {
            textView.setVisibility(8);
        } else {
            textView.setText(this.f61249a.mo72070a().title);
        }
        if (TextUtils.isEmpty(this.f61249a.mo72070a().f60689c)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.f61249a.mo72070a().f60689c);
        }
        if (TextUtils.isEmpty(this.f61249a.mo72070a().f60691e)) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(this.f61249a.mo72070a().f60691e);
        }
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_shake_layout);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_shake_image);
        TextView textView5 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_shake_text);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_shakeRoot);
        ShakeImageView shakeImageView = (ShakeImageView) viewInflate.findViewById(C15841R.id.ms_shake_img);
        TextView textView6 = (TextView) viewInflate.findViewById(C15841R.id.ms_shake_text);
        StringBuilder sbM71655a = C15897a.m71655a("clkType=");
        sbM71655a.append(this.f61249a.mo72070a().getAct_type());
        LogUtil.m71801d("i", sbM71655a.toString());
        if (C16084h.m71898d(this.f61249a.mo72070a().getAct_type())) {
            m72242a(context, relativeLayout3, shakeImageView);
            imageView4.setVisibility(0);
            textView5.setVisibility(0);
            if (textView6 != null) {
                textView6.setText("摇一摇");
            }
            str = "摇动或点击";
        } else if (C16084h.m71899e(this.f61249a.mo72070a().getAct_type())) {
            m72242a(context, relativeLayout3, shakeImageView);
            imageView4.setVisibility(0);
            textView5.setVisibility(0);
            if (textView6 != null) {
                textView6.setText("扭一扭");
            }
            str = "扭动或点击";
        } else {
            if (viewGroup != null && !zM71977d) {
                viewGroup.setVisibility(0);
                imageView4.setImageResource(C15841R.drawable.ms_ic_right);
                imageView4.setVisibility(0);
                textView5.setVisibility(0);
            }
            str = "点击";
        }
        textView5.setText(str + (this.f61249a.mo72070a().getInteractionType() == 1 ? "立即下载" : "查看详情"));
        imageView2.setVisibility(8);
        m72245a(imageView3);
        m72246a(textView4, viewInflate);
        try {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i7 = this.f61253e;
            if (i7 > 0) {
                layoutParams.width = (int) (i7 * displayMetrics.density);
            }
            int i8 = this.f61254f;
            if (i8 > 0) {
                layoutParams.height = (int) (i8 * displayMetrics.density);
            }
            imageView.setLayoutParams(layoutParams);
            relativeLayout2.setVisibility(8);
            InterfaceC16229b interfaceC16229b = this.f61249a;
            this.f61250b.getContext();
            interfaceC16229b.mo72102a(relativeLayout2, null, new C16485b((C16233f) this.f61250b.f61198a, new C16491h(this, relativeLayout2)));
            String str2 = this.f61249a.mo72070a().f60693g;
            try {
                if (!TextUtils.isEmpty(str2)) {
                    ExecutorService executorService = C16085h0.f60202a;
                    C16085h0.b.f60206a.m71901a(new C16490g(this, str2, context, imageView, styleBean, relativeLayout2));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!zM71977d && (this.f61249a.getMediaView() instanceof NormalMediaView)) {
                ((NormalMediaView) this.f61249a.getMediaView()).setRadius(6);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (!zM71977d || styleBean == null) {
            return;
        }
        if ((styleBean.getType() == 101 || styleBean.getType() == 201) && styleBean.getCreative() != null) {
            m72247a(styleBean, this.f61251c, textView, textView2, null, textView4, imageView3, textView3, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72230a(C16492i c16492i) {
        c16492i.getClass();
        try {
            if (c16492i.f61268t) {
                return;
            }
            c16492i.f61268t = true;
            try {
                c16492i.f61250b.f61229c.onADExposure();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            RecylcerAdInteractionListener recylcerAdInteractionListener = c16492i.f61252d;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdExposure();
            }
            c16492i.f61249a.mo72070a().f60684B = true;
            c16492i.m72251c();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m72234b(C16492i c16492i) {
        if (C16084h.m71897c(c16492i.f61249a.mo72070a().getAct_type()) && c16492i.f61249a.getAdPatternType() == 2) {
            int iM71896b = C16084h.m71896b(c16492i.f61249a.mo72070a().getAct_type());
            long jCurrentTimeMillis = System.currentTimeMillis();
            ShakeUtil.getInstance().m72286a(c16492i.f61249a.mo72070a().getPosId(), c16492i.f61249a.mo72070a().getLoadedTime(), c16492i.f61249a.mo72070a().getDclk());
            ShakeUtil.getInstance().m72283a(c16492i.f61249a.mo72070a().getPower_index2(), c16492i.f61249a.mo72070a().getPower_index(), iM71896b, c16492i.f61249a.mo72070a().getPower_delay(), c16492i.f61249a.mo72070a().getPower_count(), c16492i.f61257i, c16492i.f61249a.mo72070a().getEcpm(), new C16489f(c16492i, jCurrentTimeMillis));
            ShakeUtil.getInstance().m72287a(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72250b(Context context, LayoutBean.StyleBean styleBean, int i2, int i3, int i4, int i5) {
        int i6;
        String str;
        TextView textView;
        int i7;
        int i8;
        int i9;
        int iIntValue;
        TextView textView2;
        ImageView imageView;
        TextView textView3;
        boolean z;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Context context2 = context;
        this.f61269u = true;
        float f2 = context.getResources().getDisplayMetrics().density;
        if (this.f61249a.getImgUrls() == null || this.f61249a.getImgUrls().length <= 0) {
            return;
        }
        boolean zM71977d = C16115r0.m71977d();
        if (zM71977d) {
            i6 = C15841R.layout.ms_item_pre_render_three_img;
        } else {
            i6 = C15841R.layout.ms_item_pre_render_three_img_v2;
        }
        View viewInflate = View.inflate(context2, i6, null);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_item_pre_render_three_img_container);
        this.f61251c = relativeLayout;
        relativeLayout.setPadding(i2, i3, i4, i5);
        TextView textView4 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_three_img_title);
        TextView textView5 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_three_img_close);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_three_img_logo);
        TextView textView6 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_three_img_fromtext);
        TextView textView7 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_three_img_type);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_three_shake_image);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_shakeRoot);
        ShakeImageView shakeImageView = (ShakeImageView) viewInflate.findViewById(C15841R.id.ms_shake_img);
        TextView textView8 = (TextView) viewInflate.findViewById(C15841R.id.ms_shake_text);
        boolean z2 = false;
        if ((this.f61249a.mo72070a().getAct_type() & 4) != 4 && (this.f61249a.mo72070a().getAct_type() & 64) != 64) {
            if (C16084h.m71899e(this.f61249a.mo72070a().getAct_type())) {
                m72242a(context2, relativeLayout2, shakeImageView);
                imageView3.setVisibility(0);
                if (textView8 != null) {
                    textView8.setText("扭一扭");
                }
                str = "扭动或点击";
            } else {
                if (!zM71977d) {
                    imageView3.setImageResource(C15841R.drawable.ms_ic_right);
                    imageView3.setVisibility(0);
                }
                str = "点击";
            }
        } else {
            m72242a(context2, relativeLayout2, shakeImageView);
            imageView3.setVisibility(0);
            if (textView8 != null) {
                textView8.setText("摇一摇");
            }
            str = "摇动或点击";
        }
        textView7.setText(str + (this.f61249a.getInteractionType() == 1 ? "立即下载" : "查看详情"));
        textView4.setText(this.f61249a.getTitle());
        textView6.setText(this.f61249a.mo72070a().f60691e);
        m72245a(imageView2);
        m72246a(textView5, viewInflate);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C15841R.id.ms_item_pre_render_three_img_containerll);
        int i17 = 0;
        int i18 = 0;
        while (i17 < this.f61249a.getImgUrls().length) {
            String str2 = this.f61249a.getImgUrls()[i17];
            if (TextUtils.isEmpty(str2)) {
                textView3 = textView5;
                imageView = imageView2;
                textView2 = textView6;
                textView = textView7;
                z = z2;
            } else {
                RoundImageView roundImageView = new RoundImageView(context2);
                roundImageView.setAdjustViewBounds(true);
                roundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                roundImageView.setCornerRadius(2);
                if (!zM71977d || styleBean == null || styleBean.getCreatives() == null) {
                    textView = textView7;
                    i7 = 0;
                    i8 = 0;
                    i9 = 0;
                    iIntValue = 6;
                } else {
                    if (i17 != 0 || styleBean.getCreatives().getChilds().getLeft().getMargin().size() < 4) {
                        i10 = 0;
                        i11 = 1;
                        iIntValue = 6;
                        i12 = 0;
                        i13 = 0;
                    } else {
                        LayoutBean.StyleBean.CreativeBean5.ChildsBean.ChildBean left = styleBean.getCreatives().getChilds().getLeft();
                        int iIntValue2 = left.getMargin().get(3).intValue();
                        int iIntValue3 = left.getMargin().get(0).intValue();
                        int iIntValue4 = left.getMargin().get(1).intValue();
                        int iIntValue5 = left.getMargin().get(2).intValue();
                        LayoutBean.StyleBean.BorderBean border = styleBean.getCreatives().getChilds().getLeft().getBorder();
                        if (border == null || !border.getClip() || border.getRadius() == null) {
                            i13 = iIntValue4;
                            i12 = iIntValue5;
                        } else {
                            i13 = iIntValue4;
                            i12 = iIntValue5;
                            if (border.getRadius().size() >= 4) {
                                roundImageView.setCornerTopLeftRadius((int) (border.getRadius().get(0).intValue() * f2));
                                roundImageView.setCornerTopRightRadius((int) (border.getRadius().get(1).intValue() * f2));
                                roundImageView.setCornerBottomRightRadius((int) (border.getRadius().get(2).intValue() * f2));
                                roundImageView.setCornerBottomLeftRadius((int) (border.getRadius().get(3).intValue() * f2));
                            }
                        }
                        i10 = iIntValue3;
                        iIntValue = iIntValue2;
                        i11 = 1;
                    }
                    if (i17 != i11 || styleBean.getCreatives().getChilds().getCenter().getMargin().size() < 4) {
                        i14 = 2;
                        int i19 = i13;
                        i15 = i12;
                        i16 = i19;
                    } else {
                        LayoutBean.StyleBean.CreativeBean5.ChildsBean.ChildBean center = styleBean.getCreatives().getChilds().getCenter();
                        int iIntValue6 = center.getMargin().get(3).intValue();
                        int iIntValue7 = center.getMargin().get(0).intValue();
                        int iIntValue8 = center.getMargin().get(1).intValue();
                        int iIntValue9 = center.getMargin().get(2).intValue();
                        LayoutBean.StyleBean.BorderBean border2 = styleBean.getCreatives().getChilds().getCenter().getBorder();
                        if (border2 == null || !border2.getClip() || border2.getRadius() == null) {
                            i15 = iIntValue9;
                            i16 = iIntValue8;
                        } else {
                            i15 = iIntValue9;
                            i16 = iIntValue8;
                            if (border2.getRadius().size() >= 4) {
                                roundImageView.setCornerTopLeftRadius((int) (border2.getRadius().get(0).intValue() * f2));
                                roundImageView.setCornerTopRightRadius((int) (border2.getRadius().get(1).intValue() * f2));
                                roundImageView.setCornerBottomRightRadius((int) (border2.getRadius().get(2).intValue() * f2));
                                roundImageView.setCornerBottomLeftRadius((int) (border2.getRadius().get(3).intValue() * f2));
                            }
                        }
                        iIntValue = iIntValue6;
                        i10 = iIntValue7;
                        i14 = 2;
                    }
                    if (i17 != i14 || styleBean.getCreatives().getChilds().getRight().getMargin().size() < 4) {
                        i9 = i10;
                    } else {
                        LayoutBean.StyleBean.CreativeBean5.ChildsBean.ChildBean right = styleBean.getCreatives().getChilds().getRight();
                        iIntValue = right.getMargin().get(3).intValue();
                        int iIntValue10 = right.getMargin().get(0).intValue();
                        int iIntValue11 = right.getMargin().get(1).intValue();
                        int iIntValue12 = right.getMargin().get(2).intValue();
                        LayoutBean.StyleBean.BorderBean border3 = styleBean.getCreatives().getChilds().getRight().getBorder();
                        if (border3 == null || !border3.getClip() || border3.getRadius() == null) {
                            i15 = iIntValue12;
                            i16 = iIntValue11;
                        } else {
                            i15 = iIntValue12;
                            i16 = iIntValue11;
                            if (border3.getRadius().size() >= 4) {
                                roundImageView.setCornerTopLeftRadius((int) (border3.getRadius().get(0).intValue() * f2));
                                roundImageView.setCornerTopRightRadius((int) (border3.getRadius().get(1).intValue() * f2));
                                roundImageView.setCornerBottomRightRadius((int) (border3.getRadius().get(2).intValue() * f2));
                                roundImageView.setCornerBottomLeftRadius((int) (border3.getRadius().get(3).intValue() * f2));
                            }
                        }
                        i9 = iIntValue10;
                    }
                    textView = textView7;
                    i8 = i16;
                    i7 = i15;
                }
                textView2 = textView6;
                imageView = imageView2;
                textView3 = textView5;
                z = false;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                int i20 = i18 + 1;
                if (i18 > 0) {
                    layoutParams.setMargins((int) (iIntValue * f2), (int) (i9 * f2), (int) (i8 * f2), (int) (i7 * f2));
                }
                linearLayout.addView(roundImageView, layoutParams);
                C15953a.m71680a(str2, new c(roundImageView), true);
                i18 = i20;
            }
            i17++;
            context2 = context;
            textView7 = textView;
            textView6 = textView2;
            z2 = z;
            imageView2 = imageView;
            textView5 = textView3;
        }
        TextView textView9 = textView5;
        ImageView imageView4 = imageView2;
        TextView textView10 = textView6;
        TextView textView11 = textView7;
        if (zM71977d && styleBean != null && styleBean.getType() == 501) {
            m72247a(styleBean, this.f61251c, textView4, null, null, textView9, imageView4, textView10, textView11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m72231a(Boolean bool, Boolean bool2) {
        m72253d();
        WeakReference<Activity> weakReference = this.f61270v;
        FeedAdOverlayManager.getInstance().onAdClickedIfOverlayExists(m72255e(), ((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getPosId(), weakReference != null ? weakReference.get() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m72252c(Context context, LayoutBean.StyleBean styleBean, int i2, int i3, int i4, int i5) {
        int i6;
        TextView textView;
        TextView textView2;
        ImageView imageView;
        TextView textView3;
        TextView textView4;
        View view;
        C16492i c16492i;
        boolean zM71977d = C16115r0.m71977d();
        if (zM71977d) {
            i6 = C15841R.layout.ms_item_pre_render_large_image;
        } else {
            i6 = C15841R.layout.ms_item_pre_render_large_image_v2;
        }
        if (styleBean != null) {
            int type = styleBean.getType();
            if (type != 201) {
                if (type == 601 && !zM71977d) {
                    i6 = C15841R.layout.ms_item_pre_render_large_image_top_v2_601;
                }
            } else if (zM71977d) {
                i6 = C15841R.layout.ms_item_pre_render_large_image_top;
            } else {
                i6 = C15841R.layout.ms_item_pre_render_large_image_top_v2;
            }
        }
        View viewInflate = View.inflate(context, i6, null);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_rootview);
        this.f61251c = relativeLayout;
        relativeLayout.setPadding(i2, i3, i4, i5);
        TextView textView5 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_title);
        TextView textView6 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_content);
        RoundImageView roundImageView = (RoundImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_imageview);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_imagebg);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_logo);
        TextView textView7 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_fromtext);
        TextView textView8 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_close);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_shake_layout);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_shake_image);
        TextView textView9 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_large_iamge_shake_text);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_shakeRoot);
        ShakeImageView shakeImageView = (ShakeImageView) viewInflate.findViewById(C15841R.id.ms_shake_img);
        TextView textView10 = (TextView) viewInflate.findViewById(C15841R.id.ms_shake_text);
        StringBuilder sbM71655a = C15897a.m71655a("clkType=");
        sbM71655a.append(this.f61249a.mo72070a().getAct_type());
        LogUtil.m71801d("i", sbM71655a.toString());
        if (TextUtils.isEmpty(this.f61249a.mo72070a().title)) {
            textView5.setVisibility(8);
        } else {
            textView5.setText(this.f61249a.mo72070a().title);
        }
        if (TextUtils.isEmpty(this.f61249a.mo72070a().f60689c)) {
            textView6.setVisibility(8);
        } else {
            textView6.setText(this.f61249a.mo72070a().f60689c);
        }
        if (this.f61249a.mo72070a().f60691e == null) {
            textView7.setVisibility(8);
        } else {
            textView7.setText(this.f61249a.mo72070a().f60691e);
        }
        if (this.f61249a.getImgUrls() != null && this.f61249a.getImgUrls().length > 0 && !TextUtils.isEmpty(this.f61249a.getImgUrls()[0])) {
            StringBuilder sbM71655a2 = C15897a.m71655a(" 容器宽度：");
            sbM71655a2.append(((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getAccept_ad_width());
            LogUtil.m71804i("i", sbM71655a2.toString());
            textView = textView8;
            textView2 = textView7;
            imageView = imageView3;
            textView3 = textView6;
            textView4 = textView5;
            view = viewInflate;
            C15953a.m71680a(this.f61249a.getImgUrls()[0], new d(roundImageView, (context.getResources().getDisplayMetrics().widthPixels - i2) - i4, context, imageView2, relativeLayout2, shakeImageView, imageView4, textView9, textView10, viewGroup, zM71977d), true);
            c16492i = this;
        } else {
            textView = textView8;
            textView2 = textView7;
            imageView = imageView3;
            textView3 = textView6;
            textView4 = textView5;
            view = viewInflate;
            c16492i = this;
            c16492i.m72240a(ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "图片加载错误");
        }
        ImageView imageView5 = imageView;
        c16492i.m72245a(imageView5);
        TextView textView11 = textView;
        c16492i.m72246a(textView11, view);
        if (!zM71977d || styleBean == null) {
            return;
        }
        if (styleBean.getType() == 101 || styleBean.getType() == 201) {
            m72247a(styleBean, c16492i.f61251c, textView4, textView3, roundImageView, textView11, imageView5, textView2, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72241a(Activity activity, final TouchAdContainer touchAdContainer) {
        if (activity != null) {
            try {
                try {
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if ((this.f61249a.mo72070a().getAct_type() & 512) != 512) {
                    touchAdContainer.setTouchPositionListener(new TouchPositionListener(this.f61249a));
                    return;
                }
                this.f61263o = touchAdContainer;
                int childCount = touchAdContainer.getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 < childCount) {
                        if (touchAdContainer.getChildAt(i2) == this.f61262n) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        this.f61262n = new FrameLayout(activity);
                        int height = -1;
                        int width = touchAdContainer.getWidth() <= 0 ? -1 : touchAdContainer.getWidth();
                        if (touchAdContainer.getHeight() > 0) {
                            height = touchAdContainer.getHeight();
                        }
                        this.f61262n.setLayoutParams(new FrameLayout.LayoutParams(width, height));
                        touchAdContainer.addView(this.f61262n);
                    }
                }
                this.f61262n.setOnTouchListener(new k(new C16503t.a() { // from class: com.meishu.sdk.platform.ms.recycler.i$$ExternalSyntheticLambda1
                    @Override // com.meishu.sdk.platform.p1179ms.recycler.C16503t.a
                    /* JADX INFO: renamed from: a */
                    public final void mo72256a(float f2, float f3, long j2, float f4, float f5, float f6, int i3) {
                        this.f$0.m72229a(touchAdContainer, f2, f3, j2, f4, f5, f6, i3);
                    }
                }));
                touchAdContainer.post(new l(touchAdContainer));
                touchAdContainer.getViewTreeObserver().addOnScrollChangedListener(this.f61248B);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            th.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m72251c() {
        try {
            WeakReference<Activity> weakReference = this.f61270v;
            Activity activity = weakReference != null ? weakReference.get() : null;
            WeakReference<ViewGroup> weakReference2 = this.f61271w;
            ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
            if (activity != null && viewGroup != null) {
                FeedAdOverlayManager.getInstance().addOverlay(activity, viewGroup, ((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getPosId(), f61246C, this.f61249a.mo72070a(), m72255e(), new h(viewGroup));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m72229a(TouchAdContainer touchAdContainer, float f2, float f3, long j2, float f4, float f5, float f6, int i2) {
        if (i2 / f6 > f61246C) {
            m72248a(touchAdContainer, f2, f3, j2, f4, f5, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m72248a(TouchAdContainer touchAdContainer, float f2, float f3, long j2, float f4, float f5, int i2) {
        RecylcerAdInteractionListener recylcerAdInteractionListener;
        try {
            if (this.f61260l || !this.f61249a.mo72070a().f60684B) {
                return;
            }
            this.f61260l = true;
            try {
                if (this.f61249a.mo72070a().getCbc() == 0 && (recylcerAdInteractionListener = this.f61252d) != null) {
                    recylcerAdInteractionListener.onAdClicked();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C16114r.m71956a().m71963b(((RecyclerMixAdLoader) this.f61250b.getAdLoader()).getPosId() + "_adp", jCurrentTimeMillis);
            C16114r.m71956a().m71963b("adg_time", jCurrentTimeMillis);
            this.f61249a.mo72070a().setClkActType(512);
            this.f61249a.mo72070a().setClkPower(i2);
            C16502s.m72271a(this.f61249a, f2, f3, j2, f4, f5);
            m72253d();
            C16088i0.m71908a(this.f61249a, touchAdContainer);
            C16078f.m71862a((InterfaceC16465c) this.f61249a, false);
            try {
                this.f61262n.getViewTreeObserver().removeOnScrollChangedListener(this.f61248B);
            } catch (Exception unused) {
            }
            try {
                touchAdContainer.removeView(this.f61262n);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72244a(Context context, List<View> list) {
        if (this.f61249a.getAdPatternType() == 2) {
            InterfaceC16229b interfaceC16229b = this.f61249a;
            if (interfaceC16229b instanceof C16231d) {
                C16231d c16231d = (C16231d) interfaceC16229b;
                n nVar = new n(context, list);
                if (c16231d.f60676h.getVideoView() instanceof NormalMediaView) {
                    ((NormalMediaView) c16231d.f60676h.getVideoView()).setOnExposureListener(nVar);
                    return;
                }
                return;
            }
            return;
        }
        try {
            InterfaceC16229b interfaceC16229b2 = this.f61249a;
            interfaceC16229b2.mo72101a(context, this.f61251c, list, new C16487d(interfaceC16229b2, new C16488e(this)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72243a(Context context, LayoutBean.StyleBean styleBean, int i2, int i3, int i4, int i5) {
        int i6;
        TextView textView;
        TextView textView2;
        boolean zM71977d = C16115r0.m71977d();
        this.f61269u = true;
        if (zM71977d) {
            i6 = C15841R.layout.ms_item_pre_render_smallimage;
        } else {
            i6 = C15841R.layout.ms_item_pre_render_smallimage_v2;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f2 = displayMetrics.density;
        if (styleBean != null && styleBean.getType() == 401) {
            if (zM71977d) {
                i6 = C15841R.layout.ms_item_pre_render_smallimage_left;
            } else {
                i6 = C15841R.layout.ms_item_pre_render_smallimage_left_v2;
            }
        }
        View viewInflate = View.inflate(context, i6, null);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_rootView);
        this.f61251c = relativeLayout;
        relativeLayout.setPadding(i2, i3, i4, i5);
        RoundImageView roundImageView = (RoundImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_imageview);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_videoContainer);
        ImageView imageView = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_small_iamge_imagebg);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_logo);
        TextView textView3 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_title);
        TextView textView4 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_content);
        TextView textView5 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_fromtext);
        TextView textView6 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_shake_text);
        TextView textView7 = (TextView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_close);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(C15841R.id.ms_item_pre_render_smallimage_shake_image);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate.findViewById(C15841R.id.ms_shakeRoot);
        ShakeImageView shakeImageView = (ShakeImageView) viewInflate.findViewById(C15841R.id.ms_shake_img);
        TextView textView8 = (TextView) viewInflate.findViewById(C15841R.id.ms_shake_text);
        textView3.setText(this.f61249a.mo72070a().title);
        textView4.setText(this.f61249a.mo72070a().f60689c);
        textView5.setText(this.f61249a.mo72070a().f60691e);
        if (C16084h.m71898d(this.f61249a.mo72070a().getAct_type())) {
            m72242a(context, relativeLayout3, shakeImageView);
            imageView3.setVisibility(0);
            if (textView8 != null) {
                textView8.setText("摇一摇");
            }
        } else if (C16084h.m71899e(this.f61249a.mo72070a().getAct_type())) {
            m72242a(context, relativeLayout3, shakeImageView);
            imageView3.setVisibility(0);
            if (textView8 != null) {
                textView8.setText("扭一扭");
            }
        } else if (!zM71977d) {
            imageView3.setImageResource(C15841R.drawable.ms_ic_right);
            imageView3.setVisibility(0);
        }
        String str = this.f61249a.mo72070a().getInteractionType() == 1 ? "立即下载" : "查看详情";
        if (textView6 != null) {
            textView6.setText(str);
        }
        if (this.f61249a.getAdPatternType() == 2) {
            roundImageView.setVisibility(4);
            relativeLayout2.setVisibility(0);
            try {
                NormalMediaView normalMediaView = (NormalMediaView) this.f61249a.getMediaView();
                if (normalMediaView != null) {
                    normalMediaView.setDisplayMode(1);
                    normalMediaView.setContainerWidth(displayMetrics.density * 100.0f);
                    normalMediaView.setContainerHeight(displayMetrics.density * 75.0f);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            InterfaceC16229b interfaceC16229b = this.f61249a;
            this.f61250b.getContext();
            interfaceC16229b.mo72102a(relativeLayout2, null, new C16485b((C16233f) this.f61250b.f61198a, new a()));
            String str2 = this.f61249a.getImgUrls()[0];
            try {
                if (TextUtils.isEmpty(str2)) {
                    textView = textView7;
                    textView2 = textView4;
                } else {
                    ExecutorService executorService = C16085h0.f60202a;
                    textView = textView7;
                    textView2 = textView4;
                    try {
                        C16085h0.b.f60206a.m71901a(new C16490g(this, str2, context, imageView, styleBean, relativeLayout2));
                    } catch (Throwable th) {
                        th = th;
                        th.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                textView = textView7;
                textView2 = textView4;
            }
        } else {
            textView = textView7;
            textView2 = textView4;
            relativeLayout2.setVisibility(8);
            roundImageView.setVisibility(0);
            C15953a.m71680a(this.f61249a.getImgUrls()[0], new b(roundImageView, context, f2, imageView), true);
        }
        m72245a(imageView2);
        m72246a(textView, viewInflate);
        if (zM71977d && styleBean != null && (styleBean.getType() == 301 || styleBean.getType() == 401)) {
            m72247a(styleBean, this.f61251c, textView3, textView2, roundImageView, textView, imageView2, textView5, null);
        }
        if (zM71977d) {
            return;
        }
        try {
            if (((C16233f) this.f61250b.f61198a).getInteractionType() == 1) {
                return;
            }
            RelativeLayout relativeLayout4 = (RelativeLayout) this.f61251c.findViewById(C15841R.id.ms_item_pre_render_smallimage_app_logo_name);
            ViewGroup viewGroup = (ViewGroup) this.f61251c.findViewById(C15841R.id.ms_item_pre_render_smallimage_logo_layout);
            if (relativeLayout4 != null && viewGroup != null) {
                ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(15);
                relativeLayout4.addView(viewGroup, layoutParams);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72242a(Context context, RelativeLayout relativeLayout, ShakeImageView shakeImageView) {
        if (this.f61269u && !C16115r0.m71977d()) {
            LogUtil.dev("i", "no show shake float view");
        } else {
            this.f61251c.post(new e(context, relativeLayout, shakeImageView));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72240a(int i2, String str) {
        try {
            RecylcerAdInteractionListener recylcerAdInteractionListener = this.f61252d;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdRenderFailed();
            }
            SdkHandler.getInstance().runOnUiThread(new C16111q(this.f61249a.mo72070a().getErrorUrl(), i2, str));
            C16110p1.m71954b(this.f61249a.mo72070a().getEventUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), str);
            C16088i0.m71914b(this.f61249a.mo72070a().getMonitorUrl());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72246a(TextView textView, View view) {
        textView.setOnClickListener(new f(view));
    }

    /* JADX INFO: renamed from: a */
    public final void m72245a(ImageView imageView) {
        if (!TextUtils.isEmpty(this.f61249a.mo72070a().getFromLogo())) {
            new C15950i(imageView).m71668a(this.f61249a.mo72070a().getFromLogo(), false);
        }
        if (AdSdk.adConfig().showLogo()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    public GradientDrawable m72239a(List<Integer> list, int i2, String str) {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(-1);
            if (i2 > 0) {
                gradientDrawable.setStroke(i2, Color.parseColor(str));
            }
            if (list != null && list.size() == 4) {
                gradientDrawable.setCornerRadii(new float[]{list.get(0).intValue(), list.get(0).intValue(), list.get(1).intValue(), list.get(1).intValue(), list.get(2).intValue(), list.get(2).intValue(), list.get(3).intValue(), list.get(3).intValue()});
            }
            return gradientDrawable;
        } catch (Exception unused) {
            return new GradientDrawable();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72247a(LayoutBean.StyleBean styleBean, RelativeLayout relativeLayout, TextView textView, TextView textView2, RoundImageView roundImageView, TextView textView3, ImageView imageView, TextView textView4, TextView textView5) {
        LayoutBean.StyleBean.BorderBean border;
        try {
            float f2 = this.f61250b.getContext().getResources().getDisplayMetrics().density;
            if (styleBean.getContainer() != null && relativeLayout != null) {
                List<Integer> padding = styleBean.getContainer().getPadding();
                if (padding != null && padding.size() >= 4) {
                    relativeLayout.setPadding((int) (padding.get(3).intValue() * f2), (int) (padding.get(0).intValue() * f2), (int) (padding.get(1).intValue() * f2), (int) (padding.get(2).intValue() * f2));
                }
                LayoutBean.StyleBean.BorderBean border2 = styleBean.getContainer().getBorder();
                if (border2 != null && border2.getClip() && border2.getRadius() != null && border2.getRadius().size() >= 4) {
                    relativeLayout.setBackground(m72239a(border2.getRadius(), 0, ""));
                }
            }
            if (styleBean.getTitle() != null && textView != null) {
                if (styleBean.getTitle().getMargin() != null && styleBean.getTitle().getMargin().size() >= 4) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                    marginLayoutParams.topMargin = (int) (styleBean.getTitle().getMargin().get(0).intValue() * f2);
                    marginLayoutParams.rightMargin = (int) (styleBean.getTitle().getMargin().get(1).intValue() * f2);
                    marginLayoutParams.bottomMargin = (int) (styleBean.getTitle().getMargin().get(2).intValue() * f2);
                    marginLayoutParams.leftMargin = (int) (styleBean.getTitle().getMargin().get(3).intValue() * f2);
                    textView.setLayoutParams(marginLayoutParams);
                }
                if (styleBean.getTitle().getPadding() != null && styleBean.getTitle().getPadding().size() >= 4) {
                    textView.setPadding((int) (styleBean.getTitle().getPadding().get(3).intValue() * f2), (int) (styleBean.getTitle().getPadding().get(0).intValue() * f2), (int) (styleBean.getTitle().getPadding().get(1).intValue() * f2), (int) (styleBean.getTitle().getPadding().get(2).intValue() * f2));
                }
                if (styleBean.getTitle().getText() != null) {
                    if (!TextUtils.isEmpty(styleBean.getTitle().getText().getColor())) {
                        textView.setTextColor(Color.parseColor("#" + styleBean.getTitle().getText().getColor()));
                    }
                    if (styleBean.getTitle().getText().getSize() > 0) {
                        textView.setTextSize(styleBean.getTitle().getText().getSize());
                    }
                    if (styleBean.getTitle().getText().getLines() == 0) {
                        textView.setMaxLines(20);
                    } else {
                        textView.setMaxLines(styleBean.getTitle().getText().getLines());
                    }
                }
            }
            if (styleBean.getContent() != null && textView2 != null) {
                if (styleBean.getContent().getMargin() != null && styleBean.getContent().getMargin().size() >= 4) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView2.getLayoutParams();
                    marginLayoutParams2.topMargin = (int) (styleBean.getContent().getMargin().get(0).intValue() * f2);
                    marginLayoutParams2.rightMargin = (int) (styleBean.getContent().getMargin().get(1).intValue() * f2);
                    marginLayoutParams2.bottomMargin = (int) (styleBean.getContent().getMargin().get(2).intValue() * f2);
                    marginLayoutParams2.leftMargin = (int) (styleBean.getContent().getMargin().get(3).intValue() * f2);
                    textView2.setLayoutParams(marginLayoutParams2);
                }
                if (styleBean.getContent().getPadding() != null && styleBean.getContent().getPadding().size() >= 4) {
                    textView2.setPadding((int) (styleBean.getContent().getPadding().get(3).intValue() * f2), (int) (styleBean.getContent().getPadding().get(0).intValue() * f2), (int) (styleBean.getContent().getPadding().get(1).intValue() * f2), (int) (styleBean.getContent().getPadding().get(2).intValue() * f2));
                }
                if (styleBean.getContent().getText() != null) {
                    if (!TextUtils.isEmpty(styleBean.getContent().getText().getColor())) {
                        textView2.setTextColor(Color.parseColor("#" + styleBean.getContent().getText().getColor()));
                    }
                    if (styleBean.getContent().getText().getSize() > 0) {
                        textView2.setTextSize(styleBean.getContent().getText().getSize());
                    }
                    if (styleBean.getContent().getText().getLines() == 0) {
                        textView.setMaxLines(20);
                    } else {
                        textView.setMaxLines(styleBean.getContent().getText().getLines());
                    }
                }
            }
            if (styleBean.getCreative() != null && roundImageView != null) {
                LayoutBean.StyleBean.BorderBean border3 = styleBean.getCreative().getBorder();
                if (border3 != null && border3.getClip() && border3.getRadius() != null && border3.getRadius().size() >= 4) {
                    roundImageView.setCornerTopLeftRadius((int) (border3.getRadius().get(0).intValue() * f2));
                    roundImageView.setCornerTopRightRadius((int) (border3.getRadius().get(1).intValue() * f2));
                    roundImageView.setCornerBottomRightRadius((int) (border3.getRadius().get(2).intValue() * f2));
                    roundImageView.setCornerBottomLeftRadius((int) (border3.getRadius().get(3).intValue() * f2));
                }
                if (styleBean.getCreative().getMargin() != null && styleBean.getCreative().getMargin().size() >= 4) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) roundImageView.getLayoutParams();
                    marginLayoutParams3.topMargin = (int) (styleBean.getCreative().getMargin().get(0).intValue() * f2);
                    marginLayoutParams3.rightMargin = (int) (styleBean.getCreative().getMargin().get(1).intValue() * f2);
                    marginLayoutParams3.bottomMargin = (int) (styleBean.getCreative().getMargin().get(2).intValue() * f2);
                    marginLayoutParams3.leftMargin = (int) (styleBean.getCreative().getMargin().get(3).intValue() * f2);
                    roundImageView.setLayoutParams(marginLayoutParams3);
                }
            }
            if (styleBean.getDislike() != null) {
                if (styleBean.getDislike().isHide()) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setVisibility(0);
                }
                if (styleBean.getDislike().getText() != null) {
                    LayoutBean.StyleBean.TextBean text = styleBean.getDislike().getText();
                    if (text.getSize() > 0) {
                        textView3.setTextSize(text.getSize());
                    }
                    if (!TextUtils.isEmpty(text.getColor())) {
                        textView3.setTextColor(Color.parseColor("#" + text.getColor()));
                    }
                    if (text.getLines() > 0) {
                        textView3.setMaxLines(text.getLines());
                    }
                }
                if (styleBean.getDislike().getMargin() != null && styleBean.getDislike().getMargin().size() >= 4) {
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) textView3.getLayoutParams();
                    marginLayoutParams4.topMargin = (int) (styleBean.getDislike().getMargin().get(0).intValue() * f2);
                    marginLayoutParams4.rightMargin = (int) (styleBean.getDislike().getMargin().get(1).intValue() * f2);
                    marginLayoutParams4.bottomMargin = (int) (styleBean.getDislike().getMargin().get(2).intValue() * f2);
                    marginLayoutParams4.leftMargin = (int) (styleBean.getDislike().getMargin().get(3).intValue() * f2);
                    textView3.setLayoutParams(marginLayoutParams4);
                }
                List<Integer> padding2 = styleBean.getDislike().getPadding();
                if (padding2 != null && padding2.size() >= 4) {
                    textView3.setPadding((int) (padding2.get(3).intValue() * f2), (int) (padding2.get(0).intValue() * f2), (int) (padding2.get(1).intValue() * f2), (int) (padding2.get(2).intValue() * f2));
                }
                LayoutBean.StyleBean.BorderBean border4 = styleBean.getDislike().getBorder();
                if (border4 != null) {
                    textView3.setBackground(m72239a(border4.getRadius(), styleBean.getDislike().getBorder().getSize(), "#" + styleBean.getDislike().getBorder().getColor()));
                }
            }
            if (styleBean.getLogo() != null) {
                if (styleBean.getLogo().isHide()) {
                    imageView.setVisibility(8);
                } else if (AdSdk.adConfig().showLogo()) {
                    imageView.setVisibility(0);
                }
                if (styleBean.getLogo().getMargin() != null && styleBean.getLogo().getMargin().size() >= 4) {
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                    marginLayoutParams5.topMargin = (int) (styleBean.getLogo().getMargin().get(0).intValue() * f2);
                    marginLayoutParams5.rightMargin = (int) (styleBean.getLogo().getMargin().get(1).intValue() * f2);
                    marginLayoutParams5.bottomMargin = (int) (styleBean.getLogo().getMargin().get(2).intValue() * f2);
                    marginLayoutParams5.leftMargin = (int) (styleBean.getLogo().getMargin().get(3).intValue() * f2);
                    imageView.setLayoutParams(marginLayoutParams5);
                }
            }
            if (styleBean.getSource() != null && textView4 != null) {
                if (styleBean.getSource().isHide()) {
                    textView4.setVisibility(8);
                } else {
                    textView4.setVisibility(0);
                }
                if (styleBean.getSource().getMargin() != null && styleBean.getSource().getMargin().size() >= 4) {
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) textView4.getLayoutParams();
                    marginLayoutParams6.topMargin = (int) (styleBean.getSource().getMargin().get(0).intValue() * f2);
                    marginLayoutParams6.rightMargin = (int) (styleBean.getSource().getMargin().get(1).intValue() * f2);
                    marginLayoutParams6.bottomMargin = (int) (styleBean.getSource().getMargin().get(2).intValue() * f2);
                    marginLayoutParams6.leftMargin = (int) (styleBean.getSource().getMargin().get(3).intValue() * f2);
                    textView4.setLayoutParams(marginLayoutParams6);
                }
                List<Integer> padding3 = styleBean.getSource().getPadding();
                if (padding3 != null && padding3.size() >= 4) {
                    textView4.setPadding((int) (padding3.get(3).intValue() * f2), (int) (padding3.get(0).intValue() * f2), (int) (padding3.get(1).intValue() * f2), (int) (padding3.get(2).intValue() * f2));
                }
                if (styleBean.getSource().getText() != null) {
                    LayoutBean.StyleBean.TextBean text2 = styleBean.getSource().getText();
                    if (text2.getSize() > 0) {
                        textView4.setTextSize(text2.getSize());
                    }
                    if (!TextUtils.isEmpty(text2.getColor())) {
                        textView4.setTextColor(Color.parseColor("#" + text2.getColor()));
                    }
                }
            }
            if (styleBean.getButton() == null || textView5 == null) {
                return;
            }
            if (styleBean.getButton().getMargin() != null && styleBean.getButton().getMargin().size() >= 4) {
                ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) textView5.getLayoutParams();
                marginLayoutParams7.topMargin = (int) (styleBean.getButton().getMargin().get(0).intValue() * f2);
                marginLayoutParams7.rightMargin = (int) (styleBean.getButton().getMargin().get(1).intValue() * f2);
                marginLayoutParams7.bottomMargin = (int) (styleBean.getButton().getMargin().get(2).intValue() * f2);
                marginLayoutParams7.leftMargin = (int) (styleBean.getButton().getMargin().get(3).intValue() * f2);
                textView5.setLayoutParams(marginLayoutParams7);
            }
            List<Integer> padding4 = styleBean.getButton().getPadding();
            if (padding4 != null && padding4.size() >= 4) {
                textView5.setPadding((int) (padding4.get(3).intValue() * f2), (int) (padding4.get(0).intValue() * f2), (int) (padding4.get(1).intValue() * f2), (int) (padding4.get(2).intValue() * f2));
            }
            if (styleBean.getButton().getText() != null) {
                LayoutBean.StyleBean.TextBean text3 = styleBean.getButton().getText();
                if (text3.getSize() > 0) {
                    textView5.setTextSize(text3.getSize());
                }
                if (!TextUtils.isEmpty(text3.getColor())) {
                    textView5.setTextColor(Color.parseColor("#" + text3.getColor()));
                }
            }
            if (styleBean.getButton().getBorder() == null || (border = styleBean.getButton().getBorder()) == null || border.getRadius() == null || border.getRadius().size() < 4) {
                return;
            }
            textView5.setBackground(m72239a(border.getRadius(), styleBean.getButton().getBorder().getSize(), "#" + styleBean.getButton().getBorder().getColor()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
