package com.taobao.android.weex.west;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.HandlerThread;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.RequiresApi;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex_framework.IMUSActivityNav;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public class WeexRecordManager {
    private static final String START_RECORD_ACTION = "com.taobao.android.weex2.record.start";
    private HandlerThread handlerThread;
    private Bitmap mBitmap;
    private int mLastTouchX;
    private int mLastTouchY;
    private WeexInstance mWeexInstance;

    private byte[] bitmapToByteArray(Bitmap bitmap) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordBitmap(Bitmap bitmap) {
    }

    public static void registerBroadcastReceiver(Application application) {
    }

    @RequiresApi(api = 26)
    private Bitmap takeImageViewPhoto(View view) throws InterruptedException {
        return null;
    }

    @RequiresApi(api = 24)
    private Bitmap takePhoto(SurfaceView surfaceView) throws InterruptedException {
        return null;
    }

    private Bitmap takeTextureViewPhoto(TextureView textureView) {
        return null;
    }

    @RequiresApi(api = 24)
    public Bitmap findTargetViewBitmap(View view) throws IllegalAccessException, NoSuchFieldException, InterruptedException {
        return null;
    }

    public byte[] getPlaybackAutoSnapshot() {
        return null;
    }

    public void recordViewFrame() {
    }

    public void showRecordView(WeexInstance weexInstance) {
    }

    public WeexRecordManager(WeexInstance weexInstance) {
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.west.WeexRecordManager$1 */
    public class ViewOnTouchListenerC203491 implements View.OnTouchListener {
        int actionDownX;
        int actionDownY;
        final /* synthetic */ View val$view;
        final /* synthetic */ WeexInstance val$weexInstance;

        public ViewOnTouchListenerC203491(View view, WeexInstance weexInstance) {
            this.val$view = view;
            this.val$weexInstance = weexInstance;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int height = ((View) view.getParent()).getHeight();
            int width = ((View) view.getParent()).getWidth();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    this.val$view.setPressed(false);
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    if (this.actionDownX == rawX && this.actionDownY == rawY) {
                        try {
                            Toast.makeText(this.val$weexInstance.getContext(), "触发截图", 1).show();
                            WeexRecordManager.this.findTargetViewBitmap(this.val$weexInstance.getRootView());
                            WeexRecordManager weexRecordManager = WeexRecordManager.this;
                            weexRecordManager.recordBitmap(weexRecordManager.mBitmap);
                        } catch (IllegalAccessException e) {
                            throw new RuntimeException(e);
                        } catch (InterruptedException e2) {
                            throw new RuntimeException(e2);
                        } catch (NoSuchFieldException e3) {
                            throw new RuntimeException(e3);
                        }
                    }
                } else if (action == 2) {
                    int rawX2 = (int) (motionEvent.getRawX() - WeexRecordManager.this.mLastTouchX);
                    int top2 = view.getTop() + ((int) (motionEvent.getRawY() - WeexRecordManager.this.mLastTouchY));
                    int left = view.getLeft() + rawX2;
                    if (top2 <= 0) {
                        top2 = 0;
                    }
                    if (top2 >= height - view.getHeight()) {
                        top2 = height - view.getHeight();
                    }
                    int width2 = left > 0 ? left : 0;
                    if (width2 >= width - view.getWidth()) {
                        width2 = width - view.getWidth();
                    }
                    view.layout(width2, top2, view.getWidth() + width2, view.getHeight() + top2);
                    WeexRecordManager.this.mLastTouchX = (int) motionEvent.getRawX();
                    WeexRecordManager.this.mLastTouchY = (int) motionEvent.getRawY();
                } else if (action == 3) {
                    this.val$view.setPressed(false);
                }
            } else {
                WeexRecordManager.this.mLastTouchX = (int) motionEvent.getRawX();
                WeexRecordManager.this.mLastTouchY = (int) motionEvent.getRawY();
                this.actionDownX = (int) motionEvent.getRawX();
                this.actionDownY = (int) motionEvent.getRawY();
                this.val$view.setPressed(true);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.west.WeexRecordManager$2 */
    public class PixelCopyOnPixelCopyFinishedListenerC203502 implements PixelCopy.OnPixelCopyFinishedListener {
        final /* synthetic */ Bitmap val$bitmap;
        final /* synthetic */ CountDownLatch val$countDownLatch;

        public PixelCopyOnPixelCopyFinishedListenerC203502(Bitmap bitmap, CountDownLatch countDownLatch) {
            this.val$bitmap = bitmap;
            this.val$countDownLatch = countDownLatch;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                WeexRecordManager.this.mBitmap = this.val$bitmap;
                this.val$countDownLatch.countDown();
                return;
            }
            this.val$countDownLatch.countDown();
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.west.WeexRecordManager$3 */
    public class PixelCopyOnPixelCopyFinishedListenerC203513 implements PixelCopy.OnPixelCopyFinishedListener {
        final /* synthetic */ Bitmap val$bitmap;
        final /* synthetic */ CountDownLatch val$countDownLatch;

        public PixelCopyOnPixelCopyFinishedListenerC203513(Bitmap bitmap, CountDownLatch countDownLatch) {
            this.val$bitmap = bitmap;
            this.val$countDownLatch = countDownLatch;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                WeexRecordManager.this.mBitmap = this.val$bitmap;
                this.val$countDownLatch.countDown();
                return;
            }
            this.val$countDownLatch.countDown();
        }
    }

    public boolean executeInstruction(String str) {
        if (WeexPlatformCommonBridge.WXPlayBackEnable()) {
            return WeexPlatformCommonBridge.executeInstruction(this.mWeexInstance.getInstanceId(), str);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.west.WeexRecordManager$4 */
    public static class C203524 extends BroadcastReceiver {
        final /* synthetic */ Application val$application;

        public C203524(Application application) {
            this.val$application = application;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !WeexRecordManager.START_RECORD_ACTION.equals(intent.getAction())) {
                return;
            }
            String stringExtra = intent.getStringExtra("url");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", (Object) stringExtra);
            IMUSActivityNav navAdapter = WeexAdapterFactory.getNavAdapter();
            if (navAdapter != null) {
                navAdapter.push(this.val$application, null, jSONObject.toJSONString());
            }
        }
    }
}
