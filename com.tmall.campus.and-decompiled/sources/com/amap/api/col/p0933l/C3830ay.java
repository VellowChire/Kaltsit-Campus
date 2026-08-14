package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.ubixnow.ooooo.o0O0o;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.json.JSONException;

/* JADX INFO: renamed from: com.amap.api.col.3l.ay */
/* JADX INFO: compiled from: OfflineDownloadManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3830ay {

    /* JADX INFO: renamed from: a */
    public static String f6003a = "";

    /* JADX INFO: renamed from: b */
    public static boolean f6004b = false;

    /* JADX INFO: renamed from: d */
    public static String f6005d = "";

    /* JADX INFO: renamed from: k */
    public static volatile C3830ay f6006k;

    /* JADX INFO: renamed from: f */
    public C3835bc f6009f;

    /* JADX INFO: renamed from: g */
    public C3837be f6010g;

    /* JADX INFO: renamed from: i */
    public Context f6012i;

    /* JADX INFO: renamed from: l */
    public a f6014l;

    /* JADX INFO: renamed from: m */
    public C3840bh f6015m;

    /* JADX INFO: renamed from: n */
    public C3846bn f6016n;

    /* JADX INFO: renamed from: j */
    public boolean f6013j = true;

    /* JADX INFO: renamed from: c */
    public List<C3829ax> f6007c = new Vector();

    /* JADX INFO: renamed from: o */
    public C4047ja f6017o = null;

    /* JADX INFO: renamed from: p */
    public C4047ja f6018p = null;

    /* JADX INFO: renamed from: q */
    public C4047ja f6019q = null;

    /* JADX INFO: renamed from: e */
    public b f6008e = null;

    /* JADX INFO: renamed from: h */
    public C3834bb f6011h = null;

    /* JADX INFO: renamed from: r */
    public boolean f6020r = true;

    /* JADX INFO: renamed from: com.amap.api.col.3l.ay$a */
    /* JADX INFO: compiled from: OfflineDownloadManager.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3470a();

        /* JADX INFO: renamed from: a */
        void mo3471a(C3829ax c3829ax);

        /* JADX INFO: renamed from: b */
        void mo3472b(C3829ax c3829ax);

        /* JADX INFO: renamed from: c */
        void mo3473c(C3829ax c3829ax);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ boolean m3438f(C3830ay c3830ay) {
        c3830ay.f6013j = false;
        return false;
    }

    public C3830ay(Context context) {
        this.f6012i = context;
    }

    /* JADX INFO: renamed from: a */
    public static C3830ay m3430a(Context context) {
        if (f6006k == null) {
            synchronized (C3830ay.class) {
                try {
                    if (f6006k == null && !f6004b) {
                        f6006k = new C3830ay(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f6006k;
    }

    /* JADX INFO: renamed from: a */
    public final void m3441a() {
        this.f6016n = C3846bn.m3561a(this.f6012i.getApplicationContext());
        m3462g();
        this.f6008e = new b(this.f6012i.getMainLooper());
        this.f6009f = new C3835bc(this.f6012i);
        this.f6015m = C3840bh.m3529a();
        m3440k(C3908dx.m3980c(this.f6012i));
        try {
            m3463h();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        synchronized (this.f6007c) {
            try {
                Iterator<OfflineMapProvince> it = this.f6009f.m3501a().iterator();
                while (it.hasNext()) {
                    for (OfflineMapCity offlineMapCity : it.next().getCityList()) {
                        if (offlineMapCity != null) {
                            this.f6007c.add(new C3829ax(this.f6012i, offlineMapCity));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3834bb c3834bb = new C3834bb(this.f6012i);
        this.f6011h = c3834bb;
        c3834bb.start();
    }

    /* JADX INFO: renamed from: g */
    public final void m3462g() {
        try {
            C3841bi c3841biM3565a = this.f6016n.m3565a("000001");
            if (c3841biM3565a != null) {
                this.f6016n.m3573c("000001");
                c3841biM3565a.m3549c(o0O0o.OooO0O0);
                this.f6016n.m3567a(c3841biM3565a);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "OfflineDownloadManager", "changeBadCase");
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3463h() {
        String strM3625c;
        if ("".equals(C3908dx.m3980c(this.f6012i))) {
            return;
        }
        File file = new File(C3908dx.m3980c(this.f6012i) + "offlinemapv4.png");
        if (!file.exists()) {
            strM3625c = C3854bv.m3615a(this.f6012i, "offlinemapv4.png");
        } else {
            strM3625c = C3854bv.m3625c(file);
        }
        if (strM3625c != null) {
            try {
                m3464h(strM3625c);
            } catch (JSONException e) {
                if (file.exists()) {
                    file.delete();
                }
                C3987gv.m4789b(e, "MapDownloadManager", "paseJson io");
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3464h(String str) throws JSONException {
        C3835bc c3835bc;
        List<OfflineMapProvince> listM3617a = C3854bv.m3617a(str, this.f6012i.getApplicationContext());
        if (listM3617a == null || listM3617a.size() == 0 || (c3835bc = this.f6009f) == null) {
            return;
        }
        c3835bc.m3506a(listM3617a);
    }

    /* JADX INFO: renamed from: i */
    public final void m3466i() {
        for (C3841bi c3841bi : this.f6016n.m3566a()) {
            if (c3841bi != null && c3841bi.m3548c() != null && c3841bi.m3552e().length() > 0) {
                int i = c3841bi.f6069l;
                if (i != 4 && i != 7 && i >= 0) {
                    c3841bi.f6069l = 3;
                }
                C3829ax c3829axM3465i = m3465i(c3841bi.m3548c());
                if (c3829axM3465i != null) {
                    String strM3550d = c3841bi.m3550d();
                    if (strM3550d != null && m3434b(f6005d, strM3550d)) {
                        c3829axM3465i.m3392a(7);
                    } else {
                        c3829axM3465i.m3392a(c3841bi.f6069l);
                        c3829axM3465i.setCompleteCode(c3841bi.m3554g());
                    }
                    if (c3841bi.m3550d().length() > 0) {
                        c3829axM3465i.setVersion(c3841bi.m3550d());
                    }
                    List<String> listM3570b = this.f6016n.m3570b(c3841bi.m3552e());
                    StringBuffer stringBuffer = new StringBuffer();
                    Iterator<String> it = listM3570b.iterator();
                    while (it.hasNext()) {
                        stringBuffer.append(it.next());
                        stringBuffer.append(";");
                    }
                    c3829axM3465i.m3397a(stringBuffer.toString());
                    C3835bc c3835bc = this.f6009f;
                    if (c3835bc != null) {
                        c3835bc.m3502a(c3829axM3465i);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3446b() {
        m3466i();
        a aVar = this.f6014l;
        if (aVar != null) {
            try {
                aVar.mo3470a();
            } catch (Throwable th) {
                C3987gv.m4789b(th, "OfflineDownloadManager", "verifyCallBack");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3445a(final String str) {
        try {
            if (str == null) {
                a aVar = this.f6014l;
                if (aVar != null) {
                    aVar.mo3472b(null);
                    return;
                }
                return;
            }
            if (this.f6017o == null) {
                this.f6017o = C3907dw.m3922a("AMapOfflineCheckUpdate");
            }
            this.f6017o.m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.ay.1
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    C3829ax c3829axM3465i = C3830ay.this.m3465i(str);
                    if (c3829axM3465i != null) {
                        try {
                            if (!c3829axM3465i.m3401c().equals(c3829axM3465i.f5984c) && !c3829axM3465i.m3401c().equals(c3829axM3465i.f5986e)) {
                                String pinyin = c3829axM3465i.getPinyin();
                                if (pinyin.length() > 0) {
                                    String strM3574d = C3830ay.this.f6016n.m3574d(pinyin);
                                    if (strM3574d == null) {
                                        strM3574d = c3829axM3465i.getVersion();
                                    }
                                    if (C3830ay.f6005d.length() > 0 && strM3574d != null && C3830ay.m3434b(C3830ay.f6005d, strM3574d)) {
                                        c3829axM3465i.m3408j();
                                    }
                                }
                            }
                            if (C3830ay.this.f6014l != null) {
                                synchronized (C3830ay.this) {
                                    try {
                                        C3830ay.this.f6014l.mo3472b(c3829axM3465i);
                                    } finally {
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            if (C3830ay.this.f6014l != null) {
                                synchronized (C3830ay.this) {
                                    try {
                                        C3830ay.this.f6014l.mo3472b(c3829axM3465i);
                                    } finally {
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        } catch (Throwable th) {
                            if (C3830ay.this.f6014l != null) {
                                synchronized (C3830ay.this) {
                                    try {
                                        C3830ay.this.f6014l.mo3472b(c3829axM3465i);
                                    } finally {
                                        throw th;
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                    C3830ay.this.m3468j();
                    C3831az c3831azM3629c = new C3833ba(C3830ay.this.f6012i, C3830ay.f6005d).m3629c();
                    if (C3830ay.this.f6014l != null) {
                        if (c3831azM3629c == null) {
                            if (C3830ay.this.f6014l != null) {
                                synchronized (C3830ay.this) {
                                    try {
                                        C3830ay.this.f6014l.mo3472b(c3829axM3465i);
                                    } finally {
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        if (c3831azM3629c.m3476a()) {
                            C3830ay.this.m3449c();
                        }
                    }
                    if (C3830ay.this.f6014l != null) {
                        synchronized (C3830ay.this) {
                            try {
                                C3830ay.this.f6014l.mo3472b(c3829axM3465i);
                            } finally {
                            }
                        }
                    }
                }
            });
        } catch (Throwable th) {
            C3987gv.m4789b(th, "OfflineDownloadManager", "checkUpdate");
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3468j() throws AMapException {
        if (!C3908dx.m3982d(this.f6012i)) {
            throw new AMapException(AMapException.ERROR_CONNECTION);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3449c() throws AMapException {
        if (this.f6009f == null) {
            return;
        }
        C3838bf c3838bf = new C3838bf(this.f6012i, "");
        c3838bf.m3527a(this.f6012i);
        List<OfflineMapProvince> listM3629c = c3838bf.m3629c();
        if (this.f6007c != null) {
            this.f6009f.m3506a(listM3629c);
        }
        List<C3829ax> list = this.f6007c;
        if (list != null) {
            synchronized (list) {
                try {
                    Iterator<OfflineMapProvince> it = this.f6009f.m3501a().iterator();
                    while (it.hasNext()) {
                        for (OfflineMapCity offlineMapCity : it.next().getCityList()) {
                            for (C3829ax c3829ax : this.f6007c) {
                                if (offlineMapCity.getPinyin().equals(c3829ax.getPinyin())) {
                                    String version = c3829ax.getVersion();
                                    if (c3829ax.getState() == 4 && f6005d.length() > 0 && m3434b(f6005d, version)) {
                                        c3829ax.m3408j();
                                        c3829ax.setUrl(offlineMapCity.getUrl());
                                        c3829ax.m3417s();
                                    } else {
                                        c3829ax.setCity(offlineMapCity.getCity());
                                        c3829ax.setUrl(offlineMapCity.getUrl());
                                        c3829ax.m3417s();
                                        c3829ax.setAdcode(offlineMapCity.getAdcode());
                                        c3829ax.setVersion(offlineMapCity.getVersion());
                                        c3829ax.setSize(offlineMapCity.getSize());
                                        c3829ax.setCode(offlineMapCity.getCode());
                                        c3829ax.setJianpin(offlineMapCity.getJianpin());
                                        c3829ax.setPinyin(offlineMapCity.getPinyin());
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3434b(String str, String str2) {
        for (int i = 0; i < str2.length(); i++) {
            try {
                if (str.charAt(i) > str2.charAt(i)) {
                    return true;
                }
                if (str.charAt(i) < str2.charAt(i)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3448b(String str) {
        return m3465i(str) != null;
    }

    /* JADX INFO: renamed from: c */
    public final void m3451c(String str) {
        C3829ax c3829axM3465i = m3465i(str);
        if (c3829axM3465i == null) {
            a aVar = this.f6014l;
            if (aVar != null) {
                try {
                    aVar.mo3473c(c3829axM3465i);
                    return;
                } catch (Throwable th) {
                    C3987gv.m4789b(th, "OfflineDownloadManager", EngineStorageAbility.API_REMOVE);
                    return;
                }
            }
            return;
        }
        m3453d(c3829axM3465i);
        m3443a(c3829axM3465i, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m3442a(C3829ax c3829ax) {
        m3443a(c3829ax, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m3443a(final C3829ax c3829ax, final boolean z) {
        if (this.f6010g == null) {
            this.f6010g = new C3837be(this.f6012i);
        }
        if (this.f6018p == null) {
            this.f6018p = C3907dw.m3922a("AMapOfflineRemove");
        }
        try {
            this.f6018p.m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.ay.2
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    try {
                        if (c3829ax.m3401c().equals(c3829ax.f5982a)) {
                            if (C3830ay.this.f6014l != null) {
                                C3830ay.this.f6014l.mo3473c(c3829ax);
                                return;
                            }
                            return;
                        }
                        if (c3829ax.getState() != 7 && c3829ax.getState() != -1) {
                            C3830ay.this.f6010g.m3525a(c3829ax);
                            if (C3830ay.this.f6014l != null) {
                                C3830ay.this.f6014l.mo3473c(c3829ax);
                                return;
                            }
                            return;
                        }
                        C3830ay.this.f6010g.m3525a(c3829ax);
                        if (!z || C3830ay.this.f6014l == null) {
                            return;
                        }
                        C3830ay.this.f6014l.mo3473c(c3829ax);
                    } catch (Throwable th) {
                        C3987gv.m4789b(th, "requestDelete", "removeExcecRunnable");
                    }
                }
            });
        } catch (Throwable th) {
            C3987gv.m4789b(th, "requestDelete", "removeExcecRunnable");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3447b(C3829ax c3829ax) {
        try {
            C3840bh c3840bh = this.f6015m;
            if (c3840bh != null) {
                c3840bh.m3533a(c3829ax, this.f6012i);
            }
        } catch (C3944ff e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3450c(C3829ax c3829ax) {
        C3835bc c3835bc = this.f6009f;
        if (c3835bc != null) {
            c3835bc.m3502a(c3829ax);
        }
        b bVar = this.f6008e;
        if (bVar != null) {
            Message messageObtainMessage = bVar.obtainMessage();
            messageObtainMessage.obj = c3829ax;
            this.f6008e.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3452d() {
        synchronized (this.f6007c) {
            try {
                for (C3829ax c3829ax : this.f6007c) {
                    if (c3829ax.m3401c().equals(c3829ax.f5984c) || c3829ax.m3401c().equals(c3829ax.f5983b)) {
                        m3453d(c3829ax);
                        c3829ax.m3405g();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3455e() {
        synchronized (this.f6007c) {
            try {
                Iterator<C3829ax> it = this.f6007c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C3829ax next = it.next();
                    if (next.m3401c().equals(next.f5984c)) {
                        next.m3405g();
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3454d(String str) {
        C3829ax c3829axM3465i = m3465i(str);
        if (c3829axM3465i != null) {
            c3829axM3465i.m3404f();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3458f() {
        C4047ja c4047ja = this.f6017o;
        if (c4047ja != null) {
            c4047ja.m5161e();
        }
        C4047ja c4047ja2 = this.f6019q;
        if (c4047ja2 != null) {
            c4047ja2.m5161e();
            this.f6019q = null;
        }
        C3834bb c3834bb = this.f6011h;
        if (c3834bb != null) {
            if (c3834bb.isAlive()) {
                this.f6011h.interrupt();
            }
            this.f6011h = null;
        }
        b bVar = this.f6008e;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
            this.f6008e = null;
        }
        C3840bh c3840bh = this.f6015m;
        if (c3840bh != null) {
            c3840bh.m3534b();
            this.f6015m = null;
        }
        C3835bc c3835bc = this.f6009f;
        if (c3835bc != null) {
            c3835bc.m3516g();
        }
        m3439k();
        this.f6013j = true;
        m3469l();
    }

    /* JADX INFO: renamed from: k */
    public static void m3439k() {
        f6006k = null;
        f6004b = true;
    }

    /* JADX INFO: renamed from: i */
    public final C3829ax m3465i(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        synchronized (this.f6007c) {
            try {
                for (C3829ax c3829ax : this.f6007c) {
                    if (!str.equals(c3829ax.getCity()) && !str.equals(c3829ax.getPinyin())) {
                    }
                    return c3829ax;
                }
                return null;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final C3829ax m3467j(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        synchronized (this.f6007c) {
            try {
                for (C3829ax c3829ax : this.f6007c) {
                    if (str.equals(c3829ax.getCode())) {
                        return c3829ax;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3457e(String str) throws AMapException {
        C3829ax c3829axM3465i = m3465i(str);
        if (str == null || str.length() <= 0 || c3829axM3465i == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        m3459f(c3829axM3465i);
    }

    /* JADX INFO: renamed from: f */
    public final void m3460f(String str) throws AMapException {
        C3829ax c3829axM3467j = m3467j(str);
        if (c3829axM3467j != null) {
            m3459f(c3829axM3467j);
            return;
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    /* JADX INFO: renamed from: f */
    public final void m3459f(final C3829ax c3829ax) throws AMapException {
        m3468j();
        if (c3829ax == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        if (this.f6019q == null) {
            this.f6019q = C3907dw.m3922a("AMapOfflineDownload");
        }
        try {
            this.f6019q.m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.ay.3
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    try {
                        if (C3830ay.this.f6013j) {
                            C3830ay.this.m3468j();
                            C3831az c3831azM3629c = new C3833ba(C3830ay.this.f6012i, C3830ay.f6005d).m3629c();
                            if (c3831azM3629c != null) {
                                C3830ay.m3438f(C3830ay.this);
                                if (c3831azM3629c.m3476a()) {
                                    C3830ay.this.m3449c();
                                }
                            }
                        }
                        c3829ax.setVersion(C3830ay.f6005d);
                        c3829ax.m3404f();
                    } catch (AMapException e) {
                        e.printStackTrace();
                    } catch (Throwable th) {
                        C3987gv.m4789b(th, "OfflineDownloadManager", "startDownloadRunnable");
                    }
                }
            });
        } catch (Throwable th) {
            C3987gv.m4789b(th, "startDownload", "downloadExcecRunnable");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3453d(C3829ax c3829ax) {
        C3840bh c3840bh = this.f6015m;
        if (c3840bh != null) {
            c3840bh.m3532a(c3829ax);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3456e(C3829ax c3829ax) {
        C3840bh c3840bh = this.f6015m;
        if (c3840bh != null) {
            c3840bh.m3535b(c3829ax);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3444a(a aVar) {
        this.f6014l = aVar;
    }

    /* JADX INFO: renamed from: l */
    public final void m3469l() {
        synchronized (this) {
            this.f6014l = null;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ay$b */
    /* JADX INFO: compiled from: OfflineDownloadManager.java */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                message.getData();
                Object obj = message.obj;
                if (obj instanceof C3829ax) {
                    C3829ax c3829ax = (C3829ax) obj;
                    c3829ax.getCity();
                    c3829ax.getcompleteCode();
                    c3829ax.getState();
                    if (C3830ay.this.f6014l != null) {
                        C3830ay.this.f6014l.mo3471a(c3829ax);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m3461g(String str) {
        C3829ax c3829axM3465i;
        if (str == null || (c3829axM3465i = m3465i(str)) == null) {
            return "";
        }
        return c3829axM3465i.getAdcode();
    }

    /* JADX INFO: renamed from: k */
    public static void m3440k(String str) {
        f6003a = str;
    }
}
