package io.unicorn.plugin.network;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import io.unicorn.Log;
import io.unicorn.plugin.network.ExternalAdapterNetworkProvider;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultNetworkProvider implements ExternalAdapterNetworkProvider {
    private static final String TAG = "DefaultNetworkProvider";
    private volatile ExecutorService mExecutorService;

    public static class NamedThreadFactory implements ThreadFactory {
        private final ThreadFactory defaultThreadFactory = Executors.defaultThreadFactory();
        private int threadNumber = 0;
        private final String threadPrefix;

        public NamedThreadFactory(String str) {
            this.threadPrefix = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.defaultThreadFactory.newThread(runnable);
            StringBuilder sb = new StringBuilder();
            sb.append(this.threadPrefix);
            sb.append("-");
            int i = this.threadNumber + 1;
            this.threadNumber = i;
            sb.append(i);
            threadNewThread.setName(sb.toString());
            return threadNewThread;
        }
    }

    @Override // io.unicorn.plugin.network.ExternalAdapterNetworkProvider
    public void sendRequest(final ExternalAdapterNetworkProvider.Request request, final ExternalAdapterNetworkProvider.RequestListener requestListener) {
        execute(new Runnable() { // from class: io.unicorn.plugin.network.DefaultNetworkProvider.1
            /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                ExternalAdapterNetworkProvider.RequestListener requestListener2;
                byte[] inputStreamAsBytes = null;
                try {
                    HttpURLConnection httpURLConnectionOpenConnection = DefaultNetworkProvider.this.openConnection(request);
                    int responseCode = httpURLConnectionOpenConnection.getResponseCode();
                    if (responseCode >= 200 && responseCode <= 299) {
                        inputStreamAsBytes = DefaultNetworkProvider.this.readInputStreamAsBytes(httpURLConnectionOpenConnection.getInputStream());
                    } else {
                        Log.m86427e(DefaultNetworkProvider.TAG, DefaultNetworkProvider.this.readInputStream(httpURLConnectionOpenConnection.getErrorStream()));
                    }
                    ExternalAdapterNetworkProvider.RequestListener requestListener3 = requestListener;
                    if (requestListener3 != null) {
                        requestListener3.onRequestFinish(responseCode, inputStreamAsBytes);
                    }
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    requestListener2 = requestListener;
                    if (requestListener2 == null) {
                        requestListener2.onRequestFinish(-1, inputStreamAsBytes);
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    e.printStackTrace();
                    requestListener2 = requestListener;
                    if (requestListener2 == null) {
                    }
                }
            }
        });
    }

    private void execute(Runnable runnable) {
        if (this.mExecutorService == null) {
            synchronized (DefaultNetworkProvider.class) {
                try {
                    if (this.mExecutorService == null) {
                        this.mExecutorService = new ThreadPoolExecutor(3, 3, C3774b.f5560a, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("unicorn_network"));
                        ((ThreadPoolExecutor) this.mExecutorService).allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        this.mExecutorService.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HttpURLConnection openConnection(ExternalAdapterNetworkProvider.Request request) throws IOException {
        HttpURLConnection httpURLConnectionCreateConnection = createConnection(new URL(request.url));
        httpURLConnectionCreateConnection.setConnectTimeout(request.timeout);
        httpURLConnectionCreateConnection.setReadTimeout(request.timeout);
        httpURLConnectionCreateConnection.setUseCaches(false);
        httpURLConnectionCreateConnection.setDoInput(true);
        Map<String, String> map = request.params;
        if (map != null) {
            for (String str : map.keySet()) {
                httpURLConnectionCreateConnection.addRequestProperty(str, request.params.get(str));
            }
        }
        if ("POST".equals(request.method) || "PUT".equals(request.method) || "PATCH".equals(request.method)) {
            httpURLConnectionCreateConnection.setRequestMethod(request.method);
            if (request.body != null) {
                httpURLConnectionCreateConnection.setDoOutput(true);
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionCreateConnection.getOutputStream());
                dataOutputStream.write(request.body.getBytes());
                dataOutputStream.close();
            }
        } else if (!TextUtils.isEmpty(request.method)) {
            httpURLConnectionCreateConnection.setRequestMethod(request.method);
        } else {
            httpURLConnectionCreateConnection.setRequestMethod("GET");
        }
        return httpURLConnectionCreateConnection;
    }

    public HttpURLConnection createConnection(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] readInputStreamAsBytes(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int i = inputStream.read(bArr, 0, 2048);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String readInputStream(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        char[] cArr = new char[2048];
        while (true) {
            int i = bufferedReader.read(cArr);
            if (i != -1) {
                sb.append(cArr, 0, i);
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }
}
