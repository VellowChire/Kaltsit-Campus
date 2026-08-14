package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.ScreenSpecialNoteView;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.SimpleSpecialNoteView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g2.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C17976z extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public BaseSpecialNoteView f66525i;

    /* JADX INFO: renamed from: j */
    public long f66526j;

    /* JADX INFO: renamed from: k */
    public boolean f66527k = false;

    /* JADX INFO: renamed from: l */
    public boolean f66528l = false;

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76937a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, InterfaceC17953e interfaceC17953e) {
        AbstractC18075d abstractC18075d;
        super.mo76937a(context, abstractC18074c, c18016a, viewGroup, relativeLayout, view, i, interfaceC17953e);
        int i2 = this.f66467e;
        if (i2 == 4 || i2 == 5 || i2 == 6) {
            this.f66525i = new SimpleSpecialNoteView(this.f66463a);
        } else {
            this.f66525i = new ScreenSpecialNoteView(this.f66463a);
        }
        C18016a c18016a2 = this.f66465c;
        if (c18016a2 == null || !String.valueOf(c18016a2.f66589b).equals("4") || (abstractC18075d = this.f66465c.f66605r) == null) {
            return;
        }
        this.f66526j = abstractC18075d.f66904l;
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        if (i == 102) {
            this.f66528l = true;
            return;
        }
        if (i == 103) {
            Object obj = map.get("key_has_endcard_improve");
            if (!(obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) && AbstractC19080z.m77995e(this.f66464b, this.f66465c)) {
                m76949a(7);
                return;
            }
            return;
        }
        if (i != 119) {
            switch (i) {
                case 112:
                    break;
                case 113:
                    this.f66527k = true;
                    break;
                case 114:
                    if (AbstractC19080z.m77995e(this.f66464b, this.f66465c)) {
                        if (this.f66467e != 1) {
                            m76949a(6);
                            return;
                        } else {
                            if (this.f66528l) {
                                return;
                            }
                            m76949a(6);
                            return;
                        }
                    }
                    m76949a(5);
                    return;
                default:
                    return;
            }
            BaseSpecialNoteView baseSpecialNoteView = this.f66525i;
            if (baseSpecialNoteView != null) {
                baseSpecialNoteView.release();
                return;
            }
            return;
        }
        BaseSpecialNoteView baseSpecialNoteView2 = this.f66525i;
        if (baseSpecialNoteView2 != null) {
            baseSpecialNoteView2.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76949a(int i) {
        long j;
        long j2;
        long j3;
        this.f66464b.getClass();
        if (this.f66527k || this.f66525i == null) {
            return;
        }
        if (i == 5) {
            AbstractC18075d abstractC18075d = this.f66465c.f66605r;
            if (!abstractC18075d.f66881d0) {
                return;
            }
            j = abstractC18075d.f66890g0;
            j2 = abstractC18075d.f66893h0;
        } else if (i == 6) {
            AbstractC18075d abstractC18075d2 = this.f66465c.f66605r;
            if (!abstractC18075d2.f66884e0) {
                return;
            }
            j = abstractC18075d2.f66890g0;
            j2 = abstractC18075d2.f66893h0;
        } else {
            if (i != 7) {
                return;
            }
            AbstractC18075d abstractC18075d3 = this.f66465c.f66605r;
            if (!abstractC18075d3.f66887f0) {
                return;
            }
            j = abstractC18075d3.f66896i0;
            j2 = abstractC18075d3.f66899j0;
        }
        long j4 = this.f66526j;
        if (j4 <= 0 || j4 >= j + j2 + 1000) {
            j3 = j2;
        } else if (j2 + 1000 >= j4) {
            j3 = j4 - 1000;
            j = 0;
        } else {
            j = (j4 - j2) - 1000;
            j3 = j2;
        }
        if (j >= 0 && j3 >= 0) {
            C19202e.m78157a().m78162a(new RunnableC17975y(this, i, j, j3));
        }
    }
}
