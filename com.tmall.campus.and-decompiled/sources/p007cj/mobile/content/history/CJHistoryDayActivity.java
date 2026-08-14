package p007cj.mobile.content.history;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.dialog.LoadingDialog;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJHistoryDayActivity extends Activity {
    public Activity activity;
    public HistoryAdapter adapter;
    public LoadingDialog dialog;
    public String interstitialId;
    public boolean isOnLoadReward;

    /* JADX INFO: renamed from: lv */
    public ListView f2688lv;
    public String rewardId;
    public TextView tvReward;
    public String userId;
    public List<HistoryBean> data = new ArrayList();
    public List<HistoryBean> dataTemp = new ArrayList();
    public CJInterstitial cwInterstitial = new CJInterstitial();
    public CJRewardVideo cwRewardVideo = CJRewardVideo.getInstance();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.content.history.CJHistoryDayActivity.5
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            CJHistoryDayActivity.this.adapter.notifyDataSetChanged();
        }
    };

    private void getData() {
        HttpUtils.httpGet(HttpCommon.History, new HttpCallback() { // from class: cj.mobile.content.history.CJHistoryDayActivity.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str) {
                LogUtils.logV("history", str);
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("result");
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        HistoryBean historyBean = new HistoryBean();
                        historyBean.setDay(jSONArrayOptJSONArray.optJSONObject(i).optString(C4576a.a.f11999k));
                        historyBean.setDate(jSONArrayOptJSONArray.optJSONObject(i).optString(MUSConstants.DATE));
                        historyBean.setTitle(jSONArrayOptJSONArray.optJSONObject(i).optString("title"));
                        historyBean.setE_id(jSONArrayOptJSONArray.optJSONObject(i).optString("e_id"));
                        CJHistoryDayActivity.this.data.add(historyBean);
                    }
                    for (int i2 = 0; i2 < CJHistoryDayActivity.this.data.size(); i2++) {
                        if (CJHistoryDayActivity.this.dataTemp.size() <= 0 || !((HistoryBean) CJHistoryDayActivity.this.data.get(i2)).getDate().equals(((HistoryBean) CJHistoryDayActivity.this.dataTemp.get(CJHistoryDayActivity.this.dataTemp.size() - 1)).getDate())) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add((HistoryBean) CJHistoryDayActivity.this.data.get(i2));
                            CJHistoryDayActivity.this.dataTemp.add(new HistoryBean(((HistoryBean) CJHistoryDayActivity.this.data.get(i2)).getDate(), arrayList));
                        } else {
                            ((HistoryBean) CJHistoryDayActivity.this.dataTemp.get(CJHistoryDayActivity.this.dataTemp.size() - 1)).getList().add((HistoryBean) CJHistoryDayActivity.this.data.get(i2));
                        }
                    }
                    CJHistoryDayActivity.this.data.clear();
                    CJHistoryDayActivity.this.data.addAll(CJHistoryDayActivity.this.dataTemp);
                    CJHistoryDayActivity.this.handler.sendEmptyMessage(1);
                } catch (Exception unused) {
                }
            }
        });
    }

    private void showInterstitial() {
        this.cwInterstitial.loadAd(this.activity, this.interstitialId, new CJInterstitialListener() { // from class: cj.mobile.content.history.CJHistoryDayActivity.3
            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClick() {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClose() {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onLoad() {
                CJHistoryDayActivity.this.cwInterstitial.showAd(CJHistoryDayActivity.this.activity);
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showReward() {
        this.dialog.show();
        this.cwRewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.content.history.CJHistoryDayActivity.4
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str, String str2) {
                CJHistoryDayActivity.this.dialog.dismiss();
                Toast.makeText(CJHistoryDayActivity.this.activity, "请稍后再试", 0).show();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                if (CJHistoryDayActivity.this.isOnLoadReward) {
                    CJHistoryDayActivity.this.isOnLoadReward = false;
                    CJHistoryDayActivity.this.cwRewardVideo.showAd(CJHistoryDayActivity.this.activity);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str) {
                CJRewardListener cJRewardListener = ContentCommon.rewardListener;
                if (cJRewardListener != null) {
                    cJRewardListener.onReward(str);
                }
                CJHistoryDayActivity.this.tvReward.setVisibility(8);
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                CJHistoryDayActivity.this.dialog.dismiss();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
            }
        });
        if (this.cwRewardVideo.isValid()) {
            this.cwRewardVideo.setUserId(this.userId);
            this.cwRewardVideo.showAd(this);
        } else {
            if (this.cwRewardVideo.isLoading()) {
                this.isOnLoadReward = true;
                return;
            }
            this.isOnLoadReward = true;
            this.cwRewardVideo.setMainActivity(this.activity);
            this.cwRewardVideo.loadAd(this.rewardId);
        }
    }

    public void back(View view) {
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_activity_history);
        this.activity = this;
        this.dialog = new LoadingDialog(this.activity);
        this.rewardId = getIntent().getStringExtra("rewardId");
        this.interstitialId = getIntent().getStringExtra("interstitialId");
        this.userId = getIntent().getStringExtra("userId");
        this.f2688lv = (ListView) findViewById(C1244R.id.f172lv);
        this.tvReward = (TextView) findViewById(C1244R.id.tv_reward);
        HistoryAdapter historyAdapter = new HistoryAdapter(this.activity, this.data);
        this.adapter = historyAdapter;
        this.f2688lv.setAdapter((ListAdapter) historyAdapter);
        getData();
        this.tvReward.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.history.CJHistoryDayActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CJHistoryDayActivity.this.showReward();
            }
        });
        showInterstitial();
    }
}
