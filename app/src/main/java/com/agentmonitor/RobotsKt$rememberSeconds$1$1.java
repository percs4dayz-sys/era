package com.agentmonitor;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Robots.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.RobotsKt$rememberSeconds$1$1", f = "Robots.kt", i = {0, 1, 1}, l = {243, 244}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState", "start"}, s = {"L$0", "L$0", "J$0"})
final class RobotsKt$rememberSeconds$1$1 extends SuspendLambda implements Function2<ProduceStateScope<Float>, Continuation<? super Unit>, Object> {
    long J$0;
    private /* synthetic */ Object L$0;
    int label;

    RobotsKt$rememberSeconds$1$1(Continuation<? super RobotsKt$rememberSeconds$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RobotsKt$rememberSeconds$1$1 robotsKt$rememberSeconds$1$1 = new RobotsKt$rememberSeconds$1$1(continuation);
        robotsKt$rememberSeconds$1$1.L$0 = obj;
        return robotsKt$rememberSeconds$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Float> produceStateScope, Continuation<? super Unit> continuation) {
        return ((RobotsKt$rememberSeconds$1$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        ProduceStateScope $this$produceState;
        final ProduceStateScope $this$produceState2;
        final long start;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ProduceStateScope $this$produceState3 = (ProduceStateScope) this.L$0;
                this.L$0 = $this$produceState3;
                this.label = 1;
                Object objWithFrameNanos = MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.agentmonitor.RobotsKt$rememberSeconds$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Long.valueOf(RobotsKt$rememberSeconds$1$1.invokeSuspend$lambda$0(((Long) obj).longValue()));
                    }
                }, this);
                if (objWithFrameNanos == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithFrameNanos;
                $this$produceState = $this$produceState3;
                $this$produceState2 = $this$produceState;
                start = ((Number) $result).longValue();
                do {
                    this.L$0 = $this$produceState2;
                    this.J$0 = start;
                    this.label = 2;
                } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.agentmonitor.RobotsKt$rememberSeconds$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RobotsKt$rememberSeconds$1$1.invokeSuspend$lambda$1($this$produceState2, start, ((Long) obj).longValue());
                    }
                }, this) != coroutine_suspended);
                return coroutine_suspended;
            case 1:
                ProduceStateScope $this$produceState4 = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                $this$produceState = $this$produceState4;
                $this$produceState2 = $this$produceState;
                start = ((Number) $result).longValue();
                do {
                    this.L$0 = $this$produceState2;
                    this.J$0 = start;
                    this.label = 2;
                } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.agentmonitor.RobotsKt$rememberSeconds$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RobotsKt$rememberSeconds$1$1.invokeSuspend$lambda$1($this$produceState2, start, ((Long) obj).longValue());
                    }
                }, this) != coroutine_suspended);
                return coroutine_suspended;
            case 2:
                start = this.J$0;
                $this$produceState2 = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                do {
                    this.L$0 = $this$produceState2;
                    this.J$0 = start;
                    this.label = 2;
                } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.agentmonitor.RobotsKt$rememberSeconds$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RobotsKt$rememberSeconds$1$1.invokeSuspend$lambda$1($this$produceState2, start, ((Long) obj).longValue());
                    }
                }, this) != coroutine_suspended);
                return coroutine_suspended;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long invokeSuspend$lambda$0(long it) {
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ProduceStateScope $$this$produceState, long $start, long it) {
        $$this$produceState.setValue(Float.valueOf((it - $start) / 1.0E9f));
        return Unit.INSTANCE;
    }
}
