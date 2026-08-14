package com.byazt.p758wy;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p762xc.C10653ju;
import com.byazt.p772xn.InterfaceC10779cp;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10784fo;
import com.byazt.p772xn.InterfaceC10787h;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p777xt.C10832g;
import com.byazt.p797yu.DynamicLottieView;
import com.byazt.p797yu.GifView;
import com.byazt.p797yu.TTRoundRectImageView;
import com.byazt.p808ze.AnimationImageView;
import com.byazt.p823zt.C11192a;
import com.byazt.p823zt.C11194fo;
import com.byazt.p823zt.C11200w;
import com.byazt.p823zt.C11201y;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1254})
public class DynamicImageView extends DynamicBaseWidgetImp {

    /* JADX INFO: renamed from: vf */
    public String f48264vf;

    public DynamicImageView(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        if (!TextUtils.isEmpty(this.f48221l.m27132d()) && c7047y.m27476tn()) {
            DynamicLottieView dynamicLottieView = new DynamicLottieView(context);
            dynamicLottieView.setAnimationsLoop(this.f48221l.m27167or());
            dynamicLottieView.setImageLottieTosPath(this.f48221l.m27132d());
            dynamicLottieView.setLottieAppNameMaxLength(this.f48221l.m27147hz());
            dynamicLottieView.setLottieAdTitleMaxLength(this.f48221l.m27154kn());
            dynamicLottieView.setLottieAdDescMaxLength(this.f48221l.m27135dh());
            dynamicLottieView.setData(c7047y.m27453c());
            this.f48222lg = dynamicLottieView;
        } else if (this.f48221l.m27156lg() > 0.0f) {
            TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
            this.f48222lg = tTRoundRectImageView;
            tTRoundRectImageView.setXRound((int) C11201y.m54956vf(context, this.f48221l.m27156lg()));
            ((TTRoundRectImageView) this.f48222lg).setYRound((int) C11201y.m54956vf(context, this.f48221l.m27156lg()));
        } else if (!m51687mj() && "arrowButton".equals(c7047y.m27459fo().getType())) {
            AnimationImageView animationImageView = new AnimationImageView(context);
            animationImageView.setBrickNativeValue(this.f48221l);
            this.f48222lg = animationImageView;
        } else if (C11194fo.m54930a(this.f48221l.m27194z())) {
            this.f48222lg = new GifView(context);
        } else {
            String strM27194z = this.f48221l.m27194z();
            C10653ju renderRequest = dynamicRootView.getRenderRequest();
            if (renderRequest != null && renderRequest.m51991a() != null && TextUtils.equals(strM27194z, renderRequest.m52014vf())) {
                this.f48222lg = renderRequest.m51991a();
            } else {
                this.f48222lg = new ImageView(context);
            }
        }
        this.f48264vf = m51714a(this.f48221l.m27194z());
        this.f48222lg.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(c7047y.m27459fo().getType())) {
            if (this.f48221l.m27124a() > 0 || this.f48221l.m27182vf() > 0) {
                int iMin = Math.min(this.f48223mj, this.f48230y);
                this.f48223mj = iMin;
                this.f48230y = Math.min(iMin, this.f48230y);
                this.f48216g = (int) (this.f48216g + C11201y.m54956vf(context, this.f48221l.m27124a() + (this.f48221l.m27182vf() / 2) + 0.5f));
            } else {
                int iMax = Math.max(this.f48223mj, this.f48230y);
                this.f48223mj = iMax;
                this.f48230y = Math.max(iMax, this.f48230y);
            }
            this.f48221l.m27183vf(this.f48223mj / 2);
        }
        addView(this.f48222lg, new FrameLayout.LayoutParams(this.f48223mj, this.f48230y));
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.f48222lg;
        if (view instanceof ImageView) {
            Drawable drawable = ((ImageView) view).getDrawable();
            if (Build.VERSION.SDK_INT < 28 || !AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(drawable)) {
                return;
            }
            AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(drawable).start();
        }
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        View view = this.f48222lg;
        if (view instanceof ImageView) {
            Drawable drawable = ((ImageView) view).getDrawable();
            if (Build.VERSION.SDK_INT < 28 || !AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(drawable)) {
                return;
            }
            AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(drawable).stop();
        }
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        try {
            View view = this.f48222lg;
            if (view instanceof UpieImageView) {
                view.setBackgroundColor(this.f48221l.m27193yz());
                if (m51712g()) {
                    ((UpieImageView) this.f48222lg).setScaleType(ImageView.ScaleType.FIT_CENTER);
                } else {
                    ((UpieImageView) this.f48222lg).setScaleType(ImageView.ScaleType.FIT_XY);
                }
                if (AtomString.ATOM_EXT_cover.equals(getImageObjectFit())) {
                    ((UpieImageView) this.f48222lg).setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                return true;
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (!TextUtils.isEmpty(this.f48221l.m27132d())) {
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        if ("arrowButton".equals(this.f48220ju.m27459fo().getType())) {
            C8819lg.m41043vf(this.f48231z, "tt_white_righterbackicon_titlebar", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.wy.DynamicImageView.1
                @Override // com.byazt.p743wj.InterfaceC10458vf
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo26956vf(Bitmap bitmap) {
                    ((ImageView) DynamicImageView.this.f48222lg).setImageDrawable(new BitmapDrawable(DynamicImageView.this.f48231z.getResources(), bitmap));
                    if (((ImageView) DynamicImageView.this.f48222lg).getDrawable() != null) {
                        ((ImageView) DynamicImageView.this.f48222lg).getDrawable().setAutoMirrored(true);
                    }
                }
            }, 320);
            this.f48222lg.setPadding(0, 0, 0, 0);
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.f48222lg.setBackgroundColor(this.f48221l.m27193yz());
        String strM27107a = this.f48220ju.m27459fo().m27107a();
        if ("user".equals(strM27107a)) {
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f48222lg).setColorFilter(this.f48221l.m27160mj());
            C8819lg.m41042vf(getContext(), "tt_user", (ImageView) this.f48222lg, 320);
            ImageView imageView = (ImageView) this.f48222lg;
            int i = this.f48223mj;
            imageView.setPadding(i / 10, this.f48230y / 5, i / 10, 0);
        } else if (strM27107a != null && strM27107a.startsWith(DinamicConstant.DINAMIC_PREFIX_AT)) {
            try {
                ((ImageView) this.f48222lg).setImageResource(Integer.parseInt(strM27107a.substring(1)));
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        InterfaceC10779cp interfaceC10779cpM47895i = C9914vf.m47892vf().m47895i();
        String strM27194z = this.f48221l.m27194z();
        if (!TextUtils.isEmpty(strM27194z) && !strM27194z.startsWith("http:") && !strM27194z.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.f48217h;
            strM27194z = C10832g.m52934a(strM27194z, (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) ? null : this.f48217h.getRenderRequest().m52017ww());
        }
        InterfaceC10787h interfaceC10787hKey = interfaceC10779cpM47895i.from(strM27194z).key(this.f48264vf);
        String strM52010qa = this.f48217h.getRenderRequest().m52010qa();
        if (!TextUtils.isEmpty(strM52010qa)) {
            interfaceC10787hKey.cacheDir(strM52010qa);
        }
        if (m51712g()) {
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.FIT_CENTER);
            interfaceC10787hKey.config(Bitmap.Config.ARGB_4444).type(2).converter(new C10615vf(this.f48231z)).mo35634to(new C10614a(this.f48222lg, getResources()));
        } else {
            if (C8046dt.m36050vf()) {
                interfaceC10787hKey.mo35633to((ImageView) this.f48222lg);
            }
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.f48222lg instanceof ImageView) && AtomString.ATOM_EXT_cover.equals(getImageObjectFit())) {
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        if (!C8046dt.m36050vf()) {
            m51713vf(interfaceC10787hKey);
        }
        return true;
    }

    /* JADX INFO: renamed from: com.byazt.wy.DynamicImageView$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 65, 1049})
    public static class C10615vf implements InterfaceC10784fo {

        /* JADX INFO: renamed from: vf */
        public final WeakReference<Context> f48269vf;

        public C10615vf(Context context) {
            this.f48269vf = new WeakReference<>(context);
        }

        @Override // com.byazt.p772xn.InterfaceC10784fo
        public Bitmap coverterTo(Bitmap bitmap) {
            Context context = this.f48269vf.get();
            if (context != null) {
                return C11192a.m54927vf(context, bitmap, 25);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.wy.DynamicImageView$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 65, 87})
    public static class C10614a implements InterfaceC10782e<Bitmap> {

        /* JADX INFO: renamed from: a */
        public Resources f48267a;

        /* JADX INFO: renamed from: vf */
        public WeakReference<View> f48268vf;

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onFailed(int i, String str, Throwable th) {
        }

        public C10614a(View view, Resources resources) {
            this.f48268vf = new WeakReference<>(view);
            this.f48267a = resources;
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
            Bitmap result;
            View view = this.f48268vf.get();
            if (view == null || (result = interfaceC10800qa.getResult()) == null || interfaceC10800qa.getOriginResult() == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(this.f48267a, result));
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m51712g() {
        String strM27155l = this.f48221l.m27155l();
        if (this.f48221l.m27129c()) {
            return true;
        }
        if (TextUtils.isEmpty(strM27155l)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM27155l);
            return Math.abs((((float) this.f48223mj) / (((float) this.f48230y) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m51714a(String str) {
        Map<String, String> mapM52002ju = this.f48217h.getRenderRequest().m52002ju();
        if (mapM52002ju == null || mapM52002ju.size() <= 0) {
            return null;
        }
        return mapM52002ju.get(str);
    }

    /* JADX INFO: renamed from: vf */
    private void m51713vf(InterfaceC10787h interfaceC10787h) {
        interfaceC10787h.type(3).mo35635to(new InterfaceC10782e() { // from class: com.byazt.wy.DynamicImageView.2
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i, String str, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                Object result = interfaceC10800qa.getResult();
                if (result instanceof byte[]) {
                    DynamicImageView dynamicImageView = DynamicImageView.this;
                    View view = dynamicImageView.f48222lg;
                    if (view instanceof ImageView) {
                        C11200w.m54942a((ImageView) view, (byte[]) result, dynamicImageView.f48223mj, dynamicImageView.f48230y);
                    }
                }
            }
        }, 4);
    }
}
