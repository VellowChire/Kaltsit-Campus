package com.byazt.p670ta;

import android.text.TextUtils;
import com.byazt.cxp.C7463t;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.byazt.ta.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE, 16})
public class C10096vf {

    /* JADX INFO: renamed from: vf */
    public static AtomicBoolean f45521vf;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m49116vf() {
        boolean z;
        try {
            AtomicBoolean atomicBoolean = f45521vf;
            if (atomicBoolean != null) {
                return atomicBoolean.get();
            }
            File file = new File(C8821mj.m41059vf(C9390c.getContext(), false, null).getParent(), "/pangle_p/com.byted.pangle");
            file.getAbsolutePath();
            if (file.exists()) {
                final StringBuilder sb = new StringBuilder("^version-(\\d+)$");
                file.listFiles();
                File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.byazt.ta.vf.1
                    @Override // java.io.FileFilter
                    public boolean accept(File file2) {
                        if (file2 == null) {
                            return false;
                        }
                        try {
                            int i = C9414td.f41929dt;
                            Matcher matcher = Pattern.compile(sb.toString()).matcher(file2.getName());
                            String strGroup = matcher.find() ? matcher.group() : "";
                            return (TextUtils.isEmpty(strGroup) ? 0 : Integer.parseInt(strGroup.substring(8))) > i;
                        } catch (Exception e) {
                            C8826qa.m41139vf(e);
                            return file2.getName().matches(sb.toString());
                        }
                    }
                });
                z = (fileArrListFiles == null || fileArrListFiles.length == 0) ? false : true;
            }
            m49115vf(z);
            return z;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m49115vf(boolean z) {
        if (f45521vf == null) {
            f45521vf = new AtomicBoolean();
        }
        f45521vf.set(z);
        C9420y.m44864qa().m44912lg();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49110a() {
        return m49117w() && m49111dt() && m49116vf();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m49114t() {
        Boolean bool = C9414td.f41935vf;
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m49111dt() {
        return C7463t.m31802vf().m31812g() == 0;
    }

    /* JADX INFO: renamed from: i */
    public static int m49112i() {
        return C9414td.f41934t ? 1 : 0;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m49117w() {
        return C9414td.f41934t;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m49113mj() {
        return m49117w() && C9420y.m44864qa().m44899gn();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m49118y() {
        return C7463t.m31802vf().m31811fo();
    }
}
