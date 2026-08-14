package com.byazt.p368fk;

import android.util.Pair;
import com.byazt.p401gx.C8090w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.fk.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THREAD_PRIORITY, 120})
public class C7784mj {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC7783i f33261vf;

    public C7784mj(InterfaceC7783i interfaceC7783i) {
        this.f33261vf = interfaceC7783i;
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public Pair<EnumC7785t, InputStream> m34297vf(String str) {
        EnumC7785t enumC7785t;
        try {
            File fileM34294a = m34294a(str);
            if (fileM34294a == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM34294a);
            if (fileM34294a.getAbsolutePath().endsWith(".zip")) {
                enumC7785t = EnumC7785t.ZIP;
            } else {
                enumC7785t = EnumC7785t.JSON;
            }
            C8090w.m36332vf("Cache hit for " + str + " at " + fileM34294a.getAbsolutePath());
            return new Pair<>(enumC7785t, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public File m34298vf(String str, InputStream inputStream, EnumC7785t enumC7785t) throws IOException {
        File file = new File(m34295vf(), m34296vf(str, enumC7785t, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m34299vf(String str, EnumC7785t enumC7785t) {
        File file = new File(m34295vf(), m34296vf(str, enumC7785t, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        C8090w.m36332vf("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        C8090w.m36330a("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* JADX INFO: renamed from: a */
    private File m34294a(String str) throws FileNotFoundException {
        File file = new File(m34295vf(), m34296vf(str, EnumC7785t.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m34295vf(), m34296vf(str, EnumC7785t.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private File m34295vf() {
        File fileMo34293vf = this.f33261vf.mo34293vf();
        if (fileMo34293vf.isFile()) {
            fileMo34293vf.delete();
        }
        if (!fileMo34293vf.exists()) {
            fileMo34293vf.mkdirs();
        }
        return fileMo34293vf;
    }

    /* JADX INFO: renamed from: vf */
    private static String m34296vf(String str, EnumC7785t enumC7785t, boolean z) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? enumC7785t.m34300vf() : enumC7785t.f33265t);
        return sb.toString();
    }
}
