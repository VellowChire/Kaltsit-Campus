package p007cj.mobile.p013jt.core.p014ui.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2597i1 extends ImageSpan {
    public C2597i1(Drawable drawable) {
        super(drawable);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        canvas.save();
        canvas.translate(f, (((i5 - i3) - (drawable.getBounds().bottom - drawable.getBounds().top)) / 2) + i3);
        drawable.draw(canvas);
        canvas.restore();
    }
}
