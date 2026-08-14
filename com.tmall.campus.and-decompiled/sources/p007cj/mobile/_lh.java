package p007cj.mobile;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.activity.PtgBaseVideoActivity;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;
import p007cj.mobile.p012fw.widget.web.AdTemplateWebView;

/* JADX INFO: loaded from: classes.dex */
public final class _lh extends FrameLayout {

    /* JADX INFO: renamed from: _a */
    public NiceVideoPlayer f1778_a;

    /* JADX INFO: renamed from: _b */
    public _kw f1779_b;

    /* JADX INFO: renamed from: _c */
    public AdTemplateWebView f1780_c;

    /* JADX INFO: renamed from: _d */
    public ImageView f1781_d;

    /* JADX INFO: renamed from: _e */
    public C1638_b f1782_e;

    /* JADX INFO: renamed from: _f */
    public InterfaceC1639_c f1783_f;

    /* JADX INFO: renamed from: _g */
    public EnumC1442_3 f1784_g;

    /* JADX INFO: renamed from: _h */
    public boolean f1785_h;

    /* JADX INFO: renamed from: cj.mobile._lh$_a */
    public class C1637_a implements _lj {
        public C1637_a() {
        }

        @Override // p007cj.mobile._lj
        /* JADX INFO: renamed from: _a */
        public final void mo870_a(Bitmap bitmap) {
            _lh _lhVar = _lh.this;
            if (_lhVar.f1785_h) {
                return;
            }
            if (bitmap != null) {
                _lhVar.f1781_d.setImageBitmap(bitmap);
                _lh.this.f1781_d.setVisibility(0);
                Logger.m1203d("RewardVideoWeb", "封面加载成功");
                InterfaceC1639_c interfaceC1639_c = _lh.this.f1783_f;
                if (interfaceC1639_c != null) {
                    _mm.m961_b(_mm.this);
                    return;
                }
                return;
            }
            Logger.m1206e("RewardVideoWeb", "封面加载失败: bitmap is null");
            InterfaceC1639_c interfaceC1639_c2 = _lh.this.f1783_f;
            if (interfaceC1639_c2 != null) {
                _mm _mmVar = _mm.this;
                _mmVar.f1966_A = true;
                ProgressBar progressBar = _mmVar.f1984_o;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                _mmVar.m965_e();
                _m1.m922_a().m925_a(_mmVar.f1974_e, PtgErrorCode.SDK_RESOURCE_ERROR, "封面加载失败: bitmap is null");
                PtgBaseVideoActivity ptgBaseVideoActivity = _mmVar.f1982_m.get();
                WeakReference<Toast> weakReference = _of.f2253_a;
                Context applicationContext = ptgBaseVideoActivity.getApplicationContext();
                Toast toast = _of.f2253_a.get();
                if (toast != null) {
                    toast.cancel();
                }
                Toast toastMakeText = Toast.makeText(applicationContext, "领取奖励成功", 1);
                toastMakeText.show();
                _of.f2253_a = new WeakReference<>(toastMakeText);
                if (_mmVar.f1982_m.get() != null) {
                    _mmVar.f1982_m.get().mo1239_a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._lh$_b */
    public static class C1638_b {

        /* JADX INFO: renamed from: _a */
        public int f1787_a = 0;

        /* JADX INFO: renamed from: _b */
        public int f1788_b = 0;

        /* JADX INFO: renamed from: _c */
        public int f1789_c = 0;

        /* JADX INFO: renamed from: _d */
        public String f1790_d = "";

        /* JADX INFO: renamed from: _e */
        public boolean f1791_e;
    }

    /* JADX INFO: renamed from: cj.mobile._lh$_c */
    public interface InterfaceC1639_c {
    }

    public _lh(Context context, C1638_b c1638_b) {
        super(context);
        this.f1784_g = EnumC1442_3.VIDEO;
        this.f1785_h = false;
        this.f1782_e = c1638_b;
        m887_a(context);
    }

    /* JADX INFO: renamed from: _a */
    public final void m886_a() {
        removeAllViews();
        if (this.f1784_g == EnumC1442_3.VIDEO) {
            if (this.f1778_a != null) {
                addView(this.f1778_a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f1781_d != null) {
                addView(this.f1781_d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        if (this.f1780_c != null) {
            addView(this.f1780_c, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m887_a(Context context) {
        if (this.f1782_e.f1791_e) {
            NiceVideoPlayer niceVideoPlayer = new NiceVideoPlayer(context);
            this.f1778_a = niceVideoPlayer;
            C1638_b c1638_b = this.f1782_e;
            int i = c1638_b.f1787_a;
            int i2 = c1638_b.f1788_b;
            int i3 = c1638_b.f1789_c;
            niceVideoPlayer.f2818_u = i;
            niceVideoPlayer.f2819_v = i2;
            niceVideoPlayer.f2820_w = i3;
            _kw _kwVar = new _kw(context);
            this.f1779_b = _kwVar;
            this.f1778_a.setController(_kwVar);
            String strM604_a = _i2.m773_a(PtgAdSdk.getContext()).m604_a(this.f1782_e.f1790_d, true);
            this.f1779_b.setVisibility(8);
            this.f1779_b.setUrl(strM604_a);
            this.f1778_a.setOnPreparedListener(new _lb(this));
            this.f1778_a.setOnCompletionListener(new _lc(this));
            this.f1778_a.setOnErrorListener(new _ld(this));
            this.f1779_b.setProgressListener(new _le(this));
            this.f1779_b.setPlayStateChanged(new _lf(this));
            ImageView imageView = new ImageView(context);
            this.f1781_d = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        AdTemplateWebView adTemplateWebView = new AdTemplateWebView(context);
        this.f1780_c = adTemplateWebView;
        adTemplateWebView.setBackgroundColor(0);
        this.f1780_c.setWebViewBridgeListener(new _lg(this));
    }

    /* JADX INFO: renamed from: _b */
    public final void m889_b(String str) {
        setAdType(EnumC1442_3.IMAGE);
        m886_a();
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f1780_c.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
    }

    public EnumC1442_3 getAdType() {
        return this.f1784_g;
    }

    public _kw getController() {
        return this.f1779_b;
    }

    public ImageView getCoverImageView() {
        return this.f1781_d;
    }

    public long getCurrentPosition() {
        return this.f1778_a.getCurrentPosition();
    }

    public long getDuration() {
        return this.f1778_a.getDuration();
    }

    public NiceVideoPlayer getVideoPlayer() {
        return this.f1778_a;
    }

    public AdTemplateWebView getWebView() {
        return this.f1780_c;
    }

    public void setAdType(EnumC1442_3 enumC1442_3) {
        NiceVideoPlayer niceVideoPlayer;
        this.f1784_g = enumC1442_3;
        if (enumC1442_3 != EnumC1442_3.IMAGE || (niceVideoPlayer = this.f1778_a) == null) {
            return;
        }
        niceVideoPlayer.setVisibility(8);
    }

    public void setConfig(C1638_b c1638_b) {
        this.f1782_e = c1638_b;
        m886_a();
    }

    public void setContainerListener(InterfaceC1639_c interfaceC1639_c) {
        this.f1783_f = interfaceC1639_c;
    }

    public void setLoading(boolean z) {
        AdTemplateWebView adTemplateWebView;
        if (z || this.f1784_g != EnumC1442_3.IMAGE || (adTemplateWebView = this.f1780_c) == null) {
            return;
        }
        adTemplateWebView.post(new RunnableC1441_2(adTemplateWebView, "onAdLoadSuccess", null));
    }

    public void setMute(boolean z) {
        setVolume(z ? 0 : 7);
    }

    public void setVideoUrl(String str) {
        this.f1779_b.setUrl(str);
    }

    public void setVolume(int i) {
        this.f1778_a.setMediaVolume(i);
    }

    /* JADX INFO: renamed from: _a */
    public final void m888_a(String str) {
        if (this.f1781_d != null && str != null && !str.isEmpty()) {
            C1637_a c1637_a = new C1637_a();
            AtomicBoolean atomicBoolean = _ev.f853_a;
            if (TextUtil.isEmpty(str)) {
                return;
            }
            C1976_d.m1230_b(new _ey(c1637_a, str));
            return;
        }
        Logger.m1203d("RewardVideoWeb", "封面加载失败: url is empty or coverImageView is null");
    }
}
