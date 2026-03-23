package net.metaquotes.analytics;

import defpackage.gk;
import defpackage.ji2;
import defpackage.u4;
import java.util.Map;
import net.metaquotes.common.tools.Keep;
import net.metaquotes.finteza.FintezaConnect;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Keep
/* loaded from: classes.dex */
public class Analytics {
    private static final String metaTrader4Payload = "metatrader4";

    @Keep
    public static void sendEvent(String str) {
        sendEvent(new u4(str));
    }

    public static void sendEvent(u4 u4Var) {
        if (gk.b(ji2.c()).c(u4Var.b(), metaTrader4Payload)) {
            FintezaConnect.pushEventOur(u4Var.b(), (Map<String, String>) u4Var.a());
        }
    }
}
