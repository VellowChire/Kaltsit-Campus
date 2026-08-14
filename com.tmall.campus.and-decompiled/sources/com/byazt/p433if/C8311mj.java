package com.byazt.p433if;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8090w;
import com.byazt.p436ii.C8350p;
import com.byazt.p545nl.C9151a;
import com.byazt.p626rg.C9752t;
import com.byazt.p626rg.C9754w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.RawRes;
import com.bytedance.component.sdk.annotation.WorkerThread;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.byazt.if.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 120})
public class C8311mj {

    /* JADX INFO: renamed from: vf */
    public static final Map<String, C8308ju<C8317w>> f36616vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public static final Set<Object> f36614a = new HashSet();

    /* JADX INFO: renamed from: t */
    public static final byte[] f36615t = {80, 75, 3, 4};

    /* JADX INFO: renamed from: vf */
    public static void m38031vf(int i) {
        C9754w.m46999vf().m47001vf(i);
    }

    /* JADX INFO: renamed from: vf */
    public static C8308ju<C8317w> m38022vf(Context context, String str) {
        return m38023vf(context, str, str);
    }

    /* JADX INFO: renamed from: vf */
    public static C8308ju<C8317w> m38023vf(final Context context, final String str, final String str2) {
        return m38025vf(str2, new Callable<C8309l<C8317w>>() { // from class: com.byazt.if.mj.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public C8309l<C8317w> call() throws Exception {
                C8309l<C8317w> c8309lM34307vf = C8306i.m37977vf(context).m34307vf(context, str, str2);
                if (str2 != null && c8309lM34307vf.m37995vf() != null) {
                    C9754w.m46999vf().m47002vf(str2, c8309lM34307vf.m37995vf());
                }
                return c8309lM34307vf;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static C8308ju<C8317w> m38009a(Context context, String str) {
        return m38010a(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: a */
    public static C8308ju<C8317w> m38010a(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m38025vf(str2, new Callable<C8309l<C8317w>>() { // from class: com.byazt.if.mj.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public C8309l<C8317w> call() throws Exception {
                return C8311mj.m38017t(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: t */
    public static C8309l<C8317w> m38016t(Context context, String str) {
        return m38017t(context, str, "asset_" + str);
    }

    @WorkerThread
    /* JADX INFO: renamed from: t */
    public static C8309l<C8317w> m38017t(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return m38014a(context.getAssets().open(str), str2);
            }
            return m38026vf(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new C8309l<>((Throwable) e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8308ju<C8317w> m38020vf(Context context, @RawRes int i) {
        return m38021vf(context, i, m38018t(context, i));
    }

    /* JADX INFO: renamed from: vf */
    public static C8308ju<C8317w> m38021vf(Context context, @RawRes final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m38025vf(str, new Callable<C8309l<C8317w>>() { // from class: com.byazt.if.mj.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public C8309l<C8317w> call() throws Exception {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return C8311mj.m38012a(context2, i, str);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static C8309l<C8317w> m38011a(Context context, @RawRes int i) {
        return m38012a(context, i, m38018t(context, i));
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static C8309l<C8317w> m38012a(Context context, @RawRes int i, String str) {
        try {
            return m38014a(context.getResources().openRawResource(i), m38018t(context, i));
        } catch (Resources.NotFoundException e) {
            return new C8309l<>((Throwable) e);
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m38018t(Context context, @RawRes int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append(m38034vf(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m38034vf(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: vf */
    public static C8308ju<C8317w> m38024vf(final InputStream inputStream, final String str) {
        return m38025vf(str, new Callable<C8309l<C8317w>>() { // from class: com.byazt.if.mj.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public C8309l<C8317w> call() throws Exception {
                return C8311mj.m38014a(inputStream, str);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static C8309l<C8317w> m38014a(InputStream inputStream, String str) {
        return m38029vf(inputStream, str, true);
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    private static C8309l<C8317w> m38029vf(InputStream inputStream, String str, boolean z) {
        try {
            return m38027vf(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                C8084fo.m36276vf(inputStream);
            }
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public static C8309l<C8317w> m38027vf(JsonReader jsonReader, String str) {
        return m38028vf(jsonReader, str, true);
    }

    /* JADX INFO: renamed from: vf */
    private static C8309l<C8317w> m38028vf(JsonReader jsonReader, String str, boolean z) {
        try {
            try {
                C8317w c8317wM38271vf = C8350p.m38271vf(jsonReader);
                C9754w.m46999vf().m47002vf(str, c8317wM38271vf);
                C8309l<C8317w> c8309l = new C8309l<>(c8317wM38271vf);
                if (z) {
                    m38032vf(jsonReader);
                }
                return c8309l;
            } catch (Exception e) {
                C8309l<C8317w> c8309l2 = new C8309l<>(e);
                if (z) {
                    m38032vf(jsonReader);
                }
                return c8309l2;
            }
        } catch (Throwable th) {
            if (z) {
                m38032vf(jsonReader);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m38032vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public static C8309l<C8317w> m38026vf(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return m38013a(context, zipInputStream, str);
        } finally {
            C8084fo.m36276vf(zipInputStream);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0112 A[Catch: IOException -> 0x0025, TryCatch #2 {IOException -> 0x0025, blocks: (B:3:0x000a, B:6:0x0014, B:8:0x0020, B:66:0x014e, B:11:0x0028, B:13:0x0034, B:14:0x0039, B:16:0x0045, B:17:0x005c, B:20:0x0068, B:22:0x0070, B:24:0x0078, B:27:0x0082, B:29:0x008a, B:32:0x0093, B:33:0x0098, B:35:0x009e, B:36:0x00a7, B:58:0x0108, B:60:0x0112, B:61:0x012c, B:57:0x00ea, B:62:0x0130, B:64:0x0136, B:65:0x013f, B:37:0x00c0, B:46:0x00d9, B:56:0x00e9, B:55:0x00e6), top: B:123:0x000a, inners: #5 }] */
    @WorkerThread
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C8309l<C8317w> m38013a(Context context, ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            C8317w c8317wM37995vf = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    c8317wM37995vf = m38028vf(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).m37995vf();
                } else if (name.endsWith(PictureMimeType.PNG) || name.endsWith(".webp") || name.endsWith(PictureMimeType.JPG) || name.endsWith(".jpeg")) {
                    if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] strArrSplit = name.split("/");
                        map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                } else if (name.endsWith(".ttf") || name.endsWith(".otf")) {
                    if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] strArrSplit2 = name.split("/");
                        String str2 = strArrSplit2[strArrSplit2.length - 1];
                        String str3 = str2.split("\\.")[0];
                        File file = new File(C9151a.m42943a(context), str2);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i = zipInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i);
                                }
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                    }
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            C8090w.m36333vf("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th4);
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                            }
                            map2.put(str3, typefaceCreateFromFile);
                            nextEntry = zipInputStream.getNextEntry();
                        }
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            C8090w.m36330a("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                        }
                        map2.put(str3, typefaceCreateFromFile2);
                    }
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (c8317wM37995vf == null) {
                return new C8309l<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                C8304g c8304gM38019vf = m38019vf(c8317wM37995vf, (String) entry.getKey());
                if (c8304gM38019vf != null) {
                    c8304gM38019vf.m37963vf(C8084fo.m36270vf((Bitmap) entry.getValue(), c8304gM38019vf.m37962vf(), c8304gM38019vf.m37950a()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z = false;
                for (C9752t c9752t : c8317wM37995vf.m38064qa().values()) {
                    if (c9752t.m46991vf().equals(entry2.getKey())) {
                        c9752t.m46992vf((Typeface) entry2.getValue());
                        z = true;
                    }
                }
                if (!z) {
                    C8090w.m36330a("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, C8304g>> it = c8317wM37995vf.m38053cz().entrySet().iterator();
                while (it.hasNext()) {
                    C8304g value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strM37956ju = value.m37956ju();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strM37956ju.startsWith("data:") && strM37956ju.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strM37956ju.substring(strM37956ju.indexOf(44) + 1), 0);
                            value.m37963vf(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException e) {
                            C8090w.m36333vf("data URL did not have correct base64 format.", e);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, C8304g> entry3 : c8317wM37995vf.m38053cz().entrySet()) {
                if (entry3.getValue().m37958lg() == null) {
                    return new C8309l<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().m37956ju()));
                }
            }
            if (str != null) {
                C9754w.m46999vf().m47002vf(str, c8317wM37995vf);
            }
            return new C8309l<>(c8317wM37995vf);
        } catch (IOException e2) {
            return new C8309l<>((Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static C8304g m38019vf(C8317w c8317w, String str) {
        for (C8304g c8304g : c8317w.m38053cz().values()) {
            if (c8304g.m37956ju().equals(str)) {
                return c8304g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static C8308ju<C8317w> m38025vf(final String str, Callable<C8309l<C8317w>> callable) {
        final C8317w c8317wM47000vf = str == null ? null : C9754w.m46999vf().m47000vf(str);
        if (c8317wM47000vf != null) {
            return new C8308ju<>(new Callable<C8309l<C8317w>>() { // from class: com.byazt.if.mj.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public C8309l<C8317w> call() throws Exception {
                    return new C8309l<>(c8317wM47000vf);
                }
            });
        }
        if (str != null) {
            Map<String, C8308ju<C8317w>> map = f36616vf;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C8308ju<C8317w> c8308ju = new C8308ju<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c8308ju.m37993vf(new InterfaceC8303fo<C8317w>() { // from class: com.byazt.if.mj.2
                @Override // com.byazt.p433if.InterfaceC8303fo
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo37941vf(C8317w c8317w) {
                    C8311mj.f36616vf.remove(str);
                    atomicBoolean.set(true);
                    if (C8311mj.f36616vf.size() == 0) {
                        C8311mj.m38015a(true);
                    }
                }
            });
            c8308ju.m37992t(new InterfaceC8303fo<Throwable>() { // from class: com.byazt.if.mj.3
                @Override // com.byazt.p433if.InterfaceC8303fo
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo37941vf(Throwable th) {
                    C8311mj.f36616vf.remove(str);
                    atomicBoolean.set(true);
                    if (C8311mj.f36616vf.size() == 0) {
                        C8311mj.m38015a(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, C8308ju<C8317w>> map2 = f36616vf;
                map2.put(str, c8308ju);
                if (map2.size() == 1) {
                    m38015a(false);
                }
            }
        }
        return c8308ju;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m38015a(boolean z) {
        ArrayList arrayList = new ArrayList(f36614a);
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.get(i);
        }
    }
}
