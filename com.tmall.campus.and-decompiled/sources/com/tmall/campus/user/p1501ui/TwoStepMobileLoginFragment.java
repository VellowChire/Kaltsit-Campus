package com.tmall.campus.user.p1501ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.login.p022ui.AliUserTwoStepMobileLoginFragment;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.register.ProtocolModel;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.mobile.utils.ProtocolHelper;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.permission.PrivacyLinkProvider;
import com.tmall.campus.user.R$id;
import com.tmall.campus.user.R$layout;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserTracker;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.StatusBarUtil;
import com.unionpay.tsmservice.mini.data.Constant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TwoStepMobileLoginFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0005¢\u0006\u0002\u0010\u0003JD\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u001c\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\u0012\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0015H\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0015H\u0016J\"\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010(\u001a\u00020\u0005H\u0016J\b\u0010)\u001a\u00020\u0005H\u0014J\b\u0010*\u001a\u00020\u0005H\u0002J\b\u0010+\u001a\u00020\u0005H\u0014¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/user/ui/TwoStepMobileLoginFragment;", "Lcom/ali/user/mobile/login/ui/AliUserTwoStepMobileLoginFragment;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "()V", "alert", "", "title", "", "msg", "positive", "positiveListener", "Landroid/content/DialogInterface$OnClickListener;", "negative", "negativeListener", "checkSignInable", "editText", "Landroid/widget/EditText;", "generateProtocol", "mOneKeyProtocolTitle", "mOneKeyProtocolUrl", "getLayoutContent", "", "getPageName", "getRrotocolFragment", "Lcom/taobao/login4android/ui/TaobaoRegProtocolDialogFragment;", "hideKeyBoard", "v", "Landroid/view/View;", "initNavigator", "view", "initViews", "keyBoardHide", "height", "keyBoardShow", "onActivityResult", "requestCode", Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", AtomString.ATOM_EXT_onClick, "onResume", "onSendSMSAction", "registerKeyBoardChangeListener", "resizeMobileETPadding", "Companion", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTwoStepMobileLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwoStepMobileLoginFragment.kt\ncom/tmall/campus/user/ui/TwoStepMobileLoginFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n"})
public final class TwoStepMobileLoginFragment extends AliUserTwoStepMobileLoginFragment implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {
    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment
    public void resizeMobileETPadding() {
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserTwoStepMobileLoginFragment, com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return R$layout.fragment_mobile_login_two_step;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mMobileET.setEnabled(true);
        this.mMobileET.clearFocus();
        this.mMobileET.setOnKeyListener(new View.OnKeyListener() { // from class: com.tmall.campus.user.ui.TwoStepMobileLoginFragment.onResume.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(@Nullable View v, int keyCode, @Nullable KeyEvent event) {
                if (keyCode != 66) {
                    return false;
                }
                TwoStepMobileLoginFragment.this.hideKeyBoard(v);
                return true;
            }
        });
        registerKeyBoardChangeListener();
    }

    public final void hideKeyBoard(View v) {
        if (getActivity() != null) {
            this.mMobileET.clearFocus();
            Object systemService = requireActivity().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(v != null ? v.getWindowToken() : null, 2);
        }
    }

    private final void registerKeyBoardChangeListener() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        new SoftKeyBoardHelper(fragmentActivityRequireActivity).setListener(this);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void generateProtocol(@Nullable String mOneKeyProtocolTitle, @Nullable String mOneKeyProtocolUrl) {
        try {
            ProtocolModel protocolModel = ProtocolHelper.getProtocolModel(getActivity(), mOneKeyProtocolTitle, mOneKeyProtocolUrl, !this.isHistoryMode);
            Context context = getContext();
            protocolModel.protocolItems.remove(context != null ? context.getString(R$string.aliuser_alipay_protocal) : null);
            Map<String, String> protocolItems = protocolModel.protocolItems;
            Intrinsics.checkNotNullExpressionValue(protocolItems, "protocolItems");
            String string = getString(R$string.aliuser_tb_protocal);
            PrivacyLinkProvider privacyLinkProvider = PrivacyLinkProvider.INSTANCE;
            protocolItems.put(string, privacyLinkProvider.getUserServiceLink());
            Map<String, String> protocolItems2 = protocolModel.protocolItems;
            Intrinsics.checkNotNullExpressionValue(protocolItems2, "protocolItems");
            protocolItems2.put(getString(R$string.aliuser_policy_protocal), privacyLinkProvider.getPrivacyLink());
            ProtocolHelper.generateProtocol(protocolModel, this.mAttachedActivity, this.mProtocolTV, getPageName(), getPageSpm(), false);
        } catch (Exception unused) {
            super.generateProtocol(mOneKeyProtocolTitle, mOneKeyProtocolUrl);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    @NotNull
    public TaobaoRegProtocolDialogFragment getRrotocolFragment() {
        return new RegProtocolDialogFragment();
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.base.BaseView
    public void alert(@Nullable String title, @Nullable String msg, @Nullable String positive, @Nullable final DialogInterface.OnClickListener positiveListener, @Nullable String negative, @Nullable final DialogInterface.OnClickListener negativeListener) {
        ConfirmDialog confirmDialogCreate = ConfirmDialog.INSTANCE.create(title, msg, positive, negative);
        confirmDialogCreate.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.user.ui.TwoStepMobileLoginFragment.alert.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    DialogInterface.OnClickListener onClickListener = positiveListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(null, 0);
                        return;
                    }
                    return;
                }
                DialogInterface.OnClickListener onClickListener2 = negativeListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(null, 0);
                }
            }
        });
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        confirmDialogCreate.show(parentFragmentManager, "TwoStepMobileLoginFragment");
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserTwoStepMobileLoginFragment, com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment
    public void checkSignInable(@Nullable EditText editText) {
        super.checkSignInable(editText);
        if (editText == null) {
            return;
        }
        this.mLoginBtn.setEnabled(isMobileValid(editText.getText().toString()));
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment
    public void onSendSMSAction() {
        super.onSendSMSAction();
        UserTracker userTracker = UserTracker.INSTANCE;
        String[] strArr = new String[1];
        String str = this.mCurrentAccount;
        if (str == null) {
            str = "";
        } else {
            Intrinsics.checkNotNull(str);
        }
        strArr[0] = str;
        userTracker.reportLogin(1001, strArr);
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        hideKeyBoard(this.mMobileET);
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserTwoStepMobileLoginFragment, com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initViews(view);
        this.mMobileET.setText("");
        initNavigator(view);
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R$id.aliuser_region_tv) {
            Intent intent = new Intent(this.mAttachedActivity, (Class<?>) CAliUserRegisterChoiceRegionActivity.class);
            intent.putExtra("from_login", true);
            intent.putExtra("current_Region", this.mRegionInfo);
            this.mAttachedActivity.startActivityForResult(intent, 2001);
            return;
        }
        super.onClick(v);
    }

    public final void initNavigator(View view) {
        ImageView imageView = (ImageView) view.findViewById(R$id.navigator_iv);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        marginLayoutParams.topMargin = statusBarUtil.getStatusBarHeight(fragmentActivityRequireActivity);
        imageView.setLayoutParams(marginLayoutParams);
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 2001 && resultCode == -1) {
            RegionInfo regionInfo = data != null ? (RegionInfo) data.getParcelableExtra(RegistConstants.REGION_INFO) : null;
            if (regionInfo != null && !Intrinsics.areEqual(regionInfo, this.mRegionInfo)) {
                this.mMobileET.setText("");
                this.mMobileET.requestFocus();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    @NotNull
    public String getPageName() {
        return "Page_MobileLogin";
    }
}
