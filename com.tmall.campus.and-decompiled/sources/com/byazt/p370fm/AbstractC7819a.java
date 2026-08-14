package com.byazt.p370fm;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.byazt.hqs.C8151vf;
import com.byazt.kur.C8704a;
import com.byazt.lra.C8857vf;
import com.byazt.p271az.C7088k;
import com.byazt.p386gf.C7966vf;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p568on.C9321a;
import com.byazt.p575oy.C9407ot;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10373a;
import com.byazt.p730vw.C10374t;
import com.byazt.p730vw.C10375vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fm.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 63})
public abstract class AbstractC7819a extends AbstractC9899h {

    /* JADX INFO: renamed from: g */
    public Dialog f33433g;

    /* JADX INFO: renamed from: vf */
    public Integer[] f33434vf;

    /* JADX INFO: renamed from: y */
    public vf f33435y;

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9896dt getDislikeInfo() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public View getExpressAdView() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public int getImageMode() {
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public int getInteractionType() {
        return 0;
    }

    public abstract C7088k getMaterialMeta();

    @Override // com.byazt.p649se.AbstractC9899h
    public Map<String, Object> getMediaExtraInfo() {
        return null;
    }

    public C7966vf getVideoModel() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void render() {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setCanInterruptVideoPlay(boolean z) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDownloadListener(C11075t c11075t) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10373a c10373a) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10375vf c10375vf) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setSlideIntervalTime(int i) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setVideoAdListener(C10374t c10374t) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void showInteractionExpressAd(Activity activity) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo34472vf(Dialog dialog) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void destroy() {
        if (getMaterialMeta() != null) {
            C9407ot.m44699vf(getMaterialMeta().mo28330ot());
            C9407ot.m44699vf(getMaterialMeta().m28480vp());
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        this.f33433g = dialog;
        this.f33434vf = numArr;
        try {
            dialog.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.fm.a.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    if (AbstractC7819a.this.getMaterialMeta() != null) {
                        AbstractC7819a abstractC7819a = AbstractC7819a.this;
                        abstractC7819a.m34473vf(abstractC7819a.getMaterialMeta().m28319nn());
                    }
                }
            });
        } catch (Throwable unused) {
        }
        mo34472vf(this.f33433g);
    }

    /* JADX INFO: renamed from: vf */
    public void m34473vf(C9321a c9321a) {
        Dialog dialog;
        if (c9321a == null || (dialog = this.f33433g) == null) {
            return;
        }
        C8704a.m40348vf(c9321a, dialog, this.f33434vf);
    }

    /* JADX INFO: renamed from: com.byazt.fm.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 29, 108})
    public static class vf implements InterfaceC8942vf {

        /* JADX INFO: renamed from: a */
        public String f33437a;

        /* JADX INFO: renamed from: vf */
        public WeakReference<InterfaceC8942vf> f33438vf;

        public vf(InterfaceC8942vf interfaceC8942vf, String str) {
            this.f33437a = "";
            this.f33438vf = new WeakReference<>(interfaceC8942vf);
            this.f33437a = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m34474vf(InterfaceC8942vf interfaceC8942vf) {
            this.f33438vf = new WeakReference<>(interfaceC8942vf);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29633vf() {
            WeakReference<InterfaceC8942vf> weakReference = this.f33438vf;
            if (weakReference != null && weakReference.get() != null) {
                this.f33438vf.get().mo29633vf();
            }
            C8857vf.m41245vf(this.f33437a);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29634vf(long j, long j2, String str, String str2) {
            WeakReference<InterfaceC8942vf> weakReference = this.f33438vf;
            if (weakReference != null && weakReference.get() != null) {
                this.f33438vf.get().mo29634vf(j, j2, str, str2);
            }
            C8857vf.m41246vf(this.f33437a, j, j2);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: a */
        public void mo29631a(long j, long j2, String str, String str2) {
            WeakReference<InterfaceC8942vf> weakReference = this.f33438vf;
            if (weakReference != null && weakReference.get() != null) {
                this.f33438vf.get().mo29631a(j, j2, str, str2);
            }
            C8857vf.m41242a(this.f33437a, j, j2);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: t */
        public void mo29632t(long j, long j2, String str, String str2) {
            WeakReference<InterfaceC8942vf> weakReference = this.f33438vf;
            if (weakReference != null && weakReference.get() != null) {
                this.f33438vf.get().mo29632t(j, j2, str, str2);
            }
            C8857vf.m41244t(this.f33437a, j, j2);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29635vf(long j, String str, String str2) {
            WeakReference<InterfaceC8942vf> weakReference = this.f33438vf;
            if (weakReference != null && weakReference.get() != null) {
                this.f33438vf.get().mo29635vf(j, str, str2);
            }
            C8857vf.m41241a(this.f33437a);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29636vf(String str, String str2) {
            WeakReference<InterfaceC8942vf> weakReference = this.f33438vf;
            if (weakReference != null && weakReference.get() != null) {
                this.f33438vf.get().mo29636vf(str, str2);
            }
            C8857vf.m41243t(this.f33437a);
        }
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        if (getMaterialMeta() != null) {
            C9407ot.m44700vf(getMaterialMeta().mo28330ot(), c11074a, C11074a.class);
        }
    }
}
