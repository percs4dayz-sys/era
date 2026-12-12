package com.agentmonitor;

import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Robots.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/agentmonitor/Squad;", "", "label", "", "color", "Landroidx/compose/ui/graphics/Color;", "dark", "light", "<init>", "(Ljava/lang/String;ILjava/lang/String;JJJ)V", "getLabel", "()Ljava/lang/String;", "getColor-0d7_KjU", "()J", "J", "getDark-0d7_KjU", "getLight-0d7_KjU", "GPT", "CLAUDE", "GROK", "LOCAL", "DEEPSEEK", "FREE", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum Squad {
    GPT("GPT", ColorKt.Color(4281312107L), ColorKt.Color(4279523130L), ColorKt.Color(4291095509L)),
    CLAUDE("Claude", ColorKt.Color(4292905532L), ColorKt.Color(4287251733L), ColorKt.Color(4294565828L)),
    GROK("Grok", ColorKt.Color(4287519702L), ColorKt.Color(4282721146L), ColorKt.Color(4293055478L)),
    LOCAL("Local", ColorKt.Color(4282025689L), ColorKt.Color(4279713395L), ColorKt.Color(4291814136L)),
    DEEPSEEK("DeepSeek", ColorKt.Color(4279740853L), ColorKt.Color(4278932832L), ColorKt.Color(4291096305L)),
    FREE("Freelance", ColorKt.Color(4287404976L), ColorKt.Color(4283061606L), ColorKt.Color(4292731882L));

    private final long color;
    private final long dark;
    private final String label;
    private final long light;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    Squad(String label, long color, long dark, long light) {
        this.label = label;
        this.color = color;
        this.dark = dark;
        this.light = light;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: getDark-0d7_KjU, reason: not valid java name and from getter */
    public final long getDark() {
        return this.dark;
    }

    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: getLight-0d7_KjU, reason: not valid java name and from getter */
    public final long getLight() {
        return this.light;
    }

    public static EnumEntries<Squad> getEntries() {
        return $ENTRIES;
    }
}
