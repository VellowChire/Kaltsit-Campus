package com.autonavi.base.p230ae.gmap.glyph;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import com.amap.api.col.p0933l.C3807ab;
import com.autonavi.base.amap.mapcore.tools.GLConvertUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GlyphLoader {
    private static Map<String, Typeface> FontFaceMap = new HashMap();

    private static native long nativeCreateGlyphLoader();

    private static native void nativeDestroyGlyphLoader(long j);

    private static GlyphMetrics loadGlyphMetrics(String str, FontStyle fontStyle, float f, String str2, boolean z, float f2, boolean z2, boolean z3) {
        GlyphMetrics glyphMetrics = new GlyphMetrics();
        if (fontStyle == null || TextUtils.isEmpty(str)) {
            return glyphMetrics;
        }
        try {
            if (!z2) {
                TextPaint textPaintNewTextPaint = newTextPaint(fontStyle, f, str2, z, f2);
                Rect rect = new Rect();
                textPaintNewTextPaint.getTextBounds(str, 0, str.length(), rect);
                if (rect.width() == 0 && rect.height() == 0) {
                    float fMeasureText = textPaintNewTextPaint.measureText(TextNode.PADDING_TEXT, 0, 1);
                    float fAbs = Math.abs(textPaintNewTextPaint.getFontMetrics().ascent) + Math.abs(textPaintNewTextPaint.getFontMetrics().descent);
                    rect.top = 0;
                    rect.left = 0;
                    rect.right = (int) fMeasureText;
                    rect.bottom = (int) fAbs;
                }
                if (z && f2 > 0.0f) {
                    float f3 = f2 / 2.0f;
                    rect.top = (int) (rect.top - f3);
                    rect.left = (int) (rect.left - f3);
                    rect.right = (int) (rect.right + f3);
                    rect.bottom = (int) (rect.bottom + f3);
                }
                glyphMetrics.bSuccess = true;
                glyphMetrics.fLeft = rect.left;
                glyphMetrics.fTop = Math.abs(textPaintNewTextPaint.getFontMetrics().ascent) - Math.abs(rect.top);
                glyphMetrics.nWidth = rect.width();
                glyphMetrics.nHeight = rect.height();
                glyphMetrics.fAdvance = textPaintNewTextPaint.measureText(str);
                textPaintNewTextPaint.setTypeface(null);
            } else {
                glyphMetrics.bSuccess = true;
                glyphMetrics.fLeft = 0.0f;
                glyphMetrics.fTop = 0.0f;
                int i = (int) f;
                glyphMetrics.nWidth = i;
                glyphMetrics.nHeight = i;
                glyphMetrics.fAdvance = f;
            }
        } catch (Exception unused) {
            glyphMetrics.bSuccess = false;
        }
        return glyphMetrics;
    }

    private static GlyphRaster loadGlyphRaster(String str, FontStyle fontStyle, float f, String str2, boolean z, float f2, boolean z2, boolean z3) {
        int i;
        Context context;
        GlyphRaster glyphRaster = new GlyphRaster();
        if (fontStyle == null || TextUtils.isEmpty(str)) {
            return glyphRaster;
        }
        try {
            context = C3807ab.f5798a;
        } catch (Throwable th) {
            Log.e("HighText", "highText exception:" + th.toString());
        }
        boolean zBooleanValue = context != null ? ((Boolean) ReflectUtil.invoke("android.view.accessibility.AccessibilityManager", (AccessibilityManager) context.getApplicationContext().getSystemService("accessibility"), "isHighTextContrastEnabled", null)).booleanValue() : false;
        try {
            TextPaint textPaintNewTextPaint = newTextPaint(fontStyle, f, str2, z, f2);
            Rect rect = new Rect();
            textPaintNewTextPaint.getTextBounds(str, 0, str.length(), rect);
            if (rect.width() == 0 && rect.height() == 0) {
                float fMeasureText = textPaintNewTextPaint.measureText(TextNode.PADDING_TEXT, 0, 1);
                float fAbs = Math.abs(textPaintNewTextPaint.getFontMetrics().ascent) + Math.abs(textPaintNewTextPaint.getFontMetrics().descent);
                rect.right = (int) fMeasureText;
                rect.bottom = (int) fAbs;
                rect.left = 0;
                rect.top = 0;
            }
            if (z && f2 > 0.0f) {
                float f3 = f2 / 2.0f;
                rect.top = (int) (rect.top - f3);
                rect.left = (int) (rect.left - f3);
                rect.right = (int) (rect.right + f3);
                rect.bottom = (int) (rect.bottom + f3);
            }
            if (!rect.isEmpty()) {
                Bitmap.Config config = Bitmap.Config.ALPHA_8;
                if (z2 || zBooleanValue) {
                    config = Bitmap.Config.ARGB_8888;
                    i = 4;
                } else {
                    i = 1;
                }
                int i2 = (z3 ? 3 : 0) * 2;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.width() + i2, rect.height() + i2, config);
                new Canvas(bitmapCreateBitmap).drawText(str, (0 - rect.left) + r13, (0 - rect.top) + r13, textPaintNewTextPaint);
                int iWidth = rect.width() + i2;
                int iHeight = rect.height() + i2;
                int i3 = iWidth * iHeight;
                byte[] bArr = new byte[i3 * i];
                bitmapCreateBitmap.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
                if (zBooleanValue) {
                    byte[] bArr2 = new byte[i3];
                    for (int i4 = 0; i4 < iHeight; i4++) {
                        for (int i5 = 0; i5 < iWidth * i; i5 += i) {
                            int i6 = i4 * iWidth;
                            bArr2[(i5 / i) + i6] = bArr[(i6 * i) + i5];
                        }
                    }
                    bArr = bArr2;
                }
                glyphRaster.bitmapWidth = iWidth;
                glyphRaster.bitmapHeight = iHeight;
                if (z2) {
                    glyphRaster.bitmapPixelMode = 1;
                } else {
                    glyphRaster.bitmapPixelMode = 0;
                }
                glyphRaster.bitmapSize = bArr.length;
                glyphRaster.bitmapBuffer = bArr;
                bitmapCreateBitmap.recycle();
                glyphRaster.bSuccess = true;
            }
            textPaintNewTextPaint.setTypeface(null);
        } catch (Exception unused) {
            glyphRaster.bSuccess = false;
        }
        return glyphRaster;
    }

    private static GlyphRequestParam genGlyphRequestParam(byte[] bArr) {
        GlyphRequestParam glyphRequestParam = new GlyphRequestParam();
        int i = GLConvertUtil.getInt(bArr, 0);
        glyphRequestParam.strBuffer = new String(bArr, 4, i);
        Font font = new Font();
        font.nFontStyleCode = GLConvertUtil.getInt(bArr, i + 4);
        font.nFontSize = GLConvertUtil.getInt(bArr, i + 8);
        int i2 = GLConvertUtil.getInt(bArr, i + 12);
        int i3 = i + 16;
        font.strName = new String(bArr, i3, i2);
        int i4 = i3 + i2;
        FontMetrics fontMetrics = new FontMetrics();
        fontMetrics.fAscent = GLConvertUtil.getInt(bArr, i4) * 0.001f;
        fontMetrics.fDescent = GLConvertUtil.getInt(bArr, i4 + 4) * 0.001f;
        fontMetrics.fLeading = GLConvertUtil.getInt(bArr, i4 + 8) * 0.001f;
        fontMetrics.fHeight = GLConvertUtil.getInt(bArr, i4 + 12) * 0.001f;
        font.fontMetrics = fontMetrics;
        glyphRequestParam.font = font;
        glyphRequestParam.drawingMode = GLConvertUtil.getInt(bArr, i4 + 16);
        glyphRequestParam.strokeWidth = GLConvertUtil.getInt(bArr, i4 + 20) * 0.001f;
        int i5 = i4 + 28;
        glyphRequestParam.languageArr = new String(bArr, i5, GLConvertUtil.getInt(bArr, i4 + 24));
        glyphRequestParam.isEmoji = GLConvertUtil.getInt(bArr, i5);
        glyphRequestParam.isSDF = GLConvertUtil.getInt(bArr, i4 + 32);
        int i6 = i4 + 40;
        if (1 == GLConvertUtil.getInt(bArr, i4 + 36)) {
            GlyphMetrics glyphMetrics = new GlyphMetrics();
            glyphMetrics.nWidth = GLConvertUtil.getInt(bArr, i6);
            glyphMetrics.nHeight = GLConvertUtil.getInt(bArr, i4 + 44);
            glyphMetrics.fLeft = GLConvertUtil.getInt(bArr, i4 + 48) * 0.001f;
            glyphMetrics.fTop = GLConvertUtil.getInt(bArr, i4 + 52) * 0.001f;
            glyphMetrics.fAdvance = GLConvertUtil.getInt(bArr, i4 + 56) * 0.001f;
            glyphRequestParam.fGlyphMetrics = glyphMetrics;
        }
        return glyphRequestParam;
    }

    private static FontMetricsRequestParam genFontMetricsParam(byte[] bArr) {
        FontMetricsRequestParam fontMetricsRequestParam = new FontMetricsRequestParam();
        fontMetricsRequestParam.fFontSize = GLConvertUtil.getInt(bArr, 0) * 0.001f;
        fontMetricsRequestParam.nFontStyleCode = GLConvertUtil.getInt(bArr, 4);
        int i = 12;
        if (1 == GLConvertUtil.getInt(bArr, 8)) {
            int i2 = GLConvertUtil.getInt(bArr, 12);
            fontMetricsRequestParam.strName = new String(bArr, 16, i2);
            i = 16 + i2;
        }
        fontMetricsRequestParam.languageArr = new String(bArr, i + 4, GLConvertUtil.getInt(bArr, i));
        return fontMetricsRequestParam;
    }

    private static GlyphMetrics getGlyphMetrics(byte[] bArr) {
        GlyphRequestParam glyphRequestParamGenGlyphRequestParam = genGlyphRequestParam(bArr);
        FontStyle fontStyle = new FontStyle(glyphRequestParamGenGlyphRequestParam.font.nFontStyleCode);
        boolean z = glyphRequestParamGenGlyphRequestParam.drawingMode != 0;
        return loadGlyphMetrics(glyphRequestParamGenGlyphRequestParam.strBuffer, fontStyle, r5.nFontSize, glyphRequestParamGenGlyphRequestParam.font.strName, z, glyphRequestParamGenGlyphRequestParam.strokeWidth, glyphRequestParamGenGlyphRequestParam.isEmoji > 0, glyphRequestParamGenGlyphRequestParam.isSDF > 0);
    }

    private static GlyphRaster getGlyphRaster(byte[] bArr) {
        GlyphRequestParam glyphRequestParamGenGlyphRequestParam = genGlyphRequestParam(bArr);
        FontStyle fontStyle = new FontStyle(glyphRequestParamGenGlyphRequestParam.font.nFontStyleCode);
        int i = glyphRequestParamGenGlyphRequestParam.drawingMode;
        boolean z = i != 0;
        if (i == 3) {
            return loadPathRaster(glyphRequestParamGenGlyphRequestParam.strBuffer, fontStyle, r2.nFontSize, glyphRequestParamGenGlyphRequestParam.font.strName, z, glyphRequestParamGenGlyphRequestParam.strokeWidth * 2.0f);
        }
        return loadGlyphRaster(glyphRequestParamGenGlyphRequestParam.strBuffer, fontStyle, r5.nFontSize, glyphRequestParamGenGlyphRequestParam.font.strName, z, glyphRequestParamGenGlyphRequestParam.strokeWidth, glyphRequestParamGenGlyphRequestParam.isEmoji > 0, glyphRequestParamGenGlyphRequestParam.isSDF > 0);
    }

    public static GlyphRaster loadPathRaster(String str, FontStyle fontStyle, float f, String str2, boolean z, float f2) {
        GlyphRaster glyphRaster = new GlyphRaster();
        if (fontStyle == null || TextUtils.isEmpty(str)) {
            return glyphRaster;
        }
        try {
            TextPaint textPaintNewTextPaint = newTextPaint(fontStyle, f, str2, false, 0.0f);
            Rect rect = new Rect();
            textPaintNewTextPaint.getTextBounds(str, 0, str.length(), rect);
            int iWidth = rect.width();
            int iHeight = rect.height();
            Bitmap.Config config = Bitmap.Config.ALPHA_8;
            new Canvas(Bitmap.createBitmap(iWidth, iHeight, config)).drawText(str, 0 - rect.left, 0 - rect.top, textPaintNewTextPaint);
            TextPaint textPaintNewTextPaint2 = newTextPaint(fontStyle, f, str2, z, f2);
            Rect rect2 = new Rect();
            textPaintNewTextPaint2.getTextBounds(str, 0, str.length(), rect2);
            if (z && f2 > 0.0f) {
                float f3 = 0.5f * f2;
                rect2.top = (int) (rect2.top - f3);
                rect2.left = (int) (rect2.left - f3);
                rect2.right = (int) (rect2.right + f3);
                rect2.bottom = (int) (rect2.bottom + f3);
            }
            if (!rect2.isEmpty()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect2.width(), rect2.height(), config);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                float f4 = 0 - rect2.left;
                float f5 = 0 - rect2.top;
                Path path = new Path();
                textPaintNewTextPaint.getTextPath(str, 0, str.length(), f4, f5, path);
                canvas.drawPath(path, textPaintNewTextPaint2);
                int iWidth2 = rect2.width() * rect2.height();
                byte[] bArr = new byte[iWidth2];
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                glyphRaster.bitmapWidth = rect2.width();
                glyphRaster.bitmapHeight = rect2.height();
                glyphRaster.bitmapPixelMode = 0;
                glyphRaster.bitmapSize = iWidth2;
                bitmapCreateBitmap.copyPixelsToBuffer(byteBufferWrap);
                bitmapCreateBitmap.recycle();
                glyphRaster.bitmapBuffer = bArr;
                glyphRaster.bSuccess = true;
            }
            textPaintNewTextPaint.setTypeface(null);
            textPaintNewTextPaint2.setTypeface(null);
        } catch (Exception unused) {
            glyphRaster.bSuccess = false;
        }
        return glyphRaster;
    }

    private static FontMetrics getFontMetrics(byte[] bArr) {
        FontMetricsRequestParam fontMetricsRequestParamGenFontMetricsParam = genFontMetricsParam(bArr);
        TextPaint textPaintNewTextPaint = newTextPaint(new FontStyle(fontMetricsRequestParamGenFontMetricsParam.nFontStyleCode), fontMetricsRequestParamGenFontMetricsParam.fFontSize, fontMetricsRequestParamGenFontMetricsParam.strName, false, 0.0f);
        Paint.FontMetrics fontMetrics = textPaintNewTextPaint.getFontMetrics();
        FontMetrics fontMetrics2 = new FontMetrics();
        fontMetrics2.bSuccess = true;
        fontMetrics2.fAscent = Math.abs(fontMetrics.ascent);
        fontMetrics2.fDescent = Math.abs(fontMetrics.descent);
        fontMetrics2.fLeading = Math.abs(fontMetrics.leading);
        fontMetrics2.fHeight = Math.abs(fontMetrics.ascent) + Math.abs(fontMetrics.descent);
        textPaintNewTextPaint.setTypeface(null);
        return fontMetrics2;
    }

    private static String decodeUnicode(short s) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append((char) s);
        return stringBuffer.toString();
    }

    private static String decodeUnicode(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static TextPaint newTextPaint(FontStyle fontStyle, float f, String str, boolean z, float f2) {
        boolean z2;
        Typeface typefaceCreate;
        TextPaint textPaint = new TextPaint();
        if (fontStyle == null) {
            return textPaint;
        }
        textPaint.setColor(-1);
        textPaint.setAntiAlias(true);
        textPaint.setFilterBitmap(true);
        textPaint.setTextSize(f);
        textPaint.setTextAlign(Paint.Align.LEFT);
        if (z) {
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(f2);
        } else {
            textPaint.setStyle(Paint.Style.FILL);
        }
        int slant = fontStyle.getSlant();
        int i = 2;
        boolean z3 = slant != 0 && (slant == 1 || slant == 2);
        switch (fontStyle.getWeight()) {
            case 0:
            case 100:
            case 200:
            case 300:
            case 400:
            default:
                z2 = false;
                break;
            case 500:
            case 600:
            case 700:
            case 800:
            case 900:
            case 1000:
                z2 = true;
                break;
        }
        if ((z2 && z3) || z2) {
            textPaint.setFakeBoldText(true);
        } else {
            if (!z3) {
            }
            if (!str.isEmpty()) {
                typefaceCreate = Typeface.create(Typeface.DEFAULT, i);
            } else {
                try {
                    synchronized (FontFaceMap) {
                        try {
                            typefaceCreate = FontFaceMap.get(str);
                            if (typefaceCreate == null) {
                                typefaceCreate = Typeface.createFromFile(str);
                                FontFaceMap.put(str, typefaceCreate);
                            }
                        } finally {
                        }
                    }
                } catch (Exception unused) {
                    typefaceCreate = Typeface.create(Typeface.DEFAULT, i);
                }
            }
            textPaint.setTypeface(typefaceCreate);
            return textPaint;
        }
        i = 0;
        if (!str.isEmpty()) {
        }
        textPaint.setTypeface(typefaceCreate);
        return textPaint;
    }

    public static long createGlyphLoader() {
        return nativeCreateGlyphLoader();
    }

    public static void destroyGlyphLoader(long j) {
        nativeDestroyGlyphLoader(j);
    }
}
