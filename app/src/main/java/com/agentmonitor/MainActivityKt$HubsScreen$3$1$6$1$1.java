package com.agentmonitor;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.MainActivityKt$HubsScreen$3$1$6$1$1", f = "MainActivity.kt", i = {}, l = {415}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$HubsScreen$3$1$6$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Hub $added;
    final /* synthetic */ MutableState<String> $status$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$HubsScreen$3$1$6$1$1(Hub hub, MutableState<String> mutableState, Continuation<? super MainActivityKt$HubsScreen$3$1$6$1$1> continuation) {
        super(2, continuation);
        this.$added = hub;
        this.$status$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$HubsScreen$3$1$6$1$1 mainActivityKt$HubsScreen$3$1$6$1$1 = new MainActivityKt$HubsScreen$3$1$6$1$1(this.$added, this.$status$delegate, continuation);
        mainActivityKt$HubsScreen$3$1$6$1$1.L$0 = obj;
        return mainActivityKt$HubsScreen$3$1$6$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$HubsScreen$3$1$6$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableState<String> mutableState;
        MutableState<String> mutableState2;
        Object $result2;
        Throwable it;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableState = this.$status$delegate;
                Hub hub = this.$added;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Api api = Api.INSTANCE;
                    this.L$0 = mutableState;
                    this.label = 1;
                    Object objInfo = api.info(hub, this);
                    if (objInfo == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInfo;
                    try {
                        $result2 = Result.m6687constructorimpl((JSONObject) $result);
                        break;
                    } catch (Throwable th) {
                        mutableState2 = mutableState;
                        th = th;
                        $result = $result;
                        Result.Companion companion2 = Result.INSTANCE;
                        mutableState = mutableState2;
                        $result2 = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    }
                    it = Result.m6690exceptionOrNullimpl($result2);
                    if (it == null) {
                        str = "Connected to " + ((JSONObject) $result2).optString("machine");
                    } else {
                        str = "Saved, but couldn't connect: " + it.getMessage();
                    }
                    MainActivityKt.HubsScreen$lambda$83(mutableState, str);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutableState2 = mutableState;
                    Result.Companion companion3 = Result.INSTANCE;
                    mutableState = mutableState2;
                    $result2 = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    it = Result.m6690exceptionOrNullimpl($result2);
                    if (it == null) {
                        str = "Connected to " + ((JSONObject) $result2).optString("machine");
                    } else {
                        str = "Saved, but couldn't connect: " + it.getMessage();
                    }
                    MainActivityKt.HubsScreen$lambda$83(mutableState, str);
                    return Unit.INSTANCE;
                }
            case 1:
                mutableState2 = (MutableState) this.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    mutableState = mutableState2;
                    $result2 = Result.m6687constructorimpl((JSONObject) $result);
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    mutableState = mutableState2;
                    $result2 = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    it = Result.m6690exceptionOrNullimpl($result2);
                    if (it == null) {
                        str = "Connected to " + ((JSONObject) $result2).optString("machine");
                    } else {
                        str = "Saved, but couldn't connect: " + it.getMessage();
                    }
                    MainActivityKt.HubsScreen$lambda$83(mutableState, str);
                    return Unit.INSTANCE;
                }
                it = Result.m6690exceptionOrNullimpl($result2);
                if (it == null) {
                    str = "Connected to " + ((JSONObject) $result2).optString("machine");
                } else {
                    str = "Saved, but couldn't connect: " + it.getMessage();
                }
                MainActivityKt.HubsScreen$lambda$83(mutableState, str);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
