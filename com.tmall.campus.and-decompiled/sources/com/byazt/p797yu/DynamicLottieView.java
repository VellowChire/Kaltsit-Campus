package com.byazt.p797yu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.C8314t;
import com.byazt.p433if.InterfaceC8302dt;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10784fo;
import com.byazt.p772xn.InterfaceC10800qa;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2275})
public class DynamicLottieView extends LottieAnimationView {

    /* JADX INFO: renamed from: a */
    public String f50165a;

    /* JADX INFO: renamed from: dt */
    public boolean f50166dt;

    /* JADX INFO: renamed from: i */
    public int f50167i;

    /* JADX INFO: renamed from: mj */
    public int f50168mj;

    /* JADX INFO: renamed from: t */
    public boolean f50169t;

    /* JADX INFO: renamed from: vf */
    public Map<String, Bitmap> f50170vf;

    /* JADX INFO: renamed from: w */
    public int f50171w;

    /* JADX INFO: renamed from: y */
    public Map<String, String> f50172y;

    public void setLottieAppNameMaxLength(int i) {
        this.f50167i = i;
    }

    public void setLottieAdTitleMaxLength(int i) {
        this.f50171w = i;
    }

    public void setLottieAdDescMaxLength(int i) {
        this.f50168mj = i;
    }

    public DynamicLottieView(Context context) {
        super(context);
        this.f50170vf = new HashMap();
    }

    @Override // com.byazt.p433if.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m53607y();
    }

    public void setImageLottieTosPath(String str) {
        this.f50165a = str;
    }

    public void setAnimationsLoop(boolean z) {
        this.f50169t = z;
    }

    public void setOnlyLoadNetImage(boolean z) {
        this.f50166dt = z;
    }

    public void setData(Map<String, String> map) {
        this.f50172y = map;
    }

    /* JADX INFO: renamed from: y */
    public void m53607y() {
        if (TextUtils.isEmpty(this.f50165a)) {
            return;
        }
        setProgress(0.0f);
        m37938vf(this.f50169t);
        if (this.f50166dt) {
            m53604fo();
        } else {
            m53605g();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m53605g() {
        setImageAssetDelegate(new InterfaceC8302dt() { // from class: com.byazt.yu.DynamicLottieView.1
            @Override // com.byazt.p433if.InterfaceC8302dt
            /* JADX INFO: renamed from: vf */
            public Bitmap mo30619vf(final C8304g c8304g) {
                final String strM37956ju;
                strM37956ju = c8304g.m37956ju();
                strM37956ju.hashCode();
                switch (strM37956ju) {
                    case "{appIcon}":
                        if (DynamicLottieView.this.f50172y != null) {
                            strM37956ju = (String) DynamicLottieView.this.f50172y.get(RemoteMessageConst.Notification.ICON);
                            break;
                        }
                        break;
                    case "{adImage}":
                    case "{slot}":
                        if (DynamicLottieView.this.f50172y != null) {
                            strM37956ju = (String) DynamicLottieView.this.f50172y.get(XQRichTextView.IMAGE_URL);
                            break;
                        }
                        break;
                }
                Bitmap bitmap = (Bitmap) DynamicLottieView.this.f50170vf.get(strM37956ju);
                if (bitmap != null) {
                    return bitmap;
                }
                C9914vf.m47892vf().m47895i().from(strM37956ju).type(2).converter(new InterfaceC10784fo() { // from class: com.byazt.yu.DynamicLottieView.1.2
                    @Override // com.byazt.p772xn.InterfaceC10784fo
                    public Bitmap coverterTo(Bitmap bitmap2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, c8304g.m37962vf(), c8304g.m37950a(), false);
                        DynamicLottieView.this.f50170vf.put(strM37956ju, bitmapCreateScaledBitmap);
                        return bitmapCreateScaledBitmap;
                    }
                }).mo35634to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.yu.DynamicLottieView.1.1
                    @Override // com.byazt.p772xn.InterfaceC10782e
                    public void onFailed(int i, String str, Throwable th) {
                    }

                    @Override // com.byazt.p772xn.InterfaceC10782e
                    public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(interfaceC10800qa.getResult(), c8304g.m37962vf(), c8304g.m37950a(), false);
                        DynamicLottieView.this.f50170vf.put(strM37956ju, bitmapCreateScaledBitmap);
                        DynamicLottieView.this.m37931vf(c8304g.m37957l(), bitmapCreateScaledBitmap);
                    }
                });
                return (Bitmap) DynamicLottieView.this.f50170vf.get(strM37956ju);
            }
        });
        setAnimationFromUrl("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/static/lotties/" + this.f50165a + ".json");
        if (this.f50172y != null) {
            C8300c c8300c = new C8300c(this);
            String str = this.f50172y.get("app_name");
            String str2 = this.f50172y.get("description");
            String str3 = this.f50172y.get("title");
            if (this.f50167i > 0 && str.length() > this.f50167i) {
                str = str.substring(0, this.f50167i - 1) + "...";
            } else if (this.f50167i <= 0) {
                str = "";
            }
            if (this.f50171w > 0 && str3.length() > this.f50171w) {
                str3 = str3.substring(0, this.f50171w - 1) + "...";
            } else if (this.f50167i <= 0) {
                str3 = "";
            }
            if (this.f50168mj > 0 && str2.length() > this.f50168mj) {
                str2 = str2.substring(0, this.f50168mj - 1) + "...";
            } else if (this.f50167i <= 0) {
                str2 = "";
            }
            c8300c.m37946a("{appName}", str);
            c8300c.m37946a("{adTitle}", str3);
            c8300c.m37946a("{adDesc}", str2);
            setTextDelegate(c8300c);
            setFontAssetDelegate(new C8314t() { // from class: com.byazt.yu.DynamicLottieView.2
                @Override // com.byazt.p433if.C8314t
                /* JADX INFO: renamed from: a */
                public String mo38036a(String str4) {
                    return null;
                }

                @Override // com.byazt.p433if.C8314t
                /* JADX INFO: renamed from: vf */
                public Typeface mo38038vf(String str4) {
                    return Typeface.MONOSPACE;
                }
            });
        }
        m37932vf();
    }

    /* JADX INFO: renamed from: fo */
    private void m53604fo() {
        setImageAssetDelegate(new InterfaceC8302dt() { // from class: com.byazt.yu.DynamicLottieView.3
            @Override // com.byazt.p433if.InterfaceC8302dt
            /* JADX INFO: renamed from: vf */
            public Bitmap mo30619vf(final C8304g c8304g) {
                if (c8304g == null) {
                    return null;
                }
                final String strM37954h = c8304g.m37954h();
                String strM37956ju = c8304g.m37956ju();
                if (TextUtils.isEmpty(strM37954h) || !TextUtils.isEmpty(strM37956ju)) {
                    if (!TextUtils.isEmpty(strM37956ju) && TextUtils.isEmpty(strM37954h)) {
                        strM37954h = strM37956ju;
                    } else if (!TextUtils.isEmpty(strM37956ju) && !TextUtils.isEmpty(strM37954h)) {
                        strM37954h = strM37954h + strM37956ju;
                    } else {
                        strM37954h = "";
                    }
                }
                if (TextUtils.isEmpty(strM37954h)) {
                    return null;
                }
                Bitmap bitmap = DynamicLottieView.this.f50170vf == null ? null : (Bitmap) DynamicLottieView.this.f50170vf.get(strM37954h);
                if (bitmap != null) {
                    return bitmap;
                }
                C9914vf.m47892vf().m47895i().from(strM37954h).converter(new InterfaceC10784fo() { // from class: com.byazt.yu.DynamicLottieView.3.2
                    @Override // com.byazt.p772xn.InterfaceC10784fo
                    public Bitmap coverterTo(Bitmap bitmap2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, c8304g.m37962vf(), c8304g.m37950a(), false);
                        if (DynamicLottieView.this.f50170vf != null) {
                            DynamicLottieView.this.f50170vf.put(strM37954h, bitmapCreateScaledBitmap);
                        }
                        return bitmapCreateScaledBitmap;
                    }
                }).mo35634to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.yu.DynamicLottieView.3.1
                    @Override // com.byazt.p772xn.InterfaceC10782e
                    public void onFailed(int i, String str, Throwable th) {
                    }

                    @Override // com.byazt.p772xn.InterfaceC10782e
                    public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(interfaceC10800qa.getResult(), c8304g.m37962vf(), c8304g.m37950a(), false);
                        if (DynamicLottieView.this.f50170vf != null) {
                            DynamicLottieView.this.f50170vf.put(strM37954h, bitmapCreateScaledBitmap);
                        }
                        DynamicLottieView.this.m37931vf(c8304g.m37957l(), bitmapCreateScaledBitmap);
                    }
                });
                if (DynamicLottieView.this.f50170vf == null) {
                    return null;
                }
                return (Bitmap) DynamicLottieView.this.f50170vf.get(strM37954h);
            }
        });
        setAnimationFromUrl(this.f50165a);
        m37932vf();
    }

    @Override // com.byazt.p433if.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m37940w();
    }
}
