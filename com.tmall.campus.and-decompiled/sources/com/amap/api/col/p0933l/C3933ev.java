package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: com.amap.api.col.3l.ev */
/* JADX INFO: compiled from: PluginContext.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3933ev extends ContextThemeWrapper {

    /* JADX INFO: renamed from: d */
    public static final String[] f6585d = {"android.widget", "android.webkit", "android.app"};

    /* JADX INFO: renamed from: a */
    public Resources f6586a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f6587b;

    /* JADX INFO: renamed from: c */
    public ClassLoader f6588c;

    /* JADX INFO: renamed from: e */
    public a f6589e;

    /* JADX INFO: renamed from: f */
    public LayoutInflater.Factory f6590f;

    public C3933ev(Context context, int i, ClassLoader classLoader) {
        super(context, i);
        this.f6589e = new a();
        this.f6590f = new LayoutInflater.Factory() { // from class: com.amap.api.col.3l.ev.1
            @Override // android.view.LayoutInflater.Factory
            public final View onCreateView(String str, Context context2, AttributeSet attributeSet) {
                return C3933ev.this.m4209a(str, context2, attributeSet);
            }
        };
        this.f6586a = C3934ew.m4211a();
        this.f6588c = classLoader;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = this.f6586a;
        return resources != null ? resources : super.getResources();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f6587b == null) {
                LayoutInflater layoutInflater = (LayoutInflater) super.getSystemService(str);
                if (layoutInflater != null) {
                    this.f6587b = layoutInflater.cloneInContext(this);
                }
                this.f6587b.setFactory(this.f6590f);
                this.f6587b = this.f6587b.cloneInContext(this);
            }
            return this.f6587b;
        }
        return super.getSystemService(str);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ev$a */
    /* JADX INFO: compiled from: PluginContext.java */
    public class a {

        /* JADX INFO: renamed from: a */
        public HashSet<String> f6592a = new HashSet<>();

        /* JADX INFO: renamed from: b */
        public HashMap<String, Constructor<?>> f6593b = new HashMap<>();

        public a() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062 A[PHI: r4
  0x0062: PHI (r4v1 java.lang.Class<?>) = 
  (r4v0 java.lang.Class<?>)
  (r4v10 java.lang.Class<?>)
  (r4v10 java.lang.Class<?>)
  (r4v10 java.lang.Class<?>)
  (r4v10 java.lang.Class<?>)
 binds: [B:27:0x0064, B:18:0x0050, B:21:0x0055, B:37:0x0062, B:23:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m4209a(String str, Context context, AttributeSet attributeSet) {
        Class<?> clsLoadClass;
        if (this.f6589e.f6592a.contains(str)) {
            return null;
        }
        Constructor<?> constructor = this.f6589e.f6593b.get(str);
        if (constructor == null) {
            try {
                if (str.contains("api.navi")) {
                    clsLoadClass = this.f6588c.loadClass(str);
                } else {
                    String[] strArr = f6585d;
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            clsLoadClass = null;
                            break;
                        }
                        String str2 = strArr[i];
                        try {
                            clsLoadClass = this.f6588c.loadClass(str2 + "." + str);
                            break;
                        } catch (Throwable unused) {
                            i++;
                        }
                    }
                }
            } catch (Throwable unused2) {
                clsLoadClass = null;
            }
            if (clsLoadClass != null && clsLoadClass != ViewStub.class) {
                boolean z = clsLoadClass.getClassLoader() == this.f6588c;
                if (!z) {
                    this.f6589e.f6592a.add(str);
                    return null;
                }
                try {
                    constructor = clsLoadClass.getConstructor(Context.class, AttributeSet.class);
                    this.f6589e.f6593b.put(str, constructor);
                } catch (Throwable unused3) {
                }
            }
        }
        if (constructor == null) {
            return null;
        }
        try {
            return (View) constructor.newInstance(context, attributeSet);
        } catch (Throwable unused4) {
            return null;
        }
    }
}
