package p007cj.mobile.p010ad.supply;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.ImageView;
import androidx.core.content.FileProvider;
import com.bumptech.glide.Glide;
import com.byazt.p439il.AdBaseConstants;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class SupplyUtil {
    public static Map<String, Boolean> isDown = new HashMap();

    public static boolean canClick(int i) {
        return i >= 0 && i <= 3;
    }

    public static boolean checkAppInstalled(Context context, String str) {
        PackageInfo packageInfo;
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static void copy(Context context, String str) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, str));
    }

    public static void downloadFile(Context context, String str, String str2, final DownListener downListener) {
        String path = context.getExternalFilesDir(FileSchemeHandler.SCHEME).getPath();
        File file = new File(path);
        if (!file.exists()) {
            file.mkdir();
        }
        final File file2 = new File(path, str2 + ".apk");
        new OkHttpClient().newCall(new Request.Builder().url(str).addHeader("Connection", "close").build()).enqueue(new Callback() { // from class: cj.mobile.ad.supply.SupplyUtil.3
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                downListener.onError();
            }

            /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(2:6|7)(1:8))|9|(5:46|10|52|11|12)|(7:60|13|(1:15)(1:63)|50|32|45|33)|18|54|19|50|32|45|33|(1:(0))) */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v20 */
            /* JADX WARN: Type inference failed for: r0v21 */
            /* JADX WARN: Type inference failed for: r0v22 */
            /* JADX WARN: Type inference failed for: r0v3 */
            /* JADX WARN: Type inference failed for: r0v4, types: [java.io.FileOutputStream] */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r0v8 */
            /* JADX WARN: Type inference failed for: r0v9 */
            /* JADX WARN: Type inference failed for: r10v1 */
            /* JADX WARN: Type inference failed for: r10v2, types: [java.io.FileOutputStream] */
            /* JADX WARN: Type inference failed for: r10v4, types: [java.io.FileOutputStream, java.io.OutputStream] */
            @Override // okhttp3.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResponse(Call call, Response response) throws Throwable {
                InputStream inputStreamByteStream;
                ?? fileOutputStream;
                long jContentLength;
                long j;
                byte[] bArr = new byte[2048];
                if (file2.exists()) {
                    if (file2.length() == response.body().contentLength()) {
                        downListener.onSuccess();
                        return;
                    }
                    file2.delete();
                }
                ?? r0 = 0;
                r0 = 0;
                r0 = 0;
                r0 = 0;
                try {
                    try {
                        inputStreamByteStream = response.body().byteStream();
                        try {
                            jContentLength = response.body().contentLength();
                            fileOutputStream = new FileOutputStream(file2);
                            j = 0;
                        } catch (Exception unused) {
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception unused2) {
                    inputStreamByteStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamByteStream = null;
                }
                try {
                    while (true) {
                        try {
                            r0 = inputStreamByteStream.read(bArr);
                            if (r0 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, r0);
                            j += (long) r0;
                            downListener.onProgress((int) (((j * 1.0f) / jContentLength) * 100.0f));
                        } catch (Exception unused3) {
                            r0 = fileOutputStream;
                            downListener.onError();
                            if (inputStreamByteStream != null) {
                                try {
                                    inputStreamByteStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            if (r0 != 0) {
                                fileOutputStream = r0;
                            }
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            r0 = fileOutputStream;
                            if (inputStreamByteStream != null) {
                                try {
                                    inputStreamByteStream.close();
                                } catch (Exception unused5) {
                                }
                            }
                            if (r0 == 0) {
                                throw th;
                            }
                            try {
                                r0.close();
                                throw th;
                            } catch (Exception unused6) {
                                throw th;
                            }
                        }
                        fileOutputStream.close();
                        return;
                    }
                    fileOutputStream.close();
                    return;
                } catch (Exception unused7) {
                    return;
                }
                fileOutputStream.flush();
                downListener.onSuccess();
                inputStreamByteStream.close();
            }
        });
    }

    public static long getFileLenght(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        httpURLConnection.setRequestProperty("Referer", str);
        httpURLConnection.setRequestProperty("Charset", "UTF-8");
        httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
        httpURLConnection.connect();
        if (httpURLConnection.getResponseCode() == 200) {
            return httpURLConnection.getContentLength();
        }
        return 0L;
    }

    public static void installAPK(Context context, String str) {
        File file = new File(context.getExternalFilesDir(FileSchemeHandler.SCHEME), str + ".apk");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.addFlags(1);
        intent.setDataAndType(FileProvider.getUriForFile(context, context.getPackageName() + ".cjAdFileProvider", file), AdBaseConstants.MIME_APK);
        context.startActivity(intent);
    }

    public static boolean isDownFinish(Context context, String str, String str2) {
        File file = new File(context.getExternalFilesDir(FileSchemeHandler.SCHEME).getPath(), str + ".apk");
        if (file.exists()) {
            try {
                if (file.length() == getFileLenght(str2)) {
                    return true;
                }
                file.delete();
                return false;
            } catch (IOException e) {
                file.delete();
                e.printStackTrace();
            }
        }
        return false;
    }

    public static void openClick(final Context context, final Bean bean) {
        if (bean != null) {
            if (bean.getTp() == 0) {
                Intent intent = new Intent(context, (Class<?>) WebActivity.class);
                intent.putExtra("url", bean.getT_url());
                context.startActivity(intent);
                return;
            }
            if (bean.getTp() == 1) {
                if (checkAppInstalled(context, bean.getAp())) {
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setData(Uri.parse(bean.getT_url()));
                    context.startActivity(intent2);
                    return;
                } else {
                    if (isDown.get(bean.getD_url()) == null || isDown.get(bean.getD_url()).booleanValue()) {
                        return;
                    }
                    isDown.put(bean.getD_url(), Boolean.TRUE);
                    downloadFile(context, bean.getD_url(), bean.getTitle(), new DownListener() { // from class: cj.mobile.ad.supply.SupplyUtil.1
                        @Override // p007cj.mobile.p010ad.supply.DownListener
                        public void onError() {
                            LogUtils.logV("down-" + bean.getTitle(), "下载失败");
                        }

                        @Override // p007cj.mobile.p010ad.supply.DownListener
                        public void onProgress(int i) {
                        }

                        @Override // p007cj.mobile.p010ad.supply.DownListener
                        public void onSuccess() {
                            SupplyUtil.installAPK(context, bean.getTitle());
                        }
                    });
                    return;
                }
            }
            if (bean.getTp() == 2) {
                if (checkAppInstalled(context, bean.getAp())) {
                    copy(context, bean.getT_url());
                    context.startActivity(context.getPackageManager().getLaunchIntentForPackage(bean.getAp()));
                } else {
                    if (isDown.get(bean.getD_url()) == null || isDown.get(bean.getD_url()).booleanValue()) {
                        return;
                    }
                    isDown.put(bean.getD_url(), Boolean.TRUE);
                    downloadFile(context, bean.getD_url(), bean.getTitle(), new DownListener() { // from class: cj.mobile.ad.supply.SupplyUtil.2
                        @Override // p007cj.mobile.p010ad.supply.DownListener
                        public void onError() {
                            LogUtils.logV("down-" + bean.getTitle(), "下载失败");
                        }

                        @Override // p007cj.mobile.p010ad.supply.DownListener
                        public void onProgress(int i) {
                        }

                        @Override // p007cj.mobile.p010ad.supply.DownListener
                        public void onSuccess() {
                            SupplyUtil.installAPK(context, bean.getTitle());
                        }
                    });
                }
            }
        }
    }

    public static void setImage(Context context, ImageView imageView, String str) {
        Glide.with(context).load(str).into(imageView);
    }
}
