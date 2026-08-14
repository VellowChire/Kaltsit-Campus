package com.vivo.push.util;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;

/* JADX INFO: renamed from: com.vivo.push.util.h */
/* JADX INFO: compiled from: DefaultNotifyDataAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24070h implements BaseNotifyDataAdapter {

    /* JADX INFO: renamed from: e */
    private static int f75804e;

    /* JADX INFO: renamed from: f */
    private static int f75805f;

    /* JADX INFO: renamed from: a */
    private Resources f75806a;

    /* JADX INFO: renamed from: b */
    private String f75807b;

    /* JADX INFO: renamed from: c */
    private String f75808c;

    /* JADX INFO: renamed from: d */
    private String f75809d;

    /* JADX INFO: renamed from: a */
    private static boolean m83609a(int i) {
        return (i == -1 || i == 0) ? false : true;
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getNotifyMode(InsideNotificationItem insideNotificationItem) {
        return 2;
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final void init(Context context) {
        this.f75807b = context.getPackageName();
        this.f75806a = context.getResources();
        this.f75808c = C24072j.m83611a();
        this.f75809d = Build.VERSION.RELEASE;
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getDefaultNotifyIcon() {
        if (m83609a(f75804e)) {
            return f75804e;
        }
        String str = this.f75809d;
        int iM83608a = !m83610a(str) ? -1 : m83608a(str, "_notifyicon");
        f75804e = iM83608a;
        if (m83609a(iM83608a)) {
            return f75804e;
        }
        for (String strSubstring = this.f75808c; !TextUtils.isEmpty(strSubstring); strSubstring = strSubstring.substring(0, strSubstring.length() - 1)) {
            int identifier = this.f75806a.getIdentifier("vivo_push_rom" + strSubstring + "_notifyicon", "drawable", this.f75807b);
            if (identifier > 0) {
                return identifier;
            }
        }
        return this.f75806a.getIdentifier("vivo_push_notifyicon", "drawable", this.f75807b);
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getDefaultSmallIconId() {
        if (m83609a(f75805f)) {
            return f75805f;
        }
        String str = this.f75809d;
        int iM83608a = !m83610a(str) ? -1 : m83608a(str, "_icon");
        f75805f = iM83608a;
        if (m83609a(iM83608a)) {
            return f75805f;
        }
        for (String strSubstring = this.f75808c; !TextUtils.isEmpty(strSubstring); strSubstring = strSubstring.substring(0, strSubstring.length() - 1)) {
            int identifier = this.f75806a.getIdentifier("vivo_push_rom" + strSubstring + "_icon", "drawable", this.f75807b);
            if (identifier > 0) {
                return identifier;
            }
        }
        return this.f75806a.getIdentifier("vivo_push_icon", "drawable", this.f75807b);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m83610a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        C24077o.m83645d("DefaultNotifyDataAdapter", "systemVersion is not suit ");
        return false;
    }

    /* JADX INFO: renamed from: a */
    private int m83608a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit != null && strArrSplit.length > 0) {
                str = strArrSplit[0];
            }
            try {
                for (int i = Integer.parseInt(str); i > 0; i--) {
                    String str3 = "vivo_push_ard" + i + str2;
                    C24077o.m83643c("DefaultNotifyDataAdapter", "get notify icon : ".concat(String.valueOf(str3)));
                    int identifier = this.f75806a.getIdentifier(str3, "drawable", this.f75807b);
                    if (identifier > 0) {
                        C24077o.m83643c("DefaultNotifyDataAdapter", "find notify icon : ".concat(String.valueOf(str3)));
                        return identifier;
                    }
                }
            } catch (Exception e) {
                C24077o.m83634a("DefaultNotifyDataAdapter", e);
            }
        }
        return -1;
    }
}
