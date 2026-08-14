package p007cj.mobile.p010ad.supply.reward;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.security.util.SignConstants;
import p007cj.mobile.p010ad.supply.Bean;
import p007cj.mobile.p010ad.supply.SupplyCommon;
import p007cj.mobile.p010ad.supply.SupplyUtil;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;
import p007cj.mobile.utils.videocache.VideoUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class SupplyVideoActivity extends Activity {
    public Activity activity;
    public Bean bean;
    public String cjPosId;
    public boolean isReward;
    public boolean isShowDialog;
    public ImageView ivClose;
    public ImageView ivVoice;
    public RewardListener listener;
    public MediaPlayer mediaPlayer;
    public String openLink;
    public HttpProxyCacheServer proxy;
    public String requestId;
    public TextView tvBtn;
    public TextView tvTime;
    public String userId;
    public VideoView videoView;
    public int time = 15000;
    public int videoTime = 0;
    public int spikTime = 0;
    public boolean isVoice = true;
    public int currentPosition = -1;
    public Runnable run = new Runnable() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.8
        @Override // java.lang.Runnable
        public void run() {
            SupplyVideoActivity supplyVideoActivity = SupplyVideoActivity.this;
            supplyVideoActivity.time = 15000 - supplyVideoActivity.videoView.getCurrentPosition();
            SupplyVideoActivity supplyVideoActivity2 = SupplyVideoActivity.this;
            supplyVideoActivity2.spikTime = (supplyVideoActivity2.bean.getTs() * 1000) - SupplyVideoActivity.this.videoView.getCurrentPosition();
            SupplyVideoActivity supplyVideoActivity3 = SupplyVideoActivity.this;
            supplyVideoActivity3.videoTime = ((supplyVideoActivity3.videoView.getDuration() - SupplyVideoActivity.this.videoView.getCurrentPosition()) / 1000) + 1;
            if (SupplyVideoActivity.this.videoView.getCurrentPosition() <= 3000 || !SupplyUtil.canClick(SupplyVideoActivity.this.bean.getTp())) {
                SupplyVideoActivity.this.tvBtn.setVisibility(8);
            } else {
                SupplyVideoActivity.this.tvBtn.setVisibility(0);
            }
            if (SupplyVideoActivity.this.time <= 0) {
                if (!SupplyVideoActivity.this.isReward) {
                    SupplyVideoActivity.this.listener.onReward();
                    SupplyVideoActivity.this.isReward = true;
                }
                SupplyVideoActivity.this.ivClose.setVisibility(0);
                SupplyVideoActivity.this.tvTime.setText("" + SupplyVideoActivity.this.videoTime);
                SupplyVideoActivity.this.tvTime.setEnabled(false);
            } else {
                SupplyVideoActivity.this.ivClose.setVisibility(8);
                if (SupplyVideoActivity.this.spikTime < 0) {
                    SupplyVideoActivity.this.tvTime.setText("跳过广告 " + SupplyVideoActivity.this.videoTime);
                    SupplyVideoActivity.this.tvTime.setEnabled(true);
                } else {
                    SupplyVideoActivity.this.tvTime.setText("" + SupplyVideoActivity.this.videoTime);
                    SupplyVideoActivity.this.tvTime.setEnabled(false);
                }
            }
            SupplyVideoActivity.this.handler.postDelayed(this, 50L);
            while (!Thread.currentThread().isInterrupted()) {
                Thread.currentThread().interrupt();
            }
        }
    };
    public Handler handler = new Handler();

    /* JADX INFO: Access modifiers changed from: private */
    public void task(String str) {
        HashMap map = new HashMap();
        map.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, this.requestId);
        map.put("advId", this.cjPosId);
        map.put("userID", "");
        map.put("uid", this.bean.getUid());
        map.put("extend", "");
        HttpUtils.httpSupTask(this, str, map);
    }

    public void CloseVolume() {
        this.isVoice = false;
        this.ivVoice.setImageResource(C1244R.mipmap.ly_mute);
        this.mediaPlayer.setVolume(0.0f, 0.0f);
    }

    public void OpenVolume() {
        this.isVoice = true;
        this.ivVoice.setImageResource(C1244R.mipmap.ly_voiced);
        this.mediaPlayer.setVolume(1.0f, 1.0f);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_sup_video_activity);
        this.activity = this;
        Bean bean = (Bean) getIntent().getSerializableExtra("bean");
        this.bean = bean;
        this.spikTime = bean.getTs() * 1000;
        this.requestId = getIntent().getStringExtra(SignConstants.MIDDLE_PARAM_REQUEST_ID);
        this.cjPosId = getIntent().getStringExtra("cjPosId");
        this.isVoice = getIntent().getBooleanExtra("isVideoSound", false);
        Map<String, RewardListener> map = SupplyCommon.rewardListenerMap;
        if (map != null) {
            this.listener = map.get(this.requestId);
        }
        if (this.listener == null) {
            finish();
            return;
        }
        this.videoView = (VideoView) findViewById(C1244R.id.video);
        this.ivClose = (ImageView) findViewById(C1244R.id.iv_close);
        this.ivVoice = (ImageView) findViewById(C1244R.id.iv_voice);
        this.tvTime = (TextView) findViewById(C1244R.id.tv_time);
        this.tvBtn = (TextView) findViewById(C1244R.id.tv_btn);
        findViewById(C1244R.id.v_click).setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SupplyUtil.openClick(SupplyVideoActivity.this.activity, SupplyVideoActivity.this.bean);
                SupplyVideoActivity.this.task(HttpCommon.supClick);
                SupplyVideoActivity.this.listener.onClick(SupplyVideoActivity.this.bean.getTp(), SupplyVideoActivity.this.bean.getT_url());
            }
        });
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SupplyVideoActivity.this.listener.onClose();
                SupplyVideoActivity.this.finish();
            }
        });
        this.tvBtn.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SupplyUtil.openClick(SupplyVideoActivity.this.activity, SupplyVideoActivity.this.bean);
                SupplyVideoActivity.this.task(HttpCommon.supClick);
                SupplyVideoActivity.this.listener.onClick(SupplyVideoActivity.this.bean.getTp(), SupplyVideoActivity.this.bean.getT_url());
            }
        });
        this.ivVoice.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SupplyVideoActivity.this.isVoice) {
                    SupplyVideoActivity.this.CloseVolume();
                } else {
                    SupplyVideoActivity.this.OpenVolume();
                }
            }
        });
        HttpProxyCacheServer proxy = VideoUtils.getProxy(getApplicationContext());
        this.proxy = proxy;
        this.videoView.setVideoPath(proxy.getProxyUrl(this.bean.getUrl()));
        this.videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.5
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                if (SupplyVideoActivity.this.mediaPlayer == null) {
                    SupplyVideoActivity.this.tvTime.setVisibility(0);
                    SupplyVideoActivity.this.ivVoice.setVisibility(0);
                    SupplyVideoActivity.this.videoTime = mediaPlayer.getDuration();
                    SupplyVideoActivity.this.videoView.requestFocus();
                    SupplyVideoActivity.this.videoView.start();
                    SupplyVideoActivity.this.tvTime.setText(((SupplyVideoActivity.this.videoTime / 1000) + 1) + "");
                    SupplyVideoActivity.this.listener.onVideoStart();
                }
                SupplyVideoActivity.this.mediaPlayer = mediaPlayer;
                if (SupplyVideoActivity.this.isVoice) {
                    SupplyVideoActivity.this.OpenVolume();
                } else {
                    SupplyVideoActivity.this.CloseVolume();
                }
            }
        });
        this.videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.6
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                SupplyVideoActivity.this.ivVoice.setVisibility(8);
                SupplyVideoActivity.this.tvTime.setVisibility(8);
                SupplyVideoActivity.this.handler.removeCallbacks(SupplyVideoActivity.this.run);
                if (SupplyVideoActivity.this.time > 0) {
                    SupplyVideoActivity.this.listener.onReward();
                }
                SupplyVideoActivity.this.listener.onVideoEnd();
            }
        });
        this.handler.post(this.run);
        this.tvTime.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                new RewardSkipDialog(SupplyVideoActivity.this.activity, new SkipListener() { // from class: cj.mobile.ad.supply.reward.SupplyVideoActivity.7.1
                    @Override // p007cj.mobile.p010ad.supply.reward.SkipListener
                    public void look() {
                        SupplyVideoActivity.this.videoView.start();
                        SupplyVideoActivity.this.isShowDialog = false;
                    }

                    @Override // p007cj.mobile.p010ad.supply.reward.SkipListener
                    public void skip() {
                        SupplyVideoActivity.this.listener.onClose();
                        SupplyVideoActivity.this.isShowDialog = false;
                        SupplyVideoActivity.this.finish();
                    }
                }, (SupplyVideoActivity.this.time / 1000) + 1).show();
                SupplyVideoActivity.this.mediaPlayer.pause();
                SupplyVideoActivity.this.isShowDialog = true;
            }
        });
        this.listener.onShow(this.bean.getTp(), this.bean.getT_url());
        task(HttpCommon.supShow);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        if (this.mediaPlayer != null) {
            this.currentPosition = this.videoView.getCurrentPosition();
            this.videoView.pause();
        }
        this.handler.removeCallbacks(this.run);
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.mediaPlayer != null) {
            this.videoView.seekTo(this.currentPosition);
            if (!this.isShowDialog) {
                this.videoView.start();
            }
        }
        this.handler.removeCallbacks(this.run);
        this.handler.postDelayed(this.run, 1000L);
    }
}
