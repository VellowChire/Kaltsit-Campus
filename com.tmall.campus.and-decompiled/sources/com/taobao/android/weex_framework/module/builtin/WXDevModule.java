package com.taobao.android.weex_framework.module.builtin;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.android.riverlogger.inspector.Inspector;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.util.MUSConfigUtil;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class WXDevModule extends WeexInnerModule {
    public static final String[] METHODS = {"getInstanceLocationOnScreen", "switchForceThemis", "getSnapshotByElementId"};
    public static final String NAME = "weexdebug";

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(final WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "getSnapshotByElementId":
                String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
                HashMap map = new HashMap();
                map.put("isLongScreenShot", getArg(weexValueArr, 1).toStringValue());
                ((WeexInstanceUnicornExt) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class)).getSnapshotById(stringValueOrNull, map, new WeexInstanceUnicornExt.ISnapshotCallback() { // from class: com.taobao.android.weex_framework.module.builtin.WXDevModule.2
                    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt.ISnapshotCallback
                    public void onSnapshot(Bitmap bitmap, int i, int i2, double d, double d2, double d3, double d4) {
                        WXDevModule.this.saveImageToGallery(weexInstanceImpl.getContext(), bitmap, System.currentTimeMillis() + "");
                    }
                });
                return null;
            case "getInstanceLocationOnScreen":
                return WeexValueImpl.ofJSON(getInstanceLocationOnScreen());
            case "switchForceThemis":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXDevModule.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXDevModule.this.switchForceThemis();
                    }
                });
            default:
                return null;
        }
    }

    public JSONObject getInstanceLocationOnScreen() {
        final FutureTask futureTask = new FutureTask(new Callable<JSONObject>() { // from class: com.taobao.android.weex_framework.module.builtin.WXDevModule.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public JSONObject call() throws Exception {
                View rootView = WXDevModule.this.getWeexInstance().getRootView();
                if (!rootView.isAttachedToWindow()) {
                    return null;
                }
                int[] iArr = new int[2];
                rootView.getLocationOnScreen(iArr);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", (Object) Integer.valueOf(iArr[0]));
                jSONObject.put("y", (Object) Integer.valueOf(iArr[1]));
                jSONObject.put("width", (Object) Integer.valueOf(rootView.getWidth()));
                jSONObject.put("height", (Object) Integer.valueOf(rootView.getHeight()));
                return jSONObject;
            }
        });
        MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXDevModule.4
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                futureTask.run();
            }
        });
        try {
            return (JSONObject) futureTask.get(4000L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
            return null;
        }
    }

    public void switchForceThemis() {
        if (MUSEnvironment.isDebuggable() || Inspector.connected()) {
            if (MUSConfigUtil.sForceUsingThemis == null) {
                MUSConfigUtil.sForceUsingThemis = Boolean.TRUE;
            } else {
                MUSConfigUtil.sForceUsingThemis = Boolean.valueOf(!r0.booleanValue());
            }
            Context context = getWeexInstance().getContext();
            StringBuilder sb = new StringBuilder();
            sb.append("强制使用Themis: ");
            sb.append(MUSConfigUtil.sForceUsingThemis.booleanValue() ? "开" : "关");
            Toast.makeText(context, sb.toString(), 0).show();
        }
    }

    public void saveImageToGallery(Context context, Bitmap bitmap, String str) {
        OutputStream outputStreamOpenOutputStream = null;
        try {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str + PictureMimeType.JPG);
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
                    Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert != null) {
                        outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                        outputStreamOpenOutputStream.flush();
                        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriInsert));
                    }
                } catch (Throwable th) {
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (outputStreamOpenOutputStream == null) {
                    return;
                } else {
                    outputStreamOpenOutputStream.close();
                }
            }
            if (outputStreamOpenOutputStream != null) {
                outputStreamOpenOutputStream.close();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }
}
