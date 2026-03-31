package defpackage;

import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class jt0 implements it0 {
    @Override // defpackage.it0
    public HttpURLConnection a(String str) {
        return (HttpURLConnection) new URL(str).openConnection();
    }

    private jt0() {
    }
}
