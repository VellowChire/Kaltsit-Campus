package com.byazt.p402h;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.byazt.p356et.C7703w;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p620r.C9696t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.h.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 417, 15})
public class C8094t {

    /* JADX INFO: renamed from: a */
    public static volatile C8094t f34974a = null;

    /* JADX INFO: renamed from: vf */
    public static int f34975vf = 8;

    /* JADX INFO: renamed from: t */
    public vf<Integer, Bitmap> f34976t;

    /* JADX INFO: renamed from: com.byazt.h.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 417, 77})
    public static class vf<K, T> extends LinkedHashMap<K, T> {

        /* JADX INFO: renamed from: vf */
        public final int f34980vf;

        public vf(int i, int i2) {
            super(i2, 0.75f, true);
            this.f34980vf = i;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, T> entry) {
            return size() > this.f34980vf;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8094t m36346vf() {
        if (f34974a == null) {
            synchronized (C8094t.class) {
                try {
                    if (f34974a == null) {
                        f34974a = new C8094t();
                    }
                } finally {
                }
            }
        }
        return f34974a;
    }

    private C8094t() {
        this.f34976t = null;
        int i = f34975vf;
        this.f34976t = new vf<>(i, i / 2);
    }

    /* JADX INFO: renamed from: vf */
    public Bitmap m36348vf(int i) {
        return this.f34976t.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: vf */
    public void m36349vf(final int i, final String str) {
        if (TextUtils.isEmpty(str) || m36348vf(i) != null) {
            return;
        }
        C9018t.m42237ju().submit(new Runnable() { // from class: com.byazt.h.t.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                ByteArrayOutputStream byteArrayOutputStreamM36343a;
                ByteArrayInputStream byteArrayInputStream;
                ByteArrayInputStream byteArrayInputStream2;
                Throwable th;
                InputStream inputStreamMo32906vf;
                Exception e;
                try {
                    InterfaceC8201g interfaceC8201gM42266vf = C9018t.m42266vf(true, 0, str, null);
                    if (interfaceC8201gM42266vf != null) {
                        inputStreamMo32906vf = interfaceC8201gM42266vf.mo32906vf();
                        try {
                            byteArrayOutputStreamM36343a = C8094t.m36343a(inputStreamMo32906vf);
                            try {
                                byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStreamM36343a.toByteArray());
                                try {
                                    byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStreamM36343a.toByteArray());
                                    try {
                                        try {
                                            BitmapFactory.Options options = new BitmapFactory.Options();
                                            options.inJustDecodeBounds = true;
                                            BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                                            int iM46464vf = C9696t.m46464vf(C9018t.m42238k(), 44.0f);
                                            options.inSampleSize = C8094t.m36344vf(iM46464vf, iM46464vf, options);
                                            options.inJustDecodeBounds = false;
                                            C8094t.this.f34976t.put(Integer.valueOf(i), BitmapFactory.decodeStream(byteArrayInputStream2, null, options));
                                            C7703w.m33547vf(inputStreamMo32906vf, byteArrayOutputStreamM36343a, byteArrayInputStream, byteArrayInputStream2);
                                            return;
                                        } catch (Exception e2) {
                                            e = e2;
                                            C8826qa.m41139vf(e);
                                            C7703w.m33547vf(inputStreamMo32906vf, byteArrayOutputStreamM36343a, byteArrayInputStream, byteArrayInputStream2);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        C7703w.m33547vf(inputStreamMo32906vf, byteArrayOutputStreamM36343a, byteArrayInputStream, byteArrayInputStream2);
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    byteArrayInputStream2 = null;
                                    e = e3;
                                } catch (Throwable th3) {
                                    byteArrayInputStream2 = null;
                                    th = th3;
                                    C7703w.m33547vf(inputStreamMo32906vf, byteArrayOutputStreamM36343a, byteArrayInputStream, byteArrayInputStream2);
                                    throw th;
                                }
                            } catch (Exception e4) {
                                byteArrayInputStream2 = null;
                                e = e4;
                                byteArrayInputStream = null;
                            } catch (Throwable th4) {
                                byteArrayInputStream2 = null;
                                th = th4;
                                byteArrayInputStream = null;
                            }
                        } catch (Exception e5) {
                            byteArrayInputStream = null;
                            byteArrayInputStream2 = null;
                            e = e5;
                            byteArrayOutputStreamM36343a = null;
                        } catch (Throwable th5) {
                            byteArrayInputStream = null;
                            byteArrayInputStream2 = null;
                            th = th5;
                            byteArrayOutputStreamM36343a = null;
                        }
                    } else {
                        C7703w.m33547vf(null, null, null, null);
                        return;
                    }
                } catch (Exception e6) {
                    byteArrayOutputStreamM36343a = null;
                    byteArrayInputStream = null;
                    byteArrayInputStream2 = null;
                    e = e6;
                    inputStreamMo32906vf = null;
                } catch (Throwable th6) {
                    byteArrayOutputStreamM36343a = null;
                    byteArrayInputStream = null;
                    byteArrayInputStream2 = null;
                    th = th6;
                    inputStreamMo32906vf = null;
                }
                C8826qa.m41139vf(e);
                C7703w.m33547vf(inputStreamMo32906vf, byteArrayOutputStreamM36343a, byteArrayInputStream, byteArrayInputStream2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static int m36344vf(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 > i || options.outHeight > i2) {
            return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static ByteArrayOutputStream m36343a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i >= 0) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream;
            }
        }
    }
}
