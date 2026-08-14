package com.taobao.android.dinamic;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.property.DinamicProperty;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicViewUtils {
    public static DinamicProperty getViewProperty(View view) {
        if (view == null) {
            return new DinamicProperty();
        }
        Object tag = view.getTag(DinamicTagKey.PROPERTY_KEY);
        return tag == null ? new DinamicProperty() : (DinamicProperty) tag;
    }

    public static Map<String, String> getViewDinamicProperty(View view) {
        return getViewProperty(view).dinamicProperty;
    }

    public static Pair<String, String> getEventInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("(");
        int iIndexOf2 = str.indexOf(")");
        if (iIndexOf < 0 || iIndexOf2 < 0) {
            if (Dinamic.isDebugable()) {
                DinamicLog.m78466i(Dinamic.TAG, String.format("事件属性:%s语法出错,没有包含\"（）\"", str));
            }
            return null;
        }
        String strTrim = str.trim();
        String strSubstring = strTrim.substring(0, iIndexOf);
        String strSubstring2 = strTrim.substring(iIndexOf + 1, iIndexOf2);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        return new Pair<>(strSubstring, strSubstring2);
    }

    public static void clipCorner(View view, Canvas canvas) {
        float[] fArr;
        if (canvas == null || canvas.getWidth() <= 0 || (fArr = (float[]) view.getTag(DinamicTagKey.LAYOUT_RADII)) == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        canvas.isHardwareAccelerated();
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, width, height), fArr, Path.Direction.CW);
        canvas.clipPath(path);
    }
}
