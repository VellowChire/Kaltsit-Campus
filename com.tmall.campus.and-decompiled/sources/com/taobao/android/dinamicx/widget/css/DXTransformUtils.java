package com.taobao.android.dinamicx.widget.css;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXTransformUtils {
    public static final int METHOD_ROTATE = 4;
    public static final int METHOD_ROTATE_Z = 5;
    public static final int METHOD_SCALE = 6;
    public static final int METHOD_SCALE_X = 7;
    public static final int METHOD_SCALE_Y = 8;
    public static final int METHOD_TRANSLATE = 0;
    public static final int METHOD_TRANSLATE_3D = 1;
    public static final int METHOD_TRANSLATE_X = 2;
    public static final int METHOD_TRANSLATE_Y = 3;

    public static class TransformProp {
        public float[] args;
        public int method;

        public TransformProp(int i, float[] fArr) {
            this.method = i;
            this.args = fArr;
        }

        public String toString() {
            return "TransformProp{method=" + this.method + ", args=" + Arrays.toString(this.args) + DinamicTokenizer.TokenRBR;
        }
    }

    private static int getMethodType(String str) {
        if (str != null) {
            switch (str) {
                case "translate3d":
                    return 1;
                case "translateX":
                    return 2;
                case "translateY":
                    return 3;
                case "rotate":
                    return 4;
                case "scaleX":
                    return 7;
                case "scaleY":
                    return 8;
                case "scale":
                    return 6;
                case "translate":
                    return 0;
                case "rotateZ":
                    return 5;
                default:
                    throw new IllegalArgumentException("Invalid Transform method: " + str);
            }
        }
        throw new IllegalArgumentException("Invalid Transform method: " + str);
    }

    @Nullable
    public static List<TransformProp> parseProps(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        float[] fArr = new float[3];
        Arrays.fill(fArr, Float.NaN);
        LinkedList linkedList = new LinkedList();
        int methodType = -1;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == ' ') {
                i++;
            } else if (z) {
                if (!z) {
                    continue;
                } else if (cCharAt == ',') {
                    float value = parseValue(str.substring(i, i3).trim(), methodType, i2);
                    if (i2 >= 3) {
                        throw new IllegalArgumentException("Invalid Transform args, too many args: " + str);
                    }
                    fArr[i2] = value;
                    i2++;
                    i = i3 + 1;
                } else if (cCharAt == ')') {
                    float value2 = parseValue(str.substring(i, i3).trim(), methodType, i2);
                    if (i2 >= 3) {
                        throw new IllegalArgumentException("Invalid Transform args, too many args: " + str);
                    }
                    fArr[i2] = value2;
                    linkedList.add(new TransformProp(methodType, fArr));
                    float[] fArr2 = new float[3];
                    Arrays.fill(fArr2, Float.NaN);
                    i = i3 + 1;
                    fArr = fArr2;
                    methodType = -1;
                    z = false;
                    i2 = 0;
                } else {
                    continue;
                }
            } else if (cCharAt == '(') {
                methodType = getMethodType(str.substring(i, i3).trim());
                i = i3 + 1;
                z = true;
            }
        }
        LinkedList linkedList2 = linkedList.isEmpty() ? null : linkedList;
        if (linkedList2 != null || TextUtils.isEmpty(str.trim())) {
            return linkedList2;
        }
        throw new IllegalArgumentException("Invalid Transform format: " + str);
    }

    private static float parseValue(String str, int i, int i2) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
                return Float.parseFloat(str);
            case 4:
            case 5:
                if (!str.endsWith("deg")) {
                    throw new IllegalArgumentException("Invalid Transform deg arg: " + str);
                }
                return Float.parseFloat(str.substring(0, str.length() - 3));
            case 6:
            case 7:
            case 8:
                return Float.parseFloat(str);
            default:
                throw new IllegalArgumentException("Invalid Transform method: " + i);
        }
    }
}
