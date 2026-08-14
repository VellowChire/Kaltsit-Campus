package com.beizi.fusion;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.beizi.fusion.AbstractC6318jn;
import com.beizi.fusion.AbstractC6556rm;
import com.beizi.fusion.InterfaceC6282ie;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout.LayoutModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout.par.LayoutParamModel;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.bm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6094bm implements InterfaceC6282ie {

    /* JADX INFO: renamed from: a */
    private final LayoutModel f23276a;

    /* JADX INFO: renamed from: b */
    private final C6009am f23277b;

    /* JADX INFO: renamed from: c */
    private final Context f23278c;

    /* JADX INFO: renamed from: d */
    private final Map f23279d;

    /* JADX INFO: renamed from: e */
    private final String f23280e;

    /* JADX INFO: renamed from: f */
    private int f23281f;

    /* JADX INFO: renamed from: g */
    private int f23282g;

    /* JADX INFO: renamed from: h */
    private int f23283h;

    /* JADX INFO: renamed from: i */
    private int f23284i;

    /* JADX INFO: renamed from: j */
    private int f23285j;

    /* JADX INFO: renamed from: k */
    private int f23286k;

    /* JADX INFO: renamed from: m */
    private RelativeLayout.LayoutParams f23288m;

    /* JADX INFO: renamed from: n */
    private int f23289n;

    /* JADX INFO: renamed from: o */
    private int f23290o;

    /* JADX INFO: renamed from: p */
    private int f23291p;

    /* JADX INFO: renamed from: q */
    private int f23292q;

    /* JADX INFO: renamed from: t */
    private InterfaceC6282ie.a f23295t;

    /* JADX INFO: renamed from: l */
    private boolean f23287l = false;

    /* JADX INFO: renamed from: r */
    private InterfaceC6111cb f23293r = null;

    /* JADX INFO: renamed from: s */
    private boolean f23294s = false;

    /* JADX INFO: renamed from: u */
    private boolean f23296u = false;

    /* JADX INFO: renamed from: com.beizi.fusion.bm$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m20267a(Context context, TextView textView) {
            if (textView == null) {
                return 0;
            }
            int lineCount = textView.getLineCount() > 0 ? textView.getLineCount() : 1;
            float lineSpacingExtra = textView.getLineSpacingExtra();
            float lineSpacingMultiplier = textView.getLineSpacingMultiplier();
            Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
            return ((fontMetricsInt.bottom - fontMetricsInt.top) * lineCount) + (AbstractC6318jn.a.m22449a(context, lineSpacingExtra * lineSpacingMultiplier) * (lineCount >= 1 ? lineCount - 1 : 0));
        }
    }

    public C6094bm(Context context, LayoutModel layoutModel, C6009am c6009am, String str) {
        this.f23278c = context;
        this.f23276a = layoutModel;
        this.f23277b = c6009am;
        this.f23280e = str;
        this.f23279d = c6009am.m19558i();
    }

    /* JADX INFO: renamed from: c */
    private void m20247c(LayoutParamModel layoutParamModel, String str, RelativeLayout.LayoutParams layoutParams) {
        float fM24047k;
        InterfaceC6111cb interfaceC6111cb;
        int iM24045i;
        if (layoutParamModel != null) {
            String size = layoutParamModel.getSize();
            String reference = layoutParamModel.getReference();
            String layout = layoutParamModel.getLayout();
            int iMo20263f = 0;
            if (TextUtils.isEmpty(size)) {
                fM24047k = 1.0f;
            } else if (AbstractC6531qo.m24042f(size)) {
                fM24047k = AbstractC6531qo.m24047k(size);
            } else {
                iMo20263f = Math.abs(AbstractC6318jn.a.m22449a(this.f23278c, AbstractC6531qo.m24045i(size)));
                AbstractC6556rm.m24199f("RenderParams", str + " 设置定值 " + iMo20263f);
                fM24047k = 1.0f;
            }
            if ("own".equalsIgnoreCase(reference)) {
                AbstractC6556rm.m24198e("RenderParams", str + "不应该传入 own reference...");
                return;
            }
            if (AtomString.ATOM_super.equalsIgnoreCase(reference)) {
                if (str.equalsIgnoreCase(layout)) {
                    if (AbstractC6531qo.m24042f(size) && this.f23290o > 0) {
                        iMo20263f = (int) (Math.abs(fM24047k) * this.f23290o);
                        AbstractC6556rm.m24199f("RenderParams", str + " 根据父布局百分比计算 " + iMo20263f);
                    }
                    if ("top".equalsIgnoreCase(str)) {
                        this.f23282g = iMo20263f;
                        AbstractC6556rm.m24199f("RenderParams", str + " 追加 ALIGN_PARENT_TOP");
                        layoutParams.addRule(10, -1);
                    }
                    if ("bottom".equalsIgnoreCase(str)) {
                        this.f23281f = iMo20263f;
                        AbstractC6556rm.m24199f("RenderParams", str + " 追加 ALIGN_PARENT_BOTTOM");
                        layoutParams.addRule(12, -1);
                        return;
                    }
                    return;
                }
                return;
            }
            Map map = this.f23279d;
            if (map == null || !map.containsKey(reference) || (interfaceC6111cb = (InterfaceC6111cb) this.f23279d.get(reference)) == null || (iM24045i = AbstractC6531qo.m24045i(interfaceC6111cb.mo19549b())) <= 0) {
                return;
            }
            if ("top".equalsIgnoreCase(str)) {
                if (AbstractC6531qo.m24042f(size)) {
                    iMo20263f = (int) ((fM24047k + 1.0f) * interfaceC6111cb.mo19546a().mo20257b());
                    AbstractC6556rm.m24199f("RenderParams", str + " 根据其他view右边距计算 " + iMo20263f);
                }
                this.f23282g = iMo20263f;
                if ("bottom".equalsIgnoreCase(layout)) {
                    AbstractC6556rm.m24199f("RenderParams", str + " 追加 BELOW " + iM24045i);
                    layoutParams.addRule(3, iM24045i);
                    AbstractC6556rm.m24199f("RenderParams", "设置above的节点 " + interfaceC6111cb);
                    this.f23293r = interfaceC6111cb;
                }
                if ("top".equalsIgnoreCase(layout)) {
                    AbstractC6556rm.m24199f("RenderParams", str + " 追加 ALIGN_TOP " + iM24045i);
                    if (reference.equals(this.f23280e)) {
                        layoutParams.addRule(10, -1);
                    } else {
                        layoutParams.addRule(6, iM24045i);
                    }
                }
            }
            if ("bottom".equalsIgnoreCase(str)) {
                if (AbstractC6531qo.m24042f(size)) {
                    iMo20263f = (int) ((fM24047k + 1.0f) * interfaceC6111cb.mo19546a().mo20263f());
                }
                this.f23281f = iMo20263f;
                if ("bottom".equalsIgnoreCase(layout)) {
                    AbstractC6556rm.m24199f("RenderParams", str + " 追加 ALIGN_BOTTOM " + iM24045i);
                    if (reference.equals(this.f23280e)) {
                        layoutParams.addRule(12, -1);
                    } else {
                        layoutParams.addRule(8, iM24045i);
                    }
                }
                if ("top".equalsIgnoreCase(layout)) {
                    AbstractC6556rm.m24199f("RenderParams", str + " 追加 ABOVE " + iM24045i);
                    layoutParams.addRule(2, iM24045i);
                    AbstractC6556rm.m24199f("RenderParams", "设置below的节点 " + interfaceC6111cb);
                    this.f23293r = interfaceC6111cb;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m20249e(int i) {
        return i <= 0;
    }

    /* JADX INFO: renamed from: j */
    private void m20250j() {
        if (this.f23286k < 0) {
            this.f23286k = -2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m20251k() {
        int i;
        AbstractC6556rm.m24199f("RenderParams", "尝试根据[素材]计算高度...");
        int i2 = 0;
        if (this.f23277b.mo19552c()) {
            int i3 = this.f23291p;
            if (i3 > 0 && (i = this.f23292q) > 0) {
                int iM20248d = m20248d((int) (i * (this.f23285j / (i3 * 1.0f))));
                AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + " 主要资源view计算..." + this.f23286k + " calculate " + iM20248d);
                if (this.f23290o <= 0 || !this.f23276a.isAutoHeight()) {
                    i2 = iM20248d;
                } else {
                    AbstractC6556rm.m24199f("RenderParams", "容器高度固定时, 计算缩小的尺寸..." + this.f23293r);
                    InterfaceC6111cb interfaceC6111cb = this.f23293r;
                    if (interfaceC6111cb != null) {
                        int iMo20253a = this.f23290o - interfaceC6111cb.mo19546a().mo20253a();
                        if (iMo20253a > 0) {
                            if (iMo20253a < iM20248d) {
                                i2 = iMo20253a;
                            }
                        }
                    }
                }
                AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + " 高度根据素材计算 " + i2);
                return i2;
            }
        } else {
            Object objMo19553d = this.f23277b.mo19553d();
            if (objMo19553d instanceof TextView) {
                return m20248d(a.m20267a(this.f23278c, (TextView) objMo19553d));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    private int m20252l() {
        AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + " 开始根据[展开]计算...");
        this.f23296u = true;
        List listM19557h = this.f23277b.m19557h();
        if (listM19557h != null && !listM19557h.isEmpty()) {
            int size = listM19557h.size();
            int[] iArr = new int[size];
            for (int i = 0; i < listM19557h.size(); i++) {
                iArr[i] = ((InterfaceC6111cb) listM19557h.get(i)).mo19546a().mo20253a();
            }
            Arrays.sort(iArr);
            int i2 = iArr[size - 1];
            if (i2 > 0) {
                return i2;
            }
        }
        return 0;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: a */
    public void mo20254a(int i) {
        LayoutModel layoutModel = this.f23276a;
        if (layoutModel != null) {
            m20241a(layoutModel.getMarginTop(), "top", this.f23288m, i);
            m20241a(this.f23276a.getMarginBottom(), "bottom", this.f23288m, i);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: b */
    public int mo20257b() {
        if (!this.f23287l) {
            mo20259c();
        }
        return this.f23282g;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: d */
    public int mo20261d() {
        if (!this.f23287l) {
            mo20259c();
        }
        return this.f23286k;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: e */
    public int mo20262e() {
        if (!this.f23287l) {
            mo20259c();
        }
        return this.f23284i;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: f */
    public int mo20263f() {
        if (!this.f23287l) {
            mo20259c();
        }
        return this.f23281f;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: g */
    public int mo20264g() {
        if (!this.f23287l) {
            mo20259c();
        }
        return this.f23283h;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: h */
    public int mo20265h() {
        if (!this.f23287l) {
            mo20259c();
        }
        return this.f23285j;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: i */
    public RelativeLayout.LayoutParams mo20266i() {
        RelativeLayout.LayoutParams layoutParams = this.f23288m;
        layoutParams.width = this.f23285j;
        layoutParams.height = this.f23286k;
        layoutParams.topMargin = this.f23282g;
        layoutParams.rightMargin = this.f23284i;
        layoutParams.bottomMargin = this.f23281f;
        layoutParams.leftMargin = this.f23283h;
        if (AbstractC6556rm.m24194a(AbstractC6556rm.a.LOG_LEVEL_RENDER)) {
            AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + " 最后的计算结果: 宽: " + this.f23288m.width + " 高: " + this.f23288m.height + " 左边距: " + this.f23288m.leftMargin + " 上边距: " + this.f23288m.topMargin + " 右边距: " + this.f23288m.rightMargin + " 下边距: " + this.f23288m.bottomMargin);
        }
        return this.f23288m;
    }

    /* JADX INFO: renamed from: a */
    private void m20241a(LayoutParamModel layoutParamModel, String str, RelativeLayout.LayoutParams layoutParams, int i) {
        if (layoutParamModel != null) {
            String size = layoutParamModel.getSize();
            String reference = layoutParamModel.getReference();
            String layout = layoutParamModel.getLayout();
            if (TextUtils.isEmpty(size) || !AbstractC6531qo.m24042f(size)) {
                return;
            }
            float fM24047k = AbstractC6531qo.m24047k(size);
            if (AtomString.ATOM_super.equalsIgnoreCase(reference) && str.equalsIgnoreCase(layout)) {
                int iAbs = (!AbstractC6531qo.m24042f(size) || i <= 0) ? 0 : (int) (Math.abs(fM24047k) * i);
                if ("top".equalsIgnoreCase(str)) {
                    layoutParams.topMargin = iAbs;
                }
                if ("bottom".equalsIgnoreCase(str)) {
                    layoutParams.bottomMargin = iAbs;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20245b(LayoutParamModel layoutParamModel, String str, RelativeLayout.LayoutParams layoutParams) throws C6796yl {
        float fM24047k;
        int iMo20264g;
        InterfaceC6111cb interfaceC6111cb;
        int iM24045i;
        if (layoutParamModel == null) {
            return;
        }
        String size = layoutParamModel.getSize();
        String reference = layoutParamModel.getReference();
        String layout = layoutParamModel.getLayout();
        if (TextUtils.isEmpty(size)) {
            fM24047k = 1.0f;
        } else if (AbstractC6531qo.m24042f(size)) {
            fM24047k = AbstractC6531qo.m24047k(size);
        } else {
            int iAbs = Math.abs(AbstractC6318jn.a.m22449a(this.f23278c, AbstractC6531qo.m24045i(size)));
            AbstractC6556rm.m24199f("RenderParams", str + " 设置定值 " + iAbs);
            iMo20264g = iAbs;
            fM24047k = 1.0f;
            if (!"own".equalsIgnoreCase(reference)) {
                AbstractC6556rm.m24198e("RenderParams", str + "不应该传入 own reference...");
                return;
            }
            if (AtomString.ATOM_super.equalsIgnoreCase(reference)) {
                if (str.equalsIgnoreCase(layout)) {
                    if (AbstractC6531qo.m24042f(size)) {
                        iMo20264g = (int) (Math.abs(fM24047k) * this.f23289n);
                        AbstractC6556rm.m24199f("RenderParams", str + " 根据父布局百分比计算 " + iMo20264g);
                    }
                    if ("right".equalsIgnoreCase(str)) {
                        this.f23284i = iMo20264g;
                        AbstractC6556rm.m24199f("RenderParams", str + " 追加 ALIGN_PARENT_RIGHT");
                        layoutParams.addRule(11, -1);
                    }
                    if ("left".equalsIgnoreCase(str)) {
                        this.f23283h = iMo20264g;
                        AbstractC6556rm.m24199f("RenderParams", str + " 追加 ALIGN_PARENT_LEFT");
                        layoutParams.addRule(9, -1);
                        return;
                    }
                    return;
                }
                throw new C6796yl("左右交叉... 无法渲染...");
            }
            Map map = this.f23279d;
            if (map == null || !map.containsKey(reference) || (interfaceC6111cb = (InterfaceC6111cb) this.f23279d.get(reference)) == null || (iM24045i = AbstractC6531qo.m24045i(interfaceC6111cb.mo19549b())) <= 0) {
                return;
            }
            if ("right".equalsIgnoreCase(str)) {
                if (AbstractC6531qo.m24042f(size)) {
                    iMo20264g = (int) ((fM24047k + 1.0f) * interfaceC6111cb.mo19546a().mo20262e());
                    AbstractC6556rm.m24199f("RenderParams", str + " 根据其他view右边距计算 " + iMo20264g);
                }
                this.f23284i = iMo20264g;
                if ("right".equalsIgnoreCase(layout)) {
                    AbstractC6556rm.m24199f("RenderParams", str + " 追加 ALIGN_RIGHT " + iM24045i);
                    if (reference.equals(this.f23280e)) {
                        layoutParams.addRule(11, -1);
                    } else {
                        layoutParams.addRule(7, iM24045i);
                    }
                }
                if ("left".equalsIgnoreCase(layout)) {
                    AbstractC6556rm.m24199f("RenderParams", str + " 追加 LEFT_OF " + iM24045i);
                    layoutParams.addRule(0, iM24045i);
                }
            }
            if ("left".equalsIgnoreCase(str)) {
                if (AbstractC6531qo.m24042f(size)) {
                    iMo20264g = (int) ((fM24047k + 1.0f) * interfaceC6111cb.mo19546a().mo20264g());
                    AbstractC6556rm.m24199f("RenderParams", str + " 根据其他view左边距计算 " + iMo20264g);
                }
                this.f23283h = iMo20264g;
                if ("left".equalsIgnoreCase(layout)) {
                    AbstractC6556rm.m24199f("RenderParams", str + " 追加 ALIGN_LEFT " + iM24045i);
                    if (reference.equals(this.f23280e)) {
                        layoutParams.addRule(9, -1);
                    } else {
                        layoutParams.addRule(5, iM24045i);
                    }
                }
                if ("right".equalsIgnoreCase(layout)) {
                    AbstractC6556rm.m24199f("RenderParams", str + " 追加 RIGHT_OF " + iM24045i);
                    layoutParams.addRule(1, iM24045i);
                    return;
                }
                return;
            }
            return;
        }
        iMo20264g = 0;
        if (!"own".equalsIgnoreCase(reference)) {
        }
    }

    /* JADX INFO: renamed from: d */
    private int m20248d(int i) {
        float fM24044h;
        float fM24044h2;
        if (!this.f23276a.isAutoHeight()) {
            return i;
        }
        AbstractC6556rm.m24199f("RenderParams", "当前节点, 高度自动调节, 需要根据最大, 最小值修正高度...");
        if (AbstractC6531qo.m24042f(this.f23276a.getMaxHeight())) {
            fM24044h = this.f23285j * AbstractC6531qo.m24047k(this.f23276a.getMaxHeight());
        } else {
            fM24044h = AbstractC6531qo.m24044h(this.f23276a.getMaxHeight());
        }
        if (AbstractC6531qo.m24042f(this.f23276a.getMinHeight())) {
            fM24044h2 = this.f23285j * AbstractC6531qo.m24047k(this.f23276a.getMinHeight());
        } else {
            fM24044h2 = AbstractC6531qo.m24044h(this.f23276a.getMinHeight());
        }
        AbstractC6556rm.m24199f("RenderParams", "当前节点, 高度自动调节, 最大高度: " + fM24044h + " 最小高度: " + fM24044h2 + " calculate " + i);
        StringBuilder sb = new StringBuilder();
        sb.append("parent width ");
        sb.append(this.f23289n);
        sb.append(" parent height ");
        sb.append(this.f23290o);
        AbstractC6556rm.m24199f("RenderParams", sb.toString());
        return i <= this.f23290o ? i : (fM24044h <= 0.0f || ((float) i) <= fM24044h) ? (fM24044h2 <= 0.0f || ((float) i) >= fM24044h2) ? i : (int) fM24044h2 : (int) fM24044h;
    }

    /* JADX INFO: renamed from: a */
    private void m20240a(LayoutParamModel layoutParamModel, String str, RelativeLayout.LayoutParams layoutParams) {
        if (layoutParamModel != null) {
            if ("x".equals(str)) {
                layoutParams.addRule(14, -1);
            }
            if ("y".equals(str)) {
                layoutParams.addRule(15, -1);
                String reference = layoutParamModel.getReference();
                if (TextUtils.isEmpty(reference) || ((InterfaceC6111cb) this.f23279d.get(reference)) == null) {
                    return;
                }
                layoutParams.addRule(4, AbstractC6531qo.m24045i(reference));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20239a(LayoutParamModel layoutParamModel) throws C6796yl {
        try {
            this.f23286k = m20246c(layoutParamModel);
        } catch (C6796yl unused) {
            this.f23286k = -2;
        }
        if (this.f23286k <= 0) {
            try {
                this.f23286k = m20251k();
            } catch (C6796yl unused2) {
                this.f23286k = -2;
            }
        }
        if (this.f23286k <= 0) {
            m20242a("temp");
            this.f23286k = m20252l();
        }
        try {
            m20250j();
            if (this.f23294s) {
                this.f23285j = (int) (AbstractC6531qo.m24047k(this.f23276a.getWidth().getSize()) * this.f23286k);
            }
            AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + " calculate self height " + this.f23286k);
        } catch (C6796yl unused3) {
            this.f23286k = -2;
            throw new C6796yl("高度无法修正...");
        }
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: a */
    public void mo20256a(InterfaceC6282ie.a aVar) {
        this.f23295t = aVar;
        if (this.f23277b.m19556g() > 0) {
            Iterator it = this.f23277b.m19557h().iterator();
            while (it.hasNext()) {
                ((InterfaceC6111cb) it.next()).mo19546a().mo20256a(this.f23295t);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20242a(String str) {
        List<InterfaceC6111cb> listM19557h = this.f23277b.m19557h();
        if (listM19557h == null || listM19557h.isEmpty()) {
            return;
        }
        for (InterfaceC6111cb interfaceC6111cb : listM19557h) {
            InterfaceC6282ie interfaceC6282ieMo19546a = interfaceC6111cb.mo19546a();
            if ("height".equalsIgnoreCase(str)) {
                interfaceC6282ieMo19546a.mo20260c(this.f23286k);
            }
            if ("width".equalsIgnoreCase(str)) {
                interfaceC6282ieMo19546a.mo20258b(this.f23285j);
            }
            if ("temp".equalsIgnoreCase(str) && interfaceC6111cb.mo19552c()) {
                interfaceC6282ieMo19546a.mo20260c(this.f23290o);
            }
            AbstractC6556rm.m24199f("RenderParams", interfaceC6111cb.mo19549b() + " 设置宽高 " + this.f23286k + TextNode.PADDING_TEXT + this.f23285j);
        }
    }

    /* JADX INFO: renamed from: c */
    private int m20246c(LayoutParamModel layoutParamModel) throws C6796yl {
        int iM22449a;
        InterfaceC6111cb interfaceC6111cb;
        AbstractC6556rm.m24199f("RenderParams", "尝试根据[model]计算高度...");
        if (layoutParamModel != null) {
            String size = layoutParamModel.getSize();
            String reference = layoutParamModel.getReference();
            String layout = layoutParamModel.getLayout();
            if (!TextUtils.isEmpty(size)) {
                if (AbstractC6531qo.m24042f(size)) {
                    float fM24047k = AbstractC6531qo.m24047k(size);
                    iM22449a = 0;
                    if ("own".equalsIgnoreCase(reference)) {
                        if ("width".equalsIgnoreCase(layout)) {
                            if (!this.f23294s) {
                                iM22449a = (int) (Math.abs(fM24047k) * this.f23285j);
                                AbstractC6556rm.m24199f("RenderParams", "高度根据[宽] * 百分比计算 " + Math.abs(fM24047k) + " : " + iM22449a);
                            } else {
                                throw new C6796yl("宽高相互依赖自身值...");
                            }
                        }
                    } else if (AtomString.ATOM_super.equalsIgnoreCase(reference)) {
                        if (this.f23290o > 0) {
                            int iAbs = (int) (Math.abs(fM24047k) * this.f23290o);
                            int i = this.f23282g;
                            int i2 = this.f23281f;
                            int i3 = iAbs + i + i2;
                            int i4 = this.f23289n;
                            iM22449a = i3 > i4 ? (i4 - i) - i2 : iAbs;
                            AbstractC6556rm.m24199f("RenderParams", "高度根据父布局[定高] * 百分比计算 " + Math.abs(fM24047k) + " : " + iM22449a);
                        }
                        int iM20243b = m20243b(layout);
                        if (iM20243b > 0) {
                            iM22449a = (int) (fM24047k * iM20243b);
                        }
                    } else {
                        Map map = this.f23279d;
                        if (map != null && map.get(reference) != null && (interfaceC6111cb = (InterfaceC6111cb) this.f23279d.get(reference)) != null) {
                            if ("width".equalsIgnoreCase(layout)) {
                                iM22449a = (int) (interfaceC6111cb.mo19546a().mo20265h() * Math.abs(fM24047k));
                                AbstractC6556rm.m24199f("RenderParams", "高度根据其他view[宽] * 百分比计算 " + Math.abs(fM24047k) + " : " + iM22449a);
                            }
                            if ("height".equalsIgnoreCase(layout)) {
                                iM22449a = (int) (interfaceC6111cb.mo19546a().mo20261d() * Math.abs(fM24047k));
                                AbstractC6556rm.m24199f("RenderParams", "高度根据其他view[高] * 百分比计算 " + Math.abs(fM24047k) + " : " + iM22449a);
                            }
                        }
                    }
                } else {
                    iM22449a = AbstractC6318jn.a.m22449a(this.f23278c, AbstractC6531qo.m24045i(size));
                    AbstractC6556rm.m24199f("RenderParams", "高度根据model固定值计算 " + iM22449a);
                }
                AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + " 高度根据model计算 " + iM22449a);
                return iM22449a;
            }
        }
        throw new C6796yl("height结构为空...");
    }

    /* JADX INFO: renamed from: b */
    private void m20244b(LayoutParamModel layoutParamModel) {
        InterfaceC6111cb interfaceC6111cb;
        if (layoutParamModel != null) {
            String size = layoutParamModel.getSize();
            String reference = layoutParamModel.getReference();
            String layout = layoutParamModel.getLayout();
            int iM22449a = -2;
            if (!TextUtils.isEmpty(size)) {
                if (AbstractC6531qo.m24042f(size)) {
                    float fM24047k = AbstractC6531qo.m24047k(size);
                    if ("own".equalsIgnoreCase(reference)) {
                        if ("height".equalsIgnoreCase(layout)) {
                            int i = this.f23286k;
                            if (i > 0) {
                                iM22449a = (int) (i * Math.abs(fM24047k));
                                AbstractC6556rm.m24199f("RenderParams", "宽度根据[定高] * 百分比计算 " + fM24047k + " : " + iM22449a);
                            } else {
                                AbstractC6556rm.m24198e("RenderParams", "宽度根据[高]计算, 但高度不定...");
                                this.f23294s = true;
                            }
                        }
                    } else if (AtomString.ATOM_super.equalsIgnoreCase(reference)) {
                        float fAbs = Math.abs(fM24047k);
                        int i2 = this.f23289n;
                        int i3 = (int) (fAbs * i2);
                        int i4 = this.f23283h;
                        int i5 = this.f23284i;
                        iM22449a = (i3 + i4) + i5 > i2 ? (i2 - i4) - i5 : i3;
                        AbstractC6556rm.m24199f("RenderParams", "宽度根据父布局 * 百分比计算 " + fM24047k + " : " + iM22449a);
                        int iM20243b = m20243b(layout);
                        if (iM20243b > 0) {
                            iM22449a = (int) (fM24047k * iM20243b);
                        }
                    } else {
                        Map map = this.f23279d;
                        if (map != null && map.get(reference) != null && (interfaceC6111cb = (InterfaceC6111cb) this.f23279d.get(reference)) != null) {
                            if ("width".equalsIgnoreCase(layout)) {
                                iM22449a = (int) (interfaceC6111cb.mo19546a().mo20265h() * Math.abs(fM24047k));
                                AbstractC6556rm.m24199f("RenderParams", "宽度根据其他view的[宽]计算 " + iM22449a);
                            }
                            if ("height".equalsIgnoreCase(layout)) {
                                iM22449a = (int) (interfaceC6111cb.mo19546a().mo20261d() * Math.abs(fM24047k));
                                AbstractC6556rm.m24199f("RenderParams", "宽度根据其他view的[高]计算 " + iM22449a);
                            }
                        }
                    }
                } else {
                    iM22449a = AbstractC6318jn.a.m22449a(this.f23278c, AbstractC6531qo.m24045i(size));
                    AbstractC6556rm.m24199f("RenderParams", "宽度根据model固定值计算 " + iM22449a);
                }
            }
            this.f23285j = iM22449a;
            return;
        }
        this.f23285j = (this.f23289n - this.f23283h) - this.f23284i;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: a */
    public int mo20253a() {
        if (!this.f23287l) {
            mo20259c();
        }
        int i = this.f23281f + this.f23282g + this.f23286k;
        InterfaceC6111cb interfaceC6111cb = this.f23293r;
        return interfaceC6111cb != null ? i + interfaceC6111cb.mo19546a().mo20253a() : i;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: a */
    public void mo20255a(int i, int i2) {
        this.f23291p = i;
        this.f23292q = i2;
    }

    /* JADX INFO: renamed from: b */
    private int m20243b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        str.getClass();
        switch (str) {
            case "bottom":
                return this.f23281f;
            case "top":
                return this.f23282g;
            case "left":
                return this.f23283h;
            case "right":
                return this.f23284i;
            default:
                return 0;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: c */
    public void mo20259c() {
        if (this.f23287l) {
            AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + "已经计算过宽高...");
            return;
        }
        AbstractC6556rm.m24199f("RenderParams", "--------------------Render Calculate------------------ " + this.f23277b.mo19549b());
        if (this.f23288m == null) {
            this.f23288m = new RelativeLayout.LayoutParams(-1, -2);
        }
        try {
            if (this.f23276a != null) {
                if (m20249e(this.f23289n)) {
                    this.f23289n = AbstractC6318jn.m22447f(this.f23278c);
                }
                AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + "开始计算[横向margin]...");
                m20245b(this.f23276a.getMarginRight(), "right", this.f23288m);
                m20245b(this.f23276a.getMarginLeft(), "left", this.f23288m);
                m20240a(this.f23276a.getCenterX(), "x", this.f23288m);
                AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + "开始计算[纵向margin]...");
                m20247c(this.f23276a.getMarginTop(), "top", this.f23288m);
                m20247c(this.f23276a.getMarginBottom(), "bottom", this.f23288m);
                m20240a(this.f23276a.getCenterY(), "y", this.f23288m);
                AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + "开始计算自身[宽]...");
                m20244b(this.f23276a.getWidth());
                m20242a("width");
                AbstractC6556rm.m24199f("RenderParams", this.f23277b.mo19549b() + "开始计算自身[高]...");
                m20239a(this.f23276a.getHeight());
                m20242a("height");
                this.f23287l = true;
                AbstractC6556rm.m24199f("RenderParams", "--------------------Calculate Finished------------------ " + this.f23277b.mo19549b());
                InterfaceC6282ie.a aVar = this.f23295t;
                if (aVar != null) {
                    aVar.mo20498b(this.f23277b);
                }
                if (this.f23277b.m19556g() > 0) {
                    List<InterfaceC6111cb> listM19557h = this.f23277b.m19557h();
                    Collections.sort(listM19557h, AbstractC6768xl.m25737a());
                    for (InterfaceC6111cb interfaceC6111cb : listM19557h) {
                        interfaceC6111cb.mo19546a().mo20259c();
                        if (this.f23296u) {
                            interfaceC6111cb.mo19546a().mo20254a(this.f23288m.height);
                        }
                    }
                    return;
                }
                return;
            }
            throw new C6796yl("LayoutModel is null");
        } catch (C6796yl e) {
            this.f23287l = false;
            this.f23288m = null;
            AbstractC6556rm.m24198e("RenderParams", " RenderException " + e.getLocalizedMessage());
            AbstractC6556rm.m24193a(e);
            InterfaceC6282ie.a aVar2 = this.f23295t;
            if (aVar2 != null) {
                aVar2.mo20497a(this.f23277b);
            }
        }
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: b */
    public void mo20258b(int i) {
        this.f23289n = i;
    }

    @Override // com.beizi.fusion.InterfaceC6282ie
    /* JADX INFO: renamed from: c */
    public void mo20260c(int i) {
        this.f23290o = i;
    }
}
