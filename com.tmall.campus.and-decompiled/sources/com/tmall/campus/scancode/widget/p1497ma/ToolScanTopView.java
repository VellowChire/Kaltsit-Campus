package com.tmall.campus.scancode.widget.p1497ma;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo;
import com.alipay.mobile.mascanengine.MaScanResult;
import com.alipay.mobile.mascanengine.impl.MaPictureEngineServiceImpl;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.scancode.CompatibleConfig;
import com.tmall.campus.scancode.R$id;
import com.tmall.campus.scancode.R$layout;
import com.tmall.campus.scancode.ScanExecutor;
import com.tmall.campus.scancode.activity.ToolsCaptureActivity;
import com.tmall.campus.scancode.util.ImageUtils;
import com.tmall.campus.scancode.util.ImmersionUtils;
import com.tmall.campus.scancode.widget.ScaleFinderView;
import com.tmall.campus.scancode.widget.ScanRayView;
import com.tmall.campus.scancode.widget.ScanTitleBar;

/* JADX INFO: loaded from: classes7.dex */
public class ToolScanTopView extends RelativeLayout implements IOnMaSDKDecodeInfo, ScanTitleBar.OnScanTitleBarClickListener, ScaleFinderView.OnZoomOperatedListener {
    public int autoZoomState;
    public CompatibleConfig compatibleConfig;
    public int frameNum;
    public final int high_threshold;
    public final int low_threshold;
    public ToolsCaptureActivity mActivity;
    public Context mContext;
    public Rect mFinalRect;
    public ScanTitleBar mScanTitleBar;
    public TopViewCallback mTopViewCallback;
    public ScaleFinderView scaleFinderView;
    public ScanRayView scanRayView;
    public TextView scanTips;

    public interface TopViewCallback {
        void onAlbumResult(MaScanResult maScanResult);

        void selectPic();
    }

    @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
    public void onGetAvgGray(int i) {
    }

    @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
    public void onGetMaProportionAndSource(float f, int i) {
    }

    @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
    public void onGetRecognizeStage(int i) {
    }

    @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
    public void onGetWhetherFrameBlur(float f, float f2, boolean z) {
    }

    public ToolScanTopView(Context context) {
        this(context, null);
    }

    public ToolScanTopView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ToolScanTopView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.low_threshold = 70;
        this.high_threshold = MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID;
        this.frameNum = 0;
        init(context);
        Log.d("ToolScanTopView", "Init view success");
    }

    public void attachActivity(ToolsCaptureActivity toolsCaptureActivity) {
        this.mActivity = toolsCaptureActivity;
    }

    public void detachActivity() {
        this.mActivity = null;
    }

    public final void init(Context context) {
        this.mContext = context;
        LayoutInflater.from(context).inflate(R$layout.view_ma_tool_top, (ViewGroup) this, true);
        ScaleFinderView scaleFinderView = (ScaleFinderView) findViewById(R$id.scale_finder_view);
        this.scaleFinderView = scaleFinderView;
        scaleFinderView.setOnZoomOperatedListener(this);
        ScanRayView scanRayView = (ScanRayView) findViewById(R$id.scan_ray_view);
        this.scanRayView = scanRayView;
        scanRayView.setFinderView(this.scaleFinderView);
        ScanTitleBar scanTitleBar = (ScanTitleBar) findViewById(R$id.scan_title_bar);
        this.mScanTitleBar = scanTitleBar;
        scanTitleBar.setOnScanTitleBarClickListener(this);
        this.scanTips = (TextView) findViewById(R$id.txt_qr_barcode_tip);
        if (ImmersionUtils.isSupportImmersion()) {
            ((RelativeLayout.LayoutParams) this.mScanTitleBar.getLayoutParams()).topMargin = ImmersionUtils.getStatusBarHeight(getContext());
            this.mScanTitleBar.setBackgroundColor(0);
        }
    }

    public void onStartScan() {
        this.scanRayView.startScaleAnimation();
    }

    public float getCropWidth() {
        return this.scanRayView.getWidth() * 1.1f;
    }

    public Rect getScanRect(Camera camera, int i, int i2) {
        Rect rect;
        int iWidth = i;
        int iHeight = i2;
        if (camera == null) {
            return null;
        }
        int[] iArr = new int[2];
        this.scanRayView.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        Rect rect2 = new Rect(i3, iArr[1], this.scanRayView.getWidth() + i3, iArr[1] + this.scanRayView.getHeight());
        try {
            Camera.Size previewSize = camera.getParameters().getPreviewSize();
            if (previewSize == null) {
                return null;
            }
            double d = ((double) previewSize.height) / ((double) iWidth);
            double d2 = ((double) previewSize.width) / ((double) iHeight);
            int width = (int) (((double) this.scanRayView.getWidth()) * 0.05d);
            int height = (int) (((double) this.scanRayView.getHeight()) * 0.05d);
            Rect rect3 = new Rect((int) (((double) (rect2.top - height)) * d2), (int) (((double) (rect2.left - width)) * d), (int) (((double) (rect2.bottom + height)) * d2), (int) (((double) (rect2.right + width)) * d));
            int i4 = rect3.left;
            if (i4 < 0) {
                i4 = 0;
            }
            int i5 = rect3.top;
            if (i5 < 0) {
                i5 = 0;
            }
            int iWidth2 = rect3.width();
            int iWidth3 = previewSize.width;
            if (iWidth2 <= iWidth3) {
                iWidth3 = rect3.width();
            }
            int iHeight2 = rect3.height();
            int iHeight3 = previewSize.height;
            if (iHeight2 <= iHeight3) {
                iHeight3 = rect3.height();
            }
            Rect rect4 = new Rect(i4, i5, iWidth3, iHeight3);
            int i6 = rect3.left;
            if (i6 < 0) {
                i6 = 0;
            }
            int i7 = rect3.top;
            int i8 = i7 < 0 ? 0 : i7;
            if (rect3.width() <= iWidth) {
                iWidth = rect3.width();
            }
            if (rect3.height() <= iHeight) {
                iHeight = rect3.height();
            }
            this.mFinalRect = new Rect(i6, i8, iWidth, iHeight);
            Rect rect5 = new Rect((rect4.left / 4) * 4, (rect4.top / 4) * 4, (rect4.right / 4) * 4, (rect4.bottom / 4) * 4);
            int iMax = Math.max(rect5.right, rect5.bottom);
            int iAbs = (Math.abs(rect5.right - rect5.bottom) / 8) * 4;
            if (rect5.right > rect5.bottom) {
                rect = new Rect(rect5.left, rect5.top - iAbs, iMax, iMax);
            } else {
                rect = new Rect(rect5.left - iAbs, rect5.top, iMax, iMax);
            }
            int i9 = rect.left;
            int i10 = rect.top;
            Rect rect6 = new Rect(i9, i10, rect.right + i9, rect.bottom + i10);
            this.mFinalRect = rect6;
            int i11 = previewSize.width;
            int i12 = rect6.left;
            int i13 = rect6.right;
            int i14 = ((i11 - i12) - i13) / 2;
            int i15 = previewSize.height;
            int i16 = rect6.top;
            int i17 = rect6.bottom;
            int i18 = ((i15 - i16) - i17) / 2;
            rect6.left = i12 + i14;
            rect6.right = i13 + i14;
            rect6.top = i16 + i18;
            rect6.bottom = i17 + i18;
            Log.d("ToolScanTopView", "getScanRegion(left:" + this.mFinalRect.left + ", top:" + this.mFinalRect.top + ", right:" + this.mFinalRect.right + ", bottom:" + this.mFinalRect.bottom);
            Log.d("ToolScanTopView", "getScanRect(left:" + rect.left + ", top:" + rect.top + ", right:" + rect.right + ", bottom:" + rect.bottom);
            return rect;
        } catch (Exception unused) {
            return null;
        }
    }

    public void setTopViewCallback(TopViewCallback topViewCallback) {
        this.mTopViewCallback = topViewCallback;
    }

    public void setTips(String str) {
        if (!TextUtils.isEmpty(str)) {
            Log.d("ToolScanTopView", "Tips init success");
            this.scanTips.setText(str);
        } else {
            Log.d("ToolScanTopView", "Tips No init");
        }
    }

    @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
    public void onGetMaProportion(float f) {
        ToolsCaptureActivity toolsCaptureActivity = this.mActivity;
        if (toolsCaptureActivity == null || toolsCaptureActivity.isFinishing()) {
            return;
        }
        Log.d("ToolScanTopView", "The ma proportion is " + f);
        if (this.compatibleConfig == null) {
            this.compatibleConfig = new CompatibleConfig();
        }
        if (this.compatibleConfig.checkSupportAutoZoom() && this.autoZoomState <= 1) {
            double d = f;
            if (d > 0.05d && d < 0.4d) {
                int i = this.frameNum + 1;
                this.frameNum = i;
                if (i >= 5) {
                    this.autoZoomState = 2;
                    final int i2 = (int) (75.0f - (f * 75.0f));
                    this.mActivity.runOnUiThread(new Runnable() { // from class: com.tmall.campus.scancode.widget.ma.ToolScanTopView.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ToolScanTopView.this.startContinuousZoom(i2);
                        }
                    });
                    return;
                }
            }
            this.autoZoomState = 0;
        }
    }

    public final void startContinuousZoom(int i) {
        ToolsCaptureActivity toolsCaptureActivity = this.mActivity;
        if (toolsCaptureActivity != null) {
            toolsCaptureActivity.startContinueZoom(i);
        }
    }

    @Override // com.tmall.campus.scancode.widget.ScanTitleBar.OnScanTitleBarClickListener
    @TargetApi(23)
    public void onAlbumClicked() {
        TopViewCallback topViewCallback = this.mTopViewCallback;
        if (topViewCallback != null) {
            topViewCallback.selectPic();
        }
    }

    @Override // com.tmall.campus.scancode.widget.ScanTitleBar.OnScanTitleBarClickListener
    public void onBackClick() {
        ToolsCaptureActivity toolsCaptureActivity = this.mActivity;
        if (toolsCaptureActivity != null) {
            toolsCaptureActivity.onBackPressed();
        }
    }

    public void onPictureSelected(final Uri uri) {
        if (this.mActivity != null) {
            ScanExecutor.execute(new Runnable() { // from class: com.tmall.campus.scancode.widget.ma.ToolScanTopView.2
                @Override // java.lang.Runnable
                public void run() {
                    MaScanResult maScanResultProcess = new MaPictureEngineServiceImpl().process(ImageUtils.uri2Bitmap(ToolScanTopView.this.mActivity, uri));
                    TopViewCallback topViewCallback = ToolScanTopView.this.mTopViewCallback;
                    if (topViewCallback != null) {
                        topViewCallback.onAlbumResult(maScanResultProcess);
                    }
                }
            });
        }
    }

    @Override // com.tmall.campus.scancode.widget.ScaleFinderView.OnZoomOperatedListener
    public void onZoomReverted() {
        if (this.autoZoomState != 0) {
            this.autoZoomState = 3;
        }
        ToolsCaptureActivity toolsCaptureActivity = this.mActivity;
        if (toolsCaptureActivity != null) {
            toolsCaptureActivity.revertZoom();
        }
    }

    @Override // com.tmall.campus.scancode.widget.ScaleFinderView.OnZoomOperatedListener
    public void setZoom(float f) {
        if (this.autoZoomState != 0) {
            this.autoZoomState = 4;
        }
        ToolsCaptureActivity toolsCaptureActivity = this.mActivity;
        if (toolsCaptureActivity != null) {
            toolsCaptureActivity.setZoom((int) f);
        }
    }

    public Rect getScanRegion() {
        int i;
        int i2;
        Rect rect = this.mFinalRect;
        if (rect != null && (i = rect.left) > 0 && (i2 = rect.top) > 0 && rect.right > i && rect.bottom > i2) {
            return rect;
        }
        return null;
    }
}
