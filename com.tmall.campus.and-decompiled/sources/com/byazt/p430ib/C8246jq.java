package com.byazt.p430ib;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.byazt.ib.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 181})
public final class C8246jq {

    /* JADX INFO: renamed from: vf */
    public final String[] f36050vf;

    public C8246jq(vf vfVar) {
        List<String> list = vfVar.f36051vf;
        this.f36050vf = (String[]) list.toArray(new String[list.size()]);
    }

    private C8246jq(String[] strArr) {
        this.f36050vf = strArr;
    }

    /* JADX INFO: renamed from: vf */
    public String m37457vf(String str) {
        return m37450vf(this.f36050vf, str);
    }

    /* JADX INFO: renamed from: vf */
    public int m37455vf() {
        return this.f36050vf.length / 2;
    }

    /* JADX INFO: renamed from: vf */
    public String m37456vf(int i) {
        return this.f36050vf[i * 2];
    }

    /* JADX INFO: renamed from: a */
    public String m37452a(int i) {
        return this.f36050vf[(i * 2) + 1];
    }

    /* JADX INFO: renamed from: a */
    public List<String> m37453a(String str) {
        int iM37455vf = m37455vf();
        ArrayList arrayList = null;
        for (int i = 0; i < iM37455vf; i++) {
            if (str.equalsIgnoreCase(m37456vf(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m37452a(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    /* JADX INFO: renamed from: a */
    public vf m37451a() {
        vf vfVar = new vf();
        Collections.addAll(vfVar.f36051vf, this.f36050vf);
        return vfVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C8246jq) && Arrays.equals(((C8246jq) obj).f36050vf, this.f36050vf);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f36050vf);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int iM37455vf = m37455vf();
        for (int i = 0; i < iM37455vf; i++) {
            sb.append(m37456vf(i));
            sb.append(ResponseProtocolType.COMMENT);
            sb.append(m37452a(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: t */
    public Map<String, List<String>> m37454t() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int iM37455vf = m37455vf();
        for (int i = 0; i < iM37455vf; i++) {
            String lowerCase = m37456vf(i).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m37452a(i));
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: vf */
    private static String m37450vf(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static C8246jq m37449vf(String... strArr) {
        if (strArr == null) {
            throw new NullPointerException("namesAndValues == null");
        }
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i = 0; i < strArr2.length; i++) {
            String str = strArr2[i];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i] = str.trim();
        }
        for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
            String str2 = strArr2[i2];
            String str3 = strArr2[i2 + 1];
            if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                throw new IllegalArgumentException("Unexpected header: " + str2 + ResponseProtocolType.COMMENT + str3);
            }
        }
        return new C8246jq(strArr2);
    }

    /* JADX INFO: renamed from: com.byazt.ib.jq$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 1077})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public final List<String> f36051vf = new ArrayList(20);

        /* JADX INFO: renamed from: vf */
        public vf m37462vf(String str) {
            int iIndexOf = str.indexOf(SymbolExpUtil.SYMBOL_COLON, 1);
            if (iIndexOf != -1) {
                return m37460a(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
            }
            if (str.startsWith(SymbolExpUtil.SYMBOL_COLON)) {
                return m37460a("", str.substring(1));
            }
            return m37460a("", str);
        }

        /* JADX INFO: renamed from: vf */
        public vf m37463vf(String str, String str2) {
            try {
                m37458dt(str, str2);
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
            return m37460a(str, str2);
        }

        /* JADX INFO: renamed from: a */
        public vf m37460a(String str, String str2) {
            this.f36051vf.add(str);
            this.f36051vf.add(str2.trim());
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37459a(String str) {
            int i = 0;
            while (i < this.f36051vf.size()) {
                if (str.equalsIgnoreCase(this.f36051vf.get(i))) {
                    this.f36051vf.remove(i);
                    this.f36051vf.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m37461t(String str, String str2) {
            try {
                m37458dt(str, str2);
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
            m37459a(str);
            m37460a(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: dt */
        private void m37458dt(String str, String str2) {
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
                    throw new IllegalArgumentException(C9649t.m46150vf("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                }
            }
            if (str2 == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            int length2 = str2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                char cCharAt2 = str2.charAt(i2);
                if ((cCharAt2 <= 31 && cCharAt2 != '\t') || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(C9649t.m46150vf("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str, str2));
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public C8246jq m37464vf() {
            return new C8246jq(this);
        }
    }
}
