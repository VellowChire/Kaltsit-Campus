package com.byazt.p587pl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1;
import com.byazt.eyz.C7725vf;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7098my;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p353ep.C7669a;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8818l;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8834y;
import com.byazt.p537nb.C9093h;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10787h;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p797yu.GifView;
import com.byazt.p817zn.C11138qa;
import com.byazt.p823zt.C11200w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.pl.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 71})
public class C9487dt implements InterfaceC7249vf {

    /* JADX INFO: renamed from: com.byazt.pl.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo45361vf(Drawable drawable);
    }

    @Override // com.byazt.p283bm.InterfaceC7249vf
    /* JADX INFO: renamed from: vf */
    public void mo29971vf(C9093h c9093h, String str, ImageView imageView, InterfaceC7249vf.vf vfVar) {
        if (imageView instanceof GifView) {
            final GifView gifView = (GifView) imageView;
            gifView.setAdjustViewBounds(true);
            gifView.setBackgroundColor(0);
            C8661a.m40084vf(str).type(3).config(Bitmap.Config.RGB_565).mo35634to(new InterfaceC10782e() { // from class: com.byazt.pl.dt.1
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str2, Throwable th) {
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                    try {
                        Object result = interfaceC10800qa.getResult();
                        if (result instanceof byte[]) {
                            if (interfaceC10800qa.isGif()) {
                                gifView.m53632vf((byte[]) result, false);
                                gifView.setRepeatConfig(true);
                                gifView.m53630a();
                                return;
                            } else {
                                gifView.setImageDrawable(C11138qa.m54612vf((byte[]) result, 0));
                                return;
                            }
                        }
                        if (result instanceof Bitmap) {
                            gifView.setImageBitmap((Bitmap) result);
                        }
                    } catch (Throwable th) {
                        onFailed(1002, "", th);
                    }
                }
            });
            return;
        }
        InterfaceC10787h interfaceC10787hM40084vf = C8661a.m40084vf(str);
        m45353vf(c9093h, interfaceC10787hM40084vf, str);
        interfaceC10787hM40084vf.mo35633to(imageView);
    }

    @Override // com.byazt.p283bm.InterfaceC7249vf
    /* JADX INFO: renamed from: vf */
    public void mo29970vf(C9093h c9093h, String str, final ImageView imageView, int i, int i2, InterfaceC7249vf.vf vfVar) {
        InterfaceC10787h interfaceC10787hType = C8661a.m40084vf(str).type(3);
        m45353vf(c9093h, interfaceC10787hType, str);
        interfaceC10787hType.mo35634to(new InterfaceC10782e() { // from class: com.byazt.pl.dt.2
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i3, String str2, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(final InterfaceC10800qa interfaceC10800qa) {
                if (imageView.isAttachedToWindow()) {
                    C9487dt.this.m45355vf(interfaceC10800qa, imageView);
                } else {
                    imageView.post(new Runnable() { // from class: com.byazt.pl.dt.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            C9487dt.this.m45355vf(interfaceC10800qa, imageView);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45355vf(InterfaceC10800qa interfaceC10800qa, ImageView imageView) {
        try {
            Object result = interfaceC10800qa.getResult();
            if (result instanceof byte[]) {
                if (!interfaceC10800qa.isGif() && !m45359a((byte[]) result)) {
                    if (m45360vf((byte[]) result)) {
                        C11200w.m54945vf(imageView, (byte[]) result, imageView.getWidth(), imageView.getHeight());
                        return;
                    }
                    int iM28613vf = C7098my.m28613vf(imageView.getWidth(), imageView.getHeight());
                    Bitmap bitmapM33742vf = new C7725vf(imageView.getWidth(), imageView.getHeight(), imageView.getScaleType(), Bitmap.Config.RGB_565, imageView.getWidth() / iM28613vf, imageView.getHeight() / iM28613vf).m33742vf((byte[]) result);
                    if (bitmapM33742vf != null) {
                        imageView.setImageBitmap(bitmapM33742vf);
                        return;
                    }
                    return;
                }
                if (Build.VERSION.SDK_INT <= 30) {
                    m45356vf((byte[]) result, imageView);
                    return;
                } else {
                    C11200w.m54945vf(imageView, (byte[]) result, imageView.getWidth(), imageView.getHeight());
                    return;
                }
            }
            if (result instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) result);
            }
        } catch (Throwable th) {
            C8826qa.m41128t("ImageLoaderProvider", "Ugen load image failed", th);
        }
    }

    @Override // com.byazt.p283bm.InterfaceC7249vf
    /* JADX INFO: renamed from: vf */
    public void mo29972vf(C9093h c9093h, String str, InterfaceC7249vf.vf vfVar) {
        m45358a(c9093h, str, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    private void m45353vf(C9093h c9093h, InterfaceC10787h interfaceC10787h, String str) {
        Map<String, Object> mapM42642a;
        if (c9093h == null || (mapM42642a = c9093h.m42642a()) == null) {
            return;
        }
        Object obj = mapM42642a.get("image_info");
        if (obj instanceof Map) {
            interfaceC10787h.key((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapM42642a.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        interfaceC10787h.cacheDir(str2);
    }

    /* JADX INFO: renamed from: a */
    public void m45358a(C9093h c9093h, String str, final InterfaceC7249vf.vf vfVar) {
        InterfaceC10787h interfaceC10787hType = C8661a.m40084vf(str).type(1);
        m45353vf(c9093h, interfaceC10787hType, str);
        interfaceC10787hType.mo35634to(new InterfaceC10782e() { // from class: com.byazt.pl.dt.3
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                if (interfaceC10800qa == null) {
                    vfVar.mo27550vf(null);
                    return;
                }
                InterfaceC7249vf.vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    if (interfaceC10800qa.getResult() instanceof Bitmap) {
                        vfVar.mo27550vf((Bitmap) interfaceC10800qa.getResult());
                        return;
                    } else {
                        if (interfaceC10800qa.getResult() instanceof byte[]) {
                            try {
                                vfVar.mo27550vf(BitmapFactory.decodeByteArray((byte[]) interfaceC10800qa.getResult(), 0, ((byte[]) interfaceC10800qa.getResult()).length));
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        return;
                    }
                }
                vfVar2.mo27550vf(null);
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i, String str2, Throwable th) {
                InterfaceC7249vf.vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo27550vf(null);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m45356vf(byte[] bArr, final ImageView imageView) {
        try {
            C8826qa.m41125dt("ImageLoaderProvider", "load animation image");
            m45357vf(bArr, new vf() { // from class: com.byazt.pl.dt.4
                @Override // com.byazt.p587pl.C9487dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo45361vf(final Drawable drawable) {
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.pl.dt.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(drawable)) {
                                AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45357vf(final byte[] bArr, final vf vfVar) {
        C10182i.m49719a(new AbstractRunnableC10183mj("csj_animation_drawable") { // from class: com.byazt.pl.dt.5
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawableM45351t = C9487dt.this.m45351t(bArr);
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo45361vf(drawableM45351t);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public Drawable m45351t(byte[] bArr) {
        FileOutputStream fileOutputStream;
        try {
            boolean zM33293vf = C7669a.m33293vf();
            File fileM41179a = C8834y.m41179a(C9390c.getContext(), zM33293vf, zM33293vf ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileM41179a);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileM41179a));
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return drawableDecodeDrawable;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(C9390c.getContext().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                return bitmapDrawable;
            } catch (Throwable th) {
                th = th;
                try {
                    C8826qa.m41128t("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m45360vf(byte[] bArr) {
        return C11200w.m54947vf(bArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m45359a(byte[] bArr) {
        return TextUtils.equals("png", C8818l.m41031vf(Arrays.copyOfRange(bArr, 0, C8818l.m41030vf()))) && C11200w.m54946vf(bArr);
    }
}
