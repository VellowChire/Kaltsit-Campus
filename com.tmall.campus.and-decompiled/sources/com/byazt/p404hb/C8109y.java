package com.byazt.p404hb;

import com.alipay.sdk.p048m.p079p.AbstractC3753e;
import com.byazt.p397gs.C8057vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hb.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 92, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8109y {

    /* JADX INFO: renamed from: vf */
    public static C8057vf f35077vf;

    /* JADX INFO: renamed from: vf */
    public static void m36467vf() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            File file = new File(C8104i.m36406mj(), "temp_pkg_info.json");
            long length = file.length();
            Long lValueOf = Long.valueOf(length);
            if (length > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[lValueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    C8057vf c8057vfM36078vf = C8057vf.m36078vf(new JSONObject(new String(bArr, SymbolExpUtil.CHARSET_UTF8)));
                    if (c8057vfM36078vf != null) {
                        f35077vf = c8057vfM36078vf;
                    }
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C8826qa.m41128t(AbstractC3753e.f5409g, "version init error", th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th3;
                    }
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C8057vf m36463a() {
        return f35077vf;
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m36468vf(C8057vf c8057vf) {
        if (c8057vf != null) {
            if (c8057vf.mo32181w()) {
                f35077vf = c8057vf;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m36466t() {
        AbstractC8106t.m36436vf(C8104i.m36406mj(), m36463a(), "temp_pkg_info.json");
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36469vf(String str) {
        return AbstractC8106t.m36437vf(m36463a(), str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36464a(C8057vf c8057vf) {
        return AbstractC8106t.m36435t(m36463a(), c8057vf);
    }

    /* JADX INFO: renamed from: dt */
    public static void m36465dt() {
        AbstractC8106t.m36434a(C8104i.m36406mj(), m36463a(), "temp_pkg_info.json");
        f35077vf = null;
    }
}
