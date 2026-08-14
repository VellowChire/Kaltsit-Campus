package com.taobao.login4android.qrcode;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.fragment.app.FragmentActivity;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.p022ui.BaseLoginFragment;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.navigation.NavigatorManager;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.utils.ImageUtil;
import com.ali.user.mobile.utils.LoadImageTask;
import com.ali.user.mobile.utils.MD5Util;
import com.ali.user.mobile.utils.NetworkUtil;
import com.ali.user.mobile.utils.ResourceUtil;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.login4android.UIDataComponent;
import com.taobao.login4android.UIHavanaComponent;
import com.taobao.login4android.qrcode.callback.ICallback;
import com.taobao.login4android.qrcode.data.GenQrData;
import com.taobao.login4android.qrcode.data.GenQrResponse;
import com.taobao.login4android.qrcode.data.QrCodeData;
import com.taobao.login4android.qrcode.data.QrCodeParam2;
import com.taobao.login4android.qrcode.result.LoginResult;
import com.taobao.login4android.qrcode.view.QrCodeView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class BaseQrLoginFragment extends BaseLoginFragment implements Handler.Callback {
    public static final int MESSAGE_GEN_QR_CODE_SUCCESS = 1103;
    public static final int MESSAGE_QR_CODE_INVALID = 1105;
    public static final int MESSAGE_QR_CODE_SCANED = 1106;
    public static final int MESSAGE_RE_GEN_QR_CODE = 1104;
    public static final String TAG = "Login.QrLogin";
    protected BitmapDrawable mBitmapDrawable;
    protected NoLeakHandler mHandler;
    protected boolean mHasToasted;
    protected QrCodeData mQrCodeData;
    protected int mQrCodeSize;
    protected long mQrCodeStartTime;
    protected QrCodeView mQrCodeView;
    protected LoginParam loginParam = null;
    protected HashMap<String, WeakReference<Bitmap>> mQrCodeImageCache = new HashMap<>(1);
    protected int qrMargin = 1;

    public void showDefaultQrCode() {
    }

    @UiThread
    public void showScaned() {
    }

    public void initParams() {
        Bundle arguments = getArguments();
        this.loginParam = null;
        if (arguments != null) {
            String str = (String) arguments.get(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
            arguments.putString(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, "");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.loginParam = (LoginParam) JSON.parseObject(str, LoginParam.class);
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return C2956R.layout.aliuser_new_qr_code_part;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initParams();
        this.mHandler = new NoLeakHandler(this);
        this.mAttachedActivity.supportTaobaoOrAlipay = true;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        super.initViews(view);
        QrCodeView qrCodeView = (QrCodeView) view.findViewById(C2956R.id.aliuser_login_qr_code);
        this.mQrCodeView = qrCodeView;
        qrCodeView.setOnClickListener(this);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NoLeakHandler noLeakHandler = this.mHandler;
        if (noLeakHandler != null) {
            noLeakHandler.setValid(true);
        }
        super.onResume();
        QrCodeData qrCodeData = this.mQrCodeData;
        if (qrCodeData != null && qrCodeData.isValid()) {
            showQrCodeEfficiently();
            qrCodeLogin(this.mQrCodeData);
        } else {
            genQrCode();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.mHasToasted = false;
        NoLeakHandler noLeakHandler = this.mHandler;
        if (noLeakHandler != null) {
            noLeakHandler.setValid(false);
        }
        UIDataComponent.getInstance().stopQrLogin();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        NoLeakHandler noLeakHandler = this.mHandler;
        if (noLeakHandler != null) {
            noLeakHandler.setValid(false);
            this.mHandler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
    }

    public void genQrCode() {
        this.mQrCodeStartTime = SystemClock.elapsedRealtime();
        if (getActivity() == null || !NetworkUtil.isNetworkConnected()) {
            toast(getString(C2956R.string.aliuser_network_error), 0);
            this.mQrCodeView.setEnabled(true);
        } else {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            UIHavanaComponent.genQrCode(genQrCodeParam(), new RpcRequestCallback() { // from class: com.taobao.login4android.qrcode.BaseQrLoginFragment.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ali.user.mobile.callback.RpcRequestCallback
                public void onSuccess(RpcResponse rpcResponse) {
                    if (rpcResponse != null) {
                        GenQrResponse genQrResponse = (GenQrResponse) rpcResponse;
                        T t = genQrResponse.returnValue;
                        if (t != 0 && !TextUtils.isEmpty(((GenQrData) t).qrCodeImgUrl)) {
                            BaseQrLoginFragment.this.mQrCodeData = new QrCodeData();
                            BaseQrLoginFragment baseQrLoginFragment = BaseQrLoginFragment.this;
                            QrCodeData qrCodeData = baseQrLoginFragment.mQrCodeData;
                            T t2 = genQrResponse.returnValue;
                            qrCodeData.qrCode = ((GenQrData) t2).token;
                            qrCodeData.qrCodeUrl = ((GenQrData) t2).qrCodeUrl;
                            qrCodeData.qrCodeImgUrl = ((GenQrData) t2).qrCodeImgUrl;
                            qrCodeData.cycleSecs = ((GenQrData) t2).pollMilliseconds;
                            if (baseQrLoginFragment.mHandler != null) {
                                TLogAdapter.m1844e(BaseQrLoginFragment.TAG, "genQrcode=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                BaseQrLoginFragment.this.mHandler.sendEmptyMessage(1103);
                            }
                            UserTrackAdapter.sendUT(BaseQrLoginFragment.this.getPageName(), "renderSuccess");
                            return;
                        }
                        BaseQrLoginFragment.this.showDefaultQrCode();
                    }
                }

                @Override // com.ali.user.mobile.callback.RpcRequestCallback
                public void onError(RpcResponse rpcResponse) {
                    TLogAdapter.m1844e(BaseQrLoginFragment.TAG, "reqFail" + rpcResponse.message);
                    String stringById = ResourceUtil.getStringById("passport_sdk_network_error");
                    if (!TextUtils.isEmpty(rpcResponse.message)) {
                        stringById = rpcResponse.message;
                    }
                    BaseQrLoginFragment.this.toast(stringById, 0);
                    BaseQrLoginFragment.this.showDefaultQrCode();
                }
            });
        }
    }

    public QrCodeParam2 genQrCodeParam() {
        QrCodeParam2 qrCodeParam2 = new QrCodeParam2();
        qrCodeParam2.qrCodeSize = this.mQrCodeSize;
        return qrCodeParam2;
    }

    @UiThread
    public void showRefresh() {
        QrCodeView qrCodeView = this.mQrCodeView;
        if (qrCodeView != null) {
            qrCodeView.setIcon(getRefreshIcon());
            this.mQrCodeView.setText(C2956R.string.passport_ott_refresh_qr_code);
            this.mQrCodeView.setSuccessVisible(8);
            this.mQrCodeView.showPrompt(true);
            this.mQrCodeView.setEnabled(true);
            this.mQrCodeView.requestFocus();
        }
    }

    @UiThread
    public void showReGenQrCode() {
        QrCodeView qrCodeView = this.mQrCodeView;
        if (qrCodeView != null) {
            qrCodeView.setIcon(getRefreshIcon());
            this.mQrCodeView.setText(C2956R.string.passport_ott_re_gen_qr_code);
            this.mQrCodeView.setSuccessVisible(8);
            this.mQrCodeView.showPrompt(true);
            this.mQrCodeView.setEnabled(true);
        }
    }

    public void showQrCodeEfficiently() {
        QrCodeData qrCodeData = this.mQrCodeData;
        final String str = qrCodeData.qrCodeUrl;
        final String str2 = qrCodeData.qrCodeImgUrl;
        WeakReference<Bitmap> weakReference = this.mQrCodeImageCache.get(str);
        Bitmap bitmap = weakReference != null ? weakReference.get() : null;
        if (bitmap != null) {
            this.mQrCodeView.showPrompt(false);
            this.mQrCodeView.setSuccessVisible(8);
            this.mQrCodeView.setEnabled(false);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
            this.mBitmapDrawable = bitmapDrawable;
            this.mQrCodeView.setQrCodeBitmapDrawable(bitmapDrawable);
            return;
        }
        if (this.mQrCodeSize > 0) {
            showQrCode(str, str2);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getWindow().getDecorView().post(new Runnable() { // from class: com.taobao.login4android.qrcode.BaseQrLoginFragment.2
                @Override // java.lang.Runnable
                public void run() {
                    BaseQrLoginFragment.this.mQrCodeView.post(new Runnable() { // from class: com.taobao.login4android.qrcode.BaseQrLoginFragment.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseQrLoginFragment baseQrLoginFragment = BaseQrLoginFragment.this;
                            baseQrLoginFragment.mQrCodeSize = baseQrLoginFragment.mQrCodeView.getWidth();
                            RunnableC206592 runnableC206592 = RunnableC206592.this;
                            BaseQrLoginFragment.this.showQrCode(str, str2);
                        }
                    });
                }
            });
        }
    }

    public void showQrCode(final String str, final String str2) {
        if (this.mQrCodeView == null) {
            TLogAdapter.m1848w(TAG, "showQrCode fail");
            return;
        }
        if (TextUtils.isEmpty(str) || str.equals(this.mQrCodeView.getTag()) || TextUtils.isEmpty(str2)) {
            TLogAdapter.m1844e(TAG, "showQrCode failed, aQrCodeStr = " + str + ",tag=" + this.mQrCodeView.getTag() + ", qrCodeImgUrl= " + str2);
            return;
        }
        if (this.mQrCodeSize <= 0) {
            this.mQrCodeSize = this.mQrCodeView.getWidth();
        }
        TLogAdapter.m1844e(TAG, "QrWidth=" + this.mQrCodeData);
        this.mQrCodeView.post(new Runnable() { // from class: com.taobao.login4android.qrcode.BaseQrLoginFragment.3
            @Override // java.lang.Runnable
            public void run() {
                BaseQrLoginFragment.this.mQrCodeView.showPrompt(false);
                BaseQrLoginFragment.this.mQrCodeView.setSuccessVisible(8);
                BaseQrLoginFragment.this.mQrCodeView.setEnabled(false);
                BaseQrLoginFragment.this.mQrCodeView.setTag(str);
                Bitmap bitmapFromMemoryCache = ImageUtil.getBitmapFromMemoryCache(MD5Util.getMD5(str2));
                if (bitmapFromMemoryCache != null) {
                    BaseQrLoginFragment.this.mQrCodeView.setQrCodeBitmap(bitmapFromMemoryCache);
                } else {
                    new LoadImageTask(DataProviderFactory.getApplicationContext(), BaseQrLoginFragment.this.mQrCodeView, "HeadImages", 200).execute(str2);
                }
            }
        });
        recycleBitmap();
    }

    public void recycleBitmap() {
        Iterator<String> it = this.mQrCodeImageCache.keySet().iterator();
        while (it.hasNext()) {
            WeakReference<Bitmap> weakReference = this.mQrCodeImageCache.get(it.next());
            if (weakReference != null) {
                weakReference.clear();
            }
        }
        this.mQrCodeImageCache.clear();
    }

    public void qrCodeLogin(QrCodeData qrCodeData) {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || isDetached()) {
            return;
        }
        if (!NetworkUtil.isNetworkConnected() && !this.mHasToasted) {
            this.mHasToasted = true;
            toast(getString(C2956R.string.aliuser_network_error), 0);
        } else {
            if (this.mQrCodeView == null || qrCodeData == null) {
                return;
            }
            UIDataComponent uIDataComponent = UIDataComponent.getInstance();
            String str = qrCodeData.qrCode;
            int i = this.mQrCodeData.cycleSecs;
            uIDataComponent.qrLogin(str, i >= 2000 ? i : C3774b.f5560a, new ICallback<LoginResult>() { // from class: com.taobao.login4android.qrcode.BaseQrLoginFragment.4
                @Override // com.taobao.login4android.qrcode.callback.ICallback
                public void onSuccess(@NonNull LoginResult loginResult) {
                    UserTrackAdapter.sendUT(BaseQrLoginFragment.this.getPageName(), "qrLoginSuccess");
                }

                @Override // com.taobao.login4android.qrcode.callback.ICallback
                public void onFailure(@NonNull LoginResult loginResult) {
                    BaseQrLoginFragment.this.handleQrLoginFail(loginResult);
                }

                @Override // com.taobao.login4android.qrcode.callback.ICallback
                public void onScaned(LoginResult loginResult) {
                    BaseQrLoginFragment.this.handleQrScaned(loginResult);
                    UserTrackAdapter.sendUT(BaseQrLoginFragment.this.getPageName(), "qrCodeScaned");
                }
            });
        }
    }

    public void handleQrScaned(LoginResult loginResult) {
        NoLeakHandler noLeakHandler = this.mHandler;
        if (noLeakHandler != null) {
            noLeakHandler.sendEmptyMessage(1106);
        }
    }

    public void handleQrLoginFail(@NonNull LoginResult loginResult) {
        int resultCode = loginResult.getResultCode();
        String actionType = loginResult.getActionType();
        if (-105 != resultCode) {
            this.mQrCodeData = null;
            if ("H5".equals(actionType)) {
                NavigatorManager.getInstance().navToWebViewPage(this.mAttachedActivity, loginResult.getUrl(), new LoginParam(), loginResult.getLoginData());
            } else {
                NoLeakHandler noLeakHandler = this.mHandler;
                if (noLeakHandler != null) {
                    noLeakHandler.sendEmptyMessage(1105);
                }
            }
        }
        TLogAdapter.m1848w(TAG, "QrCodeLogin fail resultCode" + resultCode + ",resultMsg=" + loginResult.getResultMsg());
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mBitmapDrawable = null;
        this.mQrCodeData = null;
        recycleBitmap();
        UIDataComponent.getInstance().stopQrLogin();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1103:
                QrCodeData qrCodeData = this.mQrCodeData;
                if (qrCodeData != null) {
                    showQrCode(qrCodeData.qrCodeUrl, qrCodeData.qrCodeImgUrl);
                    qrCodeLogin(this.mQrCodeData);
                }
                break;
            case 1104:
                genQrCode();
                break;
            case 1105:
                showRefresh();
                break;
            case 1106:
                showScaned();
                break;
        }
        return false;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        QrCodeView qrCodeView = this.mQrCodeView;
        if (qrCodeView == view) {
            qrCodeView.setEnabled(false);
            this.mQrCodeView.setIcon(getRefreshIcon());
            this.mQrCodeView.startAnimation();
            genQrCode();
            addControl("refresh");
            return;
        }
        super.onClick(view);
    }

    public int getRefreshIcon() {
        return C2956R.drawable.aliuser_refresh_icon;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menu.clear();
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageName() {
        return "Page_qr_login";
    }
}
