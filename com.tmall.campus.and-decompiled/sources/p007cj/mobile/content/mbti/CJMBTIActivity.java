package p007cj.mobile.content.mbti;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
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
public class CJMBTIActivity extends FragmentActivity {
    public Activity activity;
    public String check;
    public LoadingDialog dialog;
    public int index;
    public String interstitialId;
    public boolean isOnLoadReward;
    public boolean isReward;
    public String nativeExpressId;
    public String rewardId;
    public int rewardInterval;
    public String userId;
    public String res = "{\"reason\":\"success\",\"result\":[{\"q\":\"按照程序表做事\",\"a\":\"合你心意\",\"b\":\"令你感到束缚\",\"ia\":\"qqpu\",\"ib\":\"QNQ1\"},{\"q\":\"下面每一对词语中，哪个词语更合你心意\",\"a\":\"预先安排的\",\"b\":\"无计划的\",\"ia\":\"QGPK\",\"ib\":\"wtvb\"},{\"q\":\"总的说来，要做一个大型作业时，你会选 \",\"a\":\"边做边想该做什么\",\"b\":\"首先把工作按步细分\",\"ia\":\"JCKU\",\"ib\":\"buam\"},{\"q\":\"下面每一对词语中，哪个词语更合你心意\",\"a\":\"事实\",\"b\":\"意念\",\"ia\":\"EEDp\",\"ib\":\"TVUR\"},{\"q\":\"下面每一对词语中，哪个词语更合你心意\",\"a\":\"意念\",\"b\":\"实况\",\"ia\":\"GpFt\",\"ib\":\"GbGU\"},{\"q\":\"哪一个答案最贴切描绘你一般的感受或行为\",\"a\":\"具体的\",\"b\":\"抽象的\",\"ia\":\"YgZ5\",\"ib\":\"byam\"},{\"q\":\"你通常\",\"a\":\"和别人容易混熟\",\"b\":\"趋向自处一隅\",\"ia\":\"6Q7X\",\"ib\":\"zLAE\"},{\"q\":\"下面每一对词语中，哪个词语更合你心意\",\"a\":\"朋友不多\",\"b\":\"朋友众多\",\"ia\":\"16d\",\"ib\":\"xDyA\"},{\"q\":\"你是否\",\"a\":\"可以和任何人按需求从容地交谈\",\"b\":\"只是对某些人或在某种情况下才可以畅所欲\",\"ia\":\"UYTT\",\"ib\":\"sarh\"},{\"q\":\"下面每一对词语中，哪个词语更合你心意\",\"a\":\"温柔\",\"b\":\"坚定\",\"ia\":\"6L7P\",\"ib\":\"ustK\"},{\"q\":\"下面每一对词语中，哪个词语更合你心意\",\"a\":\"客观的\",\"b\":\"热情的\",\"ia\":\"gafs\",\"ib\":\"RmQi\"},{\"q\":\"哪一个答案最贴切描绘你一般的感受或行为\",\"a\":\"同情\",\"b\":\"分析\",\"ia\":\"lBmF\",\"ib\":\"QsRa\"}],\"error_code\":0}\n";
    public String option = "";
    public List<CJMBTIQuestionFragment> fragments = new ArrayList();
    public CJMBTIResultFragment resultFragment = new CJMBTIResultFragment();
    public CJRewardVideo cwRewardVideo = CJRewardVideo.getInstance();
    public CJInterstitial cwInterstitial = new CJInterstitial();
    public QuestionListener listener = new QuestionListener() { // from class: cj.mobile.content.mbti.CJMBTIActivity.2
        @Override // p007cj.mobile.content.mbti.QuestionListener
        public void next(int i, String str) {
            if (i != CJMBTIActivity.this.fragments.size() - 1) {
                CJMBTIActivity.this.option = CJMBTIActivity.this.option + str + SymbolExpUtil.SYMBOL_COMMA;
                CJMBTIActivity.this.changeFragment(i + 1);
                return;
            }
            CJMBTIActivity.this.option = CJMBTIActivity.this.option + str;
            CJMBTIActivity.this.resultFragment.setData(CJMBTIActivity.this.activity, CJMBTIActivity.this.option, CJMBTIActivity.this.nativeExpressId);
            CJMBTIActivity cJMBTIActivity = CJMBTIActivity.this;
            cJMBTIActivity.changeFragment(cJMBTIActivity.resultFragment);
        }

        @Override // p007cj.mobile.content.mbti.QuestionListener
        public void reward(int i, String str) {
            CJMBTIActivity.this.showReward(i, str);
        }
    };
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.content.mbti.CJMBTIActivity.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            CJMBTIActivity.this.changeFragment(0);
        }
    };
    public CJRewardListener rewardListener = new CJRewardListener() { // from class: cj.mobile.content.mbti.CJMBTIActivity.5
        @Override // p007cj.mobile.listener.CJRewardListener
        public void onClick() {
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onClose() {
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onError(String str, String str2) {
            CJMBTIActivity.this.dialog.dismiss();
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onLoad() {
            if (CJMBTIActivity.this.isOnLoadReward) {
                CJMBTIActivity.this.isOnLoadReward = false;
                CJMBTIActivity.this.cwRewardVideo.showAd(CJMBTIActivity.this.activity);
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onReward(String str) {
            CJMBTIActivity.this.isReward = true;
            CJRewardListener cJRewardListener = ContentCommon.rewardListener;
            if (cJRewardListener != null) {
                cJRewardListener.onReward(str);
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onShow() {
            CJMBTIActivity.this.dialog.dismiss();
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onVideoEnd() {
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onVideoStart() {
        }
    };

    private void getQuestion() {
        HttpUtils.httpGet(HttpCommon.MBTIQuestion, new HttpCallback() { // from class: cj.mobile.content.mbti.CJMBTIActivity.1
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                CJMBTIActivity cJMBTIActivity = CJMBTIActivity.this;
                cJMBTIActivity.toJson(cJMBTIActivity.res);
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str) {
                LogUtils.logV("mbti_question", str);
                try {
                    if (new JSONObject(str).optJSONArray("result") == null) {
                        CJMBTIActivity cJMBTIActivity = CJMBTIActivity.this;
                        cJMBTIActivity.toJson(cJMBTIActivity.res);
                    } else {
                        CJMBTIActivity.this.toJson(str);
                    }
                } catch (Exception unused) {
                    CJMBTIActivity cJMBTIActivity2 = CJMBTIActivity.this;
                    cJMBTIActivity2.toJson(cJMBTIActivity2.res);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toJson(String str) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("result");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                MBTIQuestionBean mBTIQuestionBean = new MBTIQuestionBean();
                mBTIQuestionBean.setIndex(i);
                mBTIQuestionBean.setAll(jSONArrayOptJSONArray.length() - 1);
                mBTIQuestionBean.setQ(jSONArrayOptJSONArray.optJSONObject(i).optString("q"));
                mBTIQuestionBean.setA(jSONArrayOptJSONArray.optJSONObject(i).optString("a"));
                mBTIQuestionBean.setB(jSONArrayOptJSONArray.optJSONObject(i).optString("b"));
                mBTIQuestionBean.setIa(jSONArrayOptJSONArray.optJSONObject(i).optString("ia"));
                mBTIQuestionBean.setIb(jSONArrayOptJSONArray.optJSONObject(i).optString("ib"));
                CJMBTIQuestionFragment cJMBTIQuestionFragment = new CJMBTIQuestionFragment();
                cJMBTIQuestionFragment.setData(this.activity, this.nativeExpressId, mBTIQuestionBean, this.rewardInterval, this.listener);
                this.fragments.add(cJMBTIQuestionFragment);
            }
            this.handler.sendEmptyMessage(1);
        } catch (Exception unused) {
        }
    }

    public void back(View view) {
        finish();
    }

    public void changeFragment(int i) {
        for (int i2 = 0; i2 < this.fragments.size(); i2++) {
            if (this.fragments.get(i2).isAdded()) {
                getSupportFragmentManager().beginTransaction().hide(this.fragments.get(i2)).commit();
            }
        }
        getSupportFragmentManager().beginTransaction().add(C1244R.id.fl_mbti, this.fragments.get(i)).commit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.activity = this;
        this.dialog = new LoadingDialog(this.activity);
        setContentView(C1244R.layout.ly_activity_mbti);
        this.rewardId = getIntent().getStringExtra("rewardId");
        this.interstitialId = getIntent().getStringExtra("interstitialId");
        this.nativeExpressId = getIntent().getStringExtra("nativeExpressId");
        this.userId = getIntent().getStringExtra("userId");
        this.rewardInterval = getIntent().getIntExtra("rewardInterval", 1);
        getQuestion();
        showInterstitial();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isReward) {
            this.isReward = false;
            if (this.index != this.fragments.size() - 1) {
                this.option += this.check + SymbolExpUtil.SYMBOL_COMMA;
                changeFragment(this.index + 1);
                return;
            }
            String str = this.option + this.check;
            this.option = str;
            this.resultFragment.setData(this.activity, str, this.nativeExpressId);
            changeFragment(this.resultFragment);
        }
    }

    public void showInterstitial() {
        this.cwInterstitial.loadAd(this.activity, this.interstitialId, new CJInterstitialListener() { // from class: cj.mobile.content.mbti.CJMBTIActivity.4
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
                CJMBTIActivity.this.cwInterstitial.showAd(CJMBTIActivity.this.activity);
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
            }
        });
    }

    public void showReward(int i, String str) {
        this.index = i;
        this.check = str;
        this.dialog.show();
        this.cwRewardVideo.setListener(this.rewardListener);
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

    public void changeFragment(Fragment fragment) {
        for (int i = 0; i < this.fragments.size(); i++) {
            if (this.fragments.get(i).isAdded() && this.fragments.get(i).isVisible()) {
                getSupportFragmentManager().beginTransaction().hide(this.fragments.get(i)).commit();
            }
        }
        getSupportFragmentManager().beginTransaction().add(C1244R.id.fl_mbti, fragment).commit();
    }
}
