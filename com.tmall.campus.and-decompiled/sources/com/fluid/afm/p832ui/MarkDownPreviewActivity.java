package com.fluid.afm.p832ui;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.fluid.afm.C11538R;
import com.fluid.afm.TableBlockTitleBlockSpan;
import com.fluid.afm.markdown.MarkdownParserFactory;
import com.fluid.afm.markdown.widget.PrinterMarkDownTextView;
import com.fluid.afm.styles.CodeStyle;
import com.fluid.afm.styles.MarkdownStyles;
import com.fluid.afm.styles.TableStyle;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.Markwon;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.ext.tables.TablePlugin;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MarkDownPreviewActivity extends AppCompatActivity {
    public static final String TAG = "MarkDownPreviewActivity";
    private MarkdownContentAdapter adapter;
    private CodeStyle codeStyle;
    private String markdownContent;
    private Markwon markwon;
    private RecyclerView recyclerView;
    private TableStyle tableStyle;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private int columnCount = 0;
    private boolean isTable = false;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetTextI18n"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initLayout();
        initViews();
        if (getIntentParams()) {
            setContent(this.markdownContent);
        }
    }

    private void initLayout() {
        getWindow().setFlags(1024, 1024);
        getWindow().clearFlags(TTAdConstant.KEY_CLICK_AREA);
        int i = Build.VERSION.SDK_INT;
        getWindow().getDecorView().setSystemUiVisibility(AVMDLDataLoader.KeyIsLoaderCacheSize);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (i >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        setRequestedOrientation(0);
        setContentView(C11538R.layout.activity_magnify_table);
    }

    private void initViews() {
        View viewFindViewById = findViewById(C11538R.id.back);
        RecyclerView recyclerView = (RecyclerView) findViewById(C11538R.id.recyclerView);
        this.recyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setHasFixedSize(true);
        this.recyclerView.setItemViewCacheSize(1);
        this.recyclerView.setNestedScrollingEnabled(false);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.fluid.afm.ui.MarkDownPreviewActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initViews$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViews$0(View view) {
        onBackPressed();
    }

    private boolean getIntentParams() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            MDLogger.m55713e("MarkDownPreviewActivity", "Launch params is null");
            return false;
        }
        this.markdownContent = extras.getString("content", "");
        this.tableStyle = (TableStyle) extras.getParcelable("tableStyle");
        this.codeStyle = (CodeStyle) extras.getParcelable("codeStyle");
        this.columnCount = extras.getInt("columnCount", 0);
        this.isTable = extras.getBoolean("isTable", false);
        if (TextUtils.isEmpty(this.markdownContent) && (!this.isTable || TableBlockTitleBlockSpan.getCurrentTableBlock() == null)) {
            MDLogger.m55713e("MarkDownPreviewActivity", "Both table_content and code_content are empty");
            return false;
        }
        MDLogger.m55712d("MarkDownPreviewActivity", "markdownContent = " + this.markdownContent + " TableBlockTitleBlockSpan.getCurrentTableBlock()=" + TableBlockTitleBlockSpan.getCurrentTableBlock());
        return true;
    }

    private void setContent(String str) {
        PrinterMarkDownTextView printerMarkDownTextView;
        try {
            if (this.markwon == null) {
                printerMarkDownTextView = new PrinterMarkDownTextView(this);
                MarkdownStyles defaultStyles = MarkdownStyles.getDefaultStyles();
                TableStyle tableStyle = this.tableStyle;
                if (tableStyle == null) {
                    this.tableStyle = defaultStyles.tableStyle();
                } else {
                    defaultStyles.tableStyle(tableStyle);
                }
                CodeStyle codeStyle = this.codeStyle;
                if (codeStyle != null) {
                    codeStyle.drawBorder(false);
                    defaultStyles.codeStyle(this.codeStyle);
                }
                ArrayList arrayList = new ArrayList(MarkdownParserFactory.getPlugins(this, printerMarkDownTextView, TablePlugin.create(this, true)));
                this.markwon = Markwon.builderWithPlugs(this, arrayList).setMarkdownTheme(MarkwonTheme.builderWithDefaults(this).setStyles(defaultStyles).build(arrayList)).build();
            } else {
                printerMarkDownTextView = null;
            }
            if (this.adapter == null) {
                MarkdownContentAdapter markdownContentAdapter = new MarkdownContentAdapter(this.markwon, this.isTable, this.columnCount, printerMarkDownTextView);
                this.adapter = markdownContentAdapter;
                this.recyclerView.setAdapter(markdownContentAdapter);
            }
            if (TableBlockTitleBlockSpan.getCurrentTableBlock() != null) {
                this.adapter.setTableBlockNode(TableBlockTitleBlockSpan.getCurrentTableBlock());
            } else {
                this.adapter.setContent(str);
            }
        } catch (Throwable th) {
            MDLogger.m55714e("MarkDownPreviewActivity", "Error initializing markwon: " + th.getMessage(), th);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.markwon = null;
        this.adapter = null;
        this.recyclerView.setAdapter(null);
        this.mainHandler.removeCallbacksAndMessages(null);
        TableBlockTitleBlockSpan.setCurrentTableBlock(null);
    }
}
