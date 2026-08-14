package com.anythink.core.common.res;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5193g;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.image.C5096a;
import java.io.FileInputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.res.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5089b {

    /* JADX INFO: renamed from: b */
    private static final String f16906b = "ImageLoader";

    /* JADX INFO: renamed from: c */
    private static volatile C5089b f16907c;

    /* JADX INFO: renamed from: a */
    Context f16908a;

    /* JADX INFO: renamed from: d */
    private Map<String, Integer> f16909d;

    /* JADX INFO: renamed from: f */
    private final Object f16911f = new Object();

    /* JADX INFO: renamed from: g */
    private final ConcurrentHashMap<String, List<a>> f16912g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    private C5093c<String, SoftReference<Bitmap>> f16910e = new C5093c<String, SoftReference<Bitmap>>(((int) Runtime.getRuntime().maxMemory()) / 5) { // from class: com.anythink.core.common.res.b.3
        @Override // com.anythink.core.common.res.C5093c
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int mo13516a(String str, SoftReference<Bitmap> softReference) {
            String str2 = str;
            SoftReference<Bitmap> softReference2 = softReference;
            Bitmap bitmap = softReference2 != null ? softReference2.get() : null;
            if (C5089b.this.f16909d == null) {
                C5089b.this.f16909d = new HashMap(8);
            }
            if (bitmap == null) {
                Integer num = (Integer) C5089b.this.f16909d.get(str2);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            int rowBytes = bitmap.getRowBytes() * bitmap.getHeight();
            C5089b.this.f16909d.put(str2, Integer.valueOf(rowBytes));
            return rowBytes;
        }

        @Override // com.anythink.core.common.res.C5093c
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo13517a(boolean z, String str, SoftReference<Bitmap> softReference, SoftReference<Bitmap> softReference2) {
            Bitmap bitmap;
            String str2 = str;
            SoftReference<Bitmap> softReference3 = softReference;
            SoftReference<Bitmap> softReference4 = softReference2;
            super.mo13517a(z, str2, softReference3, softReference4);
            if (softReference3 != null) {
                try {
                    bitmap = softReference3.get();
                } catch (Exception unused) {
                    return;
                }
            } else {
                bitmap = null;
            }
            if (C5089b.this.f16909d != null) {
                C5089b.this.f16909d.remove(str2);
            }
            if (softReference3 == null || softReference3.equals(softReference4) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        private int a2(String str, SoftReference<Bitmap> softReference) {
            Bitmap bitmap = softReference != null ? softReference.get() : null;
            if (C5089b.this.f16909d == null) {
                C5089b.this.f16909d = new HashMap(8);
            }
            if (bitmap == null) {
                Integer num = (Integer) C5089b.this.f16909d.get(str);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            int rowBytes = bitmap.getRowBytes() * bitmap.getHeight();
            C5089b.this.f16909d.put(str, Integer.valueOf(rowBytes));
            return rowBytes;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        private void a2(boolean z, String str, SoftReference<Bitmap> softReference, SoftReference<Bitmap> softReference2) {
            Bitmap bitmap;
            super.mo13517a(z, str, softReference, softReference2);
            if (softReference != null) {
                try {
                    bitmap = softReference.get();
                } catch (Exception unused) {
                    return;
                }
            } else {
                bitmap = null;
            }
            if (C5089b.this.f16909d != null) {
                C5089b.this.f16909d.remove(str);
            }
            if (softReference == null || softReference.equals(softReference2) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    };

    /* JADX INFO: renamed from: com.anythink.core.common.res.b$a */
    public interface a {
        void onFail(String str, String str2);

        void onSuccess(String str, Bitmap bitmap);
    }

    /* JADX INFO: renamed from: b */
    private void m13510b(String str, Bitmap bitmap) {
        LinkedList<a> linkedList;
        synchronized (this.f16912g) {
            try {
                linkedList = (LinkedList) this.f16912g.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                for (a aVar : linkedList) {
                    if (aVar != null) {
                        C4569s.m8182b().m8293b(new AnonymousClass1(bitmap, aVar, str));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.b$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f16913a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ a f16914b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f16915c;

        public AnonymousClass1(Bitmap bitmap, a aVar, String str) {
            this.f16913a = bitmap;
            this.f16914b = aVar;
            this.f16915c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmap = this.f16913a;
            if (bitmap != null) {
                this.f16914b.onSuccess(this.f16915c, bitmap);
            } else {
                this.f16914b.onFail(this.f16915c, "Bitmap load fail");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13506a(String str, String str2) {
        LinkedList<a> linkedList;
        synchronized (this.f16912g) {
            try {
                linkedList = (LinkedList) this.f16912g.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                for (a aVar : linkedList) {
                    if (aVar != null) {
                        C4569s.m8182b().m8293b(new AnonymousClass2(aVar, str, str2));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.b$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ a f16917a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f16918b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f16919c;

        public AnonymousClass2(a aVar, String str, String str2) {
            this.f16917a = aVar;
            this.f16918b = str;
            this.f16919c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f16917a.onFail(this.f16918b, this.f16919c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13515a(String str, Bitmap bitmap) {
        if (m13512a(str) != null || bitmap == null) {
            return;
        }
        this.f16910e.m13567b(str, new SoftReference<>(bitmap));
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m13512a(String str) {
        SoftReference<Bitmap> softReferenceM13565a = this.f16910e.m13565a(str);
        if (softReferenceM13565a != null) {
            return softReferenceM13565a.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m13511a(C5095e c5095e, int i, int i2) {
        Bitmap bitmapM14459a = null;
        if (c5095e == null || TextUtils.isEmpty(c5095e.f16987h)) {
            return null;
        }
        String strM14597a = C5200n.m14597a(c5095e.f16987h);
        if (i <= 0) {
            try {
                i = this.f16908a.getResources().getDisplayMetrics().widthPixels;
            } catch (Throwable unused) {
            }
        }
        if (i2 <= 0) {
            i2 = this.f16908a.getResources().getDisplayMetrics().heightPixels;
        }
        synchronized (this.f16911f) {
            FileInputStream fileInputStreamM13578a = C5094d.m13569a(this.f16908a).m13578a(c5095e.f16986g, strM14597a);
            if (fileInputStreamM13578a == null) {
                return null;
            }
            try {
                bitmapM14459a = C5193g.m14459a(fileInputStreamM13578a.getFD(), i, i2);
            } catch (Throwable unused2) {
            }
            try {
                fileInputStreamM13578a.close();
            } catch (Exception unused3) {
            }
            return bitmapM14459a;
        }
    }

    /* JADX INFO: renamed from: b */
    private Bitmap m13507b(C5095e c5095e, int i, int i2) {
        if (TextUtils.isEmpty(c5095e.f16987h)) {
            return null;
        }
        Bitmap bitmapM13512a = m13512a(c5095e.f16987h);
        if (bitmapM13512a != null && !bitmapM13512a.isRecycled()) {
            return bitmapM13512a;
        }
        Bitmap bitmapM13511a = m13511a(c5095e, i, i2);
        if (bitmapM13511a == null || bitmapM13511a.isRecycled()) {
            return null;
        }
        m13515a(c5095e.f16987h, bitmapM13511a);
        return bitmapM13511a;
    }

    private C5089b(Context context) {
        this.f16908a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C5089b m13499a(Context context) {
        if (f16907c == null) {
            synchronized (C5089b.class) {
                try {
                    if (f16907c == null) {
                        f16907c = new C5089b(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16907c;
    }

    /* JADX INFO: renamed from: a */
    public final void m13514a(C5095e c5095e, a aVar) {
        m13513a(c5095e, -1, -1, aVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m13513a(final C5095e c5095e, final int i, final int i2, final a aVar) {
        if (c5095e == null || TextUtils.isEmpty(c5095e.f16987h)) {
            if (aVar != null) {
                aVar.onFail("", "No url info.");
                return;
            }
            return;
        }
        Bitmap bitmapM13512a = m13512a(c5095e.f16987h);
        if (bitmapM13512a == null || bitmapM13512a.isRecycled() || (bitmapM13512a.getWidth() < i && bitmapM13512a.getHeight() < i2)) {
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.res.b.4
                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmapM13511a = C5089b.this.m13511a(c5095e, i, i2);
                    if (bitmapM13511a != null && !bitmapM13511a.isRecycled()) {
                        C5089b.this.m13515a(c5095e.f16987h, bitmapM13511a);
                        if (aVar != null) {
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(aVar);
                            C5089b.this.f16912g.put(c5095e.f16987h, linkedList);
                        }
                        C5089b.m13504a(C5089b.this, c5095e.f16987h, bitmapM13511a);
                        return;
                    }
                    C5089b.m13503a(C5089b.this, c5095e, i, i2, aVar);
                }
            }, 2);
        } else if (aVar != null) {
            aVar.onSuccess(c5095e.f16987h, bitmapM13512a);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m13509b(C5095e c5095e, int i, int i2, a aVar) {
        synchronized (this.f16912g) {
            try {
                if (!this.f16912g.containsKey(c5095e.f16987h)) {
                    if (aVar != null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(aVar);
                        this.f16912g.put(c5095e.f16987h, linkedList);
                    }
                    C5096a c5096a = new C5096a(c5095e);
                    c5096a.m13584a(new AnonymousClass5(i, i2, c5095e));
                    c5096a.m13589d();
                } else {
                    LinkedList linkedList2 = (LinkedList) this.f16912g.get(c5095e.f16987h);
                    if (linkedList2 != null && aVar != null && !linkedList2.contains(aVar)) {
                        linkedList2.add(aVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.b$5, reason: invalid class name */
    public class AnonymousClass5 implements C5096a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f16927a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f16928b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C5095e f16929c;

        public AnonymousClass5(int i, int i2, C5095e c5095e) {
            this.f16927a = i;
            this.f16928b = i2;
            this.f16929c = c5095e;
        }

        @Override // com.anythink.core.common.res.image.C5096a.a
        /* JADX INFO: renamed from: a */
        public final void mo13518a(C5095e c5095e) {
            Bitmap bitmapM13511a = C5089b.this.m13511a(c5095e, this.f16927a, this.f16928b);
            if (bitmapM13511a != null) {
                C5089b.this.m13515a(c5095e.f16987h, bitmapM13511a);
            }
            C5089b.m13504a(C5089b.this, this.f16929c.f16987h, bitmapM13511a);
        }

        @Override // com.anythink.core.common.res.image.C5096a.a
        /* JADX INFO: renamed from: a */
        public final void mo13519a(C5095e c5095e, String str) {
            C5089b.m13505a(C5089b.this, c5095e.f16987h, str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13502a() {
        try {
            C5093c<String, SoftReference<Bitmap>> c5093c = this.f16910e;
            if (c5093c != null) {
                c5093c.m13566a();
            }
            ConcurrentHashMap<String, List<a>> concurrentHashMap = this.f16912g;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m13504a(C5089b c5089b, String str, Bitmap bitmap) {
        LinkedList<a> linkedList;
        synchronized (c5089b.f16912g) {
            try {
                linkedList = (LinkedList) c5089b.f16912g.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                for (a aVar : linkedList) {
                    if (aVar != null) {
                        C4569s.m8182b().m8293b(c5089b.new AnonymousClass1(bitmap, aVar, str));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m13503a(C5089b c5089b, C5095e c5095e, int i, int i2, a aVar) {
        synchronized (c5089b.f16912g) {
            try {
                if (!c5089b.f16912g.containsKey(c5095e.f16987h)) {
                    if (aVar != null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(aVar);
                        c5089b.f16912g.put(c5095e.f16987h, linkedList);
                    }
                    C5096a c5096a = new C5096a(c5095e);
                    c5096a.m13584a(c5089b.new AnonymousClass5(i, i2, c5095e));
                    c5096a.m13589d();
                } else {
                    LinkedList linkedList2 = (LinkedList) c5089b.f16912g.get(c5095e.f16987h);
                    if (linkedList2 != null && aVar != null && !linkedList2.contains(aVar)) {
                        linkedList2.add(aVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m13505a(C5089b c5089b, String str, String str2) {
        LinkedList<a> linkedList;
        synchronized (c5089b.f16912g) {
            try {
                linkedList = (LinkedList) c5089b.f16912g.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                for (a aVar : linkedList) {
                    if (aVar != null) {
                        C4569s.m8182b().m8293b(c5089b.new AnonymousClass2(aVar, str, str2));
                    }
                }
            }
        }
    }
}
