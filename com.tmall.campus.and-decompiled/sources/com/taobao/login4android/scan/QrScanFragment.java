package com.taobao.login4android.scan;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.BaseLogonFragment;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.scan.impl.ScanServiceImpl;
import com.ali.user.mobile.scan.model.CommonScanParam;
import com.ali.user.mobile.scan.model.CommonScanResponse;
import com.ali.user.mobile.scan.model.CommonScanResult;
import com.ali.user.mobile.utils.BundleUtil;
import com.ali.user.mobile.utils.LoadImageTask;
import com.taobao.android.tlog.protocol.Constants;
import com.taobao.login4android.Login;

/* JADX INFO: loaded from: classes6.dex */
public class QrScanFragment extends BaseLogonFragment implements View.OnClickListener {
    public static final String TAG = "login.qrScanFragment";
    protected FragmentActivity mAttachedActivity;
    protected Button mCancelButton;
    protected Button mConfirmButton;
    protected String mConfirmMsg;
    protected ImageView mHintImageView;
    protected String mScanKey;
    protected TextView mScanSubTitleView;
    protected TextView mScanTitleTextView;
    protected int mSessionExpiredCount = 0;
    protected String mUrl;

    public boolean handleIntercept(CommonScanResponse commonScanResponse) {
        return false;
    }

    @Override // com.ali.user.mobile.base.BaseLogonFragment, com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Login.checkSessionValid()) {
            return;
        }
        Login.login(true);
    }

    public void initParams() {
        FragmentActivity fragmentActivity;
        try {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.mUrl = (String) arguments.get(LoginConstant.SCAN_KEY);
            }
            if (!TextUtils.isEmpty(this.mUrl) || (fragmentActivity = this.mAttachedActivity) == null) {
                return;
            }
            fragmentActivity.finish();
        } catch (Throwable unused) {
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        TLogAdapter.m1843d(TAG, "onAttach");
        super.onAttach(activity);
        this.mAttachedActivity = (QrScanActivity) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        TLogAdapter.m1843d(TAG, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_CREATED);
        super.onActivityCreated(bundle);
        drawView();
    }

    public void drawView() {
        this.mHintImageView.setImageResource(getHitImageResource());
        if (this.mUrl != null) {
            CommonScanParam commonScanParam = getCommonScanParam();
            if (commonScanParam == null) {
                toast(this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_network_error), 0);
            } else {
                ScanServiceImpl.getInstance().commonScanWithRemoteBiz(commonScanParam, new RpcRequestCallback() { // from class: com.taobao.login4android.scan.QrScanFragment.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ali.user.mobile.callback.RpcRequestCallback
                    public void onSuccess(RpcResponse rpcResponse) {
                        FragmentActivity fragmentActivity = QrScanFragment.this.mAttachedActivity;
                        if (fragmentActivity == null || fragmentActivity.isFinishing() || rpcResponse == null) {
                            return;
                        }
                        CommonScanResponse commonScanResponse = (CommonScanResponse) rpcResponse;
                        int i = commonScanResponse.code;
                        if (i != 3000) {
                            if (i == 14034) {
                                QrScanFragment.this.handleSessionExpired();
                                return;
                            }
                            if ("H5".equals(commonScanResponse.actionType)) {
                                QrScanFragment.this.handleH5(commonScanResponse);
                                return;
                            }
                            if (QrScanFragment.this.handleIntercept(commonScanResponse)) {
                                return;
                            }
                            if (!TextUtils.isEmpty(commonScanResponse.message)) {
                                QrScanFragment.this.alertMessage(commonScanResponse);
                                return;
                            } else {
                                QrScanFragment qrScanFragment = QrScanFragment.this;
                                qrScanFragment.toast(qrScanFragment.mAttachedActivity.getResources().getString(C2956R.string.aliuser_network_error), 0);
                                return;
                            }
                        }
                        T t = commonScanResponse.returnValue;
                        if (t != 0) {
                            String str = ((CommonScanResult) t).titleMsg;
                            String str2 = ((CommonScanResult) t).subTitleMsg;
                            QrScanFragment.this.mConfirmMsg = ((CommonScanResult) t).confirmMsg;
                            if (!TextUtils.isEmpty(str)) {
                                QrScanFragment.this.mScanTitleTextView.setText(str);
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                QrScanFragment.this.mScanSubTitleView.setText(str2);
                            }
                            QrScanFragment qrScanFragment2 = QrScanFragment.this;
                            qrScanFragment2.mScanSubTitleView.setTextColor(qrScanFragment2.mAttachedActivity.getResources().getColor(QrScanFragment.this.getSubTitleTextColor(!TextUtils.isEmpty(r2.mConfirmMsg))));
                            QrScanFragment.this.updateLogo(((CommonScanResult) commonScanResponse.returnValue).logoUrl);
                            return;
                        }
                        QrScanFragment qrScanFragment3 = QrScanFragment.this;
                        qrScanFragment3.toast(qrScanFragment3.mAttachedActivity.getResources().getString(C2956R.string.aliuser_network_error), 0);
                    }

                    @Override // com.ali.user.mobile.callback.RpcRequestCallback
                    public void onError(RpcResponse rpcResponse) {
                        QrScanFragment.this.onRequestError(rpcResponse);
                    }
                });
            }
        }
    }

    private CommonScanParam getCommonScanParam() {
        Bundle bundleSerialBundle;
        CommonScanParam commonScanParam = new CommonScanParam();
        commonScanParam.appName = DataProviderFactory.getDataProvider().getAppkey();
        commonScanParam.havanaId = Login.getUserId();
        commonScanParam.sid = Login.getSid();
        commonScanParam.currentSite = Login.getLoginSite();
        if (TextUtils.isEmpty(this.mUrl)) {
            return null;
        }
        if (TextUtils.isEmpty(this.mScanKey) && (bundleSerialBundle = BundleUtil.serialBundle(Uri.parse(this.mUrl).getQuery())) != null) {
            this.mScanKey = bundleSerialBundle.getString("lgToken");
        }
        commonScanParam.key = this.mScanKey;
        return commonScanParam;
    }

    public void updateLogo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new LoadImageTask(this.mAttachedActivity.getApplicationContext(), this.mHintImageView, "LogoImages", 800).execute(str);
    }

    public int getHitImageResource() {
        return C2956R.drawable.aliuser_scan_default_bg;
    }

    public int getSubTitleTextColor(boolean z) {
        if (z) {
            return C2956R.color.aliuser_cancel_red;
        }
        return C2956R.color.aliuser_color_ccc;
    }

    public void handleSessionExpired() {
        int i = this.mSessionExpiredCount + 1;
        this.mSessionExpiredCount = i;
        if (i <= 20) {
            Login.login(true);
        } else {
            alertMessage(this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_login_exception));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alertMessage(CommonScanResponse commonScanResponse) {
        if (commonScanResponse == null || TextUtils.isEmpty(commonScanResponse.message)) {
            return;
        }
        alertMessage(commonScanResponse.message);
    }

    private void alertMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        alert("", str, this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_confirm), new DialogInterface.OnClickListener() { // from class: com.taobao.login4android.scan.QrScanFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                QrScanFragment.this.mAttachedActivity.finish();
            }
        }, null, null);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(getLayoutContent(), viewGroup, false);
        initViews(viewInflate);
        initParams();
        return viewInflate;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        TLogAdapter.m1843d(TAG, "initViews");
        Button button = (Button) view.findViewById(C2956R.id.aliuser_scan_confirmButton);
        this.mConfirmButton = button;
        button.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C2956R.id.aliuser_scan_cancelButton);
        this.mCancelButton = button2;
        button2.setOnClickListener(this);
        this.mHintImageView = (ImageView) view.findViewById(C2956R.id.aliuser_scan_bg_imageview);
        this.mScanTitleTextView = (TextView) view.findViewById(C2956R.id.aliuser_scan_textview);
        this.mScanSubTitleView = (TextView) view.findViewById(C2956R.id.aliuser_scan_subTitleTextView);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return C2956R.layout.ali_user_scan_fragment;
    }

    @Override // com.ali.user.mobile.base.BaseLogonFragment
    public void doWhenReceiveSuccess() {
        drawView();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C2956R.id.aliuser_scan_confirmButton) {
            UserTrackAdapter.sendControlUT(getPageName(), "Confirm_Click");
            if (TextUtils.isEmpty(this.mConfirmMsg)) {
                handleConfirm();
                return;
            } else {
                alert("", this.mConfirmMsg, this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_confirm), new DialogInterface.OnClickListener() { // from class: com.taobao.login4android.scan.QrScanFragment.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        QrScanFragment.this.handleConfirm();
                    }
                }, this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_cancel), new DialogInterface.OnClickListener() { // from class: com.taobao.login4android.scan.QrScanFragment.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        QrScanFragment.this.dismissAlertDialog();
                    }
                });
                return;
            }
        }
        if (id == C2956R.id.aliuser_scan_cancelButton) {
            UserTrackAdapter.sendControlUT(getPageName(), "Cancel_Click");
            handleBack();
        }
    }

    public void handleConfirm() {
        ScanServiceImpl.getInstance().commonConfirmWithRemoteBiz(getCommonScanParam(), new RpcRequestCallback() { // from class: com.taobao.login4android.scan.QrScanFragment.5
            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onSuccess(RpcResponse rpcResponse) {
                FragmentActivity fragmentActivity = QrScanFragment.this.mAttachedActivity;
                if (fragmentActivity == null || fragmentActivity.isFinishing() || rpcResponse == null) {
                    return;
                }
                CommonScanResponse commonScanResponse = (CommonScanResponse) rpcResponse;
                int i = commonScanResponse.code;
                if (i == 3000) {
                    QrScanFragment.this.mAttachedActivity.setResult(-1);
                    QrScanFragment.this.mAttachedActivity.finish();
                    return;
                }
                if (i == 14034) {
                    QrScanFragment.this.handleSessionExpired();
                    return;
                }
                if ("H5".equals(commonScanResponse.actionType)) {
                    QrScanFragment.this.handleH5(commonScanResponse);
                    return;
                }
                if (QrScanFragment.this.handleIntercept(commonScanResponse)) {
                    return;
                }
                if (!TextUtils.isEmpty(commonScanResponse.message)) {
                    QrScanFragment.this.alertMessage(commonScanResponse);
                } else {
                    QrScanFragment qrScanFragment = QrScanFragment.this;
                    qrScanFragment.toast(qrScanFragment.mAttachedActivity.getResources().getString(C2956R.string.aliuser_network_error), 0);
                }
            }

            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onError(RpcResponse rpcResponse) {
                QrScanFragment.this.onRequestError(rpcResponse);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handleH5(CommonScanResponse commonScanResponse) {
        T t = commonScanResponse.returnValue;
        if (t != 0) {
            if (!TextUtils.isEmpty(((CommonScanResult) t).h5Url)) {
                Login.openUrl(this.mAttachedActivity, ((CommonScanResult) commonScanResponse.returnValue).h5Url);
                this.mAttachedActivity.finish();
                return;
            } else if (!TextUtils.isEmpty(commonScanResponse.message)) {
                alertMessage(commonScanResponse);
                return;
            } else {
                toast(this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_network_error), 0);
                return;
            }
        }
        toast(this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_network_error), 0);
    }

    public void onRequestError(RpcResponse rpcResponse) {
        FragmentActivity fragmentActivity = this.mAttachedActivity;
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        if (rpcResponse instanceof CommonScanResponse) {
            CommonScanResponse commonScanResponse = (CommonScanResponse) rpcResponse;
            if (!TextUtils.isEmpty(commonScanResponse.message)) {
                alertMessage(commonScanResponse);
                return;
            } else {
                toast(this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_network_error), 0);
                return;
            }
        }
        toast(this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_network_error), 0);
    }

    public void handleBack() {
        ScanServiceImpl.getInstance().commonCancelWithRemoteBiz(getCommonScanParam(), new RpcRequestCallback() { // from class: com.taobao.login4android.scan.QrScanFragment.6
            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onSuccess(RpcResponse rpcResponse) {
                FragmentActivity fragmentActivity = QrScanFragment.this.mAttachedActivity;
                if (fragmentActivity == null || fragmentActivity.isFinishing()) {
                    return;
                }
                QrScanFragment.this.mAttachedActivity.finish();
            }

            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onError(RpcResponse rpcResponse) {
                onSuccess(rpcResponse);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        UserTrackAdapter.updatePageName(getActivity(), getPageName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        UserTrackAdapter.pageDisAppear(getActivity());
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageName() {
        return "Page_LoginConfirm";
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public boolean onBackPressed() {
        handleBack();
        return true;
    }

    @Override // com.ali.user.mobile.base.BaseLogonFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mHintImageView = null;
    }
}
