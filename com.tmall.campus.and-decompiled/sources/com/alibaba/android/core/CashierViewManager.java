package com.alibaba.android.core;

import android.graphics.Color;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.R$drawable;
import com.alibaba.android.ultron.trade.event.model.OpenPopupWindowEventModel;
import com.alibaba.android.ultron.trade.presenter.BaseViewManager;
import com.alibaba.android.ultron.trade.theme.ThemeManager;
import com.alibaba.android.ultron.trade.utils.SizeUtils;
import com.alibaba.android.ultron.trade.utils.TypeConvertUtils;
import com.alibaba.android.ultron.vfw.adapter.RecyclerViewAdapter;
import com.alibaba.android.ultron.vfw.core.DataSource;
import com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager;
import com.alibaba.android.utils.DataParse;
import com.alibaba.android.utils.SuperClassReflectionUtils;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CashierViewManager extends BaseViewManager {
    public int bodyBgColor;
    public LinearLayout mBottomView;
    public RecyclerView mRecyclerView;
    public LinearLayout mTopView;
    public CashierPresenter ratePresenter;

    public CashierViewManager(CashierPresenter cashierPresenter) {
        super(cashierPresenter);
        this.ratePresenter = cashierPresenter;
        this.mContext = cashierPresenter.getContext();
        setBizName("evaluation");
    }

    @Override // com.alibaba.android.ultron.trade.presenter.BaseViewManager
    public void initView(LinearLayout linearLayout, @NonNull RecyclerView recyclerView, LinearLayout linearLayout2) {
        super.initView(linearLayout, recyclerView, linearLayout2);
        this.mRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mTopView = linearLayout;
        this.mBottomView = linearLayout2;
        bindViewTree(linearLayout, this.mRecyclerView, linearLayout2);
        setAdapter(new RecyclerViewAdapter(this.mViewEngine));
    }

    @Override // com.alibaba.android.ultron.trade.presenter.BaseViewManager
    public void showPopup(List<IDMComponent> list, OpenPopupWindowEventModel openPopupWindowEventModel, PopupWindowManager.OnCancelListener onCancelListener) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (IDMComponent iDMComponent : DataParse.splitAndProcessComponent(list, this.mContext)) {
            String componentPosition = ParseModule.getComponentPosition(iDMComponent);
            if (ProtocolConst.VAL_POSITION_FOOTER.equals(componentPosition)) {
                arrayList.add(iDMComponent);
            } else if (ProtocolConst.VAL_POSITION_HEADER.equals(componentPosition)) {
                arrayList3.add(iDMComponent);
            } else {
                arrayList2.add(iDMComponent);
            }
        }
        DataSource dataSource = new DataSource();
        dataSource.setBodyList(arrayList2);
        dataSource.setHeaderList(arrayList3);
        dataSource.setFooterList(arrayList);
        showPopup(dataSource, openPopupWindowEventModel, onCancelListener);
    }

    @Override // com.alibaba.android.ultron.trade.presenter.BaseViewManager
    public void showPopup(DataSource dataSource, OpenPopupWindowEventModel openPopupWindowEventModel, PopupWindowManager.OnCancelListener onCancelListener) {
        if (dataSource == null) {
            return;
        }
        if (openPopupWindowEventModel == null) {
            openPopupWindowEventModel = new OpenPopupWindowEventModel();
        }
        PopupWindowManager popupWindowManager = new PopupWindowManager(this.mViewEngine);
        this.mPopupWindowManager = popupWindowManager;
        popupWindowManager.setDataSource(dataSource);
        PopupWindowManager.WindowConfig windowConfig = new PopupWindowManager.WindowConfig();
        windowConfig.setWindowBackgroundColor(-1);
        OpenPopupWindowEventModel.Css css = openPopupWindowEventModel.getCss();
        if (css != null) {
            try {
                windowConfig.setWindowHeight(Float.parseFloat(css.getHeight()));
            } catch (Exception unused) {
            }
            setWindowConfigBodyBgColor(windowConfig, Color.parseColor("#F4F4F4"));
        } else {
            windowConfig.setWindowHeight(0.6f);
        }
        OpenPopupWindowEventModel.Options options = openPopupWindowEventModel.getOptions();
        if (options == null || "true".equals(options.getNeedCloseButton())) {
            windowConfig.setCloseImage(this.mContext.getResources().getDrawable(R$drawable.popup_close_btn));
        }
        setWindowConfigBodyBgColor(windowConfig, this.bodyBgColor);
        windowConfig.setShowLocation(80);
        ThemeManager themeManager = this.mPresenter.getThemeManager();
        List<String> themeValue = themeManager.getThemeValue("popupWindowTopRadius");
        int iString2int = 0;
        int iString2int2 = (themeValue == null || themeValue.size() <= 0) ? 0 : TypeConvertUtils.string2int(themeValue.get(0));
        List<String> themeValue2 = themeManager.getThemeValue("popupWindowBottomRadius");
        if (themeValue2 != null && themeValue2.size() > 0) {
            iString2int = TypeConvertUtils.string2int(themeValue2.get(0));
        }
        windowConfig.setWindowCornerRadius(SizeUtils.dp2px(this.mContext, iString2int2), SizeUtils.dp2px(this.mContext, iString2int));
        this.mPopupWindowManager.show(windowConfig);
        this.mPopupWindowManager.setOnCancelListener(onCancelListener);
    }

    public final void setWindowConfigBodyBgColor(PopupWindowManager.WindowConfig windowConfig, @ColorInt int i) {
        SuperClassReflectionUtils.invokeMethod(windowConfig, "setBodyBgColor", new Class[]{Integer.class}, new Object[]{Integer.valueOf(i)});
    }

    public void setBodyBgColor(int i) {
        this.bodyBgColor = i;
    }
}
