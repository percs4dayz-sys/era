package com.agentmonitor;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Robots.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\"\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u0014J\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\u0014J\u0010\u0010$\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u0014J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J`\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u000bHÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0007\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00062"}, d2 = {"Lcom/agentmonitor/RobotLook;", "", "squad", "Lcom/agentmonitor/Squad;", "body", "Landroidx/compose/ui/graphics/Color;", "dark", "light", "roundHead", "", "antenna", "", "visor", "seed", "", "<init>", "(Lcom/agentmonitor/Squad;JJJZIZFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getSquad", "()Lcom/agentmonitor/Squad;", "getBody-0d7_KjU", "()J", "J", "getDark-0d7_KjU", "getLight-0d7_KjU", "getRoundHead", "()Z", "getAntenna", "()I", "getVisor", "getSeed", "()F", "component1", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component6", "component7", "component8", "copy", "copy-Jy8F4Js", "(Lcom/agentmonitor/Squad;JJJZIZF)Lcom/agentmonitor/RobotLook;", "equals", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RobotLook {
    public static final int $stable = 0;
    private final int antenna;
    private final long body;
    private final long dark;
    private final long light;
    private final boolean roundHead;
    private final float seed;
    private final Squad squad;
    private final boolean visor;

    public /* synthetic */ RobotLook(Squad squad, long j, long j2, long j3, boolean z, int i, boolean z2, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(squad, j, j2, j3, z, i, z2, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Squad getSquad() {
        return this.squad;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getDark() {
        return this.dark;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getLight() {
        return this.light;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getRoundHead() {
        return this.roundHead;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAntenna() {
        return this.antenna;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getVisor() {
        return this.visor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getSeed() {
        return this.seed;
    }

    /* JADX INFO: renamed from: copy-Jy8F4Js, reason: not valid java name */
    public final RobotLook m6664copyJy8F4Js(Squad squad, long body, long dark, long light, boolean roundHead, int antenna, boolean visor, float seed) {
        Intrinsics.checkNotNullParameter(squad, "squad");
        return new RobotLook(squad, body, dark, light, roundHead, antenna, visor, seed, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotLook)) {
            return false;
        }
        RobotLook robotLook = (RobotLook) other;
        return this.squad == robotLook.squad && Color.m3841equalsimpl0(this.body, robotLook.body) && Color.m3841equalsimpl0(this.dark, robotLook.dark) && Color.m3841equalsimpl0(this.light, robotLook.light) && this.roundHead == robotLook.roundHead && this.antenna == robotLook.antenna && this.visor == robotLook.visor && Float.compare(this.seed, robotLook.seed) == 0;
    }

    public int hashCode() {
        return (((((((((((((this.squad.hashCode() * 31) + Color.m3847hashCodeimpl(this.body)) * 31) + Color.m3847hashCodeimpl(this.dark)) * 31) + Color.m3847hashCodeimpl(this.light)) * 31) + Boolean.hashCode(this.roundHead)) * 31) + Integer.hashCode(this.antenna)) * 31) + Boolean.hashCode(this.visor)) * 31) + Float.hashCode(this.seed);
    }

    public String toString() {
        return "RobotLook(squad=" + this.squad + ", body=" + Color.m3848toStringimpl(this.body) + ", dark=" + Color.m3848toStringimpl(this.dark) + ", light=" + Color.m3848toStringimpl(this.light) + ", roundHead=" + this.roundHead + ", antenna=" + this.antenna + ", visor=" + this.visor + ", seed=" + this.seed + ")";
    }

    private RobotLook(Squad squad, long body, long dark, long light, boolean roundHead, int antenna, boolean visor, float seed) {
        Intrinsics.checkNotNullParameter(squad, "squad");
        this.squad = squad;
        this.body = body;
        this.dark = dark;
        this.light = light;
        this.roundHead = roundHead;
        this.antenna = antenna;
        this.visor = visor;
        this.seed = seed;
    }

    /* JADX INFO: renamed from: getBody-0d7_KjU, reason: not valid java name */
    public final long m6665getBody0d7_KjU() {
        return this.body;
    }

    /* JADX INFO: renamed from: getDark-0d7_KjU, reason: not valid java name */
    public final long m6666getDark0d7_KjU() {
        return this.dark;
    }

    /* JADX INFO: renamed from: getLight-0d7_KjU, reason: not valid java name */
    public final long m6667getLight0d7_KjU() {
        return this.light;
    }

    public final Squad getSquad() {
        return this.squad;
    }

    public final int getAntenna() {
        return this.antenna;
    }

    public final boolean getRoundHead() {
        return this.roundHead;
    }

    public final float getSeed() {
        return this.seed;
    }

    public final boolean getVisor() {
        return this.visor;
    }
}
