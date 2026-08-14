package com.smartdigimkt.sdk.basead.mraid;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.util.AttributeSet;
import com.smartdigimkt.p1295b1.C17530e;
import com.smartdigimkt.p1365m1.AbstractC18213g;
import com.smartdigimkt.p1365m1.C18212f;
import com.smartdigimkt.p1365m1.C18227u;
import com.smartdigimkt.p1365m1.C18230x;
import com.smartdigimkt.p1365m1.ViewTreeObserverOnPreDrawListenerC18226t;
import com.smartdigimkt.p1438y0.C19216c;
import com.smartdigimkt.p1438y0.C19217d;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class MraidWebView extends MraidBaseWebView {
    public static String TAG = "MraidWebView";

    /* JADX INFO: renamed from: o */
    public AbstractC18213g f68988o;

    /* JADX INFO: renamed from: p */
    public boolean f68989p;

    /* JADX INFO: renamed from: q */
    public C19217d f68990q;

    /* JADX INFO: renamed from: r */
    public boolean f68991r;

    public MraidWebView(Context context) {
        super(context);
        this.f68989p = false;
    }

    /* JADX INFO: renamed from: a */
    public static void m77709a(MraidWebView mraidWebView) {
        Object object = mraidWebView.getObject();
        C17530e baseWebViewClient = mraidWebView.getBaseWebViewClient();
        if (object instanceof C18212f) {
            Context context = mraidWebView.getContext();
            if (context instanceof Activity) {
                C18212f c18212f = (C18212f) object;
                c18212f.getClass();
                c18212f.f67641c = new WeakReference((Activity) context);
            }
            C18212f c18212f2 = (C18212f) object;
            AbstractC18213g abstractC18213g = mraidWebView.f68988o;
            if (abstractC18213g != null) {
                c18212f2.f67639a = abstractC18213g;
            } else {
                c18212f2.getClass();
            }
        }
        if (baseWebViewClient instanceof C18230x) {
            ((C18230x) baseWebViewClient).f67672c = mraidWebView.f68988o;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m77710b(MraidWebView mraidWebView) {
        Context context = mraidWebView.getContext();
        C19217d c19217d = new C19217d(context);
        mraidWebView.f68990q = c19217d;
        c19217d.f70808e = new C19216c(c19217d);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        context.registerReceiver(c19217d.f70808e, intentFilter);
        c19217d.f70806c = true;
        C19217d c19217d2 = mraidWebView.f68990q;
        AudioManager audioManager = c19217d2.f70805b;
        if (audioManager != null) {
            audioManager.getStreamMaxVolume(3);
        }
        AudioManager audioManager2 = c19217d2.f70805b;
        if (audioManager2 != null) {
            audioManager2.getStreamVolume(3);
        }
        mraidWebView.f68990q.f70807d = new C18227u(mraidWebView);
    }

    public void prepare(Context context, AbstractC18213g abstractC18213g) {
        this.f68988o = abstractC18213g;
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC18226t(this));
    }

    @Override // com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView, com.smartdigimkt.sdk.basead.express.web.BaseWebView
    public void release() {
        Context context;
        super.release();
        setWebViewListener(null);
        C19217d c19217d = this.f68990q;
        if (c19217d == null || !c19217d.f70806c || (context = c19217d.f70804a) == null) {
            return;
        }
        try {
            context.unregisterReceiver(c19217d.f70808e);
            c19217d.f70807d = null;
            c19217d.f70806c = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setNeedRegisterVolumeChangeReceiver(boolean z) {
        this.f68991r = z;
    }

    public MraidWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68989p = false;
    }

    public MraidWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f68989p = false;
    }
}
