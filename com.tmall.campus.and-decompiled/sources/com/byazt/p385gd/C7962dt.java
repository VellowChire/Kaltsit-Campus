package com.byazt.p385gd;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p654sj.EnumC9936i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.byazt.gd.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 70, 71})
public class C7962dt extends AbstractC7964vf {

    /* JADX INFO: renamed from: y */
    public List<Keyframe> f34320y;

    public C7962dt(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, Map<Float, String> map) {
        super(context, abstractViewOnTouchListenerC8137t, str, map);
        this.f34320y = new ArrayList();
    }

    /* JADX INFO: renamed from: com.byazt.gd.dt$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 70, 22})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f34321vf;

        static {
            int[] iArr = new int[EnumC9936i.values().length];
            f34321vf = iArr;
            try {
                iArr[EnumC9936i.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34321vf[EnumC9936i.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: a */
    public void mo35500a() {
        Keyframe keyframeOfFloat;
        Keyframe keyframeOfFloat2;
        int i = AnonymousClass1.f34321vf[this.f34323dt.ordinal()];
        if (i == 1) {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.f34325mj.m36686ju());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.f34325mj.m36680h());
        } else if (i != 2) {
            keyframeOfFloat = null;
            keyframeOfFloat2 = null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.f34325mj.m36689lg());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.f34325mj.m36700qa());
        }
        if (keyframeOfFloat != null) {
            this.f34324i.add(keyframeOfFloat);
        }
        if (keyframeOfFloat2 != null) {
            this.f34320y.add(keyframeOfFloat2);
        }
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: vf */
    public void mo35501vf(float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float fOptDouble = (float) jSONArray.optDouble(0);
            float fOptDouble2 = (float) jSONArray.optDouble(1);
            if (this.f34323dt == EnumC9936i.TRANSLATE) {
                fOptDouble = C7798y.m34335vf(this.f34327vf, fOptDouble);
                fOptDouble2 = C7798y.m34335vf(this.f34327vf, fOptDouble2);
            }
            this.f34324i.add(Keyframe.ofFloat(f, fOptDouble));
            this.f34320y.add(Keyframe.ofFloat(f, fOptDouble2));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: i */
    public List<PropertyValuesHolder> mo35503i() {
        String strM47936a = this.f34323dt.m47936a();
        m35504dt();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strM47936a + "X", (Keyframe[]) this.f34324i.toArray(new Keyframe[0]));
        this.f34328w.add(propertyValuesHolderOfKeyframe);
        PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(strM47936a + "Y", (Keyframe[]) this.f34320y.toArray(new Keyframe[0]));
        this.f34328w.add(propertyValuesHolderOfKeyframe2);
        TypeEvaluator typeEvaluatorMo35502w = mo35502w();
        if (typeEvaluatorMo35502w != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorMo35502w);
            propertyValuesHolderOfKeyframe2.setEvaluator(typeEvaluatorMo35502w);
        }
        return this.f34328w;
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: w */
    public TypeEvaluator mo35502w() {
        return new FloatEvaluator();
    }
}
