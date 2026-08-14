package com.meishu.sdk.core.webview;

import android.text.TextUtils;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.webview.listener.InterfaceC16170a;
import com.meishu.sdk.core.webview.listener.InterfaceC16176g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.g */
/* JADX INFO: compiled from: H5LoadSate.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16160g {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC16176g> f60414a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<String, Integer> f60415b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    public final List<String> f60416c = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: d */
    public String f60417d;

    /* JADX INFO: renamed from: e */
    public final String f60418e;

    public C16160g(String str) {
        this.f60418e = str;
        this.f60417d = str;
    }

    /* JADX INFO: renamed from: a */
    public void m72048a(InterfaceC16170a interfaceC16170a) {
        if (!(interfaceC16170a instanceof InterfaceC16176g) || this.f60414a.contains(interfaceC16170a)) {
            return;
        }
        this.f60414a.add((InterfaceC16176g) interfaceC16170a);
    }

    /* JADX INFO: renamed from: a */
    public void m72049a(String str, int i) {
        try {
            if (!TextUtils.isEmpty(str) && m72047a(str) == -1) {
                LogUtil.dev("H5LoadSate", "recordErrorUrl:" + str);
                this.f60415b.put(str, Integer.valueOf(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m72047a(String str) {
        try {
            if (TextUtils.isEmpty(str) || !this.f60415b.containsKey(str)) {
                return -1;
            }
            return this.f60415b.get(str).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}
