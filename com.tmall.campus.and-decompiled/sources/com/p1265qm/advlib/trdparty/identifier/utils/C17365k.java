package com.p1265qm.advlib.trdparty.identifier.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.WindowManager;
import com.p1265qm.advlib.trdparty.identifier.bean.FcDeviceInfo;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17351b;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.k */
/* JADX INFO: loaded from: classes6.dex */
public class C17365k {

    /* JADX INFO: renamed from: a */
    private static final String[] f64529a = {"_data", "datetaken"};

    /* JADX INFO: renamed from: b */
    @SuppressLint({"InlinedApi"})
    private static final String[] f64530b = {"_data", "datetaken", "width", "height"};

    /* JADX INFO: renamed from: c */
    private static final String[] f64531c = {"screen", "shot", "截屏", "screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};

    /* JADX INFO: renamed from: d */
    public static C17365k f64532d = null;

    /* JADX INFO: renamed from: e */
    public static boolean f64533e = false;

    /* JADX INFO: renamed from: f */
    public static int f64534f = 0;

    /* JADX INFO: renamed from: g */
    public static int f64535g = 0;

    /* JADX INFO: renamed from: h */
    private static boolean f64536h = false;

    /* JADX INFO: renamed from: i */
    private static int f64537i;

    /* JADX INFO: renamed from: j */
    private static Point f64538j;

    /* JADX INFO: renamed from: k */
    private final List<String> f64539k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private final Handler f64540l = new Handler(C17346c.m75777k().getMainLooper());

    /* JADX INFO: renamed from: m */
    private Context f64541m;

    /* JADX INFO: renamed from: n */
    private c f64542n;

    /* JADX INFO: renamed from: o */
    private long f64543o;

    /* JADX INFO: renamed from: p */
    private b f64544p;

    /* JADX INFO: renamed from: q */
    private b f64545q;

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.k$a */
    public class a implements c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f64546a;

        public a(Context context) {
            this.f64546a = context;
        }

        @Override // com.p1265qm.advlib.trdparty.identifier.utils.C17365k.c
        /* JADX INFO: renamed from: a */
        public void mo76014a(String str) {
            C17365k c17365k;
            try {
                if (C17365k.f64533e) {
                    int i = Integer.parseInt(C17369o.m76042b(this.f64546a, "inno_scshot", "0")) + 1;
                    C17365k.m76005b();
                    C17369o.m76045d(this.f64546a, "inno_scshot", String.valueOf(i));
                    try {
                        if (C17365k.f64534f > 0 && C17365k.f64537i >= C17365k.f64534f) {
                            FcDeviceInfo fcDeviceInfo = new FcDeviceInfo("screen");
                            fcDeviceInfo.scshot = String.valueOf(C17365k.f64537i);
                            int unused = C17365k.f64537i = 0;
                            C17351b.m75838a(fcDeviceInfo);
                        }
                    } catch (Throwable th) {
                        C17373a.m76069a(th);
                    }
                }
            } catch (Throwable th2) {
                C17373a.m76069a(th2);
            }
            if (TextUtils.equals(C17369o.m76042b(this.f64546a, "task_check_login", "0"), "1")) {
                C17351b.m75838a(new FcDeviceInfo("loginShot"));
                C17369o.m76045d(this.f64546a, "task_check_login", "0");
                C17365k.f64535g = 0;
                if (C17365k.f64534f != 0 || (c17365k = C17365k.f64532d) == null) {
                    return;
                }
                c17365k.m76013f();
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.k$b */
    public class b extends ContentObserver {

        /* JADX INFO: renamed from: a */
        private Uri f64547a;

        public b(Uri uri, Handler handler) {
            super(handler);
            this.f64547a = uri;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            C17365k.this.m76001a(this.f64547a);
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.k$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo76014a(String str);
    }

    private C17365k(Context context) {
        try {
            if (context == null) {
                throw new IllegalArgumentException("The context must not be null.");
            }
            this.f64541m = context;
            if (f64538j == null) {
                f64538j = m76010d();
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m76005b() {
        int i = f64537i;
        f64537i = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: c */
    private static void m76009c() {
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                throw new IllegalStateException("Call the method must be in main thread: " + (stackTrace.length >= 4 ? stackTrace[3].toString() : null));
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: d */
    private Point m76010d() {
        Exception e;
        Point point;
        try {
            try {
                point = new Point();
            } catch (Exception e2) {
                e = e2;
                point = null;
            }
            try {
                WindowManager windowManager = (WindowManager) this.f64541m.getSystemService(AtomString.ATOM_EXT_window);
                if (windowManager == null) {
                    return point;
                }
                windowManager.getDefaultDisplay().getRealSize(point);
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
            return point;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m76012e() {
        try {
            m76009c();
            this.f64539k.clear();
            this.f64543o = System.currentTimeMillis();
            Uri uri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
            this.f64544p = new b(uri, this.f64540l);
            Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            this.f64545q = new b(uri2, this.f64540l);
            this.f64541m.getContentResolver().registerContentObserver(uri, false, this.f64544p);
            this.f64541m.getContentResolver().registerContentObserver(uri2, false, this.f64545q);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m76013f() {
        try {
            f64533e = false;
            m76009c();
            if (this.f64544p != null) {
                try {
                    this.f64541m.getContentResolver().unregisterContentObserver(this.f64544p);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f64544p = null;
            }
            if (this.f64545q != null) {
                try {
                    this.f64541m.getContentResolver().unregisterContentObserver(this.f64545q);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.f64545q = null;
            }
            this.f64543o = 0L;
            this.f64539k.clear();
            f64536h = false;
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m76007b(Context context) {
        try {
            if ((f64534f == 0 && f64535g == 0) || f64536h) {
                return;
            }
            f64536h = true;
            f64533e = true;
            C17365k c17365kM76000a = m76000a(context);
            f64532d = c17365kM76000a;
            if (c17365kM76000a == null) {
                return;
            }
            c17365kM76000a.m76011a(new a(context));
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17365k m76000a(Context context) {
        try {
            m76009c();
            return new C17365k(context);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m76001a(Uri uri) {
        int i;
        int i2;
        int i3;
        int i4;
        Cursor cursorQuery = null;
        try {
            try {
                try {
                    cursorQuery = this.f64541m.getContentResolver().query(uri, f64530b, null, null, "date_added desc limit 1");
                    if (cursorQuery == null) {
                        if (cursorQuery == null || cursorQuery.isClosed()) {
                            return;
                        }
                        cursorQuery.close();
                        return;
                    }
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery.isClosed()) {
                            return;
                        }
                        cursorQuery.close();
                        return;
                    }
                    int columnIndex = cursorQuery.getColumnIndex("_data");
                    int columnIndex2 = cursorQuery.getColumnIndex("datetaken");
                    int columnIndex3 = cursorQuery.getColumnIndex("width");
                    int columnIndex4 = cursorQuery.getColumnIndex("height");
                    String string = cursorQuery.getString(columnIndex);
                    long j = cursorQuery.getLong(columnIndex2);
                    if (columnIndex3 >= 0 && columnIndex4 >= 0) {
                        i4 = cursorQuery.getInt(columnIndex3);
                        i3 = cursorQuery.getInt(columnIndex4);
                    } else {
                        Point pointM76006b = m76006b(string);
                        if (pointM76006b != null) {
                            int i5 = pointM76006b.x;
                            i3 = pointM76006b.y;
                            i4 = i5;
                        } else {
                            i = 0;
                            i2 = 0;
                            m76008b(string, j, i, i2);
                            if (cursorQuery.isClosed()) {
                                return;
                            }
                        }
                    }
                    i = i4;
                    i2 = i3;
                    m76008b(string, j, i, i2);
                    if (cursorQuery.isClosed()) {
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (0 == 0 || cursorQuery.isClosed()) {
                        return;
                    }
                }
                cursorQuery.close();
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        } catch (Throwable th2) {
            if (0 != 0 && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    private Point m76006b(String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            return new Point(options.outWidth, options.outHeight);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m76008b(String str, long j, int i, int i2) {
        try {
            if (!m76004a(str, j, i, i2) || this.f64542n == null || m76003a(str)) {
                return;
            }
            this.f64542n.mo76014a(str);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m76004a(String str, long j, int i, int i2) {
        int i3;
        try {
            if (j >= this.f64543o && System.currentTimeMillis() - j <= 10000) {
                Point point = f64538j;
                if (point != null && (i > (i3 = point.x) || i2 > point.y)) {
                    if (i2 > i3 || i > point.y) {
                        return false;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                String lowerCase = str.toLowerCase();
                for (String str2 : f64531c) {
                    if (lowerCase.contains(str2)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m76003a(String str) {
        try {
            if (this.f64539k.contains(str)) {
                return true;
            }
            if (this.f64539k.size() >= 20) {
                this.f64539k.subList(0, 5).clear();
            }
            this.f64539k.add(str);
            return false;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m76011a(c cVar) {
        try {
            this.f64542n = cVar;
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }
}
