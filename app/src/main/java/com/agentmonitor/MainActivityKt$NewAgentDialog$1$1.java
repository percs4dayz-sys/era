package com.agentmonitor;

import androidx.compose.runtime.MutableState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.MainActivityKt$NewAgentDialog$1$1", f = "MainActivity.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$NewAgentDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableState<Hub> $hub$delegate;
    final /* synthetic */ MutableState<String> $profile$delegate;
    final /* synthetic */ MutableState<List<String>> $profiles$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$NewAgentDialog$1$1(MutableState<Hub> mutableState, MutableState<List<String>> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, Continuation<? super MainActivityKt$NewAgentDialog$1$1> continuation) {
        super(2, continuation);
        this.$hub$delegate = mutableState;
        this.$profiles$delegate = mutableState2;
        this.$profile$delegate = mutableState3;
        this.$error$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$NewAgentDialog$1$1 mainActivityKt$NewAgentDialog$1$1 = new MainActivityKt$NewAgentDialog$1$1(this.$hub$delegate, this.$profiles$delegate, this.$profile$delegate, this.$error$delegate, continuation);
        mainActivityKt$NewAgentDialog$1$1.L$0 = obj;
        return mainActivityKt$NewAgentDialog$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$NewAgentDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableState<Hub> mutableState = this.$hub$delegate;
                    Result.Companion companion = Result.INSTANCE;
                    Api api = Api.INSTANCE;
                    Hub hubNewAgentDialog$lambda$42 = MainActivityKt.NewAgentDialog$lambda$42(mutableState);
                    this.label = 1;
                    Object objInfo = api.info(hubNewAgentDialog$lambda$42, this);
                    if (objInfo == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInfo;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m6687constructorimpl((JSONObject) $result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m6687constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        MutableState<List<String>> mutableState2 = this.$profiles$delegate;
        MutableState<String> mutableState3 = this.$profile$delegate;
        if (Result.m6694isSuccessimpl($result)) {
            JSONObject info = (JSONObject) $result;
            JSONArray arr = info.getJSONArray("profiles");
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(arr.getString(item$iv$iv));
            }
            mutableState2.setValue((List) destination$iv$iv);
            if (!MainActivityKt.NewAgentDialog$lambda$45(mutableState2).contains(MainActivityKt.NewAgentDialog$lambda$48(mutableState3))) {
                String str = (String) CollectionsKt.firstOrNull(MainActivityKt.NewAgentDialog$lambda$45(mutableState2));
                if (str == null) {
                    str = "";
                }
                MainActivityKt.NewAgentDialog$lambda$49(mutableState3, str);
            }
        }
        MutableState<String> mutableState4 = this.$error$delegate;
        Throwable it2 = Result.m6690exceptionOrNullimpl($result);
        if (it2 != null) {
            mutableState4.setValue(it2.getMessage());
        }
        return Unit.INSTANCE;
    }
}
