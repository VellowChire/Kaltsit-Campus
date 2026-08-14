package com.byazt.bxq;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p357ew.C7716a;
import com.byazt.p361fa.InterfaceC7740g;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.InterfaceC8302dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.bxq.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 587, 63})
public class C7304a extends AbstractViewOnTouchListenerC8137t<UgenLottieView> {

    /* JADX INFO: renamed from: cm */
    public int f30748cm;

    /* JADX INFO: renamed from: ef */
    @Deprecated
    public boolean f30749ef;

    /* JADX INFO: renamed from: fk */
    public HashMap<String, Bitmap> f30750fk;

    /* JADX INFO: renamed from: fy */
    public boolean f30751fy;

    /* JADX INFO: renamed from: gm */
    public String f30752gm;

    /* JADX INFO: renamed from: jl */
    public float f30753jl;

    /* JADX INFO: renamed from: lz */
    public String f30754lz;

    /* JADX INFO: renamed from: st */
    public final Map<String, Integer> f30755st;

    /* JADX INFO: renamed from: to */
    public boolean f30756to;

    /* JADX INFO: renamed from: ud */
    public ImageView.ScaleType f30757ud;

    /* JADX INFO: renamed from: vf */
    public String f30758vf;

    /* JADX INFO: renamed from: vi */
    public float f30759vi;

    /* JADX INFO: renamed from: wm */
    public ImageView.ScaleType f30760wm;

    public C7304a(Context context) {
        super(context);
        this.f30752gm = "images";
        this.f30753jl = 1.0f;
        this.f30755st = new ConcurrentHashMap();
        this.f30757ud = ImageView.ScaleType.FIT_CENTER;
        this.f30760wm = ImageView.ScaleType.FIT_XY;
        this.f30750fk = new HashMap<>();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public UgenLottieView mo29260vf() {
        UgenLottieView ugenLottieView = new UgenLottieView(this.f35222a);
        ugenLottieView.m30602vf(this);
        return ugenLottieView;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        ((UgenLottieView) this.f35261i).setProgress(this.f30759vi);
        if (this.f30753jl <= 0.0f) {
            this.f30753jl = 1.0f;
        }
        ((UgenLottieView) this.f35261i).setSpeed(this.f30753jl);
        ((UgenLottieView) this.f35261i).setAutoPlay(this.f30756to);
        ((UgenLottieView) this.f35261i).setImageAssetDelegate(new AnonymousClass1());
        if (m36690mg()) {
            ((UgenLottieView) this.f35261i).setScaleType(this.f30760wm);
        } else {
            ((UgenLottieView) this.f35261i).setScaleType(this.f30757ud);
        }
        if (m36690mg()) {
            ((UgenLottieView) this.f35261i).setRepeatCount(this.f30748cm);
        } else {
            ((UgenLottieView) this.f35261i).m37938vf(this.f30749ef);
        }
        mo30618y();
    }

    /* JADX INFO: renamed from: com.byazt.bxq.a$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 587, 125})
    public class AnonymousClass1 implements InterfaceC8302dt {
        public AnonymousClass1() {
        }

        @Override // com.byazt.p433if.InterfaceC8302dt
        /* JADX INFO: renamed from: vf */
        public Bitmap mo30619vf(final C8304g c8304g) {
            final String strM33684vf;
            if (c8304g == null) {
                return null;
            }
            String strM37954h = c8304g.m37954h();
            String strM37956ju = c8304g.m37956ju();
            if (!TextUtils.isEmpty(strM37954h) && TextUtils.isEmpty(strM37956ju)) {
                strM33684vf = C7716a.m33684vf(strM37954h, C7304a.this.f35242dt);
            } else if (!TextUtils.isEmpty(strM37956ju) && TextUtils.isEmpty(strM37954h)) {
                strM33684vf = C7716a.m33684vf(strM37956ju, C7304a.this.f35242dt);
            } else if (TextUtils.isEmpty(strM37956ju) || TextUtils.isEmpty(strM37954h)) {
                strM33684vf = null;
            } else {
                strM33684vf = C7716a.m33684vf(strM37954h, C7304a.this.f35242dt) + C7716a.m33684vf(strM37956ju, C7304a.this.f35242dt);
            }
            if (TextUtils.isEmpty(strM33684vf)) {
                return null;
            }
            Bitmap bitmap = C7304a.this.f30750fk.get(strM33684vf);
            if (bitmap != null) {
                return bitmap;
            }
            Integer num = C7304a.this.f30755st.get(strM33684vf);
            if (num == null || num.intValue() == 2) {
                C7304a.this.f30755st.put(strM33684vf, 1);
            } else if (num.intValue() == 1) {
                return null;
            }
            ((UgenLottieView) C7304a.this.f35261i).m37936vf(strM33684vf, new InterfaceC7740g() { // from class: com.byazt.bxq.a.1.1
                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30621vf(Bitmap bitmap2) {
                    C7304a.this.m30617vf(c8304g, strM33684vf, bitmap2);
                }

                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30620vf() {
                    C7247i.m29957vf().m29959a().mo29972vf(C7304a.this.f35252g, strM33684vf, new InterfaceC7249vf.vf() { // from class: com.byazt.bxq.a.1.1.1
                        @Override // com.byazt.p283bm.InterfaceC7249vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo27550vf(Bitmap bitmap2) {
                            C259641 c259641 = C259641.this;
                            C7304a.this.m30617vf(c8304g, strM33684vf, bitmap2);
                        }
                    });
                }
            });
            return C7304a.this.f30750fk.get(strM33684vf);
        }
    }

    /* JADX INFO: renamed from: au */
    public void m30613au() {
        if (this.f30758vf.startsWith("local")) {
            ((UgenLottieView) this.f35261i).setAnimation(m30612z(this.f30758vf));
            ((UgenLottieView) this.f35261i).setImageAssetsFolder(this.f30752gm);
            return;
        }
        String str = this.f30754lz;
        if (str == null) {
            ((UgenLottieView) this.f35261i).setAnimationFromUrl(this.f30758vf);
        } else if (TextUtils.equals("", str)) {
            ((UgenLottieView) this.f35261i).m37926a(this.f30758vf, (String) null);
        } else {
            ((UgenLottieView) this.f35261i).m37926a(this.f30758vf, this.f30754lz);
        }
    }

    /* JADX INFO: renamed from: y */
    public void mo30618y() {
        m30613au();
        ((UgenLottieView) this.f35261i).m37932vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m30617vf(final C8304g c8304g, String str, Bitmap bitmap) {
        if (bitmap != null) {
            final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, c8304g.m37962vf(), c8304g.m37950a(), false);
            this.f30750fk.put(str, bitmapCreateScaledBitmap);
            this.f30755st.remove(str);
            C7798y.m34340vf(new Runnable() { // from class: com.byazt.bxq.a.2
                @Override // java.lang.Runnable
                public void run() {
                    ((UgenLottieView) C7304a.this.f35261i).m37931vf(c8304g.m37957l(), bitmapCreateScaledBitmap);
                }
            });
            return;
        }
        this.f30755st.put(str, 2);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
                this.f30760wm = m30606ju(str2);
                break;
            case "scaleType":
                this.f30757ud = m30607l(str2);
                break;
            case "progress":
                this.f30759vi = C7795t.m34321vf(str2, 0.0f);
                break;
            case "imagePath":
                this.f30752gm = str2;
                break;
            case "autoReverse":
                this.f30751fy = C7795t.m34324vf(str2, false);
                break;
            case "md5":
                this.f30754lz = str2;
                break;
            case "src":
                this.f30758vf = str2;
                break;
            case "loop":
                if (m36690mg()) {
                    this.f30748cm = C7795t.m34322vf(str2, 0);
                    break;
                } else {
                    this.f30749ef = C7795t.m34324vf(str2, false);
                    break;
                }
                break;
            case "speed":
                this.f30753jl = C7795t.m34321vf(str2, 1.0f);
                break;
            case "autoPlay":
                this.f30756to = C7795t.m34324vf(str2, false);
                break;
            case "autoplay":
                this.f30756to = C7795t.m34324vf(str2, true);
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    private String m30612z(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("local")) {
            return "";
        }
        if (str.contains("shake_phone")) {
            return "lottie_json/shake_phone.json";
        }
        return str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: l */
    private ImageView.ScaleType m30607l(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b = 0;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    b = 1;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    b = 2;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    b = 3;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    b = 4;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    b = 5;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    b = 6;
                }
                break;
        }
        switch (b) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    /* JADX INFO: renamed from: ju */
    private ImageView.ScaleType m30606ju(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
            case "none":
                return ImageView.ScaleType.CENTER;
            case "fit":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            default:
                return scaleType;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m30616vf(AnimatorListenerAdapter animatorListenerAdapter) {
        ((UgenLottieView) this.f35261i).m37933vf(animatorListenerAdapter);
    }

    /* JADX INFO: renamed from: dd */
    public void m30614dd() {
        T t = this.f35261i;
        if (t != 0) {
            ((UgenLottieView) t).m37932vf();
        }
    }
}
