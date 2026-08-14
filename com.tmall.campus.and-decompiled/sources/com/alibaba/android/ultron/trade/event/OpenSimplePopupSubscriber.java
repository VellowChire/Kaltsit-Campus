package com.alibaba.android.ultron.trade.event;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.model.OpenPopupWindowEventModel;
import com.alibaba.android.ultron.trade.event.model.SimplePopupModel;
import com.alibaba.android.ultron.trade.event.rollback.DefaultRollbackHandler;
import com.alibaba.android.ultron.vfw.core.DataSource;
import com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OpenSimplePopupSubscriber extends BaseSubscriber {
    public String footerTemplateName = "buy_dialog_bottom_simple";
    public String headerTemplateName = "buy_dialog_title_simple";
    public String bodyTemplateName = "buy_popup_check_box_simple";

    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(final TradeEvent tradeEvent) {
        JSONObject fields = this.mComponent.getFields();
        if (fields == null) {
            return;
        }
        tradeEvent.setRollbackListener(new DefaultRollbackHandler(this.mComponent, this.mPresenter));
        String string = fields.getString("componentType");
        List<IDMComponent> headerComponent = getHeaderComponent(fields);
        List<IDMComponent> bodyComponent = getBodyComponent(fields, string);
        List<IDMComponent> footerComponent = getFooterComponent(fields);
        DataSource dataSource = new DataSource();
        dataSource.setHeaderList(headerComponent);
        dataSource.setBodyList(bodyComponent);
        dataSource.setFooterList(footerComponent);
        this.mPresenter.getViewManager().showPopup(dataSource, (OpenPopupWindowEventModel) null, new PopupWindowManager.OnCancelListener() { // from class: com.alibaba.android.ultron.trade.event.OpenSimplePopupSubscriber.1
            @Override // com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager.OnCancelListener
            public void onCancel() {
                tradeEvent.rollback();
            }
        });
        this.mPresenter.getTradeEventHandler().setCurrentEvent(tradeEvent);
    }

    public List<IDMComponent> getHeaderComponent(JSONObject jSONObject) {
        DMComponent dMComponentCreateComponentByType;
        String string = jSONObject.containsKey("headerType") ? jSONObject.getString("headerType") : null;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ProtocolConst.KEY_FIELDS, (Object) jSONObject);
        jSONObject2.put("type", (Object) string);
        if (TextUtils.isEmpty(string)) {
            dMComponentCreateComponentByType = createComponentByName(jSONObject2, (DMContext) this.mIDMContext, this.headerTemplateName);
        } else {
            dMComponentCreateComponentByType = createComponentByType(jSONObject2, (DMContext) this.mIDMContext, string);
        }
        return new ArrayList<IDMComponent>(dMComponentCreateComponentByType) { // from class: com.alibaba.android.ultron.trade.event.OpenSimplePopupSubscriber.2
            final /* synthetic */ DMComponent val$headerComponent;

            {
                this.val$headerComponent = dMComponentCreateComponentByType;
                add(dMComponentCreateComponentByType);
            }
        };
    }

    public List<IDMComponent> getBodyComponent(JSONObject jSONObject, String str) {
        SimplePopupModel simplePopupModel;
        DMComponent dMComponentCreateComponentByType;
        List<String> selectedIds;
        ArrayList arrayList = new ArrayList();
        try {
            simplePopupModel = (SimplePopupModel) JSON.toJavaObject(jSONObject, SimplePopupModel.class);
        } catch (Exception e) {
            UnifyLog.m78505e(e.getMessage(), new String[0]);
            simplePopupModel = null;
        }
        if (simplePopupModel == null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        if (simplePopupModel.getAsSelect() != null && (selectedIds = simplePopupModel.getAsSelect().getSelectedIds()) != null) {
            arrayList2.addAll(selectedIds);
        }
        JSONArray components = simplePopupModel.getComponents();
        if (components == null) {
            return arrayList;
        }
        if (jSONObject.containsKey("componentType")) {
            str = jSONObject.getString("componentType");
        }
        DMComponent dMComponentCreateEmptyBlockComponent = createEmptyBlockComponent();
        dMComponentCreateEmptyBlockComponent.getExtMap().put("simplePopupModel", simplePopupModel);
        dMComponentCreateEmptyBlockComponent.getExtMap().put("simplePopupFields", jSONObject);
        for (Object obj : components) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj;
                String string = jSONObject2.getString("id");
                if (arrayList2.contains(string)) {
                    jSONObject2.put("isChecked", (Object) "true");
                } else {
                    jSONObject2.put("isChecked", (Object) "false");
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(ProtocolConst.KEY_FIELDS, obj);
                String string2 = jSONObject2.containsKey("type") ? jSONObject2.getString("type") : str;
                jSONObject3.put("type", (Object) string2);
                if (!TextUtils.isEmpty(string)) {
                    jSONObject3.put("id", (Object) string);
                }
                if (TextUtils.isEmpty(string2)) {
                    dMComponentCreateComponentByType = createComponentByName(jSONObject3, (DMContext) this.mIDMContext, this.bodyTemplateName);
                } else {
                    dMComponentCreateComponentByType = createComponentByType(jSONObject3, (DMContext) this.mIDMContext, string2);
                }
                dMComponentCreateComponentByType.setParent(dMComponentCreateEmptyBlockComponent);
                dMComponentCreateEmptyBlockComponent.addChild(dMComponentCreateComponentByType);
                arrayList.add(dMComponentCreateComponentByType);
            }
        }
        return arrayList;
    }

    public DMComponent createEmptyBlockComponent() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "block$null$emptyBlock");
        return createComponentByType(jSONObject, (DMContext) this.mIDMContext, "block$null$emptyBlock");
    }

    public List<IDMComponent> getFooterComponent(JSONObject jSONObject) {
        DMComponent dMComponentCreateComponentByType;
        String string = jSONObject.containsKey("footerType") ? jSONObject.getString("footerType") : null;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ProtocolConst.KEY_FIELDS, (Object) jSONObject);
        jSONObject2.put("type", (Object) string);
        if (TextUtils.isEmpty(string)) {
            dMComponentCreateComponentByType = createComponentByName(jSONObject2, (DMContext) this.mIDMContext, this.footerTemplateName);
        } else {
            dMComponentCreateComponentByType = createComponentByType(jSONObject2, (DMContext) this.mIDMContext, string);
        }
        return new ArrayList<IDMComponent>(dMComponentCreateComponentByType) { // from class: com.alibaba.android.ultron.trade.event.OpenSimplePopupSubscriber.3
            final /* synthetic */ DMComponent val$footerComponent;

            {
                this.val$footerComponent = dMComponentCreateComponentByType;
                add(dMComponentCreateComponentByType);
            }
        };
    }

    public DMComponent createComponentByType(JSONObject jSONObject, DMContext dMContext, String str) {
        String string;
        if (dMContext == null) {
            return null;
        }
        JSONObject jSONObject2 = dMContext.getType2containerInfoMap().get(str);
        if (jSONObject2 != null) {
            string = jSONObject2.getString("containerType");
        } else {
            UnifyLog.m78505e("OpenSimplePopupSubscriber", "通过type，component container信息未匹配到： " + str);
            string = "native";
        }
        return new DMComponent(jSONObject, string, jSONObject2, null);
    }

    public DMComponent createComponentByName(JSONObject jSONObject, DMContext dMContext, String str) {
        JSONObject next;
        String string;
        if (dMContext == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<JSONObject> it = dMContext.getType2containerInfoMap().values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null && str.equals(next.getString("name"))) {
                break;
            }
        }
        if (next == null) {
            UnifyLog.m78505e("OpenSimplePopupSubscriber", "通过type，component container信息未匹配到： " + str);
        }
        String str2 = "";
        if (next == null) {
            string = "native";
        } else {
            string = next.getString("containerType");
            JSONArray jSONArray = next.getJSONArray("type");
            if (jSONArray != null && jSONArray.size() > 0) {
                str2 = (String) jSONArray.get(0);
            }
        }
        jSONObject.put("type", (Object) str2);
        return new DMComponent(jSONObject, string, next, null);
    }
}
