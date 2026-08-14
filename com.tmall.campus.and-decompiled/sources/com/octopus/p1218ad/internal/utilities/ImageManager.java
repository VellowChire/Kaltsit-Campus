package com.octopus.p1218ad.internal.utilities;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.collection.LruCache;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.p1260c.C17240h;
import com.octopus.p1218ad.p1232d.p1256b.C17174c;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.utils.ThreadUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes6.dex */
public class ImageManager {
    private static volatile ImageManager instance;
    private static SoftReference<Context> mContext;
    private final ExecutorService executorService = Executors.newFixedThreadPool(4);
    private final LruCache<String, Bitmap> imageCache = new LruCache<>(4194304);
    private final Handler handler = new Handler(Looper.getMainLooper());

    public interface BitmapLoadedListener {
        void onBitmapLoadFailed();

        void onBitmapLoaded(Bitmap bitmap);
    }

    private static ImageManager getInstance() {
        if (instance == null) {
            synchronized (ImageManager.class) {
                try {
                    if (instance == null) {
                        instance = new ImageManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public static ImageManager with(Context context) {
        if (C17306q.m75560a().f64262t != null) {
            mContext = new SoftReference<>(C17306q.m75560a().f64262t);
        } else {
            mContext = new SoftReference<>(context);
        }
        return getInstance();
    }

    public RequestCreatorRunnble load(String str) {
        return new RequestCreatorRunnble(str);
    }

    public class RequestCreatorRunnble implements Runnable {
        HttpURLConnection conn;
        int errorResId;
        int holderResId;
        ImageView imageView;

        /* JADX INFO: renamed from: is */
        InputStream f64295is;

        /* JADX INFO: renamed from: os */
        FileOutputStream f64296os;
        String url;

        public RequestCreatorRunnble(String str) {
            this.url = str;
        }

        public RequestCreatorRunnble placeholder(int i) {
            this.holderResId = i;
            return this;
        }

        public RequestCreatorRunnble error(int i) {
            this.errorResId = i;
            return this;
        }

        public void into(ImageView imageView) {
            this.imageView = imageView;
            if (TextUtils.isEmpty(this.url)) {
                return;
            }
            Bitmap bitmap = (Bitmap) ImageManager.this.imageCache.get(this.url);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                return;
            }
            Bitmap bitmapFile = getBitmapFile();
            if (bitmapFile == null) {
                ImageManager.this.executorService.submit(this);
            } else {
                imageView.setImageBitmap(bitmapFile);
                ImageManager.this.imageCache.put(this.url, bitmapFile);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.url).openConnection();
                        this.conn = httpURLConnection;
                        httpURLConnection.setRequestMethod("GET");
                        this.conn.setConnectTimeout(2000);
                        if (this.conn.getResponseCode() == 200) {
                            InputStream inputStream = this.conn.getInputStream();
                            this.f64295is = inputStream;
                            final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                            ImageManager.this.handler.post(new Runnable() { // from class: com.octopus.ad.internal.utilities.ImageManager.RequestCreatorRunnble.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ImageView imageView = RequestCreatorRunnble.this.imageView;
                                    if (imageView != null) {
                                        imageView.setImageBitmap(bitmapDecodeStream);
                                    }
                                }
                            });
                            ImageManager.this.imageCache.put(this.url, bitmapDecodeStream);
                            if (ImageManager.mContext != null && ImageManager.mContext.get() != null) {
                                FileOutputStream fileOutputStream = new FileOutputStream(new File(C17174c.m74446c((Context) ImageManager.mContext.get()), C17240h.m75106a(this.url)));
                                this.f64296os = fileOutputStream;
                                bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            }
                        } else {
                            showError();
                        }
                        InputStream inputStream2 = this.f64295is;
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        FileOutputStream fileOutputStream2 = this.f64296os;
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        HttpURLConnection httpURLConnection2 = this.conn;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                        showError();
                        InputStream inputStream3 = this.f64295is;
                        if (inputStream3 != null) {
                            inputStream3.close();
                        }
                        FileOutputStream fileOutputStream3 = this.f64296os;
                        if (fileOutputStream3 != null) {
                            fileOutputStream3.close();
                        }
                        HttpURLConnection httpURLConnection3 = this.conn;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                        }
                    }
                } catch (Throwable th) {
                    try {
                        InputStream inputStream4 = this.f64295is;
                        if (inputStream4 != null) {
                            inputStream4.close();
                        }
                        FileOutputStream fileOutputStream4 = this.f64296os;
                        if (fileOutputStream4 != null) {
                            fileOutputStream4.close();
                        }
                        HttpURLConnection httpURLConnection4 = this.conn;
                        if (httpURLConnection4 != null) {
                            httpURLConnection4.disconnect();
                        }
                    } catch (Exception e2) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e2);
                    }
                    throw th;
                }
            } catch (Exception e3) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e3);
            }
        }

        private Bitmap getBitmapFile() {
            if (ImageManager.mContext != null && ImageManager.mContext.get() != null) {
                File file = new File(C17174c.m74446c((Context) ImageManager.mContext.get()), C17240h.m75106a(this.url));
                if (file.exists() && file.length() > 0) {
                    return BitmapFactory.decodeFile(file.getAbsolutePath());
                }
            }
            return null;
        }

        public String getImagePath() {
            if (ImageManager.mContext == null || ImageManager.mContext.get() == null || TextUtils.isEmpty(this.url)) {
                return "";
            }
            File file = new File(C17174c.m74446c((Context) ImageManager.mContext.get()), C17240h.m75106a(this.url));
            if (!file.exists() || file.length() <= 0) {
                ImageManager.this.executorService.submit(this);
                return this.url;
            }
            return "file://" + file.getAbsolutePath();
        }

        private void showError() {
            ImageManager.this.handler.post(new Runnable() { // from class: com.octopus.ad.internal.utilities.ImageManager.RequestCreatorRunnble.2
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    public void getBitmap(String str, BitmapLoadedListener bitmapLoadedListener) {
        SoftReference<Context> softReference = mContext;
        if (softReference == null || softReference.get() == null || TextUtils.isEmpty(str)) {
            return;
        }
        ThreadUtils.runOnThreadPool(new RunnableC173111(str, bitmapLoadedListener));
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.utilities.ImageManager$1 */
    public class RunnableC173111 implements Runnable {
        final /* synthetic */ String val$imgUrl;
        final /* synthetic */ BitmapLoadedListener val$listener;

        public RunnableC173111(String str, BitmapLoadedListener bitmapLoadedListener) {
            this.val$imgUrl = str;
            this.val$listener = bitmapLoadedListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap = (Bitmap) ImageManager.this.imageCache.get(this.val$imgUrl);
            if (bitmap != null) {
                this.val$listener.onBitmapLoaded(bitmap);
                return;
            }
            File file = new File(C17174c.m74446c((Context) ImageManager.mContext.get()), C17240h.m75106a(this.val$imgUrl));
            Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
            if (bitmapDecodeFile != null) {
                ImageManager.this.imageCache.put(this.val$imgUrl, bitmapDecodeFile);
                this.val$listener.onBitmapLoaded(bitmapDecodeFile);
            } else {
                ImageManager.this.executorService.submit(new Runnable() { // from class: com.octopus.ad.internal.utilities.ImageManager.1.1
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        FileOutputStream fileOutputStream;
                        Throwable th;
                        InputStream inputStream;
                        HttpURLConnection httpURLConnection;
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                try {
                                    httpURLConnection = (HttpURLConnection) new URL(RunnableC173111.this.val$imgUrl).openConnection();
                                    try {
                                        httpURLConnection.setRequestMethod("GET");
                                        httpURLConnection.setConnectTimeout(2000);
                                        if (httpURLConnection.getResponseCode() == 200) {
                                            inputStream = httpURLConnection.getInputStream();
                                            try {
                                                final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                                                ImageManager.this.handler.post(new Runnable() { // from class: com.octopus.ad.internal.utilities.ImageManager.1.1.1
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        RunnableC173111.this.val$listener.onBitmapLoaded(bitmapDecodeStream);
                                                    }
                                                });
                                                ImageManager.this.imageCache.put(RunnableC173111.this.val$imgUrl, bitmapDecodeStream);
                                                if (ImageManager.mContext != null && ImageManager.mContext.get() != null) {
                                                    fileOutputStream = new FileOutputStream(new File(C17174c.m74446c((Context) ImageManager.mContext.get()), C17240h.m75106a(RunnableC173111.this.val$imgUrl)));
                                                    try {
                                                        bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                                        fileOutputStream2 = fileOutputStream;
                                                    } catch (Exception unused) {
                                                        fileOutputStream2 = fileOutputStream;
                                                        ImageManager.this.handler.post(new Runnable() { // from class: com.octopus.ad.internal.utilities.ImageManager.1.1.2
                                                            @Override // java.lang.Runnable
                                                            public void run() {
                                                                RunnableC173111.this.val$listener.onBitmapLoadFailed();
                                                            }
                                                        });
                                                        if (fileOutputStream2 != null) {
                                                            fileOutputStream2.close();
                                                        }
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                        if (httpURLConnection != null) {
                                                            httpURLConnection.disconnect();
                                                            return;
                                                        }
                                                        return;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        if (fileOutputStream != null) {
                                                            try {
                                                                fileOutputStream.close();
                                                            } catch (Exception e) {
                                                                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                                                                throw th;
                                                            }
                                                        }
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                        if (httpURLConnection != null) {
                                                            httpURLConnection.disconnect();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            } catch (Exception unused2) {
                                            }
                                        } else {
                                            inputStream = null;
                                        }
                                        if (fileOutputStream2 != null) {
                                            fileOutputStream2.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        httpURLConnection.disconnect();
                                    } catch (Exception unused3) {
                                        inputStream = null;
                                    } catch (Throwable th3) {
                                        fileOutputStream = null;
                                        th = th3;
                                        inputStream = null;
                                    }
                                } catch (Exception e2) {
                                    C17177f.m74450a("OctopusAd", "An Exception Caught", e2);
                                }
                            } catch (Exception unused4) {
                                httpURLConnection = null;
                                inputStream = null;
                            } catch (Throwable th4) {
                                inputStream = null;
                                fileOutputStream = null;
                                th = th4;
                                httpURLConnection = null;
                            }
                        } catch (Throwable th5) {
                            fileOutputStream = fileOutputStream2;
                            th = th5;
                        }
                    }
                });
            }
        }
    }
}
