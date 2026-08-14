package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IFileCommonEvents;
import com.taobao.android.abilityidl.ability.IFileDirInfoEvents;
import com.taobao.android.abilityidl.ability.IFileInfoEvents;
import com.taobao.android.abilityidl.ability.IFileReadAsStringEvents;
import com.taobao.android.abilityidl.ability.IFileRenameFileEvents;
import com.taobao.android.abilityidl.ability.IFileUnzipEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FileAbilityWrapper extends AbsAbilityWrapper<AbsFileAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileAbilityWrapper(@NotNull AbsFileAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -2139808842:
                if (!api.equals("appendFile")) {
                    return null;
                }
                try {
                    getAbilityImpl().appendFile(context, new FileWriteFileParams(params), new IFileCommonEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.8
                        @Override // com.taobao.android.abilityidl.ability.IFileCommonEvents
                        public void onData(@NotNull FileCommonResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileCommonEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            case -1588426075:
                if (!api.equals("getDirInfo")) {
                    return null;
                }
                try {
                    getAbilityImpl().getDirInfo(context, new FileCommonParams(params), new IFileDirInfoEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.2
                        @Override // com.taobao.android.abilityidl.ability.IFileDirInfoEvents
                        public void onData(@NotNull FileDirInfoResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileDirInfoEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th2) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                }
            case -1406748165:
                if (!api.equals("writeFile")) {
                    return null;
                }
                try {
                    getAbilityImpl().writeFile(context, new FileWriteFileParams(params), new IFileCommonEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.7
                        @Override // com.taobao.android.abilityidl.ability.IFileCommonEvents
                        public void onData(@NotNull FileCommonResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileCommonEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th3) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                }
            case -1289358244:
                if (!api.equals("exists")) {
                    return null;
                }
                try {
                    getAbilityImpl().exists(context, new FileCommonParams(params), new IFileCommonEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.1
                        @Override // com.taobao.android.abilityidl.ability.IFileCommonEvents
                        public void onData(@NotNull FileCommonResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileCommonEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th4) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                }
            case -934594754:
                if (!api.equals("rename")) {
                    return null;
                }
                try {
                    getAbilityImpl().rename(context, new FileRenameParams(params), new IFileRenameFileEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.11
                        @Override // com.taobao.android.abilityidl.ability.IFileRenameFileEvents
                        public void onData(@NotNull FileRenameFileResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileRenameFileEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th5) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                }
            case -506374511:
                if (!api.equals("copyFile")) {
                    return null;
                }
                try {
                    getAbilityImpl().copyFile(context, new FileCopyFileParams(params), new IFileCommonEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.6
                        @Override // com.taobao.android.abilityidl.ability.IFileCommonEvents
                        public void onData(@NotNull FileCommonResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileCommonEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th6) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th6.getMessage());
                }
            case 111449576:
                if (!api.equals("unzip")) {
                    return null;
                }
                try {
                    getAbilityImpl().unzip(context, new FileUnZipParams(params), new IFileUnzipEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.12
                        @Override // com.taobao.android.abilityidl.ability.IFileUnzipEvents
                        public void onData(@NotNull FileUnzipResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileUnzipEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th7) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th7.getMessage());
                }
            case 832575423:
                if (!api.equals("makeDir")) {
                    return null;
                }
                try {
                    getAbilityImpl().makeDir(context, new FileMakeDirParams(params), new IFileCommonEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.3
                        @Override // com.taobao.android.abilityidl.ability.IFileCommonEvents
                        public void onData(@NotNull FileCommonResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileCommonEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th8) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th8.getMessage());
                }
            case 1098154016:
                if (!api.equals("removeFile")) {
                    return null;
                }
                try {
                    getAbilityImpl().removeFile(context, new FileCommonParams(params), new IFileCommonEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.9
                        @Override // com.taobao.android.abilityidl.ability.IFileCommonEvents
                        public void onData(@NotNull FileCommonResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileCommonEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th9) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th9.getMessage());
                }
            case 1282348393:
                if (!api.equals("removeDir")) {
                    return null;
                }
                try {
                    getAbilityImpl().removeDir(context, new FileRemoveDirParams(params), new IFileCommonEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.4
                        @Override // com.taobao.android.abilityidl.ability.IFileCommonEvents
                        public void onData(@NotNull FileCommonResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileCommonEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th10) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th10.getMessage());
                }
            case 1342041536:
                if (!api.equals("getFileInfo")) {
                    return null;
                }
                try {
                    getAbilityImpl().getFileInfo(context, new FileInfoParams(params), new IFileInfoEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.10
                        @Override // com.taobao.android.abilityidl.ability.IFileInfoEvents
                        public void onData(@NotNull FileInfoResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileInfoEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th11) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th11.getMessage());
                }
            case 1572385433:
                if (!api.equals("readAsString")) {
                    return null;
                }
                try {
                    getAbilityImpl().readAsString(context, new FileReadAsStringParams(params), new IFileReadAsStringEvents() { // from class: com.taobao.android.abilityidl.ability.FileAbilityWrapper.execute.5
                        @Override // com.taobao.android.abilityidl.ability.IFileReadAsStringEvents
                        public void onData(@NotNull FileReadAsStringResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFileReadAsStringEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th12) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th12.getMessage());
                }
            default:
                return null;
        }
    }
}
