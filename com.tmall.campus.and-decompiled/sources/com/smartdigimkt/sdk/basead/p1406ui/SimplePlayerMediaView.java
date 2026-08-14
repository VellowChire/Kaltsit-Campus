package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1330g2.AbstractC17949c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.C18658k5;
import com.smartdigimkt.p1396r1.C18666l5;
import com.smartdigimkt.p1396r1.C18682n5;
import com.smartdigimkt.p1396r1.InterfaceC18576a3;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18642i5;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18650j5;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18674m5;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1439y1.InterfaceC19220c;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class SimplePlayerMediaView extends FrameLayout implements InterfaceC18576a3 {

    /* JADX INFO: renamed from: a */
    public final String f69429a;

    /* JADX INFO: renamed from: b */
    public C19221d f69430b;

    /* JADX INFO: renamed from: c */
    public WebProgressBarView f69431c;

    /* JADX INFO: renamed from: d */
    public MuteImageView f69432d;

    /* JADX INFO: renamed from: e */
    public long f69433e;

    /* JADX INFO: renamed from: f */
    public SDMNativeAdMediaViewListener f69434f;

    /* JADX INFO: renamed from: g */
    public C19175c f69435g;

    /* JADX INFO: renamed from: h */
    public C19178f f69436h;

    /* JADX INFO: renamed from: i */
    public ImageView f69437i;

    /* JADX INFO: renamed from: j */
    public ImageView f69438j;

    /* JADX INFO: renamed from: k */
    public ImageView f69439k;

    /* JADX INFO: renamed from: l */
    public ImageView f69440l;

    /* JADX INFO: renamed from: m */
    public View f69441m;

    /* JADX INFO: renamed from: n */
    public View.OnClickListener f69442n;

    /* JADX INFO: renamed from: o */
    public boolean f69443o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f69444p;

    /* JADX INFO: renamed from: q */
    public String f69445q;

    /* JADX INFO: renamed from: r */
    public boolean f69446r;

    /* JADX INFO: renamed from: s */
    public boolean f69447s;

    /* JADX INFO: renamed from: t */
    public int f69448t;

    /* JADX INFO: renamed from: u */
    public boolean f69449u;

    /* JADX INFO: renamed from: v */
    public C18491c f69450v;

    /* JADX INFO: renamed from: w */
    public int f69451w;

    public SimplePlayerMediaView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void mo77802a() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_simple_player_media_ad_view", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
    }

    /* JADX INFO: renamed from: b */
    public final void m77803b() {
        if (this.f69435g == null) {
            int i = this.f69451w;
            getContext();
            this.f69435g = new C19175c(i, this.f69448t);
        }
        if (this.f69443o || this.f69444p.get()) {
            return;
        }
        this.f69444p.set(true);
        this.f69435g.m78108a(this, new C18682n5(this));
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void destroyPlayerView(int i) {
        BasePlayerView basePlayerView;
        C19221d c19221d = this.f69430b;
        if (c19221d == null || (basePlayerView = c19221d.f70819h) == null) {
            return;
        }
        basePlayerView.release(i);
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public long getVideoCurrentPosition() {
        C19221d c19221d = this.f69430b;
        if (c19221d != null) {
            return c19221d.m78198a();
        }
        return 0L;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void initPlayerView(AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC19220c interfaceC19220c, C18491c c18491c) {
        AbstractC18075d abstractC18075d;
        mo77802a();
        if (abstractC18074c != null && (abstractC18075d = abstractC18074c.f66791w) != null) {
            this.f69451w = abstractC18075d.m77098a();
        }
        this.f69436h = new C19178f(this.f69451w);
        this.f69450v = c18491c;
        this.f69431c = (WebProgressBarView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_progress_bar_id", "id"));
        this.f69437i = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_resume_img_id", "id"));
        this.f69439k = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_cover_img_id", "id"));
        this.f69440l = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_cover_icon_id", "id"));
        ImageView imageView = this.f69437i;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC18642i5(this));
        }
        ImageView imageView2 = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_replay_img_id", "id"));
        this.f69438j = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ViewOnClickListenerC18650j5(this));
        }
        int i = c18016a.f66605r.f66849S;
        if (i <= 0) {
            i = 100;
        }
        this.f69448t = i;
        this.f69441m = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_fail_id", "id"));
        C19221d c19221d = new C19221d(this, c18016a, abstractC18074c, AbstractC19244h.m78310y(getContext()));
        this.f69430b = c19221d;
        BasePlayerView basePlayerView = c19221d.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setNeedInterruptRelease(true);
        }
        C19221d c19221d2 = this.f69430b;
        c19221d2.f70821j = interfaceC19220c;
        c19221d2.f70820i = new C18658k5(this, c18016a, abstractC18074c);
        if (!TextUtils.isEmpty(abstractC18074c.f66774f) && this.f69439k != null) {
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, abstractC18074c.f66774f), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C18666l5(this, abstractC18074c));
        }
        setAutoPlay(this.f69445q);
        MuteImageView muteImageView = (MuteImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_btn_mute_id", "id"));
        this.f69432d = muteImageView;
        if (muteImageView != null) {
            muteImageView.setMute(this.f69446r);
            this.f69432d.setOnClickListener(new ViewOnClickListenerC18674m5(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C19221d c19221d = this.f69430b;
        if (c19221d != null && !this.f69447s) {
            this.f69447s = true;
            c19221d.m78201a(this.f69446r, null, this.f69450v);
        }
        m77803b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C19175c c19175c = this.f69435g;
        if (c19175c != null) {
            c19175c.m78107a();
            this.f69435g = null;
        }
        this.f69444p.set(false);
        C19221d c19221d = this.f69430b;
        if (c19221d != null) {
            c19221d.m78203b(4);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void pauseVideo() {
        C19221d c19221d = this.f69430b;
        if (c19221d != null) {
            c19221d.m78203b(3);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void resumeVideo() {
        C19221d c19221d = this.f69430b;
        if (c19221d != null) {
            if (this.f69443o || !this.f69436h.m78110a(this, c19221d.f70819h, 50, 0)) {
                m77803b();
            } else {
                this.f69430b.m78205c();
            }
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setATImproveClickViewController(AbstractC17949c abstractC17949c) {
        C19221d c19221d = this.f69430b;
        if (c19221d != null) {
            c19221d.f70818g = abstractC17949c;
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setAutoPlay(String str) {
        BasePlayerView basePlayerView;
        NetworkInfo activeNetworkInfo;
        this.f69445q = str;
        str.getClass();
        if (str.equals("1")) {
            return;
        }
        if (str.equals("2")) {
            Context context = getContext();
            char[] cArr = AbstractC19247k.f70998a;
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                    if (activeNetworkInfo.getType() == 1) {
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        this.f69443o = true;
        C19221d c19221d = this.f69430b;
        if (c19221d != null && (basePlayerView = c19221d.f70819h) != null && basePlayerView.isPlaying()) {
            this.f69430b.m78203b(1);
        }
        ImageView imageView = this.f69437i;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setIsMuted(boolean z) {
        this.f69446r = z;
        MuteImageView muteImageView = this.f69432d;
        if (muteImageView != null) {
            muteImageView.setMute(z);
        }
        C19221d c19221d = this.f69430b;
        if (c19221d != null) {
            c19221d.m78204b(z);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setPlayerOnClickListener(View.OnClickListener onClickListener) {
        this.f69442n = onClickListener;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setVideoListener(SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        this.f69434f = sDMNativeAdMediaViewListener;
    }

    public void setmIsPureMode(boolean z) {
        this.f69449u = z;
    }

    public SimplePlayerMediaView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimplePlayerMediaView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69429a = getClass().getSimpleName();
        this.f69443o = false;
        this.f69444p = new AtomicBoolean(false);
        this.f69445q = "1";
        this.f69446r = true;
        this.f69447s = false;
        this.f69448t = 0;
        this.f69449u = false;
        this.f69451w = 1;
    }
}
