package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.no */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6447no {

    /* JADX INFO: renamed from: a */
    private final Context f25515a;

    /* JADX INFO: renamed from: b */
    private final Map f25516b = new ArrayMap();

    /* JADX INFO: renamed from: com.beizi.fusion.no$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f25517a;

        static {
            int[] iArr = new int[EnumC6127d.values().length];
            f25517a = iArr;
            try {
                iArr[EnumC6127d.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25517a[EnumC6127d.SPLASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25517a[EnumC6127d.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25517a[EnumC6127d.BANNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25517a[EnumC6127d.VIDEO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C6447no(Context context) {
        this.f25515a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c */
    private void m23436c() {
        long jM23431a = m23431a("UPT", 0L);
        if (jM23431a == 0) {
            jM23431a = System.currentTimeMillis();
            m23435b("UPT", jM23431a);
        }
        this.f25516b.put("UPT", Long.valueOf(jM23431a));
    }

    /* JADX INFO: renamed from: a */
    public boolean m23437a(long j) {
        Map map = this.f25516b;
        if (map != null && map.containsKey("UPT")) {
            Long l = (Long) this.f25516b.get("UPT");
            if (System.currentTimeMillis() - (l != null ? l.longValue() : 0L) < j) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m23439b(EnumC6127d enumC6127d) {
        String strM23433a = m23433a(enumC6127d);
        if (TextUtils.isEmpty(strM23433a)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f25516b.put(strM23433a, Long.valueOf(jCurrentTimeMillis));
        m23435b(strM23433a, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: d */
    public void m23440d() {
        m23436c();
        m23434b();
    }

    /* JADX INFO: renamed from: a */
    public boolean m23438a(EnumC6127d enumC6127d, long j) {
        Map map;
        String strM23433a = m23433a(enumC6127d);
        if (!TextUtils.isEmpty(strM23433a) && (map = this.f25516b) != null && map.containsKey(strM23433a)) {
            Long l = (Long) this.f25516b.get(strM23433a);
            if (System.currentTimeMillis() - (l != null ? l.longValue() : 0L) < j) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m23434b() {
        String[] strArr = {"SCD", "BCD", "NCD", "ICD", "VCD"};
        for (int i = 0; i < 5; i++) {
            String str = strArr[i];
            long jM23431a = m23431a(str, 0L);
            if (jM23431a != 0) {
                this.f25516b.put(str, Long.valueOf(jM23431a));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m23433a(EnumC6127d enumC6127d) {
        int i = a.f25517a[enumC6127d.ordinal()];
        if (i == 1) {
            return "ICD";
        }
        if (i == 2) {
            return "SCD";
        }
        if (i == 3) {
            return "NCD";
        }
        if (i == 4) {
            return "BCD";
        }
        if (i != 5) {
            return null;
        }
        return "VCD";
    }

    /* JADX INFO: renamed from: b */
    private void m23435b(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC6479p0.m23561b(this.f25515a, m23432a(), str, j);
    }

    /* JADX INFO: renamed from: a */
    private long m23431a(String str, long j) {
        return (TextUtils.isEmpty(str) || !AbstractC6479p0.m23558a(this.f25515a, m23432a(), str)) ? j : AbstractC6479p0.m23553a(this.f25515a, m23432a(), str, j);
    }

    /* JADX INFO: renamed from: a */
    private String m23432a() {
        return String.format("asnp_user_%s", AbstractC6379m0.m22877a());
    }
}
