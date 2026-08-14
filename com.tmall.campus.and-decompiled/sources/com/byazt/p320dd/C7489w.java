package com.byazt.p320dd;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.LineBackgroundSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.C8318y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.dd.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 80})
public class C7489w extends C7486mj {

    /* JADX INFO: renamed from: cz */
    public int f31726cz;

    /* JADX INFO: renamed from: fo */
    public final List<String> f31727fo;

    /* JADX INFO: renamed from: g */
    public final LinearLayout.LayoutParams f31728g;

    /* JADX INFO: renamed from: h */
    public SpannableStringBuilder f31729h;

    /* JADX INFO: renamed from: jq */
    public Camera f31730jq;

    /* JADX INFO: renamed from: ju */
    public vf f31731ju;

    /* JADX INFO: renamed from: l */
    public String f31732l;

    /* JADX INFO: renamed from: lg */
    public SpannableStringBuilder f31733lg;

    /* JADX INFO: renamed from: qa */
    public int f31734qa;

    /* JADX INFO: renamed from: tn */
    public C8304g.a f31735tn;

    /* JADX INFO: renamed from: y */
    public LinearLayout f31736y;

    /* JADX INFO: renamed from: z */
    public final List<TextView> f31737z;

    public C7489w(C8318y c8318y, C7490y c7490y, Context context) {
        List<C8304g.t> listM37961t;
        super(c8318y, c7490y);
        this.f31728g = new LinearLayout.LayoutParams(-2, -2);
        this.f31727fo = new ArrayList();
        this.f31737z = new ArrayList();
        C8304g c8304g = ((C7486mj) this).f31673mj;
        if (c8304g == null || (listM37961t = c8304g.m37961t()) == null || listM37961t.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.f31736y = linearLayout;
        linearLayout.setOrientation(0);
        m32003a(listM37961t.get(0).f36555fo);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        this.f31736y.addView(linearLayout2);
        List<String> listM32004lg = m32004lg();
        int i = 0;
        while (i < listM37961t.size()) {
            C8304g.t tVar = listM37961t.get(i);
            TextView textView = new TextView(context);
            m32007vf(textView, tVar, (listM32004lg == null || i >= listM32004lg.size()) ? "" : listM32004lg.get(i), i, listM37961t.size() - 1, listM37961t.get(0));
            int i2 = tVar.f36556g;
            if (i2 != 0) {
                this.f31728g.bottomMargin = (int) (i2 * C8084fo.m36265vf());
                linearLayout2.addView(textView, this.f31728g);
            } else {
                linearLayout2.addView(textView);
            }
            i++;
        }
        float fM36265vf = C8084fo.m36265vf();
        this.f31734qa = (int) (((C7486mj) this).f31673mj.m37962vf() * fM36265vf);
        int iM37950a = (int) (((C7486mj) this).f31673mj.m37950a() * fM36265vf);
        this.f31726cz = iM37950a;
        m32006vf(this.f31736y, this.f31734qa, iM37950a);
        C8304g.a aVarM37966z = ((C7486mj) this).f31673mj.m37966z();
        this.f31735tn = aVarM37966z;
        if (aVarM37966z != null) {
            this.f31730jq = new Camera();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32003a(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f31736y.setGravity(17);
            return;
        }
        str.hashCode();
        if (str.equals("left")) {
            this.f31736y.setGravity(19);
        } else if (str.equals("right")) {
            this.f31736y.setGravity(21);
        } else {
            this.f31736y.setGravity(17);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32007vf(TextView textView, C8304g.t tVar, String str, int i, int i2, C8304g.t tVar2) {
        C8318y c8318y;
        C8300c c8300cM38128pw;
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else {
            str = "";
            textView.setText("");
        }
        if (!TextUtils.isEmpty(tVar.f36562t)) {
            textView.setTextColor(Color.parseColor(tVar.f36562t));
        } else if (!TextUtils.isEmpty(tVar.f36554dt)) {
            textView.setTextColor(Color.parseColor(tVar.f36554dt));
        }
        if (!TextUtils.isEmpty(tVar.f36558i)) {
            textView.setBackgroundColor(Color.parseColor(tVar.f36558i));
        }
        if (tVar.f36565y == 1) {
            textView.setTypeface(null, 1);
        } else {
            textView.setTypeface(null, 0);
        }
        textView.setGravity(17);
        textView.setTextSize(1, tVar.f36564w);
        if (!TextUtils.isEmpty(tVar.f36561mj) && (c8318y = this.f31676a) != null && (c8300cM38128pw = c8318y.m38128pw()) != null) {
            try {
                int i3 = Integer.parseInt(c8300cM38128pw.mo30647vf(tVar.f36561mj));
                if (i3 > 0) {
                    textView.setTextSize(1, i3);
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        C8304g.t.vf vfVar = tVar.f36566z;
        if (vfVar != null && vfVar.f36568vf > 0 && !TextUtils.isEmpty(vfVar.f36567a)) {
            if (this.f31729h == null) {
                this.f31729h = new SpannableStringBuilder(str);
            }
            if (this.f31731ju == null) {
                this.f31731ju = new vf();
            }
            this.f31731ju.f31738a = Color.parseColor(tVar.f36566z.f36567a);
            this.f31731ju.f31741t = tVar.f36566z.f36568vf * C8084fo.m36265vf();
            this.f31729h.clear();
            this.f31729h.clearSpans();
            this.f31729h.append((CharSequence) str);
            this.f31729h.setSpan(this.f31731ju, 0, str.length(), 33);
            textView.setText(this.f31729h);
        }
        C8304g.t.vf vfVar2 = tVar.f36560l;
        if (vfVar2 != null && vfVar2.f36568vf > 0 && !TextUtils.isEmpty(vfVar2.f36567a)) {
            if (this.f31733lg == null) {
                this.f31733lg = new SpannableStringBuilder(str);
            }
            if (this.f31731ju == null) {
                this.f31731ju = new vf();
            }
            this.f31731ju.f31739dt = Color.parseColor(tVar.f36560l.f36567a);
            this.f31731ju.f31740i = tVar.f36560l.f36568vf * C8084fo.m36265vf();
            this.f31733lg.clear();
            this.f31733lg.clearSpans();
            this.f31733lg.append((CharSequence) str);
            this.f31733lg.setSpan(this.f31731ju, 0, str.length(), 33);
            textView.setText(this.f31733lg);
        }
        int i4 = tVar2.f36557h;
        if (i4 > 0) {
            textView.setMaxLines(i4);
            if (tVar2.f36559ju == 2 && i == 0) {
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            if (tVar2.f36559ju == 1 && i == 0) {
                textView.setEllipsize(TextUtils.TruncateAt.START);
            }
            if (tVar2.f36559ju == 0 && i == i2) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
    }

    @Override // com.byazt.p320dd.C7486mj, com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        View childAt;
        if (this.f31736y != null) {
            canvas.save();
            canvas.concat(matrix);
            m31971vf(i);
            m32005t(m31978y());
            if (this.f31730jq != null) {
                C8304g.a aVar = this.f31735tn;
                if (aVar.f36552vf != 0 || aVar.f36550a != 0 || aVar.f36551t != 0) {
                    int width = this.f31734qa >> 1;
                    int height = this.f31726cz >> 1;
                    if (this.f31736y.getChildCount() > 0 && (childAt = this.f31736y.getChildAt(0)) != null) {
                        int left = childAt.getLeft() - this.f31736y.getLeft();
                        int top2 = childAt.getTop() - this.f31736y.getTop();
                        width = left + (childAt.getWidth() >> 1);
                        height = top2 + (childAt.getHeight() >> 1);
                    }
                    canvas.translate(width, height);
                    C8304g.a aVar2 = this.f31735tn;
                    if (aVar2.f36552vf != 0 || aVar2.f36550a != 0) {
                        this.f31730jq.save();
                        int i2 = this.f31735tn.f36552vf;
                        if (i2 != 0) {
                            this.f31730jq.rotateX(i2);
                        }
                        int i3 = this.f31735tn.f36550a;
                        if (i3 != 0) {
                            this.f31730jq.rotateY(i3);
                        }
                        this.f31730jq.applyToCanvas(canvas);
                        this.f31730jq.restore();
                    }
                    int i4 = this.f31735tn.f36551t;
                    if (i4 != 0) {
                        canvas.rotate(i4);
                    }
                    canvas.translate(-width, -height);
                }
            }
            this.f31736y.draw(canvas);
            canvas.restore();
            return;
        }
        super.mo31892a(canvas, matrix, i);
    }

    /* JADX INFO: renamed from: t */
    private void m32005t(float f) {
        List<C8304g.t> listM37961t;
        C8304g c8304g = ((C7486mj) this).f31673mj;
        if (c8304g == null || (listM37961t = c8304g.m37961t()) == null || listM37961t.size() <= 0) {
            return;
        }
        this.f31736y.setOrientation(0);
        m32003a(listM37961t.get(0).f36555fo);
        if (this.f31736y.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.f31736y.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.f31736y.removeAllViews();
        if (linearLayout.getChildCount() != listM37961t.size()) {
            return;
        }
        List<String> listM32004lg = m32004lg();
        this.f31737z.clear();
        int i = 0;
        while (i < listM37961t.size()) {
            C8304g.t tVar = listM37961t.get(i);
            TextView textView = (TextView) linearLayout.getChildAt(i);
            this.f31737z.add(textView);
            m32007vf(textView, tVar, (listM32004lg == null || i >= listM32004lg.size()) ? "" : listM32004lg.get(i), i, listM37961t.size() - 1, listM37961t.get(0));
            i++;
        }
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < listM37961t.size(); i2++) {
            C8304g.t tVar2 = listM37961t.get(i2);
            TextView textView2 = this.f31737z.get(i2);
            textView2.setAlpha(f);
            linearLayout.setAlpha(f);
            int i3 = tVar2.f36556g;
            if (i3 != 0) {
                this.f31728g.bottomMargin = (int) (i3 * C8084fo.m36265vf());
                linearLayout.addView(textView2, this.f31728g);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.f31736y.setAlpha(f);
        this.f31736y.addView(linearLayout);
        m32006vf(this.f31736y, this.f31734qa, this.f31726cz);
    }

    /* JADX INFO: renamed from: lg */
    private List<String> m32004lg() {
        C8318y c8318y;
        C8300c c8300cM38128pw;
        List<C8304g.t> listM37961t;
        if (((C7486mj) this).f31673mj == null || (c8318y = this.f31676a) == null || (c8300cM38128pw = c8318y.m38128pw()) == null) {
            return null;
        }
        String strM37951dt = ((C7486mj) this).f31673mj.m37951dt();
        if ((!TextUtils.isEmpty(strM37951dt) || !TextUtils.isEmpty(this.f31732l)) && (listM37961t = ((C7486mj) this).f31673mj.m37961t()) != null) {
            String strMo30647vf = this.f31732l;
            if (TextUtils.isEmpty(strMo30647vf)) {
                strMo30647vf = c8300cM38128pw.mo30647vf(strM37951dt);
            }
            if (!TextUtils.isEmpty(strMo30647vf)) {
                int length = strMo30647vf.length();
                this.f31727fo.clear();
                for (int i = 0; i < listM37961t.size(); i++) {
                    C8304g.t tVar = listM37961t.get(i);
                    int iMax = tVar.f36563vf;
                    int iMax2 = tVar.f36553a;
                    if (iMax < 0) {
                        iMax = Math.max(iMax + length, 0);
                    }
                    if (iMax2 < 0) {
                        iMax2 = Math.max(iMax2 + length, 0);
                    }
                    if (iMax + iMax2 > length) {
                        this.f31727fo.add("");
                    } else {
                        if (listM37961t.size() == 1 && iMax == 0 && iMax2 == 0) {
                            iMax2 = length;
                        }
                        this.f31727fo.add(strMo30647vf.substring(iMax, iMax2 + iMax));
                    }
                }
                return this.f31727fo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static void m32006vf(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: vf */
    public void m32008vf(String str) {
        this.f31732l = str;
    }

    /* JADX INFO: renamed from: com.byazt.dd.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 59, 480})
    public static class vf implements LineBackgroundSpan {

        /* JADX INFO: renamed from: a */
        public int f31738a;

        /* JADX INFO: renamed from: dt */
        public int f31739dt;

        /* JADX INFO: renamed from: i */
        public float f31740i;

        /* JADX INFO: renamed from: t */
        public float f31741t;

        /* JADX INFO: renamed from: vf */
        public final Paint f31742vf = new Paint();

        @Override // android.text.style.LineBackgroundSpan
        public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
            if (this.f31741t > 0.0f) {
                this.f31742vf.setColor(this.f31738a);
                this.f31742vf.setStrokeWidth(this.f31741t);
                float f = i4 + this.f31741t;
                canvas.drawLine(i, f, i2, f, this.f31742vf);
            }
            if (this.f31740i > 0.0f) {
                this.f31742vf.setColor(this.f31739dt);
                this.f31742vf.setStrokeWidth(this.f31740i);
                float f2 = (i5 + i3) / 2.0f;
                canvas.drawLine(i, f2, i2, f2, this.f31742vf);
            }
        }
    }
}
