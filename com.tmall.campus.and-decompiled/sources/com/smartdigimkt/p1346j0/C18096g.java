package com.smartdigimkt.p1346j0;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.smartdigimkt.j0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18096g {

    /* JADX INFO: renamed from: c */
    public static final Pattern f67120c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f67121a = -1;

    /* JADX INFO: renamed from: b */
    public int f67122b = -1;

    /* JADX INFO: renamed from: a */
    public final boolean m77192a(String str) {
        Matcher matcher = f67120c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt(matcher.group(1), 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.f67121a = i;
            this.f67122b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
