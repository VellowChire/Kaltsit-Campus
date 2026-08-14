package com.autonavi.aps.amapapi.restruct;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C3949fk;
import com.amap.api.col.p0933l.C4089kp;
import com.amap.api.col.p0933l.C4092ks;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.aps.amapapi.security.C5617a;
import com.autonavi.aps.amapapi.utils.C5635i;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.g */
/* JADX INFO: compiled from: HistoryLocationRecorder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5614g {

    /* JADX INFO: renamed from: b */
    private File f20670b;

    /* JADX INFO: renamed from: d */
    private Handler f20672d;

    /* JADX INFO: renamed from: e */
    private String f20673e;

    /* JADX INFO: renamed from: f */
    private boolean f20674f;

    /* JADX INFO: renamed from: a */
    private LinkedList<C5613f> f20669a = new LinkedList<>();

    /* JADX INFO: renamed from: c */
    private boolean f20671c = false;

    /* JADX INFO: renamed from: g */
    private Runnable f20675g = new Runnable() { // from class: com.autonavi.aps.amapapi.restruct.g.1
        @Override // java.lang.Runnable
        public final void run() {
            if (C5614g.this.f20671c) {
                return;
            }
            if (C5614g.this.f20674f) {
                C5614g.this.m17456b();
                C5614g.m17460d(C5614g.this);
            }
            if (C5614g.this.f20672d != null) {
                C5614g.this.f20672d.postDelayed(C5614g.this.f20675g, 60000L);
            }
        }
    };

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m17460d(C5614g c5614g) {
        c5614g.f20674f = false;
        return false;
    }

    public C5614g(Context context, Handler handler) {
        this.f20673e = null;
        this.f20672d = handler;
        String path = context.getFilesDir().getPath();
        if (this.f20673e == null) {
            this.f20673e = C5635i.m17791l(context);
        }
        try {
            this.f20670b = new File(path, "hisloc");
        } catch (Throwable th) {
            C4092ks.m5427a(th);
        }
        m17454a();
        Handler handler2 = this.f20672d;
        if (handler2 != null) {
            handler2.removeCallbacks(this.f20675g);
            this.f20672d.postDelayed(this.f20675g, 60000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17465a(boolean z) {
        if (!z) {
            this.f20675g.run();
        }
        Handler handler = this.f20672d;
        if (handler != null) {
            handler.removeCallbacks(this.f20675g);
        }
        this.f20671c = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m17464a(C5613f c5613f) {
        C5613f c5613f2 = null;
        C5613f c5613f3 = null;
        int i = 0;
        for (C5613f c5613f4 : this.f20669a) {
            if (c5613f4.f20661a == 1) {
                if (c5613f3 == null) {
                    c5613f3 = c5613f4;
                }
                i++;
                c5613f2 = c5613f4;
            }
        }
        if (c5613f2 != null) {
            new Location(GeocodeSearch.GPS);
            if (c5613f.f20664d - c5613f2.f20664d < 20000 && C5635i.m17739a(new double[]{c5613f.f20662b, c5613f.f20663c, c5613f2.f20662b, c5613f2.f20663c}) < 20.0f) {
                return;
            }
        }
        if (i >= 5) {
            this.f20669a.remove(c5613f3);
        }
        if (this.f20669a.size() >= 10) {
            this.f20669a.removeFirst();
        }
        this.f20669a.add(c5613f);
        this.f20674f = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m17466b(C5613f c5613f) {
        if (this.f20669a.size() > 0) {
            int i = c5613f.f20661a;
            if (i == 6 || i == 5) {
                C5613f last = this.f20669a.getLast();
                if (last.f20663c == c5613f.f20663c && last.f20662b == c5613f.f20662b && last.f20665e == c5613f.f20665e) {
                    return;
                }
                if (this.f20669a.size() >= 10) {
                    this.f20669a.removeFirst();
                }
                this.f20669a.add(c5613f);
                this.f20674f = true;
                return;
            }
            if (this.f20669a.contains(c5613f)) {
                return;
            }
            if (this.f20669a.size() >= 10) {
                this.f20669a.removeFirst();
            }
            this.f20669a.add(c5613f);
            this.f20674f = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<C5613f> m17463a(ArrayList<C5611d> arrayList, ArrayList<C4089kp> arrayList2) {
        if (!m17458b(arrayList, arrayList2)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        for (C5613f c5613f : this.f20669a) {
            if (jCurrentTimeMillis - c5613f.f20664d < 21600000000L) {
                arrayList3.add(c5613f);
                i++;
            }
            if (i == 10) {
                break;
            }
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m17458b(ArrayList<C5611d> arrayList, ArrayList<C4089kp> arrayList2) {
        return arrayList == null || arrayList.size() <= 0 || arrayList2 == null || arrayList2.size() <= 0 || (((long) arrayList.size()) < 4 && ((long) arrayList2.size()) < 20);
    }

    /* JADX INFO: renamed from: a */
    private void m17454a() {
        LinkedList<C5613f> linkedList = this.f20669a;
        if (linkedList == null || linkedList.size() <= 0) {
            Iterator<String> it = C5635i.m17746a(this.f20670b).iterator();
            while (it.hasNext()) {
                try {
                    String str = new String(C5617a.m17512b(C3949fk.m4447b(it.next()), this.f20673e), "UTF-8");
                    C5613f c5613f = new C5613f();
                    c5613f.m17453a(new JSONObject(str));
                    this.f20669a.add(c5613f);
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m17456b() {
        StringBuilder sb = new StringBuilder();
        Iterator<C5613f> it = this.f20669a.iterator();
        while (it.hasNext()) {
            try {
                sb.append(C3949fk.m4446b(C5617a.m17509a(it.next().m17452a().getBytes("UTF-8"), this.f20673e)) + "\n");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C5635i.m17747a(this.f20670b, string);
    }
}
