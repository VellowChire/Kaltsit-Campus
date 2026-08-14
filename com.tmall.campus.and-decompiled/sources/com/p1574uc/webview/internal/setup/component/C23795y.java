package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.io.File;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.y */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23795y {

    /* JADX INFO: renamed from: a */
    public static String f74594a = ".ver_info";

    /* JADX INFO: renamed from: b */
    public static boolean m82064b() {
        return true;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.y$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final boolean f74595a;

        static {
            String str = GlobalSettings.get(MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE, "");
            f74595a = (TextUtils.isEmpty(str) || C23795y.m82062a(str)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82061a() {
        return a.f74595a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82062a(String str) {
        return "disable".equals(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m82058a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str.replace("${NAME}", str2).replace("${ARCH}", EnvInfo.is64Bit() ? "Arm64" : "Arm32");
    }

    /* JADX INFO: renamed from: a */
    public static String m82057a(long j) {
        long jCurrentTimeMillis = j + System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        return String.format("%02d:%02d:%02d.%03d", Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), Integer.valueOf(calendar.get(14)));
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> String m82060a(Map<K, V> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null && !map.isEmpty()) {
            sb.append("{");
            for (K k : map.keySet()) {
                sb.append(String.valueOf(k));
                sb.append(ResponseProtocolType.COMMENT);
                sb.append(map.get(k));
                sb.append(", ");
            }
            if (sb.length() > 2) {
                sb.setLength(sb.length() - 2);
            }
            sb.append(C3781i.f5608d);
        } else {
            sb.append("null");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static <T> String m82059a(Collection<T> collection) {
        StringBuilder sb = new StringBuilder();
        if (collection == null) {
            sb.append("null");
        } else if (collection.isEmpty()) {
            sb.append(DXRecyclerLayout.LOAD_MORE_EMPTY);
        } else {
            sb.append("[");
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(", ");
            }
            if (sb.length() > 2) {
                sb.setLength(sb.length() - 2);
            }
            sb.append("]");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static int m82063b(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2)) {
            return 1;
        }
        if (str.equals(str2)) {
            return 0;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            if (strArrSplit.length >= 3 && strArrSplit2.length >= 3) {
                for (int i = 0; i < 4; i++) {
                    int i2 = Integer.parseInt(strArrSplit[i]);
                    int i3 = Integer.parseInt(strArrSplit2[i]);
                    if (i2 > i3) {
                        return 1;
                    }
                    if (i2 < i3) {
                        return -1;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] m82065b(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length == 2) {
                str = strArrSplit[0];
                str2 = strArrSplit[1];
            } else {
                str2 = "";
            }
        }
        return new String[]{str, str2};
    }

    /* JADX INFO: renamed from: a */
    public static long m82056a(File file) {
        File[] fileArrListFiles;
        long jM82056a;
        long j = 0;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    jM82056a = file2.length();
                } else if (file2.isDirectory()) {
                    jM82056a = m82056a(file2);
                }
                j += jM82056a;
            }
        }
        return j;
    }
}
