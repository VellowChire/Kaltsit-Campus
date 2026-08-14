package com.taobao.android.ultron.common.model;

import androidx.collection.ArrayMap;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.ValidateResult;
import com.taobao.android.ultron.message.MessageChannel;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IDMComponent extends Serializable {

    public interface CustomValidate {
        ValidateResult onCustomValidate(IDMComponent iDMComponent);
    }

    String getCardGroup();

    List<IDMComponent> getChildren();

    JSONObject getContainerInfo();

    String getContainerType();

    JSONObject getData();

    Map<String, List<IDMEvent>> getEventMap();

    JSONObject getEvents();

    ArrayMap<String, Object> getExtMap();

    JSONObject getFields();

    JSONObject getHidden();

    String getId();

    String getKey();

    JSONObject getLayout();

    JSONObject getLayoutStyle();

    String getLayoutType();

    LinkageType getLinkageType();

    MessageChannel getMessageChannel();

    int getModifiedCount();

    IDMComponent getParent();

    String getPosition();

    JSONObject getStashData();

    int getStatus();

    String getTag();

    String getType();

    void record();

    void rollBack();

    void setCustomValidate(CustomValidate customValidate);

    void setLayoutType(String str);

    void setMessageChannel(MessageChannel messageChannel);

    void updateModifiedCount();

    ValidateResult validate();

    void writeBackData(JSONObject jSONObject, boolean z);

    void writeBackDataAndReloadEvent(JSONObject jSONObject, boolean z);

    void writeBackFields(JSONObject jSONObject, boolean z);

    void writeFields(String str, Object obj);
}
