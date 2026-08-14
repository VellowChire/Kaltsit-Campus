package com.byazt.p385gd;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p654sj.EnumC9936i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.byazt.gd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 70, 16})
public abstract class AbstractC7964vf {

    /* JADX INFO: renamed from: a */
    public String f34322a;

    /* JADX INFO: renamed from: dt */
    public EnumC9936i f34323dt;

    /* JADX INFO: renamed from: mj */
    public AbstractViewOnTouchListenerC8137t f34325mj;

    /* JADX INFO: renamed from: t */
    public Map<Float, String> f34326t;

    /* JADX INFO: renamed from: vf */
    public Context f34327vf;

    /* JADX INFO: renamed from: w */
    public List<PropertyValuesHolder> f34328w = new ArrayList();

    /* JADX INFO: renamed from: i */
    public List<Keyframe> f34324i = new ArrayList();

    /* JADX INFO: renamed from: a */
    public abstract void mo35500a();

    /* JADX INFO: renamed from: vf */
    public abstract void mo35501vf(float f, String str);

    /* JADX INFO: renamed from: w */
    public abstract TypeEvaluator mo35502w();

    public AbstractC7964vf(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, Map<Float, String> map) {
        this.f34327vf = context;
        this.f34322a = str;
        this.f34326t = map;
        this.f34323dt = EnumC9936i.m47935vf(this.f34322a);
        this.f34325mj = abstractViewOnTouchListenerC8137t;
    }

    public String getType() {
        return this.f34323dt.m47937t();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35506vf() {
        Map<Float, String> map = this.f34326t;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.f34326t.containsKey(Float.valueOf(0.0f));
    }

    /* JADX INFO: renamed from: t */
    public void m35505t() {
        Map<Float, String> map = this.f34326t;
        if (map == null || map.size() <= 0) {
            return;
        }
        Map<Float, String> map2 = this.f34326t;
        if (map2 instanceof TreeMap) {
            Float f = (Float) ((TreeMap) map2).lastKey();
            if (f.floatValue() != 100.0f) {
                mo35501vf(100.0f, this.f34326t.get(f));
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m35504dt() {
        Map<Float, String> map = this.f34326t;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (!m35506vf()) {
            mo35500a();
        }
        for (Map.Entry<Float, String> entry : this.f34326t.entrySet()) {
            if (entry != null) {
                mo35501vf(entry.getKey().floatValue() / 100.0f, entry.getValue());
            }
        }
        m35505t();
    }

    /* JADX INFO: renamed from: i */
    public List<PropertyValuesHolder> mo35503i() {
        String strM47936a = this.f34323dt.m47936a();
        m35504dt();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strM47936a, (Keyframe[]) this.f34324i.toArray(new Keyframe[0]));
        TypeEvaluator typeEvaluatorMo35502w = mo35502w();
        if (typeEvaluatorMo35502w != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorMo35502w);
        }
        this.f34328w.add(propertyValuesHolderOfKeyframe);
        return this.f34328w;
    }
}
