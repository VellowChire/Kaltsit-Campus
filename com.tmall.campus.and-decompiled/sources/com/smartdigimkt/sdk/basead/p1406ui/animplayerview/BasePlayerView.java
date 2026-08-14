package com.smartdigimkt.sdk.basead.p1406ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1415u1.HandlerC19003c;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BasePlayerView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public long f69508a;

    /* JADX INFO: renamed from: b */
    public long f69509b;

    /* JADX INFO: renamed from: c */
    public int f69510c;

    /* JADX INFO: renamed from: d */
    public int f69511d;

    /* JADX INFO: renamed from: e */
    public int f69512e;

    /* JADX INFO: renamed from: f */
    public boolean f69513f;

    /* JADX INFO: renamed from: g */
    public boolean f69514g;

    /* JADX INFO: renamed from: h */
    public boolean f69515h;

    /* JADX INFO: renamed from: i */
    public boolean f69516i;

    /* JADX INFO: renamed from: j */
    public boolean f69517j;

    /* JADX INFO: renamed from: k */
    public boolean f69518k;

    /* JADX INFO: renamed from: l */
    public boolean f69519l;

    /* JADX INFO: renamed from: m */
    public Thread f69520m;

    /* JADX INFO: renamed from: n */
    public HandlerC19003c f69521n;

    /* JADX INFO: renamed from: o */
    public InterfaceC19011k f69522o;

    /* JADX INFO: renamed from: p */
    public AbstractC18074c f69523p;

    /* JADX INFO: renamed from: q */
    public C18016a f69524q;

    /* JADX INFO: renamed from: r */
    public boolean f69525r;

    /* JADX INFO: renamed from: s */
    public int f69526s;

    public BasePlayerView(Context context) {
        super(context);
        this.f69508a = 5000L;
        this.f69509b = -1L;
        this.f69517j = false;
        this.f69518k = false;
        this.f69519l = false;
        this.f69525r = false;
    }

    /* JADX INFO: renamed from: a */
    public void mo77811a(C17633f c17633f) {
        InterfaceC19011k interfaceC19011k = this.f69522o;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77559a(c17633f);
        }
        this.f69522o = null;
    }

    public abstract long getCurrentPosition();

    public abstract long getVideoLength();

    public int getViewType() {
        return this.f69526s;
    }

    public abstract boolean hasVideo();

    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, List<Bitmap> list, C18491c c18491c) {
        this.f69523p = abstractC18074c;
        this.f69524q = c18016a;
    }

    public abstract boolean isMute();

    public boolean isPlayCompletion() {
        return this.f69519l;
    }

    public abstract boolean isPlaying();

    public abstract void pause();

    public void rePlayVideo() {
    }

    public void release(int i) {
    }

    public abstract void setListener(InterfaceC19011k interfaceC19011k);

    public abstract void setMute(boolean z);

    public void setNeedInterruptRelease(boolean z) {
        this.f69525r = z;
    }

    public void setViewType(int i) {
        this.f69526s = i;
    }

    public abstract void start();

    public abstract void stop();

    public BasePlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69508a = 5000L;
        this.f69509b = -1L;
        this.f69517j = false;
        this.f69518k = false;
        this.f69519l = false;
        this.f69525r = false;
    }

    public BasePlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69508a = 5000L;
        this.f69509b = -1L;
        this.f69517j = false;
        this.f69518k = false;
        this.f69519l = false;
        this.f69525r = false;
    }
}
