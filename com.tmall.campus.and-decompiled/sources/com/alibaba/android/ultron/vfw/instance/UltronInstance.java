package com.alibaba.android.ultron.vfw.instance;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.ultron.event.base.BaseEventSubscribeUtil;
import com.alibaba.android.ultron.event.base.CustomLoadRenderParser;
import com.alibaba.android.ultron.event.base.CustomSubscriberParser;
import com.alibaba.android.ultron.event.base.ISubscriber;
import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.android.ultron.event.base.UltronEventHandler;
import com.alibaba.android.ultron.vfw.R$id;
import com.alibaba.android.ultron.vfw.R$layout;
import com.alibaba.android.ultron.vfw.R$style;
import com.alibaba.android.ultron.vfw.adapter.RecyclerViewAdapter;
import com.alibaba.android.ultron.vfw.core.DataSource;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.event.ComponentLifecycleCallback;
import com.alibaba.android.ultron.vfw.event.OnDynamicEventListener;
import com.alibaba.android.ultron.vfw.util.IDMComponentUtils;
import com.alibaba.android.ultron.vfw.util.ViewUtil;
import com.alibaba.android.ultron.vfw.viewholder.RecyclerViewHolder;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import com.taobao.android.ultron.datamodel.imp.ParseResponseHelper;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.ultron.datamodel.imp.diff.ComponentDiffInfo;
import com.taobao.android.ultron.datamodel.imp.diff.DeleteDiffInfo;
import com.taobao.android.ultron.datamodel.imp.diff.InsertDiffInfo;
import com.taobao.android.ultron.datamodel.imp.diff.ReplaceDiffInfo;
import com.taobao.android.ultron.message.MessageManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UltronInstance implements IUltronInstance {
    public Context mContext;
    public DMContext mDMContext;
    public UltronEventHandler mEventHandler;
    public ParseResponseHelper mResponseHelper;
    public UltronInstanceConfig mUltronInstanceConfig;
    public ViewEngine mViewEngine;
    public Dialog mWindow;
    public Map<String, CustomSubscriberParser> mCustomSubscriberParsers = new HashMap();
    public Map<String, CustomLoadRenderParser> mCustomLoadRenderParsers = new HashMap();
    public final Map<String, Object> extraMap = new HashMap();
    public Map<String, Object> bizDXContextMap = new HashMap();

    public interface IProcessor {
        void onProcess(List<IDMComponent> list, DataSource dataSource, DMContext dMContext);
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public void respondToLinkage(IDMComponent iDMComponent) {
    }

    public static UltronInstance createUltronInstance(UltronInstanceConfig ultronInstanceConfig, Context context) {
        if (ultronInstanceConfig == null || context == null) {
            throw new IllegalArgumentException("UltronInstance params can not be null");
        }
        UltronInstance ultronInstance = new UltronInstance();
        ultronInstance.mUltronInstanceConfig = ultronInstanceConfig;
        ultronInstance.mContext = context;
        ultronInstance.init();
        return ultronInstance;
    }

    public final void init() {
        this.mViewEngine = new ViewEngine(this.mContext, this.mUltronInstanceConfig.getModuleName());
        this.mEventHandler = new UltronEventHandler(this);
        DMContext dMContext = new DMContext(this.mUltronInstanceConfig.getGzip(), this.mContext);
        this.mDMContext = dMContext;
        this.mResponseHelper = new ParseResponseHelper(dMContext);
        this.mViewEngine.setMarkType(this.mUltronInstanceConfig.getComponentDebugMark());
        this.mViewEngine.setUseRenderErrorAlert(this.mUltronInstanceConfig.isUseRenderErrorAlert());
        this.mViewEngine.registerDynamicEventListener(this.mEventHandler);
        initSubsriber();
        initLifecycleCallback();
    }

    public final void initLifecycleCallback() {
        this.mViewEngine.setComponentLifecycleCallback(new ComponentLifecycleCallback() { // from class: com.alibaba.android.ultron.vfw.instance.UltronInstance.1
            @Override // com.alibaba.android.ultron.vfw.event.ComponentLifecycleCallback
            public void onCreateViewHolder(ViewGroup viewGroup, int i, Map<String, Object> map) {
            }

            @Override // com.alibaba.android.ultron.vfw.event.ComponentLifecycleCallback
            public void onBindData(RecyclerViewHolder recyclerViewHolder, IDMComponent iDMComponent, Map<String, Object> map) {
                Map<String, List<IDMEvent>> eventMap;
                List<IDMEvent> list;
                if (iDMComponent == null || (eventMap = iDMComponent.getEventMap()) == null || (list = eventMap.get("exposureItem")) == null) {
                    return;
                }
                UltronEventHandler eventHandler = UltronInstance.this.getEventHandler();
                for (int i = 0; i < list.size(); i++) {
                    IDMEvent iDMEvent = list.get(i);
                    if (iDMEvent != null) {
                        String type = iDMEvent.getType();
                        if (!TextUtils.isEmpty(type)) {
                            UltronEvent eventType = eventHandler.buildUltronEvent().setEventType(type);
                            eventType.setComponent(iDMComponent);
                            eventType.setExtraData(map);
                            eventType.setTriggerArea("exposureItem");
                            eventType.setEventParams(iDMEvent);
                            eventHandler.dispatchEvent(eventType);
                        }
                    }
                }
            }
        });
    }

    public final void initSubsriber() {
        Map<String, Class<? extends ISubscriber>> eventsToSubscribe = BaseEventSubscribeUtil.getEventsToSubscribe();
        if (eventsToSubscribe == null || eventsToSubscribe.isEmpty()) {
            return;
        }
        try {
            for (Map.Entry<String, Class<? extends ISubscriber>> entry : eventsToSubscribe.entrySet()) {
                this.mEventHandler.addSubscriber(entry.getKey(), entry.getValue().newInstance());
            }
        } catch (Throwable unused) {
        }
    }

    public final void setDataSource(DataSource dataSource) {
        this.mViewEngine.setDataSource(dataSource);
        setupMessageChannel(dataSource.getAllList());
    }

    public DataSource getDataSource() {
        return this.mViewEngine.getDataSource();
    }

    public void initView(LinearLayout linearLayout, @NonNull RecyclerView recyclerView, LinearLayout linearLayout2) {
        this.mViewEngine.bindViewTree(linearLayout, recyclerView, linearLayout2);
        ViewEngine viewEngine = this.mViewEngine;
        viewEngine.setAdapter(new RecyclerViewAdapter(viewEngine));
    }

    public void rebuild(int i) {
        this.mViewEngine.rebuild(i);
    }

    public void registerDynamicEventListener(OnDynamicEventListener onDynamicEventListener) {
        this.mViewEngine.registerDynamicEventListener(onDynamicEventListener);
    }

    public void renderData(JSONObject jSONObject, IProcessor iProcessor) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("response can not be null");
        }
        this.mResponseHelper.parseResponse(jSONObject);
        if (this.mDMContext.getDiffInfos() != null && !this.mDMContext.getDiffInfos().isEmpty()) {
            renderDeltaComponents(this.mDMContext.getDiffInfos(), iProcessor);
        } else {
            processDataSource(iProcessor);
            rebuild(31);
        }
    }

    public final void renderDeltaComponents(List<ComponentDiffInfo> list, IProcessor iProcessor) {
        boolean z;
        int iIndexOf;
        List<IDMComponent> bodyList = getDataSource().getBodyList();
        List<IDMComponent> headerList = getDataSource().getHeaderList();
        List<IDMComponent> footerList = getDataSource().getFooterList();
        Iterator<ComponentDiffInfo> it = list.iterator();
        int i = -1;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        IDMComponent iDMComponent = null;
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            ComponentDiffInfo next = it.next();
            z = true;
            int i3 = arrayList != null ? 1 : 0;
            if (arrayList2 != null) {
                i3++;
            }
            if (arrayList3 != null) {
                i3++;
            }
            if (i3 > 1) {
                break;
            }
            if (next instanceof ReplaceDiffInfo) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                ReplaceDiffInfo replaceDiffInfo = (ReplaceDiffInfo) next;
                IDMComponent component = replaceDiffInfo.getComponent();
                IDMComponent replaced = replaceDiffInfo.getReplaced();
                if (headerList.contains(replaced)) {
                    int iIndexOf2 = headerList.indexOf(replaced);
                    headerList.remove(iIndexOf2);
                    headerList.add(iIndexOf2, component);
                    i2 = 1;
                } else if (footerList.contains(replaced)) {
                    int iIndexOf3 = footerList.indexOf(replaced);
                    footerList.remove(iIndexOf3);
                    footerList.add(iIndexOf3, component);
                    z2 = true;
                } else {
                    if (bodyList.contains(replaced)) {
                        arrayList.add(component);
                    }
                    if (i > 0 && arrayList.size() > 0) {
                        iIndexOf = bodyList.indexOf(replaced);
                        z = true;
                        if (Math.abs(iIndexOf - i) > 1) {
                            break;
                        }
                    } else {
                        iIndexOf = 0;
                    }
                    i = iIndexOf;
                }
            }
            if (next instanceof DeleteDiffInfo) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(((DeleteDiffInfo) next).getComponent());
            }
            if (next instanceof InsertDiffInfo) {
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                }
                InsertDiffInfo insertDiffInfo = (InsertDiffInfo) next;
                IDMComponent position = insertDiffInfo.getPosition();
                arrayList3.addAll(insertDiffInfo.getComponents());
                iDMComponent = position;
            }
        }
        if (z) {
            processDataSource(iProcessor);
            rebuild(31);
            return;
        }
        rebuild(i2 | (z2 ? 4 : 0));
        if (arrayList != null) {
            processDataSource(iProcessor);
            refreshComponents(arrayList);
        } else if (arrayList2 != null) {
            removeComponents(arrayList2);
        } else if (arrayList3 != null) {
            insertComponents(arrayList3, iDMComponent);
        }
    }

    public final void processDataSource(IProcessor iProcessor) {
        DataSource dataSource = new DataSource();
        if (iProcessor == null) {
            iProcessor = new DefaultDataProcessor();
        }
        iProcessor.onProcess(this.mDMContext.getComponents(), dataSource, this.mDMContext);
        dataSource.setDynamicTemplateList(this.mDMContext.getDynamicTemplateList());
        setDataSource(dataSource);
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public IDMContext getDataContext() {
        return this.mDMContext;
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public void refreshCurrentContainer() {
        this.mViewEngine.refresh(31);
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public UltronEventHandler getEventHandler() {
        return this.mEventHandler;
    }

    public class DefaultDataProcessor implements IProcessor {
        public DefaultDataProcessor() {
        }

        @Override // com.alibaba.android.ultron.vfw.instance.UltronInstance.IProcessor
        public final void onProcess(List<IDMComponent> list, DataSource dataSource, DMContext dMContext) {
            if (UltronInstance.this.mDMContext == null || list == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (IDMComponent iDMComponent : list) {
                if (iDMComponent != null) {
                    String componentPosition = ParseModule.getComponentPosition(iDMComponent);
                    if (ProtocolConst.VAL_POSITION_FOOTER.equals(componentPosition)) {
                        arrayList2.add(iDMComponent);
                    } else if (ProtocolConst.VAL_POSITION_HEADER.equals(componentPosition)) {
                        arrayList.add(iDMComponent);
                    } else if (ProtocolConst.VAL_POSITION_STICKY_TOP.equals(componentPosition)) {
                        arrayList3.add(iDMComponent);
                    } else if (ProtocolConst.VAL_POSITION_STICKY_BOTTOM.equals(componentPosition)) {
                        arrayList4.add(iDMComponent);
                    }
                }
                arrayList5.add(iDMComponent);
            }
            dataSource.setHeaderList(arrayList);
            dataSource.setFooterList(arrayList2);
            dataSource.setStickyTopList(arrayList3);
            dataSource.setStickyBottomList(arrayList4);
            dataSource.setBodyList(arrayList5);
        }
    }

    public CustomSubscriberParser getCustomSubscriberParser(String str) {
        return this.mCustomSubscriberParsers.get(str);
    }

    public CustomLoadRenderParser getCustomLoadRenderParser(String str) {
        return this.mCustomLoadRenderParsers.get(str);
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public void refreshComponents(List<IDMComponent> list) {
        this.mViewEngine.refreshComponents(list);
    }

    public void removeComponents(List<IDMComponent> list) {
        this.mViewEngine.removeComponents(list);
    }

    public void insertComponents(List<IDMComponent> list, IDMComponent iDMComponent) {
        this.mViewEngine.insertComponents(list, iDMComponent);
    }

    public final void setupMessageChannel(List<IDMComponent> list) {
        if (list == null) {
            return;
        }
        for (IDMComponent iDMComponent : list) {
            JSONObject listener = IDMComponentUtils.getListener(iDMComponent);
            if (listener != null) {
                Iterator<String> it = listener.keySet().iterator();
                while (it.hasNext()) {
                    IDMComponent componentByName = getDataContext().getComponentByName(it.next());
                    if (componentByName != null && componentByName.getMessageChannel() != null && iDMComponent.getMessageChannel() != null) {
                        componentByName.getMessageChannel().addObserver(iDMComponent.getMessageChannel());
                    }
                }
            }
        }
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public void showLoading(String str) {
        try {
            Dialog dialog = new Dialog(getContext(), R$style.Dialog_Status_Container);
            this.mWindow = dialog;
            dialog.setContentView(View.inflate(getContext(), R$layout.ultron_loading, null));
            if (!TextUtils.isEmpty(str)) {
                ((TextView) this.mWindow.findViewById(R$id.text)).setText(str);
            }
            Window window = this.mWindow.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -1;
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
            int screenHeight = ViewUtil.getScreenHeight(getContext());
            int statusBarHeight = ViewUtil.getStatusBarHeight(getContext());
            int i = screenHeight - statusBarHeight;
            if (screenHeight > 0 && statusBarHeight > 0 && i > 0) {
                this.mWindow.getWindow().setLayout(-1, i);
            }
            this.mWindow.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.alibaba.android.ultron.vfw.instance.UltronInstance.3
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    dialogInterface.dismiss();
                }
            });
            this.mWindow.show();
        } catch (Throwable th) {
            UnifyLog.m78505e("UltronInstance", th.toString());
        }
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public void hideLoading() {
        try {
            Dialog dialog = this.mWindow;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            this.mWindow.dismiss();
        } catch (Throwable th) {
            UnifyLog.m78505e("UltronInstance", th.toString());
        }
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public Map<String, Object> getExtraMap() {
        return this.extraMap;
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public String getBizName() {
        ViewEngine viewEngine = this.mViewEngine;
        if (viewEngine != null) {
            return viewEngine.getBizName();
        }
        return "default";
    }

    @Override // com.alibaba.android.ultron.vfw.instance.IUltronInstance
    public MessageManager getMessageManager() {
        return this.mViewEngine.getMessageManager();
    }
}
