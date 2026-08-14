package com.meishu.sdk.core.utils;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.Log;
import com.luck.picture.lib.config.PictureMimeType;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.utils.C16118s0;
import com.meishu.sdk.meishu_ad.view.player.C16289d;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.f0 */
/* JADX INFO: compiled from: ImageUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16079f0 {

    /* JADX INFO: renamed from: a */
    public static RenderScript f60189a;

    /* JADX INFO: renamed from: b */
    public static final List<String> f60190b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.f0$a */
    /* JADX INFO: compiled from: ImageUtil.java */
    public class a implements InterfaceC16134y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f60191a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ b f60192b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ File f60193c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ File f60194d;

        public a(String str, b bVar, File file, File file2) {
            this.f60191a = str;
            this.f60192b = bVar;
            this.f60193c = file;
            this.f60194d = file2;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onFailure(@NotNull IOException iOException) {
            try {
                C16079f0.f60190b.remove(this.f60191a);
            } catch (Exception unused) {
            }
            b bVar = this.f60192b;
            if (bVar != null) {
                ((C16118s0.a) bVar).m71981a(false);
            }
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
            b bVar;
            FileOutputStream fileOutputStream = null;
            boolean z = false;
            try {
                if (httpResponse.isSuccessful()) {
                    byte[] responseBody = httpResponse.getResponseBody();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(this.f60193c);
                    try {
                        fileOutputStream2.write(responseBody);
                        fileOutputStream2.close();
                        if (this.f60193c.renameTo(this.f60194d)) {
                            z = true;
                        } else {
                            LogUtil.m71802e("ImageUtil", "rename error");
                        }
                        fileOutputStream = fileOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        try {
                            th.printStackTrace();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            try {
                                C16079f0.f60190b.remove(this.f60191a);
                            } catch (Exception unused2) {
                            }
                            bVar = this.f60192b;
                            if (bVar == null) {
                                return;
                            }
                        } finally {
                        }
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                try {
                    C16079f0.f60190b.remove(this.f60191a);
                } catch (Exception unused4) {
                }
                bVar = this.f60192b;
                if (bVar == null) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            ((C16118s0.a) bVar).m71981a(z);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.f0$b */
    /* JADX INFO: compiled from: ImageUtil.java */
    public interface b {
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m71880a(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        try {
            Bitmap.Config config = bitmap.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                bitmap = bitmap.copy(config2, true);
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 4, bitmap.getHeight() / 4, false);
            Log.i("ImageUtil", "scale size:" + bitmapCreateScaledBitmap.getWidth() + AtomString.ATOM__star_ + bitmapCreateScaledBitmap.getHeight());
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(f60189a, bitmapCreateScaledBitmap);
            Allocation allocationCreateTyped = Allocation.createTyped(f60189a, allocationCreateFromBitmap.getType());
            RenderScript renderScript = f60189a;
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.setRadius(i);
            scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
            allocationCreateTyped.copyTo(bitmapCreateScaledBitmap);
            f60189a.destroy();
            return bitmapCreateScaledBitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m71886b(String str) {
        MediaMetadataRetriever mediaMetadataRetriever;
        Bitmap frameAtTime = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever = null;
            }
            try {
                if (str.trim().toLowerCase().contains("m3u8") || !str.trim().toLowerCase().startsWith("http")) {
                    mediaMetadataRetriever.setDataSource(str);
                } else {
                    mediaMetadataRetriever.setDataSource(new C16289d(str));
                }
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L);
                mediaMetadataRetriever.release();
            } catch (Throwable th2) {
                th = th2;
                try {
                    LogUtil.m71802e("getFramePictures ERROR:", th.toString());
                    if (mediaMetadataRetriever != null) {
                        mediaMetadataRetriever.release();
                    }
                    return frameAtTime;
                } catch (Throwable th3) {
                    if (mediaMetadataRetriever != null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable unused2) {
        }
        return frameAtTime;
    }

    /* JADX INFO: renamed from: b */
    public static File m71887b() {
        try {
            File file = new File(AdSdk.getContext().getFilesDir(), "def_images");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71884a(byte[] bArr) {
        return bArr.length >= 4 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    /* JADX INFO: renamed from: a */
    public static void m71883a(String str, boolean z, b bVar) {
        if (z) {
            try {
                m71882a();
            } catch (Throwable th) {
                th.printStackTrace();
                if (bVar != null) {
                    ((C16118s0.a) bVar).m71981a(false);
                    return;
                }
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            if (bVar != null) {
                ((C16118s0.a) bVar).m71981a(false);
                return;
            }
            return;
        }
        String strM71881a = m71881a(str, PictureMimeType.JPG);
        File file = new File(m71887b(), strM71881a);
        if (file.exists()) {
            if (bVar != null) {
                ((C16118s0.a) bVar).m71981a(true);
                return;
            }
            return;
        }
        List<String> list = f60190b;
        if (list.contains(str)) {
            if (bVar != null) {
                ((C16118s0.a) bVar).m71981a(false);
                return;
            }
            return;
        }
        list.add(str);
        File file2 = new File(m71887b(), strM71881a + "_temp");
        if (file2.exists()) {
            file2.delete();
        }
        C16063a0.m71818a(str, (InterfaceC16134y) new a(str, bVar, file2, file), false);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m71885a(String str) {
        String strM71881a;
        File file;
        byte[] byteArray = null;
        try {
            strM71881a = m71881a(str, PictureMimeType.JPG);
            file = new File(m71887b(), strM71881a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (file.exists()) {
            AdSdk.getSharedPreferences().edit().putLong(strM71881a, System.currentTimeMillis()).apply();
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        fileInputStream.close();
                        byteArrayOutputStream.close();
                        byteArray = byteArrayOutputStream.toByteArray();
                        return byteArray;
                    }
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return null;
            }
        }
        return byteArray;
    }

    /* JADX INFO: renamed from: a */
    public static String m71881a(String str, String str2) throws Exception {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b2)));
            }
            return sb.toString() + str2;
        } catch (Exception unused) {
            return String.valueOf(str.hashCode()) + str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71882a() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File[] fileArrListFiles = m71887b().listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = AdSdk.getSharedPreferences().edit();
            boolean z = false;
            for (File file : fileArrListFiles) {
                String name = file.getName();
                long jLastModified = AdSdk.getSharedPreferences().getLong(name, 0L);
                if (jLastModified == 0) {
                    jLastModified = file.lastModified();
                }
                if (jCurrentTimeMillis - jLastModified > 2592000000L && file.delete()) {
                    editorEdit.remove(name);
                    System.out.println("删除过期缓存文件: " + name);
                    z = true;
                }
            }
            if (z) {
                editorEdit.apply();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
