package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.beizi.fusion.AbstractC6670vo;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class SkipView extends TextView {

    /* JADX INFO: renamed from: a */
    private int f27302a;

    /* JADX INFO: renamed from: b */
    private TextPaint f27303b;

    /* JADX INFO: renamed from: c */
    private float f27304c;

    /* JADX INFO: renamed from: d */
    private float f27305d;

    /* JADX INFO: renamed from: e */
    private boolean f27306e;

    /* JADX INFO: renamed from: f */
    private RectF f27307f;

    /* JADX INFO: renamed from: g */
    private RectF f27308g;

    /* JADX INFO: renamed from: h */
    private int f27309h;

    /* JADX INFO: renamed from: i */
    private boolean f27310i;

    /* JADX INFO: renamed from: j */
    private SparseIntArray f27311j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC6726b f27312k;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.SkipView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6725a implements InterfaceC6726b {
        public C6725a() {
        }

        @Override // com.beizi.fusion.widget.SkipView.InterfaceC6726b
        /* JADX INFO: renamed from: a */
        public int mo25452a(int i, RectF rectF) {
            SkipView.this.f27303b.setTextSize(i);
            String string = SkipView.this.getText().toString();
            SkipView.this.f27307f.bottom = SkipView.this.f27303b.getFontSpacing();
            SkipView.this.f27307f.right = SkipView.this.f27303b.measureText(string);
            SkipView.this.f27307f.offsetTo(0.0f, 0.0f);
            return rectF.contains(SkipView.this.f27307f) ? -1 : 1;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.SkipView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6726b {
        /* JADX INFO: renamed from: a */
        int mo25452a(int i, RectF rectF);
    }

    public SkipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27305d = 20.0f;
        this.f27307f = new RectF();
        this.f27310i = true;
        this.f27312k = new C6725a();
        init(context);
    }

    public void init(Context context) {
        setGravity(17);
        setLines(1);
        setMaxLines(1);
        setTextColor(-1);
        m25448a(context, 0);
        TextPaint textPaint = new TextPaint();
        this.f27303b = textPaint;
        textPaint.set(getPaint());
        this.f27304c = getTextSize();
        this.f27308g = new RectF();
        this.f27311j = new SparseIntArray();
        this.f27306e = true;
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 53));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        SparseIntArray sparseIntArray = this.f27311j;
        if (sparseIntArray != null) {
            sparseIntArray.clear();
        }
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        m25447a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m25447a();
    }

    public void setData(int i, int i2) {
        m25448a(getContext(), i);
        this.f27302a = i2;
    }

    /* JADX INFO: renamed from: a */
    private void m25448a(Context context, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#80000000"));
        if (i == 1) {
            gradientDrawable.setStroke(1, Color.parseColor("#C0C0C0"));
        }
        gradientDrawable.setCornerRadius(AbstractC6670vo.m25097a(context, 45.0f));
        setBackgroundDrawable(gradientDrawable);
    }

    /* JADX INFO: renamed from: b */
    private int m25450b(int i, int i2, InterfaceC6726b interfaceC6726b, RectF rectF) {
        if (!this.f27310i) {
            return m25445a(i, i2, interfaceC6726b, rectF);
        }
        String string = getText().toString();
        int length = string == null ? 0 : string.length();
        int i3 = this.f27311j.get(length);
        if (i3 != 0) {
            return i3;
        }
        int iM25445a = m25445a(i, i2, interfaceC6726b, rectF);
        this.f27311j.put(length, iM25445a);
        return iM25445a;
    }

    /* JADX INFO: renamed from: a */
    private void m25447a() {
        m25449a(getText().toString());
    }

    /* JADX INFO: renamed from: a */
    private void m25449a(String str) {
        if (this.f27306e) {
            int i = (int) this.f27305d;
            int measuredHeight = ((getMeasuredHeight() - getCompoundPaddingBottom()) - getCompoundPaddingTop()) - this.f27302a;
            int measuredWidth = ((getMeasuredWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight()) - AbstractC6670vo.m25097a(getContext(), 8.0f);
            this.f27309h = measuredWidth;
            RectF rectF = this.f27308g;
            rectF.right = measuredWidth;
            rectF.bottom = measuredHeight;
            super.setTextSize(0, m25450b(i, (int) this.f27304c, this.f27312k, rectF));
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m25445a(int i, int i2, InterfaceC6726b interfaceC6726b, RectF rectF) {
        int i3 = i2 - 1;
        int i4 = i;
        while (i <= i3) {
            i4 = (i + i3) >>> 1;
            int iMo25452a = interfaceC6726b.mo25452a(i4, rectF);
            if (iMo25452a >= 0) {
                if (iMo25452a <= 0) {
                    break;
                }
                i4--;
                i3 = i4;
            } else {
                int i5 = i4 + 1;
                i4 = i;
                i = i5;
            }
        }
        return i4;
    }

    public SkipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27305d = 20.0f;
        this.f27307f = new RectF();
        this.f27310i = true;
        this.f27312k = new C6725a();
        init(context);
    }

    public SkipView(Context context) {
        super(context);
        this.f27305d = 20.0f;
        this.f27307f = new RectF();
        this.f27310i = true;
        this.f27312k = new C6725a();
        init(context);
    }
}
