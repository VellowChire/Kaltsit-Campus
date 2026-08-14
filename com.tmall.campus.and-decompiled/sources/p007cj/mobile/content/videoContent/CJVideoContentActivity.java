package p007cj.mobile.content.videoContent;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.kwad.sdk.api.KsContentPage;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.CJVideoContent;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.dialog.LoadingDialog;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJVideoContentListener;
import p007cj.mobile.view.CircularProgressView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJVideoContentActivity extends FragmentActivity {
    public Activity activity;
    public CircularProgressView cpv;
    public boolean isDown;
    public boolean isOnLoadReward;
    public LinearLayout llDown;
    public int rewardCount;
    public int rewardCountAll;
    public String rewardId;
    public int rewardTime;
    public int rewardTimeTemp;
    public TextView tvCount;
    public TextView tvDown;
    public String videoContentId;
    public int downTimeOnce = 5000;
    public CJRewardVideo cjRewardVideo = CJRewardVideo.getInstance();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.content.videoContent.CJVideoContentActivity.3
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (!CJVideoContentActivity.this.isDown || CJVideoContentActivity.this.downTimeOnce <= 0) {
                CJVideoContentActivity.this.handler.sendEmptyMessageDelayed(1, 50L);
                return;
            }
            CJVideoContentActivity cJVideoContentActivity = CJVideoContentActivity.this;
            cJVideoContentActivity.downTimeOnce -= 50;
            if (CJVideoContentActivity.this.rewardCount >= CJVideoContentActivity.this.rewardCountAll) {
                CJVideoContentActivity.this.llDown.setVisibility(8);
                return;
            }
            CJVideoContentActivity.this.llDown.setVisibility(0);
            CJVideoContentActivity cJVideoContentActivity2 = CJVideoContentActivity.this;
            cJVideoContentActivity2.rewardTimeTemp -= 50;
            CJVideoContentActivity.this.tvCount.setText(CJVideoContentActivity.this.rewardCount + "/" + CJVideoContentActivity.this.rewardCountAll);
            if (CJVideoContentActivity.this.rewardTimeTemp <= 0) {
                CJVideoContentActivity.this.tvDown.setText("领取");
                CJVideoContentActivity.this.llDown.setEnabled(true);
                CJVideoContentActivity.this.handler.sendEmptyMessageDelayed(1, 50L);
                return;
            }
            CJVideoContentActivity.this.tvDown.setText((CJVideoContentActivity.this.rewardTimeTemp / 1000) + "");
            CJVideoContentActivity.this.llDown.setEnabled(false);
            CJVideoContentActivity.this.handler.sendEmptyMessageDelayed(1, 50L);
            CJVideoContentActivity.this.cpv.setProgress((int) ((((((double) CJVideoContentActivity.this.rewardTime) * 1000.0d) - ((double) CJVideoContentActivity.this.rewardTimeTemp)) / ((double) (CJVideoContentActivity.this.rewardTime * 1000))) * 10000.0d));
        }
    };

    public static /* synthetic */ int access$508(CJVideoContentActivity cJVideoContentActivity) {
        int i = cJVideoContentActivity.rewardCount;
        cJVideoContentActivity.rewardCount = i + 1;
        return i;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_activity_video_content);
        this.llDown = (LinearLayout) findViewById(C1244R.id.ll_down);
        this.cpv = (CircularProgressView) findViewById(C1244R.id.cpv);
        this.tvDown = (TextView) findViewById(C1244R.id.tv_down);
        this.tvCount = (TextView) findViewById(C1244R.id.tv_count);
        this.activity = this;
        this.videoContentId = getIntent().getStringExtra("videoContentId");
        this.rewardId = getIntent().getStringExtra("rewardId");
        int intExtra = getIntent().getIntExtra("rewardTime", 30);
        this.rewardTime = intExtra;
        this.rewardTimeTemp = intExtra * 1000;
        this.rewardCountAll = getIntent().getIntExtra("rewardCount", 0);
        this.rewardCount = getIntent().getIntExtra("rewardCountNow", 0);
        new CJVideoContent().loadVideoContent(this, this.videoContentId, new CJVideoContentListener() { // from class: cj.mobile.content.videoContent.CJVideoContentActivity.1
            @Override // p007cj.mobile.listener.CJVideoContentListener
            public void endVideo(KsContentPage.ContentItem contentItem) {
                CJVideoContentActivity.this.isDown = false;
            }

            @Override // p007cj.mobile.listener.CJVideoContentListener
            public void onError(String str, String str2) {
                Toast.makeText(CJVideoContentActivity.this.activity, "视频加载失败，请重试", 0).show();
                CJVideoContentActivity.this.finish();
            }

            @Override // p007cj.mobile.listener.CJVideoContentListener
            public void onLoad(Fragment fragment) {
                CJVideoContentActivity.this.getSupportFragmentManager().beginTransaction().replace(C1244R.id.fl_content, fragment).commitAllowingStateLoss();
            }

            @Override // p007cj.mobile.listener.CJVideoContentListener
            public void pauseVideo(KsContentPage.ContentItem contentItem) {
                CJVideoContentActivity.this.isDown = false;
            }

            @Override // p007cj.mobile.listener.CJVideoContentListener
            public void resumeVideo(KsContentPage.ContentItem contentItem) {
                CJVideoContentActivity.this.isDown = true;
            }

            @Override // p007cj.mobile.listener.CJVideoContentListener
            public void startVideo(KsContentPage.ContentItem contentItem) {
                CJVideoContentActivity.this.isDown = true;
                CJVideoContentActivity.this.downTimeOnce = 5000;
            }
        });
        this.handler.sendEmptyMessageDelayed(1, 50L);
        this.llDown.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.videoContent.CJVideoContentActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CJVideoContentActivity cJVideoContentActivity = CJVideoContentActivity.this;
                cJVideoContentActivity.showReward(cJVideoContentActivity.rewardId);
            }
        });
    }

    public void showReward(String str) {
        final LoadingDialog loadingDialog = new LoadingDialog(this.activity);
        loadingDialog.show();
        this.cjRewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.content.videoContent.CJVideoContentActivity.4
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str2, String str3) {
                loadingDialog.dismiss();
                Toast.makeText(CJVideoContentActivity.this.activity, "暂无广告，请稍后再试~", 0).show();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                if (CJVideoContentActivity.this.isOnLoadReward) {
                    CJVideoContentActivity.this.isOnLoadReward = false;
                    CJVideoContentActivity.this.cjRewardVideo.showAd(CJVideoContentActivity.this.activity);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str2) {
                CJVideoContentActivity.access$508(CJVideoContentActivity.this);
                CJVideoContentActivity cJVideoContentActivity = CJVideoContentActivity.this;
                cJVideoContentActivity.rewardTimeTemp = cJVideoContentActivity.rewardTime * 1000;
                CJVideoContentActivity.this.tvDown.setText((CJVideoContentActivity.this.rewardTimeTemp / 1000) + "");
                CJVideoContentActivity.this.llDown.setEnabled(false);
                CJRewardListener cJRewardListener = ContentCommon.rewardListener;
                if (cJRewardListener != null) {
                    cJRewardListener.onReward(str2);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                loadingDialog.dismiss();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
            }
        });
        if (this.cjRewardVideo.isValid()) {
            this.cjRewardVideo.showAd(this.activity);
        } else {
            if (this.cjRewardVideo.isLoading()) {
                this.isOnLoadReward = true;
                return;
            }
            this.isOnLoadReward = true;
            this.cjRewardVideo.setMainActivity(this.activity);
            this.cjRewardVideo.loadAd(this.rewardId);
        }
    }
}
