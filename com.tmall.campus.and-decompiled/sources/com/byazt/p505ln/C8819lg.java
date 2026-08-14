package com.byazt.p505ln;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import com.byazt.p323dg.C7504t;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p772xn.InterfaceC10779cp;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p772xn.InterfaceC10808ww;
import com.byazt.p772xn.InterfaceC10811yz;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.ln.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 68})
public class C8819lg {

    /* JADX INFO: renamed from: a */
    public static vf f39108a;

    /* JADX INFO: renamed from: vf */
    public static volatile File f39109vf;

    /* JADX INFO: renamed from: com.byazt.ln.lg$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        String mo41048a();

        /* JADX INFO: renamed from: vf */
        String mo41049vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m41041vf(final Context context, final String str, final View view, int i) {
        m41043vf(context, str, new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.ln.lg.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(final Bitmap bitmap) {
                C8819lg.m41037a(new Runnable() { // from class: com.byazt.ln.lg.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            View view2 = view;
                            if (view2 != null) {
                                view2.setBackground(new BitmapDrawable(context.getResources(), bitmap));
                            }
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                });
            }
        }, i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m41042vf(final Context context, final String str, final ImageView imageView, int i) {
        m41043vf(context, str, new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.ln.lg.2
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(final Bitmap bitmap) {
                C8819lg.m41037a(new Runnable() { // from class: com.byazt.ln.lg.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ImageView imageView2 = imageView;
                            if (imageView2 != null) {
                                imageView2.setImageDrawable(new BitmapDrawable(context.getResources(), bitmap));
                            }
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                });
            }
        }, i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m41043vf(Context context, final String str, final InterfaceC10458vf<Bitmap> interfaceC10458vf, final int i) {
        InterfaceC10808ww interfaceC10808ww = (InterfaceC10808ww) C9619dt.getService("local_img_loader");
        File file = !TextUtils.isEmpty(f39108a.mo41048a()) ? new File(m41040vf(context), f39108a.mo41048a()) : null;
        String absolutePath = file != null ? file.getAbsolutePath() : null;
        interfaceC10808ww.from(m41039vf(absolutePath, C7504t.m32100vf(str))).cacheDir(absolutePath).isLocalRes(true).sync(true).config(Bitmap.Config.ARGB_8888).type(2).mo35635to(new InterfaceC10782e() { // from class: com.byazt.ln.lg.3
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                Bitmap bitmap = interfaceC10800qa != null ? (Bitmap) interfaceC10800qa.getResult() : null;
                if (bitmap != null) {
                    C8819lg.m41036a(bitmap, (InterfaceC10458vf<Bitmap>) interfaceC10458vf, i);
                } else {
                    C8819lg.m41038a(str, (InterfaceC10458vf<Bitmap>) interfaceC10458vf, i);
                }
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i2, String str2, Throwable th) {
                C8819lg.m41038a(str, (InterfaceC10458vf<Bitmap>) interfaceC10458vf, i);
            }
        }, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m41038a(String str, final InterfaceC10458vf<Bitmap> interfaceC10458vf, final int i) {
        vf vfVar = f39108a;
        ((InterfaceC10779cp) C9619dt.getService("img_service")).from(((vfVar == null || TextUtils.isEmpty(vfVar.mo41049vf())) ? null : f39108a.mo41049vf()) + str).config(Bitmap.Config.ARGB_8888).type(2).mo35634to(new InterfaceC10782e() { // from class: com.byazt.ln.lg.4
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i2, String str2, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                Bitmap bitmap = interfaceC10800qa != null ? (Bitmap) interfaceC10800qa.getResult() : null;
                if (bitmap != null) {
                    C8819lg.m41036a(bitmap, (InterfaceC10458vf<Bitmap>) interfaceC10458vf, i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m41036a(final Bitmap bitmap, final InterfaceC10458vf<Bitmap> interfaceC10458vf, final int i) {
        if (bitmap.isRecycled()) {
            return;
        }
        m41037a(new Runnable() { // from class: com.byazt.ln.lg.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int i2 = i;
                    if (i2 >= 160) {
                        bitmap.setDensity(i2);
                    }
                    interfaceC10458vf.mo26956vf(bitmap);
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC10811yz m41039vf(final String str, final String str2) {
        return new InterfaceC10811yz() { // from class: com.byazt.ln.lg.6
            @Override // com.byazt.p772xn.InterfaceC10811yz
            public SparseArray<Object> extra() {
                return null;
            }

            @Override // com.byazt.p772xn.InterfaceC10811yz
            public int getMemoryCacheSize() {
                return 524288;
            }

            @Override // com.byazt.p772xn.InterfaceC10811yz
            public int getRawCacheSize() {
                return 0;
            }

            @Override // com.byazt.p772xn.InterfaceC10811yz
            public String getCacheDir() {
                return str;
            }

            @Override // com.byazt.p772xn.InterfaceC10811yz
            public String getName() {
                return str2;
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static File m41040vf(Context context) {
        if (f39109vf == null) {
            try {
                File file = new File(C8821mj.m41055a(context, false, null), "tt_img_cac");
                file.mkdirs();
                f39109vf = file;
            } catch (Throwable th) {
                C8826qa.m41125dt("LocalResCacheHelp", th.getMessage());
            }
        }
        return f39109vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m41037a(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            C8811fo.m40998a().post(runnable);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41045vf(vf vfVar) {
        f39108a = vfVar;
    }
}
