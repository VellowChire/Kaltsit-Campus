package com.smartdigimkt.p1385p3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.smartdigimkt.p1398r3.C18800a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.p3.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18478m {

    /* JADX INFO: renamed from: f */
    public static volatile C18478m f68305f;

    /* JADX INFO: renamed from: a */
    public Map f68306a;

    /* JADX INFO: renamed from: d */
    public final Context f68309d;

    /* JADX INFO: renamed from: c */
    public final Object f68308c = new Object();

    /* JADX INFO: renamed from: e */
    public final ConcurrentHashMap f68310e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final C18474i f68307b = new C18474i(this, ((int) Runtime.getRuntime().maxMemory()) / 5);

    public C18478m(Context context) {
        this.f68309d = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static void m77457a(C18478m c18478m, String str, Bitmap bitmap) {
        synchronized (c18478m.f68310e) {
            try {
                LinkedList<InterfaceC18477l> linkedList = (LinkedList) c18478m.f68310e.remove(str);
                if (linkedList != null) {
                    for (InterfaceC18477l interfaceC18477l : linkedList) {
                        if (interfaceC18477l != null) {
                            C19202e.m78157a().m78162a(new RunnableC18472g(bitmap, interfaceC18477l, str));
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m77462b(C18480o c18480o, int i, int i2) {
        if (TextUtils.isEmpty(c18480o.f68316b)) {
            return null;
        }
        Bitmap bitmapM77459a = m77459a(c18480o.f68316b, i, i2);
        if (bitmapM77459a != null && !bitmapM77459a.isRecycled()) {
            return bitmapM77459a;
        }
        Bitmap bitmapM77458a = m77458a(c18480o, i, i2);
        if (bitmapM77458a == null || bitmapM77458a.isRecycled()) {
            return null;
        }
        m77461a(c18480o.f68316b, bitmapM77458a, i, i2);
        return bitmapM77458a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m77461a(String str, Bitmap bitmap, int i, int i2) {
        Object objPut;
        if (m77459a(str, i, i2) == null) {
            C18474i c18474i = this.f68307b;
            C18800a c18800a = new C18800a(bitmap, i, i2);
            c18474i.getClass();
            synchronized (c18474i) {
                try {
                    c18474i.f68291b += c18474i.m77453a(str, c18800a);
                    objPut = c18474i.f68290a.put(str, c18800a);
                    if (objPut != null) {
                        c18474i.f68291b -= c18474i.m77453a(str, objPut);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objPut != null) {
                c18474i.m77455a(str, objPut, c18800a);
            }
            c18474i.m77454a(c18474i.f68292c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m77459a(String str, int i, int i2) {
        Object obj;
        Bitmap bitmap;
        C18474i c18474i = this.f68307b;
        if (str != null) {
            synchronized (c18474i) {
                try {
                    obj = c18474i.f68290a.get(str);
                    if (obj != null) {
                        c18474i.f68293d++;
                    } else {
                        c18474i.f68294e++;
                        obj = null;
                    }
                } finally {
                }
            }
            C18800a c18800a = (C18800a) obj;
            if (c18800a == null || (bitmap = (Bitmap) c18800a.f68806a.get()) == null) {
                return null;
            }
            if (!c18800a.f68807b) {
                if (i <= 0 || i2 <= 0) {
                    return null;
                }
                if (bitmap.getWidth() <= i / 2 && bitmap.getHeight() <= i2 / 2) {
                    return null;
                }
            }
            return bitmap;
        }
        c18474i.getClass();
        throw new NullPointerException("key == null");
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m77458a(C18480o c18480o, int i, int i2) {
        Bitmap bitmapDecodeFileDescriptor = null;
        if (c18480o == null || TextUtils.isEmpty(c18480o.f68316b)) {
            return null;
        }
        String strM78314b = AbstractC19245i.m78314b(c18480o.f68316b);
        if (i <= 0) {
            try {
                i = this.f68309d.getResources().getDisplayMetrics().widthPixels;
            } catch (Throwable unused) {
            }
        }
        if (i2 <= 0) {
            i2 = this.f68309d.getResources().getDisplayMetrics().heightPixels;
        }
        synchronized (this.f68308c) {
            FileInputStream fileInputStreamM77466a = C18479n.m77464a().m77466a(c18480o.f68315a, strM78314b);
            if (fileInputStreamM77466a == null) {
                return null;
            }
            try {
                FileDescriptor fd = fileInputStreamM77466a.getFD();
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    int i3 = 1;
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(fd, null, options);
                    int i4 = options.outWidth;
                    int i5 = options.outHeight;
                    if (i > 0 || i2 > 0) {
                        while (i4 / i3 > i && i5 / i3 > i2) {
                            i3 *= 2;
                        }
                    }
                    options.inSampleSize = i3;
                    options.inJustDecodeBounds = false;
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fd, null, options);
                } catch (OutOfMemoryError e) {
                    e.printStackTrace();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable unused2) {
            }
            try {
                fileInputStreamM77466a.close();
            } catch (Exception unused3) {
            }
            return bitmapDecodeFileDescriptor;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18478m m77456a(Context context) {
        if (f68305f == null) {
            synchronized (C18478m.class) {
                try {
                    if (f68305f == null) {
                        f68305f = new C18478m(context);
                    }
                } finally {
                }
            }
        }
        return f68305f;
    }

    /* JADX INFO: renamed from: a */
    public final void m77460a(C18480o c18480o, int i, int i2, InterfaceC18477l interfaceC18477l) {
        if (TextUtils.isEmpty(c18480o.f68316b)) {
            if (interfaceC18477l != null) {
                interfaceC18477l.mo76464a("No url info.");
                return;
            }
            return;
        }
        Bitmap bitmapM77459a = m77459a(c18480o.f68316b, i, i2);
        if (bitmapM77459a == null || bitmapM77459a.isRecycled()) {
            C19202e.m78157a().m78165c(new RunnableC18475j(this, c18480o, i, i2, interfaceC18477l));
        } else if (interfaceC18477l != null) {
            interfaceC18477l.mo76465a(c18480o.f68316b, bitmapM77459a);
        }
    }
}
