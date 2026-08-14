package com.taobao.android.dinamicx.widget.css;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXTransitionUtils {
    public static final int FUNC_EASE = 4;
    public static final int FUNC_EASE_IN = 1;
    public static final int FUNC_EASE_IN_OUT = 3;
    public static final int FUNC_EASE_OUT = 2;
    public static final int FUNC_LINEAR = 0;
    public static final int PROP_BACKGROUND_COLOR = 2;
    public static final int PROP_OPACITY = 1;
    public static final int PROP_TRANSFORM = 0;

    public static class TransitionProp {
        public final long delayInMs;
        public final long durationInMs;
        public final int func;
        public final int prop;

        public TransitionProp(int i, long j, long j2, int i2) {
            this.prop = i;
            this.delayInMs = j;
            this.durationInMs = j2;
            this.func = i2;
        }

        public String toString() {
            return "TransitionProp{prop=" + this.prop + ", delayInMs=" + this.delayInMs + ", durationInMs=" + this.durationInMs + ", func=" + this.func + DinamicTokenizer.TokenRBR;
        }
    }

    private static int getPropType(String str) {
        if (str != null) {
            switch (str) {
                case "opacity":
                    return 1;
                case "background-color":
                    return 2;
                case "transform":
                    return 0;
                default:
                    throw new IllegalArgumentException("Invalid Transition prop: " + str);
            }
        }
        throw new IllegalArgumentException("Invalid Transition prop: " + str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int getFuncType(String str) {
        byte b;
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -1965120668:
                b = !str.equals(MUSConstants.EASE_IN) ? (byte) -1 : (byte) 0;
                break;
            case -1102672091:
                if (str.equals(MUSConstants.LINEAR)) {
                    b = 4;
                    break;
                }
                break;
            case -789192465:
                if (str.equals(MUSConstants.EASE_OUT)) {
                    b = 1;
                    break;
                }
                break;
            case -361990811:
                if (str.equals(MUSConstants.EASE_IN_OUT)) {
                    b = 2;
                    break;
                }
                break;
            case 3105774:
                if (str.equals(MUSConstants.EASE)) {
                    b = 3;
                    break;
                }
                break;
        }
        if (b == 0) {
            return 1;
        }
        if (b == 1) {
            return 2;
        }
        if (b != 2) {
            return b != 3 ? 0 : 4;
        }
        return 3;
    }

    @Nullable
    public static List<TransitionProp> parseProps(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        long timeValue;
        int funcType;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (zIsEmpty && zIsEmpty2) {
            return null;
        }
        if (!zIsEmpty) {
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            LinkedList linkedList = new LinkedList();
            for (String str6 : strArrSplit) {
                String[] strArrSplit2 = str6.trim().split("\\s");
                if (strArrSplit2.length != 3) {
                    throw new IllegalArgumentException("split by space array's length != 3");
                }
                linkedList.add(new TransitionProp(getPropType(strArrSplit2[0].trim()), 0L, parseTimeValue(strArrSplit2[1].trim()), getFuncType(strArrSplit2[2].trim())));
            }
            return linkedList;
        }
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        String[] strArrSplit3 = str2.split(SymbolExpUtil.SYMBOL_COMMA);
        String[] strArrSplit4 = str3.split(SymbolExpUtil.SYMBOL_COMMA);
        String[] strArrSplit5 = TextUtils.isEmpty(str4) ? null : str4.split(SymbolExpUtil.SYMBOL_COMMA);
        String[] strArrSplit6 = TextUtils.isEmpty(str5) ? null : str5.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit4.length != 1 && strArrSplit4.length != strArrSplit3.length) {
            return null;
        }
        if (strArrSplit5 != null && strArrSplit5.length != 1 && strArrSplit5.length != strArrSplit3.length) {
            strArrSplit5 = null;
        }
        String[] strArr = (strArrSplit6 == null || strArrSplit6.length == 1 || strArrSplit6.length == strArrSplit3.length) ? strArrSplit6 : null;
        LinkedList linkedList2 = new LinkedList();
        for (int i = 0; i < strArrSplit3.length; i++) {
            int propType = getPropType(strArrSplit3[i].trim());
            long timeValue2 = parseTimeValue((strArrSplit4.length != strArrSplit3.length ? strArrSplit4[0] : strArrSplit4[i]).trim());
            if (strArrSplit5 != null) {
                timeValue = parseTimeValue((strArrSplit5.length != strArrSplit3.length ? strArrSplit5[0] : strArrSplit5[i]).trim());
            } else {
                timeValue = 0;
            }
            long j = timeValue;
            if (strArr != null) {
                funcType = getFuncType((strArr.length != strArrSplit3.length ? strArr[0] : strArr[i]).trim());
            } else {
                funcType = 0;
            }
            linkedList2.add(new TransitionProp(propType, j, timeValue2, funcType));
        }
        return linkedList2;
    }

    private static long parseTimeValue(String str) {
        float f;
        if (str.endsWith("ms")) {
            f = Float.parseFloat(str.substring(0, str.length() - 2));
        } else if (str.endsWith("s")) {
            f = Float.parseFloat(str.substring(0, str.length() - 1)) * 1000.0f;
        } else {
            throw new IllegalArgumentException("Invalid transition time: " + str);
        }
        return (long) f;
    }

    public static Interpolator createTimeInterpolator(int i) {
        if (i == 1) {
            return PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        }
        if (i == 2) {
            return PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        }
        if (i == 3) {
            return PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        }
        if (i == 4) {
            return PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f);
        }
        return new LinearInterpolator();
    }

    public static List<Animator> parseTransitionAnimation(List<TransitionProp> list, final View view, final float f, final int i) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            boolean z = false;
            boolean z2 = false;
            for (TransitionProp transitionProp : list) {
                int i2 = transitionProp.prop;
                if (i2 != 1) {
                    if (i2 == 2 && !z2) {
                        final int color = view.getBackground() instanceof ColorDrawable ? ((ColorDrawable) view.getBackground()).getColor() : 16777215;
                        if (i == color) {
                            z2 = false;
                        } else {
                            ValueAnimator valueAnimatorMakeValueAnimator = makeValueAnimator(transitionProp);
                            valueAnimatorMakeValueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.taobao.android.dinamicx.widget.css.DXTransitionUtils.3
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    try {
                                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        if (fFloatValue == 0.0f) {
                                            return;
                                        }
                                        int iRed = Color.red(color);
                                        int iGreen = Color.green(color);
                                        int iBlue = Color.blue(color);
                                        view.setBackgroundColor(Color.argb((int) (Color.alpha(color) + ((Color.alpha(i) - r3) * fFloatValue)), (int) (iRed + ((Color.red(i) - iRed) * fFloatValue)), (int) (iGreen + ((Color.green(i) - iGreen) * fFloatValue)), (int) (iBlue + ((Color.blue(i) - iBlue) * fFloatValue))));
                                    } catch (Exception unused) {
                                    }
                                }
                            });
                            valueAnimatorMakeValueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.taobao.android.dinamicx.widget.css.DXTransitionUtils.4
                                @Override // android.animation.Animator.AnimatorListener
                                public void onAnimationRepeat(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public void onAnimationStart(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator) {
                                    view.setBackgroundColor(i);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public void onAnimationCancel(Animator animator) {
                                    view.setBackgroundColor(i);
                                }
                            });
                            arrayList.add(valueAnimatorMakeValueAnimator);
                            z2 = true;
                        }
                    }
                } else if (!z) {
                    final float alpha = view.getAlpha();
                    if (Float.compare(alpha, f) == 0) {
                        z = false;
                    } else {
                        ValueAnimator valueAnimatorMakeValueAnimator2 = makeValueAnimator(transitionProp);
                        valueAnimatorMakeValueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.taobao.android.dinamicx.widget.css.DXTransitionUtils.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                try {
                                    float f2 = alpha;
                                    view.setAlpha(f2 + ((f - f2) * ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                                } catch (Exception unused) {
                                }
                            }
                        });
                        valueAnimatorMakeValueAnimator2.addListener(new Animator.AnimatorListener() { // from class: com.taobao.android.dinamicx.widget.css.DXTransitionUtils.2
                            @Override // android.animation.Animator.AnimatorListener
                            public void onAnimationRepeat(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public void onAnimationStart(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                view.setAlpha(f);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public void onAnimationCancel(Animator animator) {
                                view.setAlpha(f);
                            }
                        });
                        arrayList.add(valueAnimatorMakeValueAnimator2);
                        z = true;
                    }
                }
            }
        }
        return arrayList;
    }

    private static ValueAnimator makeValueAnimator(TransitionProp transitionProp) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(transitionProp.durationInMs);
        valueAnimatorOfFloat.setStartDelay(transitionProp.delayInMs);
        valueAnimatorOfFloat.setInterpolator(createTimeInterpolator(transitionProp.func));
        return valueAnimatorOfFloat;
    }
}
