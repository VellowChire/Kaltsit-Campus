package com.byazt.p385gd;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p654sj.EnumC9936i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.byazt.gd.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 70, 15})
public class C7963t extends AbstractC7964vf {
    public C7963t(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, TreeMap<Float, String> treeMap) {
        super(context, abstractViewOnTouchListenerC8137t, str, treeMap);
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: a */
    public void mo35500a() {
        if (this.f34323dt == EnumC9936i.BACKGROUND_COLOR) {
            this.f34324i.add(Keyframe.ofInt(0.0f, this.f34325mj.m36664ab()));
        }
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: vf */
    public void mo35501vf(float f, String str) {
        Keyframe keyframeOfInt;
        if (this.f34323dt == EnumC9936i.BACKGROUND_COLOR) {
            keyframeOfInt = Keyframe.ofInt(f, C7796vf.m34329vf(str));
        } else {
            keyframeOfInt = Keyframe.ofInt(f, C7795t.m34322vf(str, 0));
        }
        this.f34324i.add(keyframeOfInt);
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: w */
    public TypeEvaluator mo35502w() {
        if (this.f34323dt == EnumC9936i.BACKGROUND_COLOR) {
            return new ArgbEvaluator();
        }
        return new IntEvaluator();
    }
}
