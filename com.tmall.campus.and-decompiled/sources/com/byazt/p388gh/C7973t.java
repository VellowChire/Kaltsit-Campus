package com.byazt.p388gh;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.p333ds.C7552vf;
import com.byazt.p371fn.C7855t;
import com.byazt.p371fn.C7858y;
import com.byazt.p371fn.InterfaceC7849g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import com.byazt.p772xn.InterfaceC10778c;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10784fo;
import com.byazt.p772xn.InterfaceC10787h;
import com.byazt.p772xn.InterfaceC10791l;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p772xn.InterfaceC10802s;
import com.byazt.p772xn.InterfaceC10810y;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.byazt.gh.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 780, 15})
public final class C7973t implements InterfaceC10791l {

    /* JADX INFO: renamed from: a */
    public String f34395a;

    /* JADX INFO: renamed from: c */
    public boolean f34396c;

    /* JADX INFO: renamed from: cp */
    public int f34397cp;

    /* JADX INFO: renamed from: cz */
    public int f34398cz;

    /* JADX INFO: renamed from: dt */
    public String f34399dt;

    /* JADX INFO: renamed from: e */
    public C7974vf f34400e;

    /* JADX INFO: renamed from: fo */
    public InterfaceC10784fo f34401fo;

    /* JADX INFO: renamed from: g */
    public int f34402g;

    /* JADX INFO: renamed from: gn */
    public boolean f34403gn;

    /* JADX INFO: renamed from: h */
    public boolean f34404h;

    /* JADX INFO: renamed from: i */
    public InterfaceC10782e f34405i;

    /* JADX INFO: renamed from: jq */
    public Queue<InterfaceC7849g> f34406jq;

    /* JADX INFO: renamed from: ju */
    public volatile boolean f34407ju;

    /* JADX INFO: renamed from: l */
    public WeakReference<ImageView> f34408l;

    /* JADX INFO: renamed from: lg */
    public boolean f34409lg;

    /* JADX INFO: renamed from: mg */
    public ExecutorService f34410mg;

    /* JADX INFO: renamed from: mj */
    public Bitmap.Config f34411mj;

    /* JADX INFO: renamed from: n */
    public InterfaceC10778c f34412n;

    /* JADX INFO: renamed from: ot */
    public InterfaceC10810y f34413ot;

    /* JADX INFO: renamed from: p */
    public C7975w f34414p;

    /* JADX INFO: renamed from: pw */
    public InterfaceC10777a f34415pw;

    /* JADX INFO: renamed from: qa */
    public InterfaceC10802s f34416qa;

    /* JADX INFO: renamed from: r */
    public boolean f34417r;

    /* JADX INFO: renamed from: t */
    public String f34418t;

    /* JADX INFO: renamed from: td */
    public int f34419td;

    /* JADX INFO: renamed from: tn */
    public final Handler f34420tn;

    /* JADX INFO: renamed from: vf */
    public Future<?> f34421vf;

    /* JADX INFO: renamed from: w */
    public ImageView.ScaleType f34422w;

    /* JADX INFO: renamed from: ww */
    public int f34423ww;

    /* JADX INFO: renamed from: y */
    public int f34424y;

    /* JADX INFO: renamed from: yz */
    public boolean f34425yz;

    /* JADX INFO: renamed from: z */
    public int f34426z;

    private C7973t(a aVar) {
        this.f34406jq = new LinkedBlockingQueue();
        this.f34420tn = new Handler(Looper.getMainLooper());
        this.f34396c = true;
        this.f34395a = aVar.f34432dt;
        this.f34405i = new vf(aVar.f34448vf);
        this.f34408l = new WeakReference<>(aVar.f34428a);
        this.f34422w = aVar.f34437i;
        this.f34411mj = aVar.f34449w;
        this.f34424y = aVar.f34442mj;
        this.f34402g = aVar.f34450y;
        this.f34426z = aVar.f34435g;
        this.f34398cz = aVar.f34434fo;
        this.f34416qa = aVar.f34451z;
        this.f34415pw = m35579vf(aVar);
        if (!TextUtils.isEmpty(aVar.f34446t)) {
            m35586a(aVar.f34446t);
            m35603vf(aVar.f34446t);
        }
        this.f34404h = aVar.f34440l;
        this.f34409lg = aVar.f34439ju;
        this.f34414p = aVar.f34445qa;
        this.f34401fo = aVar.f34431cz;
        this.f34419td = aVar.f34447tn;
        this.f34423ww = aVar.f34438jq;
        this.f34410mg = aVar.f34443ot;
        this.f34425yz = aVar.f34429c;
        this.f34403gn = aVar.f34430cp;
        this.f34412n = aVar.f34444p;
        this.f34417r = aVar.f34433e;
        this.f34406jq.add(new C7855t());
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC10777a m35579vf(a aVar) {
        if (aVar.f34441lg != null) {
            return aVar.f34441lg;
        }
        if (!TextUtils.isEmpty(aVar.f34436h)) {
            return C7552vf.m32243vf(new File(aVar.f34436h));
        }
        return C7552vf.m32242vf();
    }

    /* JADX INFO: renamed from: vf */
    public int m35599vf() {
        return this.f34423ww;
    }

    /* JADX INFO: renamed from: a */
    public int m35585a() {
        return this.f34419td;
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public String getUrl() {
        return this.f34395a;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC10782e m35598t() {
        return this.f34405i;
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public String getRawCacheKey() {
        return this.f34399dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m35603vf(String str) {
        this.f34399dt = str;
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public String getMemoryCacheKey() {
        return this.f34418t;
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public Bitmap.Config getBitmapConfig() {
        return this.f34411mj;
    }

    /* JADX INFO: renamed from: a */
    public void m35586a(String str) {
        WeakReference<ImageView> weakReference = this.f34408l;
        if (weakReference != null && weakReference.get() != null) {
            this.f34408l.get().setTag(1094453505, str);
        }
        this.f34418t = str;
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public ImageView.ScaleType getScaleType() {
        return this.f34422w;
    }

    /* JADX INFO: renamed from: dt */
    public Bitmap.Config m35588dt() {
        return this.f34411mj;
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public int getWidth() {
        return this.f34424y;
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public int getHeight() {
        return this.f34402g;
    }

    /* JADX INFO: renamed from: i */
    public int m35592i() {
        return this.f34426z;
    }

    /* JADX INFO: renamed from: w */
    public boolean m35606w() {
        return this.f34404h;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m35596mj() {
        return this.f34409lg;
    }

    /* JADX INFO: renamed from: vf */
    public void m35604vf(boolean z) {
        this.f34396c = z;
    }

    /* JADX INFO: renamed from: y */
    public boolean m35607y() {
        return this.f34396c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m35590g() {
        return this.f34417r;
    }

    /* JADX INFO: renamed from: fo */
    public InterfaceC10810y m35589fo() {
        return this.f34413ot;
    }

    /* JADX INFO: renamed from: vf */
    public void m35602vf(InterfaceC10810y interfaceC10810y) {
        this.f34413ot = interfaceC10810y;
    }

    /* JADX INFO: renamed from: z */
    public int m35608z() {
        return this.f34397cp;
    }

    /* JADX INFO: renamed from: vf */
    public void m35600vf(int i) {
        this.f34397cp = i;
    }

    /* JADX INFO: renamed from: l */
    public C7974vf m35594l() {
        return this.f34400e;
    }

    /* JADX INFO: renamed from: vf */
    public void m35601vf(C7974vf c7974vf) {
        this.f34400e = c7974vf;
    }

    /* JADX INFO: renamed from: ju */
    public C7975w m35593ju() {
        return this.f34414p;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC10777a m35591h() {
        return this.f34415pw;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35605vf(InterfaceC7849g interfaceC7849g) {
        if (this.f34407ju) {
            return false;
        }
        return this.f34406jq.add(interfaceC7849g);
    }

    /* JADX INFO: renamed from: lg */
    public boolean m35595lg() {
        return this.f34425yz;
    }

    /* JADX INFO: renamed from: qa */
    public InterfaceC10778c m35597qa() {
        return this.f34412n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public InterfaceC10791l m35576jq() {
        C7975w c7975w;
        try {
            c7975w = this.f34414p;
        } catch (Exception e) {
            C8826qa.m41125dt("ImageRequest", e.getMessage());
        }
        if (c7975w == null) {
            InterfaceC10782e interfaceC10782e = this.f34405i;
            if (interfaceC10782e != null) {
                interfaceC10782e.onFailed(1005, "not init !", null);
            }
            return this;
        }
        ExecutorService executorServiceM35659w = this.f34410mg == null ? c7975w.m35659w() : null;
        Runnable runnable = new Runnable() { // from class: com.byazt.gh.t.1
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC7849g interfaceC7849g;
                while (!C7973t.this.f34407ju && (interfaceC7849g = (InterfaceC7849g) C7973t.this.f34406jq.poll()) != null) {
                    try {
                        if (C7973t.this.f34416qa != null) {
                            C7973t.this.f34416qa.onStepStart(interfaceC7849g.mo34652vf(), C7973t.this);
                        }
                        interfaceC7849g.mo34653vf(C7973t.this);
                        if (C7973t.this.f34416qa != null) {
                            C7973t.this.f34416qa.onStepEnd(interfaceC7849g.mo34652vf(), C7973t.this);
                        }
                    } catch (Throwable th) {
                        C7973t.this.m35580vf(2000, th.getMessage(), th);
                        if (C7973t.this.f34416qa != null) {
                            C7973t.this.f34416qa.onStepEnd("exception", C7973t.this);
                            return;
                        }
                        return;
                    }
                }
                if (C7973t.this.f34407ju) {
                    C7973t.this.m35580vf(1003, "canceled", null);
                }
            }
        };
        if (this.f34403gn) {
            runnable.run();
        } else {
            ExecutorService executorService = this.f34410mg;
            if (executorService != null) {
                this.f34421vf = executorService.submit(runnable);
            } else if (executorServiceM35659w != null) {
                this.f34421vf = executorServiceM35659w.submit(runnable);
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35580vf(int i, String str, Throwable th) {
        new C7858y(i, str, th).mo34653vf(this);
        this.f34406jq.clear();
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public boolean cancelRequest() {
        this.f34407ju = true;
        Future<?> future = this.f34421vf;
        if (future != null) {
            return future.cancel(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: cz */
    public String m35587cz() {
        return getRawCacheKey();
    }

    /* JADX INFO: renamed from: com.byazt.gh.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 780, 228})
    public static class a implements InterfaceC10787h {

        /* JADX INFO: renamed from: a */
        public ImageView f34428a;

        /* JADX INFO: renamed from: c */
        public boolean f34429c;

        /* JADX INFO: renamed from: cp */
        public boolean f34430cp;

        /* JADX INFO: renamed from: cz */
        public InterfaceC10784fo f34431cz;

        /* JADX INFO: renamed from: dt */
        public String f34432dt;

        /* JADX INFO: renamed from: e */
        public boolean f34433e;

        /* JADX INFO: renamed from: h */
        public String f34436h;

        /* JADX INFO: renamed from: i */
        public ImageView.ScaleType f34437i;

        /* JADX INFO: renamed from: jq */
        public int f34438jq;

        /* JADX INFO: renamed from: ju */
        public boolean f34439ju;

        /* JADX INFO: renamed from: l */
        public boolean f34440l;

        /* JADX INFO: renamed from: lg */
        public InterfaceC10777a f34441lg;

        /* JADX INFO: renamed from: mj */
        public int f34442mj;

        /* JADX INFO: renamed from: ot */
        public ExecutorService f34443ot;

        /* JADX INFO: renamed from: p */
        public InterfaceC10778c f34444p;

        /* JADX INFO: renamed from: qa */
        public C7975w f34445qa;

        /* JADX INFO: renamed from: t */
        public String f34446t;

        /* JADX INFO: renamed from: tn */
        public int f34447tn;

        /* JADX INFO: renamed from: vf */
        public InterfaceC10782e f34448vf;

        /* JADX INFO: renamed from: w */
        public Bitmap.Config f34449w;

        /* JADX INFO: renamed from: y */
        public int f34450y;

        /* JADX INFO: renamed from: z */
        public InterfaceC10802s f34451z;

        /* JADX INFO: renamed from: g */
        public int f34435g = 1;

        /* JADX INFO: renamed from: fo */
        public int f34434fo = 5;

        public a(C7975w c7975w) {
            this.f34445qa = c7975w;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h from(String str) {
            this.f34432dt = str;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h key(String str) {
            this.f34446t = str;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h cache(InterfaceC10777a interfaceC10777a) {
            this.f34441lg = interfaceC10777a;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h scaleType(ImageView.ScaleType scaleType) {
            this.f34437i = scaleType;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h config(Bitmap.Config config) {
            this.f34449w = config;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h width(int i) {
            this.f34442mj = i;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h height(int i) {
            this.f34450y = i;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h type(int i) {
            this.f34435g = i;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h track(InterfaceC10802s interfaceC10802s) {
            this.f34451z = interfaceC10802s;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h headers(boolean z) {
            this.f34440l = z;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h requestTime(boolean z) {
            this.f34439ju = z;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h runIn(ExecutorService executorService) {
            this.f34443ot = executorService;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h cacheDir(String str) {
            this.f34436h = str;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        /* JADX INFO: renamed from: to */
        public InterfaceC10791l mo35635to(InterfaceC10782e interfaceC10782e, int i) {
            this.f34434fo = i;
            return mo35634to(interfaceC10782e);
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        /* JADX INFO: renamed from: to */
        public InterfaceC10791l mo35634to(InterfaceC10782e interfaceC10782e) {
            this.f34448vf = interfaceC10782e;
            return new C7973t(this).m35576jq();
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        /* JADX INFO: renamed from: to */
        public InterfaceC10791l mo35633to(ImageView imageView) {
            this.f34428a = imageView;
            return new C7973t(this).m35576jq();
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h converter(InterfaceC10784fo interfaceC10784fo) {
            this.f34431cz = interfaceC10784fo;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h maxWidth(int i) {
            this.f34438jq = i;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h maxHeight(int i) {
            this.f34447tn = i;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h sync(boolean z) {
            this.f34430cp = z;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h loadSetp(InterfaceC10778c interfaceC10778c) {
            this.f34444p = interfaceC10778c;
            return this;
        }

        @Override // com.byazt.p772xn.InterfaceC10787h
        public InterfaceC10787h isLocalRes(boolean z) {
            this.f34433e = z;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.byazt.gh.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 780, 77})
    public class vf implements InterfaceC10782e {

        /* JADX INFO: renamed from: a */
        public InterfaceC10782e f34452a;

        public vf(InterfaceC10782e interfaceC10782e) {
            this.f34452a = interfaceC10782e;
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onSuccess(final InterfaceC10800qa interfaceC10800qa) {
            Bitmap bitmapCoverterTo;
            final ImageView imageView = (ImageView) C7973t.this.f34408l.get();
            if (imageView != null && C7973t.this.f34426z != 3 && m35637vf(imageView) && (interfaceC10800qa.getResult() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) interfaceC10800qa.getResult();
                C7973t.this.f34420tn.post(new Runnable() { // from class: com.byazt.gh.t.vf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (C7973t.this.f34401fo != null && (interfaceC10800qa.getResult() instanceof Bitmap) && (bitmapCoverterTo = C7973t.this.f34401fo.coverterTo((Bitmap) interfaceC10800qa.getResult())) != null) {
                    interfaceC10800qa.setResult(bitmapCoverterTo);
                }
            } catch (Throwable unused) {
            }
            if (C7973t.this.f34398cz == 5) {
                C7973t.this.f34420tn.postAtFrontOfQueue(new Runnable() { // from class: com.byazt.gh.t.vf.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (vf.this.f34452a != null) {
                            vf.this.f34452a.onSuccess(interfaceC10800qa);
                        }
                    }
                });
                return;
            }
            InterfaceC10782e interfaceC10782e = this.f34452a;
            if (interfaceC10782e != null) {
                interfaceC10782e.onSuccess(interfaceC10800qa);
            }
        }

        /* JADX INFO: renamed from: vf */
        private boolean m35637vf(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(C7973t.this.f34418t)) ? false : true;
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onFailed(final int i, final String str, final Throwable th) {
            if (C7973t.this.f34398cz == 5) {
                C7973t.this.f34420tn.post(new Runnable() { // from class: com.byazt.gh.t.vf.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (vf.this.f34452a != null) {
                            vf.this.f34452a.onFailed(i, str, th);
                        }
                    }
                });
                return;
            }
            InterfaceC10782e interfaceC10782e = this.f34452a;
            if (interfaceC10782e != null) {
                interfaceC10782e.onFailed(i, str, th);
            }
        }
    }
}
