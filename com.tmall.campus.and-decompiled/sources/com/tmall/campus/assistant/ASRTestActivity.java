package com.tmall.campus.assistant;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.fluid.afm.markdown.widget.PrinterMarkDownTextView;
import com.fluid.afm.styles.MarkdownStyles;
import com.p1574uc.webview.export.media.MessageID;
import com.tmall.campus.asr.CampusASR;
import com.tmall.campus.asr.player.MediaPlayer;
import com.tmall.campus.assistant.base.view.InnerNotification;
import com.tmall.campus.logger.Logger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ASRTestActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\nH\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/assistant/ASRTestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "campusASR", "Lcom/tmall/campus/asr/CampusASR;", "getCampusASR", "()Lcom/tmall/campus/asr/CampusASR;", "campusASR$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onDestroy, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nASRTestActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ASRTestActivity.kt\ncom/tmall/campus/assistant/ASRTestActivity\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,114:1\n49#2:115\n65#2,16:116\n93#2,3:132\n*S KotlinDebug\n*F\n+ 1 ASRTestActivity.kt\ncom/tmall/campus/assistant/ASRTestActivity\n*L\n104#1:115\n104#1:116,16\n104#1:132,3\n*E\n"})
public final class ASRTestActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: campusASR$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy campusASR = LazyKt__LazyJVMKt.lazy(new Function0<CampusASR>() { // from class: com.tmall.campus.assistant.ASRTestActivity$campusASR$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusASR invoke() {
            return new CampusASR();
        }
    });

    public static final void onCreate$lambda$1(View view) {
    }

    public final CampusASR getCampusASR() {
        return (CampusASR) this.campusASR.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_asr_test);
        View viewFindViewById = findViewById(R$id.btn_start);
        View viewFindViewById2 = findViewById(R$id.btn_stop);
        View viewFindViewById3 = findViewById(R$id.btn_play);
        final TextView textView = (TextView) findViewById(R$id.tv_result);
        View viewFindViewById4 = findViewById(R$id.btn_convert);
        final TextView textView2 = (TextView) findViewById(R$id.et_path);
        View viewFindViewById5 = findViewById(R$id.btn_open_ai_chat);
        View viewFindViewById6 = findViewById(R$id.btn_open_ai_guide);
        textView2.setText(getExternalCacheDir() + "/voice_record/nls-sample-16k.wav");
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.ASRTestActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ASRTestActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.ASRTestActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ASRTestActivity.onCreate$lambda$1(view);
            }
        });
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.ASRTestActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ASRTestActivity.onCreate$lambda$2(textView2, textView, this, view);
            }
        });
        viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.ASRTestActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ASRTestActivity.onCreate$lambda$3(this.f$0, view);
            }
        });
        viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.ASRTestActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ASRTestActivity.onCreate$lambda$4(this.f$0, view);
            }
        });
        viewFindViewById6.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.ASRTestActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ASRTestActivity.onCreate$lambda$5(this.f$0, view);
            }
        });
        EditText editText = (EditText) findViewById(R$id.et_markdown_text);
        final PrinterMarkDownTextView printerMarkDownTextView = (PrinterMarkDownTextView) findViewById(R$id.markdown_view);
        printerMarkDownTextView.init(MarkdownStyles.getDefaultStyles(), null);
        Intrinsics.checkNotNull(editText);
        editText.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.assistant.ASRTestActivity$onCreate$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
                Logger logger = Logger.INSTANCE;
                StringBuilder sb = new StringBuilder();
                sb.append(' ');
                sb.append((Object) text);
                Logger.d$default(logger, "originText", sb.toString(), null, 4, null);
                printerMarkDownTextView.setMarkdownText(String.valueOf(text));
            }
        });
    }

    public static final void onCreate$lambda$0(ASRTestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getCampusASR().startRecord();
    }

    public static final void onCreate$lambda$2(TextView textView, TextView textView2, ASRTestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = textView.getText().toString();
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setPlaybackListener(new ASRTestActivity$onCreate$3$1(this$0, textView2, string));
        if (mediaPlayer.playAudio(string)) {
            return;
        }
        textView2.setText("播放失败，请检查文件路径: " + string);
    }

    public static final void onCreate$lambda$3(ASRTestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InnerNotification.INSTANCE.show(this$0, "测试通知", (16 & 4) != 0 ? null : null, (16 & 8) != 0 ? 3000L : C3774b.f5560a, (16 & 16) != 0 ? null : null);
    }

    public static final void onCreate$lambda$4(ASRTestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((Request) DRouter.build("/aiassistant/chat").putExtra("initialTopic", "你好")).start(this$0);
    }

    public static final void onCreate$lambda$5(ASRTestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DRouter.build("/ai/assistant/guide").start(this$0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getCampusASR().release();
    }
}
