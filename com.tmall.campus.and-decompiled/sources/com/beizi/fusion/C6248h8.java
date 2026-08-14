package com.beizi.fusion;

import android.text.TextUtils;
import com.beizi.fusion.AbstractC6776y1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.h8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6248h8 {

    /* JADX INFO: renamed from: b */
    private static C6248h8 f24372b;

    /* JADX INFO: renamed from: a */
    private Map f24373a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C6248h8 m21784a() {
        if (f24372b == null) {
            synchronized (C6248h8.class) {
                try {
                    if (f24372b == null) {
                        f24372b = new C6248h8();
                    }
                } finally {
                }
            }
        }
        return f24372b;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC6776y1.b.C25948b m21787b(String str) {
        try {
            if (!TextUtils.isEmpty(str) && this.f24373a.containsKey(str)) {
                return (AbstractC6776y1.b.C25948b) this.f24373a.get(str);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21785a(AbstractC6776y1.b.C25948b c25948b, String str) {
        if (c25948b == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str) || this.f24373a.containsKey(str)) {
                return;
            }
            this.f24373a.put(str, c25948b);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21788b(AbstractC6776y1.b.C25948b c25948b, String str) {
        if (c25948b == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str) && this.f24373a.containsKey(str)) {
                this.f24373a.put(str, c25948b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21786a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && this.f24373a.containsKey(str)) {
                this.f24373a.remove(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
