package com.agentmonitor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: World.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/agentmonitor/Era;", "", "title", "", "blurb", "hours", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;D)V", "getTitle", "()Ljava/lang/String;", "getBlurb", "getHours", "()D", "SPARK", "VILLAGES", "KINGDOMS", "INDUSTRIAL", "TOMORROW", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum Era {
    SPARK("First Spark", "Camps, tools and big potential", 0.0d),
    VILLAGES("Villages", "Farms, trade and early industry", 2.0d),
    KINGDOMS("Kingdoms", "Castles, workshops and libraries", 8.0d),
    INDUSTRIAL("Industrial Age", "Railroads, factories and science", 20.0d),
    TOMORROW("Tomorrow", "Clean energy and floating gardens", 40.0d);

    private final String blurb;
    private final double hours;
    private final String title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    Era(String title, String blurb, double hours) {
        this.title = title;
        this.blurb = blurb;
        this.hours = hours;
    }

    public final String getBlurb() {
        return this.blurb;
    }

    public final double getHours() {
        return this.hours;
    }

    public final String getTitle() {
        return this.title;
    }

    public static EnumEntries<Era> getEntries() {
        return $ENTRIES;
    }
}
