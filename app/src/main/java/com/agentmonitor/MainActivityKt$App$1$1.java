package com.agentmonitor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.MainActivityKt$App$1$1", f = "MainActivity.kt", i = {0, 1}, l = {74, 75}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "$this$LaunchedEffect"}, s = {"L$0", "L$0"})
final class MainActivityKt$App$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorldModel $model;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$App$1$1(WorldModel worldModel, Continuation<? super MainActivityKt$App$1$1> continuation) {
        super(2, continuation);
        this.$model = worldModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$App$1$1 mainActivityKt$App$1$1 = new MainActivityKt$App$1$1(this.$model, continuation);
        mainActivityKt$App$1$1.L$0 = obj;
        return mainActivityKt$App$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$App$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0071 -> B:13:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            switch(r1) {
                case 0: goto L2b;
                case 1: goto L1c;
                case 2: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L11:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r8)
            r2 = r1
            r1 = r7
            goto L74
        L1c:
            r1 = 0
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L27
            r3 = r2
            r2 = r7
            goto L49
        L27:
            r1 = move-exception
            r3 = r2
            r2 = r7
            goto L56
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            r2 = r1
            r1 = r7
        L34:
            com.agentmonitor.WorldModel r3 = r1.$model
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L51
            r4 = 0
            r1.L$0 = r2     // Catch: java.lang.Throwable -> L51
            r5 = 1
            r1.label = r5     // Catch: java.lang.Throwable -> L51
            java.lang.Object r3 = r3.refresh(r1)     // Catch: java.lang.Throwable -> L51
            if (r3 != r0) goto L46
            return r0
        L46:
            r3 = r2
            r2 = r1
            r1 = r4
        L49:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4f
            kotlin.Result.m6687constructorimpl(r1)     // Catch: java.lang.Throwable -> L4f
            goto L5f
        L4f:
            r1 = move-exception
            goto L56
        L51:
            r3 = move-exception
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
        L56:
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m6687constructorimpl(r1)
        L5f:
            r1 = r3
            r3 = r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r2.L$0 = r1
            r4 = 2
            r2.label = r4
            r4 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r4, r3)
            if (r3 != r0) goto L71
            return r0
        L71:
            r6 = r2
            r2 = r1
            r1 = r6
        L74:
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.agentmonitor.MainActivityKt$App$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
