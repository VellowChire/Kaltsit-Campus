package com.beizi.fusion;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.beizi.fusion.ip */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6292ip {

    /* JADX INFO: renamed from: a */
    private EnumC6267i f24630a;

    /* JADX INFO: renamed from: b */
    private String f24631b;

    /* JADX INFO: renamed from: c */
    private String f24632c;

    /* JADX INFO: renamed from: d */
    private boolean f24633d;

    /* JADX INFO: renamed from: com.beizi.fusion.ip$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final C6292ip f24634a = new C6292ip();
    }

    /* JADX INFO: renamed from: a */
    public static C6292ip m22165a() {
        return a.f24634a;
    }

    /* JADX INFO: renamed from: d */
    private boolean m22169d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            return !Pattern.compile("^[A-Fa-f0-9]{2}$").matcher(str).matches();
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m22172b() {
        return this.f24630a == EnumC6267i.UI_MODEL_DARK;
    }

    /* JADX INFO: renamed from: c */
    public boolean m22173c(String str) {
        try {
            return Pattern.compile("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{8})$").matcher(str).matches();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private int m22168b(String str) {
        return Integer.parseInt(str, 16);
    }

    /* JADX INFO: renamed from: a */
    public void m22171a(Context context, EnumC6267i enumC6267i, String str, String str2) {
        if (this.f24633d) {
            return;
        }
        this.f24633d = true;
        this.f24630a = enumC6267i;
        this.f24631b = str;
        this.f24632c = str2;
        if (TextUtils.isEmpty(str)) {
            this.f24631b = "#FFFFFF";
        }
        if (TextUtils.isEmpty(str2)) {
            this.f24632c = "#000000";
        }
        boolean zM22167a = m22167a(context);
        if (enumC6267i == EnumC6267i.UI_MODEL_AUTO && zM22167a) {
            this.f24630a = EnumC6267i.UI_MODEL_DARK;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m22167a(Context context) {
        try {
            Configuration configuration = context.getResources().getConfiguration();
            if (configuration != null) {
                return (configuration.uiMode & 48) == 32;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public String m22170a(String str) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String strReplace;
        try {
            if (this.f24630a == EnumC6267i.UI_MODEL_LIGHT) {
                return m22173c(str) ? str : this.f24631b;
            }
            String strReplace2 = str.replace("#", "");
            int length = strReplace2.length();
            String str2 = "FF";
            if (length == 6) {
                strSubstring = strReplace2.substring(0, 2);
                strSubstring2 = strReplace2.substring(2, 4);
                strSubstring3 = strReplace2.substring(4, 6);
            } else if (length != 8) {
                strSubstring3 = this.f24630a == EnumC6267i.UI_MODEL_DARK ? "00" : "FF";
                strSubstring = strSubstring3;
                strSubstring2 = strSubstring;
            } else {
                String strSubstring4 = strReplace2.substring(0, 2);
                if (!m22169d(strSubstring4)) {
                    str2 = strSubstring4;
                }
                strSubstring = strReplace2.substring(2, 4);
                strSubstring2 = strReplace2.substring(4, 6);
                strSubstring3 = strReplace2.substring(6, 8);
            }
            if (!m22169d(strSubstring) && !m22169d(strSubstring2) && !m22169d(strSubstring3)) {
                int iM22168b = m22168b(strSubstring);
                int iM22168b2 = m22168b(strSubstring2);
                int iM22168b3 = m22168b(strSubstring3);
                if (iM22168b != iM22168b2 || iM22168b2 != iM22168b3 || this.f24630a != EnumC6267i.UI_MODEL_DARK) {
                    return str;
                }
                String upperCase = m22166a(255 - iM22168b).toUpperCase();
                return "#" + str2 + "" + upperCase + "" + upperCase + "" + upperCase;
            }
            if (this.f24630a == EnumC6267i.UI_MODEL_DARK) {
                strReplace = this.f24632c.replace("#", "");
            } else {
                strReplace = this.f24631b.replace("#", "");
            }
            return "#" + str2 + "" + strReplace.toUpperCase();
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m22166a(int i) {
        String hexString = Integer.toHexString(i);
        if (hexString.length() != 1) {
            return hexString;
        }
        return "0" + hexString;
    }
}
