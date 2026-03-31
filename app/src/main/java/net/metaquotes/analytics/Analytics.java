package net.metaquotes.analytics;

import defpackage.eu2;
import defpackage.o4;
import defpackage.yk;
import java.util.Map;
import net.metaquotes.common.tools.Keep;
import net.metaquotes.finteza.FintezaConnect;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Keep
/* loaded from: classes.dex */
public class Analytics {
    private static final String metaTrader4Payload = "metatrader4";

    @Keep
    public static void sendEvent(String str) {
        sendEvent(new o4(str));
    }

    public static void sendEvent(o4 o4Var) {
        if (yk.b(eu2.c()).c(o4Var.b(), metaTrader4Payload)) {
            FintezaConnect.pushEventOur(o4Var.b(), (Map<String, String>) o4Var.a());
        }
    }
}
