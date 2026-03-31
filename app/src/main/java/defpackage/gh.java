package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class gh extends m71 {
    public gh(String str) {
        this(new Bundle());
        this.d.putString("COMPANY", str);
        g(0.8d);
        i(80);
    }

    public String k() {
        return this.d.getString("COMPANY", null);
    }

    public gh(Bundle bundle) {
        super(bundle);
    }
}
