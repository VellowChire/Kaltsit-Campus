package p007cj.mobile;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import p007cj.mobile.p012fw.component.base.AdvertRatioLayout;

/* JADX INFO: loaded from: classes.dex */
public final class _ab implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Bitmap f237_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ View f238_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ Context f239_c;

    /* JADX INFO: renamed from: cj.mobile._ab$_a */
    public class RunnableC1452_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Bitmap f240_a;

        public RunnableC1452_a(Bitmap bitmap) {
            this.f240_a = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view;
            if (this.f240_a == null || (view = _ab.this.f238_b) == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(_ab.this.f239_c.getResources(), this.f240_a));
        }
    }

    public _ab(Context context, Bitmap bitmap, AdvertRatioLayout advertRatioLayout) {
        this.f237_a = bitmap;
        this.f238_b = advertRatioLayout;
        this.f239_c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapM391_a;
        try {
            bitmapM391_a = _ac.m391_a(this.f237_a);
        } catch (Exception unused) {
            bitmapM391_a = null;
        }
        if (bitmapM391_a == null) {
            return;
        }
        _fv.f1043_a.post(new RunnableC1452_a(bitmapM391_a));
    }
}
