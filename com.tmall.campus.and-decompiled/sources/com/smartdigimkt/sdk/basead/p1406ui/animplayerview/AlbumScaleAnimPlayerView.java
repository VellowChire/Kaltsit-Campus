package com.smartdigimkt.sdk.basead.p1406ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1415u1.C19001a;
import com.smartdigimkt.p1415u1.InterfaceC19013m;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumScaleAnimPlayerView extends BaseMainAnimPlayerView {

    /* JADX INFO: renamed from: B */
    public InterfaceC19013m f69496B;

    /* JADX INFO: renamed from: C */
    public boolean f69497C;

    /* JADX INFO: renamed from: D */
    public List f69498D;

    /* JADX INFO: renamed from: E */
    public Paint f69499E;

    public AlbumScaleAnimPlayerView(Context context) {
        this(context, null);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseMainAnimPlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77806a(Context context) {
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), new int[]{Color.parseColor("#DF4B32"), Color.parseColor("#800915")}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        this.f69499E = paint;
        paint.setShader(linearGradient);
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69504w), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C19001a(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: b */
    public final void mo77807b() {
        InterfaceC19013m interfaceC19013m = this.f69496B;
        if (interfaceC19013m != null) {
            interfaceC19013m.release();
            this.f69496B = null;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: c */
    public final void mo77808c() {
        InterfaceC19013m interfaceC19013m = this.f69496B;
        if (interfaceC19013m != null) {
            interfaceC19013m.start();
        } else {
            this.f69497C = true;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: d */
    public final void mo77809d() {
        InterfaceC19013m interfaceC19013m = this.f69496B;
        if (interfaceC19013m != null) {
            interfaceC19013m.stop();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    public int getMinAnimDuration() {
        return 4000;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseMainAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, List<Bitmap> list, C18491c c18491c) {
        this.f69498D = list;
        super.init(abstractC18074c, c18016a, z, list, c18491c);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f69499E != null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f69499E);
        }
    }

    public AlbumScaleAnimPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlbumScaleAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77805a() {
        InterfaceC19013m interfaceC19013m = this.f69496B;
        if (interfaceC19013m != null) {
            interfaceC19013m.pause();
        }
    }
}
