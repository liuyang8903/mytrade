package defpackage;

import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class lp0 implements kp0 {
    @Override // defpackage.kp0
    public HttpURLConnection a(String str) {
        return (HttpURLConnection) new URL(str).openConnection();
    }

    private lp0() {
    }
}
