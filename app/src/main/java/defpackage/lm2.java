package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class lm2 extends m71 {
    public lm2(String str, String str2, int i) {
        super(new Bundle());
        this.d.putString("LOG_PATH", str);
        this.d.putString("HINT", str2);
        this.d.putInt("MIN_WIDTH", i);
    }

    public String k() {
        return this.d.getString("HINT");
    }

    public String l() {
        return this.d.getString("LOG_PATH");
    }

    public int m() {
        return this.d.getInt("MIN_WIDTH", 0);
    }

    public lm2(Bundle bundle) {
        super(bundle);
    }
}
