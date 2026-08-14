package com.taobao.android.preview;

import android.R;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.DXAbsEventHandler;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DinamicXEngineRouter;
import com.taobao.android.dinamicx.eventchain.DXLogAbility;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXFontSize;
import com.taobao.android.dinamicx.notification.DXNotificationResult;
import com.taobao.android.dinamicx.notification.DXTemplateUpdateRequest;
import com.taobao.android.dinamicx.notification.IDXNotificationListener;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.HttpDownloader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXTemplatePreviewActivity extends AppCompatActivity implements IDXNotificationListener {
    public static final String FONTSIZE_FLAG = "fontSize";
    public static final String PREVIEW_DINAMIC_MODULE = "preview";
    public static final String PREVIEW_INFO = "previewInfo";
    public static final String PREVIEW_TAG = "DXTemplatePreviewActivity";
    private static boolean initBenchMarkFlag = false;
    private DXTemplatePreviewAdapter adapter;
    JSONArray array;
    private boolean canScrollVertical = true;
    private int currentLevel;
    DinamicXEngineRouter engineRouter;
    LinearLayout linearLayout;
    private RecyclerView rvMainContainer;

    @Keep
    public interface DXPreviewInterface extends Serializable {
        void previewEngineDidInitialized(DinamicXEngineRouter dinamicXEngineRouter);
    }

    public static class PreviewInfo {
        public String bundlePath;
        public String className;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C19660R.layout.activity_template_preview);
        log("onCreate");
        overridePendingTransition(0, 0);
        this.currentLevel = DXFontSize.getInstance().getCurrentFontSize();
        this.rvMainContainer = (RecyclerView) findViewById(C19660R.id.rv_main_container);
        this.linearLayout = (LinearLayout) findViewById(C19660R.id.f71217ll);
        ((TextView) findViewById(C19660R.id.dinamic_preview_back)).setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.preview.DXTemplatePreviewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DXTemplatePreviewActivity.this.finish();
                DXTemplatePreviewActivity.this.overridePendingTransition(0, 0);
            }
        });
        Spinner spinner = (Spinner) findViewById(C19660R.id.fontSize_select);
        initBenchMark();
        initEngineRouter(null);
        initRecyclerView();
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(this, C19660R.array.preview_array, C19660R.layout.fontsize_spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource);
        spinner.setSelection(this.currentLevel, true);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.taobao.android.preview.DXTemplatePreviewActivity.2
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
                TextView textView = (TextView) view;
                textView.setTextColor(-16777216);
                textView.setGravity(17);
                DXFontSize.getInstance().updateFontSizeLevelForPreview(i);
                DXTemplatePreviewActivity dXTemplatePreviewActivity = DXTemplatePreviewActivity.this;
                if (dXTemplatePreviewActivity.array != null) {
                    dXTemplatePreviewActivity.engineRouter.getEngine().reset();
                    DXTemplatePreviewActivity dXTemplatePreviewActivity2 = DXTemplatePreviewActivity.this;
                    dXTemplatePreviewActivity2.refreshUI(dXTemplatePreviewActivity2.array);
                    DXTemplatePreviewActivity.this.adapter.notifyDataSetChanged();
                }
            }
        });
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra(PREVIEW_INFO);
            String stringExtra2 = intent.getStringExtra("fontSize");
            if (!TextUtils.isEmpty(stringExtra2) && Boolean.valueOf(stringExtra2).booleanValue()) {
                spinner.setVisibility(0);
            } else {
                spinner.setVisibility(8);
            }
            if (!TextUtils.isEmpty(stringExtra)) {
                log("onCreate info :" + stringExtra);
                downLoadMockData(stringExtra);
                return;
            }
            finish();
            log("onCreate info isEmpty");
        } catch (Throwable th) {
            finish();
            th.printStackTrace();
        }
    }

    @SuppressLint({"LongLogTag"})
    private void initBenchMark() {
        if (initBenchMarkFlag) {
            return;
        }
        try {
            DXGlobalCenter.getGlobalEventHandlerMap().put(-1057620070706638562L, (DXAbsEventHandler) Class.forName("com.taobao.android.dinamicx.DXBenchMarkEventHandler").newInstance());
        } catch (Exception e) {
            Log.e(PREVIEW_TAG, DXExceptionUtil.getStackTrace(e));
        }
        initBenchMarkFlag = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        log("onResume");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        log("onNewIntent");
        try {
            String stringExtra = intent.getStringExtra(PREVIEW_INFO);
            if (!TextUtils.isEmpty(stringExtra)) {
                log("onNewIntent" + stringExtra);
                downLoadMockData(stringExtra);
            } else {
                finish();
                log("onNewIntent info isEmpty");
            }
        } catch (Throwable th) {
            finish();
            th.printStackTrace();
        }
    }

    private void initRecyclerView() {
        this.rvMainContainer.setLayoutManager(new StaggeredGridLayoutManager(2, 1) { // from class: com.taobao.android.preview.DXTemplatePreviewActivity.3
            @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return DXTemplatePreviewActivity.this.canScrollVertical;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initEngineRouter(JSONArray jSONArray) {
        String string;
        JSONObject jSONObject;
        if (jSONArray != null && (jSONObject = jSONArray.getJSONObject(0).getJSONObject("__preview__")) != null) {
            string = jSONObject.getString("bizType");
            if (TextUtils.isEmpty(string)) {
            }
        } else {
            string = PREVIEW_DINAMIC_MODULE;
        }
        DinamicXEngineRouter dinamicXEngineRouter = new DinamicXEngineRouter(new DXEngineConfig.Builder(string).withEnableTextSizeStrategy(true).enableBusinessEnableDesignScale(true, true).withRemoteTemplateDownloadNotificationType(2).withEnableVideoControl(true).build());
        this.engineRouter = dinamicXEngineRouter;
        dinamicXEngineRouter.registerNotificationListener(this);
        this.engineRouter.getEngine().setCurrentActivity(this);
        this.engineRouter.getEngine().registerAtomicEventForMega("dxLog", "logAk", new DXLogAbility());
        log("完成engine的初始化 " + this.engineRouter.getBizType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showErrorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("获取mock数据失败，是否重试？").setTitle("提示");
        builder.setPositiveButton("重试", new DialogInterface.OnClickListener() { // from class: com.taobao.android.preview.DXTemplatePreviewActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                DXTemplatePreviewActivity dXTemplatePreviewActivity = DXTemplatePreviewActivity.this;
                dXTemplatePreviewActivity.downLoadMockData(dXTemplatePreviewActivity.getIntent().getStringExtra(DXTemplatePreviewActivity.PREVIEW_INFO));
            }
        });
        builder.setNegativeButton("返回", new DialogInterface.OnClickListener() { // from class: com.taobao.android.preview.DXTemplatePreviewActivity.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                DXTemplatePreviewActivity.this.finish();
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshUI(JSONArray jSONArray) {
        log("refreshUI");
        this.array = jSONArray;
        DXTemplatePreviewAdapter dXTemplatePreviewAdapter = this.adapter;
        if (dXTemplatePreviewAdapter == null) {
            DXTemplatePreviewAdapter dXTemplatePreviewAdapter2 = new DXTemplatePreviewAdapter(this, jSONArray, this.rvMainContainer, this.engineRouter);
            this.adapter = dXTemplatePreviewAdapter2;
            this.rvMainContainer.setAdapter(dXTemplatePreviewAdapter2);
            return;
        }
        dXTemplatePreviewAdapter.updateData(jSONArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downLoadTemplate(JSONArray jSONArray) {
        boolean z;
        ArrayList arrayList = new ArrayList(jSONArray.size());
        Iterator<Object> it = jSONArray.iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                DXTemplateItem dinamicTemplate = getDinamicTemplate((JSONObject) it.next());
                if (dinamicTemplate != null) {
                    arrayList.add(dinamicTemplate);
                }
                if (!z) {
                    if (this.engineRouter.fetchTemplate(dinamicTemplate) != null) {
                        z = true;
                    }
                }
            }
        }
        log("开始下载模版");
        this.engineRouter.downLoadTemplates(arrayList);
        if (z) {
            log("模版已经存在，直接刷新");
            this.adapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downLoadMockData(String str) {
        new AsyncTask<String, Void, JSONArray>() { // from class: com.taobao.android.preview.DXTemplatePreviewActivity.6
            @Override // android.os.AsyncTask
            public JSONArray doInBackground(String... strArr) {
                try {
                    byte[] bArrDownload = new HttpDownloader().download(strArr[0]);
                    String str2 = bArrDownload != null ? new String(bArrDownload) : null;
                    if (str2 == null) {
                        return null;
                    }
                    DXTemplatePreviewActivity.this.log("respnese.body =" + str2);
                    return JSON.parseArray(str2);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(JSONArray jSONArray) {
                if (jSONArray == null || jSONArray.size() <= 0) {
                    DXTemplatePreviewActivity.this.showErrorDialog();
                    return;
                }
                DXTemplatePreviewActivity.this.log("获取mock数据成功");
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                if (jSONObject.containsKey("dx_canScrollVertical")) {
                    DXTemplatePreviewActivity.this.canScrollVertical = jSONObject.getBoolean("dx_canScrollVertical").booleanValue();
                }
                DXTemplatePreviewActivity.this.initEngineRouter(jSONArray);
                DXTemplatePreviewActivity.this.gotoImplPreviewInterface(jSONArray);
                DXTemplatePreviewActivity.this.refreshUI(jSONArray);
                DXTemplatePreviewActivity.this.downLoadTemplate(jSONArray);
            }
        }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
    }

    public static DXTemplateItem getDinamicTemplate(JSONObject jSONObject) {
        DXTemplateItem dXTemplateItem = new DXTemplateItem();
        JSONObject jSONObject2 = jSONObject.getJSONObject("template");
        if (jSONObject2 == null) {
            return null;
        }
        dXTemplateItem.name = jSONObject2.getString("name");
        dXTemplateItem.version = Long.parseLong(jSONObject2.getString("version"));
        dXTemplateItem.templateUrl = jSONObject2.getString("url");
        return dXTemplateItem;
    }

    @Override // com.taobao.android.dinamicx.notification.IDXNotificationListener
    public void onNotificationListener(DXNotificationResult dXNotificationResult) {
        if (dXNotificationResult != null) {
            List<DXTemplateUpdateRequest> list = dXNotificationResult.templateUpdateRequestList;
            if (list != null && list.size() > 0) {
                if (dXNotificationResult.templateUpdateRequestList.get(0).reason == 1000) {
                    this.adapter.clearTemplate2Type();
                    log("收到降级刷新请求开始刷新: " + dXNotificationResult.templateUpdateRequestList.get(0).reason);
                } else {
                    log(" 收到 templateUpdateRequestList: " + dXNotificationResult.templateUpdateRequestList.get(0).reason);
                }
            } else {
                List<DXTemplateItem> list2 = dXNotificationResult.finishedTemplateItems;
                if (list2 != null && list2.size() > 0) {
                    log("收到下载新请求开始刷新" + dXNotificationResult.finishedTemplateItems.get(0).toString());
                }
            }
            refreshUI(this.array);
            this.adapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoImplPreviewInterface(JSONArray jSONArray) {
        log("开始进行组建注册");
        List<PreviewInfo> previewInfoList = getPreviewInfoList(jSONArray);
        if (previewInfoList == null) {
            return;
        }
        for (int i = 0; i < previewInfoList.size(); i++) {
            callMethod(previewInfoList.get(i));
        }
    }

    private void callMethod(PreviewInfo previewInfo) {
        if (previewInfo == null || TextUtils.isEmpty(previewInfo.className)) {
            return;
        }
        try {
            Class<?> cls = Class.forName(previewInfo.className);
            cls.getMethod("previewEngineDidInitialized", DinamicXEngineRouter.class).invoke(cls.newInstance(), this.engineRouter);
        } catch (Throwable unused) {
        }
    }

    private List<PreviewInfo> getPreviewInfoList(JSONArray jSONArray) {
        JSONArray jSONArray2;
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.size(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i).getJSONObject("__preview__");
            if (jSONObject != null && (jSONArray2 = jSONObject.getJSONArray("android")) != null) {
                for (int i2 = 0; i2 < jSONArray2.size(); i2++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                    if (jSONObject2 != null) {
                        PreviewInfo previewInfo = new PreviewInfo();
                        previewInfo.className = jSONObject2.getString("className");
                        previewInfo.bundlePath = jSONObject2.getString("bundlerPath");
                        arrayList.add(previewInfo);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        log(MessageID.onDestroy);
        DXFontSize.getInstance().updateFontSizeLevelForPreview(this.currentLevel);
        this.engineRouter.getEngine().onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String str) {
        Log.e(PREVIEW_TAG, str + " : " + System.currentTimeMillis());
    }
}
