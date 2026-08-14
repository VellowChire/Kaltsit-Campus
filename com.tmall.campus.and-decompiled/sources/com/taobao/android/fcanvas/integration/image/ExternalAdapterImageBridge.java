package com.taobao.android.fcanvas.integration.image;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.taobao.android.fcanvas.integration.bridge.FCanvasJNIBridge;
import com.taobao.android.fcanvas.integration.image.ExternalAdapterImageProvider;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class ExternalAdapterImageBridge {
    private static Map<String, Task> allTasks = new ConcurrentHashMap();

    private static native void notifyExternalImageFinish(String str, ExternalAdapterImageProvider.Image image, Bitmap[] bitmapArr, int i, int i2, double d, boolean z, boolean z2);

    public static class Response implements ExternalAdapterImageProvider.Response {

        /* JADX INFO: renamed from: id */
        final String f71248id;

        public Response(String str) {
            this.f71248id = str;
        }

        @Override // com.taobao.android.fcanvas.integration.image.ExternalAdapterImageProvider.Response
        public void finish(ExternalAdapterImageProvider.Image image) {
            ExternalAdapterImageBridge.finish(this.f71248id, image);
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

    public static boolean request(String str, String str2, int i, int i2, String str3, String str4) {
        ExternalAdapterImageProvider externalAdapterImageProvider = FCanvasJNIBridge.getExternalAdapterImageProvider();
        if (externalAdapterImageProvider == null) {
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
            e.printStackTrace();
        }
        Response response = new Response(str);
        ExternalAdapterImageProvider.Request request = externalAdapterImageProvider.request(str2, i, i2, map, map2, response);
        if (request == null) {
            return true;
        }
        allTasks.put(str, new Task(request, response));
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

    public static void finish(String str, ExternalAdapterImageProvider.Image image) {
        Bitmap bitmap;
        notifyExternalImageFinish(str, image, image != null ? image.getBitmaps() : null, image != null ? image.getBitmapCount() : 0, image != null ? image.getFrameCount() : 1, image != null ? image.getDuration() : 0.0d, image != null ? image.isSingleBitmapAnimated() : false, (image == null || (bitmap = image.getBitmap()) == null) ? false : bitmap.isPremultiplied());
        allTasks.remove(str);
    }
}
