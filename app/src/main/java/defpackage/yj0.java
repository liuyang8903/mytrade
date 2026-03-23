package defpackage;

import net.metaquotes.finteza.FintezaConnect;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class yj0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        SYMBOLS("Symbols"),
        MARKET_WATCH("MarketWatch");

        private String m;

        a(String str) {
            this.m = str;
        }

        public void b() {
            if (yj0.c()) {
                yj0.d("View", this.m);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum b {
        JOURNAL("Journal"),
        TRADE("Trade"),
        MAIL("Mail"),
        HISTORY("History"),
        NEWS("News");

        private String m;

        b(String str) {
            this.m = str;
        }

        public void b() {
            if (yj0.c()) {
                yj0.d("Window", this.m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c() {
        of1.j();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(String str, String str2) {
        FintezaConnect.pushEventOur(str + " " + str2);
    }
}
