package com.byakv.p248s;

import com.byazt.p583pg.AbstractC9458fo;
import com.byazt.p583pg.EnumC9457dt;
import com.byazt.p583pg.EnumC9460h;
import com.byazt.p583pg.EnumC9461i;
import com.byazt.p583pg.EnumC9462ju;
import com.byazt.p583pg.EnumC9465t;
import com.byazt.p583pg.EnumC9466vf;
import com.byazt.p583pg.EnumC9467w;
import com.byazt.p583pg.EnumC9468y;
import com.byazt.p583pg.InterfaceC9456a;
import com.byazt.p583pg.InterfaceC9464mj;
import com.byazt.p674tf.InterfaceC10113vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10113vf
public abstract class YogaNodeJNIBase extends AbstractC9458fo implements Cloneable {

    /* JADX INFO: renamed from: a */
    public YogaNodeJNIBase f28099a;

    @InterfaceC10113vf
    public float[] arr;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9464mj f28100dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC9456a f28101i;

    @InterfaceC10113vf
    public int mLayoutDirection;

    /* JADX INFO: renamed from: mj */
    public boolean f28102mj;

    /* JADX INFO: renamed from: t */
    public List<YogaNodeJNIBase> f28103t;

    /* JADX INFO: renamed from: vf */
    public long f28104vf;

    /* JADX INFO: renamed from: w */
    public Object f28105w;

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.f28102mj = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f28104vf = j;
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public int mo26431vf() {
        List<YogaNodeJNIBase> list = this.f28103t;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase mo26433vf(int i) {
        List<YogaNodeJNIBase> list = this.f28103t;
        if (list == null) {
            throw new IllegalStateException("YogaNode does not have children");
        }
        return list.get(i);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26437vf(AbstractC9458fo abstractC9458fo, int i) {
        if (abstractC9458fo instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) abstractC9458fo;
            if (yogaNodeJNIBase.f28099a != null) {
                throw new IllegalStateException("Child already has a parent, it must be removed first.");
            }
            if (this.f28103t == null) {
                this.f28103t = new ArrayList(4);
            }
            this.f28103t.add(i, yogaNodeJNIBase);
            yogaNodeJNIBase.f28099a = this;
            YogaNative.jni_YGNodeInsertChildJNI(this.f28104vf, yogaNodeJNIBase.f28104vf, i);
        }
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase mo26409a(int i) {
        List<YogaNodeJNIBase> list = this.f28103t;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBaseRemove = list.remove(i);
        yogaNodeJNIBaseRemove.f28099a = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f28104vf, yogaNodeJNIBaseRemove.f28104vf);
        return yogaNodeJNIBaseRemove;
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase mo26408a() {
        return this.f28099a;
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public int mo26432vf(AbstractC9458fo abstractC9458fo) {
        List<YogaNodeJNIBase> list = this.f28103t;
        if (list == null) {
            return -1;
        }
        return list.indexOf(abstractC9458fo);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26435vf(float f, float f2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i = 0; i < arrayList.size(); i++) {
            List<YogaNodeJNIBase> list = ((YogaNodeJNIBase) arrayList.get(i)).f28103t;
            if (list != null) {
                Iterator<YogaNodeJNIBase> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].f28104vf;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.f28104vf, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26442vf(EnumC9465t enumC9465t) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.f28104vf, enumC9465t.m45151vf());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26439vf(EnumC9461i enumC9461i) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.f28104vf, enumC9461i.m45144vf());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26444vf(EnumC9467w enumC9467w) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.f28104vf, enumC9467w.m45159vf());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26443vf(EnumC9466vf enumC9466vf) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.f28104vf, enumC9466vf.m45155vf());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: a */
    public void mo26412a(EnumC9466vf enumC9466vf) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.f28104vf, enumC9466vf.m45155vf());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: t */
    public void mo26430t(EnumC9466vf enumC9466vf) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.f28104vf, enumC9466vf.m45155vf());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26440vf(EnumC9462ju enumC9462ju) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.f28104vf, enumC9462ju.m45148vf());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26438vf(EnumC9460h enumC9460h) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.f28104vf, enumC9460h.m45140vf());
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26434vf(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: a */
    public void mo26410a(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: t */
    public void mo26428t(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: t */
    public void mo26427t() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.f28104vf);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26436vf(EnumC9457dt enumC9457dt, float f) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.f28104vf, enumC9457dt.m45134vf(), f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: a */
    public void mo26411a(EnumC9457dt enumC9457dt, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.f28104vf, enumC9457dt.m45134vf(), f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: t */
    public void mo26429t(EnumC9457dt enumC9457dt, float f) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.f28104vf, enumC9457dt.m45134vf(), f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: dt */
    public void mo26415dt(float f) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: i */
    public void mo26421i(float f) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: dt */
    public void mo26414dt() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.f28104vf);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: w */
    public void mo26448w(float f) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: mj */
    public void mo26425mj(float f) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: i */
    public void mo26420i() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.f28104vf);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: y */
    public void mo26450y(float f) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: g */
    public void mo26419g(float f) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: fo */
    public void mo26417fo(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: z */
    public void mo26452z(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: l */
    public void mo26422l(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.f28104vf, f);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26441vf(InterfaceC9464mj interfaceC9464mj) {
        this.f28100dt = interfaceC9464mj;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.f28104vf, interfaceC9464mj != null);
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26446vf(boolean z) {
        YogaNative.jni_YGNodeSetAlwaysFormsContainingBlockJNI(this.f28104vf, z);
    }

    @InterfaceC10113vf
    public final long measure(float f, int i, float f2, int i2) {
        if (!m26423l()) {
            throw new RuntimeException("Measure function isn't defined!");
        }
        return this.f28100dt.mo39059vf(this, f, EnumC9468y.m45160vf(i), f2, EnumC9468y.m45160vf(i2));
    }

    @InterfaceC10113vf
    public final float baseline(float f, float f2) {
        return this.f28101i.m45132vf(this, f, f2);
    }

    /* JADX INFO: renamed from: l */
    public boolean m26423l() {
        return this.f28100dt != null;
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: vf */
    public void mo26445vf(Object obj) {
        this.f28105w = obj;
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: fo */
    public Object mo26416fo() {
        return this.f28105w;
    }

    @InterfaceC10113vf
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List<YogaNodeJNIBase> list = this.f28103t;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i);
        this.f28103t.add(i, yogaNodeJNIBase);
        yogaNodeJNIBase.f28099a = this;
        return yogaNodeJNIBase.f28104vf;
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: w */
    public float mo26447w() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: mj */
    public float mo26424mj() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: y */
    public float mo26449y() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.byazt.p583pg.AbstractC9458fo
    /* JADX INFO: renamed from: g */
    public float mo26418g() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }
}
