package com.byazt.p334dt;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.byazt.hqs.C8151vf;
import com.byazt.kur.C8707vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p568on.C9321a;
import com.byazt.p580pd.InterfaceC9444a;
import com.byazt.p580pd.InterfaceC9445t;
import com.byazt.p580pd.InterfaceC9446vf;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.dt.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 71, 63})
public class C7555a extends AbstractC9904mj {
    public static final String AD_TAG_BANNER = "banner_ad";
    public static final String AD_TAG_DISLIKE = "dislike";
    public static final String AD_TAG_EXPRESS_BANNER = "slide_banner_ad";
    public static final String AD_TAG_FEED = "embeded_ad";

    /* JADX INFO: renamed from: a */
    public C9321a f31993a;

    /* JADX INFO: renamed from: dt */
    public DialogC7558t f31994dt;

    /* JADX INFO: renamed from: fo */
    public vf f31995fo;

    /* JADX INFO: renamed from: g */
    public a f31996g;

    /* JADX INFO: renamed from: i */
    public TTDislikeToast f31997i;

    /* JADX INFO: renamed from: mj */
    public boolean f31998mj;

    /* JADX INFO: renamed from: t */
    public DialogC7556dt f31999t;

    /* JADX INFO: renamed from: vf */
    public final Context f32000vf;

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f32001w;

    /* JADX INFO: renamed from: y */
    public SoftReference<View> f32002y;

    /* JADX INFO: renamed from: z */
    public final List<InterfaceC9446vf> f32003z;

    /* JADX INFO: renamed from: com.byazt.dt.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo32270a();

        /* JADX INFO: renamed from: vf */
        void mo32271vf();

        /* JADX INFO: renamed from: vf */
        void mo32272vf(int i, String str, boolean z);
    }

    public C7555a(Context context, C9321a c9321a, String str, boolean z, final InterfaceC7559vf interfaceC7559vf) {
        this.f32001w = new AtomicBoolean(false);
        this.f32003z = new ArrayList();
        c9321a.m44037a(str);
        c9321a.m44045vf("other");
        this.f32000vf = context;
        if (context == null) {
            return;
        }
        if (!(context instanceof Activity)) {
            C8826qa.m41126t("Dislike 初始化必须使用activity,请在TTAdManager.createAdNative(activity)中传入");
            return;
        }
        this.f31993a = c9321a;
        this.f31998mj = z;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            m32260vf(interfaceC7559vf);
        } else {
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.dt.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C7555a.this.m32260vf(interfaceC7559vf);
                }
            });
        }
    }

    public C7555a(Context context, C9321a c9321a, boolean z, InterfaceC7559vf interfaceC7559vf) {
        this(context, c9321a, null, z, interfaceC7559vf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32260vf(InterfaceC7559vf interfaceC7559vf) {
        ViewGroup viewGroup;
        DialogC7556dt dialogC7556dt = new DialogC7556dt(this.f32000vf, this.f31993a, interfaceC7559vf);
        this.f31999t = dialogC7556dt;
        dialogC7556dt.m32282vf(new InterfaceC9445t() { // from class: com.byazt.dt.a.2
            @Override // com.byazt.p580pd.InterfaceC9445t
            /* JADX INFO: renamed from: vf */
            public void mo32266vf() {
                C7555a.this.m32257vf();
            }

            @Override // com.byazt.p580pd.InterfaceC9445t
            /* JADX INFO: renamed from: vf */
            public void mo32267vf(int i, C9907w c9907w) {
                try {
                    if (!C7555a.this.f32003z.isEmpty()) {
                        String strM32300dt = "";
                        if (C7555a.this.f31994dt != null) {
                            strM32300dt = C7555a.this.f31994dt.m32300dt();
                        }
                        Iterator it = C7555a.this.f32003z.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC9446vf) it.next()).mo34883vf(c9907w, strM32300dt, C7555a.this.f31994dt);
                        }
                    }
                    if (!c9907w.hasSecondOptions()) {
                        if (C7555a.this.f31995fo != null) {
                            C7555a.this.f31995fo.mo32272vf(i, c9907w.getName(), C7555a.this.f31993a != null ? C7555a.this.f31993a.m44040g() : false);
                        }
                        C7555a.this.f32001w.set(true);
                        if ("99:1".equals(c9907w.getId())) {
                            return;
                        }
                        if (C7555a.this.f31997i != null) {
                            C7555a.this.f31997i.m32248vf("感谢您的反馈！\n我们将为您带来更优质的广告体验");
                        }
                        C7555a.this.m32250a();
                    }
                    C8826qa.m41125dt("TTAdDislikeImpl", "onDislikeSelected: " + i + ", " + c9907w.getName());
                } catch (Throwable th) {
                    C8826qa.m41128t("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }

            @Override // com.byazt.p580pd.InterfaceC9445t
            /* JADX INFO: renamed from: a */
            public void mo32264a() {
                if (C7555a.this.f31995fo != null) {
                    C7555a.this.f31995fo.mo32271vf();
                }
            }

            @Override // com.byazt.p580pd.InterfaceC9445t
            /* JADX INFO: renamed from: t */
            public void mo32265t() {
                C8826qa.m41125dt("TTAdDislikeImpl", "onDislikeHide: ");
                try {
                    if (C7555a.this.f31995fo == null || C7555a.this.isShow()) {
                        return;
                    }
                    C7555a.this.f31995fo.mo32270a();
                } catch (Throwable th) {
                    C8826qa.m41128t("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }
        });
        DialogC7558t dialogC7558t = new DialogC7558t(this.f32000vf, this.f31993a);
        this.f31994dt = dialogC7558t;
        dialogC7558t.m32304vf(new InterfaceC9444a() { // from class: com.byazt.dt.a.3
            @Override // com.byazt.p580pd.InterfaceC9444a
            /* JADX INFO: renamed from: vf */
            public void mo32268vf() {
                try {
                    if (C7555a.this.f32001w.get()) {
                        return;
                    }
                    C7555a.this.f31999t.show();
                    if (C7555a.this.f31994dt != null) {
                        String strM32300dt = C7555a.this.f31994dt.m32300dt();
                        if (TextUtils.isEmpty(strM32300dt)) {
                            return;
                        }
                        C7555a.this.f31999t.m32283vf(strM32300dt);
                    }
                } catch (Throwable th) {
                    C8826qa.m41128t("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }

            @Override // com.byazt.p580pd.InterfaceC9444a
            /* JADX INFO: renamed from: vf */
            public void mo32269vf(int i, C9907w c9907w) {
                try {
                    if (c9907w.hasSecondOptions()) {
                        return;
                    }
                    if (C7555a.this.f31995fo != null) {
                        C7555a.this.f31995fo.mo32272vf(i, c9907w.getName(), C7555a.this.f31993a != null ? C7555a.this.f31993a.m44040g() : false);
                    }
                    C7555a.this.f32001w.set(true);
                    if (C7555a.this.f31997i != null) {
                        C7555a.this.f31997i.m32248vf("感谢您的反馈！\n我们将为您带来更优质的广告体验");
                    }
                    C7555a.this.m32250a();
                } catch (Throwable th) {
                    C8826qa.m41128t("TTAdDislikeImpl", "comment callback selected error: ", th);
                }
            }
        });
        if ((this.f32000vf instanceof Activity) && this.f31998mj) {
            this.f31997i = new TTDislikeToast(this.f32000vf);
            Window window = ((Activity) this.f32000vf).getWindow();
            if (window == null || (viewGroup = (ViewGroup) window.getDecorView()) == null) {
                return;
            }
            viewGroup.addView(this.f31997i);
        }
    }

    @Override // com.byazt.p649se.AbstractC9904mj
    public void showDislikeDialog() {
        TTDislikeToast tTDislikeToast;
        Context context = this.f32000vf;
        boolean z = (context instanceof Activity) && !((Activity) context).isFinishing();
        if (this.f32001w.get() && this.f31998mj && (tTDislikeToast = this.f31997i) != null) {
            try {
                tTDislikeToast.m32248vf("您已成功提交反馈，请勿重复提交哦！");
                return;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                return;
            }
        }
        if (!z || isShow()) {
            return;
        }
        this.f31999t.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32257vf() {
        if ((this.f32000vf instanceof Activity) && (!((Activity) r0).isFinishing()) && !this.f31994dt.isShowing()) {
            this.f31994dt.show();
        }
    }

    public void resetData(C9321a c9321a) {
        if ((this.f32000vf instanceof Activity) && c9321a != null) {
            this.f31999t.m32281vf(c9321a);
            this.f31994dt.m32303vf(c9321a);
        }
    }

    @Override // com.byazt.p649se.AbstractC9904mj
    public void setDislikeInteractionCallback(final C8151vf c8151vf) {
        this.f31995fo = new vf() { // from class: com.byazt.dt.a.4
            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32271vf() {
                C8151vf c8151vf2 = c8151vf;
                if (c8151vf2 != null) {
                    c8151vf2.mo31608vf();
                }
            }

            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32272vf(int i, String str, boolean z) {
                C8151vf c8151vf2 = c8151vf;
                if (c8151vf2 != null) {
                    c8151vf2.mo31585vf(i, str, z);
                }
            }

            @Override // com.byazt.p334dt.C7555a.vf
            /* JADX INFO: renamed from: a */
            public void mo32270a() {
                C8151vf c8151vf2 = c8151vf;
                if (c8151vf2 != null) {
                    c8151vf2.mo31607a();
                }
            }
        };
    }

    public void setDislikeInteractionCallback(vf vfVar) {
        this.f31995fo = vfVar;
    }

    @Override // com.byazt.p649se.AbstractC9904mj
    public void setDislikeSource(String str) {
        C9321a c9321a = this.f31993a;
        if (c9321a != null) {
            c9321a.m44045vf(str);
        }
    }

    @Override // com.byazt.p649se.AbstractC9904mj
    public void resetDislikeStatus() {
        if (this.f32000vf instanceof Activity) {
            DialogC7556dt dialogC7556dt = this.f31999t;
            if (dialogC7556dt != null) {
                dialogC7556dt.hide();
            }
            DialogC7558t dialogC7558t = this.f31994dt;
            if (dialogC7558t != null) {
                dialogC7558t.m32302vf();
            }
            TTDislikeToast tTDislikeToast = this.f31997i;
            if (tTDislikeToast != null) {
                tTDislikeToast.m32247vf();
            }
            this.f32001w.set(false);
        }
    }

    @Override // com.byazt.p649se.AbstractC9904mj
    public boolean isShow() {
        if (!(this.f32000vf instanceof Activity)) {
            return false;
        }
        DialogC7556dt dialogC7556dt = this.f31999t;
        boolean zIsShowing = dialogC7556dt != null ? dialogC7556dt.isShowing() : false;
        DialogC7558t dialogC7558t = this.f31994dt;
        return dialogC7558t != null ? zIsShowing | dialogC7558t.isShowing() : zIsShowing;
    }

    public void setMonitorView(View view) {
        this.f32002y = new SoftReference<>(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32250a() {
        C9321a c9321a = this.f31993a;
        if (c9321a == null) {
            return;
        }
        final String strM44048y = c9321a.m44048y();
        if (AD_TAG_EXPRESS_BANNER.equals(strM44048y) || AD_TAG_BANNER.equals(strM44048y) || AD_TAG_FEED.equals(strM44048y)) {
            if (this.f32002y.get() != null && this.f31993a.m44040g()) {
                this.f32002y.get().setVisibility(8);
            }
            if (this.f31996g == null) {
                this.f31996g = new a(this.f32000vf);
            }
            this.f31996g.postDelayed(new Runnable() { // from class: com.byazt.dt.a.5
                @Override // java.lang.Runnable
                public void run() {
                    C7555a.this.f31993a.m44037a(C7555a.AD_TAG_DISLIKE);
                    if (C7555a.this.f32002y == null || C7555a.this.f32002y.get() == null || !((View) C7555a.this.f32002y.get()).isShown()) {
                        C8707vf.m40353vf().mo34861vf(C7555a.this.f32000vf, C7555a.this.f31993a, "close_success");
                    } else {
                        C8707vf.m40353vf().mo34861vf(C7555a.this.f32000vf, C7555a.this.f31993a, "close_fail");
                    }
                    C7555a.this.f31993a.m44037a(strM44048y);
                }
            }, 500L);
        }
    }

    public void addInterceptor(InterfaceC9446vf interfaceC9446vf) {
        this.f32003z.add(interfaceC9446vf);
        DialogC7558t dialogC7558t = this.f31994dt;
        if (dialogC7558t != null) {
            dialogC7558t.m32305vf(interfaceC9446vf);
        }
    }

    /* JADX INFO: renamed from: com.byazt.dt.a$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 71, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public static class a extends Handler {

        /* JADX INFO: renamed from: vf */
        public WeakReference<Context> f32012vf;

        public a(Context context) {
            this.f32012vf = new WeakReference<>(context);
        }
    }
}
