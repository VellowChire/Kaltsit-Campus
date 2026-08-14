package com.alibaba.android.events;

import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.android.ultron.trade.event.BaseSubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager;
import com.alibaba.android.utils.SuperClassReflectionUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SelectIndexOfArraySubscriber extends BaseSubscriber {
    public String arrayKey;
    public int index;
    public String key;
    public Toast toast;
    public float totalInstalmentsAmount = 0.0f;
    public float totalCommissionAmount = 0.0f;
    public float currentInstalmentsQuota = 0.0f;

    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        this.arrayKey = (String) getExtraParams(1);
        this.index = Integer.parseInt((String) getExtraParams(2));
        this.key = (String) getExtraParams(3);
        JSONArray jSONArray = this.mEvent.getComponent().getFields().getJSONArray(this.arrayKey);
        JSONObject jSONObject = this.mEvent.getComponent().getFields().getJSONArray(this.arrayKey).getJSONObject(this.index);
        if (!checkInstalmentAvailable(jSONObject)) {
            if (this.toast == null) {
                this.toast = Toast.makeText(this.mContext, "", 0);
            }
            this.toast.setText("剩余分期额度不足，不能使用分期");
            this.toast.show();
            return;
        }
        Toast toast = this.toast;
        if (toast != null) {
            toast.cancel();
        }
        clearTmpData();
        setInstalmentSelected(jSONArray, jSONObject);
        calculateComponentInstalment(jSONObject);
        calculateAllComponentInstalment();
        checkOtherComponentAvailable();
        refreshComponents();
    }

    public final void clearTmpData() {
        this.totalInstalmentsAmount = 0.0f;
        this.totalCommissionAmount = 0.0f;
        this.currentInstalmentsQuota = 0.0f;
    }

    public final boolean checkInstalmentAvailable(JSONObject jSONObject) {
        if (jSONObject.getBoolean("available") == null) {
            return true;
        }
        return jSONObject.getBoolean("available").booleanValue();
    }

    public final void setInstalmentSelected(JSONArray jSONArray, JSONObject jSONObject) {
        boolean zBooleanValue = jSONArray.getJSONObject(this.index).getBoolean(this.key).booleanValue();
        Iterator<Object> it = jSONArray.iterator();
        while (it.hasNext()) {
            ((JSONObject) it.next()).put(this.key, (Object) Boolean.FALSE);
        }
        jSONObject.put(this.key, (Object) Boolean.valueOf(!zBooleanValue));
    }

    public final void calculateComponentInstalment(JSONObject jSONObject) {
        JSONObject fields = this.mEvent.getComponent().getFields();
        if (jSONObject.getBoolean(this.key).booleanValue()) {
            fields.put("instalmentsAmount", (Object) jSONObject.getString("totalInstalmentsAmount"));
            fields.put("commissionAmount", (Object) jSONObject.getString("totalCommissionAmount"));
        } else {
            fields.put("instalmentsAmount", (Object) "0.00");
            fields.put("commissionAmount", (Object) "0.00");
        }
    }

    public final void calculateAllComponentInstalment() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, DMComponent> entry : ((DMContext) this.mIDMContext).getRenderComponentMap().entrySet()) {
            if (isInstalmentsDetail(entry.getValue())) {
                this.totalInstalmentsAmount += entry.getValue().getFields().getFloatValue("instalmentsAmount");
                this.totalCommissionAmount += entry.getValue().getFields().getFloatValue("commissionAmount");
            }
            if (isInstalmentsSubmit(entry.getValue())) {
                jSONObject = entry.getValue().getFields();
                this.currentInstalmentsQuota = jSONObject.getFloatValue("currentInstalmentsQuota");
            }
        }
        jSONObject.put("totalInstalmentsAmount", (Object) stringFormat(this.totalInstalmentsAmount));
        jSONObject.put("totalInstalmentsCommissionAmount", (Object) stringFormat(this.totalCommissionAmount));
    }

    public final void checkOtherComponentAvailable() {
        for (Map.Entry<String, DMComponent> entry : ((DMContext) this.mIDMContext).getRenderComponentMap().entrySet()) {
            if (isInstalmentsDetail(entry.getValue())) {
                JSONObject fields = entry.getValue().getFields();
                if (fields.getFloatValue("instalmentsAmount") == 0.0f) {
                    if (this.currentInstalmentsQuota < fields.getJSONArray(this.arrayKey).getJSONObject(0).getFloatValue("totalInstalmentsAmount") + this.totalInstalmentsAmount) {
                        setAvailable(fields.getJSONArray(this.arrayKey), false);
                    } else {
                        setAvailable(fields.getJSONArray(this.arrayKey), true);
                    }
                }
            }
        }
    }

    public final void setAvailable(JSONArray jSONArray, boolean z) {
        Iterator<Object> it = jSONArray.iterator();
        while (it.hasNext()) {
            ((JSONObject) it.next()).put("available", (Object) Boolean.valueOf(z));
        }
    }

    public void refreshComponents() {
        this.mPresenter.getViewManager().refreshCurrentContainer();
        SuperClassReflectionUtils.invokeMethod((PopupWindowManager) SuperClassReflectionUtils.getFieldValue(this.mPresenter.getViewManager(), "mPopupWindowManager"), "rebuildFooter", null, null);
    }

    public final boolean isInstalmentsDetail(DMComponent dMComponent) {
        return TextUtils.equals("dinamicx$designpluspurchasepopupinstalmentsdetail", dMComponent.getType());
    }

    public final boolean isInstalmentsSubmit(DMComponent dMComponent) {
        return TextUtils.equals("dinamicx$designpluspurchasepopupinstalmentssubmit", dMComponent.getType());
    }

    public final String stringFormat(float f) {
        return new DecimalFormat("#0.00").format(f);
    }
}
