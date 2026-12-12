package com.agentmonitor;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Remote.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/agentmonitor/Remote;", "", "<init>", "()V", "TAILSCALE", "", "RD_CLIENT", "MOONLIGHT", "tailscaleUp", "", "openTailscale", "", "ctx", "Landroid/content/Context;", "openRdp", "host", "port", "", "openMoonlight", "launchApp", "pkg", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Remote {
    public static final int $stable = 0;
    public static final Remote INSTANCE = new Remote();
    public static final String MOONLIGHT = "com.limelight";
    public static final String RD_CLIENT = "com.microsoft.rdc.androidx";
    public static final String TAILSCALE = "com.tailscale.ipn";

    private Remote() {
    }

    public final boolean tailscaleUp() {
        Object objM6687constructorimpl;
        boolean z;
        char c = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            Remote remote = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            Iterable list = Collections.list(networkInterfaces);
            Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            Iterable $this$filter$iv = (List) list;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                NetworkInterface it = (NetworkInterface) element$iv$iv;
                if (it.isUp()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$any$iv = (List) destination$iv$iv;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object element$iv = it2.next();
                        NetworkInterface nif = (NetworkInterface) element$iv;
                        Enumeration<InetAddress> inetAddresses = nif.getInetAddresses();
                        Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                        Iterable list2 = Collections.list(inetAddresses);
                        Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
                        Iterable $this$any$iv2 = (List) list2;
                        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                            Iterator it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv2 = it3.next();
                                    InetAddress a = (InetAddress) element$iv2;
                                    if ((a instanceof Inet4Address) && (((Inet4Address) a).getAddress()[c] & UByte.MAX_VALUE) == 100 && (((Inet4Address) a).getAddress()[1] & 192) == 64) {
                                        c = 1;
                                        break;
                                    }
                                    c = 0;
                                } else {
                                    c = 0;
                                    break;
                                }
                            }
                        }
                        if (c != 0) {
                            z = true;
                            break;
                        }
                        c = 0;
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            objM6687constructorimpl = Result.m6687constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6687constructorimpl = Result.m6687constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6693isFailureimpl(objM6687constructorimpl)) {
            objM6687constructorimpl = false;
        }
        return ((Boolean) objM6687constructorimpl).booleanValue();
    }

    public final void openTailscale(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        launchApp(ctx, TAILSCALE);
    }

    public static /* synthetic */ void openRdp$default(Remote remote, Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 3389;
        }
        remote.openRdp(context, str, i);
    }

    public final void openRdp(Context ctx, String host, int port) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(host, "host");
        Uri uri = Uri.parse("rdp://full%20address=s:" + host + ":" + port + "&audiomode=i:0");
        try {
            ctx.startActivity(new Intent("android.intent.action.VIEW", uri).addFlags(268435456));
        } catch (ActivityNotFoundException e) {
            launchApp(ctx, RD_CLIENT);
        }
    }

    public final void openMoonlight(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        launchApp(ctx, MOONLIGHT);
    }

    private final void launchApp(Context ctx, String pkg) {
        Intent launch = ctx.getPackageManager().getLaunchIntentForPackage(pkg);
        Intent intent = launch == null ? new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + pkg)) : launch;
        try {
            ctx.startActivity(intent.addFlags(268435456));
        } catch (ActivityNotFoundException e) {
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + pkg)).addFlags(268435456));
        }
    }
}
