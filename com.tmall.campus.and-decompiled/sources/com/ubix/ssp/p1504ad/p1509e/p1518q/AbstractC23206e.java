package com.ubix.ssp.p1504ad.p1509e.p1518q;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LruCache;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1518q.p1519g.C23208a;
import com.ubix.ssp.p1504ad.p1509e.p1518q.p1519g.C23209b;
import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.e */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC23206e {

    /* JADX INFO: renamed from: a */
    protected static LruCache<String, Bitmap> f72368a;

    /* JADX INFO: renamed from: b */
    protected static LruCache<String, byte[]> f72369b;

    /* JADX INFO: renamed from: c */
    protected static Map<String, Long> f72370c;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.e$a */
    public static class a extends Handler {

        /* JADX INFO: renamed from: a */
        private b f72371a;

        public a(b bVar) {
            super(Looper.getMainLooper());
            this.f72371a = bVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Bundle data = message.getData();
            int i = message.what;
            if (i == 1) {
                removeMessages(2);
                b bVar = this.f72371a;
                if (bVar != null) {
                    bVar.mo78766a((AbstractC23206e) message.obj, data.getString("url"), data.getString(FileProvider.ATTR_PATH), false);
                    return;
                }
                return;
            }
            if (i != 2) {
                return;
            }
            removeMessages(2);
            b bVar2 = this.f72371a;
            if (bVar2 != null) {
                bVar2.mo78767a((AdError) data.getSerializable("error"));
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.e$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z);

        /* JADX INFO: renamed from: a */
        void mo78767a(AdError adError);
    }

    public AbstractC23206e() {
        m79416d();
        m79419a(C23158b.f71780B, C23158b.f71781C);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC23202a m79414b() {
        return new C23208a();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC23207f m79415c() {
        return new C23209b();
    }

    /* JADX INFO: renamed from: d */
    private void m79416d() {
        if (f72368a == null) {
            f72368a = new LruCache<>(C23158b.f71780B);
        }
        if (f72369b == null) {
            f72369b = new LruCache<>(C23158b.f71781C);
        }
        if (f72370c == null) {
            f72370c = new HashMap();
        }
    }

    /* JADX INFO: renamed from: a */
    public Message m79417a(AdError adError) {
        Message message = new Message();
        message.what = 2;
        Bundle bundle = new Bundle();
        bundle.putSerializable("error", adError);
        message.setData(bundle);
        return message;
    }

    /* JADX INFO: renamed from: a */
    public Message m79418a(String str, String str2) {
        Message message = new Message();
        message.what = 1;
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putString(FileProvider.ATTR_PATH, str2);
        message.setData(bundle);
        message.obj = this;
        return message;
    }

    /* JADX INFO: renamed from: a */
    public void m79419a(int i, int i2) {
        LruCache<String, Bitmap> lruCache = f72368a;
        if (lruCache != null && lruCache.maxSize() != i) {
            f72368a.resize(i);
        }
        LruCache<String, byte[]> lruCache2 = f72369b;
        if (lruCache2 == null || lruCache2.maxSize() == i2) {
            return;
        }
        f72369b.resize(i2);
    }

    /* JADX INFO: renamed from: b */
    public Bitmap mo79401b(String str) {
        return null;
    }
}
