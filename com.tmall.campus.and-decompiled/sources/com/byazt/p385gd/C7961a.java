package com.byazt.p385gd;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p654sj.EnumC9936i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.byazt.gd.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 70, 63})
public class C7961a extends AbstractC7964vf {
    public C7961a(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, TreeMap<Float, String> treeMap) {
        super(context, abstractViewOnTouchListenerC8137t, str, treeMap);
    }

    /* JADX INFO: renamed from: com.byazt.gd.a$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 70, 125})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f34319vf;

        static {
            int[] iArr = new int[EnumC9936i.values().length];
            f34319vf = iArr;
            try {
                iArr[EnumC9936i.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34319vf[EnumC9936i.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34319vf[EnumC9936i.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34319vf[EnumC9936i.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34319vf[EnumC9936i.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34319vf[EnumC9936i.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34319vf[EnumC9936i.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34319vf[EnumC9936i.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34319vf[EnumC9936i.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: a */
    public void mo35500a() {
        float fM36686ju;
        switch (AnonymousClass1.f34319vf[this.f34323dt.ordinal()]) {
            case 1:
                fM36686ju = this.f34325mj.m36686ju();
                break;
            case 2:
                fM36686ju = this.f34325mj.m36680h();
                break;
            case 3:
                fM36686ju = this.f34325mj.m36689lg();
                break;
            case 4:
                fM36686ju = this.f34325mj.m36700qa();
                break;
            case 5:
                fM36686ju = this.f34325mj.m36669cz();
                if (this.f34325mj.m36677g() != null) {
                    this.f34325mj.m36677g().setCameraDistance(10000.0f);
                }
                break;
            case 6:
                fM36686ju = this.f34325mj.m36684jq();
                if (this.f34325mj.m36677g() != null) {
                    this.f34325mj.m36677g().setCameraDistance(10000.0f);
                }
                break;
            case 7:
                fM36686ju = this.f34325mj.m36709tn();
                break;
            case 8:
                fM36686ju = this.f34325mj.m36667c();
                break;
            case 9:
                fM36686ju = this.f34325mj.m36696ot();
                break;
            default:
                fM36686ju = 0.0f;
                break;
        }
        this.f34324i.add(Keyframe.ofFloat(0.0f, fM36686ju));
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: vf */
    public void mo35501vf(float f, String str) {
        float fM34335vf;
        if (this.f34322a.startsWith(EnumC9936i.TRANSLATE.m47938vf()) || this.f34323dt == EnumC9936i.BORDER_RADIUS) {
            fM34335vf = C7798y.m34335vf(this.f34327vf, C7795t.m34321vf(str, 0.0f));
        } else {
            fM34335vf = C7795t.m34321vf(str, 0.0f);
        }
        this.f34324i.add(Keyframe.ofFloat(f, fM34335vf));
    }

    @Override // com.byazt.p385gd.AbstractC7964vf
    /* JADX INFO: renamed from: w */
    public TypeEvaluator mo35502w() {
        return new FloatEvaluator();
    }
}
