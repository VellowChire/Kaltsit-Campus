package com.ubix.ssp.p1504ad.p1509e.p1525s;

import android.os.Handler;
import android.os.Looper;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23245e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23247g;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.a */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC23234a<T> {

    /* JADX INFO: renamed from: a */
    static Handler f72530a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23237d f72531a;

        public a(C23237d c23237d) {
            this.f72531a = c23237d;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC23234a.this.mo78721b(this.f72531a);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f72533a;

        public b(Object obj) {
            this.f72533a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            AbstractC23234a.this.mo78709a(this.f72533a);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.a$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f72535a;

        public c(Object obj) {
            this.f72535a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            AbstractC23234a.this.mo78709a(this.f72535a);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.a$d */
    public static abstract class d extends AbstractC23234a<C23237d> {
        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C23237d mo79615c(C23237d c23237d) {
            return c23237d;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.a$e */
    public static abstract class e extends AbstractC23234a<String> {
        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String mo79615c(C23237d c23237d) {
            try {
                return AbstractC23234a.m79612a(c23237d.f72540a);
            } catch (Exception unused) {
                throw new RuntimeException(AKBaseAbility.CALLBACK_FAILURE);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.a$f */
    public static abstract class f extends AbstractC23234a<C23245e> {
        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C23245e mo79615c(C23237d c23237d) {
            try {
                return C23245e.parseFrom(c23237d.f72545f);
            } catch (Exception unused) {
                throw new RuntimeException(AKBaseAbility.CALLBACK_FAILURE);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.a$g */
    public static abstract class g extends AbstractC23234a<C23247g> {
        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C23247g mo79615c(C23237d c23237d) {
            try {
                return C23247g.parseFrom(c23237d.f72545f);
            } catch (Exception unused) {
                throw new RuntimeException(AKBaseAbility.CALLBACK_FAILURE);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m79612a(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, SymbolExpUtil.CHARSET_UTF8));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    inputStream.close();
                    return sb.toString();
                }
                sb.append(line + "\n");
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79613a(C23237d c23237d) {
        f72530a.post(new a(c23237d));
    }

    /* JADX INFO: renamed from: a */
    public void m79614a(C23245e c23245e) {
        f72530a.post(new c(c23245e));
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo78709a(T t);

    /* JADX INFO: renamed from: b */
    public abstract void mo78721b(C23237d c23237d);

    /* JADX INFO: renamed from: c */
    public abstract T mo79615c(C23237d c23237d);

    /* JADX INFO: renamed from: d */
    public void m79616d(C23237d c23237d) {
        f72530a.post(new b(mo79615c(c23237d)));
    }
}
