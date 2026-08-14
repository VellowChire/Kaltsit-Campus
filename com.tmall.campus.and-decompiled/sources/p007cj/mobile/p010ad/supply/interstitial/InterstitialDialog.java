package p007cj.mobile.p010ad.supply.interstitial;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.HashMap;
import mtopsdk.security.util.SignConstants;
import p007cj.mobile.p010ad.supply.Bean;
import p007cj.mobile.p010ad.supply.SupplyUtil;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class InterstitialDialog extends Dialog {
    public Bean bean;
    public String cjPosId;

    /* JADX INFO: renamed from: iv */
    public ImageView f2449iv;
    public InterstitialListener listener;
    public String requestId;

    public InterstitialDialog(@NonNull Context context, Bean bean, String str, String str2, InterstitialListener interstitialListener) {
        super(context, C1244R.style.CJStyle_Dialog);
        this.bean = bean;
        this.cjPosId = str;
        this.requestId = str2;
        this.listener = interstitialListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void task(String str) {
        HashMap map = new HashMap();
        map.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, this.requestId);
        map.put("advId", this.cjPosId);
        map.put("userID", "");
        map.put("uid", this.bean.getUid());
        map.put("extend", "");
        HttpUtils.httpSupTask(getContext(), str, map);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_interstitial_dialog);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        this.f2449iv = (ImageView) findViewById(C1244R.id.iv_one);
        findViewById(C1244R.id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.interstitial.InterstitialDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InterstitialDialog.this.listener.onClose();
                InterstitialDialog.this.dismiss();
            }
        });
        SupplyUtil.setImage(getContext(), this.f2449iv, this.bean.getUrl());
        this.f2449iv.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.interstitial.InterstitialDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SupplyUtil.canClick(InterstitialDialog.this.bean.getTp())) {
                    SupplyUtil.openClick(InterstitialDialog.this.getContext(), InterstitialDialog.this.bean);
                    InterstitialDialog.this.task(HttpCommon.supClick);
                    InterstitialDialog.this.listener.onClick(InterstitialDialog.this.bean.getTp(), InterstitialDialog.this.bean.getT_url());
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        this.listener.onShow(this.bean.getTp(), this.bean.getT_url());
        task(HttpCommon.supShow);
    }
}
