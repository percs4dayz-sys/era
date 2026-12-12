package com.agentmonitor;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: World.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.WorldKt$WorldView$1$1$1", f = "World.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
final class WorldKt$WorldView$1$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Pair<Rect, AgentSummary>> $hits;
    final /* synthetic */ Function1<AgentSummary, Unit> $onOpen;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorldKt$WorldView$1$1$1(List<Pair<Rect, AgentSummary>> list, Function1<? super AgentSummary, Unit> function1, Continuation<? super WorldKt$WorldView$1$1$1> continuation) {
        super(2, continuation);
        this.$hits = list;
        this.$onOpen = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorldKt$WorldView$1$1$1 worldKt$WorldView$1$1$1 = new WorldKt$WorldView$1$1$1(this.$hits, this.$onOpen, continuation);
        worldKt$WorldView$1$1$1.L$0 = obj;
        return worldKt$WorldView$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((WorldKt$WorldView$1$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PointerInputScope $this$pointerInput = (PointerInputScope) this.L$0;
                final List<Pair<Rect, AgentSummary>> list = this.$hits;
                final Function1<AgentSummary, Unit> function1 = this.$onOpen;
                Function1 function2 = new Function1() { // from class: com.agentmonitor.WorldKt$WorldView$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorldKt$WorldView$1$1$1.invokeSuspend$lambda$2(list, function1, (Offset) obj);
                    }
                };
                this.label = 1;
                if (TapGestureDetectorKt.detectTapGestures($this$pointerInput, (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (7 & 8) != 0 ? null : function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(List $hits, Function1 $onOpen, Offset pos) {
        Object element$iv;
        List $this$firstOrNull$iv = $hits;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!((Rect) ((Pair) element$iv).getFirst()).m3625containsk4lQ0M(pos.getPackedValue()));
        Pair it2 = (Pair) element$iv;
        if (it2 != null) {
            $onOpen.invoke(it2.getSecond());
        }
        return Unit.INSTANCE;
    }
}
