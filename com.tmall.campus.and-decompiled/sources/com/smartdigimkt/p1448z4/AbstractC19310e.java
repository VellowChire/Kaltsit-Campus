package com.smartdigimkt.p1448z4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.core.view.MotionEventCompat;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: com.smartdigimkt.z4.e */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19310e {
    /* JADX INFO: renamed from: a */
    public static int[] m78413a(String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            return new int[]{options.outWidth, options.outHeight};
        } catch (OutOfMemoryError unused) {
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d2 A[Catch: all -> 0x00d5, TRY_LEAVE, TryCatch #13 {all -> 0x00d5, blocks: (B:54:0x00cc, B:56:0x00d2), top: B:115:0x00cc }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m78411a(Context context, Bitmap bitmap) {
        RenderScript renderScriptCreate;
        Bitmap bitmapCreateScaledBitmap;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate;
        Allocation allocationCreateFromBitmap;
        Allocation allocationCreateFromBitmap2;
        if (context == null || bitmap == null) {
            return null;
        }
        if (bitmap.isRecycled()) {
            AbstractC19029h.m77935a(AtomString.ATOM_Error, "Error, cannot access an invalid/free'd bitmap here!", C19229g.m78213f().m78227g(), "");
            return null;
        }
        try {
            double d = 500;
            double dMax = Math.max(Math.max(((double) bitmap.getWidth()) / d, ((double) bitmap.getHeight()) / d), 1.0d);
            int width = (int) (((double) bitmap.getWidth()) / dMax);
            int height = (int) (((double) bitmap.getHeight()) / dMax);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
            try {
                renderScriptCreate = RenderScript.create(context);
                try {
                    scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                    try {
                        allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                        try {
                            allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                            try {
                                scriptIntrinsicBlurCreate.setRadius(25.0f);
                                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                                scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                                allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
                                new Canvas(bitmapCreateBitmap).drawColor(855638016);
                                try {
                                    allocationCreateFromBitmap2.destroy();
                                } catch (Throwable unused) {
                                }
                                if (allocationCreateFromBitmap != null) {
                                    try {
                                        allocationCreateFromBitmap.destroy();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                try {
                                    scriptIntrinsicBlurCreate.destroy();
                                } catch (Throwable unused3) {
                                }
                                if (renderScriptCreate != null) {
                                    try {
                                        renderScriptCreate.destroy();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != bitmap) {
                                    try {
                                        if (!bitmapCreateScaledBitmap.isRecycled()) {
                                            bitmapCreateScaledBitmap.recycle();
                                        }
                                    } catch (Throwable unused5) {
                                    }
                                }
                                return bitmapCreateBitmap;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    th.printStackTrace();
                                    if (allocationCreateFromBitmap2 != null) {
                                    }
                                    if (allocationCreateFromBitmap != null) {
                                    }
                                    if (scriptIntrinsicBlurCreate != null) {
                                    }
                                    if (renderScriptCreate != null) {
                                    }
                                    if (bitmapCreateScaledBitmap != null) {
                                    }
                                    return null;
                                } finally {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            allocationCreateFromBitmap2 = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        allocationCreateFromBitmap = null;
                        allocationCreateFromBitmap2 = allocationCreateFromBitmap;
                        th.printStackTrace();
                        if (allocationCreateFromBitmap2 != null) {
                            try {
                                allocationCreateFromBitmap2.destroy();
                            } catch (Throwable unused6) {
                            }
                        }
                        if (allocationCreateFromBitmap != null) {
                            try {
                                allocationCreateFromBitmap.destroy();
                            } catch (Throwable unused7) {
                            }
                        }
                        if (scriptIntrinsicBlurCreate != null) {
                            try {
                                scriptIntrinsicBlurCreate.destroy();
                            } catch (Throwable unused8) {
                            }
                        }
                        if (renderScriptCreate != null) {
                            try {
                                renderScriptCreate.destroy();
                            } catch (Throwable unused9) {
                            }
                        }
                        if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != bitmap) {
                            try {
                                if (!bitmapCreateScaledBitmap.isRecycled()) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                            } catch (Throwable unused10) {
                            }
                        }
                        return null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    scriptIntrinsicBlurCreate = null;
                    allocationCreateFromBitmap = scriptIntrinsicBlurCreate;
                    allocationCreateFromBitmap2 = allocationCreateFromBitmap;
                    th.printStackTrace();
                    if (allocationCreateFromBitmap2 != null) {
                    }
                    if (allocationCreateFromBitmap != null) {
                    }
                    if (scriptIntrinsicBlurCreate != null) {
                    }
                    if (renderScriptCreate != null) {
                    }
                    if (bitmapCreateScaledBitmap != null) {
                        if (!bitmapCreateScaledBitmap.isRecycled()) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th5) {
                th = th5;
                renderScriptCreate = null;
                scriptIntrinsicBlurCreate = null;
            }
        } catch (Throwable th6) {
            th = th6;
            renderScriptCreate = null;
            bitmapCreateScaledBitmap = null;
            scriptIntrinsicBlurCreate = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m78412a(Bitmap bitmap) {
        int i;
        int[] iArr;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr2 = new int[i2];
        bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i3 = width - 1;
        int i4 = height - 1;
        int[] iArr3 = new int[i2];
        int[] iArr4 = new int[i2];
        int[] iArr5 = new int[i2];
        int[] iArr6 = new int[Math.max(width, height)];
        int[] iArr7 = new int[173056];
        for (int i5 = 0; i5 < 173056; i5++) {
            iArr7[i5] = i5 / 676;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 51, 3);
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i6 >= height) {
                break;
            }
            int i9 = -25;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            for (int i19 = 25; i9 <= i19; i19 = 25) {
                int i20 = height;
                int i21 = iArr2[Math.min(i3, Math.max(i9, 0)) + i7];
                int[] iArr9 = iArr8[i9 + 25];
                iArr9[0] = (i21 & 16711680) >> 16;
                iArr9[1] = (i21 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr9[2] = i21 & 255;
                int iAbs = 26 - Math.abs(i9);
                int i22 = iArr9[0];
                i10 = (i22 * iAbs) + i10;
                int i23 = iArr9[1];
                i11 = (i23 * iAbs) + i11;
                int i24 = iArr9[2];
                i12 = (iAbs * i24) + i12;
                if (i9 > 0) {
                    i18 += i22;
                    i17 += i23;
                    i16 += i24;
                } else {
                    i15 += i22;
                    i14 += i23;
                    i13 += i24;
                }
                i9++;
                height = i20;
            }
            int i25 = height;
            int i26 = 0;
            int i27 = 25;
            while (i26 < width) {
                iArr3[i7] = iArr7[i10];
                iArr4[i7] = iArr7[i11];
                iArr5[i7] = iArr7[i12];
                int i28 = i10 - i15;
                int i29 = i11 - i14;
                int i30 = i12 - i13;
                int[] iArr10 = iArr8[(i27 + 26) % 51];
                int i31 = i15 - iArr10[0];
                int i32 = i14 - iArr10[1];
                int i33 = i13 - iArr10[2];
                if (i6 == 0) {
                    iArr = iArr7;
                    iArr6[i26] = Math.min(i26 + 26, i3);
                } else {
                    iArr = iArr7;
                }
                int i34 = iArr2[iArr6[i26] + i8];
                int i35 = (i34 & 16711680) >> 16;
                iArr10[0] = i35;
                int i36 = (i34 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr10[1] = i36;
                int i37 = i34 & 255;
                iArr10[2] = i37;
                int i38 = i18 + i35;
                int i39 = i17 + i36;
                int i40 = i16 + i37;
                i10 = i28 + i38;
                i11 = i29 + i39;
                i12 = i30 + i40;
                i27 = (i27 + 1) % 51;
                int[] iArr11 = iArr8[i27 % 51];
                int i41 = iArr11[0];
                i15 = i31 + i41;
                int i42 = iArr11[1];
                i14 = i32 + i42;
                int i43 = iArr11[2];
                i13 = i33 + i43;
                i18 = i38 - i41;
                i17 = i39 - i42;
                i16 = i40 - i43;
                i7++;
                i26++;
                iArr7 = iArr;
            }
            i8 += width;
            i6++;
            height = i25;
        }
        int[] iArr12 = iArr7;
        int i44 = height;
        int i45 = 0;
        while (i45 < width) {
            int i46 = width * (-25);
            int[] iArr13 = iArr6;
            int[] iArr14 = iArr2;
            int i47 = -25;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            int i52 = 0;
            int i53 = 0;
            int i54 = 0;
            int i55 = 0;
            int i56 = 0;
            for (int i57 = 25; i47 <= i57; i57 = 25) {
                int iMax = Math.max(0, i46) + i45;
                int[] iArr15 = iArr8[i47 + 25];
                iArr15[0] = iArr3[iMax];
                iArr15[1] = iArr4[iMax];
                iArr15[2] = iArr5[iMax];
                int iAbs2 = 26 - Math.abs(i47);
                i48 = (iArr3[iMax] * iAbs2) + i48;
                i49 = (iArr4[iMax] * iAbs2) + i49;
                i50 = (iArr5[iMax] * iAbs2) + i50;
                if (i47 > 0) {
                    i56 += iArr15[0];
                    i55 += iArr15[1];
                    i54 += iArr15[2];
                } else {
                    i53 += iArr15[0];
                    i52 += iArr15[1];
                    i51 += iArr15[2];
                }
                if (i47 < i4) {
                    i46 += width;
                }
                i47++;
            }
            int i58 = i45;
            int i59 = i44;
            int i60 = 0;
            int i61 = 25;
            while (i60 < i59) {
                iArr14[i58] = (iArr14[i58] & (-16777216)) | (iArr12[i48] << 16) | (iArr12[i49] << 8) | iArr12[i50];
                int i62 = i48 - i53;
                int i63 = i49 - i52;
                int i64 = i50 - i51;
                int[] iArr16 = iArr8[(i61 + 26) % 51];
                int i65 = i53 - iArr16[0];
                int i66 = i52 - iArr16[1];
                int i67 = i51 - iArr16[2];
                if (i45 == 0) {
                    i = i59;
                    iArr13[i60] = Math.min(i60 + 26, i4) * width;
                } else {
                    i = i59;
                }
                int i68 = iArr13[i60] + i45;
                int i69 = iArr3[i68];
                iArr16[0] = i69;
                int i70 = iArr4[i68];
                iArr16[1] = i70;
                int i71 = iArr5[i68];
                iArr16[2] = i71;
                int i72 = i56 + i69;
                int i73 = i55 + i70;
                int i74 = i54 + i71;
                i48 = i62 + i72;
                i49 = i63 + i73;
                i50 = i64 + i74;
                i61 = (i61 + 1) % 51;
                int[] iArr17 = iArr8[i61];
                int i75 = iArr17[0];
                i53 = i65 + i75;
                int i76 = iArr17[1];
                i52 = i66 + i76;
                int i77 = iArr17[2];
                i51 = i67 + i77;
                i56 = i72 - i75;
                i55 = i73 - i76;
                i54 = i74 - i77;
                i58 += width;
                i60++;
                i59 = i;
            }
            i44 = i59;
            i45++;
            iArr6 = iArr13;
            iArr2 = iArr14;
        }
        bitmap.setPixels(iArr2, 0, width, 0, 0, width, i44);
        return bitmap;
    }
}
