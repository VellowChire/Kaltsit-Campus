package com.taobao.login4android.p1471ui;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.dataprovider.StringOrangeResult;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.register.ProtocolModel;
import com.ali.user.mobile.utils.ElderUtil;
import com.ali.user.mobile.utils.ProtocolHelper;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TaobaoRegProtocolDialogFragment extends DialogFragment {
    protected View aliuser_protocal_inset_ll;
    private Activity mAttachedActivity;
    protected View.OnClickListener mCancelListener;
    protected TextView mContentTV;
    protected CharSequence mContextText;
    protected String mLogoUrl;
    protected View.OnClickListener mNagetiveListener;
    protected String mNegativeBtnText;
    protected String mOneKeyProtocol;
    protected String mOneKeyProtocolUrl;
    protected String mPageSpm;
    protected View.OnClickListener mPositiveListener;
    protected String mPostiveBtnText;
    protected TextView mTitleTV;
    protected CharSequence mTitleText;
    protected boolean needAdaptElder;
    protected boolean useOrangeColor;
    protected boolean negativeVisible = true;
    public boolean contentVisible = true;
    protected int height = 0;
    protected String mPageName = UTConstans.PageName.UT_PAGE_ONEKEY_REG_NEW;
    protected boolean first = false;

    public void initViews(View view) {
    }

    public void setNegativeVisible(boolean z) {
        this.negativeVisible = z;
    }

    public String getLogoUrl() {
        return this.mLogoUrl;
    }

    public void setLogoUrl(String str) {
        this.mLogoUrl = str;
    }

    public boolean isNeedAdaptElder() {
        return this.needAdaptElder;
    }

    public void setNeedAdaptElder(boolean z) {
        this.needAdaptElder = z;
    }

    public void setPageNameSpm(String str, String str2) {
        this.mPageName = str;
        this.mPageSpm = str2;
    }

    public void setFirst(boolean z) {
        this.first = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mAttachedActivity = activity;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C2956R.style.AliUserDialogTheme);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i = (int) (this.height * displayMetrics.density);
            Window window = dialog.getWindow();
            int i2 = (int) (((double) displayMetrics.widthPixels) * 0.78d);
            if (this.height == 0) {
                i = -2;
            }
            window.setLayout(i2, i);
        }
    }

    public int getLayoutContent() {
        return C2956R.layout.aliuser_reg_protocol_dialog;
    }

    public void setUseOrangeColor(boolean z) {
        this.useOrangeColor = z;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View viewInflate = layoutInflater.inflate(getLayoutContent(), viewGroup);
        View viewFindViewById = viewInflate.findViewById(C2956R.id.aliuser_protocal_inset_ll);
        this.aliuser_protocal_inset_ll = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.login4android.ui.TaobaoRegProtocolDialogFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TaobaoRegProtocolDialogFragment taobaoRegProtocolDialogFragment = TaobaoRegProtocolDialogFragment.this;
                    View.OnClickListener onClickListener = taobaoRegProtocolDialogFragment.mCancelListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    View.OnClickListener onClickListener2 = taobaoRegProtocolDialogFragment.mNagetiveListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                }
            });
        }
        TextView textView = (TextView) viewInflate.findViewById(C2956R.id.aliuser_operation_tip);
        this.mTitleTV = textView;
        if (textView != null) {
            textView.setMovementMethod(ScrollingMovementMethod.getInstance());
            if (!TextUtils.isEmpty(this.mTitleText)) {
                this.mTitleTV.setText(this.mTitleText);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(C2956R.id.aliuser_operation_sencondary_tip);
        this.mContentTV = textView2;
        if (this.contentVisible) {
            if (!TextUtils.isEmpty(this.mContextText)) {
                this.mContentTV.setText(this.mContextText);
            } else {
                generateContent(viewInflate);
            }
        } else {
            textView2.setVisibility(8);
        }
        Button button = (Button) viewInflate.findViewById(C2956R.id.aliuser_operation_agree);
        if (button != null) {
            button.requestFocus();
            button.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.login4android.ui.TaobaoRegProtocolDialogFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TaobaoRegProtocolDialogFragment.this.dismissAllowingStateLoss();
                    View.OnClickListener onClickListener = TaobaoRegProtocolDialogFragment.this.mPositiveListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }
            });
            if (!TextUtils.isEmpty(this.mPostiveBtnText)) {
                button.setText(this.mPostiveBtnText);
            }
            try {
                if (DataProviderFactory.getDataProvider().getBtnDrawable() != -1) {
                    button.setBackgroundResource(DataProviderFactory.getDataProvider().getBtnDrawable());
                }
                if (DataProviderFactory.getDataProvider().getBtnTextColor() != -1) {
                    button.setTextColor(getResources().getColor(DataProviderFactory.getDataProvider().getBtnTextColor()));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        Button button2 = (Button) viewInflate.findViewById(C2956R.id.aliuser_operation_disagree);
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.login4android.ui.TaobaoRegProtocolDialogFragment.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TaobaoRegProtocolDialogFragment.this.dismissAllowingStateLoss();
                    View.OnClickListener onClickListener = TaobaoRegProtocolDialogFragment.this.mNagetiveListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }
            });
            if (this.negativeVisible) {
                button2.setVisibility(0);
            } else {
                button2.setVisibility(8);
            }
            if (!TextUtils.isEmpty(this.mNegativeBtnText)) {
                button2.setText(this.mNegativeBtnText);
            }
            if (DataProviderFactory.getDataProvider().getCancelBtnDrawable() != -1) {
                button2.setBackgroundResource(DataProviderFactory.getDataProvider().getCancelBtnDrawable());
            }
            if (DataProviderFactory.getDataProvider().getCancelBtnTextColor() != -1) {
                button2.setTextColor(getResources().getColor(DataProviderFactory.getDataProvider().getCancelBtnTextColor()));
            }
        }
        if (this.needAdaptElder) {
            ElderUtil.scaleTextSize(this.mTitleTV, this.mContentTV, button, button2);
        }
        setCancelable(false);
        initViews(viewInflate);
        return viewInflate;
    }

    public void generateContent(View view) {
        ProtocolModel protocolModel = new ProtocolModel();
        String string = getString(C2956R.string.aliuser_reg_potocol_content);
        HashMap map = new HashMap();
        StringOrangeResult stringOrangeResultCustomProtocol = DataProviderFactory.getOrangeConfig().customProtocol();
        if (stringOrangeResultCustomProtocol.orangeExist) {
            try {
                JSONArray array = JSON.parseArray(stringOrangeResultCustomProtocol.value);
                for (int i = 0; i < array.size(); i++) {
                    JSONObject jSONObject = array.getJSONObject(i);
                    string = string + jSONObject.getString("title") + TextNode.PADDING_TEXT;
                    map.put(jSONObject.getString("title"), jSONObject.getString("url"));
                }
            } catch (Throwable unused) {
            }
        }
        if (map.size() == 0) {
            map.put(getString(C2956R.string.aliuser_tb_protocal), getString(C2956R.string.aliuser_tb_protocal_url));
            map.put(getString(C2956R.string.aliuser_policy_protocal), getString(C2956R.string.aliuser_policy_protocal_url));
            map.put(getString(C2956R.string.aliuser_alipay_protocal), getString(C2956R.string.aliuser_alipay_protocal_url));
            string = string + getString(C2956R.string.aliuser_tb_protocal) + TextNode.PADDING_TEXT + getString(C2956R.string.aliuser_policy_protocal) + TextNode.PADDING_TEXT + getString(C2956R.string.aliuser_alipay_protocal);
        }
        if (!TextUtils.isEmpty(this.mOneKeyProtocol) && !TextUtils.isEmpty(this.mOneKeyProtocolUrl)) {
            string = string + "《" + this.mOneKeyProtocol + "》";
            map.put(this.mOneKeyProtocol, this.mOneKeyProtocolUrl);
        }
        if (this.first) {
            string = string + getString(C2956R.string.aliuser_reg_protocol_autoreg);
        }
        protocolModel.protocolTitle = string;
        protocolModel.protocolItems = map;
        if (this.useOrangeColor) {
            protocolModel.protocolItemColor = C2956R.color.aliuser_edittext_bg_color_activated;
        } else {
            protocolModel.protocolItemColor = C2956R.color.aliuser_new_edit_text_color;
        }
        ProtocolHelper.generateProtocol(protocolModel, this.mAttachedActivity, this.mContentTV, this.mPageName, this.mPageSpm, false);
    }

    public void setPositive(View.OnClickListener onClickListener) {
        this.mPositiveListener = onClickListener;
    }

    public void setNagetive(View.OnClickListener onClickListener) {
        this.mNagetiveListener = onClickListener;
    }

    public View.OnClickListener getCancelListener() {
        return this.mCancelListener;
    }

    public void setCancelListener(View.OnClickListener onClickListener) {
        this.mCancelListener = onClickListener;
    }

    public void setOneKeyProtocol(String str) {
        this.mOneKeyProtocol = str;
    }

    public void setOneKeyProtocolUrl(String str) {
        this.mOneKeyProtocolUrl = str;
    }

    public void setNegativeBtnText(String str) {
        this.mNegativeBtnText = str;
    }

    public void setPostiveBtnText(String str) {
        this.mPostiveBtnText = str;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            super.show(fragmentManager, str);
        } catch (IllegalStateException unused) {
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitleText = charSequence;
    }

    public void setContent(CharSequence charSequence) {
        this.mContextText = charSequence;
    }
}
