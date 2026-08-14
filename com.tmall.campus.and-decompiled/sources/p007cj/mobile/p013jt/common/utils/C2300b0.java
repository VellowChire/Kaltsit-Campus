package p007cj.mobile.p013jt.common.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import p007cj.mobile.p013jt.core.p014ui.gif.RunnableC2567k;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2300b0 implements InterfaceC2315g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f3224a;

    public C2300b0(View view) {
        this.f3224a = view;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1464a() {
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1465a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        View view = this.f3224a;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap(bitmap);
        } else {
            view.setBackground(new BitmapDrawable(this.f3224a.getResources(), bitmap));
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1466a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        View view = this.f3224a;
        if (view instanceof RunnableC2567k) {
            ((RunnableC2567k) view).setBytes(bArr);
            RunnableC2567k runnableC2567k = (RunnableC2567k) this.f3224a;
            runnableC2567k.f3995d = true;
            runnableC2567k.m1765d();
        }
    }
}
