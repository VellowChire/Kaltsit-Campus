package com.byazt.p320dd;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7358vf;
import com.byazt.p302ci.C7361z;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8441qa;
import com.byazt.p527mr.C8966dt;
import com.byazt.p626rg.C9748a;
import com.byazt.p626rg.C9749dt;
import com.byazt.p626rg.C9750i;
import com.byazt.p626rg.C9752t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10684lg;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.tao.log.TLogConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.HTTP;

/* JADX INFO: renamed from: com.byazt.dd.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7485l extends AbstractC7487t {

    /* JADX INFO: renamed from: c */
    public AbstractC10688vf<Integer, Integer> f31642c;

    /* JADX INFO: renamed from: cp */
    public AbstractC10688vf<Integer, Integer> f31643cp;

    /* JADX INFO: renamed from: cz */
    public final C8318y f31644cz;

    /* JADX INFO: renamed from: e */
    public AbstractC10688vf<Float, Float> f31645e;

    /* JADX INFO: renamed from: fo */
    public final Paint f31646fo;

    /* JADX INFO: renamed from: g */
    public final Matrix f31647g;

    /* JADX INFO: renamed from: h */
    public final List<vf> f31648h;

    /* JADX INFO: renamed from: jq */
    public final C8317w f31649jq;

    /* JADX INFO: renamed from: ju */
    public final LongSparseArray<String> f31650ju;

    /* JADX INFO: renamed from: l */
    public final Map<C9749dt, List<C8966dt>> f31651l;

    /* JADX INFO: renamed from: lg */
    public int f31652lg;

    /* JADX INFO: renamed from: mg */
    public String f31653mg;

    /* JADX INFO: renamed from: mj */
    public final StringBuilder f31654mj;

    /* JADX INFO: renamed from: ot */
    public AbstractC10688vf<Integer, Integer> f31655ot;

    /* JADX INFO: renamed from: p */
    public AbstractC10688vf<Float, Float> f31656p;

    /* JADX INFO: renamed from: pw */
    public AbstractC10688vf<Float, Float> f31657pw;

    /* JADX INFO: renamed from: qa */
    public final C10684lg f31658qa;

    /* JADX INFO: renamed from: td */
    public AbstractC10688vf<Float, Float> f31659td;

    /* JADX INFO: renamed from: tn */
    public AbstractC10688vf<Integer, Integer> f31660tn;

    /* JADX INFO: renamed from: ww */
    public AbstractC10688vf<Float, Float> f31661ww;

    /* JADX INFO: renamed from: y */
    public final RectF f31662y;

    /* JADX INFO: renamed from: yz */
    public AbstractC10688vf<Typeface, Typeface> f31663yz;

    /* JADX INFO: renamed from: z */
    public final Paint f31664z;

    public C7485l(C8318y c8318y, C7490y c7490y) {
        C7348a c7348a;
        C7348a c7348a2;
        C7358vf c7358vf;
        C7358vf c7358vf2;
        super(c8318y, c7490y);
        this.f31654mj = new StringBuilder(2);
        this.f31662y = new RectF();
        this.f31647g = new Matrix();
        int i = 1;
        this.f31646fo = new Paint(i) { // from class: com.byazt.dd.l.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.f31664z = new Paint(i) { // from class: com.byazt.dd.l.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.f31651l = new HashMap();
        this.f31650ju = new LongSparseArray<>();
        this.f31648h = new ArrayList();
        this.f31652lg = 0;
        this.f31644cz = c8318y;
        this.f31649jq = c7490y.m32033vf();
        C10684lg c10684lgMo31024vf = c7490y.m32032tn().mo31024vf();
        this.f31658qa = c10684lgMo31024vf;
        c10684lgMo31024vf.m52482vf(this);
        m31974vf(c10684lgMo31024vf);
        C7361z c7361zM32014c = c7490y.m32014c();
        if (c7361zM32014c != null && (c7358vf2 = c7361zM32014c.f31051vf) != null) {
            AbstractC10688vf<Integer, Integer> abstractC10688vfMo31024vf = c7358vf2.mo31024vf();
            this.f31660tn = abstractC10688vfMo31024vf;
            abstractC10688vfMo31024vf.m52482vf(this);
            m31974vf(this.f31660tn);
        }
        if (c7361zM32014c != null && (c7358vf = c7361zM32014c.f31048a) != null) {
            AbstractC10688vf<Integer, Integer> abstractC10688vfMo31024vf2 = c7358vf.mo31024vf();
            this.f31655ot = abstractC10688vfMo31024vf2;
            abstractC10688vfMo31024vf2.m52482vf(this);
            m31974vf(this.f31655ot);
        }
        if (c7361zM32014c != null && (c7348a2 = c7361zM32014c.f31050t) != null) {
            AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf3 = c7348a2.mo31024vf();
            this.f31656p = abstractC10688vfMo31024vf3;
            abstractC10688vfMo31024vf3.m52482vf(this);
            m31974vf(this.f31656p);
        }
        if (c7361zM32014c == null || (c7348a = c7361zM32014c.f31049dt) == null) {
            return;
        }
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf4 = c7348a.mo31024vf();
        this.f31657pw = abstractC10688vfMo31024vf4;
        abstractC10688vfMo31024vf4.m52482vf(this);
        m31974vf(this.f31657pw);
    }

    @Override // com.byazt.p320dd.AbstractC7487t, com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        super.mo31896vf(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.f31649jq.m38054dt().width(), this.f31649jq.m38054dt().height());
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        super.mo31892a(canvas, matrix, i);
        C9748a c9748aMo52449mj = this.f31658qa.mo52449mj();
        C9752t c9752t = this.f31649jq.m38064qa().get(c9748aMo52449mj.f43829a);
        if (c9752t == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m31927vf(c9748aMo52449mj, matrix);
        if (this.f31644cz.m38159ww()) {
            m31928vf(c9748aMo52449mj, matrix, c9752t, canvas);
        } else {
            m31929vf(c9748aMo52449mj, c9752t, canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: vf */
    private void m31927vf(C9748a c9748a, Matrix matrix) {
        AbstractC10688vf<Integer, Integer> abstractC10688vf = this.f31642c;
        if (abstractC10688vf != null) {
            this.f31646fo.setColor(abstractC10688vf.mo52449mj().intValue());
        } else {
            AbstractC10688vf<Integer, Integer> abstractC10688vf2 = this.f31660tn;
            if (abstractC10688vf2 != null) {
                this.f31646fo.setColor(abstractC10688vf2.mo52449mj().intValue());
            } else {
                this.f31646fo.setColor(c9748a.f43843y);
            }
        }
        AbstractC10688vf<Integer, Integer> abstractC10688vf3 = this.f31643cp;
        if (abstractC10688vf3 != null) {
            this.f31664z.setColor(abstractC10688vf3.mo52449mj().intValue());
        } else {
            AbstractC10688vf<Integer, Integer> abstractC10688vf4 = this.f31655ot;
            if (abstractC10688vf4 != null) {
                this.f31664z.setColor(abstractC10688vf4.mo52449mj().intValue());
            } else {
                this.f31664z.setColor(c9748a.f43832g);
            }
        }
        int iIntValue = ((this.f31680dt.m52470vf() == null ? 100 : this.f31680dt.m52470vf().mo52449mj().intValue()) * 255) / 100;
        this.f31646fo.setAlpha(iIntValue);
        this.f31664z.setAlpha(iIntValue);
        AbstractC10688vf<Float, Float> abstractC10688vf5 = this.f31645e;
        if (abstractC10688vf5 != null) {
            this.f31664z.setStrokeWidth(abstractC10688vf5.mo52449mj().floatValue());
            return;
        }
        AbstractC10688vf<Float, Float> abstractC10688vf6 = this.f31656p;
        if (abstractC10688vf6 != null) {
            this.f31664z.setStrokeWidth(abstractC10688vf6.mo52449mj().floatValue());
        } else {
            this.f31664z.setStrokeWidth(c9748a.f43831fo * C8084fo.m36265vf());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00eb A[LOOP:0: B:52:0x00e9->B:53:0x00eb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147 A[LOOP:1: B:59:0x0141->B:61:0x0147, LOOP_END] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m31928vf(C9748a c9748a, Matrix matrix, C9752t c9752t, Canvas canvas) {
        float fFloatValue;
        C8300c c8300cM38128pw;
        float fFloatValue2;
        PointF pointF;
        int iMin;
        int i;
        int i2;
        int i3;
        List<vf> listM31924vf;
        int i4;
        C8300c c8300cM38128pw2;
        String strM37947t;
        m31909h();
        AbstractC10688vf<Float, Float> abstractC10688vf = this.f31659td;
        if (abstractC10688vf != null) {
            fFloatValue = abstractC10688vf.mo52449mj().floatValue();
        } else if (!TextUtils.isEmpty(c9748a.f43839qa) && (c8300cM38128pw = this.f31644cz.m38128pw()) != null) {
            try {
                fFloatValue = Float.parseFloat(c8300cM38128pw.m37947t(m31979z(), c9748a.f43839qa));
            } catch (NumberFormatException unused) {
                fFloatValue = c9748a.f43840t;
            }
        } else {
            fFloatValue = c9748a.f43840t;
        }
        float f = fFloatValue / 100.0f;
        float fM36267vf = C8084fo.m36267vf(matrix);
        String str = this.f31653mg;
        if (TextUtils.isEmpty(str)) {
            str = c9748a.f43841vf;
            if (!TextUtils.isEmpty(c9748a.f43837lg) && (c8300cM38128pw2 = this.f31644cz.m38128pw()) != null && (strM37947t = c8300cM38128pw2.m37947t(m31979z(), c9748a.f43837lg)) != null) {
                str = strM37947t;
            }
        }
        List<String> listM31907a = m31907a(str);
        int size = listM31907a.size();
        float f2 = c9748a.f43834i / 10.0f;
        AbstractC10688vf<Float, Float> abstractC10688vf2 = this.f31661ww;
        if (abstractC10688vf2 != null) {
            fFloatValue2 = abstractC10688vf2.mo52449mj().floatValue();
        } else {
            AbstractC10688vf<Float, Float> abstractC10688vf3 = this.f31657pw;
            if (abstractC10688vf3 != null) {
                fFloatValue2 = abstractC10688vf3.mo52449mj().floatValue();
            }
            float f3 = f2;
            C9750i c9750i = c9748a.f43833h;
            pointF = c9748a.f43835ju;
            if (pointF != null || pointF.y <= 0.0f) {
                iMin = Integer.MAX_VALUE;
            } else {
                float fM36265vf = C8084fo.m36265vf();
                float f4 = c9748a.f43835ju.y;
                float f5 = c9748a.f43842w;
                float f6 = f5 * fM36265vf;
                if (f6 > 0.0f) {
                    float f7 = f4 - ((f5 * 0.6f) * fM36265vf);
                    if (f7 > 0.0f) {
                        iMin = ((int) (f7 / f6)) + 1;
                    }
                }
            }
            i = c9750i.f43856vf;
            if (i != 1) {
                i2 = 1;
            } else {
                if (i != 0) {
                    iMin = Math.min(i, iMin);
                }
                i2 = iMin;
            }
            int i5 = c9750i.f43855a;
            PointF pointF2 = c9748a.f43835ju;
            float f8 = pointF2 != null ? 0.0f : pointF2.x;
            ArrayList arrayList = new ArrayList();
            i3 = 0;
            while (i3 < size) {
                ArrayList arrayList2 = arrayList;
                arrayList2.addAll(m31923vf(listM31907a.get(i3), f8, c9752t, f, f3, true, Integer.MAX_VALUE, 0));
                i3++;
                arrayList = arrayList2;
                i2 = i2;
                i5 = i5;
                listM31907a = listM31907a;
            }
            ArrayList arrayList3 = arrayList;
            int i6 = i2;
            listM31924vf = arrayList3.size() > i6 ? arrayList3 : m31924vf((List<vf>) arrayList3, i6, i5, f8, c9752t, f, f3, true);
            for (i4 = 0; i4 < listM31924vf.size(); i4++) {
                vf vfVar = listM31924vf.get(i4);
                canvas.save();
                m31925vf(canvas, c9748a, i4, vfVar.f31668a);
                m31934vf(vfVar.f31669vf, c9748a, c9752t, canvas, fM36267vf, f, f3);
                canvas.restore();
            }
        }
        f2 += fFloatValue2;
        float f32 = f2;
        C9750i c9750i2 = c9748a.f43833h;
        pointF = c9748a.f43835ju;
        if (pointF != null) {
            iMin = Integer.MAX_VALUE;
        }
        i = c9750i2.f43856vf;
        if (i != 1) {
        }
        int i52 = c9750i2.f43855a;
        PointF pointF22 = c9748a.f43835ju;
        if (pointF22 != null) {
        }
        ArrayList arrayList4 = new ArrayList();
        i3 = 0;
        while (i3 < size) {
        }
        ArrayList arrayList32 = arrayList4;
        int i62 = i2;
        if (arrayList32.size() > i62) {
        }
        while (i4 < listM31924vf.size()) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31934vf(String str, C9748a c9748a, C9752t c9752t, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            C9749dt c9749dt = this.f31649jq.m38062lg().get(C9749dt.m46984vf(str.charAt(i), c9752t.m46991vf(), c9752t.m46990t()));
            if (c9749dt != null) {
                m31930vf(c9749dt, f2, c9748a, canvas);
                canvas.translate((((float) c9749dt.m46985a()) * f2 * C8084fo.m36265vf()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011f A[LOOP:0: B:54:0x011d->B:55:0x011f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0177 A[LOOP:1: B:61:0x0171->B:63:0x0177, LOOP_END] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m31929vf(C9748a c9748a, C9752t c9752t, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        PointF pointF;
        int iMin;
        int i;
        int i2;
        int size;
        int i3;
        List<vf> listM31924vf;
        int i4;
        m31909h();
        Typeface typefaceM31913vf = m31913vf(c9752t);
        if (typefaceM31913vf == null) {
            return;
        }
        C8300c c8300cM38128pw = this.f31644cz.m38128pw();
        String strM37947t = this.f31653mg;
        if (TextUtils.isEmpty(strM37947t)) {
            strM37947t = c9748a.f43841vf;
            if (c8300cM38128pw != null) {
                if (!TextUtils.isEmpty(c9748a.f43837lg)) {
                    String strM37947t2 = c8300cM38128pw.m37947t(m31979z(), c9748a.f43837lg);
                    if (strM37947t2 != null) {
                        strM37947t = strM37947t2;
                    }
                } else {
                    strM37947t = c8300cM38128pw.m37947t(m31979z(), strM37947t);
                }
            }
        }
        this.f31646fo.setTypeface(typefaceM31913vf);
        AbstractC10688vf<Float, Float> abstractC10688vf = this.f31659td;
        if (abstractC10688vf != null) {
            fFloatValue = abstractC10688vf.mo52449mj().floatValue();
        } else if (!TextUtils.isEmpty(c9748a.f43839qa) && c8300cM38128pw != null) {
            try {
                fFloatValue = Float.parseFloat(c8300cM38128pw.m37947t(m31979z(), c9748a.f43839qa));
            } catch (NumberFormatException unused) {
                fFloatValue = c9748a.f43840t;
            }
        } else {
            fFloatValue = c9748a.f43840t;
        }
        this.f31646fo.setTextSize(C8084fo.m36265vf() * fFloatValue);
        this.f31664z.setTypeface(this.f31646fo.getTypeface());
        this.f31664z.setTextSize(this.f31646fo.getTextSize());
        float f = c9748a.f43834i / 10.0f;
        AbstractC10688vf<Float, Float> abstractC10688vf2 = this.f31661ww;
        if (abstractC10688vf2 != null) {
            fFloatValue2 = abstractC10688vf2.mo52449mj().floatValue();
        } else {
            AbstractC10688vf<Float, Float> abstractC10688vf3 = this.f31657pw;
            if (abstractC10688vf3 != null) {
                fFloatValue2 = abstractC10688vf3.mo52449mj().floatValue();
            }
            float fM36265vf = ((f * C8084fo.m36265vf()) * fFloatValue) / 100.0f;
            C9750i c9750i = c9748a.f43833h;
            pointF = c9748a.f43835ju;
            if (pointF != null || pointF.y <= 0.0f) {
                iMin = Integer.MAX_VALUE;
            } else {
                float fM36265vf2 = C8084fo.m36265vf();
                float f2 = c9748a.f43835ju.y;
                float f3 = c9748a.f43842w;
                float f4 = f3 * fM36265vf2;
                if (f4 > 0.0f) {
                    float f5 = f2 - ((f3 * 0.6f) * fM36265vf2);
                    if (f5 > 0.0f) {
                        iMin = ((int) (f5 / f4)) + 1;
                    }
                }
            }
            i = c9750i.f43856vf;
            if (i != 1) {
                i2 = 1;
            } else {
                if (i != 0) {
                    iMin = Math.min(i, iMin);
                }
                i2 = iMin;
            }
            List<String> listM31907a = m31907a(strM37947t);
            size = listM31907a.size();
            int i5 = c9750i.f43855a;
            PointF pointF2 = c9748a.f43835ju;
            float f6 = pointF2 != null ? 0.0f : pointF2.x;
            ArrayList arrayList = new ArrayList();
            i3 = 0;
            while (i3 < size) {
                ArrayList arrayList2 = arrayList;
                arrayList2.addAll(m31923vf(listM31907a.get(i3), f6, c9752t, 0.0f, fM36265vf, false, Integer.MAX_VALUE, 0));
                i3++;
                arrayList = arrayList2;
                size = size;
                i5 = i5;
            }
            ArrayList arrayList3 = arrayList;
            listM31924vf = arrayList3.size() > i2 ? arrayList3 : m31924vf((List<vf>) arrayList3, i2, i5, f6, c9752t, 0.0f, fM36265vf, false);
            for (i4 = 0; i4 < listM31924vf.size(); i4++) {
                vf vfVar = listM31924vf.get(i4);
                canvas.save();
                m31925vf(canvas, c9748a, i4, vfVar.f31668a);
                m31933vf(vfVar.f31669vf, c9748a, canvas, fM36265vf);
                canvas.restore();
            }
        }
        f += fFloatValue2;
        float fM36265vf3 = ((f * C8084fo.m36265vf()) * fFloatValue) / 100.0f;
        C9750i c9750i2 = c9748a.f43833h;
        pointF = c9748a.f43835ju;
        if (pointF != null) {
            iMin = Integer.MAX_VALUE;
        }
        i = c9750i2.f43856vf;
        if (i != 1) {
        }
        List<String> listM31907a2 = m31907a(strM37947t);
        size = listM31907a2.size();
        int i52 = c9750i2.f43855a;
        PointF pointF22 = c9748a.f43835ju;
        if (pointF22 != null) {
        }
        ArrayList arrayList4 = new ArrayList();
        i3 = 0;
        while (i3 < size) {
        }
        ArrayList arrayList32 = arrayList4;
        if (arrayList32.size() > i2) {
        }
        while (i4 < listM31924vf.size()) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31925vf(Canvas canvas, C9748a c9748a, int i, float f) {
        PointF pointF = c9748a.f43836l;
        PointF pointF2 = c9748a.f43835ju;
        float fM36265vf = C8084fo.m36265vf();
        float f2 = (i * c9748a.f43842w * fM36265vf) + (pointF == null ? 0.0f : (c9748a.f43842w * 0.6f * fM36265vf) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.f31667vf[c9748a.f43830dt.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    /* JADX INFO: renamed from: com.byazt.dd.l$3, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 59, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE})
    public static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f31667vf;

        static {
            int[] iArr = new int[C9748a.vf.values().length];
            f31667vf = iArr;
            try {
                iArr[C9748a.vf.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31667vf[C9748a.vf.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31667vf[C9748a.vf.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private Typeface m31913vf(C9752t c9752t) {
        Typeface typefaceMo52449mj;
        AbstractC10688vf<Typeface, Typeface> abstractC10688vf = this.f31663yz;
        if (abstractC10688vf != null && (typefaceMo52449mj = abstractC10688vf.mo52449mj()) != null) {
            return typefaceMo52449mj;
        }
        Typeface typefaceM38138vf = this.f31644cz.m38138vf(c9752t);
        return typefaceM38138vf != null ? typefaceM38138vf : c9752t.m46989dt();
    }

    /* JADX INFO: renamed from: a */
    private List<String> m31907a(String str) {
        return Arrays.asList(str.replaceAll(HTTP.CRLF, "\r").replaceAll(TLogConstant.ROW_SEPARATOR, "\r").replaceAll("\n", "\r").split("\r"));
    }

    /* JADX INFO: renamed from: vf */
    private void m31933vf(String str, C9748a c9748a, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strM31917vf = m31917vf(str, length);
            length += strM31917vf.length();
            m31932vf(strM31917vf, c9748a, canvas);
            canvas.translate(this.f31646fo.measureText(strM31917vf) + f, 0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0121 A[SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<vf> m31923vf(String str, float f, C9752t c9752t, float f2, float f3, boolean z, int i, int i2) {
        float fMeasureText;
        float f4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = i;
        int i8 = this.f31652lg;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float fMeasureText2 = 0.0f;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z2 = false;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (z) {
                C9749dt c9749dt = this.f31649jq.m38062lg().get(C9749dt.m46984vf(cCharAt, c9752t.m46991vf(), c9752t.m46990t()));
                if (c9749dt != null) {
                    fMeasureText = ((float) c9749dt.m46985a()) * f2 * C8084fo.m36265vf();
                } else {
                    f4 = f6;
                    i3 = i11;
                    i4 = i7;
                    i11 = i3 + 1;
                    i7 = i4;
                    f6 = f4;
                }
            } else {
                fMeasureText = this.f31646fo.measureText(str.substring(i11, i11 + 1));
            }
            float f7 = fMeasureText + f3;
            f4 = cCharAt == ' ' ? f7 : f6;
            float f8 = f5 + f7;
            int i12 = i9 + 1;
            boolean z3 = i12 >= i7;
            if (f <= 0.0f || f8 < f || cCharAt == ' ') {
                i3 = i11;
                i4 = i7;
                i10 = i10;
                f5 = f8;
            } else {
                if (!z3) {
                    i5 = i12;
                    i6 = i10;
                } else if (i2 == 3) {
                    String strM31919vf = m31919vf(str, i10, f, c9752t, f2, f3, z);
                    if (strM31919vf != null) {
                        m31910lg().m31938vf(strM31919vf, f);
                        return this.f31648h.subList(i8, this.f31652lg);
                    }
                    i6 = i10;
                    i5 = i12;
                } else {
                    if (!z2) {
                        fMeasureText2 = z ? 3.0f * f7 : this.f31646fo.measureText("...") + (2.0f * f3);
                        z2 = true;
                    }
                    i6 = i10;
                    i5 = i12;
                    i3 = i11;
                    String strM31918vf = m31918vf(str, i10, f, fMeasureText2, c9752t, f2, f3, z, i2);
                    if (strM31918vf != null) {
                        m31910lg().m31938vf(strM31918vf, f);
                        return this.f31648h.subList(i8, this.f31652lg);
                    }
                    m31910lg().m31938vf(str.substring(i6, i3).trim(), (f8 - f7) - ((r2.length() - r1.length()) * f4));
                    i4 = i;
                    i9 = i5;
                    if (i9 < i4) {
                        return this.f31648h.subList(i8, this.f31652lg);
                    }
                    i10 = i3;
                    f5 = f7;
                }
                i3 = i11;
                m31910lg().m31938vf(str.substring(i6, i3).trim(), (f8 - f7) - ((r2.length() - r1.length()) * f4));
                i4 = i;
                i9 = i5;
                if (i9 < i4) {
                }
            }
            i11 = i3 + 1;
            i7 = i4;
            f6 = f4;
        }
        int i13 = i10;
        if (f5 > 0.0f) {
            m31910lg().m31938vf(str.substring(i13), f5);
        }
        return this.f31648h.subList(i8, this.f31652lg);
    }

    /* JADX INFO: renamed from: vf */
    private String m31918vf(String str, int i, float f, float f2, C9752t c9752t, float f3, float f4, boolean z, int i2) {
        if (i2 == 3) {
            return m31919vf(str, i, f, c9752t, f3, f4, z);
        }
        float f5 = f - f2;
        if (f5 <= 0.0f) {
            return null;
        }
        String strSubstring = str.substring(i);
        if (i2 == 0) {
            return m31914vf(strSubstring, f5, f2, c9752t, f3, f4, z);
        }
        if (i2 == 1) {
            return m31906a(strSubstring, f5, f2, c9752t, f3, f4, z);
        }
        if (i2 == 2) {
            return m31911t(strSubstring, f5, f2, c9752t, f3, f4, z);
        }
        return m31914vf(strSubstring, f5, f2, c9752t, f3, f4, z);
    }

    /* JADX INFO: renamed from: vf */
    private String m31919vf(String str, int i, float f, C9752t c9752t, float f2, float f3, boolean z) {
        String strSubstring = str.substring(i);
        float fM31912vf = 0.0f;
        int i2 = 0;
        int i3 = 0;
        while (i2 < strSubstring.length()) {
            fM31912vf += m31912vf(strSubstring.charAt(i2), c9752t, f2, f3, z);
            if (fM31912vf > f) {
                break;
            }
            i3 = i2 + 1;
            i2 = i3;
        }
        return strSubstring.substring(0, i3);
    }

    /* JADX INFO: renamed from: vf */
    private String m31914vf(String str, float f, float f2, C9752t c9752t, float f3, float f4, boolean z) {
        float fM31912vf = 0.0f;
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            fM31912vf += m31912vf(str.charAt(i), c9752t, f3, f4, z);
            if (fM31912vf > f) {
                break;
            }
            i2 = i + 1;
            i = i2;
        }
        return str.substring(0, i2) + "...";
    }

    /* JADX INFO: renamed from: a */
    private String m31906a(String str, float f, float f2, C9752t c9752t, float f3, float f4, boolean z) {
        int i;
        int length = str.length();
        int length2 = str.length() - 1;
        float fM31912vf = 0.0f;
        while (true) {
            int i2 = length2;
            i = length;
            length = i2;
            if (length < 0) {
                break;
            }
            fM31912vf += m31912vf(str.charAt(length), c9752t, f3, f4, z);
            if (fM31912vf > f) {
                break;
            }
            length2 = length - 1;
        }
        return "..." + str.substring(i);
    }

    /* JADX INFO: renamed from: t */
    private String m31911t(String str, float f, float f2, C9752t c9752t, float f3, float f4, boolean z) {
        if (str.length() <= 1) {
            return str + "...";
        }
        float f5 = f / 2.0f;
        float fM31912vf = 0.0f;
        float f6 = 0.0f;
        int i = 0;
        int i2 = 0;
        while (i < str.length() / 2) {
            float fM31912vf2 = m31912vf(str.charAt(i), c9752t, f3, f4, z) + f6;
            if (fM31912vf2 > f5) {
                break;
            }
            i2 = i + 1;
            i = i2;
            f6 = fM31912vf2;
        }
        float f7 = f - f6;
        int length = str.length();
        for (int length2 = str.length() - 1; length2 >= str.length() / 2; length2--) {
            fM31912vf += m31912vf(str.charAt(length2), c9752t, f3, f4, z);
            if (fM31912vf > f7) {
                break;
            }
            length = length2;
        }
        if (i2 == 0 || length == str.length()) {
            return m31914vf(str, f, f2, c9752t, f3, f4, z);
        }
        return str.substring(0, i2) + "..." + str.substring(length);
    }

    /* JADX INFO: renamed from: vf */
    private float m31912vf(char c, C9752t c9752t, float f, float f2, boolean z) {
        float fMeasureText;
        if (z) {
            C9749dt c9749dt = this.f31649jq.m38062lg().get(C9749dt.m46984vf(c, c9752t.m46991vf(), c9752t.m46990t()));
            if (c9749dt == null) {
                return 0.0f;
            }
            fMeasureText = ((float) c9749dt.m46985a()) * f * C8084fo.m36265vf();
        } else {
            fMeasureText = this.f31646fo.measureText(String.valueOf(c));
        }
        return fMeasureText + f2;
    }

    /* JADX INFO: renamed from: h */
    private void m31909h() {
        this.f31652lg = 0;
    }

    /* JADX INFO: renamed from: lg */
    private vf m31910lg() {
        if (this.f31652lg >= this.f31648h.size()) {
            this.f31648h.add(new vf());
        }
        List<vf> list = this.f31648h;
        int i = this.f31652lg;
        this.f31652lg = i + 1;
        return list.get(i);
    }

    /* JADX INFO: renamed from: vf */
    private void m31930vf(C9749dt c9749dt, float f, C9748a c9748a, Canvas canvas) {
        List<C8966dt> listM31922vf = m31922vf(c9749dt);
        for (int i = 0; i < listM31922vf.size(); i++) {
            Path pathMo41997dt = listM31922vf.get(i).mo41997dt();
            pathMo41997dt.computeBounds(this.f31662y, false);
            this.f31647g.reset();
            this.f31647g.preTranslate(0.0f, (-c9748a.f43838mj) * C8084fo.m36265vf());
            this.f31647g.preScale(f, f);
            pathMo41997dt.transform(this.f31647g);
            if (c9748a.f43844z) {
                m31926vf(pathMo41997dt, this.f31646fo, canvas);
                m31926vf(pathMo41997dt, this.f31664z, canvas);
            } else {
                m31926vf(pathMo41997dt, this.f31664z, canvas);
                m31926vf(pathMo41997dt, this.f31646fo, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31926vf(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: renamed from: vf */
    private void m31932vf(String str, C9748a c9748a, Canvas canvas) {
        if (c9748a.f43844z) {
            m31931vf(str, this.f31646fo, canvas);
            m31931vf(str, this.f31664z, canvas);
        } else {
            m31931vf(str, this.f31664z, canvas);
            m31931vf(str, this.f31646fo, canvas);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31931vf(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* JADX INFO: renamed from: vf */
    private List<C8966dt> m31922vf(C9749dt c9749dt) {
        if (this.f31651l.containsKey(c9749dt)) {
            return this.f31651l.get(c9749dt);
        }
        List<C8441qa> listM46986vf = c9749dt.m46986vf();
        int size = listM46986vf.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new C8966dt(this.f31644cz, this, listM46986vf.get(i), this.f31649jq));
        }
        this.f31651l.put(c9749dt, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private String m31917vf(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m31908a(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.f31650ju.indexOfKey(j) >= 0) {
            return this.f31650ju.get(j);
        }
        this.f31654mj.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.f31654mj.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.f31654mj.toString();
        this.f31650ju.put(j, string);
        return string;
    }

    /* JADX INFO: renamed from: a */
    private boolean m31908a(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    /* JADX INFO: renamed from: vf */
    private List<vf> m31924vf(List<vf> list, int i, int i2, float f, C9752t c9752t, float f2, float f3, boolean z) {
        int i3;
        int i4;
        String strM31916vf;
        ArrayList arrayList = new ArrayList();
        if (i == 1) {
            String strM31920vf = m31920vf(list);
            if (i2 == 3) {
                strM31916vf = m31915vf(strM31920vf, f, c9752t, f2, f3, z);
            } else {
                strM31916vf = m31916vf(strM31920vf, f, c9752t, f2, f3, z, i2);
            }
            vf vfVarM31910lg = m31910lg();
            vfVarM31910lg.m31938vf(strM31916vf, f);
            arrayList.add(vfVarM31910lg);
        } else {
            int i5 = 0;
            if (i2 == 0) {
                while (true) {
                    i3 = i - 1;
                    if (i5 >= i3) {
                        break;
                    }
                    arrayList.add(list.get(i5));
                    i5++;
                }
                String strM31916vf2 = m31916vf(m31921vf(list, i3, list.size()), f, c9752t, f2, f3, z, 0);
                vf vfVarM31910lg2 = m31910lg();
                vfVarM31910lg2.m31938vf(strM31916vf2, f);
                arrayList.add(vfVarM31910lg2);
            } else if (i2 == 1) {
                int i6 = i - 1;
                String strM31916vf3 = m31916vf(m31921vf(list, 0, list.size() - i6), f, c9752t, f2, f3, z, 1);
                vf vfVarM31910lg3 = m31910lg();
                vfVarM31910lg3.m31938vf(strM31916vf3, f);
                arrayList.add(vfVarM31910lg3);
                for (int size = list.size() - i6; size < list.size(); size++) {
                    arrayList.add(list.get(size));
                }
            } else if (i2 == 2) {
                int i7 = i / 2;
                while (i5 < i7) {
                    arrayList.add(list.get(i5));
                    i5++;
                }
                int i8 = (i - i7) - 1;
                int size2 = list.size() - i8;
                if (size2 <= i7) {
                    size2 = list.size();
                }
                String strM31916vf4 = m31916vf(m31921vf(list, i7, size2), f, c9752t, f2, f3, z, 2);
                vf vfVarM31910lg4 = m31910lg();
                vfVarM31910lg4.m31938vf(strM31916vf4, f);
                arrayList.add(vfVarM31910lg4);
                for (int size3 = list.size() - i8; size3 < list.size(); size3++) {
                    arrayList.add(list.get(size3));
                }
            } else if (i2 != 3) {
                while (true) {
                    i4 = i - 1;
                    if (i5 >= i4) {
                        break;
                    }
                    arrayList.add(list.get(i5));
                    i5++;
                }
                String strM31916vf5 = m31916vf(m31921vf(list, i4, list.size()), f, c9752t, f2, f3, z, 0);
                vf vfVarM31910lg5 = m31910lg();
                vfVarM31910lg5.m31938vf(strM31916vf5, f);
                arrayList.add(vfVarM31910lg5);
            } else {
                while (i5 < i) {
                    arrayList.add(list.get(i5));
                    i5++;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private String m31920vf(List<vf> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<vf> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().f31669vf);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private String m31921vf(List<vf> list, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        while (i < i2 && i < list.size()) {
            sb.append(list.get(i).f31669vf);
            i++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private String m31916vf(String str, float f, C9752t c9752t, float f2, float f3, boolean z, int i) {
        float fMeasureText;
        if (z) {
            C9749dt c9749dt = this.f31649jq.m38062lg().get(C9749dt.m46984vf(str.length() > 0 ? str.charAt(0) : ' ', c9752t.m46991vf(), c9752t.m46990t()));
            fMeasureText = (c9749dt != null ? (((float) c9749dt.m46985a()) * f2 * C8084fo.m36265vf()) + f3 : 10.0f) * 3.0f;
        } else {
            fMeasureText = this.f31646fo.measureText("...") + (2.0f * f3);
        }
        String strM31918vf = m31918vf(str, 0, f, fMeasureText, c9752t, f2, f3, z, i);
        return strM31918vf != null ? strM31918vf : str;
    }

    /* JADX INFO: renamed from: vf */
    private String m31915vf(String str, float f, C9752t c9752t, float f2, float f3, boolean z) {
        return m31919vf(str, 0, f, c9752t, f2, f3, z);
    }

    /* JADX INFO: renamed from: vf */
    public void m31935vf(String str) {
        this.f31653mg = str;
    }

    /* JADX INFO: renamed from: com.byazt.dd.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 59, 846})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public float f31668a;

        /* JADX INFO: renamed from: vf */
        public String f31669vf;

        private vf() {
            this.f31669vf = "";
            this.f31668a = 0.0f;
        }

        /* JADX INFO: renamed from: vf */
        public void m31938vf(String str, float f) {
            this.f31669vf = str;
            this.f31668a = f;
        }
    }
}
