package com.byazt.p378fv;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p621rb.C9701fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.byazt.fv.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 80})
public final class C7904w {

    /* JADX INFO: renamed from: vf */
    public final String[] f33870vf;

    public C7904w(String[] strArr) {
        this.f33870vf = strArr;
    }

    public C7904w(vf vfVar) {
        List<String> list = vfVar.f33871vf;
        this.f33870vf = (String[]) list.toArray(new String[list.size()]);
    }

    /* JADX INFO: renamed from: vf */
    public int m35003vf() {
        return this.f33870vf.length / 2;
    }

    /* JADX INFO: renamed from: vf */
    public String m35004vf(int i) {
        return this.f33870vf[i * 2];
    }

    /* JADX INFO: renamed from: a */
    public String m35001a(int i) {
        return this.f33870vf[(i * 2) + 1];
    }

    /* JADX INFO: renamed from: a */
    public Map<String, List<String>> m35002a() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int iM35003vf = m35003vf();
        for (int i = 0; i < iM35003vf; i++) {
            String lowerCase = m35004vf(i).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m35001a(i));
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: com.byazt.fv.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 480})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public final List<String> f33871vf = new ArrayList(20);

        /* JADX INFO: renamed from: vf */
        public C7904w m35008vf() {
            return new C7904w(this);
        }

        /* JADX INFO: renamed from: vf */
        public vf m35007vf(String str, String str2) {
            this.f33871vf.add(str);
            this.f33871vf.add(str2.trim());
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m35006a(String str, String str2) {
            try {
                m35005t(str, str2);
            } catch (Throwable unused) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int length = str2.length();
                        for (int i = 0; i < length; i++) {
                            char cCharAt = str2.charAt(i);
                            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                                sb.append(URLEncoder.encode(String.valueOf(cCharAt), "UTF-8"));
                            } else {
                                sb.append(cCharAt);
                            }
                        }
                        str2 = sb.toString();
                    } catch (UnsupportedEncodingException e) {
                        C8826qa.m41139vf(e);
                        return this;
                    }
                }
                return this;
            }
            return m35007vf(str, str2);
        }

        /* JADX INFO: renamed from: t */
        private void m35005t(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt <= ' ' || cCharAt >= 127) {
                    throw new IllegalArgumentException(C9701fo.m46532vf("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                }
            }
            if (str2 == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            int length2 = str2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                char cCharAt2 = str2.charAt(i2);
                if ((cCharAt2 <= 31 && cCharAt2 != '\t') || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(C9701fo.m46532vf("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str, str2));
                }
            }
        }
    }
}
