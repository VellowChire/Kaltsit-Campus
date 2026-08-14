package com.tmall.campus.launcher.job;

import com.alibaba.fastjson.JSON;
import com.taobao.android.sopatch.common.Constants;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.bean.AIAnswerTemplate;
import com.tmall.campus.p1499ui.widget.LatexParseView;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.IOUtils;
import com.tmall.campus.utils.MD5Utils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.ighw.wireless.task.annotations.Task;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p1590io.CloseableKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: AiAnswerInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "aiAnswer", priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/launcher/job/AiAnswerInitJob;", "Ljava/lang/Runnable;", "()V", "aiAnswerDir", "Ljava/io/File;", "localTemplate", "Lcom/tmall/campus/ui/bean/AIAnswerTemplate;", "parseLocal", "", "run", "unZipLocal", C25842a.f78984d, "updateAndUnZip", "", Constants.Mode.REMOTE, "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AiAnswerInitJob implements Runnable {

    @NotNull
    public final File aiAnswerDir = new File(LatexParseView.INSTANCE.getAiAnswerPath());

    @Nullable
    public AIAnswerTemplate localTemplate;

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.aiAnswerDir.exists()) {
                this.aiAnswerDir.mkdirs();
            }
            parseLocal();
            update();
        } catch (Exception e) {
            Logger.i$default(Logger.INSTANCE, "AiAnswerInitJob", "run: " + e.getMessage(), null, 4, null);
            e.printStackTrace();
        }
    }

    public final boolean updateAndUnZip(AIAnswerTemplate remote) {
        String url;
        String md5;
        if (remote == null || (url = remote.getUrl()) == null || (md5 = remote.getMd5()) == null) {
            return false;
        }
        try {
            File fileDownloadUseTemp = FileUtils.INSTANCE.downloadUseTemp(url, new File(this.aiAnswerDir, "answer.zip"));
            if (fileDownloadUseTemp == null || !fileDownloadUseTemp.exists()) {
                return false;
            }
            if (StringsKt__StringsJVMKt.equals(md5, MD5Utils.INSTANCE.getFileMd5(fileDownloadUseTemp), true)) {
                if (IOUtils.INSTANCE.unZip(new FileInputStream(fileDownloadUseTemp), LatexParseView.INSTANCE.getAiAnswerPath())) {
                    fileDownloadUseTemp.delete();
                    return true;
                }
                fileDownloadUseTemp.delete();
                return false;
            }
            fileDownloadUseTemp.delete();
            return false;
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "AiAnswerInitJob", "updateAndUnZip: " + e.getMessage(), null, 4, null);
            return false;
        }
    }

    public final void parseLocal() {
        File[] fileArrListFiles;
        try {
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            String str = (String) kVPreferences.get("ai_answer_template", "");
            String string = AppInfo.getAppContext().getString(AppInfo.getAppContext().getResources().getIdentifier("ai_answer_template", "string", AppInfo.getAppContext().getPackageName()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (StringsKt__StringsJVMKt.isBlank(str) || ((fileArrListFiles = this.aiAnswerDir.listFiles()) != null && fileArrListFiles.length == 0)) {
                unZipLocal();
                kVPreferences.put("ai_answer_template", string);
                str = string;
            }
            this.localTemplate = (AIAnswerTemplate) JSON.parseObject(str, AIAnswerTemplate.class);
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "AiAnswerInitJob", "parseLocal: " + e.getMessage(), null, 4, null);
        }
    }

    public final void unZipLocal() {
        try {
            InputStream inputStreamOpen = AppInfo.getAppContext().getAssets().open("answer.zip");
            try {
                IOUtils iOUtils = IOUtils.INSTANCE;
                Intrinsics.checkNotNull(inputStreamOpen);
                iOUtils.unZip(inputStreamOpen, LatexParseView.INSTANCE.getAiAnswerPath());
                CloseableKt.closeFinally(inputStreamOpen, null);
            } finally {
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "AiAnswerInitJob", "unZipLocal: " + e.getMessage(), null, 4, null);
        }
    }

    public final void update() {
        String url;
        try {
            String stringConfig = ConfigUtils.readStringConfig("ai_answer_template", "");
            AIAnswerTemplate aIAnswerTemplate = (AIAnswerTemplate) JSON.parseObject(stringConfig, AIAnswerTemplate.class);
            String md5 = aIAnswerTemplate.getMd5();
            if (md5 != null && !StringsKt__StringsJVMKt.isBlank(md5)) {
                AIAnswerTemplate aIAnswerTemplate2 = this.localTemplate;
                String md52 = aIAnswerTemplate2 != null ? aIAnswerTemplate2.getMd5() : null;
                if (md52 != null && !StringsKt__StringsJVMKt.isBlank(md52) && (url = aIAnswerTemplate.getUrl()) != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                    String md53 = aIAnswerTemplate.getMd5();
                    AIAnswerTemplate aIAnswerTemplate3 = this.localTemplate;
                    if (Intrinsics.areEqual(md53, aIAnswerTemplate3 != null ? aIAnswerTemplate3.getMd5() : null) || !updateAndUnZip(aIAnswerTemplate)) {
                        return;
                    }
                    this.localTemplate = aIAnswerTemplate;
                    KVPreferences.INSTANCE.put("ai_answer_template", stringConfig);
                }
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "AiAnswerInitJob", "update: " + e.getMessage(), null, 4, null);
        }
    }
}
