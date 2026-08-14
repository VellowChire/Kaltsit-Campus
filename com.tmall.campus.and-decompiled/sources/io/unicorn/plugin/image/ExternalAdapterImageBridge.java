package io.unicorn.plugin.image;

import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.anythink.core.api.ATAdConst;
import com.taobao.android.weex_framework.util.MUSLog;
import io.unicorn.plugin.image.ExternalAdapterImageProvider;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class ExternalAdapterImageBridge {
    private static Map<String, Task> allTasks = new ConcurrentHashMap();

    private static native void asyncRequest(long j);

    private static native void notifyExternalImageFinish(String str, long j, ExternalAdapterImageProvider.Image image, Bitmap[] bitmapArr, int i, int i2, double d, boolean z, boolean z2, boolean z3, int i3);

    public static class Response implements ExternalAdapterImageProvider.Response {
        long engineId;

        /* JADX INFO: renamed from: id */
        final String f78239id;

        public Response(String str, long j) {
            this.f78239id = str;
            this.engineId = j;
        }

        @Override // io.unicorn.plugin.image.ExternalAdapterImageProvider.Response
        public void finish(ExternalAdapterImageProvider.Image image) {
            ExternalAdapterImageBridge.finish(this.f78239id, this.engineId, image);
        }
    }

    public static class Task {
        final ExternalAdapterImageProvider.Request request;
        final Response response;

        public Task(ExternalAdapterImageProvider.Request request, Response response) {
            this.request = request;
            this.response = response;
        }
    }

    public static void DispatchAsyncThread(long j) {
        ExternalAdapterImageProvider provider = ExternalAdapterImage.instance().getProvider();
        if (provider != null) {
            provider.dispatchAsyncThread(j);
        }
    }

    public static boolean request(String str, String str2, int i, int i2, String str3, String str4) {
        ExternalAdapterImageProvider provider = ExternalAdapterImage.instance().getProvider();
        if (provider == null) {
            return false;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str3);
            JSONArray jSONArrayNames = jSONObject.names();
            if (jSONArrayNames != null) {
                for (int i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                    String string = jSONArrayNames.getString(i3);
                    map.put(string, jSONObject.getString(string));
                }
            }
            JSONObject jSONObject2 = new JSONObject(str4);
            JSONArray jSONArrayNames2 = jSONObject2.names();
            if (jSONArrayNames2 != null) {
                for (int i4 = 0; i4 < jSONArrayNames2.length(); i4++) {
                    String string2 = jSONArrayNames2.getString(i4);
                    map2.put(string2, jSONObject2.getString(string2));
                }
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
        String str5 = (String) map2.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.INSTANCE_ID);
        if (TextUtils.isEmpty(str5)) {
            str5 = "0";
        }
        Response response = new Response(str, Long.parseLong(str5));
        map2.put("id", str);
        allTasks.put(str, new Task(provider.request(str2, i, i2, map, map2, response), response));
        return true;
    }

    public static void cancel(String str) {
        ExternalAdapterImageProvider.Request request;
        Task taskRemove = allTasks.remove(str);
        if (taskRemove == null || (request = taskRemove.request) == null) {
            return;
        }
        request.cancel();
    }

    public static void finish(String str, long j, ExternalAdapterImageProvider.Image image) {
        Bitmap bitmap;
        notifyExternalImageFinish(str, j, image, image != null ? image.getBitmaps() : null, image != null ? image.getBitmapCount() : 0, image != null ? image.getFrameCount() : 1, image != null ? image.getDuration() : 0.0d, image != null ? image.isSingleBitmapAnimated() : false, image != null ? image.isAnimatedEnd() : false, (image == null || (bitmap = image.getBitmap()) == null) ? false : bitmap.isPremultiplied(), image != null ? image.getCacheType() : 0);
        allTasks.remove(str);
    }

    public static void dispatchAsyncRequest(long j) {
        asyncRequest(j);
    }
}
