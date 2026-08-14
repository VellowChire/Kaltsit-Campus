package com.byazt.p295cb;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p356et.C7703w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.cb.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 80})
public class C7326w {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<String, String> f30918a;

    /* JADX INFO: renamed from: vf */
    public final ConcurrentHashMap<String, String> f30919vf;

    /* JADX INFO: renamed from: com.byazt.cb.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 2, 480})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7326w f30920vf = new C7326w();
    }

    /* JADX INFO: renamed from: vf */
    public static C7326w m30856vf() {
        return vf.f30920vf;
    }

    private C7326w() {
        this.f30919vf = new ConcurrentHashMap<>();
        this.f30918a = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: vf */
    public void m30860vf(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || this.f30918a.containsKey(str2)) {
            return;
        }
        this.f30918a.put(str2, str);
    }

    /* JADX INFO: renamed from: vf */
    public String m30859vf(String str) {
        if (TextUtils.isEmpty(str) || this.f30918a.isEmpty() || !this.f30918a.containsKey(str)) {
            return null;
        }
        String strM30855t = m30855t(str);
        if (this.f30919vf.containsValue(strM30855t)) {
            for (Map.Entry<String, String> entry : this.f30919vf.entrySet()) {
                if (TextUtils.equals(entry.getValue(), strM30855t)) {
                    String str2 = this.f30918a.get(entry.getKey());
                    this.f30918a.put(str, str2);
                    if (!this.f30919vf.containsKey(str)) {
                        this.f30919vf.put(str, strM30855t);
                    }
                    return str2;
                }
            }
        }
        return this.f30918a.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public String m30858vf(DownloadModel downloadModel) {
        String strM30855t = m30855t(downloadModel.getDownloadUrl());
        if (strM30855t == null || TextUtils.isEmpty(strM30855t)) {
            return null;
        }
        String strM33498i = C7703w.m33498i(strM30855t + downloadModel.getPackageName());
        this.f30918a.put(downloadModel.getDownloadUrl(), strM33498i);
        return strM33498i;
    }

    /* JADX INFO: renamed from: t */
    private String m30855t(String str) {
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            String lastPathSegment = uri.getLastPathSegment();
            if (!TextUtils.equals("https", scheme) || !lastPathSegment.endsWith(".apk")) {
                return null;
            }
            this.f30919vf.put(str, lastPathSegment);
            return lastPathSegment;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m30857a(String str) {
        Iterator<Map.Entry<String, String>> it = this.f30918a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if (TextUtils.equals(next.getValue(), str)) {
                it.remove();
                this.f30919vf.remove(next.getKey());
            }
        }
    }
}
