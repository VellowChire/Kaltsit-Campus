package com.smartdigimkt.p1341i1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.smartdigimkt.p1292a5.C17511u;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.InterfaceC18576a3;
import com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView;
import com.smartdigimkt.sdk.basead.p1406ui.MediaATView;
import com.smartdigimkt.sdk.basead.p1406ui.MraidMediaView;
import com.smartdigimkt.sdk.basead.p1406ui.OwnNativeATView;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.i1.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C18054s extends AbstractC18047l {

    /* JADX INFO: renamed from: F */
    public BaseMediaATView f66699F;

    /* JADX INFO: renamed from: G */
    public List f66700G;

    public C18054s(Context context, AbstractC18079h abstractC18079h, C18016a c18016a, boolean z) {
        super(context, abstractC18079h, c18016a, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo77060a(Context context, C17511u c17511u) {
        if (!this.f66704d) {
            return null;
        }
        OwnNativeATView ownNativeATView = this.f66683q;
        if (ownNativeATView == null) {
            if (ownNativeATView != null) {
                ownNativeATView.releaseAllCallback();
                C18491c c18491c = this.f66678C;
                if (c18491c != null) {
                    c18491c.f68333d = true;
                    this.f66678C = null;
                }
            }
            OwnNativeATView ownNativeATView2 = new OwnNativeATView(this.f66701a);
            ownNativeATView2.setClickRecordHelper(this.f66689w);
            this.f66677B = false;
            this.f66683q = ownNativeATView2;
        }
        C18051p c18051p = new C18051p(this, c17511u);
        AbstractC18079h abstractC18079h = this.f66702b;
        if (abstractC18079h == null || !abstractC18079h.m77085j()) {
            this.f66699F = new MediaATView(context, this.f66702b, this.f66703c, c18051p);
        } else {
            MraidMediaView mraidMediaView = new MraidMediaView(context, this.f66702b, this.f66703c, c18051p, this.f66678C);
            this.f66699F = mraidMediaView;
            mraidMediaView.setMraidWebViewListener(new C18052q(this));
        }
        int iOptInt = this.f66703c.f66605r.f66820I0;
        if (iOptInt <= 0) {
            JSONArray jSONArray = this.f66711k;
            if (jSONArray != null) {
                try {
                    iOptInt = this.f66711k.optInt(new Random().nextInt(jSONArray.length()));
                } catch (Throwable unused) {
                }
                if (iOptInt > 0) {
                    this.f66711k.toString();
                } else {
                    iOptInt = 6;
                }
            }
        }
        this.f66703c.f66605r.f66820I0 = iOptInt;
        this.f66699F.init(this.f66709i, this.f66710j, iOptInt);
        ViewParent viewParent = this.f66699F;
        if (viewParent instanceof InterfaceC18576a3) {
            InterfaceC18576a3 interfaceC18576a3 = (InterfaceC18576a3) viewParent;
            this.f66685s = interfaceC18576a3;
            interfaceC18576a3.initPlayerView(this.f66702b, this.f66703c, this.f66686t, this.f66678C);
            this.f66685s.setIsMuted(this.f66706f);
            this.f66685s.setAutoPlay(this.f66707g);
            this.f66685s.setVideoListener(c17511u);
            this.f66685s.setPlayerOnClickListener(new ViewOnClickListenerC18037b(this));
        }
        this.f66683q.addView(this.f66699F, new FrameLayout.LayoutParams(this.f66699F.getMediaViewWidth(), this.f66699F.getMediaViewHeight()));
        this.f66700G = this.f66699F.getContainerClickViews();
        mo77046a(this.f66683q, this.f66699F.getClickViews(), null, null, null);
        return this.f66683q;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18047l, com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: b */
    public final void mo77049b() {
        super.mo77049b();
        BaseMediaATView baseMediaATView = this.f66699F;
        if (baseMediaATView != null) {
            baseMediaATView.destroy();
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: d */
    public final ViewGroup mo77063d() {
        return null;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18047l, com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: e */
    public final View mo77050e() {
        return this.f66702b.m77085j() ? this.f66699F : this.f66683q;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18047l
    /* JADX INFO: renamed from: m */
    public final void mo77055m() {
        BaseMediaATView baseMediaATView = this.f66699F;
        if (baseMediaATView != null) {
            baseMediaATView.changeCloseViewSizeAfterClick();
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18047l
    /* JADX INFO: renamed from: n */
    public final View mo77056n() {
        OwnNativeATView ownNativeATView = this.f66683q;
        BaseMediaATView baseMediaATView = this.f66699F;
        if (baseMediaATView == null || baseMediaATView.getMonitorClickView() == null) {
            return ownNativeATView;
        }
        View monitorClickView = this.f66699F.getMonitorClickView();
        this.f66684r = new WeakReference(monitorClickView);
        return monitorClickView;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18047l
    /* JADX INFO: renamed from: o */
    public final List mo77057o() {
        return this.f66700G;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18047l
    /* JADX INFO: renamed from: p */
    public final void mo77058p() {
        super.mo77058p();
        if (this.f66706f && this.f66702b.m77085j()) {
            BaseMediaATView baseMediaATView = this.f66699F;
            if (baseMediaATView instanceof MraidMediaView) {
                ((MraidMediaView) baseMediaATView).fireAudioVolumeChange(this.f66706f);
            }
        }
    }
}
