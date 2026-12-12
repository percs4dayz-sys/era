package com.agentmonitor;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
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
@DebugMetadata(c = "com.agentmonitor.MainActivityKt$AgentScreen$1$1$socket$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$AgentScreen$1$1$socket$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $conn$delegate;
    final /* synthetic */ JSONObject $o;
    final /* synthetic */ Route.Agent $r;
    final /* synthetic */ MutableState<Boolean> $showHistory$delegate;
    final /* synthetic */ MutableState<AgentSummary> $summary$delegate;
    final /* synthetic */ MutableState<String> $text$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$AgentScreen$1$1$socket$1$1(Route.Agent agent, JSONObject jSONObject, MutableState<String> mutableState, MutableState<AgentSummary> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, Continuation<? super MainActivityKt$AgentScreen$1$1$socket$1$1> continuation) {
        super(2, continuation);
        this.$r = agent;
        this.$o = jSONObject;
        this.$conn$delegate = mutableState;
        this.$summary$delegate = mutableState2;
        this.$showHistory$delegate = mutableState3;
        this.$text$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$AgentScreen$1$1$socket$1$1(this.$r, this.$o, this.$conn$delegate, this.$summary$delegate, this.$showHistory$delegate, this.$text$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$AgentScreen$1$1$socket$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.$conn$delegate.setValue("");
                this.$summary$delegate.setValue(DataKt.parseSummary(this.$r.getHub(), this.$o));
                if (this.$o.has("text") && !MainActivityKt.AgentScreen$lambda$117(this.$showHistory$delegate)) {
                    this.$text$delegate.setValue(this.$o.getString("text"));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
