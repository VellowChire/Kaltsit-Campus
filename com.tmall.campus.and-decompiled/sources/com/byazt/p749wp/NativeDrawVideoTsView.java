package com.byazt.p749wp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@InterfaceC10114vf(m49241vf = {0, 1, 82, 1979})
public class NativeDrawVideoTsView extends NativeVideoTsView implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public int f47684a;

    /* JADX INFO: renamed from: vf */
    public boolean f47685vf;

    public NativeDrawVideoTsView(Context context, C7088k c7088k) {
        super(context, c7088k);
        this.f47685vf = false;
        setOnClickListener(this);
        this.f47684a = getResources().getConfiguration().orientation;
    }

    public NativeDrawVideoTsView(Context context, C7088k c7088k, String str, boolean z, boolean z2) {
        super(context, c7088k, str, z, z2);
        this.f47685vf = false;
        setOnClickListener(this);
        this.f47684a = getResources().getConfiguration().orientation;
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: mj */
    public void mo51102mj() {
        this.f47714lg = "draw_ad";
        super.mo51102mj();
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: a */
    public void mo34360a() {
        if (this.f47685vf) {
            super.mo34360a();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.f47685vf = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m51103vf(Bitmap bitmap, int i) {
        C9420y.m44864qa().m44943vf(bitmap);
        this.f47726qa = i;
    }

    @Override // com.byazt.p749wp.NativeVideoTsView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.f47713l;
        if (imageView != null && imageView.getVisibility() == 0) {
            m51099ot();
        } else {
            super.onWindowVisibilityChanged(i);
        }
    }

    @Override // com.byazt.p749wp.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.f47713l;
        if (imageView != null && imageView.getVisibility() == 0) {
            m51099ot();
        } else {
            super.onWindowFocusChanged(z);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m51101y() {
        C11112ab.m54270vf((View) this.f47703fo, 0);
        C11112ab.m54270vf((View) this.f47743z, 0);
        C11112ab.m54270vf((View) this.f47711ju, 8);
    }

    /* JADX INFO: renamed from: ot */
    private void m51099ot() {
        m51141l();
        RelativeLayout relativeLayout = this.f47703fo;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            }
            C8661a.m40084vf(C7104ox.m28709a(this.f47698dt)).mo35633to(this.f47743z);
            m51149vf(this.f47743z, C7104ox.m28709a(this.f47698dt));
        }
        m51101y();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.f47713l;
        if (imageView != null && imageView.getVisibility() == 0) {
            C11112ab.m54246i(this.f47703fo);
        }
        mo34360a();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i = this.f47684a;
        int i2 = configuration.orientation;
        if (i == i2) {
            return;
        }
        this.f47684a = i2;
        C11112ab.m54277vf(this, new C11112ab.vf() { // from class: com.byazt.wp.NativeDrawVideoTsView.1
            @Override // com.byazt.p817zn.C11112ab.vf
            /* JADX INFO: renamed from: vf */
            public void mo29586vf(View view) {
                NativeDrawVideoTsView nativeDrawVideoTsView = NativeDrawVideoTsView.this;
                if (nativeDrawVideoTsView.f47707i == null) {
                    return;
                }
                NativeDrawVideoTsView.this.m51147vf(nativeDrawVideoTsView.getWidth(), NativeDrawVideoTsView.this.getHeight());
            }
        });
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: dt */
    public void mo50401dt() {
        int i = getResources().getConfiguration().orientation;
        if (this.f47684a != i) {
            this.f47684a = i;
            C11112ab.m54277vf(this, new C11112ab.vf() { // from class: com.byazt.wp.NativeDrawVideoTsView.2
                @Override // com.byazt.p817zn.C11112ab.vf
                /* JADX INFO: renamed from: vf */
                public void mo29586vf(View view) {
                    NativeDrawVideoTsView nativeDrawVideoTsView = NativeDrawVideoTsView.this;
                    if (nativeDrawVideoTsView.f47707i == null) {
                        return;
                    }
                    NativeDrawVideoTsView.this.m51147vf(nativeDrawVideoTsView.getWidth(), NativeDrawVideoTsView.this.getHeight());
                    NativeDrawVideoTsView.super.mo50401dt();
                }
            });
        } else {
            super.mo50401dt();
        }
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: vf */
    public InterfaceC8551t mo34363vf(Context context, ViewGroup viewGroup, C7088k c7088k, String str, boolean z, boolean z2, boolean z3) {
        return new C10496t(context, viewGroup, c7088k, str, z, z2, z3);
    }
}
