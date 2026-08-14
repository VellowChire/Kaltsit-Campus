package com.smartdigimkt.p1304c3;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17992p;
import com.smartdigimkt.p1343i3.C18077f;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.c3.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17611a {

    /* JADX INFO: renamed from: a */
    public final C17992p f65292a;

    /* JADX INFO: renamed from: b */
    public final int f65293b;

    /* JADX INFO: renamed from: c */
    public final Object f65294c;

    /* JADX INFO: renamed from: d */
    public final ConcurrentHashMap f65295d;

    /* JADX INFO: renamed from: e */
    public final ConcurrentHashMap f65296e;

    public AbstractC17611a(Context context) {
        C17992p c17992pM76988a = C17992p.m76988a(C17980d.m76955a(context));
        this.f65292a = c17992pM76988a;
        this.f65295d = new ConcurrentHashMap();
        this.f65296e = new ConcurrentHashMap();
        Object obj = new Object();
        this.f65294c = obj;
        int iMo76576a = mo76576a();
        this.f65293b = iMo76576a;
        synchronized (obj) {
            try {
                ArrayList arrayListM76992a = c17992pM76988a.m76992a(iMo76576a);
                if (!arrayListM76992a.isEmpty()) {
                    for (int i = 0; i < arrayListM76992a.size(); i++) {
                        C18077f c18077f = (C18077f) arrayListM76992a.get(i);
                        this.f65296e.put(c18077f.f66989b, c18077f);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo76576a();

    /* JADX INFO: renamed from: a */
    public final void m76578a(String str, int i, int i2) {
        synchronized (this.f65294c) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    C18077f c18077f = (C18077f) this.f65296e.get(str);
                    StringBuilder sb = new StringBuilder("updateOfferActionCountRecord before: ");
                    sb.append(c18077f != null ? c18077f.m77161a() : "");
                    Log.d("DirectlyAdRecord", sb.toString());
                    C18077f c18077fM76989a = this.f65292a.m76989a(this.f65293b, c18077f, str, i, i2);
                    if (c18077fM76989a != null) {
                        if (C19229g.m78213f().m78231k()) {
                            Log.i("DirectlyAdRecord", "updateOfferActionCountRecord " + c18077fM76989a.m77161a());
                        }
                        this.f65296e.put(str, c18077fM76989a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76579a(String str, long j) {
        synchronized (this.f65294c) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    C18077f c18077f = (C18077f) this.f65296e.get(str);
                    StringBuilder sb = new StringBuilder("updateActionRecordExpireTime before: ");
                    sb.append(c18077f != null ? c18077f.m77161a() : "");
                    Log.d("DirectlyAdRecord", sb.toString());
                    C18077f c18077fM76990a = this.f65292a.m76990a(this.f65293b, c18077f, str, j);
                    if (c18077fM76990a != null) {
                        if (C19229g.m78213f().m78231k()) {
                            Log.i("DirectlyAdRecord", "updateActionRecordExpireTime " + c18077fM76990a.m77161a());
                        }
                        this.f65296e.put(str, c18077fM76990a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76580a(String str, String str2) {
        synchronized (this.f65294c) {
            this.f65295d.put(str, str2);
            this.f65292a.m76995b(this.f65293b, str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m76577a(ArrayList arrayList) {
        synchronized (this.f65294c) {
            try {
                ArrayList arrayList2 = new ArrayList();
                if (arrayList.isEmpty()) {
                    return arrayList2;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    String str = (String) arrayList.get(i);
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = (String) this.f65295d.get(str);
                        if (!TextUtils.isEmpty(str2)) {
                            C18077f c18077f = (C18077f) this.f65296e.get(str2);
                            if (C19229g.m78213f().m78231k()) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("getUnexpiredRecordListWithAdSounrceIds offerId: ");
                                sb.append(str2);
                                sb.append(",itemInfo: ");
                                sb.append(c18077f != null ? c18077f.m77161a() : "null");
                                Log.w("DirectlyAdRecord", sb.toString());
                            }
                            if (c18077f != null && System.currentTimeMillis() < c18077f.f66990c) {
                                if (C19229g.m78213f().m78231k()) {
                                    Log.e("DirectlyAdRecord", "getUnexpiredRecordListWithAdSounrceIds: " + str + SymbolExpUtil.SYMBOL_COMMA + c18077f.f66991d + SymbolExpUtil.SYMBOL_COMMA + c18077f.f66992e + SymbolExpUtil.SYMBOL_COMMA + c18077f.f66990c);
                                }
                                arrayList2.add(c18077f);
                            }
                        }
                    }
                }
                return arrayList2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
