package com.byazt.p819zp;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.byazt.p401gx.C8090w;
import com.byazt.p433if.C8314t;
import com.byazt.p626rg.C9752t;
import com.byazt.p626rg.C9755y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zp.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2348, 16})
public class C11169vf {

    /* JADX INFO: renamed from: dt */
    public final AssetManager f51236dt;

    /* JADX INFO: renamed from: i */
    public C8314t f51237i;

    /* JADX INFO: renamed from: vf */
    public final C9755y<String> f51239vf = new C9755y<>();

    /* JADX INFO: renamed from: a */
    public final Map<C9755y<String>, Typeface> f51235a = new HashMap();

    /* JADX INFO: renamed from: t */
    public final Map<String, Typeface> f51238t = new HashMap();

    /* JADX INFO: renamed from: w */
    public String f51240w = ".ttf";

    public C11169vf(Drawable.Callback callback, C8314t c8314t) {
        this.f51237i = c8314t;
        if (!(callback instanceof View)) {
            C8090w.m36330a("LottieDrawable must be inside of a view for images to work.");
            this.f51236dt = null;
        } else {
            this.f51236dt = ((View) callback).getContext().getAssets();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54828vf(C8314t c8314t) {
        this.f51237i = c8314t;
    }

    /* JADX INFO: renamed from: vf */
    public void m54829vf(String str) {
        this.f51240w = str;
    }

    /* JADX INFO: renamed from: vf */
    public Typeface m54827vf(C9752t c9752t) {
        this.f51239vf.m47004vf(c9752t.m46991vf(), c9752t.m46990t());
        Typeface typeface = this.f51235a.get(this.f51239vf);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM54826vf = m54826vf(m54825a(c9752t), c9752t.m46990t());
        this.f51235a.put(this.f51239vf, typefaceM54826vf);
        return typefaceM54826vf;
    }

    /* JADX INFO: renamed from: a */
    private Typeface m54825a(C9752t c9752t) {
        Typeface typefaceCreateFromAsset;
        String strM46991vf = c9752t.m46991vf();
        Typeface typeface = this.f51238t.get(strM46991vf);
        if (typeface != null) {
            return typeface;
        }
        String strM46990t = c9752t.m46990t();
        String strM46988a = c9752t.m46988a();
        C8314t c8314t = this.f51237i;
        if (c8314t != null) {
            typefaceCreateFromAsset = c8314t.m38039vf(strM46991vf, strM46990t, strM46988a);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.f51237i.mo38038vf(strM46991vf);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        C8314t c8314t2 = this.f51237i;
        if (c8314t2 != null && typefaceCreateFromAsset == null) {
            String strM38037a = c8314t2.m38037a(strM46991vf, strM46990t, strM46988a);
            if (strM38037a == null) {
                strM38037a = this.f51237i.mo38036a(strM46991vf);
            }
            if (strM38037a != null) {
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset(this.f51236dt, strM38037a);
                } catch (Throwable unused) {
                    typefaceCreateFromAsset = Typeface.DEFAULT;
                }
            }
        }
        if (c9752t.m46989dt() != null) {
            return c9752t.m46989dt();
        }
        if (typefaceCreateFromAsset == null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.f51236dt, "fonts/" + strM46991vf + this.f51240w);
            } catch (Throwable unused2) {
                typefaceCreateFromAsset = Typeface.DEFAULT;
            }
        }
        this.f51238t.put(strM46991vf, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    /* JADX INFO: renamed from: vf */
    private Typeface m54826vf(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
