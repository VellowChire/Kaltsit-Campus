package com.taobao.android.weex.west;

import android.app.AlertDialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexEventTarget;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceMode;
import com.taobao.android.weex.WeexRenderType;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSSizeUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class WestPageActivity extends AppCompatActivity {
    private TextView mBgText;
    private FrameLayout mContainer;
    private WeexInstance mCurrentInstance;
    private WeexInstance mDriverInstance;
    private String mDriverURL;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WeexFactory.engine().initApplicationSync(getApplication());
        setSupportActionBar(null);
        createContentView();
        parseWestURL();
    }

    private void parseWestURL() {
        Uri data = getIntent().getData();
        String queryParameter = data.getQueryParameter("driverUrl");
        this.mDriverURL = queryParameter;
        if (TextUtils.isEmpty(queryParameter)) {
            this.mDriverURL = "https://dev.o.alicdn.com/weex/west-driver/index.js?weex_cache_disabled=true";
            data = data.buildUpon().appendQueryParameter("driverUrl", this.mDriverURL).build();
        }
        WeexInstance weexInstanceCreateInstance = WeexFactory.createInstance(this, data.toString(), WeexInstanceMode.SCRIPT, WeexRenderType.NONE, null, null);
        this.mDriverInstance = weexInstanceCreateInstance;
        weexInstanceCreateInstance.initWithURL(this.mDriverURL);
        this.mDriverInstance.render(null);
    }

    private void createContentView() {
        FrameLayout frameLayout = new FrameLayout(this);
        FrameLayout frameLayout2 = new FrameLayout(this);
        this.mContainer = frameLayout2;
        frameLayout.addView(frameLayout2, -1, -1);
        TextView textView = new TextView(this);
        this.mBgText = textView;
        textView.setText("WestPageActivity");
        this.mBgText.setBackgroundColor(Color.argb(80, 0, 0, 255));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        frameLayout.addView(this.mBgText, layoutParams);
        setContentView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WeexInstance weexInstance = this.mDriverInstance;
        if (weexInstance != null) {
            weexInstance.destroy();
        }
        WeexInstance weexInstance2 = this.mCurrentInstance;
        if (weexInstance2 != null) {
            weexInstance2.destroy();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        WeexInstance weexInstance = this.mDriverInstance;
        if (weexInstance != null) {
            weexInstance.onActivityStart();
        }
        WeexInstance weexInstance2 = this.mCurrentInstance;
        if (weexInstance2 != null) {
            weexInstance2.onActivityStart();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        WeexInstance weexInstance = this.mDriverInstance;
        if (weexInstance != null) {
            weexInstance.onActivityStop();
        }
        WeexInstance weexInstance2 = this.mCurrentInstance;
        if (weexInstance2 != null) {
            weexInstance2.onActivityStop();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        WeexInstance weexInstance = this.mDriverInstance;
        if (weexInstance != null) {
            weexInstance.onActivityResume();
        }
        WeexInstance weexInstance2 = this.mCurrentInstance;
        if (weexInstance2 != null) {
            weexInstance2.onActivityResume();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        WeexInstance weexInstance = this.mDriverInstance;
        if (weexInstance != null) {
            weexInstance.onActivityPause();
        }
        WeexInstance weexInstance2 = this.mCurrentInstance;
        if (weexInstance2 != null) {
            weexInstance2.onActivityPause();
        }
    }

    private void makeAlert(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("West测试错误");
        builder.setMessage(str);
        builder.show();
    }

    public boolean setupTestInstance(JSONObject jSONObject) {
        byte[] bytes;
        WeexInstance weexInstance = this.mCurrentInstance;
        if (weexInstance != null) {
            weexInstance.destroy();
            this.mCurrentInstance = null;
            this.mContainer.removeAllViews();
        }
        String string = jSONObject.getString("bundleUrl");
        String string2 = jSONObject.getString("scriptUrl");
        JSONObject jSONObject2 = jSONObject.getJSONObject(WeexContainerFragment.KEY_INIT_DATA);
        JSONArray jSONArray = jSONObject.getJSONArray("preExecute");
        Float f = jSONObject.getFloat("width");
        Float f2 = jSONObject.getFloat("height");
        WeexInstance weexInstanceCreateInstance = WeexFactory.createInstance(this, string, WeexInstanceMode.DOM, WeexRenderType.UNICORN, null, null);
        this.mCurrentInstance = weexInstanceCreateInstance;
        View rootView = weexInstanceCreateInstance.getRootView();
        if (f != null && f2 != null) {
            this.mContainer.addView(rootView, (int) MUSSizeUtil.dpToPX(this, f.floatValue()), (int) MUSSizeUtil.dpToPX(this, f2.floatValue()));
        } else {
            this.mContainer.addView(rootView, -1, -1);
        }
        if (TextUtils.isEmpty(string2)) {
            this.mCurrentInstance.initWithEmpty();
        } else {
            this.mCurrentInstance.initWithURL(string2);
        }
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.size(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                String string3 = jSONObject3.getString("url");
                Object obj = jSONObject3.get("script");
                if (obj instanceof byte[]) {
                    bytes = (byte[]) obj;
                } else if (obj instanceof String) {
                    bytes = ((String) obj).getBytes();
                }
                this.mCurrentInstance.execute(bytes, string3);
            }
        }
        this.mCurrentInstance.render(WeexFactory.value().ofObject(jSONObject2));
        return true;
    }

    public void setBackgroundText(String str) {
        this.mBgText.setText(str);
    }

    public void postMessageToClient(JSONObject jSONObject) {
        this.mCurrentInstance.dispatchEvent(WeexEventTarget.WINDOW_TARGET, "westtestpage", WeexFactory.value().ofObject(jSONObject));
    }

    public void postMessageToDriver(JSONObject jSONObject) {
        this.mDriverInstance.dispatchEvent(WeexEventTarget.WINDOW_TARGET, "westtestpage", WeexFactory.value().ofObject(jSONObject));
    }

    public boolean clickAt(float f, float f2) {
        WeexInstance weexInstance = this.mCurrentInstance;
        if (weexInstance == null) {
            return false;
        }
        View rootView = weexInstance.getRootView();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis2, 0, f, f2, 0);
        MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis, jUptimeMillis2 + 1, 1, f, f2, 0);
        rootView.dispatchTouchEvent(motionEventObtain);
        rootView.dispatchTouchEvent(motionEventObtain2);
        return true;
    }

    public void takeScreenShot(String str, WeexCallback weexCallback, WeexCallback weexCallback2) {
        WeexInstance weexInstance = this.mCurrentInstance;
        if (weexInstance == null) {
            if (weexCallback2 != null) {
                weexCallback2.invoke(new Object[0]);
                return;
            }
            return;
        }
        WeexInstanceUnicornExt weexInstanceUnicornExt = (WeexInstanceUnicornExt) weexInstance.getExtend(WeexInstanceUnicornExt.class);
        if (weexInstanceUnicornExt != null) {
            takeScreenShotInternal(str, weexInstanceUnicornExt, weexCallback, weexCallback2);
        } else if (weexCallback2 != null) {
            weexCallback2.invoke(new Object[0]);
        }
    }

    @RequiresApi(api = 24)
    private static void takeScreenShotInternal(final String str, WeexInstanceUnicornExt weexInstanceUnicornExt, final WeexCallback weexCallback, final WeexCallback weexCallback2) {
        View renderView = weexInstanceUnicornExt.getRenderView();
        if (renderView instanceof SurfaceView) {
            SurfaceView surfaceView = (SurfaceView) renderView;
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
            PixelCopy.request(surfaceView, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.taobao.android.weex.west.WestPageActivity.1
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public void onPixelCopyFinished(int i) {
                    if (i == 0) {
                        WestPageActivity.writeBitmapToFile(bitmapCreateBitmap, str, weexCallback, weexCallback2);
                        return;
                    }
                    WeexCallback weexCallback3 = weexCallback2;
                    if (weexCallback3 != null) {
                        weexCallback3.invoke(new Object[0]);
                    }
                }
            }, new Handler(Looper.getMainLooper()));
        } else {
            if (!(renderView instanceof TextureView)) {
                if (weexCallback2 != null) {
                    weexCallback2.invoke(new Object[0]);
                    return;
                }
                return;
            }
            Bitmap bitmap = ((TextureView) renderView).getBitmap();
            if (bitmap != null) {
                writeBitmapToFile(bitmap, str, weexCallback, weexCallback2);
            } else if (weexCallback2 != null) {
                weexCallback2.invoke(new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeBitmapToFile(Bitmap bitmap, String str, WeexCallback weexCallback, WeexCallback weexCallback2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            if (weexCallback != null) {
                weexCallback.invoke(new Object[0]);
            }
            MUSLog.m78525e("[West]", "write pic: " + str);
        } catch (IOException e) {
            if (weexCallback2 != null) {
                weexCallback2.invoke(new Object[0]);
            }
            MUSLog.m78528e(e);
        }
    }
}
