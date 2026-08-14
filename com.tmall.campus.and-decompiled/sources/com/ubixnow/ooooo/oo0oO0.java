package com.ubixnow.ooooo;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.LruCache;
import com.ubixnow.utils.BaseUtils;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: ImageLoader.java */
/* JADX INFO: loaded from: classes8.dex */
public class oo0oO0 {
    private static oo0oO0 OooO00o;
    private static LruCache<String, Bitmap> OooO0O0;
    private static LruCache<String, byte[]> OooO0OO;
    private static Map<String, Long> OooO0Oo;
    private oo0ooO OooO0o;
    private HashSet<String> OooO0o0;
    private HashMap<String, OooO0o> OooO0oO = new HashMap<>();
    private boolean OooO0oo = false;
    private int OooO = 10000;
    private Timer OooOO0 = null;
    private TimerTask OooOO0O = null;

    /* JADX INFO: compiled from: ImageLoader.java */
    public class OooO0OO extends TimerTask {
        public final /* synthetic */ OooO0o OooO00o;

        public OooO0OO(OooO0o oooO0o) {
            this.OooO00o = oooO0o;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (!oo0oO0.this.OooO0oo && this.OooO00o != null) {
                    oo0oO0.this.OooO0oo = true;
                    this.OooO00o.OooO00o(null, null, null, null);
                }
                oo0oO0.this.OooO00o();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    public interface OooO0o {
        void OooO00o(Bitmap bitmap, byte[] bArr, String str, String str2);
    }

    private oo0oO0(Context context) {
        OooO0O0(context);
    }

    private void OooO0O0(Context context) {
        String str;
        try {
            if (BaseUtils.getExternalDir() == null) {
                str = BaseUtils.getCacheDir().getPath() + File.separator + "imageCache";
            } else {
                str = BaseUtils.getExternalDir().getPath() + File.separator + "imageCache";
            }
            this.OooO0o0 = new HashSet<>();
            if (OooO0O0 == null) {
                OooO0O0 = new LruCache<>(((int) Runtime.getRuntime().maxMemory()) / 10);
            }
            if (OooO0Oo == null) {
                OooO0Oo = new HashMap();
            }
            if (OooO0OO == null) {
                OooO0OO = new LruCache<>(((int) Runtime.getRuntime().maxMemory()) / 10);
            }
            this.OooO0o = new oo0ooO(OooO0O0, OooO0OO);
            OooO0O0(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static oo0oO0 OooO00o(Context context) {
        if (OooO00o == null) {
            synchronized (oo0oO0.class) {
                try {
                    if (OooO00o == null) {
                        OooO00o = new oo0oO0(context);
                    }
                } finally {
                }
            }
        }
        return OooO00o;
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    public class OooO0O0 extends AsyncTask<String, Void, byte[]> {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ OooO0o OooO0O0;

        public OooO0O0(String str, OooO0o oooO0o) {
            this.OooO00o = str;
            this.OooO0O0 = oooO0o;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public byte[] doInBackground(String... strArr) {
            byte[] bArrOooO0OO = oo0oO0.this.OooO0o.OooO0OO(this.OooO00o);
            if (bArrOooO0OO == null) {
                oO00o00O.OooO0O0("------downloadImageBytes", "doInBackground 下载图片");
                return oo0oO0.this.OooO0o.OooO0O0(strArr[0], false);
            }
            if (this.OooO0O0 == null) {
                return bArrOooO0OO;
            }
            oo0oO0.this.OooO0o0.remove(this.OooO00o);
            return bArrOooO0OO;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(byte[] bArr) {
            super.onPostExecute(bArr);
            try {
                oo0oO0.this.OooO0o0.remove(this.OooO00o);
                if (oo0oO0.this.OooO0oO.get(this.OooO00o) == null || oo0oO0.this.OooO0oo) {
                    return;
                }
                oo0oO0.this.OooO0oo = true;
                ((OooO0o) oo0oO0.this.OooO0oO.get(this.OooO00o)).OooO00o(null, bArr, this.OooO00o, oo0oO0.this.OooO0o.OooO00o() + "/" + o0OO000o.OooO0Oo(this.OooO00o));
                oo0oO0.this.OooO00o();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    public class OooO00o extends AsyncTask<String, Void, Bitmap> {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ OooO0o OooO0O0;

        public OooO00o(String str, OooO0o oooO0o) {
            this.OooO00o = str;
            this.OooO0O0 = oooO0o;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(String... strArr) {
            Bitmap bitmapOooO0O0 = oo0oO0.this.OooO0o.OooO0O0(this.OooO00o);
            if (bitmapOooO0O0 == null) {
                oo0oO0.this.OooO0o0.add(this.OooO00o);
                return oo0oO0.this.OooO0o.OooO00o(strArr[0], false);
            }
            if (this.OooO0O0 == null) {
                return bitmapOooO0O0;
            }
            oo0oO0.this.OooO0o0.remove(this.OooO00o);
            return bitmapOooO0O0;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            oo0oO0.this.OooO0oo = true;
            oo0oO0.this.OooO00o();
            OooO0o oooO0o = this.OooO0O0;
            if (oooO0o != null) {
                this.OooO0O0.OooO00o(bitmap, null, this.OooO00o, oo0oO0.this.OooO0o.OooO00o() + "/" + o0OO000o.OooO0Oo(this.OooO00o));
            } else {
                oooO0o.OooO00o(null, null, this.OooO00o, null);
            }
            oo0oO0.this.OooO0o0.remove(this.OooO00o);
        }
    }

    public void OooO00o(String str, int i, OooO0o oooO0o) {
        if (TextUtils.isEmpty(str)) {
            if (oooO0o != null) {
                oooO0o.OooO00o(null, null, str, null);
            }
        } else {
            this.OooO0oo = false;
            OooO00o(oooO0o, i);
            new OooO00o(str, oooO0o).executeOnExecutor(Executors.newCachedThreadPool(), str);
        }
    }

    public void OooO0O0(String str) {
        this.OooO0o.OooO0o0(str);
    }

    public synchronized void OooO0O0(String str, int i, OooO0o oooO0o) {
        try {
            this.OooO0oo = false;
            if (oooO0o != null) {
                this.OooO0oO.put(str, oooO0o);
            }
            HashSet<String> hashSet = this.OooO0o0;
            if ((hashSet != null && hashSet.contains(str)) || TextUtils.isEmpty(str)) {
                if (oooO0o != null && TextUtils.isEmpty(str)) {
                    oooO0o.OooO00o(null, null, str, null);
                }
            } else {
                HashSet<String> hashSet2 = this.OooO0o0;
                if (hashSet2 != null && !hashSet2.contains(str)) {
                    this.OooO0o0.add(str);
                }
                OooO00o(oooO0o, i);
                new OooO0O0(str, oooO0o).executeOnExecutor(Executors.newCachedThreadPool(), str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void OooO00o() {
        try {
            Timer timer = this.OooOO0;
            if (timer != null) {
                timer.cancel();
                this.OooOO0 = null;
            }
            TimerTask timerTask = this.OooOO0O;
            if (timerTask != null) {
                timerTask.cancel();
                this.OooOO0O = null;
            }
        } catch (Exception unused) {
        }
    }

    private void OooO00o(OooO0o oooO0o, int i) {
        try {
            this.OooO = i * 1000;
            this.OooOO0 = new Timer();
            OooO0OO oooO0OO = new OooO0OO(oooO0o);
            this.OooOO0O = oooO0OO;
            this.OooOO0.schedule(oooO0OO, this.OooO);
        } catch (Exception unused) {
        }
    }

    public Bitmap OooO00o(String str) {
        return this.OooO0o.OooO0O0(str);
    }

    public void OooO00o(String str, Bitmap bitmap) throws Throwable {
        this.OooO0o.OooO00o(str, bitmap);
    }
}
