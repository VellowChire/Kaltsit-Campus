package com.octopus.p1218ad.internal.p1260c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.j */
/* JADX INFO: compiled from: ImageService.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17242j {

    /* JADX INFO: renamed from: a */
    HashMap<b, String> f63770a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    c f63771b;

    /* JADX INFO: renamed from: com.octopus.ad.internal.c.j$b */
    /* JADX INFO: compiled from: ImageService.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo74775a();

        /* JADX INFO: renamed from: a */
        void mo74776a(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.c.j$c */
    /* JADX INFO: compiled from: ImageService.java */
    public interface c {
        /* JADX INFO: renamed from: e */
        void mo74774e();
    }

    /* JADX INFO: renamed from: a */
    public void m75111a(b bVar, String str) {
        if (C17248p.m75148a(str) || bVar == null) {
            return;
        }
        this.f63770a.put(bVar, str);
    }

    /* JADX INFO: renamed from: a */
    public void m75112a(c cVar) {
        this.f63771b = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m75110a(b bVar) {
        HashMap<b, String> map = this.f63770a;
        if (map == null || !map.containsKey(bVar)) {
            return;
        }
        this.f63770a.remove(bVar);
        if (this.f63770a.size() == 0) {
            this.f63771b.mo74774e();
            C17238f.m75098b(C17238f.f63732a, "Images downloading finished.");
            m75108b();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m75108b() {
        this.f63770a = null;
        this.f63771b = null;
    }

    /* JADX INFO: renamed from: a */
    public void m75109a() {
        if (this.f63771b == null) {
            m75108b();
            return;
        }
        HashMap<b, String> map = this.f63770a;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<b, String> entry : this.f63770a.entrySet()) {
                a aVar = new a(entry.getKey(), entry.getValue(), this);
                C17238f.m75098b(C17238f.f63732a, "Downloading image failFrom url: " + ((Object) entry.getValue()));
                aVar.execute(new Void[0]);
            }
            return;
        }
        this.f63771b.mo74774e();
        m75108b();
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.c.j$a */
    /* JADX INFO: compiled from: ImageService.java */
    public class a extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a */
        WeakReference<C17242j> f63772a;

        /* JADX INFO: renamed from: b */
        WeakReference<b> f63773b;

        /* JADX INFO: renamed from: c */
        String f63774c;

        public a(b bVar, String str, C17242j c17242j) {
            this.f63772a = new WeakReference<>(c17242j);
            this.f63773b = new WeakReference<>(bVar);
            this.f63774c = str;
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            super.onCancelled();
            this.f63773b.clear();
            this.f63772a.clear();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            if (isCancelled()) {
                return null;
            }
            try {
                URLConnection uRLConnectionOpenConnection = new URL(this.f63774c).openConnection();
                uRLConnectionOpenConnection.setReadTimeout(10000);
                InputStream inputStream = (InputStream) uRLConnectionOpenConnection.getContent();
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                inputStream.close();
                return bitmapDecodeStream;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            b bVar = this.f63773b.get();
            C17242j c17242j = this.f63772a.get();
            if (bVar != null) {
                if (bitmap == null) {
                    bVar.mo74775a();
                } else {
                    bVar.mo74776a(bitmap);
                }
            }
            if (c17242j != null) {
                c17242j.m75110a(bVar);
            }
        }
    }
}
