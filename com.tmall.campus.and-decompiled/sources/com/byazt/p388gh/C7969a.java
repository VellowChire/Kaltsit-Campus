package com.byazt.p388gh;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p323dg.C7504t;
import com.byazt.p388gh.C7973t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.C10792lg;
import com.byazt.p772xn.InterfaceC10779cp;
import com.byazt.p772xn.InterfaceC10781dt;
import com.byazt.p772xn.InterfaceC10787h;
import com.byazt.p772xn.InterfaceC10801r;
import com.byazt.p772xn.InterfaceC10805tn;
import com.byazt.p772xn.InterfaceC10806vf;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.gh.a */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 780, 63})
public class C7969a implements InterfaceC10779cp, Function {

    /* JADX INFO: renamed from: vf */
    public volatile C7975w f34365vf;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case -1:
                m35544vf();
                return null;
            case 0:
            default:
                return null;
            case 1:
                InterfaceC10787h interfaceC10787hFrom = from((String) sparseArray.get(1));
                return interfaceC10787hFrom != null ? new C10792lg(interfaceC10787hFrom) : interfaceC10787hFrom;
            case 2:
                clearCache(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 3:
                clearMemoryCache(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 4:
                clearDiskCache(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 5:
                clearAllCache();
                return null;
            case 6:
                return getCacheStream((String) sparseArray.get(1), (String) sparseArray.get(2));
            case 7:
                return getDiskCacheStream((String) sparseArray.get(1), (String) sparseArray.get(2), (String) sparseArray.get(3));
            case 8:
                return Boolean.valueOf(hasDiskCache((String) sparseArray.get(1), (String) sparseArray.get(2), (String) sparseArray.get(3)));
        }
    }

    public C7969a(Context context, InterfaceC10805tn interfaceC10805tn) {
        if (this.f34365vf != null) {
            C8826qa.m41121a("ImageLoader", "already init!");
        }
        this.f34365vf = new C7975w(context, interfaceC10805tn == null ? C7971i.m35548fo() : interfaceC10805tn);
    }

    public boolean isInit() {
        return this.f34365vf != null;
    }

    /* JADX INFO: renamed from: vf */
    private void m35544vf() {
        C8826qa.m41121a("ImageLoader", "release");
        clearMemoryCache(0.0d);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public InterfaceC10787h from(String str) {
        return new C7973t.a(this.f34365vf).from(str);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public void clearCache(double d) {
        clearMemoryCache(d);
        clearDiskCache(d);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public void clearMemoryCache(double d) {
        if (this.f34365vf != null) {
            m35545vf(this.f34365vf.m35658vf(), d);
            m35545vf(this.f34365vf.m35649a(), d);
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public void clearDiskCache(double d) {
        if (this.f34365vf != null) {
            m35545vf(this.f34365vf.m35654t(), d);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35545vf(Collection<? extends InterfaceC10806vf> collection, double d) {
        if (collection == null) {
            return;
        }
        Iterator<? extends InterfaceC10806vf> it = collection.iterator();
        while (it.hasNext()) {
            it.next().mo41683vf(d);
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public void clearAllCache() {
        clearDiskCache(0.0d);
        clearMemoryCache(0.0d);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public InputStream getCacheStream(String str, String str2) {
        if (this.f34365vf != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = C7504t.m32100vf(str);
            }
            Collection<InterfaceC10801r> collectionM35649a = this.f34365vf.m35649a();
            if (collectionM35649a != null) {
                Iterator<InterfaceC10801r> it = collectionM35649a.iterator();
                while (it.hasNext()) {
                    byte[] bArrMo41681vf = it.next().mo41681vf(str2);
                    if (bArrMo41681vf != null) {
                        return new ByteArrayInputStream(bArrMo41681vf);
                    }
                }
            }
            Collection<InterfaceC10781dt> collectionM35654t = this.f34365vf.m35654t();
            if (collectionM35654t != null) {
                Iterator<InterfaceC10781dt> it2 = collectionM35654t.iterator();
                while (it2.hasNext()) {
                    InputStream inputStreamMo41680vf = it2.next().mo41680vf(str2);
                    if (inputStreamMo41680vf != null) {
                        return inputStreamMo41680vf;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public InputStream getDiskCacheStream(String str, String str2, String str3) {
        if (this.f34365vf == null || TextUtils.isEmpty(str3)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            str2 = C7504t.m32100vf(str);
        }
        InterfaceC10781dt interfaceC10781dtM35656vf = this.f34365vf.m35656vf(str3);
        if (interfaceC10781dtM35656vf != null) {
            return interfaceC10781dtM35656vf.mo41680vf(str2);
        }
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public boolean hasDiskCache(String str, String str2, String str3) {
        if (this.f34365vf == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = C7504t.m32100vf(str);
        }
        InterfaceC10781dt interfaceC10781dtM35656vf = this.f34365vf.m35656vf(str3);
        if (interfaceC10781dtM35656vf != null) {
            return interfaceC10781dtM35656vf.mo41678a(str2);
        }
        return false;
    }
}
