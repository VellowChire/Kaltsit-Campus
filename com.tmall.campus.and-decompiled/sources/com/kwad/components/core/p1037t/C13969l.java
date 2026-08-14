package com.kwad.components.core.p1037t;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.kwad.components.core.t.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C13969l {
    private static final WeakHashMap<a, ViewTreeObserver.OnGlobalLayoutListener> alN = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.kwad.components.core.t.l$a */
    public interface a {
        /* JADX INFO: renamed from: bz */
        void mo64384bz(int i);

        /* JADX INFO: renamed from: vc */
        void mo64385vc();
    }

    /* JADX INFO: renamed from: a */
    public static void m64721a(@NonNull Window window, @NonNull final a aVar) {
        WeakHashMap<a, ViewTreeObserver.OnGlobalLayoutListener> weakHashMap = alN;
        if (weakHashMap.get(aVar) != null) {
            return;
        }
        final View decorView = window.getDecorView();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.core.t.l.1

            /* JADX INFO: renamed from: Wz */
            private int f59394Wz;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Rect rect = new Rect();
                decorView.getWindowVisibleDisplayFrame(rect);
                int iHeight = rect.height();
                int i = this.f59394Wz;
                if (i == 0) {
                    this.f59394Wz = iHeight;
                    return;
                }
                if (i == iHeight) {
                    return;
                }
                int height = decorView.getHeight() / 4;
                int i2 = this.f59394Wz;
                if (i2 - iHeight > height) {
                    aVar.mo64384bz(i2 - iHeight);
                    this.f59394Wz = iHeight;
                } else if (iHeight - i2 > height) {
                    aVar.mo64385vc();
                    this.f59394Wz = iHeight;
                }
            }
        };
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        weakHashMap.put(aVar, onGlobalLayoutListener);
    }

    /* JADX INFO: renamed from: b */
    public static void m64722b(@NonNull Window window, @NonNull a aVar) {
        window.getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(alN.remove(aVar));
    }
}
