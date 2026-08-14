package p007cj.mobile.p010ad.supply.splash;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.HashMap;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;
import p007cj.mobile.p010ad.supply.Bean;
import p007cj.mobile.p010ad.supply.SupplyCommon;
import p007cj.mobile.p010ad.supply.SupplyUtil;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class Splash {
    public Bean bean;
    public String cjPosId;
    public String code;
    public Context context;
    public SplashListener listener;
    public String message;
    public String requestId;
    public View splashView;
    public TextView tvTime;
    public int time = 5;
    public Runnable run = new Runnable() { // from class: cj.mobile.ad.supply.splash.Splash.6
        @Override // java.lang.Runnable
        public void run() {
            Splash.access$910(Splash.this);
            if (Splash.this.time <= 0) {
                Splash.this.listener.onClose();
                Splash.this.handler.removeCallbacks(this);
                return;
            }
            Splash.this.tvTime.setText("跳过 " + Splash.this.time + "s");
            Splash.this.handler.postDelayed(this, 1000L);
        }
    };
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.supply.splash.Splash.7
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 100) {
                Splash splash = Splash.this;
                splash.getSplashView(splash.context);
            } else {
                if (i != 101) {
                    return;
                }
                Splash.this.listener.onError(Splash.this.code, Splash.this.message);
            }
        }
    };

    public static /* synthetic */ int access$910(Splash splash) {
        int i = splash.time;
        splash.time = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void task(String str) {
        HashMap map = new HashMap();
        map.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, this.requestId);
        map.put("advId", this.cjPosId);
        map.put("userID", "");
        map.put("uid", this.bean.getUid());
        map.put("extend", "");
        HttpUtils.httpSupTask(this.context, str, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toJson(Context context, String str, SplashListener splashListener) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("code") == 1) {
            this.bean = SupplyCommon.toBean(jSONObject.optJSONObject("data"));
            this.handler.sendEmptyMessage(100);
            return;
        }
        this.code = "" + jSONObject.optInt("code");
        this.message = jSONObject.optString("message");
        this.handler.sendEmptyMessage(101);
    }

    public void getSplashView(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.ly_sup_splash, (ViewGroup) null);
        this.splashView = viewInflate;
        ImageView imageView = (ImageView) viewInflate.findViewById(C1244R.id.iv_one);
        TextView textView = (TextView) this.splashView.findViewById(C1244R.id.tv_click);
        textView.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.splash.Splash.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SupplyUtil.canClick(Splash.this.bean.getTp())) {
                    Splash.this.listener.onClick(Splash.this.bean.getTp(), Splash.this.bean.getT_url());
                    Splash.this.task(HttpCommon.supClick);
                    SupplyUtil.openClick(context, Splash.this.bean);
                }
            }
        });
        if (this.bean.getTp() == 3) {
            textView.setText("点击了解更多内容");
        }
        this.splashView.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.splash.Splash.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SupplyUtil.canClick(Splash.this.bean.getTp())) {
                    Splash.this.listener.onClick(Splash.this.bean.getTp(), Splash.this.bean.getT_url());
                    Splash.this.task(HttpCommon.supClick);
                    SupplyUtil.openClick(context, Splash.this.bean);
                }
            }
        });
        TextView textView2 = (TextView) this.splashView.findViewById(C1244R.id.tv_time);
        this.tvTime = textView2;
        textView2.getBackground().setAlpha(125);
        if (context != null && context.getApplicationContext() != null) {
            SupplyUtil.setImage(context.getApplicationContext(), imageView, this.bean.getUrl());
        }
        this.tvTime.setText("跳过 " + this.time + "s");
        this.tvTime.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.splash.Splash.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Splash.this.listener.onClose();
                Splash.this.handler.removeCallbacks(Splash.this.run);
            }
        });
        this.listener.onLoad();
    }

    public void loadSplash(final Context context, String str, String str2, final SplashListener splashListener) {
        this.requestId = str2;
        this.listener = splashListener;
        this.context = context;
        this.cjPosId = str;
        this.time = 5;
        HashMap map = new HashMap();
        map.put("rid", str2);
        map.put("adType", Integer.valueOf(AdType.Splash));
        map.put("appKey", Common.appKey);
        map.put("adKey", str);
        map.put("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        HttpUtils.httpPost(context, HttpCommon.supMat, map, new HttpCallback() { // from class: cj.mobile.ad.supply.splash.Splash.1
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                Splash.this.code = "1001";
                Splash.this.message = "网络获取失败";
                Splash.this.handler.sendEmptyMessage(101);
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str3) {
                LogUtils.logV("supply-splash-http", str3);
                try {
                    Splash.this.toJson(context, str3, splashListener);
                } catch (Exception unused) {
                    Splash.this.code = "1002";
                    Splash.this.message = "数据解析错误";
                    Splash.this.handler.sendEmptyMessage(101);
                }
            }
        });
    }

    public void show(ViewGroup viewGroup) {
        View view = this.splashView;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: cj.mobile.ad.supply.splash.Splash.5
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (Splash.this.splashView.getLocalVisibleRect(new Rect())) {
                        Splash.this.listener.onShow(Splash.this.bean.getTp(), Splash.this.bean.getT_url());
                        Splash.this.task(HttpCommon.supShow);
                        Splash.this.handler.postDelayed(Splash.this.run, 1000L);
                        Splash.this.splashView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
            viewGroup.removeAllViews();
            viewGroup.addView(this.splashView);
        }
    }
}
